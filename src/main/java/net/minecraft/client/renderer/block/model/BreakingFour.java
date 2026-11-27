package net.minecraft.client.renderer.block.model;

import java.util.Arrays;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class BreakingFour extends BakedQuad {
   private final TextureAtlasSprite bUn;

   public BreakingFour(BakedQuad var1, TextureAtlasSprite var2) {
      super(Arrays.copyOf(var1.MB(), var1.MB().length), var1.bTQ, FaceBakery.g(var1.MB()));
      this.bUn = var2;
      this.MQ();
      this.MG();
   }

   private void MQ() {
      for (int var1 = 0; var1 < 4; var1++) {
         this.dr(var1);
      }
   }

   private void dr(int var1) {
      int var2 = this.bTP.length / 4;
      int var3 = var2 * var1;
      float var4 = Float.intBitsToFloat(this.bTP[var3]);
      float var5 = Float.intBitsToFloat(this.bTP[var3 + 1]);
      float var6 = Float.intBitsToFloat(this.bTP[var3 + 2]);
      float var7 = 0.0F;
      float var8 = 0.0F;
      switch (this.aeu) {
         case dzG:
            var7 = var4 * 16.0F;
            var8 = (1.0F - var6) * 16.0F;
            break;
         case dzH:
            var7 = var4 * 16.0F;
            var8 = var6 * 16.0F;
            break;
         case dzI:
            var7 = (1.0F - var4) * 16.0F;
            var8 = (1.0F - var5) * 16.0F;
            break;
         case dzJ:
            var7 = var4 * 16.0F;
            var8 = (1.0F - var5) * 16.0F;
            break;
         case dzK:
            var7 = var6 * 16.0F;
            var8 = (1.0F - var5) * 16.0F;
            break;
         case dzL:
            var7 = (1.0F - var6) * 16.0F;
            var8 = (1.0F - var5) * 16.0F;
      }

      this.bTP[var3 + 4] = Float.floatToRawIntBits(this.bUn.ao((double)var7));
      this.bTP[var3 + 4 + 1] = Float.floatToRawIntBits(this.bUn.ap((double)var8));
   }
}
