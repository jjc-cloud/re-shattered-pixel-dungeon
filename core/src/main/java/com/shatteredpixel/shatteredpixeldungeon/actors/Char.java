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

package com.shatteredpixel.shatteredpixeldungeon.actors;

import com.shatteredpixel.shatteredpixeldungeon.mechanics.FrozenAttack;
import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.StormCloud;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.ToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WaterVapor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AcuteHearing;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Adrenaline;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ArcaneArmor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AscensionChallenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barkskin;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Berserk;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bless;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Cripple;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Daze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.DamageDomain;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Doom;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Dread;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FireImbue;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Petrification;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FrostImbue;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Fury;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Haste;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.HearingLoss;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hex;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invulnerability;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LifeLink;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LostInventory;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicalSleep;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Momentum;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MonkEnergy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Ooze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Preparation;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ShieldBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Sleep;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Slow;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SnipersMark;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Speed;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Stamina;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vertigo;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vulnerable;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Weakness;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.cleric.PowerOfMany;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.Challenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.DeathMark;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.warrior.Endure;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.AuraOfProtection;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.BeamingRay;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.GuidingLight;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.LifeLinkSpell;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.ShieldOfLight;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Brute;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Skeleton;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.MirrorImage;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.PrismaticImage;
import com.shatteredpixel.shatteredpixeldungeon.effects.ElectrifiedDeath;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;
import com.shatteredpixel.shatteredpixeldungeon.effects.Splash;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.WishingRing;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.curses.Bulk;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.AntiMagic;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Brimstone;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Flow;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Obfuscation;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Swiftness;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfCleansing;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.Pickaxe;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfSpellpower;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRetribution;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfChallenge;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPsionicBlast;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.FerretTuft;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Kinetic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Vorpal;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.melee.Sickle;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MagicMissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Door;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GeyserTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GrimTrap;
import com.shatteredpixel.shatteredpixeldungeon.messages.Languages;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Earthroot;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MobSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.AttackIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.TargetHealthIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.BArray;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;

public abstract class Char extends Actor {
	
	public int pos = 0;

	protected boolean occupiesCell(int cell) {
		return pos == cell;
	}

	protected synchronized boolean blocksAction() {
		for (Buff buff : buffs) {
			if (buff.blocksAction()) return true;
		}
		return false;
	}
	
	public CharSprite sprite;
	
	public int HT;
	public int HP;
	
	protected float baseSpeed	= 1;
	protected PathFinder.Path path;

	public int paralysed	    = 0;
	public boolean rooted		= false;
	public boolean flying		= false;
	public int invisible		= 0;

	//these are relative to the hero
	public enum Alignment{
		ENEMY,
		NEUTRAL,
		ALLY
	}
	public Alignment alignment;
	
	public int viewDistance	= 8;
	
	public boolean[] fieldOfView = null;
	
	private LinkedHashSet<Buff> buffs = new LinkedHashSet<>();
	
	@Override
	protected boolean act() {
		if (fieldOfView == null || fieldOfView.length != Dungeon.level.length()){
			fieldOfView = new boolean[Dungeon.level.length()];
		}
		Dungeon.level.updateFieldOfView( this, fieldOfView );

		//throw any items that are on top of an immovable char
		if (properties().contains(Property.IMMOVABLE)){
			throwItems();
		}
		return false;
	}

	protected void throwItems(){
		Heap heap = Dungeon.level.heaps.get( pos );
		if (heap != null && heap.type == Heap.Type.HEAP
				&& !(heap.peek() instanceof Tengu.BombAbility.BombItem)
				&& !(heap.peek() instanceof Tengu.ShockerAbility.ShockerItem)) {
			ArrayList<Integer> candidates = new ArrayList<>();
			for (int n : PathFinder.NEIGHBOURS8){
				if (Dungeon.level.passable[pos+n]){
					candidates.add(pos+n);
				}
			}
			if (!candidates.isEmpty()){
				Dungeon.level.drop( heap.pickUp(), Random.element(candidates) ).sprite.drop( pos );
			}
		}
	}

	public String name(){
		return Messages.get(this, "name");
	}

	public boolean canInteract(Char c){
		if (Dungeon.level.adjacent( pos, c.pos )){
			return true;
		} else if (c instanceof Hero && ((Hero)c).escapePlanInRange(this)){
			return true;
		} else if (c instanceof Hero
				&& alignment == Alignment.ALLY
				&& !hasProp(this, Property.IMMOVABLE)
				&& Dungeon.level.distance(pos, c.pos) <= 2*Dungeon.hero.pointsInTalent(Talent.ALLY_WARP)){
			return true;
		} else {
			return false;
		}
	}
	
	//swaps places by default
	public boolean interact(Char c){

		//don't allow char to swap onto hazard unless they're flying
		//you can swap onto a hazard though, as you're not the one instigating the swap
		if (!Dungeon.level.passable[pos] && !c.flying){
			return true;
		}

		//can't swap into a space without room
		if (properties().contains(Property.LARGE) && !Dungeon.level.openSpace[c.pos]
			|| c.properties().contains(Property.LARGE) && !Dungeon.level.openSpace[pos]){
			return true;
		}

		//can't swap or ally warp if either char is immovable
		if (hasProp(this, Property.IMMOVABLE) || hasProp(c, Property.IMMOVABLE)){
			return true;
		}

		boolean mirrorSwap = c == Dungeon.hero && this instanceof MirrorImage
				&& Dungeon.hero.pointsInTalent(Talent.MULTIPLE_EXISTENCE) >= 2;
		boolean escapeSwap = c == Dungeon.hero && Dungeon.hero.escapePlanInRange(this);
		if (escapeSwap && !Dungeon.hero.selectEscapePlanTarget(this)){
			GLog.w(Messages.get(Talent.class, "escape_plan.one_target"));
			return true;
		}

		//warp instantly with allies, mirrors, or the selected escape-plan target
		if (c == Dungeon.hero && (Dungeon.hero.hasTalent(Talent.ALLY_WARP) || mirrorSwap || escapeSwap)){
			warpWith(c, escapeSwap);
			return true;
		}

		//can't swap places if one char has restricted movement
		if (paralysed > 0 || c.paralysed > 0 || rooted || c.rooted
				|| buff(Vertigo.class) != null || c.buff(Vertigo.class) != null){
			return true;
		}

		//we do a little raw position shuffling here so that the characters are never
		// on the same cell when logic such as occupyCell() is triggered
		int oldPos = pos;
		int newPos = c.pos;
		c.pos = oldPos;
		moveSprite( oldPos, newPos );
		move( newPos );

		c.pos = newPos;
		c.sprite.move( newPos, oldPos );
		c.move( oldPos );
		
		c.spend( 1 / c.speed() );

		if (c == Dungeon.hero){
			if (Dungeon.hero.subClass == HeroSubClass.FREERUNNER){
				Buff.affect(Dungeon.hero, Momentum.class).gainStack();
			}
			Dungeon.hero.justMoved = true;

			Dungeon.hero.busy();
		}
		
		return true;
	}
	
	private void warpWith(Char other, boolean escapeSwap) {
		PathFinder.buildDistanceMap(other.pos, BArray.or(Dungeon.level.passable, Dungeon.level.avoid, null));
		if (PathFinder.distance[pos] == Integer.MAX_VALUE) return;

		int oldPos = pos;
		int newPos = other.pos;
		pos = newPos;
		other.pos = oldPos;
		ScrollOfTeleportation.appear(this, newPos);
		ScrollOfTeleportation.appear(other, oldPos);
		if (escapeSwap && this instanceof Mob) {
			AttackIndicator.target(this);
		}
		Dungeon.observe();
		GameScene.updateFog();
	}

