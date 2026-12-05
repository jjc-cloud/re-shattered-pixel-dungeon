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

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.watabou.noosa.TextureFilm;
import com.watabou.utils.Rect;

import java.util.HashMap;
import java.util.Map;

public class ItemSpriteSheet {

	public static final int SIZE = 16;

	private static final Map<Integer, Rect> itemRects = new HashMap<>();

	// Coordinates start at 1. Each half of the key holds one zero-based coordinate.
	private static int cellId(int column, int row){
		return ((row - 1) << 16) | (column - 1);
	}

	private static int xy(int column, int row, int width, int height, int... offset){
		int id = cellId(column, row);
		int x = (column - 1) * SIZE + (offset.length > 0 ? offset[0] : 0);
		int y = (row - 1) * SIZE + (offset.length > 1 ? offset[1] : 0);
		itemRects.put(id, new Rect(x, y, x + width, y + height));
		return id;
	}

	// Item IDs can be used before the game has a graphics context.
	public static class Frames {
		public static final TextureFilm film = new TextureFilm(Assets.Sprites.ITEMS);
		static {
			for (Map.Entry<Integer, Rect> entry : itemRects.entrySet()) {
				Rect rect = entry.getValue();
				film.add(entry.getKey(), rect.left, rect.top, rect.right, rect.bottom);
			}
		}
	}

	public static final int SOMETHING            = xy(1, 1, 8, 13);
	public static final int WEAPON_HOLDER        = xy(2, 1, 14, 14);
	public static final int ARMOR_HOLDER         = xy(3, 1, 14, 12);
	public static final int MISSILE_HOLDER       = xy(4, 1, 15, 15);
	public static final int WAND_HOLDER          = xy(5, 1, 14, 14);
	public static final int RING_HOLDER          = xy(6, 1, 8, 10);
	public static final int ARTIFACT_HOLDER      = xy(7, 1, 15, 15);
	public static final int TRINKET_HOLDER       = xy(8, 1, 16, 11);
	public static final int FOOD_HOLDER          = xy(9, 1, 15, 11);
	public static final int BOMB_HOLDER          = xy(10, 1, 10, 13);
	public static final int POTION_HOLDER        = xy(11, 1, 12, 14);
	public static final int SEED_HOLDER          = xy(12, 1, 10, 10);
	public static final int SCROLL_HOLDER        = xy(13, 1, 15, 14);
	public static final int STONE_HOLDER         = xy(14, 1, 14, 12);
	public static final int ELIXIR_HOLDER        = xy(15, 1, 12, 14);
	public static final int SPELL_HOLDER         = xy(16, 1, 8, 16);
	public static final int MOB_HOLDER           = xy(1, 2, 15, 14);
	public static final int DOCUMENT_HOLDER      = xy(2, 2, 10, 11);

	public static final int GOLD                 = xy(3, 2, 15, 13);
	public static final int ENERGY               = xy(4, 2, 16, 16);
	public static final int DEWDROP              = xy(6, 2, 10, 9);
	public static final int PETAL                = xy(7, 2, 8, 8);
	public static final int SANDBAG              = xy(8, 2, 10, 10);
	public static final int SPIRIT_ARROW         = xy(9, 2, 11, 11);
	public static final int SWORD_WAVE           = xy(10, 2, 12, 15);
	public static final int TENGU_BOMB           = xy(11, 2, 10, 10);
	public static final int TENGU_SHOCKER        = xy(12, 2, 10, 10);
	public static final int GEO_BOULDER          = xy(13, 2, 16, 15);
	public static final int ROUGH_RUBY           = xy(1, 5, 16, 16);
	public static final int ROUGH_DIAMOND        = xy(2, 5, 16, 16);
	public static final int ROUGH_TOPAZ          = xy(3, 5, 16, 16);
	public static final int RUBY                 = xy(4, 5, 16, 16);
	public static final int DIAMOND              = xy(5, 5, 16, 16);
	public static final int TOPAZ                = xy(6, 5, 16, 16);

	public static final int BONES                = xy(1, 3, 14, 11);
	public static final int REMAINS              = xy(2, 3, 14, 11);
	public static final int TOMB                 = xy(3, 3, 14, 15);
	public static final int GRAVE                = xy(4, 3, 14, 15);
	public static final int SKELETON_REMAINS     = xy(5, 3, 14, 11);

	public static final int CHEST                = xy(1, 4, 16, 14);
	public static final int LOCKED_CHEST         = xy(2, 4, 16, 14);
	public static final int CRYSTAL_CHEST        = xy(3, 4, 16, 14);
	public static final int EBONY_CHEST          = xy(4, 4, 16, 14);

