package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.render.blackholeorbit.name"},
   description = "module.render.blackholeorbit.description",
   category = Category.RENDER
)
public final class BlackHoleOrbitModule extends gj {
   private final DragValue apr = new DragValue("Position", this, new Vector2d(260.0, 140.0), false);
   private InterfaceModule aps;
   private static final double apt = 190.0;
   private static final double apu = 135.0;
   private static final double apv = 120000.0;
   private static final double apw = 3.0;
   private static final double apx = 13.2;
   private static final double apy = 14.0;
   private static final double apz = 4.4;
   private static final double apA = 12.0;
   private static final double apB = 0.12;
   private static final double apC = 2.35;
   private static final double apD = 4000.0;
   private static final int apE = 8;
   private final wx apF = new wx();
   private final wx apG = new wx();
   private final wz apH = new wz(72);
   private final wz apI = new wz(72);
   private final ArrayList<wy> apJ = new ArrayList<>();
   private long apK = -1L;
   @EventLink
   public final dk<ft> apL = var1 -> {
      this.apr.o(new Vector2d(190.0, 135.0));
      Vector2d var2 = this.apr.atb;
      this.b(gh.kW).c(() -> this.d(var2));
      this.b(gh.kV).c(() -> this.e(var2));
      this.b(gh.kX).c(() -> this.c(var2));
   };

   @Override
   public void onEnable() {
      this.apK = -1L;
      this.lW();
   }

   private void c(Vector2d var1) {
      double var2 = this.lX();
      RenderUtil.c(var1.x, var1.y, 190.0, 135.0, var2, ajd.d(aef.su(), 140));
      String var4 = this.getName();
      gc.ku.a(18, ge.kJ).b(var4, var1.x + 10.0, var1.y + 11.0, this.sj().sk().getRGB());
      double var5 = var1.x + 10.0;
      double var7 = var1.y + 28.0;
      RenderUtil.c(var5, var7, 170.0, 97.0, Math.max(3.0, var2 - 1.0), ajd.d(Color.BLACK, 55));
      double var13 = var5 + 85.0;
      double var15 = var7 + 52.38;
      RenderUtil.g(var5, var7, 170.0, 97.0);

      try {
         this.b(var5, var7, 170.0, 97.0, var13, var15);
         this.lV();
         this.g(var13, var15);
         this.f(var13, var15);
      } finally {
         GL11.glDisable(3089);
      }
   }

   private void d(Vector2d var1) {
      RenderUtil.c(var1.x, var1.y, 190.0, 135.0, this.lX(), Color.BLACK);
   }

   private void e(Vector2d var1) {
      double var2 = this.lX();
      RenderUtil.c(var1.x + 0.5, var1.y + 0.5, 189.0, 134.0, var2, this.sj().so());
      double var4 = var1.x + 10.0;
      double var6 = var1.y + 28.0;
      double var12 = var4 + 85.0;
      double var14 = var6 + 52.38;
      Color var16 = ajd.d(this.sj().sk(), 55);
      RenderUtil.c(var12, var14, 26.0, var16);
   }

   private void f(double var1, double var3) {
      Color var5 = this.sj().sk();
      Color var6 = this.sj().sl();
      RenderUtil.c(var1, var3, 22.0, ajd.d(ajd.a(var5, var6, 0.5), 35));
      RenderUtil.c(var1, var3, 18.0, ajd.d(ajd.a(var6, var5, 0.65), 28));
      RenderUtil.c(var1, var3, 15.5, ajd.d(new Color(10, 10, 12), 255));
      RenderUtil.c(var1, var3, 13.0, ajd.d(Color.BLACK, 255));
   }