	protected boolean moveSprite( int from, int to ) {
		boolean animate = sprite.parent != null && sprite.isVisible()
				&& (Dungeon.level.heroFOV[from] || Dungeon.level.heroFOV[to]);
		//听觉影像跟随原精灵，感知范围内也必须播放移动补间与行走动画。
		if (!animate && sprite.parent != null && this instanceof Mob && Dungeon.hero != null
				&& Dungeon.hero.buff(HearingLoss.class) == null) {
			int hearingRange = Dungeon.hero.buff(AcuteHearing.class) != null ? AcuteHearing.DISTANCE : -1;
			int keenHearing = ((Mob) this).state == ((Mob) this).SLEEPING ? 0 : Dungeon.hero.pointsInTalent(Talent.KEEN_HEARING);
			if (keenHearing > 0) hearingRange = Math.max(hearingRange, 2 + keenHearing);
			animate = hearingRange >= 0 && Math.min(Dungeon.level.distance(Dungeon.hero.pos, from),
					Dungeon.level.distance(Dungeon.hero.pos, to)) <= hearingRange;
		}

		if (animate) {
			sprite.move(from, to);
		} else {
			sprite.showWaterRipple(from);
			sprite.turnTo(from, to);
			sprite.place(to);
		}
		return true;
	}

	public void hitSound( float pitch ){
		Sample.INSTANCE.play(Assets.Sounds.HIT, 1, pitch);
	}

	public boolean blockSound( float pitch ) {
		return false;
	}
	
	protected static final String POS       = "pos";
	protected static final String PREV_POS  = "prev_pos";
	protected static final String TAG_HP    = "HP";
	protected static final String TAG_HT    = "HT";
	protected static final String TAG_SHLD  = "SHLD";
	protected static final String BUFFS	    = "buffs";
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		
		super.storeInBundle( bundle );
		
		bundle.put( POS, pos );
		bundle.put( PREV_POS, previousPos );
		bundle.put( TAG_HP, HP );
		bundle.put( TAG_HT, HT );
		bundle.put( BUFFS, buffs );
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		
		super.restoreFromBundle( bundle );
		
		pos = bundle.getInt( POS );
		previousPos = bundle.getInt( PREV_POS );
		HP = bundle.getInt( TAG_HP );
		HT = bundle.getInt( TAG_HT );
		
