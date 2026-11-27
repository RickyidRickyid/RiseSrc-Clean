package net.optifine.shaders;

import java.util.Iterator;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;

public class q implements Iterator<RenderChunk> {
   private final ViewFrustum eyJ;
   private final o eyK;
   private final net.optifine.d eyL = new net.optifine.d(0, 0, 0);

   public q(ViewFrustum var1, net.minecraft.util.b var2, net.minecraft.util.b var3, int var4, int var5) {
      this.eyJ = var1;
      this.eyK = new o(var2, var3, var4, var5);
   }

   @Override
   public boolean hasNext() {
      return this.eyK.hasNext();
   }

   public RenderChunk aFi() {
      net.minecraft.util.b var1 = this.eyK.aFg();
      this.eyL.ah(var1.xf() << 4, var1.xg() << 4, var1.xj() << 4);
      return this.eyJ.R(this.eyL);
   }

   @Override
   public void remove() {
      throw new RuntimeException("Not implemented");
   }
}
