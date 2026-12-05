package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.watabou.utils.Bundle;

import java.util.ArrayList;
import java.util.Iterator;

/** An accessory whose charges are spent permanently. */
public abstract class ConsumableAccessory extends KindofMisc {

	protected int charges;
	protected String useAction;

	{
		levelKnown = cursedKnown = true;
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions(hero);
		if (isEquipped(hero) && charges > 0) actions.add(useAction);
		return actions;
	}

	@Override
	public String defaultAction() {
		return isEquipped(Dungeon.hero) ? useAction : AC_EQUIP;
	}

	@Override
	public String status() {
		return isEquipped(Dungeon.hero) ? Integer.toString(charges) : null;
	}

	protected boolean spendCharge(Hero hero) {
		if (!isEquipped(hero) || charges <= 0) return false;
		Catalog.countUse(getClass());
		if (--charges == 0) {
			for (Iterator<Item> items = hero.belongings.iterator(); items.hasNext();) {
				if (items.next() == this) {
					items.remove();
					break;
				}
			}
			onDetach();
			Dungeon.quickslot.clearItem(this);
		}
		updateQuickslot();
		return true;
	}

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put("charges", charges);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		charges = bundle.getInt("charges");
	}
}
