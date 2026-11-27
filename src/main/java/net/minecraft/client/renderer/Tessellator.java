package net.minecraft.client.renderer;

import net.optifine.bi;

public class Tessellator {
   private final WorldRenderer bSR;
   private final WorldVertexBufferUploader bSS = new WorldVertexBufferUploader();
   private static final Tessellator bST = new Tessellator(2097152);

   public static Tessellator LU() {
      return bST;
   }

   public Tessellator(int var1) {
      this.bSR = new WorldRenderer(var1);
   }

   public void qu() {
      if (this.bSR.bTH != null) {
         bi.a(this.bSR.bTH);
      }

      this.bSR.Ml();
      this.bSS.b(this.bSR);
   }

   public WorldRenderer LV() {
      return this.bSR;
   }
}
