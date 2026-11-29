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

package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.badlogic.gdx.math.Interpolation;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.TalentIcon;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.ui.Component;

public class Transmuting extends Component {

	private static final float FADE_IN_END = 0.3f;
	private static final float REALITY_WARP_TRANSITION_TIME = 6f;
	private static final float HOLD_TIME = 0.3f;
	private static final float FADE_OUT_TIME = 0.4f;

	Image oldSprite;
	Image newSprite;

	private Char target;
	private float horizontalOffset;
	private float transitionTime = 1.4f;
	private float passed;

	public Transmuting( Item oldItem, Item newItem ){
		oldSprite = new ItemSprite(oldItem);
		oldSprite.originToCenter();
		add(oldSprite);
		newSprite = new ItemSprite(newItem);
		newSprite.originToCenter();
		add(newSprite);

		oldSprite.alpha(0f);
		newSprite.alpha(0f);
	}

	public Transmuting( Talent oldTalent, Talent newTalent ){
		oldSprite = new TalentIcon(oldTalent);
		oldSprite.originToCenter();
		add(oldSprite);
		newSprite = new TalentIcon(newTalent);
		newSprite.originToCenter();
		add(newSprite);

		oldSprite.alpha(0f);
		newSprite.alpha(0f);
	}

	@Override
	public void update() {
		super.update();

		if (passed == 0 && GameScene.showingWindow()) {
			return;
		}

		float centerX = target.sprite.center().x + horizontalOffset;
		oldSprite.x = centerX - oldSprite.width / 2;
		oldSprite.y = target.sprite.y - oldSprite.height - 2;
		newSprite.x = centerX - newSprite.width / 2;
		newSprite.y = target.sprite.y - newSprite.height - 2;

		float fadeOutStart = FADE_IN_END + transitionTime + HOLD_TIME;
		passed += Game.elapsed;
		if (passed >= fadeOutStart + FADE_OUT_TIME) {
			killAndErase();
			return;
		}

		float fadeIn = Interpolation.smooth.apply(Math.min(1f, passed / FADE_IN_END));
		float transition = transitionProgress();
		if (horizontalOffset == 0) {
			transition = Interpolation.smooth.apply(transition);
		}
		float fadeOut = Interpolation.smooth.apply(Math.max(0f,
				(passed - fadeOutStart) / FADE_OUT_TIME));
		// Keep shared pixels bright as the new sprite covers the old one.
		oldSprite.alpha(fadeIn * (1 - transition * transition));
		newSprite.alpha(transition * (1 - fadeOut));
	}

	float transitionProgress() {
		return Math.max(0f, Math.min(1f, (passed - FADE_IN_END) / transitionTime));
	}

	public static void show( Char ch, Item oldItem, Item newItem ) {
		show(ch, oldItem, newItem, 0);
	}

	public static void show( Char ch, Item oldItem, Item newItem, float horizontalOffset ) {
		if (!ch.sprite.visible) {
			return;
		}

		Transmuting sprite = new Transmuting( oldItem, newItem );
		sprite.target = ch;
		sprite.horizontalOffset = horizontalOffset;
		if (horizontalOffset == 0) {
			ch.sprite.parent.add(sprite);
		} else {
			sprite.transitionTime = REALITY_WARP_TRANSITION_TIME;
			GameScene.effectOverFog(sprite);
			if (horizontalOffset < 0) GameScene.startRealityWarpScreen(sprite);
		}
	}

	public static void show( Char ch, Talent oldTalent, Talent newTalent ) {

		if (!ch.sprite.visible) {
			return;
		}

		Transmuting sprite = new Transmuting( oldTalent, newTalent );
		sprite.target = ch;
		ch.sprite.parent.add( sprite );
	}

}
