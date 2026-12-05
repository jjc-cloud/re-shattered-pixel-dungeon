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

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.levels.CellContent;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Gem;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.gltextures.SmartTexture;
import com.watabou.gltextures.TextureCache;
import com.watabou.glwrap.Matrix;
import com.watabou.glwrap.Vertexbuffer;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.MovieClip;
import com.watabou.noosa.NoosaScript;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

import java.nio.Buffer;

public class ItemSprite extends MovieClip {

	public static final int SIZE	= 16;
	
	private static final float DROP_INTERVAL = 0.4f;
	private static final float INVENTORY_GEM_SPREAD = 1.15f;
	
	public Heap heap;
	private Gem gemPile;
	private Image[] gemLayers;
	
	private Glowing glowing;
	//FIXME: a lot of this emitter functionality isn't very well implemented.
	//right now I want to ship 0.3.0, but should refactor in the future.
	protected Emitter emitter;
	private float phase;
	private boolean glowUp;
	
	private float dropInterval;

	//the amount the sprite is raised from flat when viewed in a raised perspective
	protected float perspectiveRaise    = 5 / 16f; //5 pixels

	//the width and height of the shadow are a percentage of sprite size
	//offset is the number of pixels the shadow is moved down or up (handy for some animations)
	protected boolean renderShadow  = false;
	protected float shadowWidth     = 1f;
	protected float shadowHeight    = 0.25f;
	protected float shadowOffset    = 0.5f;
	
	public ItemSprite() {
		this( ItemSpriteSheet.SOMETHING, null );
	}
	
	public ItemSprite( Heap heap ){
		super(Assets.Sprites.ITEMS);
		view( heap );
	}
	
	public ItemSprite( Item item ) {
		super(Assets.Sprites.ITEMS);
		view( item );
	}
	
	public ItemSprite( int image ){
		this( image, null );
	}
	
	public ItemSprite( int image, Glowing glowing ) {
		super( Assets.Sprites.ITEMS );
		
		view(image, glowing);
	}
	
	public void link() {
		link(heap);
	}
	
	public void link( Heap heap ) {
		this.heap = heap;
		view(heap);
		renderShadow = true;
		visible = heap.seen && (Dungeon.level == null || !Dungeon.level.hasTerrain(heap.pos, Terrain.COLLAPSE_WALL));
		place(heap.pos);
	}
	
	@Override
	public void revive() {
		super.revive();
		
		speed.set( 0 );
		acc.set( 0 );
		dropInterval = 0;
		
		heap = null;
		if (emitter != null) {
			emitter.killAndErase();
			emitter = null;
		}
	}

	@Override
	public void copy(Image other) {
		super.copy(other);
		gemPile = other instanceof ItemSprite ? ((ItemSprite) other).gemPile : null;

		if (other instanceof ItemSprite && ((ItemSprite) other).glowing != null){
			glow(((ItemSprite) other).glowing);
		}

	}

	public void visible(boolean value){
		this.visible = value;
		if (emitter != null && !visible){
			emitter.killAndErase();
			emitter = null;
		}
	}
	
	public PointF worldToCamera( int cell ) {
		final int csize = DungeonTilemap.SIZE;
		
		return new PointF(
				PixelScene.align(Camera.main, ((cell % Dungeon.level.width()) + 0.5f) * csize - width() * 0.5f),
				PixelScene.align(Camera.main, ((cell / Dungeon.level.width()) + 1.0f) * csize - height() - csize * perspectiveRaise)
		);
	}
	
	public void place( int p ) {
		if (Dungeon.level != null) {
			point(worldToCamera(p));
			shadowOffset = 0.5f;
		}
	}
	
	public void drop() {

		if (heap.isEmpty()) {
			return;
		} else if (heap.size() == 1){
			// normally this would happen for any heap, however this is not applied to heaps greater than 1 in size
			// in order to preserve an amusing visual bug/feature that used to trigger for heaps with size > 1
			// where as long as the player continually taps, the heap sails up into the air.
			place(heap.pos);
		}
			
		dropInterval = DROP_INTERVAL;
		
		speed.set( 0, -100 );
		acc.set(0, -speed.y / DROP_INTERVAL * 2);
		
		if (heap != null && heap.seen && heap.peek() instanceof Gold) {
			CellEmitter.center( heap.pos ).burst( Speck.factory( Speck.COIN ), 5 );
			Sample.INSTANCE.play( Assets.Sounds.GOLD, 1, 1, Random.Float( 0.9f, 1.1f ) );
		}
	}
	
	public void drop( int from ) {

		if (heap.pos == from) {
			drop();
		} else {
			
			float px = x;
			float py = y;
			drop();
			
			place(from);
	
			speed.offset((px - x) / DROP_INTERVAL, (py - y) / DROP_INTERVAL);
		}
	}

	public ItemSprite view( Item item ){
		view(item.image(), item.glowing());
		if (item instanceof Gem && item.quantity() > 0 && !(this instanceof MissileSprite)
				&& (heap == null || item.quantity() > 1)) {
			gemPile = (Gem) item;
			// 珠宝围绕物品格中心逐颗绘制。
			width = height = SIZE;
		}
		item.tintSprite(this);
		Emitter emitter = item.emitter();
		if (emitter != null && parent != null) {
			emitter.pos( this );
			parent.add( emitter );
			this.emitter = emitter;
		}
		return this;
	}
	
