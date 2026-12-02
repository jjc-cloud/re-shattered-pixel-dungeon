package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.math.MathUtils;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vertigo;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.glscripts.Script;
import com.watabou.glwrap.Blending;
import com.watabou.glwrap.Quad;
import com.watabou.glwrap.Texture;
import com.watabou.glwrap.Uniform;
import com.watabou.glwrap.Vertexbuffer;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Game;
import com.watabou.noosa.Gizmo;
import com.watabou.noosa.NoosaScript;
import com.watabou.noosa.NoosaScriptNoLighting;
import com.watabou.utils.Point;
import com.watabou.utils.PointF;

import java.nio.FloatBuffer;

public class RealityWarpScreen extends Gizmo {

	private final boolean colorOverlay;
	private Transmuting transition;
	private float vertigoFade;
	private Texture capture;
	private Vertexbuffer quad;
	private int captureWidth;
	private int captureHeight;

	public RealityWarpScreen(boolean colorOverlay) {
		this.colorOverlay = colorOverlay;
	}

	public void follow(Transmuting transition) {
		this.transition = transition;
	}

	@Override
	public void draw() {
		float progress = 0f;
		if (transition != null) {
			progress = transition.transitionProgress();
			if (!transition.exists || progress >= 1f) {
				transition = null;
				progress = 0f;
			}
		}

		float phase = 9f * progress;
		if (!colorOverlay) {
			boolean hasVertigo = Dungeon.hero != null && Dungeon.hero.buff(Vertigo.class) != null;
			float fadeStep = Game.elapsed / 0.6f;
			vertigoFade = MathUtils.clamp(vertigoFade + (hasVertigo ? fadeStep : -fadeStep), 0f, 1f);
			if (vertigoFade > 0f) {
				// The shader reaches full strength at 16% transition progress.
				progress = 0.16f * vertigoFade;
				phase = (1.5f * Game.timeTotal) % PointF.PI2;
			}
		}
		if (progress <= 0f) {
			releaseGraphics();
			return;
		}
		if (Dungeon.hero == null || Dungeon.hero.sprite == null) return;

		int width = Gdx.graphics.getBackBufferWidth();
		int height = Gdx.graphics.getBackBufferHeight();
		if (width <= 0 || height <= 0) return;

		if (quad == null) {
			FloatBuffer vertices = Quad.create();
			vertices.put(new float[]{
					-1f, -1f, 0f, 0f,
					 1f, -1f, 1f, 0f,
					 1f,  1f, 1f, 1f,
					-1f,  1f, 0f, 1f
			});
			quad = new Vertexbuffer(vertices);
		}

		if (!colorOverlay) {
			Texture.activate(0);
			if (capture == null) {
				capture = new Texture();
				capture.filter(Texture.LINEAR, Texture.LINEAR);
				capture.wrap(Texture.CLAMP, Texture.CLAMP);
			}
			capture.bind();
			if (captureWidth != width || captureHeight != height) {
				Gdx.gl.glTexImage2D(GL20.GL_TEXTURE_2D, 0, GL20.GL_RGBA, width, height, 0,
						GL20.GL_RGBA, GL20.GL_UNSIGNED_BYTE, null);
				captureWidth = width;
				captureHeight = height;
			}
			Gdx.gl.glCopyTexSubImage2D(GL20.GL_TEXTURE_2D, 0, 0, 0, 0, 0, width, height);
		}

		Gdx.gl.glDisable(GL20.GL_SCISSOR_TEST);
		WarpShader shader = Script.use(WarpShader.class);
		shader.progress.value1f(progress);
		shader.phase.value1f(phase);
		shader.colorOverlay.value1f(colorOverlay ? 1f : 0f);
		if (colorOverlay) {
			Camera mapCamera = Camera.main;
			PointF center = Dungeon.hero.sprite.center();
			Point screenPosition = mapCamera.cameraToScreen(center.x, center.y);
			float tileSize = DungeonTilemap.SIZE * mapCamera.zoom;
			shader.hero.value4f(screenPosition.x / (float) Game.width, 1f - screenPosition.y / (float) Game.height,
					Game.width / tileSize, Game.height / tileSize);
			Blending.setLightMode();
		} else {
			float shortSide = Math.min(width, height);
			shader.aspect.value2f(shortSide / width, shortSide / height);
		}
		shader.drawQuad(quad);
		if (colorOverlay) Blending.setNormalMode();
		NoosaScript.get().resetCamera();
		NoosaScriptNoLighting.get().resetCamera();
	}

	public void releaseGraphics() {
		if (capture != null) {
			capture.delete();
			capture = null;
			captureWidth = captureHeight = 0;
		}
		if (quad != null) {
			quad.delete();
			quad = null;
		}
	}

	@Override
	public void destroy() {
		releaseGraphics();
		super.destroy();
	}

	public static class WarpShader extends NoosaScript {
		private final Uniform progress = uniform("uProgress");
		private final Uniform phase = uniform("uPhase");
		private final Uniform colorOverlay = uniform("uColorOverlay");
		private final Uniform aspect = uniform("uAspect");
		private final Uniform hero = uniform("uHero");

		@Override
		protected String shader() {
			return "attribute vec2 aXYZW;\n"
					+ "attribute vec2 aUV;\n"
					+ "varying vec2 vUV;\n"
					+ "void main() {\n"
					+ "  gl_Position = vec4(aXYZW, 0.0, 1.0);\n"
					+ "  vUV = aUV;\n"
					+ "}\n//\n"
					+ Gdx.files.internal("shaders/reality-warp.frag").readString("UTF-8");
		}
	}
}
