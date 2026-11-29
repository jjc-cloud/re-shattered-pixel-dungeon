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

package com.shatteredpixel.shatteredpixeldungeon.tiles;

import com.badlogic.gdx.graphics.Pixmap;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.levels.CellContent;
import com.shatteredpixel.shatteredpixeldungeon.levels.CellState;
import com.shatteredpixel.shatteredpixeldungeon.levels.MiningLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.watabou.gltextures.TextureCache;
import com.watabou.noosa.Image;
import com.watabou.noosa.TextureFilm;
import com.watabou.utils.PathFinder;

public class DungeonTerrainTilemap extends CrystalDoorTilemap {

	static DungeonTerrainTilemap instance;
	private static final int[] ALCHEMY_FLOORS = {
			DungeonTileSheet.FLOOR, DungeonTileSheet.FLOOR_ALT_1, DungeonTileSheet.FLOOR_ALT_2,
			DungeonTileSheet.FLOOR_DECO, DungeonTileSheet.FLOOR_DECO_ALT,
			DungeonTileSheet.FLOOR_SP, DungeonTileSheet.FLOOR_SP_ALT,
			DungeonTileSheet.MINE_FLOOR_DECO_HEAVY, DungeonTileSheet.MINE_FLOOR_DECO_HEAVY_ALT,
			DungeonTileSheet.GRASS, DungeonTileSheet.GRASS_ALT,
			DungeonTileSheet.EMBERS, DungeonTileSheet.EMBERS_ALT,
			DungeonTileSheet.EMBERS_SP, DungeonTileSheet.EMBERS_SP_ALT
	};
	private final int alchemyFloorOffset;

	public DungeonTerrainTilemap(){
		super(Dungeon.level.tilesTex());

		Pixmap terrain = texture.bitmap;
		int width = terrain.getWidth(), height = terrain.getHeight();
		int columns = width / SIZE;
		alchemyFloorOffset = columns * (height / SIZE);
		String textureKey = "alchemy-floor:" + Dungeon.level.tilesTex();
		if (TextureCache.contains(textureKey)) {
			texture = TextureCache.get(textureKey);
		} else {
			int extraRows = (ALCHEMY_FLOORS.length + columns - 1) / columns;
			int atlasHeight = height + SIZE * extraRows;
			int[] pixels = new int[width * atlasHeight];
			for (int y = 0; y < height; y++) for (int x = 0; x < width; x++) {
				pixels[x + y * width] = terrain.getPixel(x, y);
			}
			int potX = DungeonTileSheet.RAISED_ALCHEMY_POT % columns * SIZE;
			int potY = DungeonTileSheet.RAISED_ALCHEMY_POT / columns * SIZE;
			// 只生成炼金台下方使用的地板变体，按透明锅口露出动态水面。
			for (int i = 0; i < ALCHEMY_FLOORS.length; i++) {
				int sourceX = ALCHEMY_FLOORS[i] % columns * SIZE;
				int sourceY = ALCHEMY_FLOORS[i] / columns * SIZE;
				int destX = i % columns * SIZE;
				int destY = height + i / columns * SIZE;
				for (int y = 0; y < SIZE; y++) for (int x = 0; x < SIZE; x++) {
					if ((terrain.getPixel(potX + x, potY + y) & 0xFF) != 0) {
						pixels[destX + x + (destY + y) * width] = terrain.getPixel(sourceX + x, sourceY + y);
					}
				}
			}
			texture = TextureCache.createPixels(textureKey, width, atlasHeight, pixels);
		}
		tileset = new TextureFilm(texture, SIZE, SIZE);

		map( Dungeon.level.terrainVisuals(), Dungeon.level.width() );

		instance = this;
	}

	private int terrainForStitching(int pos) {
		if (pos < 0 || pos >= size) return -1;
		int tile = map[pos];
		if (DungeonTileSheet.doorTile(tile)) return tile;
		if (Dungeon.level.hasTerrain(pos, Terrain.WATER)) return Terrain.WATER;
		CellState state = Dungeon.level.cellAt(pos);
		return state.has(CellContent.OVERHEAD) ? state.ground() : tile;
	}