   private void lV() {
      long var1 = System.nanoTime();
      if (this.apK < 0L) {
         this.apK = var1;
      } else {
         double var3 = (double)(var1 - this.apK) / 1.0E9;
         this.apK = var1;
         var3 = c(var3, 0.004166666666666667, 0.05);
         this.a(this.apF, var3);
         this.a(this.apG, var3);
         if (this.apF.dj) {
            this.apH.h(this.apF.x, this.apF.y);
         }

         if (this.apG.dj) {
            this.apI.h(this.apG.x, this.apG.y);
         }

         Iterator var5 = this.apJ.iterator();

         while (var5.hasNext()) {
            wy var6 = (wy)var5.next();
            var6.apS += var3;
            double var7 = var6.x * var6.x + var6.y * var6.y + 9.0;
            double var9 = Math.sqrt(var7);
            if (!(var6.apS >= var6.apT) && !(var9 <= 14.0)) {
               this.a(var6, var3);
               var6.apV.h(var6.x, var6.y);
            } else {
               var5.remove();
            }
         }
      }
   }

   private void a(wx var1, double var2) {
      if (!var1.dj) {
         var1.apQ -= var2;
         if (var1.apQ <= 0.0) {
            var1.dj = true;
            this.a(var1, var1.apO);
         }
      } else {
         double var4 = var1.x * var1.x + var1.y * var1.y + 9.0;
         double var6 = Math.sqrt(var4);
         if (var6 <= 14.0) {
            var1.dj = false;
            var1.apQ = 0.65;
         } else {
            double var8 = 1.0 / (var4 * var6);
            double var10 = -120000.0 * var1.x * var8;
            double var12 = -120000.0 * var1.y * var8;
            double var14 = 12.0 / var4;
            double var16 = -var14 * var1.apM;
            double var18 = -var14 * var1.apN;
            var1.apM += (var10 + var16) * var2;
            var1.apN += (var12 + var18) * var2;
            var1.x = var1.x + var1.apM * var2;
            var1.y = var1.y + var1.apN * var2;
            double var20 = var4 * var6;
            double var22 = 240000.0 / var20;
            double var24 = 0.5 * var22 * 0.12 * 0.12;
            double var26 = c(1.0 + var24, 1.0, 6.0);
            if (!var1.apP && var26 >= 2.35) {
               var1.apP = true;
               this.b(var1, var26);
               var1.dj = false;
               var1.apQ = 1.1;
            }
         }
      }
   }

   private void a(wy var1, double var2) {
      double var4 = var1.x * var1.x + var1.y * var1.y + 9.0;
      double var6 = Math.sqrt(var4);
      double var8 = 1.0 / (var4 * var6);
      double var10 = -120000.0 * var1.x * var8;
      double var12 = -120000.0 * var1.y * var8;
      double var14 = 19.200000000000003 / var4;
      var1.apM = var1.apM + (var10 - var14 * var1.apM) * var2;
      var1.apN = var1.apN + (var12 - var14 * var1.apN) * var2;
      var1.x = var1.x + var1.apM * var2;
      var1.y = var1.y + var1.apN * var2;
   }

   private void g(double var1, double var3) {
      this.a(var1, var3, this.apF, this.apH, this.sj().sk());
      this.a(var1, var3, this.apG, this.apI, this.sj().sl());

      for (wy var6 : this.apJ) {
         this.a(var1, var3, var6);
      }

      RenderUtil.c(var1, var3, 13.2, ajd.d(Color.WHITE, 10));
   }

   private void a(double var1, double var3, wx var5, wz var6, Color var7) {
      if (var5.dj) {
         int var8 = var6.lY();
         if (var8 > 1) {
            for (int var9 = 0; var9 < var8; var9++) {
               double var10 = (double)var9 / (double)(var8 - 1);
               double var12 = 160.0 * var10 * var10;
               double var14 = 1.2 + 1.2 * var10;
               double var16 = var1 + var6.O(var9);
               double var18 = var3 + var6.P(var9);
               RenderUtil.c(var16, var18, var14, ajd.d(var7, (int)var12));
            }
         }

         double var38 = var5.x * var5.x + var5.y * var5.y + 9.0;
         double var11 = Math.sqrt(var38);
         double var13 = var38 * var11;
         double var15 = 240000.0 / var13;
         double var17 = -120000.0 / var13;
         double var19 = 0.5 * var15 * 0.12 * 0.12;
         double var21 = 0.5 * var17 * 0.12 * 0.12;
         double var23 = c(1.0 + var19, 1.0, 6.0);
         double var25 = c(1.0 + var21, 0.12, 1.0);
         double var27 = w((var11 - 13.2) / 6.0);
         int var29 = (int)(215.0 * var27);
         double var30 = Math.atan2(var5.y, var5.x);
         double var32 = var1 + var5.x;
         double var34 = var3 + var5.y;
         Color var36 = ajd.d(var7, var29);
         this.a(var32, var34, 4.4 * var23, 4.4 * var25, var30, var36);
         Color var37 = ajd.d(Color.WHITE, (int)(110.0 * var27));
         this.a(var32 - 0.7, var34 - 0.7, Math.max(1.0, 2.4200000000000004), Math.max(0.8, 1.2320000000000002), var30, var37);
      }
   }

