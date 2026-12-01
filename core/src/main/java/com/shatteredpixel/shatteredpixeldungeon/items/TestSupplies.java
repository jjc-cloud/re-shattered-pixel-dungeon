package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.OptionSlider;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Image;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/** Unlimited supplies for explicitly enabled test starts. Never randomly generated. */
public class TestSupplies extends Item {
	private static final String GENERATE = "GENERATE";

	{
		image = ItemSpriteSheet.CHEST;
		defaultAction = GENERATE;
		unique = true;
		keptThoughLostInvent = true;
	}
	@Override public boolean isUpgradable() { return false; }
	@Override public boolean isIdentified() { return true; }
	@Override public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions(hero);
		actions.add(GENERATE);
		return actions;
	}
	@Override public void execute(Hero hero, String action) {
		super.execute(hero, action);
		if (GENERATE.equals(action)) showCategories(hero);
	}

	public static ArrayList<Class<? extends Item>> items(Catalog category) {
		ArrayList<Class<? extends Item>> result = new ArrayList<>();
		if (category == Catalog.MISC_CONSUMABLES) result.add(BasicSupplies.class);
		for (Class<?> type : category.items()) {
			if (Item.class.isAssignableFrom(type)) result.add(type.asSubclass(Item.class));
		}
		return result;
	}

	private static class SupplyWindow extends Window {
		Class<? extends Item> selectedType;
	}

	private void showCategories(Hero hero) {
		LinkedHashMap<Catalog, ArrayList<Class<? extends Item>>> categories = new LinkedHashMap<>();
		int largest = 0;
		for (Catalog category : Catalog.values()) {
			ArrayList<Class<? extends Item>> entries = items(category);
			if (entries.isEmpty()) continue;
			categories.put(category, entries);
			largest = Math.max(largest, entries.size());
		}

		final int controlsHeight = 56;
		int cell = 22;
		int columns, categoryRows, itemRows;
		do {
			columns = Math.max(1, Math.min(14, (PixelScene.uiCamera.width - 12) / cell));
			categoryRows = (categories.size() + columns - 1) / columns;
			itemRows = (largest + columns - 1) / columns;
			if ((categoryRows + itemRows) * cell + 12 + controlsHeight <= PixelScene.uiCamera.height - 12 || cell <= 16) break;
			cell--;
		} while (true);

		final int stride = cell, cols = columns;
		int top = categoryRows * stride;
		int controlsTop = top + 12 + itemRows * stride;
		SupplyWindow window = new SupplyWindow();
		window.resize(cols * stride, controlsTop + controlsHeight);
		ColorBlock marker = new ColorBlock(stride - 4, 1, 0xFFFFCC44);
		window.add(marker);
		RenderedTextBlock title = PixelScene.renderTextBlock(7);
		title.hardlight(Window.TITLE_COLOR);
		title.setPos(1, top + 3);
		window.add(title);
		ArrayList<IconButton> buttons = new ArrayList<>();
		int index = 0;
		for (Catalog category : categories.keySet()) {
			final int x = index % cols * stride, y = index / cols * stride;
			ArrayList<Class<? extends Item>> entries = categories.get(category);
			RedButton tab = new RedButton("") {
				@Override protected String hoverText() { return category.title(); }
				@Override protected void onClick() {
					showItems(window, buttons, category, entries, title, marker, cols, stride, top + 12);
				}
			};
			tab.icon(new ItemSprite(Reflection.newInstance(entries.get(0))));
			tab.setRect(x + 1, y + 1, stride - 3, stride - 3);
			window.add(tab);
			index++;
		}
		Catalog first = categories.keySet().iterator().next();
		configure(hero, window, cols * stride, controlsTop);
		showItems(window, buttons, first, categories.get(first), title, marker, cols, stride, top + 12);
		GameScene.show(window);
	}

	private void showItems(SupplyWindow window, ArrayList<IconButton> buttons, Catalog category,
	                       ArrayList<Class<? extends Item>> entries, RenderedTextBlock title, ColorBlock marker,
	                       int columns, int cell, int top) {
		for (IconButton button : buttons) {
			window.remove(button);
			button.destroy();
		}
		buttons.clear();
		window.selectedType = entries.get(0);
		title.text(category.title() + " · " + Messages.get(window.selectedType, "name"));
		marker.x = 2;
		marker.y = top + cell - 2;
		boolean showMarks = category == Catalog.POTIONS || category == Catalog.EXOTIC_POTIONS
				|| category == Catalog.BREWS_ELIXIRS || category == Catalog.SCROLLS
				|| category == Catalog.EXOTIC_SCROLLS || category == Catalog.RINGS;
		for (Class<? extends Item> type : entries) {
			Item preview = Reflection.newInstance(type);
			IconButton button = new IconButton(new ItemSprite(preview)) {
				@Override protected String hoverText() { return Messages.get(type, "name"); }
				@Override protected void onClick() {
					window.selectedType = type;
					title.text(category.title() + " · " + Messages.get(type, "name"));
					marker.x = left() + 2;
					marker.y = bottom() - 1;
				}
			};
			int index = buttons.size();
			button.setRect(index % columns * cell, top + index / columns * cell, cell - 1, cell - 1);
			if (showMarks && preview.icon != -1) {
				Image mark = new Image(Assets.Sprites.ITEM_ICONS);
				mark.frame(ItemSpriteSheet.Icons.film.get(preview.icon));
				mark.x = button.right() - mark.width();
				mark.y = button.top();
				button.add(mark);
			}
			buttons.add(button);
			window.add(button);
		}
	}

	private void configure(Hero hero, SupplyWindow window, int width, int y) {
		OptionSlider[] sliders = new OptionSlider[2];
		int[] factors = {1, 1};
		int sliderWidth = width - 58;
		for (int i = 0; i < sliders.length; i++) {
			final int row = i;
			String key = i == 0 ? "quantity" : "level";
			RenderedTextBlock value = PixelScene.renderTextBlock(Messages.get(this, key, 1), 7);
			value.setPos(3, y + 1);

			OptionSlider slider = new OptionSlider("", "", "", 1, 10) {
				@Override protected void onChange() {
					value.text(Messages.get(TestSupplies.this, key, getSelectedValue() * factors[row]));
				}
			};
			slider.setRect(0, y, sliderWidth, 19);
			slider.setSelectedValue(1);
			window.add(slider);
			window.add(value);
			sliders[i] = slider;

			RedButton[] multipliers = new RedButton[2];
			for (int k = 0; k < multipliers.length; k++) {
				final int factor = k == 0 ? 10 : 100;
				RedButton button = new RedButton("×" + factor, 7) {
					@Override protected void onClick() {
						factors[row] = factors[row] == factor ? 1 : factor;
						for (RedButton other : multipliers) other.textColor(Window.WHITE);
						if (factors[row] == factor) textColor(Window.TITLE_COLOR);
						value.text(Messages.get(TestSupplies.this, key, slider.getSelectedValue() * factors[row]));
					}
				};
				button.setRect(width - 57 + 29 * k, y, 28, 19);
				window.add(button);
				multipliers[k] = button;
			}
			y += 20;
		}

		RedButton cancel = new RedButton(Messages.get(this, "cancel")) {
			@Override protected void onClick() { window.hide(); }
		};
		RedButton confirm = new RedButton(Messages.get(this, "confirm")) {
			@Override protected void onClick() {
				int count = sliders[0].getSelectedValue() * factors[0];
				int level = sliders[1].getSelectedValue() * factors[1];
				for (Item item : createItems(window.selectedType, count, level)) {
					if (item instanceof Gold || item instanceof EnergyCrystal || item instanceof Dewdrop
							|| item instanceof com.shatteredpixel.shatteredpixeldungeon.items.keys.Key
							|| !item.collect(hero.belongings.backpack)) {
						Dungeon.level.drop(item, hero.pos).sprite.drop();
					}
				}
				Item.updateQuickslot();
				GLog.p(Messages.get(TestSupplies.this, "created", Messages.get(window.selectedType, "name"), count));
			}
		};
		int half = width / 2;
		cancel.setRect(0, y, half - 1, 16);
		confirm.setRect(half + 1, y, width - half - 1, 16);
		window.add(cancel);
		window.add(confirm);
	}

	public static ArrayList<Item> createItems(Class<? extends Item> type, int count, int level) {
		if (count < 1 || count > 1000 || level < 0 || level > 1000) throw new IllegalArgumentException();
		ArrayList<Item> result = new ArrayList<>();
		for (int i = 0; i < count; i++) {
			Item item = Reflection.newInstance(type);
			if (item == null) throw new IllegalArgumentException();
			item.quantity(1);
			if (item instanceof com.shatteredpixel.shatteredpixeldungeon.items.keys.Key) {
				((com.shatteredpixel.shatteredpixeldungeon.items.keys.Key)item).depth = Dungeon.depth;
			}
			if (item instanceof Artifact) ((Artifact)item).transferUpgrade(level);
			else if (item.isUpgradable() || item instanceof Trinket) item.upgrade(level);
			item.identify();
			if (item.stackable) { item.quantity(count); result.add(item); break; }
			result.add(item);
		}
		return result;
	}
}
