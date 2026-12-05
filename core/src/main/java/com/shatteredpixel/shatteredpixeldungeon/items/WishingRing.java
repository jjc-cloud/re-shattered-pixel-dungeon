package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CounterBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invulnerability;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.watabou.noosa.Image;
import com.watabou.utils.Random;

public class WishingRing extends ConsumableAccessory {

	private static final String AC_WISH = "WISH";

	{
		image = ItemSpriteSheet.WISHING_RING;
		charges = 3;
		useAction = AC_WISH;
	}

	@Override
	public void execute(Hero hero, String action) {
		super.execute(hero, action);
		if (!AC_WISH.equals(action) || !isEquipped(hero) || charges <= 0) return;

		GameScene.show(new WndOptions(new ItemSprite(this), actionName(action, hero), "",
				Messages.get(this, "protection"), Messages.get(this, "wealth"), Messages.get(this, "power")) {
			@Override
			protected boolean hasIcon(int index) {
				return true;
			}

			@Override
			protected Image getIcon(int index) {
				int[] icons = {ItemSpriteSheet.ANKH, ItemSpriteSheet.GOLD, ItemSpriteSheet.GLAIVE};
				return new ItemSprite(icons[index]);
			}

			@Override
			protected void onSelect(int index) {
				if (!spendCharge(hero)) return;
				switch (index) {
					case 0:
						for (Buff buff : hero.buffs()) {
							if (buff.type == Buff.buffType.NEGATIVE) buff.detach();
						}
						Buff.prolong(hero, Invulnerability.class, Actor.TICK);
						hero.spendAndNextConstant(Actor.TICK);
						break;
					case 1:
						Item treasure = Random.Int(2) == 0 ? new Gold(300)
								: new Gem(Random.oneOf(Gem.Type.RUBY, Gem.Type.DIAMOND, Gem.Type.TOPAZ), 1);
						Dungeon.level.drop(treasure, hero.pos).sprite.drop();
						break;
					case 2:
						Buff.count(hero, Unstoppable.class, 3);
						break;
				}
			}
		});
	}

	@Override
	public int value() {
		return charges * 500;
	}

	public static class Unstoppable extends CounterBuff {
		{
			type = buffType.POSITIVE;
		}

		public int empower(int damage) {
			countDown(1);
			if (count() <= 0) detach();
			return damage * 2;
		}
	}
}
