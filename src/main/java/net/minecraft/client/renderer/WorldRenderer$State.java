package net.minecraft.client.renderer;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class WorldRenderer$State {
   private final int[] bTL;
   private final VertexFormat bTM;
   TextureAtlasSprite[] bTN;

   public WorldRenderer$State(WorldRenderer var1, int[] var2, VertexFormat var3, TextureAtlasSprite[] var4) {
      this.bTL = var2;
      this.bTM = var3;
      this.bTN = var4;
   }

   public int[] Mz() {
      return this.bTL;
   }

   public int Mo() {
      return this.bTL.length / this.bTM.PE();
   }

   public VertexFormat Mn() {
      return this.bTM;
   }
}
