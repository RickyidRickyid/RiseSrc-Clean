package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;

class TextureMap$3 implements Callable<String> {
   TextureMap$3(TextureMap var1, TextureAtlasSprite var2) {
      this.cdx = var2;
   }

   public String IH() {
      return this.cdx.OR() + " frames";
   }
}
