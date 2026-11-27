package net.optifine.player;

import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.util.ResourceLocation;

public class a extends ImageBufferDownload {
   private net.minecraft.client.entity.a epj;
   private final ResourceLocation epk;
   private boolean bnr;

   public a(net.minecraft.client.entity.a var1, ResourceLocation var2) {
      this.epj = var1;
      this.epk = var2;
   }

   @Override
   public BufferedImage d(BufferedImage var1) {
      BufferedImage var2 = b.f(var1);
      this.bnr = b.a(var1, var2);
      return var2;
   }

   @Override
   public void KU() {
      if (this.epj != null) {
         this.epj.f(this.epk);
         this.epj.V(this.bnr);
      }

      this.hK();
   }

   public void hK() {
      this.epj = null;
   }

   public boolean DW() {
      return this.bnr;
   }
}