   private void a(double var1, double var3, wy var5) {
      int var6 = var5.apV.lY();
      if (var6 > 1) {
         for (int var7 = 0; var7 < var6; var7++) {
            double var8 = (double)var7 / (double)(var6 - 1);
            double var10 = 110.0 * var8 * var8;
            double var12 = 0.8 + 0.9 * var8;
            RenderUtil.c(var1 + var5.apV.O(var7), var3 + var5.apV.P(var7), var12, ajd.d(var5.apU, (int)var10));
         }
      }

      double var32 = var5.x * var5.x + var5.y * var5.y + 9.0;
      double var9 = Math.sqrt(var32);
      double var11 = var32 * var9;
      double var13 = 240000.0 / var11;
      double var15 = -120000.0 / var11;
      double var17 = 0.5 * var13 * 0.12 * 0.12;
      double var19 = 0.5 * var15 * 0.12 * 0.12;
      double var21 = c(1.0 + var17, 1.0, 5.0);
      double var23 = c(1.0 + var19, 0.18, 1.0);
      double var25 = w(1.0 - var5.apS / var5.apT);
      double var27 = w((var9 - 13.2) / 5.0) * var25;
      int var29 = (int)(170.0 * var27);
      double var30 = Math.atan2(var5.y, var5.x);
      this.a(var1 + var5.x, var3 + var5.y, var5.apR * var21, var5.apR * var23, var30, ajd.d(var5.apU, var29));
   }

   private void b(double var1, double var3, double var5, double var7, double var9, double var11) {
      int var13 = (int)Math.ceil(var5 / 8.0);
      int var14 = (int)Math.ceil(var7 / 8.0);
      Color var15 = ajd.d(Color.BLACK, 18);
      Color var16 = ajd.d(Color.BLACK, 10);
      Color var17 = ajd.d(this.sj().sk(), 55);

      for (int var18 = 0; var18 < var14; var18++) {
         for (int var19 = 0; var19 < var13; var19++) {
            double var20 = var1 + (double)(var19 * 8);
            double var22 = var3 + (double)(var18 * 8);
            double var24 = var20 + 4.0;
            double var26 = var22 + 4.0;
            double var28 = var24 - var9;
            double var30 = var26 - var11;
            double var32 = var28 * var28 + var30 * var30 + 9.0;
            double var34 = 120000.0 / var32;
            if (this.apF.dj) {
               var34 += 4000.0 / (x(var24 - (var9 + this.apF.x)) + x(var26 - (var11 + this.apF.y)) + 25.0);
            }

            if (this.apG.dj) {
               var34 += 4000.0 / (x(var24 - (var9 + this.apG.x)) + x(var26 - (var11 + this.apG.y)) + 25.0);
            }

            for (wy var37 : this.apJ) {
               var34 += 1400.0 / (x(var24 - (var9 + var37.x)) + x(var26 - (var11 + var37.y)) + 20.0);
            }

            double var52 = w((var34 - 18.0) / 140.0);
            double var38 = 1.0 / Math.max(1.0, var32);
            double var40 = -120000.0 * var28 * var38 * var38;
            double var42 = -120000.0 * var30 * var38 * var38;
            double var46 = c(var40 * 8.0E-4, -1.6, 1.6);
            double var48 = c(var42 * 8.0E-4, -1.6, 1.6);
            Color var50 = (var19 + var18 & 1) == 0 ? var15 : var16;
            Color var51 = ajd.d(ajd.a(var17, var50, var52), (int)(30.0 + 110.0 * var52));
            RenderUtil.d(var20 + var46, var22 + var48, 7.0, 7.0, var51);
         }
      }
   }

