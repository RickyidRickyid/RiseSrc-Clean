package net.optifine.shaders;

import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.resources.IResourceManager;

public class h extends AbstractTexture {
   public h() {
      this.b(null);
   }

   @Override
   public void b(IResourceManager var1) {
      int[] var2 = ak.bR(1, -1);
      ak.a(this.Ow(), var2, 1, 1, false, false);
   }
}