	public static final int ANKH                 = xy(1, 6, 10, 16);
	public static final int STYLUS               = xy(2, 6, 12, 13);
	public static final int SEAL                 = xy(3, 6, 13, 13);
	public static final int TORCH                = xy(4, 6, 12, 15);
	public static final int BEACON               = xy(5, 6, 16, 15);
	public static final int HONEYPOT             = xy(6, 6, 14, 12);
	public static final int SHATTPOT             = xy(7, 6, 14, 12);
	public static final int IRON_KEY             = xy(8, 6, 8, 14);
	public static final int GOLDEN_KEY           = xy(9, 6, 8, 14);
	public static final int CRYSTAL_KEY          = xy(10, 6, 8, 14);
	public static final int WORN_KEY             = xy(11, 6, 8, 14);
	public static final int MASK                 = xy(12, 6, 11, 9);
	public static final int CROWN                = xy(13, 6, 13, 7);
	public static final int AMULET               = xy(14, 6, 16, 16);
	public static final int MASTERY              = xy(15, 6, 13, 16);
	public static final int KIT                  = xy(16, 6, 16, 15);
	public static final int SEAL_SHARD           = xy(1, 7, 12, 12);
	public static final int BROKEN_STAFF         = xy(2, 7, 14, 10);
	public static final int CLOAK_SCRAP          = xy(3, 7, 9, 9);
	public static final int BOW_FRAGMENT         = xy(4, 7, 12, 9);
	public static final int BROKEN_HILT          = xy(5, 7, 9, 9);
	public static final int TORN_PAGE            = xy(6, 7, 11, 13);
	public static final int TRINKET_CATA         = xy(1, 8, 12, 11);
	public static final int MIRROR_LINK          = xy(2, 8, 12, 11);

	public static final int BOMB                 = xy(1, 9, 10, 13);
	public static final int DBL_BOMB             = xy(2, 9, 14, 13);
	public static final int FIRE_BOMB            = xy(3, 9, 13, 12);
	public static final int FROST_BOMB           = xy(4, 9, 13, 12);
	public static final int REGROWTH_BOMB        = xy(5, 9, 13, 12);
	public static final int SMOKE_BOMB           = xy(6, 9, 13, 12);
	public static final int FLASHBANG            = xy(7, 9, 10, 13);
	public static final int HOLY_BOMB            = xy(8, 9, 10, 13);
	public static final int WOOLY_BOMB           = xy(9, 9, 10, 13);
	public static final int NOISEMAKER           = xy(10, 9, 10, 13);
	public static final int ARCANE_BOMB          = xy(11, 9, 10, 13);
	public static final int SHRAPNEL_BOMB        = xy(12, 9, 10, 13);
	public static final int SUPER_BOMB           = xy(13, 9, 10, 13);
	public static final int STUN_BOMB            = xy(14, 9, 10, 13);
	public static final int PSIONIC_BOMB         = xy(15, 9, 10, 13);
	public static final int EXORCISM_BOMB        = xy(16, 9, 10, 13);

	public static final int WORN_SHORTSWORD      = xy(1, 10, 13, 13);
	public static final int CUDGEL               = xy(2, 10, 15, 15);
	public static final int GLOVES               = xy(3, 10, 12, 16);
	public static final int RAPIER               = xy(4, 10, 13, 14);
	public static final int DAGGER               = xy(5, 10, 12, 13);
	public static final int MAGES_STAFF          = xy(6, 10, 15, 16);
	public static final int WARRIORS_SHORTSWORD  = xy(7, 10, 14, 15);

	public static final int SHORTSWORD           = xy(1, 11, 13, 13);
	public static final int HAND_AXE             = xy(2, 11, 12, 14);
	public static final int SPEAR                = xy(3, 11, 16, 16);
	public static final int QUARTERSTAFF         = xy(4, 11, 16, 16);
	public static final int DIRK                 = xy(5, 11, 13, 14);
	public static final int SICKLE               = xy(6, 11, 15, 15);

	public static final int SWORD                = xy(1, 12, 14, 14);
	public static final int MACE                 = xy(2, 12, 15, 15);
	public static final int SCIMITAR             = xy(3, 12, 13, 16);
	public static final int ROUND_SHIELD         = xy(4, 12, 16, 16);
	public static final int SAI                  = xy(5, 12, 16, 16);
	public static final int WHIP                 = xy(6, 12, 14, 14);

	public static final int LONGSWORD            = xy(1, 13, 15, 15);
	public static final int BATTLE_AXE           = xy(2, 13, 16, 16);
	public static final int FLAIL                = xy(3, 13, 14, 14);
	public static final int RUNIC_BLADE          = xy(4, 13, 14, 14);
	public static final int ASSASSINS_BLADE      = xy(5, 13, 14, 15);
	public static final int CROSSBOW             = xy(6, 13, 15, 15);
	public static final int KATANA               = xy(7, 13, 15, 16);

