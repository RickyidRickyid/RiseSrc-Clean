package net.optifine.util;

import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.resources.IResourceManager;
import net.optifine.bm;

class am implements ITickableTextureObject {
   @Override
   public void tick() {
      bm.Pf();
   }

   @Override
   public void b(IResourceManager var1) {
   }

   @Override
   public int LX() {
      return 0;
   }

   @Override
   public void f(boolean var1, boolean var2) {
   }

   @Override
   public void Ou() {
   }

   @Override
   public net.optifine.shaders.r Ow() {
      return null;
   }
}
