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

import com.shatteredpixel.shatteredpixeldungeon.mechanics.FrozenAttack;
import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Degrade;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.MagicPocket;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.Dart;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.darts.TippedDart;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Noise;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MissileSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.watabou.noosa.Visual;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Item implements Bundlable {

	private int vaultOrigin; // 0: unassigned, 1: player's belongings, 2: vault loan
	public boolean isVaultLoot() { return vaultOrigin == 2; }
	public void markPlayerOwned() { vaultOrigin = 1; }
	public void markVaultLoot() { if (vaultOrigin == 0) vaultOrigin = 2; }


	protected static final String TXT_TO_STRING_LVL		= "%s %+d";
	protected static final String TXT_TO_STRING_X		= "%s x%d";
	
	protected static final float TIME_TO_THROW		= 1.0f;
	protected static final float TIME_TO_PICK_UP	= 1.0f;
	protected static final float TIME_TO_DROP		= 1.0f;
	
	public static final String AC_DROP		= "DROP";
	public static final String AC_THROW		= "THROW";
	
	protected String defaultAction;
	public boolean usesTargeting;

	//TODO should these be private and accessed through methods?
	public int image = ItemSpriteSheet.SOMETHING;
	public int icon = -1; //used as an identifier for items with randomized images
	
	public boolean stackable = false;
	protected int quantity = 1;
	public boolean dropsDownHeap = false;
	
	private int level = 0;

	public boolean levelKnown = false;
	
	public boolean cursed;
	public boolean cursedKnown;
	public boolean holyIntuitionChecked;
	
	// Unique items persist through revival
	public boolean unique = false;

	// 订购物品标记：非0表示尚未领取的商店订购，由 ShopOrder 管理。
	public int shopOrderTag = 0;
	public boolean shopOrderFree = false;

	// 遗物状态下是否随英雄可用。默认可用；只有复活时留在遗物里的那批会被置为 false，
	// 之后以任何方式获得的物品都保持默认值，不受遗物状态限制。
	public boolean keptThoughLostInvent = true;

	// whether an item can be included in heroes remains
	public boolean bones = false;

	public int customNoteID = -1;
	
	public static final Comparator<Item> itemComparator = new Comparator<Item>() {
		@Override
		public int compare( Item lhs, Item rhs ) {
			return Generator.Category.order( lhs ) - Generator.Category.order( rhs );
		}
	};
	
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = new ArrayList<>();
		actions.add( AC_DROP );
		actions.add( AC_THROW );
		return actions;
	}

	public String actionName(String action, Hero hero){
		return Messages.get(this, "ac_" + action);
	}

	public final boolean doPickUp( Hero hero ) {
		return MagicPocket.pickUp(this, hero, hero.pos);
	}

	public boolean doPickUp(Hero hero, int pos) {
		if (collect( hero.belongings.backpack )) {
			
			GameScene.pickUp( this, pos );
			Sample.INSTANCE.play( Assets.Sounds.ITEM );
			hero.spendAndNext( pickupDelay() );
			return true;
			
		} else {
			return false;
		}
	}
	
	public void doDrop( Hero hero ) {
		hero.spendAndNext(TIME_TO_DROP);
		int pos = hero.pos;
		Dungeon.level.drop(detachAll(hero.belongings.backpack), pos).sprite.drop(pos);
	}

	//resets an item's properties, to ensure consistency between runs
	public void reset(){
		keptThoughLostInvent = true;
	}

	public boolean keptThroughLostInventory(){
		return keptThoughLostInvent;
	}

	public void doThrow( Hero hero ) {
		GameScene.selectCell(thrower);
	}
	
	public void execute( Hero hero, String action ) {

		GameScene.cancel();
		curUser = hero;
		curItem = this;
		
		if (action.equals( AC_DROP )) {
			
			if (hero.belongings.backpack.contains(this) || isEquipped(hero)) {
				doDrop(hero);
			}
			
		} else if (action.equals( AC_THROW )) {
			
			if (hero.belongings.backpack.contains(this) || isEquipped(hero)) {
				doThrow(hero);
			}
			
		}
	}

	//can be overridden if default action is variable
	public String defaultAction(){
		return defaultAction;
	}
	
	public void execute( Hero hero ) {
		String action = defaultAction();
		if (action != null) {
			execute(hero, defaultAction());
		}
	}
	
	protected void onThrow( int cell ) {
		Heap heap = Dungeon.level.drop( this, cell );
		if (!heap.isEmpty()) {
			heap.sprite.drop( cell );
		}
	}
	
	//takes two items and merges them (if possible)
	public Item merge( Item other ){
		if (isSimilar( other )){
			quantity += other.quantity;
			other.quantity = 0;
		}
		return this;
	}
	
	public boolean collect( Bag container ) {
		Item identity = identityItem();
		if (identity != this) return identity.collect(container);
		if (!Belongings.bundleRestoring && container.owner instanceof Hero) {
			Hero owner = (Hero) container.owner;
			if (owner.belongings.lostInventory() && !owner.belongings.backpack.contains(this) && !isEquipped(owner)) {
				keptThoughLostInvent = true;
			}
		}
		// Only explicitly marked loans belong in the pocket; location does not determine ownership.
		if (isVaultLoot() && !(container instanceof MagicPocket)
				&& !Belongings.bundleRestoring && Dungeon.hero != null && container.owner == Dungeon.hero) {
			MagicPocket pocket = Dungeon.hero.belongings.getItem(MagicPocket.class);
			return pocket != null && collect(pocket);
		}


		if (quantity <= 0){
			return true;
		}

		ArrayList<Item> items = container.items;

		if (items.contains( this )) {
			return true;
		}

		for (Item item:items) {
			if (item instanceof Bag && ((Bag)item).canHold( this )) {
				if (collect( (Bag)item )){
					return true;
				}
			}
		}

		if (!container.canHold(this)){
			return false;
		}
		
		if (stackable) {
			for (Item item:items) {
				if (isSimilar( item )) {
					item.merge( this );
					item.updateQuickslot();
					if (Dungeon.hero != null && Dungeon.hero.isAlive()) {
						Badges.validateItemLevelAquired( this );
						Talent.onItemCollected(Dungeon.hero, item);
						if (isIdentified()) {
							Catalog.setSeen(getClass());
							Statistics.itemTypesDiscovered.add(getClass());
						}
					}
					if (TippedDart.lostDarts > 0){
						Dart d = new Dart();
						d.quantity(TippedDart.lostDarts);
						TippedDart.lostDarts = 0;
						if (!d.collect()){
							//have to handle this in an actor as we can't manipulate the heap during pickup
							Actor.add(new Actor() {
								{ actPriority = VFX_PRIO; }
								@Override
								protected boolean act() {
									Dungeon.level.drop(d, Dungeon.hero.pos).sprite.drop();
									Actor.remove(this);
									return true;
								}
							});
						}
					}
					return true;
				}
			}
		}

		if (Dungeon.hero != null && Dungeon.hero.isAlive()) {
			Badges.validateItemLevelAquired( this );
			Talent.onItemCollected( Dungeon.hero, this );
			if (isIdentified()){
				Catalog.setSeen(getClass());
				Statistics.itemTypesDiscovered.add(getClass());
			}
		}

		items.add( this );
		if ((this instanceof Ring || this instanceof Bag) && container.owner == Dungeon.hero){
			Badges.validateRingCollection(Dungeon.hero);
		}
		Dungeon.quickslot.replacePlaceholder(this);
		Collections.sort( items, itemComparator );
		updateQuickslot();
		return true;

	}
	
	public final boolean collect() {
		return collect( Dungeon.hero.belongings.backpack );
	}
	
	//returns a new item if the split was sucessful and there are now 2 items, otherwise null
	public Item split( int amount ){
		if (amount <= 0 || amount >= quantity()) {
			return null;
		} else {
			//pssh, who needs copy constructors?
			Item split = Reflection.newInstance(getClass());
			
			if (split == null){
				return null;
			}
			
			Bundle copy = new Bundle();
			this.storeInBundle(copy);
			split.restoreFromBundle(copy);
			split.quantity(amount);
			quantity -= amount;
			
			return split;
		}
	}

	public Item duplicate(){
		Item dupe = Reflection.newInstance(getClass());
		if (dupe == null){
			return null;
		}
		Bundle copy = new Bundle();
		this.storeInBundle(copy);
		dupe.restoreFromBundle(copy);
		return dupe;
	}
	
	public final Item detach( Bag container ) {

		Item identity = identityItem();
		if (identity != this) {
			Item detached = identity.detach(container);
			if (detached == null) return null;
			identityItem(detached);
			quantity = detached.quantity();
			return this;
		}
		
		if (quantity <= 0) {
			
			return null;
			
		} else
		if (quantity == 1) {

			if (stackable){
				Dungeon.quickslot.convertToPlaceholder(this);
			}

			return detachAll( container );
			
		} else {
			
			
			Item detached = split(1);
			updateQuickslot();
			if (detached != null) detached.onDetach( );
			return detached;
			
		}
	}
	
	public final Item detachAll( Bag container ) {
		Item identity = identityItem();
		if (identity != this) {
			Item detached = identity.detachAll(container);
			identityItem(detached);
			quantity = detached.quantity();
			return this;
		}

		Dungeon.quickslot.clearItem( this );

		for (Item item : container.items) {
			if (item == this) {
				container.items.remove(this);
				item.onDetach();
				container.grabItems(); //try to put more items into the bag as it now has free space
				updateQuickslot();
				return this;
			} else if (item instanceof Bag) {
				Bag bag = (Bag)item;
				if (bag.contains( this )) {
					return detachAll( bag );
				}
			}
		}

		updateQuickslot();
		return this;
	}
	
	public boolean isSimilar( Item item ) {
		return getClass() == item.getClass() && isVaultLoot() == item.isVaultLoot()
				&& (keptThroughLostInventory() == item.keptThroughLostInventory()
						|| (!Belongings.bundleRestoring
								&& (Dungeon.hero == null || !Dungeon.hero.belongings.lostInventory())));
	}

	/**
	 * The physical item represented by a temporary effect proxy. Ordinary items represent
	 * themselves; effect-only proxies override this so final inventory operations still act
	 * on the item the hero actually owns.
	 */
	protected Item identityItem() {
		return this;
	}

	/** Updates the physical item represented by a proxy after a stack is split. */
	protected void identityItem(Item item) {
		//ordinary items have no separate identity
	}

	protected void onDetach(){}

	//returns the true level of the item, ignoring all modifiers aside from upgrades
	public final int trueLevel(){
		return level;
	}

	//returns the persistant level of the item, only affected by modifiers which are persistent (e.g. curse infusion)
	public int level(){
		return level;
	}
	
	//returns the level of the item, after it may have been modified by temporary boosts/reductions
	//note that not all item properties should care about buffs/debuffs! (e.g. str requirement)
	public int buffedLvl(){
		//only the hero can be affected by Degradation
		if (Dungeon.hero != null && Dungeon.hero.buff( Degrade.class ) != null
			&& (isEquipped( Dungeon.hero ) || Dungeon.hero.belongings.contains( this ))) {
			return Degrade.reduceLevel(level());
		} else {
			return level();
		}
	}

	public Item level( int value ){
		level = value;

		updateQuickslot();

		return this;
	}
	
	public Item upgrade() {
		
		this.level++;

		updateQuickslot();
		
		return this;
	}
	
	final public Item upgrade( int n ) {
		for (int i=0; i < n; i++) {
			upgrade();
		}
		
		return this;
	}
	
	public Item degrade() {
		
		this.level--;
		
		return this;
	}
	
	final public Item degrade( int n ) {
		for (int i=0; i < n; i++) {
			degrade();
		}
		
		return this;
	}
	
	public int visiblyUpgraded() {
		return levelKnown ? level() : 0;
	}

	public int buffedVisiblyUpgraded() {
		return levelKnown ? buffedLvl() : 0;
	}
	
	public boolean visiblyCursed() {
		return cursed && cursedKnown;
	}
	
	public boolean isUpgradable() {
		return true;
	}
	
	public boolean isIdentified() {
		return levelKnown && cursedKnown;
	}
	
	public boolean isEquipped( Hero hero ) {
		return false;
	}

	public final Item identify(){
		return identify(true);
	}

	public Item identify( boolean byHero ) {

		if (byHero && Dungeon.hero != null && Dungeon.hero.isAlive()){
			Catalog.setSeen(getClass());
			Statistics.itemTypesDiscovered.add(getClass());
		}

		levelKnown = true;
		cursedKnown = true;
		Item.updateQuickslot();
		
		return this;
	}
	
	public void onHeroGainExp( float levelPercent, Hero hero ){
		//do nothing by default
	}
	
	public static void evoke( Hero hero ) {
		hero.sprite.emitter().burst( Speck.factory( Speck.EVOKE ), 5 );
	}

	public String title() {

		String name = name();

		if (visiblyUpgraded() != 0)
			name = Messages.format( TXT_TO_STRING_LVL, name, visiblyUpgraded()  );

		if (quantity > 1)
			name = Messages.format( TXT_TO_STRING_X, name, quantity );

		return name;

	}
	
	public String name() {
		return trueName();
	}
	
	public final String trueName() {
		return Messages.get(this, "name");
	}
	
	public int image() {
		return image;
	}
	
	public ItemSprite.Glowing glowing() {
		return null;
	}

	public void tintSprite( ItemSprite sprite ) {
		//do nothing by default
	}

	public Emitter emitter() { return null; }
	
	public String info() {

		if (Dungeon.hero != null) {
			Notes.CustomRecord note = Notes.findCustomRecord(customNoteID);
			if (note != null) {
				//we swap underscore(0x5F) with low macron(0x2CD) here to avoid highlighting in the item window
				return Messages.get(this, "custom_note", note.title().replace('_', 'ˍ')) + "\n\n" + desc();
			} else {
				note = Notes.findCustomRecord(getClass());
				if (note != null) {
					//we swap underscore(0x5F) with low macron(0x2CD) here to avoid highlighting in the item window
					return Messages.get(this, "custom_note_type", note.title().replace('_', 'ˍ')) + "\n\n" + desc();
				}
			}
		}

		return desc();
	}
	
	public String desc() {
		return Messages.get(this, "desc");
	}
	
	public int quantity() {
		return quantity;
	}
	
	public Item quantity( int value ) {
		quantity = value;
		return this;
	}

	//item's value in gold coins
	public int value() {
		return 0;
	}

	//item's value in energy crystals
	public int energyVal() {
		return 0;
	}
	
	public Item virtual(){
		Item item = Reflection.newInstance(getClass());
		if (item == null) return null;
		
		item.quantity = 0;
		item.level = level;
		return item;
	}
	
	public Item random() {
		return this;
	}
	
	public String status() {
		return quantity != 1 ? Integer.toString( quantity ) : null;
	}

	public static void updateQuickslot() {
		GameScene.updateItemDisplays = true;
	}
	
	private static final String QUANTITY		= "quantity";
	private static final String LEVEL			= "level";
	private static final String LEVEL_KNOWN		= "levelKnown";
	private static final String CURSED			= "cursed";
	private static final String CURSED_KNOWN	= "cursedKnown";
	private static final String HOLY_INTUITION_CHECKED = "holy_intuition_checked";
	private static final String QUICKSLOT		= "quickslotpos";
	private static final String KEPT_LOST       = "kept_lost";
	private static final String CUSTOM_NOTE_ID = "custom_note_id";
	private static final String SHOP_ORDER_TAG = "shop_order_tag";
	private static final String SHOP_ORDER_FREE = "shop_order_free";

	@Override
	public void storeInBundle( Bundle bundle ) {
		if (vaultOrigin != 0) bundle.put("vault_origin", vaultOrigin);
		bundle.put( QUANTITY, quantity );
		bundle.put( LEVEL, level );
		bundle.put( LEVEL_KNOWN, levelKnown );
		bundle.put( CURSED, cursed );
		bundle.put( CURSED_KNOWN, cursedKnown );
		bundle.put(HOLY_INTUITION_CHECKED, holyIntuitionChecked);
		if (Dungeon.quickslot.contains(this)) {
			bundle.put( QUICKSLOT, Dungeon.quickslot.getSlot(this) );
		}
		bundle.put( KEPT_LOST, keptThoughLostInvent );
		if (customNoteID != -1)     bundle.put(CUSTOM_NOTE_ID, customNoteID);
		if (shopOrderTag != 0)      bundle.put(SHOP_ORDER_TAG, shopOrderTag);
		if (shopOrderFree)         bundle.put(SHOP_ORDER_FREE, true);
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		vaultOrigin = bundle.getInt("vault_origin");
		quantity	= bundle.getInt( QUANTITY );
		levelKnown	= bundle.getBoolean( LEVEL_KNOWN );
		cursedKnown	= bundle.getBoolean( CURSED_KNOWN );
		holyIntuitionChecked = bundle.getBoolean(HOLY_INTUITION_CHECKED);
		
		int level = bundle.getInt( LEVEL );
		if (level > 0) {
			upgrade( level );
		} else if (level < 0) {
			degrade( -level );
		}
		
		cursed	= bundle.getBoolean( CURSED );
		shopOrderTag = bundle.getInt( SHOP_ORDER_TAG );
		shopOrderFree = bundle.getBoolean(SHOP_ORDER_FREE);

		//only want to populate slots when restoring belongings
		if (Belongings.bundleRestoring) {
			if (bundle.contains(QUICKSLOT)) {
				Dungeon.quickslot.setSlot(bundle.getInt(QUICKSLOT), this);
			}
		}

		keptThoughLostInvent = bundle.getBoolean( KEPT_LOST );
		if (bundle.contains(CUSTOM_NOTE_ID))    customNoteID = bundle.getInt(CUSTOM_NOTE_ID);
	}

	public int targetingPos( Hero user, int dst ){
		return throwPos( user, dst );
	}

	public int throwPos( Hero user, int dst){
		return throwPos(user, user.pos, dst);
	}

	public int throwPos(Hero user, int from, int dst) {
		return new Ballistica(from, dst, Ballistica.PROJECTILE | Ballistica.STOP_PROJECTILE_COVER).collisionPos;
	}

	public void throwSound(){
		Sample.INSTANCE.play(Assets.Sounds.MISS, 0.6f, 0.6f, 1.5f);
	}
	
	public void cast( final Hero user, final int dst ) {
		if (this instanceof MissileWeapon && Ballistica.currentProjectile() == null) {
			Ballistica.Projectile projectile = new Ballistica.Projectile(user);
			Ballistica.Projectile previous = Ballistica.setProjectile(projectile);
			try {
				cast(user, dst);
			} finally {
				projectile.finish();
				Ballistica.setProjectile(previous);
			}
			return;
		}
		if (FrozenAttack.isFrozen(user)) {
			int cell = throwPos(user, dst);
			float delay = castDelay(user, cell);
			Item missile = prepareThrownItem(user);
			if (missile == null) return;
			user.sprite.zap(cell);
			user.busy();
			throwSound();
			QuickSlotButton.target(Actor.findChar(cell));
			FrozenAttack.missile(user, missile, dst);
			Invisibility.dispel(user);
			if (user.buff(Talent.LethalMomentumTracker.class) != null) {
				user.buff(Talent.LethalMomentumTracker.class).detach();
				user.next();
			} else {
				user.spendAndNext(delay);
			}
			return;
		}
		
		final int cell = throwPos( user, dst );
		user.sprite.zap( cell );
		user.busy();

		throwSound();

		Char enemy = Actor.findChar( cell );
		QuickSlotButton.target(enemy);
		
		final float delay = castDelay(user, cell);
		// 命中生物与地形共用结算，攻击效果先执行，耗时只结算一次。
		Callback onImpact = new Callback() {
			@Override
			public void call() {
				curUser = user;
				Item i = Item.this.prepareThrownItem(user);
				if (enemy == null && !(Item.this instanceof MissileWeapon)) {
					user.spend(delay);
					Noise.emit(user, cell, Noise.THROW_RANGE, true);
					if (i != null) i.onThrow(cell);
					user.next();
					return;
				}
				if (i != null) i.onThrow(cell);
				if (enemy != null && curUser.hasTalent(Talent.IMPROVISED_PROJECTILES)
						&& !(Item.this instanceof MissileWeapon)
						&& curUser.buff(Talent.ImprovisedProjectileCooldown.class) == null
						&& enemy.alignment != curUser.alignment){
					Sample.INSTANCE.play(Assets.Sounds.HIT);
					Buff.affect(enemy, Blindness.class, 1f + 2f * curUser.pointsInTalent(Talent.IMPROVISED_PROJECTILES));
					Buff.affect(curUser, Talent.ImprovisedProjectileCooldown.class, 70f - 20f * curUser.pointsInTalent(Talent.IMPROVISED_PROJECTILES));
				}
				if (user.buff(Talent.LethalMomentumTracker.class) != null){
					user.buff(Talent.LethalMomentumTracker.class).detach();
					user.next();
				} else {
					user.spendAndNext(delay);
				}
			}
		};
		throwAnimation(user.sprite, enemy == null ? null : enemy.sprite, cell, onImpact, true);
	}

	protected Item prepareThrownItem(Hero user) {
		return detach(user.belongings.backpack);
	}

	public void throwAnimation(Visual source, Visual target, int cell, Callback onImpact, boolean applyFlightEffects) {
		MissileSprite missile = (MissileSprite) source.parent.recycle(MissileSprite.class);
		if (target != null) missile.reset(source, target, this, onImpact);
		else missile.reset(source, cell, this, onImpact);
		if (applyFlightEffects) missile.setFlightProgress(flightProgress(cell));
	}

	protected MissileSprite.FlightProgress flightProgress(int cell) {
		return null;
	}
	
	/** 物品已在时停期间从背包取出；这里仅执行命中，不重复扣物品或行动时间。 */
	public void resolveFrozenThrow(Hero user, int cell) {
		setCurrent(user);
		Char enemy = Actor.findChar(cell);
		onThrow(cell);
		if (enemy != null && user.hasTalent(Talent.IMPROVISED_PROJECTILES)
				&& !(this instanceof MissileWeapon)
				&& user.buff(Talent.ImprovisedProjectileCooldown.class) == null
				&& enemy.alignment != user.alignment) {
			Sample.INSTANCE.play(Assets.Sounds.HIT);
			Buff.affect(enemy, Blindness.class, 1f + 2f * user.pointsInTalent(Talent.IMPROVISED_PROJECTILES));
			Buff.affect(user, Talent.ImprovisedProjectileCooldown.class, 70f - 20f * user.pointsInTalent(Talent.IMPROVISED_PROJECTILES));
		}
	}

	public float castDelay( Char user, int cell ){
		return TIME_TO_THROW;
	}

	public float pickupDelay(){
		return TIME_TO_PICK_UP;
	}
	
	protected static Hero curUser = null;
	protected static Item curItem = null;

	public static Item currentItem() {
		return curItem;
	}

	public void setCurrent( Hero hero ){
		curUser = hero;
		curItem = this;
	}

	protected static CellSelector.Listener thrower = new CellSelector.Listener() {
		@Override
		public void onSelect( Integer target ) {
			if (target != null) {
				curItem.cast( curUser, target );
			}
		}
		@Override
		public String prompt() {
			return Messages.get(Item.class, "prompt");
		}
	};
}
