package com.shatteredpixel.shatteredpixeldungeon.items;

import com.badlogic.gdx.utils.IntArray;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

import java.util.Arrays;
import java.util.Comparator;

/** 珠宝共用一格。入袋顺序用于重建外观，各品种的数量用于交易与图鉴。 */
public class Gem extends Item {

	public enum Type {
		ROUGH_RUBY(ItemSpriteSheet.ROUGH_RUBY, 300, RoughRuby.class),
		ROUGH_DIAMOND(ItemSpriteSheet.ROUGH_DIAMOND, 300, RoughDiamond.class),
		ROUGH_TOPAZ(ItemSpriteSheet.ROUGH_TOPAZ, 300, RoughTopaz.class),
		RUBY(ItemSpriteSheet.RUBY, 600, Ruby.class),
		DIAMOND(ItemSpriteSheet.DIAMOND, 600, Diamond.class),
		TOPAZ(ItemSpriteSheet.TOPAZ, 600, Topaz.class);

		public final int image;
		public final int price;
		public final Class<? extends Gem> entry;

		Type(int image, int price, Class<? extends Gem> entry) {
			this.image = image;
			this.price = price;
			this.entry = entry;
		}
	}

	// 图鉴和物资箱通过物品类索引条目，各品种仍可混装在同一堆。
	public static class RoughRuby extends Gem { public RoughRuby() { super(Type.ROUGH_RUBY, 1); } }
	public static class RoughDiamond extends Gem { public RoughDiamond() { super(Type.ROUGH_DIAMOND, 1); } }
	public static class RoughTopaz extends Gem { public RoughTopaz() { super(Type.ROUGH_TOPAZ, 1); } }
	public static class Ruby extends Gem { public Ruby() { super(Type.RUBY, 1); } }
	public static class Diamond extends Gem { public Diamond() { super(Type.DIAMOND, 1); } }
	public static class Topaz extends Gem { public Topaz() { super(Type.TOPAZ, 1); } }

	private static final Type[] TYPES = Type.values();
	private static final java.util.Random APPEARANCE = new java.util.Random();
	private final IntArray pieces = new IntArray();
	private final int[] counts = new int[TYPES.length];
	private long layoutSeed = APPEARANCE.nextLong();
	private Stone[] layout;
	private int thrownType = -1;

	public Gem() {
		this(Type.ROUGH_RUBY, 1);
	}

	public Gem(Type type, int amount) {
		stackable = true;
		levelKnown = cursedKnown = true;
		defaultAction = AC_THROW;
		usesTargeting = true;
		image = type.image;
		addPieces(type.ordinal(), amount);
	}

	private void addPieces(int kind, int amount) {
		pieces.ensureCapacity(amount);
		for (int i = 0; i < amount; i++) pieces.add(kind);
		counts[kind] += amount;
		quantity = pieces.size;
		layout = null;
	}

	public static Item generateTreasure() {
		if (Dungeon.depth >= 1 && Dungeon.depth <= 24) {
			float roll = Random.Float();
			if (roll < 0.15f) return new Gem(Random.oneOf(Type.ROUGH_RUBY, Type.ROUGH_DIAMOND, Type.ROUGH_TOPAZ), 1);
			if (roll < 0.20f) return new Gem(Random.oneOf(Type.RUBY, Type.DIAMOND, Type.TOPAZ), 1);
		}
		return new Gold().random();
	}

	@Override
	public synchronized Item random() {
		quantity(0);
		Type type = Random.element(TYPES);
		image = type.image;
		addPieces(type.ordinal(), 1);
		return this;
	}

	@Override
	public synchronized Item merge(Item other) {
		if (isSimilar(other)) {
			Gem gems = (Gem) other;
			gems.image = gems.image();
			pieces.addAll(gems.pieces);
			for (int i = 0; i < counts.length; i++) counts[i] += gems.counts[i];
			super.merge(other);
			gems.quantity(0);
			layout = null;
		}
		return this;
	}

	private int randomType() {
		int kinds = 0;
		for (int count : counts) if (count > 0) kinds++;
		int choice = Random.Int(kinds);
		for (int i = 0; i < counts.length; i++) {
			if (counts[i] > 0 && choice-- == 0) return i;
		}
		throw new IllegalStateException("Empty gem pile");
	}

	@Override
	public void cast(Hero user, int dst) {
		thrownType = randomType();
		super.cast(user, dst);
	}

	@Override
	public synchronized Item split(int amount) {
		if (amount <= 0 || amount >= quantity) return null;
		Gem split = (Gem) duplicate();
		split.quantity(0);
		for (int i = 0; i < amount; i++) {
			int kind = thrownType >= 0 ? thrownType : randomType();
			thrownType = -1;
			pieces.removeIndex(pieces.lastIndexOf(kind));
			counts[kind]--;
			split.addPieces(kind, 1);
		}
		quantity = pieces.size;
		layout = null;
		return split;
	}

	@Override
	protected void onThrow(int cell) {
		thrownType = -1;
		super.onThrow(cell);
	}

	@Override
	public synchronized Item quantity(int value) {
		if (value <= 0) {
			pieces.clear();
			Arrays.fill(counts, 0);
			quantity = 0;
			layout = null;
		} else if (value < quantity) {
			split(quantity - value);
		} else if (value > quantity) {
			addPieces(pieces.size == 0 ? 0 : pieces.first(), value - quantity);
		}
		return this;
	}

	@Override
	public Item virtual() {
		return duplicate().quantity(0);
	}

