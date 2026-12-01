/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.quest;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Imp;
import com.shatteredpixel.shatteredpixeldungeon.levels.CellContent;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.CellPlacement;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.SpecialRoom;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.tiles.CustomTilemap;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.Carpet;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.NoosaScript;
import com.watabou.noosa.TextureFilm;
import com.watabou.noosa.Tilemap;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

public class AmbitiousImpRoom extends SpecialRoom {

	@Override
	public int maxWidth() { return 9; }
	public int minWidth() { return 9; }
	public int maxHeight() { return 9; }
	public int minHeight() { return 9; }

	@Override
	public void paint(Level level) {

		Painter.fill( level, this, CellPlacement.ground(Terrain.EMPTY, Terrain.WALL_DECO) );
		Painter.fill( level, this, 1, CellPlacement.reset(Terrain.EMPTY) );

		Point c = center();

		Painter.set(level, c.x-2, c.y-2, CellPlacement.content(Terrain.REGION_DECO));
		Painter.set(level, c.x+2, c.y-2, CellPlacement.content(Terrain.REGION_DECO));
		Painter.set(level, c.x-2, c.y+2, CellPlacement.content(Terrain.REGION_DECO));
		Painter.set(level, c.x+2, c.y+2, CellPlacement.content(Terrain.REGION_DECO));

		Painter.set(level, c.x-3, c.y-3, CellPlacement.content(Terrain.WALL_DECO));
		Painter.set(level, c.x+3, c.y-3, CellPlacement.content(Terrain.WALL_DECO));
		Painter.set(level, c.x-3, c.y+3, CellPlacement.content(Terrain.WALL_DECO));
		Painter.set(level, c.x+3, c.y+3, CellPlacement.content(Terrain.WALL_DECO));

		Door entrance = entrance();
		Imp npc = new Imp();
		npc.pos = level.pointToCell(c);

		if (entrance.x == left || entrance.x == right){
			npc.pos += Random.IntRange(-1, 1)*level.width();
			npc.pos += entrance.x == left ? -2 : 2;
		} else if (entrance.y == top || entrance.y == bottom){
			npc.pos += Random.IntRange(-1, 1);
			npc.pos += level.width() * (entrance.y == top ? -2 : 2);
		}
		level.mobs.add( npc );

		Painter.drawInside(level, this, entrance, 1, CellPlacement.reset(Terrain.EMPTY));
		entrance.set( Door.Type.REGULAR );

		Painter.fill( level, left+1, top+3, 7, 3, CellPlacement.reset(Terrain.CUSTOM_DECO_EMPTY));
		Painter.fill( level, left+3, top+1, 3, 7, CellPlacement.reset(Terrain.CUSTOM_DECO_EMPTY));

		Carpet carpet = new Carpet();
		carpet.setRect(left+1, top+3, 7, 3);
		// 只保留十字形地毯的左右末端，中央 5×5 由任务专用图层绘制。
		for (int y = 0; y < 3; y++) for (int x = 1; x <= 5; x++) {
			carpet.overrideTile(x, y, Carpet.SKIP);
		}
		level.customTiles.add(carpet);

		carpet = new Carpet();
		carpet.setRect(left+3, top+1, 3, 7);
		for (int y = 1; y <= 5; y++) for (int x = 0; x < 3; x++) {
			carpet.overrideTile(x, y, Carpet.SKIP);
		}
		level.customTiles.add(carpet);
		// 特殊毯圈只占 5×5 边上的四段，四个基座角和中央 3×3 均不铺毯。
		for (int y = -2; y <= 2; y++) for (int x = -2; x <= 2; x++) {
			if (Math.max(Math.abs(x), Math.abs(y)) != 2 || (Math.abs(x) == 2 && Math.abs(y) == 2)) continue;
			CellContent fixedCarpet = new CellContent(CellContent.CARPET, level.region());
			fixedCarpet.properties(0, CellContent.EXPLOSION_BREAKABLE | CellContent.DISINTEGRATION_BREAKABLE
					| CellContent.LEAVES_EMBERS);
			level.cellAt(c.x + x + (c.y + y) * level.width()).addContent(fixedCarpet);
		}

		QuestEntrance vis = new QuestEntrance();
		vis.pos(c.x - 2, c.y - 2);
		level.customTiles.add(vis);

		EntranceBarrier vis2 = new EntranceBarrier();
		vis2.pos(c.x - 1, c.y - 1);
		level.customTiles.add(vis2);

		WallBanners vis3 = new WallBanners();
		vis3.pos(left+1, top);
		level.customTerrain.add(vis3);

		int entrancePos = level.pointToCell(c);

		level.transitions.add(new LevelTransition(level,
				entrancePos,
				LevelTransition.Type.BRANCH_EXIT,
				Dungeon.depth,
				Dungeon.branch + 1,
				LevelTransition.Type.BRANCH_ENTRANCE));
		Painter.set(level, entrancePos, CellPlacement.reset(Terrain.EXIT));

	}

