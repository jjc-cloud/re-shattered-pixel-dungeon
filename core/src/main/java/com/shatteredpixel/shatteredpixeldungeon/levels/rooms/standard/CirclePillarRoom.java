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

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.CellPlacement;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.LinkedHashMap;

public class CirclePillarRoom extends CircularCaveRoom {

	@Override
	public float[] sizeCatProbs() {
		return new float[]{0, 3, 1};
	}

	@Override
	public void paint(Level level) {
		paintFloor(level);
		LinkedHashMap<BitSet, BitSet> candidates = pillarLayouts(level);
		paintEntrances(level);

		int count = Random.IntRange(2, 3);
		ArrayList<BitSet> order = new ArrayList<>();
		ArrayList<BitSet> crosses = new ArrayList<>();
		for (BitSet pillar : candidates.keySet()) {
			// 三乘三的椭圆只保留中心和四个正交格。
			(pillar.cardinality() == 5 ? crosses : order).add(pillar);
		}
		Random.shuffle(order);
		BitSet layout = new BitSet();

		search:
		for (int i = 0; i < order.size(); i++) {
			BitSet first = order.get(i);
			BitSet firstClearance = candidates.get(first);
			for (int j = i + 1; j < order.size(); j++) {
				BitSet second = order.get(j);
				if (firstClearance.intersects(second)) continue;

				// 先保留一组两柱布局，空间允许时再加第三根。
				if (layout.isEmpty()) {
					layout.or(first);
					layout.or(second);
				}
				if (count == 2) break search;

				BitSet secondClearance = candidates.get(second);
				for (int k = j + 1; k < order.size(); k++) {
					BitSet third = order.get(k);
					if (firstClearance.intersects(third) || secondClearance.intersects(third)) continue;
					layout.clear();
					layout.or(first);
					layout.or(second);
					layout.or(third);
					break search;
				}
			}
		}

		// 能摆下两根较大的岩柱时，不为补第三根而使用十字柱。
		if (layout.isEmpty() && !order.isEmpty()) {
			layout.or(order.get(0));
			Random.shuffle(crosses);
			fallback:
			for (BitSet pillar : order) {
				BitSet clearance = candidates.get(pillar);
				for (BitSet cross : crosses) {
					if (clearance.intersects(cross)) continue;
					layout.clear();
					layout.or(pillar);
					layout.or(cross);
					break fallback;
				}
			}
		}

		int roomWidth = width();
		CellPlacement wall = CellPlacement.content(Terrain.WALL);
		for (int cell = layout.nextSetBit(0); cell >= 0; cell = layout.nextSetBit(cell + 1)) {
			Painter.set(level, left + cell % roomWidth, top + cell / roomWidth, wall);
		}
	}

	private LinkedHashMap<BitSet, BitSet> pillarLayouts(Level level) {
		int roomWidth = width();
		int roomHeight = height();
		BitSet interior = new BitSet(roomWidth * roomHeight);
		for (int y = 1; y < roomHeight - 1; y++) {
			for (int x = 1; x < roomWidth - 1; x++) {
				int cell = left + x + (top + y) * level.width();
				// 岩柱与外壁之间留出绕行空间。
				if (level.terrainAt(cell) == Terrain.EMPTY && level.terrainAt(cell - 1) == Terrain.EMPTY
						&& level.terrainAt(cell + 1) == Terrain.EMPTY && level.terrainAt(cell - level.width()) == Terrain.EMPTY
						&& level.terrainAt(cell + level.width()) == Terrain.EMPTY) {
					interior.set(x + y * roomWidth);
				}
			}
		}

		LinkedHashMap<BitSet, BitSet> candidates = new LinkedHashMap<>();
		int maxDiameter = 1 + Math.min(roomWidth, roomHeight) / 3;
		int minDiameter = Math.max(3, maxDiameter - 2);
		for (int w = minDiameter; w <= maxDiameter; w++) {
			for (int h = Math.max(minDiameter, w - 1); h <= Math.min(maxDiameter, w + 1); h++) {
				if (Math.min(w, h) * 5 < Math.max(w, h) * 4) continue;
				ArrayList<Integer> footprint = new ArrayList<>();
				// 向内收半格直径，使三格宽的小岩柱也有清晰的圆角。
				for (int dy = 0; dy < h; dy++) {
					for (int dx = 0; dx < w; dx++) {
						double nx = (2.0 * dx + 1 - w) / (w - 0.5);
						double ny = (2.0 * dy + 1 - h) / (h - 0.5);
						if (nx * nx + ny * ny <= 1) footprint.add(dx + dy * roomWidth);
					}
				}

				for (int y = 2; y + h <= roomHeight - 2; y++) {
					for (int x = 2; x + w <= roomWidth - 2; x++) {
						int origin = x + y * roomWidth;
						BitSet pillar = new BitSet(roomWidth * roomHeight);
						for (int offset : footprint) {
							int cell = origin + offset;
							if (interior.get(cell)) pillar.set(cell);
						}
						if (pillar.cardinality() != footprint.size()) continue;

						BitSet clearance = new BitSet(roomWidth * roomHeight);
						for (int offset : footprint) {
							int cell = origin + offset;
							for (int row = cell - roomWidth; row <= cell + roomWidth; row += roomWidth) {
								clearance.set(row - 1, row + 2);
							}
						}
						candidates.put(pillar, clearance);
					}
				}
			}
		}
		return candidates;
	}
}