	@Override
	public int image() {
		if (thrownType >= 0) return TYPES[thrownType].image;
		return pieces.size > 0 ? TYPES[pieces.first()].image : image;
	}

	@Override
	public String name() {
		if (pieces.size > 0 && counts[pieces.first()] == quantity) {
			return Messages.get(TYPES[pieces.first()].entry, "name");
		}
		return Messages.get(Gem.class, "name");
	}

	@Override
	public String desc() {
		if (pieces.size > 0 && counts[pieces.first()] == quantity) {
			return Messages.get(TYPES[pieces.first()].entry, "desc");
		}
		StringBuilder description = new StringBuilder(Messages.get(Gem.class, "desc"));
		for (Type type : TYPES) {
			if (counts[type.ordinal()] > 0) {
				description.append("\n").append(Messages.get(Gem.class, "contents",
						Messages.get(type.entry, "name"), counts[type.ordinal()]));
			}
		}
		return description.toString();
	}

	@Override
	protected void recordDiscovery() {
		for (Type type : TYPES) {
			if (counts[type.ordinal()] > 0) {
				if (!Catalog.isSeen(type.entry)) Catalog.setSeen(type.entry);
				Statistics.itemTypesDiscovered.add(type.entry);
			}
		}
	}

	public void recordSale() {
		recordDiscovery();
		for (Type type : TYPES) {
			if (counts[type.ordinal()] > 0) Catalog.countUses(type.entry, counts[type.ordinal()]);
		}
	}

	@Override
	public int value() {
		int total = 0;
		for (Type type : TYPES) total += counts[type.ordinal()] * type.price;
		return total;
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	@Override
	public boolean isIdentified() {
		return true;
	}

	public static class Stone {
		public final Type type;
		public final float x, y, height, angle, scale;
		public final float shadowOffset, light;

		private Stone(Type type, float x, float y, float height, float angle, float scale) {
			this.type = type;
			this.x = x;
			this.y = y;
			this.height = height;
			this.angle = angle;
			this.scale = scale;
			// 袋底中央更深，袋壁和叠起的珠宝都更靠近袋口。
			shadowOffset = 0.32f + 0.20f * Math.min(height, 4f);
			light = 0.79f + 0.06f * Math.min(height, 3.5f);
		}
	}

	public synchronized Stone[] layout() {
		if (layout != null) return layout;
		java.util.Random random = new java.util.Random(layoutSeed);
		Stone[] stones = new Stone[pieces.size];
		// 格内的高度场起初是凹面。每落下一颗，就给后来的珠宝留下一个圆顶形的支撑面。
		float[][] surface = new float[17][17];
		for (int y = 0; y < 17; y++) {
			for (int x = 0; x < 17; x++) {
				surface[y][x] = 0.075f * ((x-8)*(x-8) + (y-8)*(y-8));
			}
		}
		for (int i = 0; i < stones.length; i++) {
			float angle = random.nextFloat() * 360f;
			float scale = 0.35f + random.nextFloat() * 0.04f;
			double radians = Math.toRadians(angle);
			float radius = 7.45f - 8 * scale * (float)(Math.abs(Math.cos(radians)) + Math.abs(Math.sin(radians)));
			float bestX = 8, bestY = 8, lowest = Float.MAX_VALUE;
			for (int sample = 0; sample < 24; sample++) {
				double direction = random.nextDouble() * 2 * Math.PI;
				float distance = radius * (float)Math.sqrt(random.nextFloat());
				float x = 8 + distance * (float)Math.cos(direction);
				float y = 8 + distance * (float)Math.sin(direction);
				int ix = (int)x, iy = (int)y;
				float fx = x - ix, fy = y - iy;
				float h = (1-fy) * ((1-fx)*surface[iy][ix] + fx*surface[iy][ix+1])
						+ fy * ((1-fx)*surface[iy+1][ix] + fx*surface[iy+1][ix+1]);
				if (h < lowest) {
					lowest = h;
					bestX = x;
					bestY = y;
				}
			}
			stones[i] = new Stone(TYPES[pieces.get(i)], bestX, bestY, lowest, angle, scale);
			float footprint = 11 * scale;
			for (int y = Math.max(0, (int)(bestY-footprint)); y <= Math.min(16, bestY+footprint); y++) {
				for (int x = Math.max(0, (int)(bestX-footprint)); x <= Math.min(16, bestX+footprint); x++) {
					float dx = x-bestX, dy = y-bestY;
					float dome = 1 - (dx*dx + dy*dy) / (footprint*footprint);
					if (dome > 0) surface[y][x] = Math.max(surface[y][x], lowest + 1.9f*dome);
				}
			}
		}
		Arrays.sort(stones, Comparator.comparingDouble(stone -> stone.height));
		return layout = stones;
	}

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		String[] order = new String[pieces.size];
		for (int i = 0; i < order.length; i++) order[i] = TYPES[pieces.get(i)].name();
		bundle.put("gem_order", order);
		bundle.put("gem_seed", layoutSeed);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		quantity(0);
		if (bundle.contains("gem_order")) {
			layoutSeed = bundle.getLong("gem_seed");
			for (String kind : bundle.getStringArray("gem_order")) addPieces(Type.valueOf(kind).ordinal(), 1);
		} else {
			int[] oldCounts = bundle.getIntArray("gem_counts");
			for (int i = 0; i < Math.min(oldCounts.length, counts.length); i++) addPieces(i, oldCounts[i]);
		}
		thrownType = -1;
	}
}