	public ItemSprite view( Heap heap ){
		if (heap.size() <= 0 || heap.items == null){
			return view( 0, null );
		}

		switch (heap.type) {
			case HEAP: case FOR_SALE:
				view( heap.peek() ); break;
			case CHEST:
				view( ItemSpriteSheet.CHEST, null ); break;
			case LOCKED_CHEST:
				view( ItemSpriteSheet.LOCKED_CHEST, null ); break;
			case CRYSTAL_CHEST:
				view( ItemSpriteSheet.CRYSTAL_CHEST, null ); break;
			case TOMB:
				view( ItemSpriteSheet.TOMB, null ); break;
			case SKELETON:
				view( ItemSpriteSheet.BONES, null ); break;
			case REMAINS:
				view( ItemSpriteSheet.REMAINS, null ); break;
			default:
				view( 0, null );
		}

		alpha( heap.hidden ? 0.1f : 1f);

		return this;
	}
	
	public ItemSprite view( int image, Glowing glowing ) {
		gemPile = null;
		if (this.emitter != null) this.emitter.killAndErase();
		emitter = null;
		frame( image );
		glow( glowing );
		return this;
	}

	public void frame( int image ){
		// Retain the original item index for all inventory, heap and dialog callers.
		if (image == ItemSpriteSheet.SEAL) {
			texture(Assets.Sprites.BROKEN_SEAL);
			int left = BrokenSeal.isComplete() ? 13 : 0;
			frame(texture.uvRect(left, 0, left + 13, 16));
			perspectiveRaise = 5 / 16f;
			return;
		}
		texture(Assets.Sprites.ITEMS);
		frame( ItemSpriteSheet.Frames.film.get( image ));

		float height = ItemSpriteSheet.Frames.film.height( image );
		//adds extra raise to very short items, so they are visible
		if (height < 8f){
			perspectiveRaise =  (5 + 8 - height) / 16f;
		}
	}
	
	public synchronized void glow( Glowing glowing ){
		this.glowing = glowing;
		if (glowing == null) resetColor();
	}

	@Override
	public void kill() {
		super.kill();
		if (emitter != null) {
			emitter.on = false;
			emitter.autoKill = true;
		}
		emitter = null;
	}

	private float[] shadowMatrix = new float[16];

	@Override
	protected void updateMatrix() {
		super.updateMatrix();
		Matrix.copy(matrix, shadowMatrix);
		Matrix.translate(shadowMatrix,
				(width() * (1f - shadowWidth)) / 2f,
				(height() * (1f - shadowHeight)) + shadowOffset);
		Matrix.scale(shadowMatrix, shadowWidth, shadowHeight);
	}

	@Override
	public void draw() {
		Level level = Dungeon.level;
		boolean underFrame = heap != null && level != null && heap.pos >= 0 && heap.pos < level.length()
				&& level.cellAt(heap.pos).has(CellContent.OVERHEAD);
		if (underFrame && GameScene.deferOverheadContent(this)) return;
		float originalAm = am, originalAa = aa;
		if (underFrame) { am *= 0.5f; aa *= 0.5f; }
		try {
			drawItem();
		} finally {
			am = originalAm;
			aa = originalAa;
		}
	}

	private void drawItem() {
		if (gemPile != null) {
			if (gemLayers == null) gemLayers = new Image[Gem.Type.values().length];
			float spread = heap == null ? INVENTORY_GEM_SPREAD : 1f;
			float middle = SIZE / 2f;
			for (Gem.Stone stone : gemPile.layout()) {
				int i = stone.type.ordinal();
				if (gemLayers[i] == null) {
					gemLayers[i] = new Image(Assets.Sprites.ITEMS);
					gemLayers[i].frame(ItemSpriteSheet.Frames.film.get(stone.type.image));
					gemLayers[i].origin.set(gemLayers[i].width / 2, gemLayers[i].height / 2);
				}
				Image layer = gemLayers[i];
				layer.camera = camera();
				layer.scale.set(scale.x * stone.scale, scale.y * stone.scale);
				layer.angle = stone.angle;
				float centerX = x + (middle + (stone.x - middle) * spread) * scale.x - layer.origin.x;
				float centerY = y + (middle + (stone.y - middle) * spread) * scale.y - layer.origin.y;

				// 先把本颗的轮廓投在已绘出的袋底或下层珠宝上，光线来自左上方。
				layer.x = centerX + 0.65f * stone.shadowOffset * scale.x;
				layer.y = centerY + stone.shadowOffset * scale.y;
				layer.rm = layer.gm = layer.bm = layer.ra = layer.ga = layer.ba = 0;
				layer.am = am * 0.52f;
				layer.aa = aa * 0.52f;
				layer.draw();

				layer.x = centerX;
				layer.y = centerY;
				layer.rm = rm * stone.light; layer.gm = gm * stone.light; layer.bm = bm * stone.light;
				layer.am = am;
				layer.ra = ra; layer.ga = ga; layer.ba = ba; layer.aa = aa;
				layer.draw();
			}
			return;
		}
		if (texture == null || (!dirty && buffer == null))
			return;

		if (renderShadow) {
			if (dirty) {
				((Buffer)verticesBuffer).position(0);
				verticesBuffer.put(vertices);
				if (buffer == null)
					buffer = new Vertexbuffer(verticesBuffer);
				else
					buffer.updateVertices(verticesBuffer);
				dirty = false;
			}

			NoosaScript script = script();

			texture.bind();

			script.camera(camera());

			updateMatrix();

			script.uModel.valueM4(shadowMatrix);
			script.lighting(
					0, 0, 0, am * .6f,
					0, 0, 0, aa * .6f);

			script.drawQuad(buffer);
		}

		super.draw();

	}

