package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;

class TextureMap$1 implements Callable<String> {
   TextureMap$1(TextureMap var1, TextureAtlasSprite var2) {
      this.cdv = var2;
   }

   public String IH() {
      return this.cdv.OO();
   }
}
