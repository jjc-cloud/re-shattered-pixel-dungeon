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

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.DamageType;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor.Glyph;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite.Glowing;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;
import com.watabou.utils.Bundlable;

import java.util.ArrayList;

public class Viscosity extends Glyph {
	
	private static ItemSprite.Glowing PURPLE = new ItemSprite.Glowing( 0x8844CC );
	
	@Override
	public int proc( Armor armor, Char attacker, Char defender, int damage ) {

		//we use a tracker so that this glyph can apply after armor
		Buff.affect(defender, ViscosityTracker.class).level = armor.buffedLvl();

		return damage;
		
	}

	@Override
	public Glowing glowing() {
		return PURPLE;
	}

	public static class ViscosityTracker extends Buff {

		{
			actPriority = Actor.VFX_PRIO;
		}

		private int level = 0;

		public int deferDamage(int dmg, Char attacker, Object origin, DamageType type){
			//account for icon stomach (just skip the glyph)
			if (target.buff(Talent.WarriorFoodImmunity.class) != null){
				return dmg;
			}

			int level = Math.max( 0, this.level );

			float percent = (level+1)/(float)(level+6);
			percent *= genericProcChanceMultiplier(target);

			int amount;
			if (percent > 1f){
				dmg = Math.round(dmg / percent);
				amount = dmg;
			} else {
				amount = (int)Math.ceil(dmg * percent);
			}

			if (amount > 0){
				DeferedDamage deferred = Buff.affect( target, DeferedDamage.class );
				deferred.extend(amount, attacker, origin, type);

				target.sprite.showStatus( CharSprite.WARNING, Messages.get(Viscosity.class, "deferred", amount) );
			}

			return dmg - amount;
		}

		@Override
		public boolean act() {
			detach();
			return true;
		}
	};
	
	public static class DeferedDamage extends Buff implements Buff.DOTbuff {
		
		{
			type = buffType.NEGATIVE;
		}
		
		protected int damage = 0;
		private final ArrayList<SourceDebt> sources = new ArrayList<>();
		
		private static final String DAMAGE	= "damage";
		private static final String SOURCES = "sources";
		
		@Override
		public void storeInBundle( Bundle bundle ) {
			super.storeInBundle( bundle );
			bundle.put( DAMAGE, damage );
			bundle.put(SOURCES, sources);
			
		}
		
		@Override
		public void restoreFromBundle( Bundle bundle ) {
			super.restoreFromBundle( bundle );
			damage = bundle.getInt( DAMAGE );
			sources.clear();
			for (Bundlable source : bundle.getCollection(SOURCES)) sources.add((SourceDebt) source);
		}
		
		public void extend(float damage) {
			extend(damage, null, this, DamageType.SPECIAL);
		}

		public void extend(float damage, Char attacker, Object origin, DamageType type) {
			int amount = (int) damage;
			if (amount <= 0) return;
			if (this.damage == 0) postpone(TICK);
			this.damage += amount;
			if (target != null) target.needsIncomingDOTUpdate = true;
			int actorId = attacker == null ? -1 : attacker.id();
			Class<?> effect = Char.damageSourceClass(origin);
			for (SourceDebt debt : sources) {
				if (debt.actor == actorId && debt.effect == effect && debt.type == type) {
					debt.damage += amount;
					return;
				}
			}
			SourceDebt debt = new SourceDebt();
			debt.actor = actorId;
			debt.effect = effect;
			debt.type = type;
			debt.damage = amount;
			sources.add(debt);
		}

		private void settleTick(int tickDamage) {
			int remainingDamage = damage;
			int remainingTick = tickDamage;
			for (SourceDebt debt : new ArrayList<>(sources)) {
				if (remainingTick <= 0 || remainingDamage <= 0 || !target.isAlive()) break;
				int share = (int) ((long) remainingTick * debt.damage / remainingDamage);
				remainingDamage -= debt.damage;
				remainingTick -= share;
				debt.damage -= share;
				Actor actor = debt.actor < 0 ? null : Actor.findById(debt.actor);
				if (share > 0 && (!(actor instanceof Char) || !((Char) actor).blocksDamageDomain(debt.type))) {
					target.damageTransferred(share, this, debt.effect, debt.type);
				}
			}
			sources.removeIf(debt -> debt.damage <= 0);
			if (remainingTick > 0 && target.isAlive()) target.damage(remainingTick, this);
		}

		@Override
		public int icon() {
			return BuffIndicator.DEFERRED;
		}

		@Override
		public String iconTextDisplay() {
			return Integer.toString(damage);
		}
		
		@Override
		public boolean act() {
			if (target.isAlive()) {

				int damageThisTick = Math.max(1, (int)(damage*0.1f));
				settleTick(damageThisTick);
				if (target == Dungeon.hero && !target.isAlive()) {

					Badges.validateDeathFromFriendlyMagic();

					Dungeon.fail( this );
					GLog.n( Messages.get(this, "ondeath") );
				}
				spend( TICK );

				damage -= damageThisTick;
				if (damage <= 0) {
					detach();
				}
				
			} else {
				
				detach();
				
			}

			target.needsIncomingDOTUpdate = true;
			return true;
		}

		@Override
		public void detach() {
			target.needsIncomingDOTUpdate = true;
			super.detach();
		}

		@Override
		public String desc() {
			return Messages.get(this, "desc", damage);
		}

		@Override
		public int totalIncomingDMG() {
			return damage;
		}
	}

	public static class SourceDebt implements Bundlable {
		private int actor;
		private Class effect;
		private DamageType type;
		private int damage;

		@Override
		public void storeInBundle(Bundle bundle) {
			bundle.put("actor", actor);
			bundle.put("effect", effect);
			bundle.put("type", type);
			bundle.put("damage", damage);
		}

		@Override
		public void restoreFromBundle(Bundle bundle) {
			actor = bundle.getInt("actor");
			effect = bundle.getClass("effect");
			type = bundle.getEnum("type", DamageType.class);
			damage = bundle.getInt("damage");
		}
	}
}