	public static final int DRAGONSLAYER         = xy(1, 14, 16, 16);
	public static final int WAR_HAMMER           = xy(2, 14, 16, 16);
	public static final int GLAIVE               = xy(3, 14, 16, 16);
	public static final int GREATAXE             = xy(4, 14, 12, 16);
	public static final int GREATSHIELD          = xy(5, 14, 12, 16);
	public static final int GAUNTLETS            = xy(6, 14, 13, 15);
	public static final int WAR_SCYTHE           = xy(7, 14, 14, 15);

	public static final int SPIRIT_BOW           = xy(1, 15, 16, 16);
	public static final int THROWING_SPIKE       = xy(2, 15, 11, 10);
	public static final int THROWING_KNIFE       = xy(3, 15, 12, 13);
	public static final int THROWING_STONE       = xy(4, 15, 12, 10);

	public static final int FISHING_SPEAR        = xy(1, 16, 11, 11, 2, 2);
	public static final int SHURIKEN             = xy(2, 16, 12, 12, 2, 2);
	public static final int THROWING_CLUB        = xy(3, 16, 12, 12, 2, 2);
	public static final int DETONATION           = xy(4, 16, 10, 10, 3, 3);

	public static final int THROWING_SPEAR       = xy(1, 17, 13, 13, 1, 1);
	public static final int BOLAS                = xy(2, 17, 15, 14, 1, 1);
	public static final int KUNAI                = xy(3, 17, 15, 15, 1, 1);

	public static final int JAVELIN              = xy(1, 18, 16, 16);
	public static final int TOMAHAWK             = xy(2, 18, 13, 13);
	public static final int BOOMERANG            = xy(3, 18, 14, 14);
	public static final int MAGIC_JAVELIN        = xy(4, 17, 16, 16);
	public static final int SKYFALL              = xy(4, 18, 16, 16);

	public static final int TRIDENT              = xy(1, 19, 16, 16);
	public static final int THROWING_HAMMER      = xy(2, 19, 12, 12);
	public static final int FORCE_CUBE           = xy(3, 19, 11, 12);
	public static final int SUNFIRE_JAVELIN      = xy(4, 19, 16, 16);

	public static final int DART                 = xy(1, 20, 15, 15, 0, 1);
	public static final int DARTS                = DART;
	public static final int ROT_DART             = xy(2, 20, 15, 15, 0, 1);
	public static final int INCENDIARY_DART      = xy(3, 20, 15, 15, 0, 1);
	public static final int ADRENALINE_DART      = xy(4, 20, 15, 15, 0, 1);
	public static final int HEALING_DART         = xy(5, 20, 15, 15, 0, 1);
	public static final int CHILLING_DART        = xy(6, 20, 15, 15, 0, 1);
	public static final int SHOCKING_DART        = xy(7, 20, 15, 15, 0, 1);
	public static final int POISON_DART          = xy(8, 20, 15, 15, 0, 1);
	public static final int CLEANSING_DART       = xy(9, 20, 15, 15, 0, 1);
	public static final int PARALYTIC_DART       = xy(10, 20, 15, 15, 0, 1);
	public static final int HOLY_DART            = xy(11, 20, 15, 15, 0, 1);
	public static final int DISPLACING_DART      = xy(12, 20, 15, 15, 0, 1);
	public static final int BLINDING_DART        = xy(13, 20, 15, 15, 0, 1);

	public static final int ARMOR_CLOTH          = xy(1, 21, 15, 12, 0, 1);
	public static final int ARMOR_LEATHER        = xy(2, 21, 14, 13, 0, 1);
	public static final int ARMOR_MAIL           = xy(3, 21, 14, 12, 0, 1);
	public static final int ARMOR_SCALE          = xy(4, 21, 14, 11, 0, 1);
	public static final int ARMOR_PLATE          = xy(5, 21, 12, 12, 0, 1);
	public static final int ARMOR_WARRIOR        = xy(6, 21, 12, 12, 0, 1);
	public static final int ARMOR_MAGE           = xy(7, 21, 15, 15, 0, 1);
	public static final int ARMOR_ROGUE          = xy(8, 21, 14, 12, 0, 1);
	public static final int ARMOR_HUNTRESS       = xy(9, 21, 13, 15, 0, 1);
	public static final int ARMOR_DUELIST        = xy(10, 21, 12, 13, 0, 1);
	public static final int ARMOR_CLERIC         = xy(11, 21, 13, 14, 0, 1);

