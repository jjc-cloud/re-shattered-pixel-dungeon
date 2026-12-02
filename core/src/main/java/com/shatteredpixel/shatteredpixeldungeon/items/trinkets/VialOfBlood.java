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

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.Bundle;

public class VialOfBlood extends Trinket {

	{
		image = ItemSpriteSheet.BLOOD_VIAL;
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			int level = Math.min(3, buffedLvl());
			return Messages.get(this, "stats_desc", maxStoragePercent(level), storedHealing, healPerHit(level));
		} else {
			return Messages.get(this, "typical_stats_desc", maxStoragePercent(0), healPerHit(0));
		}
	}

	private int storedHealing;

	public static void storeHealing(Hero hero, int amount){
		VialOfBlood vial = hero.belongings.getItem(VialOfBlood.class);
		if (vial != null && amount > 0){
			int tier = Math.min(3, vial.buffedLvl());
			vial.storedHealing = Math.min(hero.HT * maxStoragePercent(tier) / 100, vial.storedHealing + amount);
		}
	}

	public static void releaseHealing(Hero hero){
		VialOfBlood vial = hero.belongings.getItem(VialOfBlood.class);
		if (vial == null || vial.storedHealing <= 0) return;

		int tier = Math.min(3, vial.buffedLvl());
		vial.storedHealing = Math.min(vial.storedHealing, hero.HT * maxStoragePercent(tier) / 100);
		int heal = Math.min(Math.min(vial.storedHealing, hero.HT - hero.HP), healPerHit(tier));
		hero.HP += heal;
		vial.storedHealing -= heal;
	}

	@Override
	public void storeInBundle(Bundle bundle){
		super.storeInBundle(bundle);
		bundle.put("stored_healing", storedHealing);
	}

	@Override
	public void restoreFromBundle(Bundle bundle){
		super.restoreFromBundle(bundle);
		storedHealing = bundle.getInt("stored_healing");
	}

	private static int maxStoragePercent(int level){
		return 25 * (level + 1);
	}

	private static int healPerHit(int level){
		return (level + 1) / 2 + 1;
	}
}
