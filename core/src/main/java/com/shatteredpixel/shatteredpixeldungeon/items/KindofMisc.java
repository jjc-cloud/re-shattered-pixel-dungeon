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

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;


public abstract class KindofMisc extends EquipableItem {

	@Override
	public boolean doEquip(final Hero hero) {

		final KindofMisc[] slots = {hero.belongings.artifact, hero.belongings.misc,
				hero.belongings.ring, hero.belongings.extraMisc};
		int count = hero.hasWeaponSlots() ? 3 : 4;
		int preferred = this instanceof Ring ? 2 : 0;
		int[] order = this instanceof ConsumableAccessory ? new int[]{1, 3, 0, 2}
				: new int[]{preferred, 1, 3, 2 - preferred};

		// For each possible vacancy, find the slot this item can occupy.
		// A compatible equipped item can move into that vacancy to make room.
		int[] destinations = new int[count];
		for (int vacancy = 0; vacancy < count; vacancy++) {
			destinations[vacancy] = -1;
			if (fitsSlot(vacancy)) {
				destinations[vacancy] = vacancy;
			} else {
				for (int from : order) {
					if (from < count && fitsSlot(from) && slots[from] != null && slots[from].fitsSlot(vacancy)) {
						destinations[vacancy] = from;
						break;
					}
				}
			}
		}
		for (int vacancy : order) {
			if (vacancy < count && slots[vacancy] == null && destinations[vacancy] >= 0) {
				equipInSlot(hero, slots, vacancy, destinations[vacancy]);
				return true;
			}
		}

		String[] names = new String[count];
		for (int i = 0; i < count; i++) {
			names[i] = slots[i] == null ? "---" : Messages.titleCase(slots[i].title());
		}
		for (Bag bag : hero.belongings.getBags()) {
			if (!bag.items.contains(this)) continue;
			GameScene.show(new WndOptions(new ItemSprite(this),
					Messages.get(KindofMisc.class, "unequip_title"),
					Messages.get(KindofMisc.class, "unequip_message"), names) {
				@Override
				protected void onSelect(int index) {
					int quickslot = Dungeon.quickslot.getSlot(KindofMisc.this);
					slotOfUnequipped = -1;
					// Make room for the outgoing item even when the source bag is full.
					if (!bag.items.remove(KindofMisc.this)) return;
					boolean swapped = slots[index].doUnequip(hero, true, false);
					bag.items.add(KindofMisc.this);
					if (!swapped) return;
					KindofMisc.this.doEquip(hero);
					if (quickslot != -1) Dungeon.quickslot.setSlot(quickslot, KindofMisc.this);
					else if (slotOfUnequipped != -1 && defaultAction() != null) {
						Dungeon.quickslot.setSlot(slotOfUnequipped, KindofMisc.this);
					}
					updateQuickslot();
				}

				@Override
				protected boolean enabled(int index) {
					return slots[index] != null && destinations[index] >= 0;
				}
			});
			break;
		}
		return false;
	}

	private boolean fitsSlot(int slot) {
		return this instanceof ConsumableAccessory || slot == 1 || slot == 3
				|| (slot == 0 && this instanceof Artifact) || (slot == 2 && this instanceof Ring);
	}

	private void equipInSlot(Hero hero, KindofMisc[] slots, int vacancy, int destination) {
		slots[vacancy] = slots[destination];
		slots[destination] = this;
		hero.belongings.artifact = slots[0];
		hero.belongings.misc = slots[1];
		hero.belongings.ring = slots[2];
		hero.belongings.extraMisc = slots[3];

		detach(hero.belongings.backpack);
		Talent.onItemEquipped(hero, this);
		activate(hero);
		cursedKnown = true;
		if (cursed) {
			equipCursed(hero);
			GLog.n(Messages.get(this, "equip_cursed", this));
		}
		hero.spendAndNext(timeToEquip(hero));
	}

	@Override
	public boolean doUnequip(Hero hero, boolean collect, boolean single) {
		if (super.doUnequip(hero, collect, single)){

			if (hero.belongings.artifact == this) {
				hero.belongings.artifact = null;
			} else if (hero.belongings.misc == this) {
				hero.belongings.misc = null;
			} else if (hero.belongings.ring == this){
				hero.belongings.ring = null;
			} else if (hero.belongings.extraMisc == this) {
				hero.belongings.extraMisc = null;
			}

			return true;

		} else {

			return false;

		}
	}

	@Override
	public boolean isEquipped( Hero hero ) {
		return hero != null && (hero.belongings.artifact() == this
				|| hero.belongings.misc() == this
				|| hero.belongings.ring() == this || hero.belongings.extraMisc() == this);
	}

}
