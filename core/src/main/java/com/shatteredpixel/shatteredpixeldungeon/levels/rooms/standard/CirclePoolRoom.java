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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Piranha;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.CellPlacement;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class CirclePoolRoom extends CircularCaveRoom {

	@Override
	public boolean canPlaceWater(Point p) {
		return false;
	}

	@Override
	public boolean canPlaceGrass(Point p) {
		return false;
	}

	@Override
	public boolean canPlaceTrap(Point p) {
		return false;
	}

	@Override
	public boolean canPlaceCharacter(Point p, Level level) {
		return super.canPlaceCharacter(p, level) && !level.hasTerrain(level.pointToCell(p), Terrain.WATER);
	}

	@Override
	public void paint(Level level) {
		paintFloor(level);
		paintEntrances(level);
		Painter.fillEllipse(level, this, 3, CellPlacement.reset(Terrain.EMPTY, Terrain.WATER));

		ArrayList<Integer> water = new ArrayList<>();
		int width = level.width();
		for (int y = top + 1; y < bottom; y++) {
			for (int x = left + 1; x < right; x++) {
				int cell = x + y * width;
				if (!level.hasTerrain(cell, Terrain.WATER)) continue;
				water.add(cell);
				// 补齐水域周围两格的陆地，斜角也留出食人鱼够不到的外圈。
				for (int dy = -2; dy <= 2; dy++) {
					for (int dx = -2; dx <= 2; dx++) {
						level.cellAt(cell + dx + dy * width).removeTerrain(Terrain.WALL);
					}
				}
			}
		}
		for (int y = top + 1; y < bottom; y++) {
			for (int x = left + 1; x < right; x++) {
				int cell = x + y * width;
				if (level.terrainAt(cell) == Terrain.EMPTY) {
					level.cellAt(cell).place(Random.Int(3) == 0 ? Terrain.GRASS : Terrain.HIGH_GRASS);
				}
			}
		}

		for (int i = 0; i < 3; i++) {
			if (Random.Int(5) == 0 && !water.isEmpty()) {
				Piranha piranha = Piranha.random();
				piranha.pos = water.remove(Random.Int(water.size()));
				level.mobs.add(piranha);
			}
		}
	}
}