	public static final int WAND_MAGIC_MISSILE   = xy(1, 22, 14, 14);
	public static final int WAND_FIREBOLT        = xy(2, 22, 14, 14);
	public static final int WAND_FROST           = xy(3, 22, 14, 14);
	public static final int WAND_LIGHTNING       = xy(4, 22, 14, 14);
	public static final int WAND_DISINTEGRATION  = xy(5, 22, 14, 14);
	public static final int WAND_PRISMATIC_LIGHT = xy(6, 22, 14, 14);
	public static final int WAND_CORROSION       = xy(7, 22, 14, 14);
	public static final int WAND_LIVING_EARTH    = xy(8, 22, 14, 14);
	public static final int WAND_BLAST_WAVE      = xy(9, 22, 14, 14);
	public static final int WAND_CORRUPTION      = xy(10, 22, 14, 14);
	public static final int WAND_WARDING         = xy(11, 22, 14, 14);
	public static final int WAND_REGROWTH        = xy(12, 22, 14, 14);
	public static final int WAND_TRANSFUSION     = xy(13, 22, 14, 14);
	public static final int WAND_PETRIFICATION   = xy(14, 22, 14, 14);

	public static final int RING_GARNET          = xy(1, 23, 8, 10);
	public static final int RING_RUBY            = xy(2, 23, 8, 10);
	public static final int RING_TOPAZ           = xy(3, 23, 8, 10);
	public static final int RING_EMERALD         = xy(4, 23, 8, 10);
	public static final int RING_ONYX            = xy(5, 23, 8, 10);
	public static final int RING_OPAL            = xy(6, 23, 8, 10);
	public static final int RING_TOURMALINE      = xy(7, 23, 8, 10);
	public static final int RING_SAPPHIRE        = xy(8, 23, 8, 10);
	public static final int RING_AMETHYST        = xy(9, 23, 8, 10);
	public static final int RING_QUARTZ          = xy(10, 23, 8, 10);
	public static final int RING_AGATE           = xy(11, 23, 8, 10);
	public static final int RING_DIAMOND         = xy(12, 23, 8, 10);
	public static final int RING_ZIRCON          = xy(13, 23, 8, 10);

	public static final int ARTIFACT_CLOAK       = xy(1, 24, 9, 15);
	public static final int ARTIFACT_ARMBAND     = xy(2, 24, 16, 13);
	public static final int ARTIFACT_CAPE        = xy(3, 24, 16, 14);
	public static final int ARTIFACT_TALISMAN    = xy(4, 24, 15, 13);
	public static final int ARTIFACT_HOURGLASS   = xy(5, 24, 13, 16);
	public static final int ARTIFACT_TOOLKIT     = xy(6, 24, 15, 13);
	public static final int ARTIFACT_SPELLBOOK   = xy(7, 24, 13, 16);
	public static final int ARTIFACT_BEACON      = xy(8, 24, 16, 16);
	public static final int ARTIFACT_CHAINS      = xy(9, 24, 16, 16);
	public static final int ARTIFACT_HORN1       = xy(10, 24, 15, 15);
	public static final int ARTIFACT_HORN2       = xy(11, 24, 15, 15);
	public static final int ARTIFACT_HORN3       = xy(12, 24, 15, 15);
	public static final int ARTIFACT_HORN4       = xy(13, 24, 15, 15);
	public static final int ARTIFACT_CHALICE1    = xy(14, 24, 12, 15);
	public static final int ARTIFACT_CHALICE2    = xy(15, 24, 12, 15);
	public static final int ARTIFACT_CHALICE3    = xy(16, 24, 12, 15);
	public static final int ARTIFACT_SANDALS     = xy(1, 25, 16, 6);
	public static final int ARTIFACT_SHOES       = xy(2, 25, 16, 6);
	public static final int ARTIFACT_BOOTS       = xy(3, 25, 16, 9);
	public static final int ARTIFACT_GREAVES     = xy(4, 25, 16, 14);
	public static final int ARTIFACT_ROSE1       = xy(5, 25, 14, 14);
	public static final int ARTIFACT_ROSE2       = xy(6, 25, 14, 14);
	public static final int ARTIFACT_ROSE3       = xy(7, 25, 14, 14);
	public static final int ARTIFACT_TOME        = xy(8, 25, 14, 16);
	public static final int ARTIFACT_KEY         = xy(9, 25, 8, 16);

	public static final int WISHING_RING         = xy(1, 26, 15, 15);

