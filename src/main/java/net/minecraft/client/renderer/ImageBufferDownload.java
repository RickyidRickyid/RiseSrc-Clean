package net.minecraft.client.renderer;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

public class ImageBufferDownload implements IImageBuffer {
   private int[] bPw;
   private int auz;
   private int auA;

   @Override
   public BufferedImage d(BufferedImage var1) {
      if (var1 == null) {
         return null;
      } else {
         this.auz = 64;
         this.auA = 64;
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();

         byte var4;
         for (var4 = 1; this.auz < var2 || this.auA < var3; var4 *= 2) {
            this.auz *= 2;
            this.auA *= 2;
         }

         BufferedImage var5 = new BufferedImage(this.auz, this.auA, 2);
         Graphics var6 = var5.getGraphics();
         var6.drawImage(var1, 0, 0, null);
         if (var1.getHeight() == 32 * var4) {
            var6.drawImage(var5, 24 * var4, 48 * var4, 20 * var4, 52 * var4, 4 * var4, 16 * var4, 8 * var4, 20 * var4, null);
            var6.drawImage(var5, 28 * var4, 48 * var4, 24 * var4, 52 * var4, 8 * var4, 16 * var4, 12 * var4, 20 * var4, null);
            var6.drawImage(var5, 20 * var4, 52 * var4, 16 * var4, 64 * var4, 8 * var4, 20 * var4, 12 * var4, 32 * var4, null);
            var6.drawImage(var5, 24 * var4, 52 * var4, 20 * var4, 64 * var4, 4 * var4, 20 * var4, 8 * var4, 32 * var4, null);
            var6.drawImage(var5, 28 * var4, 52 * var4, 24 * var4, 64 * var4, 0 * var4, 20 * var4, 4 * var4, 32 * var4, null);
            var6.drawImage(var5, 32 * var4, 52 * var4, 28 * var4, 64 * var4, 12 * var4, 20 * var4, 16 * var4, 32 * var4, null);
            var6.drawImage(var5, 40 * var4, 48 * var4, 36 * var4, 52 * var4, 44 * var4, 16 * var4, 48 * var4, 20 * var4, null);
            var6.drawImage(var5, 44 * var4, 48 * var4, 40 * var4, 52 * var4, 48 * var4, 16 * var4, 52 * var4, 20 * var4, null);
            var6.drawImage(var5, 36 * var4, 52 * var4, 32 * var4, 64 * var4, 48 * var4, 20 * var4, 52 * var4, 32 * var4, null);
            var6.drawImage(var5, 40 * var4, 52 * var4, 36 * var4, 64 * var4, 44 * var4, 20 * var4, 48 * var4, 32 * var4, null);
            var6.drawImage(var5, 44 * var4, 52 * var4, 40 * var4, 64 * var4, 40 * var4, 20 * var4, 44 * var4, 32 * var4, null);
            var6.drawImage(var5, 48 * var4, 52 * var4, 44 * var4, 64 * var4, 52 * var4, 20 * var4, 56 * var4, 32 * var4, null);
         }

         var6.dispose();
         this.bPw = ((DataBufferInt)var5.getRaster().getDataBuffer()).getData();
         this.l(0 * var4, 0 * var4, 32 * var4, 16 * var4);
         this.k(32 * var4, 0 * var4, 64 * var4, 32 * var4);
         this.l(0 * var4, 16 * var4, 64 * var4, 32 * var4);
         this.k(0 * var4, 32 * var4, 16 * var4, 48 * var4);
         this.k(16 * var4, 32 * var4, 40 * var4, 48 * var4);
         this.k(40 * var4, 32 * var4, 56 * var4, 48 * var4);
         this.k(0 * var4, 48 * var4, 16 * var4, 64 * var4);
         this.l(16 * var4, 48 * var4, 48 * var4, 64 * var4);
         this.k(48 * var4, 48 * var4, 64 * var4, 64 * var4);
         return var5;
      }
   }

   @Override
   public void KU() {
   }

   private void k(int var1, int var2, int var3, int var4) {
      if (!this.m(var1, var2, var3, var4)) {
         for (int var5 = var1; var5 < var3; var5++) {
            for (int var6 = var2; var6 < var4; var6++) {
               this.bPw[var5 + var6 * this.auz] = this.bPw[var5 + var6 * this.auz] & 16777215;
            }
         }
      }
   }

   private void l(int var1, int var2, int var3, int var4) {
      for (int var5 = var1; var5 < var3; var5++) {
         for (int var6 = var2; var6 < var4; var6++) {
            this.bPw[var5 + var6 * this.auz] = this.bPw[var5 + var6 * this.auz] | 0xFF000000;
         }
      }
   }

   private boolean m(int var1, int var2, int var3, int var4) {
      for (int var5 = var1; var5 < var3; var5++) {
         for (int var6 = var2; var6 < var4; var6++) {
            int var7 = this.bPw[var5 + var6 * this.auz];
            if ((var7 >> 24 & 0xFF) < 128) {
               return true;
            }
         }
      }

      return false;
   }
}