   private void b(wx var1, double var2) {
      double var4 = Math.atan2(var1.y, var1.x);
      double var6 = Math.cos(var4);
      double var8 = Math.sin(var4);
      double var10 = -var8;
      double var12 = var6;
      double var17 = c(var2, 1.0, 4.5);

      for (int var19 = 0; var19 < 9; var19++) {
         double var20 = (double)var19 / 8.0 * 2.0 - 1.0;
         double var22 = var20 * 2.6 * var17;
         double var24 = ThreadLocalRandom.current().nextDouble(-0.8, 0.8);
         wy var26 = new wy();
         var26.x = var1.x + var6 * var22 + var10 * var24;
         var26.y = var1.y + var8 * var22 + var12 * var24;
         double var27 = ThreadLocalRandom.current().nextDouble(6.0, 18.0);
         double var29 = ThreadLocalRandom.current().nextDouble(-14.0, 14.0);
         var26.apM = var1.apM + -var6 * var27 + var10 * var29 * 0.25;
         var26.apN = var1.apN + -var8 * var27 + var12 * var29 * 0.25;
         var26.apR = ThreadLocalRandom.current().nextDouble(1.0, 1.8);
         var26.apT = 1.6 + ThreadLocalRandom.current().nextDouble(0.0, 1.0);
         var26.apS = 0.0;
         var26.apU = ajd.d(ajd.a(this.sj().sk(), this.sj().sl(), ThreadLocalRandom.current().nextDouble()), 255);
         var26.apV = new wz(54);
         this.apJ.add(var26);
      }
   }

   private void a(double var1, double var3, double var5, double var7, double var9, Color var11) {
      GlStateManager.KH();
      GlStateManager.E(var1, var3, 0.0);
      GlStateManager.d((float)Math.toDegrees(var9), 0.0F, 0.0F, 1.0F);
      RenderUtil.kw_if();
      ajd.d(var11);
      GL11.glBegin(6);
      GL11.glVertex2d(0.0, 0.0);

      for (int var13 = 0; var13 <= 36; var13++) {
         double var14 = (double)var13 / 36.0 * (Math.PI * 2);
         GL11.glVertex2d(Math.cos(var14) * var5, Math.sin(var14) * var7);
      }

      GL11.glEnd();
      RenderUtil.stop();
      GlStateManager.KI();
   }

   private void lW() {
      this.apF.apO = 1;
      this.apG.apO = 2;
      this.a(this.apF, this.apF.apO);
      this.a(this.apG, this.apG.apO);
      this.apH.clear();
      this.apI.clear();
      this.apJ.clear();
   }

   private void a(wx var1, int var2) {
      double var3 = var2 == 1 ? 52.0 : 44.0;
      double var5 = ThreadLocalRandom.current().nextDouble(0.0, Math.PI * 2);
      var1.x = Math.cos(var5) * var3;
      var1.y = Math.sin(var5) * var3;
      var1.apP = false;
      var1.dj = true;
      var1.apQ = 0.0;
      double var7 = Math.sqrt(120000.0 / var3);
      double var9 = -Math.sin(var5);
      double var11 = Math.cos(var5);
      double var13 = (var2 == 1 ? 1.0 : -1.0) * 0.06;
      var1.apM = var9 * var7 * (1.0 + var13);
      var1.apN = var11 * var7 * (1.0 + var13);
   }

   private double lX() {
      if (this.aps == null) {
         this.aps = this.e(InterfaceModule.class);
      }

      return this.aps != null ? this.aps.mp() : 4.0;
   }

   private static double w(double var0) {
      return var0 < 0.0 ? 0.0 : (var0 > 1.0 ? 1.0 : var0);
   }

   private static double c(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : (var0 > var4 ? var4 : var0);
   }

   private static double x(double var0) {
      return var0 * var0;
   }
}