	@Override
	public void destroy() {
		if (gemLayers != null) {
			for (Image layer : gemLayers) if (layer != null) layer.destroy();
		}
		super.destroy();
	}

	@Override
	public synchronized void update() {
		super.update();

		visible = (heap == null || (heap.seen && (Dungeon.level == null || !Dungeon.level.hasTerrain(heap.pos, Terrain.COLLAPSE_WALL))));

		if (emitter != null){
			emitter.visible = visible;
		}

		if (dropInterval > 0){
			shadowOffset -= speed.y * Game.elapsed * 0.8f;

			if ((dropInterval -= Game.elapsed) <= 0){

				speed.set(0);
				acc.set(0);
				shadowOffset = 0.25f;
				place(heap.pos);

				if (visible) {

					if (Dungeon.level.water[heap.pos]) {
						GameScene.ripple(heap.pos);
					}

					if (Dungeon.level.water[heap.pos]) {
						Sample.INSTANCE.play( Assets.Sounds.WATER, 0.8f, Random.Float( 1f, 1.45f ) );
					} else if (Dungeon.level.terrainAt(heap.pos) == Terrain.EMPTY_SP) {
						Sample.INSTANCE.play( Assets.Sounds.STURDY, 0.8f, Random.Float( 1.16f, 1.25f ) );
					} else if (Dungeon.level.hasTerrain(heap.pos, Terrain.GRASS)
							|| Dungeon.level.hasTerrain(heap.pos, Terrain.EMBERS)
							|| Dungeon.level.hasTerrain(heap.pos, Terrain.EMBERS)
							|| Dungeon.level.hasTerrain(heap.pos, Terrain.FURROWED_GRASS)){
						Sample.INSTANCE.play( Assets.Sounds.GRASS, 0.8f, Random.Float( 1.16f, 1.25f ) );
					} else if (Dungeon.level.hasTerrain(heap.pos, Terrain.HIGH_GRASS)) {
						Sample.INSTANCE.play( Assets.Sounds.STEP, 0.8f, Random.Float( 1.16f, 1.25f ) );
					} else {
						Sample.INSTANCE.play( Assets.Sounds.STEP, 0.8f, Random.Float( 1.16f, 1.25f ));
					}
				}
			}
		}

		if (visible && glowing != null) {
			if (glowing.rainbow) {
				float angle = 2f * (float)Math.PI * Game.timeTotal / glowing.period;
				float value = 0.5f;
				rm = gm = bm = 1 - value;
				ra = (0.5f + 0.5f*(float)Math.sin(angle)) * value;
				ga = (0.5f + 0.5f*(float)Math.sin(angle + 2f*Math.PI/3f)) * value;
				ba = (0.5f + 0.5f*(float)Math.sin(angle + 4f*Math.PI/3f)) * value;
				return;
			}
			if (glowUp && (phase += Game.elapsed) > glowing.period) {
				
				glowUp = false;
				phase = glowing.period;
				
			} else if (!glowUp && (phase -= Game.elapsed) < 0) {
				
				glowUp = true;
				phase = 0;
				
			}
			
			float value = phase / glowing.period * 0.6f;
			
			rm = gm = bm = 1 - value;
			ra = glowing.red * value;
			ga = glowing.green * value;
			ba = glowing.blue * value;
		}
	}

	public static int pick( int index, int x, int y ) {
		SmartTexture tx = TextureCache.get( Assets.Sprites.ITEMS );
		int row = index >>> 16;
		int col = index & 0xFFFF;
		return tx.getPixel( col * SIZE + x, row * SIZE + y );
	}
	
	public static class Glowing {
		
		public int color;
		public float red;
		public float green;
		public float blue;
		public float period;
		public boolean rainbow;
		
		public Glowing( int color ) {
			this( color, 1f );
		}
		
		public Glowing( int color, float period ) {

			this.color = color;

			red = (color >> 16) / 255f;
			green = ((color >> 8) & 0xFF) / 255f;
			blue = (color & 0xFF) / 255f;
			
			this.period = period;
		}

		public static Glowing rainbow(float period) {
			Glowing result = new Glowing(0xFFFFFF, period);
			result.rainbow = true;
			return result;
		}
	}
}
