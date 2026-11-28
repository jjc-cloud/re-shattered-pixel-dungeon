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
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class CirclePitRoom extends CircularCaveRoom {

	@Override
	public void paint(Level level) {
		paintFloor(level);
		paintEntrances(level);
		Painter.fillEllipse(level, this, 3, CellPlacement.reset(Terrain.CHASM));

		Point center = center();
		ArrayList<Point> anchors = new ArrayList<>();
		for (int offset = -2; offset <= 2; offset++) {
			anchors.add(new Point(left, center.y + offset));
			anchors.add(new Point(right, center.y + offset));
			anchors.add(new Point(center.x + offset, top));
			anchors.add(new Point(center.x + offset, bottom));
		}
		anchors.removeAll(connected.values());
		// 架构从外墙内侧的第一格接出，外墙本身仍然封闭。
		Point start = pointInside(Random.element(anchors), 1);
		Painter.drawLine(level, start, center, CellPlacement.reset(Terrain.EMPTY, Terrain.REGION_DECO_ALT));
	}
}