	public static final int RAT_SKULL            = xy(1, 27, 16, 11);
	public static final int PARCHMENT_SCRAP      = xy(2, 27, 10, 14);
	public static final int PETRIFIED_SEED       = xy(3, 27, 9, 9);
	public static final int EXOTIC_CRYSTALS      = xy(4, 27, 15, 13);
	public static final int MOSSY_CLUMP          = xy(5, 27, 12, 11);
	public static final int SUNDIAL              = xy(6, 27, 16, 12);
	public static final int CLOVER               = xy(7, 27, 11, 15);
	public static final int TRAP_MECHANISM       = xy(8, 27, 13, 15);
	public static final int MIMIC_TOOTH          = xy(9, 27, 8, 15);
	public static final int WONDROUS_RESIN       = xy(10, 27, 12, 11);
	public static final int EYE_OF_NEWT          = xy(11, 27, 12, 12);
	public static final int SALT_CUBE            = xy(12, 27, 12, 13);
	public static final int BLOOD_VIAL           = xy(13, 27, 6, 15);
	public static final int OBLIVION_SHARD       = xy(14, 27, 7, 14);
	public static final int CHAOTIC_CENSER       = xy(15, 27, 13, 15);
	public static final int FERRET_TUFT          = xy(16, 27, 16, 15);
	public static final int SPYGLASS             = xy(1, 28, 15, 15);

	public static final int SCROLL_KAUNAN        = xy(1, 29, 15, 14);
	public static final int SCROLL_SOWILO        = xy(2, 29, 15, 14);
	public static final int SCROLL_LAGUZ         = xy(3, 29, 15, 14);
	public static final int SCROLL_YNGVI         = xy(4, 29, 15, 14);
	public static final int SCROLL_GYFU          = xy(5, 29, 15, 14);
	public static final int SCROLL_RAIDO         = xy(6, 29, 15, 14);
	public static final int SCROLL_ISAZ          = xy(7, 29, 15, 14);
	public static final int SCROLL_MANNAZ        = xy(8, 29, 15, 14);
	public static final int SCROLL_NAUDIZ        = xy(9, 29, 15, 14);
	public static final int SCROLL_BERKANAN      = xy(10, 29, 15, 14);
	public static final int SCROLL_ODAL          = xy(11, 29, 15, 14);
	public static final int SCROLL_TIWAZ         = xy(12, 29, 15, 14);
	public static final int SCROLL_MAGIC_MAP     = xy(15, 29, 16, 14);
	public static final int DUNGEON_BLUEPRINT    = xy(16, 29, 16, 14);
	public static final int ARCANE_RESIN         = xy(3, 8, 12, 11);

	public static final int EXOTIC_KAUNAN        = xy(1, 30, 15, 14);
	public static final int EXOTIC_SOWILO        = xy(2, 30, 15, 14);
	public static final int EXOTIC_LAGUZ         = xy(3, 30, 15, 14);
	public static final int EXOTIC_YNGVI         = xy(4, 30, 15, 14);
	public static final int EXOTIC_GYFU          = xy(5, 30, 15, 14);
	public static final int EXOTIC_RAIDO         = xy(6, 30, 15, 14);
	public static final int EXOTIC_ISAZ          = xy(7, 30, 15, 14);
	public static final int EXOTIC_MANNAZ        = xy(8, 30, 15, 14);
	public static final int EXOTIC_NAUDIZ        = xy(9, 30, 15, 14);
	public static final int EXOTIC_BERKANAN      = xy(10, 30, 15, 14);
	public static final int EXOTIC_ODAL          = xy(11, 30, 15, 14);
	public static final int EXOTIC_TIWAZ         = xy(12, 30, 15, 14);

	public static final int STONE_AGGRESSION     = xy(1, 31, 14, 12);
	public static final int STONE_AUGMENTATION   = xy(2, 31, 14, 12);
	public static final int STONE_FEAR           = xy(3, 31, 14, 12);
	public static final int STONE_BLAST          = xy(4, 31, 14, 12);
	public static final int STONE_BLINK          = xy(5, 31, 14, 12);
	public static final int STONE_CLAIRVOYANCE   = xy(6, 31, 14, 12);
	public static final int STONE_SLEEP          = xy(7, 31, 14, 12);
	public static final int STONE_DETECT         = xy(8, 31, 14, 12);
	public static final int STONE_ENCHANT        = xy(9, 31, 14, 12);
	public static final int STONE_FLOCK          = xy(10, 31, 14, 12);
	public static final int STONE_INTUITION      = xy(11, 31, 14, 12);
	public static final int STONE_SHOCK          = xy(12, 31, 14, 12);

	public static final int POTION_CRIMSON       = xy(1, 32, 12, 14);
	public static final int POTION_AMBER         = xy(2, 32, 12, 14);
	public static final int POTION_GOLDEN        = xy(3, 32, 12, 14);
	public static final int POTION_JADE          = xy(4, 32, 12, 14);
	public static final int POTION_TURQUOISE     = xy(5, 32, 12, 14);
	public static final int POTION_AZURE         = xy(6, 32, 12, 14);
	public static final int POTION_INDIGO        = xy(7, 32, 12, 14);
	public static final int POTION_MAGENTA       = xy(8, 32, 12, 14);
	public static final int POTION_BISTRE        = xy(9, 32, 12, 14);
	public static final int POTION_CHARCOAL      = xy(10, 32, 12, 14);
	public static final int POTION_SILVER        = xy(11, 32, 12, 14);
	public static final int POTION_IVORY         = xy(12, 32, 12, 14);
	public static final int LIQUID_METAL         = xy(14, 32, 8, 15);

