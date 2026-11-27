package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;

class TextureMap$2 implements Callable<String> {
   TextureMap$2(TextureMap var1, TextureAtlasSprite var2) {
      this.cdw = var2;
   }

   public String IH() {
      return this.cdw.OI() + " x " + this.cdw.OJ();
   }
}
