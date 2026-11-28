package com.shatteredpixel.shatteredpixeldungeon.levels;

import com.shatteredpixel.shatteredpixeldungeon.levels.features.Door;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.IntSet;
import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.CellPlacement;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.RoomProtection;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.quest.BlacksmithRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.StandardRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTileSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.Game;
import com.watabou.utils.Bundle;
import com.watabou.utils.Bundlable;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;
import com.watabou.utils.SparseArray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/** 固定的四向连通危险区；支撑墙被清空后立即结算，不参与逐回合调度。 */
public final class CaveCollapse implements Hero.Doom {

	private final Level level;
	private final ArrayList<int[]> regions = new ArrayList<>();
	private final ArrayList<Integer> walls = new ArrayList<>();
	private final int[] regionAt;
	private final boolean[] protectedCells;
	// 矿脉是初始岩壁的外观，挖掉后不随塌方重新生成。
	public final IntSet goldVeins = new IntSet();
	// 由 Level.set 在覆盖地形前记录、开墙前取回；只对危险区内的格子使用。
	private boolean collapsing;

	public CaveCollapse(Level level) {
		this.level = level;
		regionAt = new int[level.length()];
		protectedCells = new boolean[level.length()];
		Arrays.fill(regionAt, -1);
	}

	public boolean contains(int cell) {
		return cell >= 0 && cell < regionAt.length && regionAt[cell] >= 0;
	}

	/** 单格岩壁只允许挖开；只有多格区域存在塌方危险。 */
	public boolean isDangerous(int cell) {
		return contains(cell) && regions.get(regionAt[cell]).length > 1
				&& !level.isProtectedFromRockfall(cell, false);
	}

	public boolean hasGold(int cell) {
		return contains(cell) && level.hasTerrain(cell, Terrain.COLLAPSE_WALL) && goldVeins.contains(cell);
	}

	/** 洞穴结构绘制时，将厚度一至两格且未受房间保护的薄墙转为松动岩壁。 */
	public void generateWalls(ArrayList<Room> rooms) {
		int width = level.width();
		int[] owner = new int[level.length()];
		boolean[] thinWalls = new boolean[level.length()];
		for (int i = 0; i < rooms.size(); i++) {
			Room room = rooms.get(i);
			boolean protectedRoom = RoomProtection.isProtected(room);
			// 以实际绘制结果兜底：含水晶门的房间整体保护，不能经外墙或内部薄墙绕过门。
			for (int y = room.top; y <= room.bottom && !protectedRoom; y++) {
				for (int x = room.left; x <= room.right; x++) {
					if (Door.is(level, x + y * width, Door.State.CRYSTAL)) { protectedRoom = true; break; }
				}
			}
			for (int y = room.top; y <= room.bottom; y++) {
				for (int x = room.left; x <= room.right; x++) {
					int cell = x + y * width;
					if (protectedRoom) {
						protectedCells[cell] = true;
					} else {
						int flags = level.cellAt(cell).flags();
						if ((flags & (Terrain.PASSABLE | Terrain.AVOID)) != 0
								&& (flags & Terrain.SOLID) == 0 && Door.at(level, cell) == null) {
							owner[cell] = i + 1;
						}
					}
				}
			}
		}
		// 从实际空间检查右侧和下侧；同一房间内的薄墙和门口补墙也参与。
		int[] directions = {1, width};
		for (int cell = 0; cell < level.length(); cell++) {
			if (owner[cell] == 0) continue;
			for (int offset : directions) {
				int end = cell + offset;
				int thickness = 0;
				while (level.insideMap(end) && (offset != 1 || end / width == cell / width)
						&& (level.hasTerrain(end, Terrain.WALL) || level.hasTerrain(end, Terrain.WALL_DECO))) {
					thickness++;
					if (thickness > 2) break;
					end += offset;
				}
				if (thickness < 1 || thickness > 2 || !level.insideMap(end)
						|| (offset == 1 && end / width != cell / width)
						|| owner[end] == 0) continue;
				for (int wall = cell + offset; wall != end; wall += offset) {
					if (!protectedCells[wall]) thinWalls[wall] = true;
				}
			}
		}
		// 房间保护应用完后再分组；连通关系在生成时固定，挖开后不重新划分。
		for (int seed = 0; seed < level.length(); seed++) {
			if (!thinWalls[seed]) continue;
			IntArray cells = new IntArray();
			cells.add(seed);
			thinWalls[seed] = false;
			for (int i = 0; i < cells.size; i++) {
				int cell = cells.get(i);
				regionAt[cell] = regions.size();
				for (int offset : PathFinder.NEIGHBOURS4) {
					int next = cell + offset;
					if (level.insideMap(next) && thinWalls[next]) {
						thinWalls[next] = false;
						cells.add(next);
					}
				}
			}
			regions.add(cells.toArray());
			walls.add(cells.size);
			for (int i = 0; i < cells.size; i++) {
				int cell = cells.get(i);
				if (level.hasTerrain(cell, Terrain.WALL_DECO)) goldVeins.add(cell);
				Painter.set(level, cell, CellPlacement.content(Terrain.COLLAPSE_WALL));
			}
		}
	}