	public static final int EXOTIC_CRIMSON       = xy(1, 33, 12, 13);
	public static final int EXOTIC_AMBER         = xy(2, 33, 12, 13);
	public static final int EXOTIC_GOLDEN        = xy(3, 33, 12, 13);
	public static final int EXOTIC_JADE          = xy(4, 33, 12, 13);
	public static final int EXOTIC_TURQUOISE     = xy(5, 33, 12, 13);
	public static final int EXOTIC_AZURE         = xy(6, 33, 12, 13);
	public static final int EXOTIC_INDIGO        = xy(7, 33, 12, 13);
	public static final int EXOTIC_MAGENTA       = xy(8, 33, 12, 13);
	public static final int EXOTIC_BISTRE        = xy(9, 33, 12, 13);
	public static final int EXOTIC_CHARCOAL      = xy(10, 33, 12, 13);
	public static final int EXOTIC_SILVER        = xy(11, 33, 12, 13);
	public static final int EXOTIC_IVORY         = xy(12, 33, 12, 13);

	public static final int SEED_ROTBERRY        = xy(1, 34, 10, 10);
	public static final int SEED_FIREBLOOM       = xy(2, 34, 10, 10);
	public static final int SEED_SWIFTTHISTLE    = xy(3, 34, 10, 10);
	public static final int SEED_SUNGRASS        = xy(4, 34, 10, 10);
	public static final int SEED_ICECAP          = xy(5, 34, 10, 10);
	public static final int SEED_STORMVINE       = xy(6, 34, 10, 10);
	public static final int SEED_SORROWMOSS      = xy(7, 34, 10, 10);
	public static final int SEED_MAGEROYAL       = xy(8, 34, 10, 10);
	public static final int SEED_EARTHROOT       = xy(9, 34, 10, 10);
	public static final int SEED_STARFLOWER      = xy(10, 34, 10, 10);
	public static final int SEED_FADELEAF        = xy(11, 34, 10, 10);
	public static final int SEED_BLINDWEED       = xy(12, 34, 10, 10);

	public static final int BREW_INFERNAL        = xy(1, 35, 11, 13);
	public static final int BREW_BLIZZARD        = xy(2, 35, 11, 13);
	public static final int BREW_SHOCKING        = xy(3, 35, 12, 14);
	public static final int BREW_CAUSTIC         = xy(4, 35, 12, 14);
	public static final int BREW_AQUA            = xy(5, 35, 9, 11);
	public static final int BREW_UNSTABLE        = xy(6, 35, 11, 13);
	public static final int BREW_STEAM           = xy(7, 35, 12, 14);

	public static final int ELIXIR_HONEY         = xy(1, 36, 12, 14);
	public static final int ELIXIR_AQUA          = xy(2, 36, 12, 14);
	public static final int ELIXIR_MIGHT         = xy(3, 36, 12, 14);
	public static final int ELIXIR_DRAGON        = xy(4, 36, 12, 14);
	public static final int ELIXIR_TOXIC         = xy(5, 36, 12, 14);
	public static final int ELIXIR_ICY           = xy(6, 36, 12, 14);
	public static final int ELIXIR_ARCANE        = xy(7, 36, 12, 14);
	public static final int ELIXIR_FEATHER       = xy(8, 36, 12, 14);
	public static final int ELIXIR_KINETIC       = xy(9, 36, 12, 14);
	public static final int ELIXIR_HEARING       = xy(10, 36, 12, 14);

	public static final int WILD_ENERGY          = xy(1, 37, 6, 15);
	public static final int PHASE_SHIFT          = xy(2, 37, 12, 10);
	public static final int TELE_GRAB            = xy(3, 37, 10, 10);
	public static final int UNSTABLE_SPELL       = xy(4, 37, 12, 13);
	public static final int CURSE_INFUSE         = xy(5, 37, 10, 16);
	public static final int MAGIC_INFUSE         = xy(6, 37, 10, 14);
	public static final int ALCHEMIZE            = xy(7, 37, 12, 12);
	public static final int RECYCLE              = xy(8, 37, 12, 13);
	public static final int RECLAIM_TRAP         = xy(9, 37, 14, 11);
	public static final int RETURN_BEACON        = xy(10, 37, 8, 16);
	public static final int SUMMON_ELE           = xy(11, 37, 8, 16);
	public static final int SUMMON_ELE_FIRE      = xy(12, 37, 8, 16);
	public static final int SUMMON_ELE_FROST     = xy(13, 37, 8, 16);
	public static final int SUMMON_ELE_SHOCK     = xy(14, 37, 8, 16);
	public static final int SUMMON_ELE_CHAOS     = xy(15, 37, 8, 16);
	public static final int BLINDING_CRYSTAL     = xy(16, 37, 16, 16);

