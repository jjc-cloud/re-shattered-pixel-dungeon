package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.IconTitle;
import com.watabou.noosa.Game;

import java.util.ArrayList;

/** Reusable floor navigation utility supplied by the test supply pack. */
public class FloorTeleporter extends Item {

	private static final String NEXT_FLOOR = "NEXT_FLOOR";
	private static final String CHOOSE_FLOOR = "CHOOSE_FLOOR";
	private static final int LAST_FLOOR = 26;
	private static final int FLOORS_PER_ROW = 5;

	{
		image = ItemSpriteSheet.BEACON;
		defaultAction = NEXT_FLOOR;
		unique = true;
		keptThoughLostInvent = true;
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	@Override
	public boolean isIdentified() {
		return true;
	}

	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions(hero);
		actions.add(NEXT_FLOOR);
		actions.add(CHOOSE_FLOOR);
		return actions;
	}

	@Override
	public void execute(Hero hero, String action) {
		super.execute(hero, action);
		if (NEXT_FLOOR.equals(action)) {
			if (Dungeon.depth >= LAST_FLOOR) {
				GLog.w(Messages.get(this, "no_next"));
			} else {
				teleportTo(Dungeon.depth + 1);
			}
		} else if (CHOOSE_FLOOR.equals(action)) {
			showFloors();
		}
	}

	private void showFloors() {
		Window window = new Window();
		int gap = 2;
		int cellHeight = 16;
		int cellWidth = Math.min(30, (PixelScene.uiCamera.width - 12 - (FLOORS_PER_ROW - 1) * gap) / FLOORS_PER_ROW);
		int width = FLOORS_PER_ROW * (cellWidth + gap) - gap;
		IconTitle title = new IconTitle(new ItemSprite(this), Messages.get(this, "prompt"));
		title.setRect(0, 0, width, 0);
		window.add(title);

		float top = title.bottom() + gap;
		for (int index = 0; index < LAST_FLOOR; index++) {
			final int floor = index + 1;
			RedButton button = new RedButton(Integer.toString(floor)) {
				@Override protected void onClick() {
					window.hide();
					teleportTo(floor);
				}
			};
			button.setRect(index % FLOORS_PER_ROW * (cellWidth + gap), top + index / FLOORS_PER_ROW * (cellHeight + gap), cellWidth, cellHeight);
			button.enable(Dungeon.branch != 0 || Dungeon.depth != floor);
			window.add(button);
		}

		int rows = (LAST_FLOOR + FLOORS_PER_ROW - 1) / FLOORS_PER_ROW;
		RedButton cancel = new RedButton(Messages.get(this, "cancel")) {
			@Override protected void onClick() {
				window.hide();
			}
		};
		cancel.setRect(0, top + rows * (cellHeight + gap), width, cellHeight);
		window.add(cancel);
		window.resize(width, (int)Math.ceil(cancel.bottom()));
		GameScene.show(window);
	}

	private void teleportTo(int depth) {
		Level.beforeTransition();
		Invisibility.dispel();
		InterlevelScene.mode = InterlevelScene.Mode.RETURN;
		InterlevelScene.returnDepth = depth;
		InterlevelScene.returnBranch = 0;
		InterlevelScene.returnPos = -1;
		Game.switchScene(InterlevelScene.class);
	}
}
