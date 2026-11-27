package net.optifine.shaders;

import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureUtil;

public class d implements l {
   private int exU = -1;
   private String aDw = null;
   private ITextureObject exV = null;

   public d(int var1, String var2, ITextureObject var3) {
      this.exU = var1;
      this.aDw = var2;
      this.exV = var3;
   }

   @Override
   public int aFb() {
      return this.exU;
   }

   public String rr() {
      return this.aDw;
   }

   public ITextureObject aFc() {
      return this.exV;
   }

   @Override
   public int aFd() {
      return this.exV.LX();
   }

   @Override
   public void aFe() {
      TextureUtil.cO(this.exV.LX());
   }

   @Override
   public int aFf() {
      return 3553;
   }

   @Override
   public String toString() {
      return "textureUnit: " + this.exU + ", path: " + this.aDw + ", glTextureId: " + this.aFd();
   }
}