	public static final int MEAT                 = xy(1, 38, 15, 11);
	public static final int STEAK                = xy(2, 38, 15, 11);
	public static final int STEWED               = xy(3, 38, 15, 11);
	public static final int OVERPRICED           = xy(4, 38, 14, 11);
	public static final int CARPACCIO            = xy(5, 38, 15, 11);
	public static final int RATION               = xy(6, 38, 16, 12);
	public static final int PASTY                = xy(7, 38, 16, 11);
	public static final int MEAT_PIE             = xy(8, 38, 16, 12);
	public static final int BLANDFRUIT           = xy(9, 38, 9, 12);
	public static final int BLAND_CHUNKS         = xy(10, 38, 14, 6);
	public static final int BERRY                = xy(11, 38, 9, 11);
	public static final int PHANTOM_MEAT         = xy(12, 38, 15, 11);
	public static final int SUPPLY_RATION        = xy(13, 38, 16, 12);

	public static final int STEAMED_FISH         = xy(1, 39, 16, 12);
	public static final int FISH_LEFTOVER        = xy(2, 39, 16, 12);
	public static final int CHOC_AMULET          = xy(3, 39, 16, 16);
	public static final int EASTER_EGG           = xy(4, 39, 12, 14);
	public static final int RAINBOW_POTION       = xy(5, 39, 12, 14);
	public static final int SHATTERED_CAKE       = xy(6, 39, 14, 13);
	public static final int PUMPKIN_PIE          = xy(7, 39, 16, 12);
	public static final int VANILLA_CAKE         = xy(8, 39, 14, 13);
	public static final int CANDY_CANE           = xy(9, 39, 13, 16);
	public static final int SPARKLING_POTION     = xy(10, 39, 7, 16);

	public static final int DUST                 = xy(2, 40, 12, 11);
	public static final int CANDLE               = xy(3, 40, 12, 12);
	public static final int EMBER                = xy(4, 40, 12, 11);
	public static final int PICKAXE              = xy(5, 40, 14, 14);
	public static final int ORE                  = xy(6, 40, 15, 15);
	public static final int TOKEN                = xy(7, 40, 12, 12);
	public static final int BLOB                 = xy(8, 40, 10, 9);
	public static final int SHARD                = xy(9, 40, 8, 10);
	public static final int ESCAPE               = xy(10, 40, 8, 16);
	public static final int STATUE               = xy(11, 40, 10, 16);

	public static final int WATERSKIN            = xy(1, 41, 16, 14);
	public static final int BACKPACK             = xy(2, 41, 16, 16);
	public static final int POUCH                = xy(3, 41, 14, 15);
	public static final int HOLDER               = xy(4, 41, 16, 16);
	public static final int BANDOLIER            = xy(5, 41, 15, 16);
	public static final int HOLSTER              = xy(6, 41, 15, 16);
	public static final int VIAL                 = xy(7, 41, 12, 12);
	public static final int MAGIC_POCKET         = xy(8, 41, 16, 16);

	public static final int GUIDE_PAGE           = xy(1, 42, 10, 11);
	public static final int ALCH_PAGE            = xy(2, 42, 10, 11);
	public static final int SEWER_PAGE           = xy(3, 42, 10, 11);
	public static final int PRISON_PAGE          = xy(4, 42, 10, 11);
	public static final int CAVES_PAGE           = xy(5, 42, 10, 11);
	public static final int CITY_PAGE            = xy(6, 42, 10, 11);
	public static final int HALLS_PAGE           = xy(7, 42, 10, 11);

	// Smaller icons shown alongside item sprites.
	public static class Icons {

		public static final int SIZE = 8;
		public static final TextureFilm film = new TextureFilm(Assets.Sprites.ITEM_ICONS);

		private static int xy(int column, int row, int width, int height){
			int id = cellId(column, row);
			int x = (column - 1) * SIZE;
			int y = (row - 1) * SIZE;
			film.add(id, x, y, x + width, y + height);
			return id;
		}