	/** 优先在内部面积最大的房间布置塌方，放不下时继续检查下一间。 */
	public void generate(ArrayList<Room> rooms) {
		int remaining = Random.IntRange(1, 2);
		ArrayList<Room> candidates = new ArrayList<>();
		for (Room room : rooms) {
			if (room instanceof StandardRoom && !(room instanceof BlacksmithRoom)
					&& !RoomProtection.isProtected(room) && !room.isEntrance() && !room.isExit()) candidates.add(room);
		}
		candidates.sort((a, b) -> Integer.compare(
				(b.width() - 2) * (b.height() - 2), (a.width() - 2) * (a.height() - 2)));
		for (Room room : candidates) {
			int area = (room.width() - 2) * (room.height() - 2);
			int minimum = Math.max(3, (int)Math.ceil(area * 0.05f));
			int maximum = (int)Math.floor(area * 0.5f);
			if (maximum < minimum) continue;
			boolean[] ground = new boolean[level.length()];
			boolean[] overhead = new boolean[level.length()];
			ArrayList<Integer> seeds = new ArrayList<>();
			for (int y = room.top + 1; y < room.bottom; y++) {
				for (int x = room.left + 1; x < room.right; x++) {
					int cell = x + y * level.width();
					int tile = level.terrainAt(cell);
					CellState state = level.cellAt(cell);
					int flags = state.flags();
					if ((flags & (Terrain.PASSABLE | Terrain.AVOID)) == 0
							|| (flags & (Terrain.SOLID | Terrain.PIT)) != 0
							|| tile == Terrain.WELL || Door.at(level, cell) != null) continue;
					if (protectedCells[cell] || contains(cell) || level.getTransition(cell) != null) continue;
					boolean coveredByMetal = state.has(CellContent.OVERHEAD);
					if (!coveredByMetal && (level.plants.get(cell) != null
							|| level.heaps.get(cell) != null || level.findMob(cell) != null)) continue;
					boolean doorway = false;
					for (Room.Door door : room.connected.values()) {
						if (door != null && level.distance(cell, level.pointToCell(door)) <= 1) doorway = true;
					}
					if (!doorway) {
						ground[cell] = true;
						overhead[cell] = coveredByMetal;
						if (!coveredByMetal) seeds.add(cell);
					}
				}
			}
			if (seeds.size() < minimum) continue;
			for (int attempt = 0; attempt < 64; attempt++) {
				int target = Random.IntRange(minimum, Math.min(maximum, seeds.size()));
				ArrayList<Integer> cells = new ArrayList<>();
				ArrayList<Integer> frontier = new ArrayList<>();
				boolean[] queued = new boolean[level.length()];
				int seed = Random.element(seeds);
				frontier.add(seed);
				queued[seed] = true;
				int exposedCount = 0;
				while (!frontier.isEmpty() && exposedCount < target) {
					int cell = frontier.remove(Random.Int(frontier.size()));
					cells.add(cell);
					// 架构下方可以连通两侧，落石结算时再应用保护。
					if (!overhead[cell]) exposedCount++;
					for (int offset : PathFinder.NEIGHBOURS4) {
						int next = cell + offset;
						if (level.insideMap(next) && ground[next] && !queued[next]) {
							queued[next] = true;
							frontier.add(next);
						}
					}
				}
				if (exposedCount != target) continue;
				int left = level.width(), right = 0, top = level.height(), bottom = 0;
				for (int cell : cells) {
					left = Math.min(left, cell % level.width()); right = Math.max(right, cell % level.width());
					top = Math.min(top, cell / level.width()); bottom = Math.max(bottom, cell / level.width());
				}
				// 排除任何填满外接矩形的形状，包括一字形；保留随机凹凸和分支。
				if ((right - left + 1) * (bottom - top + 1) == cells.size()) continue;
				boolean[] passable = new boolean[level.length()];
				for (int i = 0; i < passable.length; i++) {
					int flags = level.cellAt(i).flags();
					passable[i] = (flags & (Terrain.PASSABLE | Terrain.AVOID)) != 0 && (flags & Terrain.PIT) == 0;
				}
				PathFinder.buildDistanceMap(seed, passable);
				int[] reachable = PathFinder.distance.clone();
				Random.shuffle(cells);
				ArrayList<Integer> supports = new ArrayList<>();
				int supportCount = Random.IntRange(1, 2);
				for (int cell : cells) {
					if (level.isProtectedFromRockfall(cell, false)) continue;
					// 初始支撑墙的八邻格与其他墙体留出间隔，也不贴另一格支撑墙。
					boolean nearWall = false;
					for (int offset : PathFinder.NEIGHBOURS8) {
						int next = cell + offset;
						if (!level.insideMap(next) || DungeonTileSheet.wallStitcheable(level.terrainAt(next))
								|| supports.contains(next)) {
							nearWall = true;
							break;
						}
					}
					if (nearWall) continue;
					passable[cell] = false;
					int origin = -1;
					for (int i = 0; i < reachable.length; i++) {
						if (passable[i] && reachable[i] != Integer.MAX_VALUE) { origin = i; break; }
					}
					if (origin < 0) { passable[cell] = true; continue; }
					PathFinder.buildDistanceMap(origin, passable);
					boolean blocked = false;
					for (int i = 0; i < reachable.length; i++) {
						if (passable[i] && reachable[i] != Integer.MAX_VALUE && PathFinder.distance[i] == Integer.MAX_VALUE) {
							blocked = true; break;
						}
					}
					if (blocked) passable[cell] = true;
					else supports.add(cell);
					if (supports.size() == supportCount) break;
				}
				if (supports.isEmpty()) continue;
				int[] region = new int[cells.size()];
				for (int i = 0; i < region.length; i++) {
					region[i] = cells.get(i);
					regionAt[region[i]] = regions.size();
				}
				regions.add(region);
				walls.add(supports.size());
				for (int cell : supports) {
					Painter.set(level, cell, CellPlacement.content(Terrain.COLLAPSE_WALL));
				}
				if (--remaining == 0) return;
				break;
			}
		}
	}

