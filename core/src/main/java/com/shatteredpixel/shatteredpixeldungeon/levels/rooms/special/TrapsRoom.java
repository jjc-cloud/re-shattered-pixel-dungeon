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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLevitation;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.CellPlacement;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.DisintegrationTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ExplosiveTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.FlashingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.FlockTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GrimTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GrippingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.PoisonDartTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.TeleportationTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.WarpingTrap;
import com.watabou.utils.Point;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

public class TrapsRoom extends SpecialRoom {

	@Override
	public int minWidth() { return usesCaveLayout() ? 9 : 6; }
	@Override
	public int maxWidth() { return usesCaveLayout() ? 11 : 8; }

	@Override
	public int minHeight() { return minWidth(); }
	@Override
	public int maxHeight() { return maxWidth(); }

	@Override
	public int maxConnections(int direction) {
		return usesCaveLayout() && direction == ALL ? 4 : super.maxConnections(direction);
	}

	@Override
	public boolean canPlaceTrap(Point p) {
		return !usesCaveLayout() && super.canPlaceTrap(p);
	}

	private boolean usesCaveLayout() {
		return Dungeon.branch == 0 && Dungeon.depth >= 11 && Dungeon.depth <= 14;
	}

	@Override
	public void paint( Level level ) {
		 
		Painter.fill( level, this, CellPlacement.ground(Terrain.EMPTY, Terrain.WALL) );

		Class<? extends Trap> trapClass;
		switch (Random.Int(4)){
			case 0:
				trapClass = null;
				break;
			default:
				trapClass = Random.oneOf(levelTraps[Dungeon.depth/5]);
				break;
		}

		CellPlacement hazard = trapClass == null ? CellPlacement.reset(Terrain.CHASM)
				: CellPlacement.reset(Terrain.EMPTY, Terrain.TRAP);
		boolean caveLayout = usesCaveLayout();
		int x = -1;
		int y = -1;
		if (caveLayout) {
			Painter.fill(level, this, 1, CellPlacement.reset(Terrain.EMPTY));
			Point center = center();
			x = center.x;
			y = center.y;
			Painter.fill(level, this, 2, hazard);
			Painter.set(level, center, CellPlacement.reset(Terrain.PEDESTAL));
			for (Door door : connected.values()) door.set(Door.Type.REGULAR);
		} else {
			Painter.fill(level, this, 1, hazard);
			Door door = entrance();
			door.set(Door.Type.REGULAR);
			CellPlacement lastRow = CellPlacement.reset(trapClass == null ? Terrain.CHASM : Terrain.EMPTY);
			if (door.x == left || door.x == right) {
				x = door.x == left ? right - 1 : left + 1;
				y = top + height() / 2;
				Painter.fill(level, x, top + 1, 1, height() - 2, lastRow);
			} else if (door.y == top || door.y == bottom) {
				x = left + width() / 2;
				y = door.y == top ? bottom - 1 : top + 1;
				Painter.fill(level, left + 1, y, width() - 2, 1, lastRow);
			}
		}

		for(Point p : getPoints()) {
			int cell = level.pointToCell(p);
			if (level.hasTerrain(cell, Terrain.TRAP)){
				level.setTrap(Reflection.newInstance(trapClass).reveal(), cell);
			}
		}
		
		int pos = x + y * level.width();
		if (!caveLayout) {
			if (Random.Int(3) != 0) {
				Painter.set(level, pos, CellPlacement.reset(Terrain.PEDESTAL));
			} else if (trapClass == null) {
				Painter.set(level, pos, CellPlacement.reset(Terrain.EMPTY));
			}
		}
		level.drop( prize( level ), pos ).type = Heap.Type.CHEST;
		level.addItemToSpawn( new PotionOfLevitation() );
	}
	
	private static Item prize( Level level ) {

		Item prize;

		//67% chance for prize item
		if (Random.Int(3) != 0){
			prize = level.findPrizeItem();
			if (prize != null)
				return prize;
		}
		
		//1 floor set higher in probability, never cursed
		if (Random.Int(2) == 0) {
			prize = Generator.randomWeapon((Dungeon.depth / 5) + 1);
			if (((Weapon)prize).hasCurseEnchant()){
				((Weapon) prize).enchant(null);
			}
		} else {
			prize = Generator.randomArmor((Dungeon.depth / 5) + 1);
			if (((Armor)prize).hasCurseGlyph()){
				((Armor) prize).inscribe(null);
			}
		}
		prize.cursed = false;
		prize.cursedKnown = true;

		//33% chance for an extra update.
		if (Random.Int(3) == 0){
			prize.upgrade();
		}
		
		return prize;
	}

	@SuppressWarnings("unchecked")
	private static Class<?extends Trap>[][] levelTraps = new Class[][]{
			//sewers
			{GrippingTrap.class, TeleportationTrap.class, FlockTrap.class},
			//prison
			{PoisonDartTrap.class, GrippingTrap.class, ExplosiveTrap.class},
			//caves
			{PoisonDartTrap.class, FlashingTrap.class, ExplosiveTrap.class},
			//city
			{WarpingTrap.class, FlashingTrap.class, DisintegrationTrap.class},
			//halls, muahahahaha
			{GrimTrap.class}
	};
}