		public static final int RING_ACCURACY        = xy(1, 1, 7, 7);
		public static final int RING_ARCANA          = xy(2, 1, 7, 7);
		public static final int RING_ELEMENTS        = xy(3, 1, 7, 7);
		public static final int RING_ENERGY          = xy(4, 1, 7, 5);
		public static final int RING_EVASION         = xy(5, 1, 7, 7);
		public static final int RING_FORCE           = xy(6, 1, 5, 6);
		public static final int RING_FUROR           = xy(7, 1, 7, 6);
		public static final int RING_HASTE           = xy(8, 1, 6, 6);
		public static final int RING_MIGHT           = xy(9, 1, 7, 7);
		public static final int RING_SHARPSHOOT      = xy(10, 1, 7, 7);
		public static final int RING_TENACITY        = xy(11, 1, 6, 6);
		public static final int RING_WEALTH          = xy(12, 1, 7, 6);
		public static final int RING_SPELLPOWER      = xy(13, 1, 8, 8);

		public static final int SCROLL_UPGRADE       = xy(1, 3, 7, 7);
		public static final int SCROLL_IDENTIFY      = xy(2, 3, 4, 7);
		public static final int SCROLL_REMCURSE      = xy(3, 3, 7, 7);
		public static final int SCROLL_MIRRORIMG     = xy(4, 3, 7, 5);
		public static final int SCROLL_RECHARGE      = xy(5, 3, 7, 5);
		public static final int SCROLL_TELEPORT      = xy(6, 3, 7, 7);
		public static final int SCROLL_LULLABY       = xy(7, 3, 7, 6);
		public static final int SCROLL_MAGICMAP      = xy(8, 3, 7, 7);
		public static final int SCROLL_RAGE          = xy(9, 3, 6, 6);
		public static final int SCROLL_RETRIB        = xy(10, 3, 5, 6);
		public static final int SCROLL_TERROR        = xy(11, 3, 5, 7);
		public static final int SCROLL_TRANSMUTE     = xy(12, 3, 7, 7);

		public static final int SCROLL_ENCHANT       = xy(1, 4, 7, 7);
		public static final int SCROLL_DIVINATE      = xy(2, 4, 7, 6);
		public static final int SCROLL_ANTIMAGIC     = xy(3, 4, 7, 7);
		public static final int SCROLL_PRISIMG       = xy(4, 4, 5, 7);
		public static final int SCROLL_MYSTENRG      = xy(5, 4, 7, 5);
		public static final int SCROLL_PASSAGE       = xy(6, 4, 5, 7);
		public static final int SCROLL_SIREN         = xy(7, 4, 7, 6);
		public static final int SCROLL_FORESIGHT     = xy(8, 4, 7, 5);
		public static final int SCROLL_CHALLENGE     = xy(9, 4, 7, 7);
		public static final int SCROLL_PSIBLAST      = xy(10, 4, 5, 6);
		public static final int SCROLL_DREAD         = xy(11, 4, 5, 7);
		public static final int SCROLL_METAMORPH     = xy(12, 4, 7, 7);

		public static final int POTION_STRENGTH      = xy(1, 6, 7, 7);
		public static final int POTION_HEALING       = xy(2, 6, 6, 7);
		public static final int POTION_MINDVIS       = xy(3, 6, 7, 5);
		public static final int POTION_FROST         = xy(4, 6, 7, 7);
		public static final int POTION_LIQFLAME      = xy(5, 6, 5, 7);
		public static final int POTION_TOXICGAS      = xy(6, 6, 7, 7);
		public static final int POTION_HASTE         = xy(7, 6, 6, 6);
		public static final int POTION_INVIS         = xy(8, 6, 5, 7);
		public static final int POTION_LEVITATE      = xy(9, 6, 6, 7);
		public static final int POTION_PARAGAS       = xy(10, 6, 7, 7);
		public static final int POTION_PURITY        = xy(11, 6, 5, 7);
		public static final int POTION_EXP           = xy(12, 6, 7, 7);

		public static final int POTION_MASTERY       = xy(1, 7, 7, 7);
		public static final int POTION_SHIELDING     = xy(2, 7, 6, 6);
		public static final int POTION_MAGISIGHT     = xy(3, 7, 7, 5);
		public static final int POTION_SNAPFREEZ     = xy(4, 7, 7, 7);
		public static final int POTION_DRGBREATH     = xy(5, 7, 7, 7);
		public static final int POTION_CORROGAS      = xy(6, 7, 7, 7);
		public static final int POTION_STAMINA       = xy(7, 7, 6, 6);
		public static final int POTION_SHROUDFOG     = xy(8, 7, 7, 7);
		public static final int POTION_STRMCLOUD     = xy(9, 7, 7, 7);
		public static final int POTION_EARTHARMR     = xy(10, 7, 6, 6);
		public static final int POTION_CLEANSE       = xy(11, 7, 7, 7);
		public static final int POTION_DIVINE        = xy(12, 7, 7, 7);
	}
}
