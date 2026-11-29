package com.shatteredpixel.shatteredpixeldungeon.tiles;

import com.badlogic.gdx.utils.IntMap;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.effects.DoorFade;
import com.watabou.noosa.Image;

/** Draws the crystal-door tiles with individual opacity in their original map layers. */
abstract class CrystalDoorTilemap extends DungeonTilemap {

	private final IntMap<DoorTile> doors = new IntMap<>();

	CrystalDoorTilemap(String texture) {
		super(texture);
	}

	@Override
	public void map(int[] data, int cols) {
		if (mapWidth != cols || size != data.length) {
			for (DoorTile door : doors.values()) door.destroy();
			doors.clear();
		}
		super.map(data, cols);
	}

	protected abstract int tileVisual(int pos, int tile, boolean flat);

	@Override
	protected final int getTileVisual(int pos, int tile, boolean flat) {
		int visual = tileVisual(pos, tile, flat);
		if (flat || map[pos] != tile) return visual;

		int doorCell = pos;
		int background;
		if (visual == DungeonTileSheet.RAISED_DOOR_CRYSTAL) {
			background = tileVisual(pos, Dungeon.level.cellAt(pos).ground(), false);
		} else if (visual == DungeonTileSheet.DOOR_SIDEWAYS_CRYSTAL
				|| visual == DungeonTileSheet.DOOR_OVERHANG_CRYSTAL) {
			doorCell += mapWidth;
			background = -1;
		} else if (visual >= DungeonTileSheet.DOOR_SIDEWAYS_OVERHANG_CRYSTAL
				&& visual < DungeonTileSheet.DOOR_SIDEWAYS_OVERHANG_CRYSTAL + 4) {
			background = DungeonTileSheet.WALL_OVERHANG
					+ visual - DungeonTileSheet.DOOR_SIDEWAYS_OVERHANG_CRYSTAL;
		} else {
			DoorTile old = doors.remove(pos);
			if (old != null) old.destroy();
			return visual;
		}

		DoorTile door = doors.get(pos);
		if (door == null) {
			door = new DoorTile();
			door.texture(texture);
			door.point(tileToWorld(pos));
			door.alpha(0f);
			doors.put(pos, door);
		}
		door.cell = doorCell;
		if (door.visual != visual) {
			door.visual = visual;
			door.frame(tileset.get(visual));
		}
		return background;
	}

	@Override
	public void update() {
		super.update();
		if (Dungeon.hero == null) return;
		for (DoorTile door : doors.values()) {
			int distance = Dungeon.level.distance(door.cell, Dungeon.hero.pos);
			door.alpha(door.fade.update(distance, door.alpha()));
		}
	}

	@Override
	public void draw() {
		super.draw();
		for (DoorTile door : doors.values()) {
			if (door.alpha() > 0f) {
				door.camera = camera();
				door.draw();
			}
		}
	}

	@Override
	public void destroy() {
		for (DoorTile door : doors.values()) door.destroy();
		doors.clear();
		super.destroy();
	}

	private static class DoorTile extends Image {
		private final DoorFade fade = new DoorFade();
		private int cell;
		private int visual = -1;
	}
}
