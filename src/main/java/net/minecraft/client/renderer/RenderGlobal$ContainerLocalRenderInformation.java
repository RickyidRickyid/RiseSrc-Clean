package net.minecraft.client.renderer;

import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.ao;

public class RenderGlobal$ContainerLocalRenderInformation {
   final RenderChunk bSK;
   ao bar;
   int bSL;

   public RenderGlobal$ContainerLocalRenderInformation(RenderChunk var1, ao var2, int var3) {
      this.bSK = var1;
      this.bar = var2;
      this.bSL = var3;
   }

   public void a(byte var1, ao var2) {
      this.bSL = this.bSL | var1 | 1 << var2.ordinal();
   }

   public boolean i(ao var1) {
      return (this.bSL & 1 << var1.ordinal()) > 0;
   }

   void a(ao var1, int var2) {
      this.bar = var1;
      this.bSL = var2;
   }
}