	/** 从 Level.set 接收实际变化，任何开墙入口都不会遗漏最后一格。 */
	public void terrainChanged(int cell, int before, int after) {
		if (collapsing || !contains(cell) || before == after) return;
		if (before == Terrain.COLLAPSE_WALL && after != Terrain.COLLAPSE_WALL) goldVeins.remove(cell);
		if (before == Terrain.COLLAPSE_WALL && level == Dungeon.level && level.heroFOV[cell]
				&& Game.scene() instanceof GameScene) {
			CellEmitter.get(cell).burst(Speck.factory(Speck.ROCK), 8);
			Sample.INSTANCE.play(Assets.Sounds.ROCKS, 0.4f, 1.3f);
		}
		int region = regionAt[cell];
		int remaining = walls.get(region) + (after == Terrain.COLLAPSE_WALL ? 1 : 0)
				- (before == Terrain.COLLAPSE_WALL ? 1 : 0);
		walls.set(region, remaining);
		// 单格区域只允许挖开，不触发塌方。
		if (before == Terrain.COLLAPSE_WALL && remaining == 0 && regions.get(region).length > 1) collapse(region);
	}

	private void collapse(int index) {
		collapsing = true;
		try {
			int[] cells = regions.get(index);
			IntSet affectedCells = new IntSet();
			for (int cell : cells) {
				if (!level.isProtectedFromRockfall(cell, false)) affectedCells.add(cell);
			}
			LinkedHashSet<Char> victims = new LinkedHashSet<>(Actor.chars());
			victims.addAll(level.mobs);
			if (Dungeon.hero != null) victims.add(Dungeon.hero);
			// RoboVM 类库没有 Predicate/removeIf，沿用已有的显式迭代器过滤方式。
			Iterator<Char> iterator = victims.iterator();
			while (iterator.hasNext()) {
				Char ch = iterator.next();
				if (!ch.isAlive() || !affectedCells.contains(ch.pos)) iterator.remove();
			}
			boolean killHero = victims.remove(Dungeon.hero);
			// 英雄最后结算，避免终局先保存成绩/删除存档，其他单位尚未完成掉落。
			for (Char ch : victims) { ch.HP = 0; ch.die(this); }
			boolean seen = false;
			for (int cell : cells) {
				if (!affectedCells.contains(cell)) continue;
				goldVeins.remove(cell);
				Level.set(cell, Terrain.COLLAPSE_WALL, level);
				for (int offset : PathFinder.NEIGHBOURS9) {
					int next = cell + offset;
					if (level.discoverable != null) level.discoverable[next] = true;
					GameScene.updateMap(next);
				}
				if (level.heroFOV[cell] && Game.scene() instanceof GameScene) {
					CellEmitter.get(cell).burst(Speck.factory(Speck.ROCK), 6);
					seen = true;
				}
			}
			walls.set(index, affectedCells.size);
			if (seen) {
				PixelScene.shake(3, 0.7f);
				Sample.INSTANCE.play(Assets.Sounds.ROCKS);
				GLog.w(Messages.get(this, "collapse"));
			}
			if (killHero) { Dungeon.hero.HP = 0; Dungeon.hero.die(this); }
		} finally {
			collapsing = false;
		}
	}

	public void storeInBundle(Bundle bundle) {
		bundle.put("gold_veins", goldVeins.iterator().toArray().toArray());
		bundle.put("count", regions.size());
		for (int i = 0; i < regions.size(); i++) bundle.put("region_" + i, regions.get(i));
	}

	public void restoreFromBundle(Bundle bundle) {
		regions.clear(); walls.clear(); Arrays.fill(regionAt, -1);
		goldVeins.clear();
		for (int cell : bundle.getIntArray("gold_veins")) goldVeins.add(cell);
		for (int i = 0; i < bundle.getInt("count"); i++) {
			int[] cells = bundle.getIntArray("region_" + i);
			int remaining = 0;
			for (int cell : cells) {
				regionAt[cell] = i;
				if (level.hasTerrain(cell, Terrain.COLLAPSE_WALL)) remaining++;
			}
			regions.add(cells); walls.add(remaining);
		}
	}

	@Override public void onDeath() {
		Dungeon.fail(getClass());
		GLog.n(Messages.get(this, "ondeath"));
	}
}
