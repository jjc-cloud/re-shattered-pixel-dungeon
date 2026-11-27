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

package com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Degrade;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hex;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicalSleep;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Petrification;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vulnerable;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Weakness;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.ShadowClone;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.ArmoredStatue;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.PrismaticImage;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;

import java.util.HashSet;

public class AntiMagic extends Armor.Glyph {

	private static ItemSprite.Glowing TEAL = new ItemSprite.Glowing( 0x88EEFF );
	
	public static final HashSet<Class> STATUS_IMMUNITIES = new HashSet<>();
	static {
		STATUS_IMMUNITIES.add( MagicalSleep.class );
		STATUS_IMMUNITIES.add( Charm.class );
		STATUS_IMMUNITIES.add( Weakness.class );
		STATUS_IMMUNITIES.add( Vulnerable.class );
		STATUS_IMMUNITIES.add( Hex.class );
		STATUS_IMMUNITIES.add( Degrade.class );
		STATUS_IMMUNITIES.add( Petrification.class );

		STATUS_IMMUNITIES.add( ScrollOfTeleportation.class );
	}
	
	@Override
	public int proc(Armor armor, Char attacker, Char defender, int damage) {
		//no proc effect, triggers in Char.damage
		return damage;
	}
	
	public static int drRoll( Char owner, int level ){
		if (level == -1) return 0;

		if (owner instanceof ArmoredStatue) {
			Armor armor = ((ArmoredStatue) owner).armor();
			return armor == null ? 0 : armor.drRoll(owner);
		}
		if (owner instanceof DriedRose.GhostHero) {
			Armor armor = ((DriedRose.GhostHero) owner).armor();
			return armor == null ? 0 : armor.drRoll(owner);
		}

		Hero hero;
		if (owner instanceof Hero) {
			hero = (Hero) owner;
		} else if (owner instanceof PrismaticImage || owner instanceof ShadowClone.ShadowAlly) {
			hero = Dungeon.hero;
		} else {
			return 0;
		}
		if (hero == null || hero.subClass == HeroSubClass.BERSERKER || hero.belongings.armor() == null) return 0;
		int defense = hero.belongings.armor().drRoll(hero);
		if (owner instanceof ShadowClone.ShadowAlly) {
			defense = Math.round(0.12f * hero.pointsInTalent(Talent.CLONED_ARMOR) * defense);
		}
		return defense;
	}

	@Override
	public ItemSprite.Glowing glowing() {
		return TEAL;
	}

}