		for (Bundlable b : bundle.getCollection( BUFFS )) {
			if (b != null) {
				((Buff)b).attachTo( this );
			}
		}
	}

	final public boolean attack( Char enemy ){
		return attack(enemy, 1f, 0f, 1f);
	}
	
	public boolean attack( Char enemy, float dmgMulti, float dmgBonus, float accMulti ) {

		if (enemy == null) return false;
		// Lock in the target's neighbors before defense effects can add more.
		float bullyMultiplier = enemy.bullyDamageMultiplier(this);

		//交叉火力：英雄的近战/投掷攻击动作做出即触发，无论是否命中（法杖攻击在Wand处触发）；
		//除英雄外的任何单位每次攻击敌方单位也会叠加1层
		if (this == Dungeon.hero) {
			Talent.onCrossfireHeroAttack();
		} else if (Dungeon.hero != null
				&& enemy.alignment == Alignment.ENEMY){
			Talent.onCrossfireOtherAttack();
		}

		boolean visibleFight = Dungeon.level.heroFOV[pos] || Dungeon.level.heroFOV[enemy.pos];
		KindOfWeapon weapon = this instanceof Hero ? ((Hero) this).belongings.attackingWeapon() : null;
		MagicMissileWeapon magicWeapon = weapon instanceof MagicMissileWeapon ? (MagicMissileWeapon) weapon : null;

		if (enemy.isInvulnerable(magicWeapon != null ? magicWeapon.getClass() : getClass())) {
			if (enemy instanceof Hero) {
				((Hero) enemy).interrupt();
			}

			if (visibleFight) {
				enemy.sprite.showStatus( CharSprite.POSITIVE, Messages.get(this, "invulnerable") );

				Sample.INSTANCE.play(Assets.Sounds.HIT_PARRY, 1f, Random.Float(0.96f, 1.05f));
			}

			return false;
		}

		if (!hit(this, enemy, accMulti, false)) {
			if (hasProp(enemy, Property.OBJECT)) return false;
			if (enemy.sprite != null){
				if (hitMissIcon != -1){
					//dooking is a playful sound Ferrets can make, like low pitched chirping
					// I doubt this will translate, so it's only in English
					if (hitMissIcon == FloatingText.MISS_TUFT && Messages.lang() == Languages.ENGLISH && Random.Int(10) == 0) {
						enemy.sprite.showStatusWithIcon(CharSprite.NEUTRAL, "dooked", hitMissIcon);
					} else {
						enemy.sprite.showStatusWithIcon(CharSprite.NEUTRAL, enemy.defenseVerb(), hitMissIcon);
					}
					hitMissIcon = -1;
				} else {
					enemy.sprite.showStatus(CharSprite.NEUTRAL, enemy.defenseVerb());
				}
			}
			if (visibleFight) {
				//TODO enemy.defenseSound? currently miss plays for monks/crab even when they parry
				Sample.INSTANCE.play(Assets.Sounds.MISS);
			}
			return false;
		}

		Object source = magicWeapon != null ? magicWeapon : this;
		DamageType type = DamageType.ofSource(damageSourceClass(source), magicWeapon != null);
		if (type == DamageType.PHYSICAL && this instanceof Hero) {
			Hero hero = (Hero) this;
			if (hero.belongings.attackingWeapon() instanceof MissileWeapon && hero.subClass == HeroSubClass.SNIPER
					&& !Dungeon.level.adjacent(FrozenAttack.origin(hero), enemy.pos)) {
				type = DamageType.ARMOR_PIERCING_PHYSICAL;
			} else if (hero.buff(MonkEnergy.MonkAbility.UnarmedAbilityTracker.class) != null
					&& (hero.buff(MonkEnergy.MonkAbility.FlurryStrikeTracker.class) == null
					|| hero.buff(MonkEnergy.MonkAbility.FlurryEmpowerTracker.class) != null)) {
				type = DamageType.ARMOR_PIERCING_PHYSICAL;
			}
		}
		int dr = type == DamageType.PHYSICAL ? enemy.armorDamageReduction() : 0;

		Preparation prep = buff(Preparation.class);
		float dmg;
		if (prep != null){
			dmg = prep.damageRoll(this);
			if (this == Dungeon.hero && Dungeon.hero.hasTalent(Talent.BOUNTY_HUNTER)) {
				Buff.affect(Dungeon.hero, Talent.BountyHunterTracker.class, 0.0f);
			}
		} else {
			dmg = damageRoll();
		}
		dmg = dmg * dmgMulti + dmgBonus;

		GuidingLight.Illuminated illuminated = enemy.buff(GuidingLight.Illuminated.class);
		if (illuminated != null) {
			illuminated.detach();
			if (this == Dungeon.hero && Dungeon.hero.hasTalent(Talent.SEARING_LIGHT)){
				dmg += 1 + 2*Dungeon.hero.pointsInTalent(Talent.SEARING_LIGHT);
			}
			if (this != Dungeon.hero && Dungeon.hero.subClass == HeroSubClass.PRIEST){
				enemy.damageMagic(5+Dungeon.hero.lvl, GuidingLight.INSTANCE, Dungeon.hero);
			}
		}

		Berserk berserk = buff(Berserk.class);
		if (berserk != null) dmg = berserk.damageFactor(dmg);

		if (buff( Fury.class ) != null) {
			dmg *= 1.5f;
		}

		if (buff( PowerOfMany.PowerBuff.class) != null){
			BeamingRay.BeamingRayBoost boost = buff(BeamingRay.BeamingRayBoost.class);
			if (boost != null && boost.object == enemy.id()) {
				dmg *= 1.3f + 0.05f*Dungeon.hero.pointsInTalent(Talent.BEAMING_RAY);
			} else {
				dmg *= 1.25f;
			}
		}

		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			dmg *= buff.meleeDamageFactor();
		}

		dmg *= AscensionChallenge.statModifier(this);

		//friendly endure
		Endure.EndureTracker endure = buff(Endure.EndureTracker.class);
		if (endure != null) dmg = endure.damageFactor(dmg);

		if (buff(Weakness.class) != null) {
			dmg *= 0.67f;
		}

		// 命中攻击在防御触发前应用目标抗性，随后扣除护甲。转入 damageWithSource 时跳过这两步。
		float resistanceMultiplier = 1f - enemy.damageResistance(type, damageSourceClass(source));
		dmg *= resistanceMultiplier;

		//enemy endure
		endure = enemy.buff(Endure.EndureTracker.class);
		if (type != DamageType.TRUE && endure != null){
			dmg = endure.adjustDamageTaken(dmg);
		}

		if (type != DamageType.TRUE && enemy.buff(ScrollOfChallenge.ChallengeArena.class) != null){
			dmg *= 0.67f;
		}

		if (type != DamageType.TRUE && Dungeon.hero.alignment == enemy.alignment
				&& Dungeon.hero.buff(AuraOfProtection.AuraBuff.class) != null
				&& (Dungeon.level.distance(enemy.pos, Dungeon.hero.pos) <= 2 || enemy.buff(LifeLinkSpell.LifeLinkSpellBuff.class) != null)){
			dmg *= 0.9f - 0.1f*Dungeon.hero.pointsInTalent(Talent.AURA_OF_PROTECTION);
		}

		if (type != DamageType.TRUE && enemy.buff(MonkEnergy.MonkAbility.Meditate.MeditateResistance.class) != null){
			dmg *= 0.2f;
		}

		boolean attackDamageBlocked = blocksDamageDomain(type);
		int effectiveDamage = type == DamageType.TRUE ? Math.round(dmg)
				: enemy.defenseProc(this, attackDamageBlocked ? 0 : Math.round(dmg));
		if (attackDamageBlocked) effectiveDamage = Math.round(dmg);
		//do not trigger on-hit logic if defenseProc returned a negative value
		if (effectiveDamage >= 0) {
			effectiveDamage = Math.max(effectiveDamage - dr, 0);

			if (!attackDamageBlocked && type != DamageType.TRUE && enemy.buff(Viscosity.ViscosityTracker.class) != null) {
				effectiveDamage = enemy.buff(Viscosity.ViscosityTracker.class).deferDamage(effectiveDamage, this, source, type);
				enemy.buff(Viscosity.ViscosityTracker.class).detach();
			}

			//vulnerable specifically applies after armor reductions
			if (type != DamageType.TRUE && enemy.buff(Vulnerable.class) != null) {
				effectiveDamage *= 1.33f;
			}

			effectiveDamage = attackProc(enemy, effectiveDamage);
			if (resistanceMultiplier == 0f) effectiveDamage = 0;
		}
		if (visibleFight && (effectiveDamage > 0 || !enemy.blockSound(Random.Float(0.96f, 1.05f)))) {
			hitSound(Random.Float(0.87f, 1.15f));
		}

		// If the enemy is already dead, interrupt the attack.
		// This matters as defence procs can sometimes inflict self-damage, such as armor glyphs.
		if (!enemy.isAlive()){
			return true;
		}

		if (attackDamageBlocked) {
			enemy.resolveGrimDamage(this);
			effectiveDamage = 0;
		} else {
			effectiveDamage = enemy.damageWithSource(effectiveDamage, source, this, source,
					type, false, true, bullyMultiplier);
		}
		//按本次攻击的伤害积怒，护盾吸收与剩余生命值不影响积累。
		if (berserk != null) berserk.onAttackResolved(effectiveDamage);

		FireImbue fire = buff(FireImbue.class);
		if (fire != null) fire.proc(enemy);
		FrostImbue frost = buff(FrostImbue.class);
		if (frost != null) frost.proc(enemy);

		if (enemy.isAlive() && enemy.alignment != alignment && prep != null && prep.canKO(enemy)){
			enemy.HP = 0;
			for (Buff b : enemy.buffs(Brute.BruteRage.class)){
				b.detach();
			}
			if (!enemy.isAlive()) {
				enemy.die(this);
			} else {
				DeathMark.processFearTheReaper(enemy);
			}
			if (enemy.sprite != null) {
				enemy.sprite.showStatus(CharSprite.NEGATIVE, Messages.get(Preparation.class, "assassinated"));
			}
		}

		if (enemy.sprite != null) {
			enemy.sprite.bloodBurstA(sprite.center(), effectiveDamage);
			enemy.sprite.flash();
		}

		if (!enemy.isAlive() && visibleFight) {
			if (enemy == Dungeon.hero) {

				if (this == Dungeon.hero) {
					return true;
				}

				//自己召唤物致死的两条死因（闹乌龙、倒戈）在 Hero.reallyDie 里一并结算
				Dungeon.fail( this );
				GLog.n( Messages.capitalize(Messages.get(Char.class, "kill", name())) );

			} else if (this == Dungeon.hero) {
				GLog.i( Messages.capitalize(Messages.get(Char.class, "defeat", enemy.name())) );
			}
		}

		return true;
	}

	public static int INFINITE_ACCURACY = 1_000_000;
	public static int INFINITE_EVASION = 1_000_000;

	final public static boolean hit( Char attacker, Char defender, boolean magic ) {
		return hit(attacker, defender, magic ? 2f : 1f, magic);
	}

	public static boolean hit( Char attacker, Char defender, float accMulti, boolean magic ) {
		//攻击尝试本身就应中断动作，不能受“继续移动”对持续伤害的豁免影响。
		//放在命中结果之前，普通闪避、必定闪避和远程法术未命中均会生效。
		if (defender instanceof Hero){
			((Hero) defender).interrupt();
		}

		if (attacker instanceof Hero && attacker.buff(WishingRing.Unstoppable.class) != null) {
			hitMissIcon = -1;
			return true;
		}
		float acuStat = attacker.attackSkill( defender );
		float defStat = defender.defenseSkill( attacker );

		//invisible chars always hit (for the hero this is surprise attacking)
		if (attacker.invisible > 0 && attacker.canSurpriseAttack()){
			acuStat = INFINITE_ACCURACY;
		}

		if (defender.buff(MonkEnergy.MonkAbility.Focus.FocusBuff.class) != null){
			defStat = INFINITE_EVASION;
		}

		//if accuracy or evasion are large enough, treat them as infinite.
		//note that infinite evasion beats infinite accuracy
		if (defStat >= INFINITE_EVASION){
			hitMissIcon = FloatingText.getMissReasonIcon(attacker, acuStat, defender, INFINITE_EVASION);
			return false;
		} else if (acuStat >= INFINITE_ACCURACY){
			hitMissIcon = FloatingText.getHitReasonIcon(attacker, INFINITE_ACCURACY, defender, defStat);
			return true;
		}

		float acuRoll = Random.Float( acuStat );
		if (attacker.buff(Bless.class) != null) acuRoll *= 1.25f;
		if (attacker.buff(  Hex.class) != null) acuRoll *= 0.8f;
		if (attacker.buff( Daze.class) != null) acuRoll *= 0.5f;
		for (ChampionEnemy buff : attacker.buffs(ChampionEnemy.class)){
			acuRoll *= buff.evasionAndAccuracyFactor();
		}
		acuRoll *= AscensionChallenge.statModifier(attacker);
		if (Dungeon.hero.heroClass != HeroClass.CLERIC
				&& Dungeon.hero.hasTalent(Talent.BLESS)
				&& attacker.alignment == Alignment.ALLY){
			// + 10%/20%
			acuRoll *= 1f + 0.1f*Dungeon.hero.pointsInTalent(Talent.BLESS);
		}
		acuRoll *= accMulti;

		float defRoll = Random.Float( defStat );
		if (defender.buff(Bless.class) != null) defRoll *= 1.25f;
		if (defender.buff(  Hex.class) != null) defRoll *= 0.8f;
		if (defender.buff( Daze.class) != null) defRoll *= 0.5f;
		for (ChampionEnemy buff : defender.buffs(ChampionEnemy.class)){
			defRoll *= buff.evasionAndAccuracyFactor();
		}
		defRoll *= AscensionChallenge.statModifier(defender);
		if (Dungeon.hero.heroClass != HeroClass.CLERIC
				&& Dungeon.hero.hasTalent(Talent.BLESS)
				&& defender.alignment == Alignment.ALLY){
			// + 10%/20%
			defRoll *= 1f + 0.1f*Dungeon.hero.pointsInTalent(Talent.BLESS);
		}
		defRoll *= FerretTuft.evasionMultiplier();

		if (acuRoll >= defRoll){
			hitMissIcon = FloatingText.getHitReasonIcon(attacker, acuRoll, defender, defRoll);
			return true;
		} else {
			hitMissIcon = FloatingText.getMissReasonIcon(attacker, acuRoll, defender, defRoll);
			return false;
		}
	}

	private static int hitMissIcon = -1;

	public int attackSkill( Char target ) {
		return 0;
	}
	
	public int defenseSkill( Char enemy ) {
		return 0;
	}
	
	public String defenseVerb() {
		return Messages.get(this, "def_verb");
	}
	
	public int drRoll() {
		int dr = 0;

		dr += Random.NormalIntRange( 0 , Barkskin.currentLevel(this) );

		return dr;
	}
	
	public int damageRoll() {
		return 1;
	}
	
	//TODO it would be nice to have a pre-armor and post-armor proc.
	// atm attack is always post-armor and defence is already pre-armor
	
	public int attackProc( Char enemy, int damage ) {
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			buff.onAttackProc( enemy );
		}
		return damage;
	}
	
	public int defenseProc( Char enemy, int damage ) {

		Earthroot.Armor armor = buff( Earthroot.Armor.class );
		if (armor != null) {
			damage = armor.absorb( damage );
		}

		ShieldOfLight.ShieldOfLightTracker shield = buff( ShieldOfLight.ShieldOfLightTracker.class);
		if (shield != null && shield.object == enemy.id()){
			int min = 1 + Dungeon.hero.pointsInTalent(Talent.SHIELD_OF_LIGHT);
			damage -= Random.NormalIntRange(min, 2*min);
			damage = Math.max(damage, 0);
		} else if (this == Dungeon.hero
				&& Dungeon.hero.heroClass != HeroClass.CLERIC
				&& Dungeon.hero.hasTalent(Talent.SHIELD_OF_LIGHT)
				&& TargetHealthIndicator.instance.target() == enemy){
			damage = Math.max(0, damage - 1 - Dungeon.hero.pointsInTalent(Talent.SHIELD_OF_LIGHT));
		}

		// hero and pris images skip this as they already benefit from hero's armor glyph proc
		if (!(this instanceof Hero || this instanceof PrismaticImage)) {
			if (Dungeon.hero.alignment == alignment && Dungeon.hero.belongings.armor() != null
					&& Dungeon.hero.buff(AuraOfProtection.AuraBuff.class) != null
					&& (Dungeon.level.distance(pos, Dungeon.hero.pos) <= 2 || buff(LifeLinkSpell.LifeLinkSpellBuff.class) != null)) {
				damage = Dungeon.hero.belongings.armor().proc( enemy, this, damage );
			}
		}

		return damage;
	}

	protected int incomingDamageProc(int damage, Object source) {
		return damage;
	}

	//Returns the level a glyph is at for a char, or -1 if they are not benefitting from that glyph
	//This function is needed as (unlike enchantments) many glyphs trigger in a variety of cases
	public int glyphLevel(Class<? extends Armor.Glyph> cls){
		if (Dungeon.hero != null && Dungeon.level != null
				&& this != Dungeon.hero && Dungeon.hero.alignment == alignment
				&& Dungeon.hero.buff(AuraOfProtection.AuraBuff.class) != null
				&& (Dungeon.level.distance(pos, Dungeon.hero.pos) <= 2 || buff(LifeLinkSpell.LifeLinkSpellBuff.class) != null)) {
			return Dungeon.hero.glyphLevel(cls);
		} else {
			return -1;
		}
	}
	
	public float speed() {
		float speed = baseSpeed;
		if ( buff( Cripple.class ) != null ) speed /= 2f;
		if ( buff( Stamina.class ) != null) speed *= 1.5f;
		if ( buff( Adrenaline.class ) != null) speed *= 2f;
		if ( buff( Haste.class ) != null) speed *= 3f;
		if ( buff( Dread.class ) != null) speed *= 2f;

		speed *= Swiftness.speedBoost(this, glyphLevel(Swiftness.class));
		speed *= Flow.speedBoost(this, glyphLevel(Flow.class));
		speed *= Bulk.speedBoost(this, glyphLevel(Bulk.class));

		return speed;
	}

	//currently only used by invisible chars, or by the hero
	public boolean canSurpriseAttack(){
		return true;
	}
	
	//used so that buffs(Shieldbuff.class) isn't called every time unnecessarily
	private int cachedShield = 0;
	public boolean needsShieldUpdate = true;
	
	public int shielding(){
		if (!needsShieldUpdate){
			return cachedShield;
		}
		
		cachedShield = 0;
		for (ShieldBuff s : buffs(ShieldBuff.class)){
			cachedShield += s.shielding();
		}
		needsShieldUpdate = false;
		return cachedShield;
	}

	//just as above, used to avoid excess calls to buffs()
	protected int cachedIncomingDOT = 0;
	public boolean needsIncomingDOTUpdate = true;

	public int incomingDOT(){
		if (!needsIncomingDOTUpdate){
			return cachedIncomingDOT;
		}

		cachedIncomingDOT = 0;
		for (Buff b : buffs()){
			if (b instanceof Buff.DOTbuff){
				DamageType type = damageType(b);
				float resistanceMultiplier = 1f - damageResistance(type, b.getClass());
				cachedIncomingDOT += Math.round(resistanceMultiplier * damageReductionMultiplier(b.getClass(), type)
						* ((Buff.DOTbuff) b).totalIncomingDMG());
			}
		}
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			cachedIncomingDOT = (int) Math.ceil(cachedIncomingDOT * buff.damageTakenFactor());
		}

		needsIncomingDOTUpdate = false;
		return cachedIncomingDOT;
	}
	
	public static Class<?> damageSourceClass(Object source) {
		return source instanceof MagicMissileWeapon ? ((MagicMissileWeapon) source).damageType()
				: source instanceof Class ? (Class<?>) source : source.getClass();
	}

	public final DamageType damageType(Object source) {
		return activeDamageSource == source && activeDamageType != null ? activeDamageType
				: DamageType.ofSource(damageSourceClass(source), false);
	}

	public final boolean blocksDamageDomain(DamageType type) {
		if (!type.isMagical() && !type.isPhysical()) return false;
		for (DamageDomain domain : buffs(DamageDomain.class)) {
			if (type.isMagical() ? domain.blocksMagic : domain.blocksPhysical) return true;
		}
		return false;
	}

	protected Char domainDamageActor;
	protected Object domainDamageOrigin;
	private Object activeDamageSource;
	private DamageType activeDamageType;

	public final void damage(int dmg, Object source) {
		damage(dmg, source, source instanceof Char ? (Char) source : null);
	}

	public final void damage(int dmg, Object source, Char attacker) {
		boolean spell = source instanceof Wand;
		float bullyMultiplier = dmg > 0 && spell ? bullyDamageMultiplier(attacker) : 1f;
		damageWithSource(dmg, source, attacker, source,
				DamageType.ofSource(damageSourceClass(source), spell), spell, false, bullyMultiplier);
	}

	/** Applies spellpower to raw spell damage. Wands that already scale their rolls use damage instead. */
	public final void damageMagic(int dmg, Object source, Char caster) {
		DamageType type = DamageType.ofSource(damageSourceClass(source), true);
		if (dmg > 0) dmg = RingOfSpellpower.scaleEffect(caster, dmg);
		float bullyMultiplier = dmg > 0 && source instanceof Wand ? bullyDamageMultiplier(caster) : 1f;
		damageWithSource(dmg, source, caster, source, type, true, false, bullyMultiplier);
	}

	public final void damage(int dmg, Object source, Char attacker, DamageType type) {
		damageWithSource(dmg, source, attacker, source, type, false, false, 1f);
	}

	public final void damageTransferred(int dmg, Object source, Object origin, DamageType type) {
		damageWithSource(dmg, source, null, origin, type, false, true, 1f);
	}

	private int armorDamageReduction() {
		return Math.round(drRoll() * AscensionChallenge.statModifier(this));
	}

	private float bullyDamageMultiplier(Char attacker) {
		if (attacker == null || attacker != Dungeon.hero || attacker == this || Dungeon.level == null) return 1f;
		int points = Dungeon.hero.pointsInTalent(Talent.BULLY);
		if (points <= 0) return 1f;
		float modifier = 0.5f * points;
		for (Char other : Actor.chars()) {
			if (other != attacker && other.alignment != Alignment.ALLY && Dungeon.level.adjacent(pos, other.pos)
					&& other.isAlive() && !hasProp(other, Property.OBJECT)) {
				return 1f - modifier;
			}
		}
		return 1f + modifier;
	}

	private int damageWithSource(int dmg, Object source, Char attacker, Object origin, DamageType type,
								 boolean spellDamage, boolean resistanceAndArmorApplied, float bullyMultiplier) {
		if (dmg < 0 || (attacker != null && attacker.blocksDamageDomain(type))) return 0;
		if (dmg > 0 && !resistanceAndArmorApplied) {
			float resistance = damageResistance(type, damageSourceClass(source));
			// 法术穿透按百分点抵消目标的正抗性，最低降至零。自身受伤时保留原抗性。
			if (resistance > 0f && spellDamage && attacker != this) {
				resistance = Math.max(0f, resistance - RingOfSpellpower.magicPenetration(attacker));
			}
			dmg = Math.round(dmg * (1f - resistance));
			if (dmg > 0 && type == DamageType.PHYSICAL) {
				int armor = armorDamageReduction();
				if (source instanceof Skeleton) armor += armorDamageReduction();
				dmg = Math.max(0, dmg - armor);
			}
		}
		if (dmg > 0 && type != DamageType.TRUE && bullyMultiplier != 1f) dmg = Math.round(dmg * bullyMultiplier);
		Char previousActor = domainDamageActor;
		Object previousOrigin = domainDamageOrigin;
		Object previousSource = activeDamageSource;
		DamageType previousType = activeDamageType;
		domainDamageActor = attacker;
		domainDamageOrigin = origin;
		activeDamageSource = source;
		activeDamageType = type;
		try {
			receiveDamage(dmg, source);
		} finally {
			domainDamageActor = previousActor;
			domainDamageOrigin = previousOrigin;
			activeDamageSource = previousSource;
			activeDamageType = previousType;
		}
		return dmg;
	}

	private void resolveGrimDamage(Char attacker) {
		Grim.GrimTracker grim = attacker.buff(Grim.GrimTracker.class);
		if (HP <= 0 || grim == null || attacker.blocksDamageDomain(DamageType.MAGIC)
				|| isInvulnerable(Grim.class)) return;
		float effectiveness = magicDamageMultiplier(Grim.class);
		if (effectiveness <= 0) return;
		float chance = grim.maxChance * (float) Math.pow((HT - HP) / (float) HT, 2);
		if (Random.Float() >= chance) return;
		damage(HP, Grim.class, attacker);
		if (sprite != null) sprite.emitter().burst(ShadowParticle.UP, 5);
		if (!isAlive() && grim.qualifiesForBadge) Badges.validateGrimWeapon();
	}

	protected final int applyWishedDamage(int dmg, Object src) {
		// Transfers retain the attacker but change the immediate source. Wards attack for themselves.
		if (domainDamageActor instanceof Hero && domainDamageActor != this && domainDamageOrigin == src
				&& (!(src instanceof Char) || src == domainDamageActor)) {
			WishingRing.Unstoppable wish = domainDamageActor.buff(WishingRing.Unstoppable.class);
			if (wish != null) return wish.empower(dmg);
		}
		return dmg;
	}

	protected void receiveDamage(int dmg, Object src) {

		if (!isAlive() || dmg < 0) {
			return;
		}

		// 魔法投掷武器保留投掷者，附魔和受击机制仍按角色攻击处理。
		Char sourceAttacker = src instanceof Char ? (Char) src
				: src instanceof MagicMissileWeapon ? domainDamageActor : null;
		boolean charAttacked = dmg > 0 && sourceAttacker != null && sourceAttacker != this;

		if (!(this instanceof Hero) && src instanceof Wand && Dungeon.hero != null) {
			Berserk berserk = Dungeon.hero.buff(Berserk.class);
			if (berserk != null) dmg = Math.round(berserk.damageFactor(dmg));
		}

		Class<?> srcClass = damageSourceClass(src);
		DamageType type = damageType(src);
		boolean trueDamage = type == DamageType.TRUE;
		if(isInvulnerable(srcClass)){
			sprite.showStatus(CharSprite.POSITIVE, Messages.get(this, "invulnerable"));
			return;
		}

		dmg = applyWishedDamage(dmg, src);

		if (!trueDamage) dmg = shareLifeLinkDamage(dmg, src, type);

		//temporarily assign to a float to avoid rounding a bunch
		float damage = dmg;

		//if dmg is from a character we already reduced it in Char.attack
		if (!trueDamage && sourceAttacker == null) {
			if (Dungeon.hero.alignment == alignment
					&& Dungeon.hero.buff(AuraOfProtection.AuraBuff.class) != null
					&& (Dungeon.level.distance(pos, Dungeon.hero.pos) <= 2 || buff(LifeLinkSpell.LifeLinkSpellBuff.class) != null)) {
				damage *= 0.9f - 0.1f*Dungeon.hero.pointsInTalent(Talent.AURA_OF_PROTECTION);
			}
		}

		if (!trueDamage && buff(PowerOfMany.PowerBuff.class) != null){
			if (buff(LifeLinkSpell.LifeLinkSpellBuff.class) != null){
				damage *= 0.70f - 0.05f*Dungeon.hero.pointsInTalent(Talent.LIFE_LINK);
			} else {
				damage *= 0.75f;
			}
		}

		Terror t = buff(Terror.class);
		if (t != null){
			t.recover();
		}
		Dread d = buff(Dread.class);
		if (d != null){
			d.recover();
		}
		Charm c = buff(Charm.class);
		if (c != null){
			c.recover(sourceAttacker != null ? sourceAttacker : src);
		}
		if (this.buff(Frost.class) != null){
			Buff.detach( this, Frost.class );
		}
		if (this.buff(MagicalSleep.class) != null){
			Buff.detach(this, MagicalSleep.class);
		}
		if (!trueDamage && this.buff(Doom.class) != null && !isImmune(Doom.class)){
			damage *= 1.67f;
		}
		if (!trueDamage && alignment != Alignment.ALLY && this.buff(DeathMark.DeathMarkTracker.class) != null){
			damage *= 1.25f;
		}

		//Harvest converts damage to bleed, while Vorpal adds bleed alongside direct damage.
		//we do this before modifiers are applied back to dmg as we don't want to stack them twice (from this and bleed)
		float bleedAmt = 0;
		Class bleedSrc = null;
		if (sourceAttacker != null && sourceAttacker.buff(Sickle.HarvestBleedTracker.class) != null){
			if (!isImmune(Bleeding.class)){
				bleedAmt = dmg;
				bleedSrc = Sickle.HarvestBleedTracker.class;
			}
			sourceAttacker.buff(Sickle.HarvestBleedTracker.class).detach();
		} else if (sourceAttacker != null && sourceAttacker.buff(Vorpal.VorpalTracker.class) != null){
			if (!isImmune(Bleeding.class)){
				bleedAmt = sourceAttacker.buff(Vorpal.VorpalTracker.class).powerMulti*(2+dmg/2f);
				bleedSrc = Vorpal.class;
			}
			sourceAttacker.buff(Vorpal.VorpalTracker.class).detach();
		}

		Class<?> resistanceSource = activeDamageSource == src && domainDamageOrigin != null
				? damageSourceClass(domainDamageOrigin) : srcClass;
		dmg = applyDamageReduction(damage, resistanceSource, type);

		if (!trueDamage) dmg = incomingDamageProc(dmg, src);
		
		Paralysis paralysis = buff(Paralysis.class);
		if (paralysis != null) paralysis.processDamage(dmg);

		BrokenSeal.WarriorShield shield = buff(BrokenSeal.WarriorShield.class);
		if (!trueDamage && shield != null && shield.blockEnemyAttack(dmg, src)) {
			if (sprite != null) sprite.showStatusWithIcon(CharSprite.POSITIVE,
					Integer.toString(shield.maxShield()), FloatingText.SHIELDING);
			return;
		}
		if (!trueDamage && !(src instanceof Hunger)
				&& dmg > 0
				//either HP is already half or below (ignoring shield)
				// or the hit will reduce it to half or below
				&& shield != null && shield.maxShield() > 0 && !shield.coolingDown()
				&& (shield.completeSealEquipped() || HP <= HT/2 || HP + shielding() - dmg <= HT/2)){
			if (sprite != null) sprite.showStatusWithIcon(CharSprite.POSITIVE, Integer.toString(shield.maxShield()), FloatingText.SHIELDING);
			shield.activate();
		}

		int healthBeforeHit = HP;

		//cancel bleed if the vorpal hit is going to kill
		if (bleedSrc == Vorpal.class && dmg > (shielding() + HP)){
			bleedAmt = 0;
		}

		if (bleedAmt > 0){
			Bleeding b = buff(Bleeding.class);
			if (b == null){
				b = new Bleeding();
			}
			b.announced = false;
			b.attachTo(this);
			b.set(bleedAmt, bleedSrc);
			sprite.showStatus(CharSprite.WARNING, Messages.titleCase(b.name()) + " "
					+ (bleedSrc == Vorpal.class ? Math.round(b.level()) : dmg));
			Splash.at( sprite.center(), -PointF.PI / 2, PointF.PI / 6, sprite.blood(), 10 );
			if (bleedSrc != Vorpal.class) return;
		}
		//交叉火力：连段期间，除英雄外的任何单位对敌方造成的伤害按其攻击前已有的层数递增（每层+100%/+200%），
		//即首次该类攻击获得1层加成（英雄攻击那层），此后每次递增1层
		if (!trueDamage && dmg > 0
				&& this != Dungeon.hero
				&& alignment == Alignment.ENEMY
				&& sourceAttacker != null && sourceAttacker != Dungeon.hero && sourceAttacker != this
				&& Dungeon.hero != null){
			Talent.CrossfireTracker crossfire = Dungeon.hero.buff(Talent.CrossfireTracker.class);
			if (crossfire != null && crossfire.stacks > 0 && Dungeon.hero.hasTalent(Talent.CROSSFIRE)){
				dmg = Math.round(dmg * (1f + Dungeon.hero.pointsInTalent(Talent.CROSSFIRE)*(crossfire.stacks - 1)));
			}
		}

		if (!trueDamage) dmg = Petrification.onDamage(this, dmg);

		int shielded = dmg;
		if (!trueDamage) dmg = ShieldBuff.processDamage(this, dmg, src);
		shielded -= dmg;

		HP -= dmg;

		if (sourceAttacker != null && sourceAttacker.buff(Kinetic.KineticTracker.class) != null){
			int dmgToAdd = 0;
			//hitting an ally can spend conserved dmg, but not build it
			if (HP < 0 && alignment != sourceAttacker.alignment){
				dmgToAdd = -HP;
				dmgToAdd -= sourceAttacker.buff(Kinetic.KineticTracker.class).conservedDamage;
				dmgToAdd = Math.round(dmgToAdd * Weapon.Enchantment.genericProcChanceMultiplier(sourceAttacker));
			}
			if (dmgToAdd > 0){
				Buff.affect(sourceAttacker, Kinetic.ConservedDamage.class).setBonus(dmgToAdd);
			} else if (sourceAttacker.buff(Kinetic.ConservedDamage.class) != null){
				sourceAttacker.buff(Kinetic.ConservedDamage.class).detach();
			}
			sourceAttacker.buff(Kinetic.KineticTracker.class).detach();
		}
		
		if (sprite != null) showDamage(dmg + shielded, src, type);

		if (HP < 0) HP = 0;
		if (shield != null) shield.onHealthLost(Math.max(0, healthBeforeHit - HP));

		if (!isAlive()) {
			die( src );
		} else if (HP == 0 && buff(DeathMark.DeathMarkTracker.class) != null){
			DeathMark.processFearTheReaper(this);
		}

		if (isAlive() && sourceAttacker != null) resolveGrimDamage(sourceAttacker);

		//野蛮寄生：宿主被角色攻击后，结算寄生种子的效果
		if (isAlive() && charAttacked){
			Talent.SavageParasitism parasite = buff(Talent.SavageParasitism.class);
			if (parasite != null){
				parasite.trigger();
			}
		}
	}

	private int shareLifeLinkDamage(int dmg, Object src, DamageType type) {
		if (src instanceof LifeLink || src instanceof Hunger || buff(LifeLink.class) == null) return dmg;

		HashSet<LifeLink> links = buffs(LifeLink.class);
		for (LifeLink link : links.toArray(new LifeLink[0])){
			if (Actor.findById(link.object) == null){
				links.remove(link);
				link.detach();
			}
		}
		dmg = (int)Math.ceil(dmg / (float)(links.size()+1));
		for (LifeLink link : links){
			Char ch = (Char)Actor.findById(link.object);
			if (ch != null) {
				ch.damageWithSource(dmg, link, domainDamageActor,
						domainDamageOrigin != null ? domainDamageOrigin : src, type, false, true, 1f);
				if (!ch.isAlive()) {
					link.detach();
					if (ch == Dungeon.hero){
						Badges.validateDeathFromFriendlyMagic();
						Dungeon.fail(src);
						GLog.n( Messages.get(LifeLink.class, "ondeath") );
					}
				}
			}
		}
		return dmg;
	}

	protected final int damageAfterSourceReduction(int damage, Object source) {
		return Math.round(damage * damageReductionMultiplier(damageSourceClass(source), damageType(source)));
	}

	private int applyDamageReduction(float damage, Class<?> source, DamageType type) {
		if (type == DamageType.TRUE) return Math.round(damage);
		float multiplier = damageReductionMultiplier(source, type);
		int dmg = reduceChampionDamage(Math.round(damage * multiplier));
		if (type.isMagical()) {
			dmg -= Math.round(AntiMagic.drRoll(this, glyphLevel(AntiMagic.class)) * AscensionChallenge.statModifier(this));
			ArcaneArmor armor = buff(ArcaneArmor.class);
			if (armor != null) dmg -= Random.NormalIntRange(0, armor.level());
			dmg = Math.max(0, dmg);
		}
		return dmg;
	}

	private float damageReductionMultiplier(Class<?> source, DamageType type) {
		if (type == DamageType.TRUE) return 1f;
		if (type.isMagical()) return magicDamageMultiplier(source, type);
		if (isImmune(source)) return 0f;
		if (type == DamageType.BLEEDING || type == DamageType.SPECIAL) return 1f;
		return sourceDamageMultiplier(source);
	}

	private void showDamage(int amount, Object src, DamageType type) {
		int icon = type.icon;
		if (src instanceof Pickaxe && type == DamageType.PHYSICAL) icon = FloatingText.PICK_DMG;
		if (src instanceof Hunger) icon = FloatingText.HUNGER;
		if (src instanceof GeyserTrap || src instanceof StormCloud) icon = FloatingText.WATER;
		if (src instanceof WaterVapor) icon = FloatingText.STEAM;
		if (src instanceof ToxicGas) icon = FloatingText.TOXIC;
		if (src instanceof Ooze) icon = FloatingText.OOZE;
		if (src instanceof Viscosity.DeferedDamage) icon = FloatingText.DEFERRED;
		if (src instanceof Corruption) icon = FloatingText.CORRUPTION;
		if (src instanceof AscensionChallenge) icon = FloatingText.AMULET;

		if ((icon == FloatingText.PHYS_DMG || icon == FloatingText.PHYS_DMG_NO_BLOCK) && hitMissIcon != -1){
			if (icon == FloatingText.PHYS_DMG_NO_BLOCK) hitMissIcon += 18; //extra row
			icon = hitMissIcon;
		}
		hitMissIcon = -1;

		sprite.showStatusWithIcon(CharSprite.NEGATIVE, Integer.toString(amount), icon);
	}

	public void destroy() {
		HP = 0;
		Actor.remove( this );

		for (Char ch : Actor.chars().toArray(new Char[0])){
			Charm charm = ch.buff(Charm.class);
			if (charm != null && charm.object == id()) charm.detach();
			Dread dread = ch.buff(Dread.class);
			if (dread != null && dread.object == id()) dread.detach();
			Terror terror = ch.buff(Terror.class);
			if (terror != null && terror.object == id()) terror.detach();
			SnipersMark mark = ch.buff(SnipersMark.class);
			if (mark != null && mark.object == id()) mark.detach();
			Talent.FollowupStrikeTracker followup = ch.buff(Talent.FollowupStrikeTracker.class);
			if (followup != null && followup.object == id()) followup.detach();
			Talent.DeadlyFollowupTracker deadlyFollowup = ch.buff(Talent.DeadlyFollowupTracker.class);
			if (deadlyFollowup != null && deadlyFollowup.object == id()) deadlyFollowup.detach();
		}
	}
	
	public void die( Object src ) {
		//recorded before destroy() so buffs detached on death can react to the cause of death
		deathCause = src;
		//something else is forcing death, so remove death mark to prevent conflicts
		if (buff(DeathMark.DeathMarkTracker.class) != null){
			buff(DeathMark.DeathMarkTracker.class).detachOnDeath();
		}
		destroy();
		if (src instanceof Petrification) {
			com.shatteredpixel.shatteredpixeldungeon.actors.mobs.PetrifiedStatue.leave(this);
			return;
		}
		if (src != Chasm.class) {
			if (ElectrifiedDeath.trySpawn(this, src)) {
				return;
			}
			sprite.die();
			if (!flying && Dungeon.level != null && sprite instanceof MobSprite && Dungeon.level.terrainAt(pos) == Terrain.CHASM){
				((MobSprite) sprite).fall();
			}
		}
	}

	//we cache this info to prevent having to call buff(...) in isAlive.
	//This is relevant because we call isAlive during drawing, which has both performance
	//and thread coordination implications
	public boolean deathMarked = false;

	//what killed this character, set at the start of die(); lets on-death effects (including
	//ones in buff detach, which runs inside destroy) gate on the cause of death
	public Object deathCause;
	
	public boolean isAlive() {
		return HP > 0 || deathMarked;
	}

	public boolean isActive() {
		return isAlive();
	}

	@Override
	protected void spendConstant(float time) {
		TimekeepersHourglass.timeFreeze freeze = buff(TimekeepersHourglass.timeFreeze.class);
		if (freeze != null) {
			freeze.processTime(time);
			return;
		}

		Swiftthistle.TimeBubble bubble = buff(Swiftthistle.TimeBubble.class);
		if (bubble != null){
			bubble.processTime(time);
			return;
		}

		super.spendConstant(time);
	}

	@Override
	protected void spend( float time ) {
		super.spend( time / timeScale() );
	}

	// 行动耗时和依赖实际速度的效果共用这组修正。
	public float timeScale() {
		float timeScale = 1f;
		Petrification petrification = buff(Petrification.class);
		if (petrification != null) timeScale *= petrification.speedFactor();
		if (buff( Slow.class ) != null) {
			timeScale *= 0.5f;
			//slowed and chilled do not stack
		} else if (buff( Chill.class ) != null) {
			timeScale *= buff( Chill.class ).speedFactor();
		}
		if (buff( Speed.class ) != null) {
			timeScale *= 2.0f;
		}
		
		return timeScale;
	}
	
	public synchronized LinkedHashSet<Buff> buffs() {
		return new LinkedHashSet<>(buffs);
	}
	
	@SuppressWarnings("unchecked")
	//returns all buffs assignable from the given buff class
	public synchronized <T extends Buff> HashSet<T> buffs( Class<T> c ) {
		HashSet<T> filtered = new HashSet<>();
		for (Buff b : buffs) {
			if (c.isInstance( b )) {
				filtered.add( (T)b );
			}
		}
		return filtered;
	}

	@SuppressWarnings("unchecked")
	//returns an instance of the specific buff class, if it exists. Not just assignable
	public synchronized  <T extends Buff> T buff( Class<T> c ) {
		if (FrozenAttack.overridesBuff(this, c)) return FrozenAttack.attackBuff(c);
		for (Buff b : buffs) {
			if (b.getClass() == c) {
				return (T)b;
			}
		}
		return null;
	}

	public synchronized boolean isCharmedBy( Char ch ) {
		int chID = ch.id();
		for (Buff b : buffs) {
			if (b instanceof Charm && ((Charm)b).object == chID) {
				return true;
			}
		}
		return false;
	}

	public synchronized boolean add( Buff buff ) {

		if (buff(PotionOfCleansing.Cleanse.class) != null) { //cleansing buff
			if (buff.type == Buff.buffType.NEGATIVE
					&& !(buff instanceof AllyBuff)
					&& !(buff instanceof LostInventory)){
				return false;
			}
		}

		if (sprite != null && buff(Challenge.SpectatorFreeze.class) != null){
			return false; //can't add buffs while frozen and game is loaded
		}

		buffs.add( buff );
		if (Actor.chars().contains(this)) Actor.add( buff );

		if (sprite != null && sprite.alive && buff.announced) {
			switch (buff.type) {
				case POSITIVE:
					sprite.showStatus(CharSprite.POSITIVE, Messages.titleCase(buff.name()));
					break;
				case NEGATIVE:
					sprite.showStatus(CharSprite.WARNING, Messages.titleCase(buff.name()));
					break;
				case NEUTRAL:
				default:
					sprite.showStatus(CharSprite.NEUTRAL, Messages.titleCase(buff.name()));
					break;
			}
		}

		return true;

	}
	
	public synchronized boolean remove( Buff buff ) {
		
		buffs.remove( buff );
		Actor.remove( buff );

		return true;
	}
	
	public synchronized void remove( Class<? extends Buff> buffClass ) {
		for (Buff buff : buffs( buffClass )) {
			remove( buff );
		}
	}
	
	@Override
	protected synchronized void onRemove() {
		for (Buff buff : buffs.toArray(new Buff[buffs.size()])) {
			buff.detach();
		}
	}
	
	public synchronized void updateSpriteState() {
		for (Buff buff:buffs) {
			buff.fx( true );
		}
	}
	
	public float stealth() {
		float stealth = 0;
		if (this instanceof Hero && ((Hero) this).heroClass == HeroClass.HUNTRESS) stealth += 2;

		stealth += Obfuscation.stealthBoost(this, glyphLevel(Obfuscation.class));

		return stealth;
	}

	public final void move( int step ) {
		move( step, true );
	}

	//used in various bits of gameplay logic to determine the direction of movement
	protected int previousPos = -1;

	//travelling may be false when a character is moving instantaneously, such as via teleportation
	public void move( int step, boolean travelling ) {

		if (travelling && Dungeon.level.adjacent( step, pos ) && buff( Vertigo.class ) != null) {
			sprite.interruptMotion();
			int newPos = pos + PathFinder.NEIGHBOURS8[Random.Int( 8 )];
			if (!(Dungeon.level.passable[newPos] || Dungeon.level.avoid[newPos])
					|| (properties().contains(Property.LARGE) && !Dungeon.level.openSpace[newPos])
					|| Actor.findChar( newPos ) != null)
				return;
			else {
				sprite.move(pos, newPos);
				step = newPos;
			}
		}

		if (Door.is(Dungeon.level, pos, Door.State.OPEN)) {
			Door.leave(pos, this);
		}

		if (travelling){
			previousPos = pos;
		} else {
			previousPos = -1;
		}
		pos = step;
		
		if (this != Dungeon.hero) {
			sprite.visible = Dungeon.level.heroFOV[pos];
		}
		
		Dungeon.level.occupyCell(this );

	}
	
	public int distance( Char other ) {
		return Dungeon.level.distance( pos, other.pos );
	}

	public boolean[] modifyPassable( boolean[] passable){
		//do nothing by default, but some chars can pass over terrain that others can't
		return passable;
	}
	
	public void onMotionComplete() {
		//Does nothing by default
		//The main actor thread already accounts for motion,
		// so calling next() here isn't necessary (see Actor.process)
	}
	
	public void onAttackComplete() {
		next();
	}
	
	public void onOperateComplete() {
		next();
	}
	
	protected final HashSet<Class> resistances = new HashSet<>();
	
	// 返回状态效果的生效倍率。角色、属性和 Buff 提供的抗性类先去重，
	// 每个匹配类使倍率减半，最后乘以元素戒指对该效果的倍率。
	public float resist( Class effect ){
		return statusResistance(effect) * RingOfElements.resist(this, effect);
	}

	private float statusResistance(Class<?> effect) {
		HashSet<Class> resists = new HashSet<>(resistances);
		for (Property p : properties()){
			resists.addAll(p.resistances);
		}
		for (Buff b : buffs()){
			resists.addAll(b.resistances());
		}
		
		float result = 1f;
		for (Class c : resists){
			if (c.isAssignableFrom(effect)){
				result *= 0.5f;
			}
		}
		return result;
	}

	protected final HashSet<Class> immunities = new HashSet<>();
	
	public boolean isImmune(Class effect) {
		// 暗影分身每次查询免疫时都会掷骰判定是否继承刻印。
		if (glyphLevel(Brimstone.class) >= 0 && Burning.class.isAssignableFrom(effect)) return true;
		if (matchesImmunity(immunities, effect)) return true;
		for (Property p : properties()) {
			if (matchesImmunity(p.immunities, effect)) return true;
		}
		for (Buff b : buffs()) {
			if (matchesImmunity(b.immunities(), effect)) return true;
		}
		return false;
	}

	private static boolean matchesImmunity(HashSet<Class> immunities, Class<?> effect) {
		for (Class<?> immunity : immunities) {
			if (immunity.isAssignableFrom(effect)) return true;
		}
		return false;
	}

	public final float magicDamageMultiplier(Class<?> effect) {
		DamageType type = DamageType.ofSource(effect, true);
		return (1f - damageResistance(type, effect)) * damageReductionMultiplier(effect, type);
	}

	private float magicDamageMultiplier(Class<?> effect, DamageType type) {
		boolean magicImmune = buff(ChampionEnemy.AntiMagic.class) != null || buff(MagicImmune.class) != null;
		if (isImmune(effect)) return 0f;
		float multiplier = magicImmune ? 0f : sourceDamageMultiplier(effect);
		if (type == DamageType.MAGIC) multiplier *= magicDamageTakenFactor();
		return multiplier;
	}

	protected float sourceDamageMultiplier(Class<?> source) {
		if (hasProp(this, Property.BOSS) && (source == Grim.class || source == GrimTrap.class
				|| source == ScrollOfRetribution.class || source == ScrollOfPsionicBlast.class)) return 0.5f;
		return 1f;
	}

	// 返回穿透前的伤害抗性。角色固有值与各 Property 的值取绝对值最大者，同幅度时优先取正值。
	// 穿甲物理沿用物理抗性。子类可按具体伤害来源覆写结果。
	protected float damageResistance(DamageType type, Class<?> source) {
		DamageType affinity = type == DamageType.ARMOR_PIERCING_PHYSICAL ? DamageType.PHYSICAL : type;
		float resistance = damageResistance(affinity);
		for (Property property : properties()) {
			float value = property.damageResistance(affinity);
			if (Math.abs(value) > Math.abs(resistance) || (Math.abs(value) == Math.abs(resistance) && value > resistance)) {
				resistance = value;
			}
		}
		if (affinity.isMagical()) {
			// 元素戒指的倍率乘在抗性或弱点调整后的剩余伤害上，再换算回抗性。
			resistance = 1f - (1f - resistance) * RingOfElements.damageMultiplier(this);
		}
		return resistance;
	}

	// Resistance defined by the character, before shared properties and equipment are applied.
	protected float damageResistance(DamageType type) {
		return 0f;
	}

	protected float magicDamageTakenFactor() {
		return 1f;
	}

	private int reduceChampionDamage(int damage) {
		// Round in the player's favor, especially against early giant champions.
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)) {
			damage = (int) Math.ceil(damage * buff.damageTakenFactor());
		}
		return damage;
	}

	//similar to isImmune, but only factors in damage.
	//Is used in AI decision-making
	public boolean isInvulnerable( Class effect ){
		return buff(Challenge.SpectatorFreeze.class) != null || buff(Invulnerability.class) != null;
	}

	protected HashSet<Property> properties = new HashSet<>();

	public HashSet<Property> properties() {
		HashSet<Property> props = new HashSet<>(properties);
		//TODO any more of these and we should make it a property of the buff, like with resistances/immunities
		if (buff(ChampionEnemy.Giant.class) != null) {
			props.add(Property.LARGE);
		}
		return props;
	}

	public enum Property{
		BOSS ( new HashSet<Class>(),
				new HashSet<Class>( Arrays.asList(AllyBuff.class, Dread.class) )),
		MINIBOSS ( new HashSet<Class>(),
				new HashSet<Class>( Arrays.asList(AllyBuff.class, Dread.class) )),
		BOSS_MINION,
		UNDEAD,
		DEMONIC,
		INORGANIC ( new HashSet<Class>(),
				new HashSet<Class>( Arrays.asList(Bleeding.class, ToxicGas.class, Poison.class, Petrification.class) )),
		FIERY ( new HashSet<Class>(), new HashSet<Class>(Arrays.asList(Burning.class))),
		ICY ( new HashSet<Class>(), new HashSet<Class>(Arrays.asList(Frost.class, Chill.class))),
		ACIDIC ( new HashSet<Class>(), new HashSet<Class>(Arrays.asList(Ooze.class))),
		ELECTRIC,
		LARGE,
		IMMOVABLE ( new HashSet<Class>(),
				new HashSet<Class>( Arrays.asList(Vertigo.class) )),
		//A character that is functionally an interactable object or piece of scenery
		// (or a mimic that is effectively pretending to be one with the help of a mimic tooth)
		OBJECT,
		//A character that acts in an unchanging manner. immune to AI state debuffs or stuns/slows
		STATIC( new HashSet<Class>(),
				new HashSet<Class>( Arrays.asList(AllyBuff.class, Dread.class, Terror.class, Amok.class, Charm.class, Sleep.class,
									Paralysis.class, Frost.class, Chill.class, Slow.class, Speed.class) ));

		private float damageResistance(DamageType type) {
			switch (this) {
				case UNDEAD:
				case DEMONIC:
					return type == DamageType.LIGHT ? -1f : 0f;
				case FIERY:
					return type == DamageType.FIRE ? 1f : type == DamageType.ICE ? -1f : 0f;
				case ICY:
					return type == DamageType.ICE ? 1f : type == DamageType.FIRE ? -1f : 0f;
				case ACIDIC:
					return type == DamageType.ACID ? 0.5f : 0f;
				case ELECTRIC:
					return type == DamageType.ELECTRIC ? 0.5f : 0f;
				case INORGANIC:
					return type == DamageType.POISON ? 1f : 0f;
				default:
					return 0f;
			}
		}

		private HashSet<Class> resistances;
		private HashSet<Class> immunities;
		
		Property(){
			this(new HashSet<Class>(), new HashSet<Class>());
		}
		
		Property( HashSet<Class> resistances, HashSet<Class> immunities){
			this.resistances = resistances;
			this.immunities = immunities;
		}
		
		public HashSet<Class> resistances(){
			return new HashSet<>(resistances);
		}
		
		public HashSet<Class> immunities(){
			return new HashSet<>(immunities);
		}

	}

	public static boolean hasProp( Char ch, Property p){
		return (ch != null && ch.properties().contains(p));
	}
}
