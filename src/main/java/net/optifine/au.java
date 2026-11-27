package net.optifine;

import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public class au {
   private static net.minecraft.client.d P;
   private static net.minecraft.client.settings.a aLB;
   private static net.minecraft.profiler.d ega;
   public static boolean dj = false;
   public static av egb = new av();
   public static av egc = new av();
   public static av egd = new av();
   public static av ege = new av();
   public static av egf = new av();
   public static av egg = new av();
   public static av egh = new av();
   private static final long[] egi = new long[512];
   private static final long[] egj = new long[512];
   private static final long[] egk = new long[512];
   private static final long[] egl = new long[512];
   private static final long[] egm = new long[512];
   private static final long[] egn = new long[512];
   private static final long[] ego = new long[512];
   private static final long[] egp = new long[512];
   private static final boolean[] egq = new boolean[512];
   private static int egr = 0;
   private static long egs = -1L;
   private static long egt = 0L;
   private static long egu = System.currentTimeMillis();
   private static long egv = aCk();
   private static long egw = egu;
   private static long egx = egv;
   private static long egy = 1L;
   private static long egz = 0L;
   private static int egA = 0;

   public static boolean aCj() {
      long var0 = System.currentTimeMillis();
      long var2 = aCk();
      boolean var4 = false;
      if (var2 < egx) {
         double var5 = (double)egz / 1000000.0;
         double var7 = (double)egy / 1000.0;
         int var9 = (int)(var5 / var7);
         if (var9 > 0) {
            egA = var9;
         }

         egu = var0;
         egv = var2;
         egy = 0L;
         egz = 0L;
         var4 = true;
      } else {
         egy = var0 - egu;
         egz = var2 - egv;
      }

      egw = var0;
      egx = var2;
      return var4;
   }

   private static long aCk() {
      Runtime var0 = Runtime.getRuntime();
      return var0.totalMemory() - var0.freeMemory();
   }

   public static void aCl() {
      if (P == null) {
         P = net.minecraft.client.d.BL();
         aLB = P.aLB;
         ega = P.bkU;
      }

      if (aLB.bNq && (aLB.clT || aLB.clp)) {
         dj = true;
         long var0 = System.nanoTime();
         if (egs == -1L) {
            egs = var0;
         } else {
            int var2 = egr & egi.length - 1;
            egr++;
            boolean var3 = aCj();
            egi[var2] = var0 - egs - egt;
            egj[var2] = egb.egC;
            egk[var2] = egc.egC;
            egl[var2] = egd.egC;
            egm[var2] = ege.egC;
            egn[var2] = egf.egC;
            ego[var2] = egg.egC;
            egp[var2] = egh.egC;
            egq[var2] = var3;
            egb.aX();
            egc.aX();
            egf.aX();
            ege.aX();
            egd.aX();
            egg.aX();
            egh.aX();
            egs = System.nanoTime();
         }
      } else {
         dj = false;
         egs = -1L;
      }
   }

   public static void l(ScaledResolution var0) {
      if (aLB != null && (aLB.clT || aLB.clp)) {
         long var1 = System.nanoTime();
         GlStateManager.cQ(256);
         GlStateManager.cR(5889);
         GlStateManager.KH();
         GlStateManager.Kn();
         GlStateManager.KG();
         GlStateManager.e(0.0, (double)P.bjX, (double)P.bjY, 0.0, 1000.0, 3000.0);
         GlStateManager.cR(5888);
         GlStateManager.KH();
         GlStateManager.KG();
         GlStateManager.j(0.0F, 0.0F, -2000.0F);
         GL11.glLineWidth(1.0F);
         GlStateManager.KA();
         Tessellator var3 = Tessellator.LU();
         WorldRenderer var4 = var3.LV();
         var4.a(1, DefaultVertexFormats.cfd);

         for (int var5 = 0; var5 < egi.length; var5++) {
            int var6 = (var5 - egr & egi.length - 1) * 100 / egi.length;
            var6 += 155;
            float var7 = (float)P.bjY;
            long var8 = 0L;
            if (egq[var5]) {
               a(var5, egi[var5], var6, var6 / 2, 0, var7, var4);
            } else {
               a(var5, egi[var5], var6, var6, var6, var7, var4);
               var7 -= (float)a(var5, egp[var5], var6 / 2, var6 / 2, var6 / 2, var7, var4);
               var7 -= (float)a(var5, ego[var5], 0, var6, 0, var7, var4);
               var7 -= (float)a(var5, egn[var5], var6, var6, 0, var7, var4);
               var7 -= (float)a(var5, egm[var5], var6, 0, 0, var7, var4);
               var7 -= (float)a(var5, egl[var5], var6, 0, var6, var7, var4);
               var7 -= (float)a(var5, egk[var5], 0, 0, var6, var7, var4);
               float var10 = var7 - (float)a(var5, egj[var5], 0, var6, var6, var7, var4);
            }
         }

         a(0, egi.length, 33333333L, 196, 196, 196, (float)P.bjY, var4);
         a(0, egi.length, 16666666L, 196, 196, 196, (float)P.bjY, var4);
         var3.qu();
         GlStateManager.Kz();
         int var15 = P.bjY - 80;
         int var17 = P.bjY - 160;
         P.fontRendererObj.a("30", 2.0, (double)(var17 + 1), -8947849);
         P.fontRendererObj.a("30", 1.0, (double)var17, -3881788);
         P.fontRendererObj.a("60", 2.0, (double)(var15 + 1), -8947849);
         P.fontRendererObj.a("60", 1.0, (double)var15, -3881788);
         GlStateManager.cR(5889);
         GlStateManager.KI();
         GlStateManager.cR(5888);
         GlStateManager.KI();
         GlStateManager.Kz();
         float var24 = 1.0F - (float)((double)(System.currentTimeMillis() - egu) / 1000.0);
         var24 = net.minecraft.src.a.F(var24, 0.0F, 1.0F);
         int var26 = (int)(170.0F + var24 * 85.0F);
         int var9 = (int)(100.0F + var24 * 55.0F);
         int var27 = (int)(10.0F + var24 * 10.0F);
         int var11 = var26 << 16 | var9 << 8 | var27;
         int var12 = 512 / var0.getScaleFactor() + 2;
         int var13 = P.bjY / var0.getScaleFactor() - 8;
         net.minecraft.client.gui.z var14 = P.bky;
         net.minecraft.client.gui.z.drawRect(var12 - 1, var13 - 1, var12 + 50, var13 + 10, -1605349296);
         P.fontRendererObj.a(" " + egA + " MB/s", (double)var12, (double)var13, var11);
         egt = System.nanoTime() - var1;
      }
   }

   private static long a(int var0, long var1, int var3, int var4, int var5, float var6, WorldRenderer var7) {
      long var8 = var1 / 200000L;
      if (var8 < 3L) {
         return 0L;
      } else {
         var7.H((double)((float)var0 + 0.5F), (double)(var6 - (float)var8 + 0.5F), 0.0).s(var3, var4, var5, 255).Mj();
         var7.H((double)((float)var0 + 0.5F), (double)(var6 + 0.5F), 0.0).s(var3, var4, var5, 255).Mj();
         return var8;
      }
   }

   private static long a(int var0, int var1, long var2, int var4, int var5, int var6, float var7, WorldRenderer var8) {
      long var9 = var2 / 200000L;
      if (var9 < 3L) {
         return 0L;
      } else {
         var8.H((double)((float)var0 + 0.5F), (double)(var7 - (float)var9 + 0.5F), 0.0).s(var4, var5, var6, 255).Mj();
         var8.H((double)((float)var1 + 0.5F), (double)(var7 - (float)var9 + 0.5F), 0.0).s(var4, var5, var6, 255).Mj();
         return var9;
      }
   }

   public static boolean bd() {
      return dj;
   }
}