	@Override
	protected int tileVisual(int pos, int tile, boolean flat) {
        if (!flat && !DungeonTileSheet.wallStitcheable(tile) && !DungeonTileSheet.doorTile(tile)) {
            if (Dungeon.level.cellAt(pos).hasTerrain(Terrain.WATER)) tile = Terrain.WATER;
            else if (TerrainFeaturesTilemap.contentVisual(pos, tile) >= 0
                    || tile == Terrain.TRAP || tile == Terrain.SECRET_TRAP || tile == Terrain.INACTIVE_TRAP)
                tile = Dungeon.level.cellAt(pos).ground();
        }
		if (!flat && DungeonTileSheet.doorTile(tile) && Dungeon.level instanceof VaultLevel
				&& ((VaultLevel) Dungeon.level).customDoorCell(pos)) {
			return DungeonTileSheet.getVisualWithAlts(DungeonTileSheet.FLOOR_SP, pos);
		}
		if (!flat && Dungeon.level instanceof VaultLevel && ((VaultLevel) Dungeon.level).customStatueCell(pos)) {
			return DungeonTileSheet.getVisualWithAlts(DungeonTileSheet.FLOOR, pos);
		}
		int visual = DungeonTileSheet.directVisuals.get(tile, -1);
		if (visual != -1) {
			if (visual == DungeonTileSheet.FLOOR_DECO && Dungeon.level instanceof MiningLevel) {
				for (int i : PathFinder.NEIGHBOURS4) {
					if (map[pos + i] == Terrain.MINE_BOULDER) {
						visual = DungeonTileSheet.MINE_FLOOR_DECO_HEAVY;
						break;
					}
				}
			}
			visual = DungeonTileSheet.getVisualWithAlts(visual, pos);
			if (!flat && !Dungeon.level.cellAt(pos).buried()
					&& Dungeon.level.cellAt(pos).hasTerrain(Terrain.ALCHEMY)) {
				for (int i = 0; i < ALCHEMY_FLOORS.length; i++) {
					if (ALCHEMY_FLOORS[i] == visual) return alchemyFloorOffset + i;
				}
			}
			return visual;
		}

		if (tile == Terrain.WATER) {
			int top = pos + PathFinder.CIRCLE4[0];
			int right = pos + PathFinder.CIRCLE4[1];
			int bottom = pos + PathFinder.CIRCLE4[2];
			int left = pos + PathFinder.CIRCLE4[3];
			return DungeonTileSheet.stitchWaterTile(
					terrainForStitching(top), terrainForStitching(right),
					terrainForStitching(bottom), terrainForStitching(left)
			);

		} else if (tile == Terrain.CHASM) {
			return DungeonTileSheet.stitchChasmTile(terrainForStitching(pos - mapWidth));
		}

		if (!flat) {
			if ((DungeonTileSheet.doorTile(tile))) {
				return DungeonTileSheet.getRaisedDoorTile(tile, map[pos - mapWidth]);
			} else if (DungeonTileSheet.wallStitcheable(tile)){
				int wall = DungeonTileSheet.getRaisedWallTile(
						tile,
						pos,
						(pos+1) % mapWidth != 0 ?   map[pos + 1] : -1,
						pos + mapWidth < size ?     map[pos + mapWidth] : -1,
						pos % mapWidth != 0 ?       map[pos - 1] : -1
						);
				return wall;
			} else if (tile == Terrain.STATUE) {
				return DungeonTileSheet.RAISED_STATUE;
			} else if (tile == Terrain.STATUE_SP) {
				return DungeonTileSheet.RAISED_STATUE_SP;
			} else if (tile == Terrain.REGION_DECO) {
				return DungeonTileSheet.RAISED_REGION_DECO;
			} else if (tile == Terrain.REGION_DECO_ALT) {
				return DungeonTileSheet.RAISED_REGION_DECO_ALT;
			} else if (tile == Terrain.SEWER_BARREL_MARKED) {
				return DungeonTileSheet.RAISED_SEWER_BARREL_MARKED;
			} else if (tile == Terrain.SEWER_BARREL_MARKED_ALT) {
				return DungeonTileSheet.RAISED_SEWER_BARREL_MARKED_ALT;
			} else if (tile == Terrain.MINE_CRYSTAL) {
				return DungeonTileSheet.getVisualWithAlts(
						DungeonTileSheet.RAISED_MINE_CRYSTAL_BLUE_1,
						pos);
			} else if (tile == Terrain.MINE_BOULDER) {
				return DungeonTileSheet.getVisualWithAlts(
						DungeonTileSheet.RAISED_MINE_BOULDER,
						pos);
			} else if (tile == Terrain.ALCHEMY) {
				return DungeonTileSheet.RAISED_ALCHEMY_POT;
			} else if (tile == Terrain.BARRICADE) {
				return DungeonTileSheet.RAISED_BARRICADE;
			} else if (tile == Terrain.HIGH_GRASS) {
				return DungeonTileSheet.getVisualWithAlts(
						DungeonTileSheet.RAISED_HIGH_GRASS,
						pos);
			} else if (tile == Terrain.FURROWED_GRASS) {
				return DungeonTileSheet.getVisualWithAlts(
						DungeonTileSheet.RAISED_FURROWED_GRASS,
						pos);
			} else {
				return DungeonTileSheet.NULL_TILE;
			}
		} else {
			if (tile == Terrain.SEWER_BARREL_MARKED || tile == Terrain.SEWER_BARREL_MARKED_ALT) {
				return DungeonTileSheet.directFlatVisuals.get(tile);
			}
			visual = DungeonTileSheet.directFlatVisuals.get(tile);
			if (tile == Terrain.COLLAPSE_WALL && Dungeon.level.caveCollapse != null
					&& Dungeon.level.caveCollapse.hasGold(pos)) visual = DungeonTileSheet.FLAT_COLLAPSE_WALL_DECO;
			return DungeonTileSheet.getVisualWithAlts(visual, pos);
		}

	}

	public static Image tile(int pos, int tile ) {
		Image img = new Image( instance.texture );
		img.frame( instance.tileset.get( instance.getTileVisual( pos, tile, true ) ) );
		return img;
	}

	@Override
	protected boolean needsRender(int pos) {
		return super.needsRender(pos) && data[pos] != DungeonTileSheet.WATER;
	}
}
