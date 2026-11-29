package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.watabou.noosa.Game;

public class DoorFade {

	private float start;
	private float target;
	private float elapsed = 1f;

	public float update(int distance, float alpha) {
		float next = distance >= 3 ? 0f : distance == 2 ? 0.5f : 1f;
		if (next != target) {
			start = alpha;
			target = next;
			elapsed = 0f;
		}
		elapsed = Math.min(1f, elapsed + Game.elapsed);
		return start + (target - start) * elapsed;
	}
}
