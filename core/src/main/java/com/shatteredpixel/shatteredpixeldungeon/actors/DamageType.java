package com.shatteredpixel.shatteredpixeldungeon.actors;

import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Electricity;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.StormCloud;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.ToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WaterVapor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AscensionChallenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corrosion;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LifeLink;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Ooze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.ElementalStrike;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.mage.ElementalBlast;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.mage.WarpBeacon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.GuidingLight;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.HolyLance;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.HolyWeapon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.Judgement;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.Smite;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.Sunray;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CrystalSpire;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CrystalWisp;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.DM100;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.DwarfKing;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Eye;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollGeomancer;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Necromancer;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Shaman;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Warlock;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.YogFist;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.ChaliceOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.ArcaneBomb;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.HolyBomb;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.PsionicBomb;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRetribution;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPsionicBlast;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.CursedWand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfDisintegration;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFireblast;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLightning;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLivingEarth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfPrismaticLight;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfTransfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blazing;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Crystal;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Projecting;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Shocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MagicMissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.Skyfall;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.HolyDart;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.ShockingDart;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.DisintegrationTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GeyserTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GnollRockfallTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GrimTrap;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;

import java.util.HashMap;
import java.util.Map;

/** Damage affinity, independent of the object that caused the damage. */
public enum DamageType {
	PHYSICAL(FloatingText.PHYS_DMG),
	TRUE(FloatingText.PHYS_DMG_NO_BLOCK),
	MAGIC(FloatingText.MAGIC_DMG),
	FIRE(FloatingText.BURNING),
	ICE(FloatingText.FROST),
	ELECTRIC(FloatingText.SHOCKING),
	POISON(FloatingText.POISON),
	ACID(FloatingText.CORROSION),
	LIGHT(FloatingText.LIGHT_DMG),
	BLEEDING(FloatingText.BLEEDING),
	SPECIAL(FloatingText.PHYS_DMG),
	ARMOR_PIERCING_PHYSICAL(FloatingText.PHYS_DMG_NO_BLOCK);

	private static final Map<Class<?>, DamageType> SOURCES = new HashMap<>();

	static {
		register(TRUE,
				DwarfKing.KingDamager.class, DwarfKing.Summoning.class, Necromancer.SummoningBlockDamage.class,
				WandOfDisintegration.class, DisintegrationTrap.class, Eye.DeathGaze.class);
		register(ARMOR_PIERCING_PHYSICAL,
				CrystalSpire.SpireSpike.class, GnollGeomancer.Boulder.class, GnollGeomancer.GnollRockFall.class,
				GnollRockfallTrap.class, Chasm.class, WandOfBlastWave.Knockback.class, Heap.class);
		register(MAGIC,
				GrimTrap.class, ArcaneBomb.class, PsionicBomb.class, ScrollOfRetribution.class,
				ScrollOfPsionicBlast.class, MagicMissileWeapon.class, ElementalBlast.class, WarpBeacon.class,
				ElementalStrike.class, CursedWand.class, WandOfBlastWave.class, WandOfLivingEarth.class,
				WandOfMagicMissile.class, WandOfWarding.Ward.class, Grim.class,
				Crystal.class, Projecting.class, Shaman.EarthenBolt.class, Warlock.DarkBolt.class,
				YogFist.DarkFist.DarkBolt.class);
		register(FIRE,
				Burning.class, WaterVapor.class, WandOfFireblast.class, Blazing.class);
		register(ICE,
				Frost.class, Chill.class, StormCloud.class, GeyserTrap.class, WandOfFrost.class);
		register(ELECTRIC,
				Electricity.class, DM100.LightningBolt.class, WandOfLightning.class, Shocking.class,
				Skyfall.class, ShockingDart.class);
		register(POISON,
				Poison.class, ToxicGas.class);
		register(ACID,
				Corrosion.class, Ooze.class);
		register(LIGHT,
				GuidingLight.class, HolyWeapon.class, Sunray.class, HolyLance.class, Smite.class,
				Judgement.class, HolyBomb.HolyDamage.class, HolyDart.class, WandOfPrismaticLight.class, WandOfTransfusion.class,
				CrystalWisp.LightBeam.class, YogFist.BrightFist.LightBeam.class);
		register(BLEEDING,
				Bleeding.class);
		register(SPECIAL,
				Hunger.class, AscensionChallenge.class, Corruption.class, ChaliceOfBlood.class,
				DriedRose.GhostHero.NoRoseDamage.class, Viscosity.DeferedDamage.class, LifeLink.class);
	}

	public final int icon;

	DamageType(int icon) {
		this.icon = icon;
	}

	private static void register(DamageType type, Class<?>... sources) {
		for (Class<?> source : sources) SOURCES.put(source, type);
	}

	public static DamageType ofSource(Class<?> source, boolean spell) {
		for (Class<?> cls = source; cls != null; cls = cls.getSuperclass()) {
			DamageType type = SOURCES.get(cls);
			if (type != null) return type;
		}
		return spell ? MAGIC : PHYSICAL;
	}

	public boolean isPhysical() {
		return this == PHYSICAL || this == ARMOR_PIERCING_PHYSICAL || this == TRUE;
	}

	public boolean isMagical() {
		return this == MAGIC || this == FIRE || this == ICE || this == ELECTRIC
				|| this == POISON || this == ACID || this == LIGHT;
	}
}
