package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;

class TextureAtlasSprite$1 implements Callable<String> {
   TextureAtlasSprite$1(TextureAtlasSprite var1, int[][] var2) {
      this.ccO = var2;
   }

   public String IH() {
      StringBuilder var1 = new StringBuilder();

      for (int[] var5 : this.ccO) {
         if (var1.length() > 0) {
            var1.append(", ");
         }

         var1.append(var5 == null ? "null" : var5.length);
      }

      return var1.toString();
   }
}