	@Override
	public boolean canPlaceCharacter(Point p, Level l) {
		return false;
	}

	@Override
	public boolean canPlaceItem(Point p, Level l) {
		return false;
	}

	@Override
	public boolean canPlaceTrap(Point p) {
		return false;
	}

	@Override
	public boolean canPlaceGrass(Point p) {
		return Point.distance(p, center()) >= 5;
	}

	@Override
	public boolean canPlaceWater(Point p) {
		return Point.distance(p, center()) >= 5;
	}

	public static class QuestEntrance extends CustomTilemap {

		{
			texture = Assets.Environment.CITY_QUEST;

			tileW = tileH = 5;
		}

		final int TEX_WIDTH = 256;

		@Override
		public Tilemap create() {
			Tilemap v = super.create();
			v.map(mapSimpleImage(0, 0, TEX_WIDTH), 5);
			return v;
		}

		@Override
		public String name(int tileX, int tileY) {
			if (tileX == 0 || tileY == 0 || tileX == tileW - 1 || tileY == tileH - 1) {
				return (tileX == 0 || tileX == tileW - 1) && (tileY == 0 || tileY == tileH - 1)
						? null : Messages.get(Carpet.class, "name");
			}
			return Messages.get(this, "name");
		}

		@Override
		public String desc(int tileX, int tileY) {
			if (tileX == 0 || tileY == 0 || tileX == tileW - 1 || tileY == tileH - 1) {
				return (tileX == 0 || tileX == tileW - 1) && (tileY == 0 || tileY == tileH - 1)
						? null : Messages.get(Carpet.class, "desc");
			}
			return Messages.get(this, "desc");
		}

		@Override
		public Image image(int tileX, int tileY) {
			//no custom image-msg for corner tiles
			if ((tileX == 0 || tileX == tileW-1)
					&& (tileY == 0 || tileY == tileH-1)){
				return null;
			} else {
				return super.image(tileX, tileY);
			}
		}
	}

	public static class WallBanners extends CustomTilemap {
		{
			texture = Assets.Environment.CITY_QUEST;

			tileW = 7;
			tileH = 3;
		}

		private final int BANNER_1 = 80;
		private final int BANNER_2 = 81;
		private final int BANNER__BOTTOM = 82;

		@Override
		public void pos(int pos) {
			super.pos(pos);
		}

		@Override
		public Tilemap create() {
			Tilemap v = super.create();
			int[] data = new int[tileW*tileH];
			//up to five banners, which we place unless there's a door
			int cell = tileX + Dungeon.level.width()*tileY;

			if (!Dungeon.level.passable[cell+1]){
				data[1] = BANNER_1 + Random.Int(2);
				data[1+tileW] = BANNER__BOTTOM;
			}

			if (!Dungeon.level.passable[cell+3]) {
				data[3] = BANNER_1 + Random.Int(2);
				if (Dungeon.level.terrainAt(cell+3+Dungeon.level.width()) != Terrain.PEDESTAL) {
					data[3 + tileW] = BANNER__BOTTOM;
				}
			}

			if (!Dungeon.level.passable[cell+5]) {
				data[5] = BANNER_1 + Random.Int(2);
				data[5 + tileW] = BANNER__BOTTOM;
			}

			cell += Dungeon.level.width();

			if (!Dungeon.level.passable[cell]) {
				data[7] = BANNER_1 + Random.Int(2);
				data[7 + tileW] = BANNER__BOTTOM;
			}

			if (!Dungeon.level.passable[cell+6]) {
				data[13] = BANNER_1 + Random.Int(2);
				data[13 + tileW] = BANNER__BOTTOM;
			}

			v.map( data, tileW );
			return v;
		}

		@Override
		public Image image(int tileX, int tileY) {
			return null;
		}
	}

	public static class EntranceBarrier extends CustomTilemap {
		{
			texture = Assets.Environment.CITY_QUEST;

			tileW = tileH = 3;
		}

		final int TEX_WIDTH = 256;

		@Override
		public Tilemap create() {
			//largely a copy of super method, so that we can change alpha on update
			if (vis != null && vis.alive) vis.killAndErase();
			vis = new Tilemap(texture, new TextureFilm( texture, SIZE, SIZE )){
				@Override
				protected NoosaScript script() {
					//allow lighting for custom tilemaps
					return NoosaScript.get();
				}

				@Override
				public void update() {
					alpha(0.3f + 0.3f*(float)Math.sin(Game.timeTotal));
					super.update();
				}
			};
			// 地形刷新可能在绘制前重建光幕，首帧也要接上当前亮度，避免以默认全不透明闪一下。
			vis.alpha(0.3f + 0.3f*(float)Math.sin(Game.timeTotal));
			vis.x = tileX*SIZE;
			vis.y = tileY*SIZE;
			vis.map(mapSimpleImage(5, 1, TEX_WIDTH), 3);
			return vis;
		}

		@Override
		public Image image(int tileX, int tileY) {
			return null;
		}
	}
}
