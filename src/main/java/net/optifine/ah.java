package net.optifine;

import java.util.Properties;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class ah {
   private final ResourceLocation eeA;
   private int eeB = 0;
   private int eeC = 2;
   private final boolean eeD;
   private static final int eeE = 2;
   private static final int eeF = 0;
   private static final int eeG = 1;
   private static final int eeH = 2;

   public ah(ResourceLocation var1, int var2, int var3, boolean var4) {
      this.eeA = var1;
      this.eeB = var2;
      this.eeC = var3;
      this.eeD = var4;
   }

   public static ah a(String var0, int var1, Properties var2) {
      ResourceLocation var3 = new ResourceLocation(var0);
      int var4 = hG(b("scaleMode", var1, var2));
      int var5 = var4 == 0 ? 2 : 1;
      int var6 = J(b("scale", var1, var2), var5);
      boolean var7 = net.minecraft.src.a.p(b("center", var1, var2), false);
      return new ah(var3, var4, var6, var7);
   }

   private static String b(String var0, int var1, Properties var2) {
      if (var2 == null) {
         return null;
      } else {
         String var3 = var2.getProperty("dim" + var1 + "." + var0);
         return var3 != null ? var3 : var2.getProperty(var0);
      }
   }

   private static int hG(String var0) {
      if (var0 == null) {
         return 0;
      } else {
         var0 = var0.toLowerCase().trim();
         if (var0.equals("fixed")) {
            return 0;
         } else if (var0.equals("full")) {
            return 1;
         } else if (var0.equals("stretch")) {
            return 2;
         } else {
            ai.warn("Invalid scale mode: " + var0);
            return 0;
         }
      }
   }

   private static int J(String var0, int var1) {
      if (var0 == null) {
         return var1;
      } else {
         var0 = var0.trim();
         int var2 = net.minecraft.src.a.x(var0, -1);
         if (var2 < 1) {
            ai.warn("Invalid scale: " + var0);
            return var1;
         } else {
            return var2;
         }
      }
   }

   public void bG(int var1, int var2) {
      GlStateManager.Km();
      GlStateManager.Ks();
      Tessellator var3 = Tessellator.LU();
      WorldRenderer var4 = var3.LV();
      net.minecraft.src.a.Cc().a(this.eeA);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      double var5 = (double)(16 * this.eeC);
      double var7 = (double)var1 / var5;
      double var9 = (double)var2 / var5;
      double var11 = 0.0;
      double var13 = 0.0;
      if (this.eeD) {
         var11 = (var5 - (double)var1) / (var5 * 2.0);
         var13 = (var5 - (double)var2) / (var5 * 2.0);
      }

      switch (this.eeB) {
         case 1:
            var5 = (double)Math.max(var1, var2);
            var7 = (double)(this.eeC * var1) / var5;
            var9 = (double)(this.eeC * var2) / var5;
            if (this.eeD) {
               var11 = (double)this.eeC * (var5 - (double)var1) / (var5 * 2.0);
               var13 = (double)this.eeC * (var5 - (double)var2) / (var5 * 2.0);
            }
            break;
         case 2:
            var7 = (double)this.eeC;
            var9 = (double)this.eeC;
            var11 = 0.0;
            var13 = 0.0;
      }

      var4.a(7, DefaultVertexFormats.cfg);
      var4.H(0.0, (double)var2, 0.0).s(var11, var13 + var9).s(255, 255, 255, 255).Mj();
      var4.H((double)var1, (double)var2, 0.0).s(var11 + var7, var13 + var9).s(255, 255, 255, 255).Mj();
      var4.H((double)var1, 0.0, 0.0).s(var11 + var7, var13).s(255, 255, 255, 255).Mj();
      var4.H(0.0, 0.0, 0.0).s(var11, var13).s(255, 255, 255, 255).Mj();
      var3.qu();
   }
}
