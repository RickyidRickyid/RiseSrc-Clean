package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3i;
import org.lwjgl.opengl.GL11;

public class aid extends ArrayList<aif> implements aeh {
   public static int aRh = 100;
   public aig aRi = new aig((int)aHu.bki.gW, (int)aHu.bki.gX, (int)aHu.bki.gY);
   public aig aRj;
   private final aie aRk = new aie(aRh, this.aRi);
   private final aie aRl = new aie(aRh, this.aRi);
   public aif aRm;
   public Vec3i aRn;
   public int aRo = Integer.MAX_VALUE;
   private final boolean aRp;

   public aid(aig var1, boolean var2) {
      this.aRj = var1;
      this.aRp = var2;
      this.aRn = new Vec3i(Math.abs(this.aRi.xf() - var1.xf()), Math.abs(this.aRi.xg() - var1.xg()), Math.abs(this.aRi.xj() - var1.xj()));
   }

   public aid(aig var1) {
      this.aRj = var1;
      this.aRp = false;
      this.aRn = new Vec3i(Math.abs(this.aRi.xf() - var1.xf()), Math.abs(this.aRi.xg() - var1.xg()), Math.abs(this.aRi.xj() - var1.xj()));
   }

   public void run() {
      ExecutorService var1 = Executors.newFixedThreadPool(1);
      var1.execute(() -> {
         rip.vantage.commons.util.time.a var1x = new rip.vantage.commons.util.time.a();

         while (this.aRm == null && !var1x.T(this.aRp ? 15000L : 50L)) {
            this.vH();
            if (this.size() == 0) {
               break;
            }

            if (this.aRp) {
               aja.k(200L);
            }
         }

         if (this.aRm == null) {
            ChatUtil.b("Failed to find path.");
         } else {
            ChatUtil.b("Took " + var1x.aLy() + " ms.");
         }
      });
   }

   private void vH() {
      try {
         if (this.isEmpty()) {
            aif var1 = new aif();
            var1.add(this.aRi);
            this.add(var1);
         } else {
            ArrayList<hackclient.rise.aif> var10 = new ArrayList<>();
            ArrayList var2 = new ArrayList();
            aih[] var3 = new aih[]{aih.aRu, aih.aRv};

            for (aif var5 : this) {
               byte var6 = 1;

               for (int var7 = -var6; var7 <= var6; var7 += var6 * 2) {
                  aif var8 = this.a(var5, var7, 0, 0);
                  if (var8 != null && aih.a(var8, this, var3)) {
                     var10.add(var8);
                  }
               }

               for (int var12 = -var6; var12 <= var6; var12 += var6 * 2) {
                  aif var14 = this.a(var5, 0, var12, 0);
                  if (var14 != null && aih.a(var14, this, var3)) {
                     var10.add(var14);
                  }
               }

               for (int var13 = -var6; var13 <= var6; var13 += var6 * 2) {
                  aif var15 = this.a(var5, 0, 0, var13);
                  if (var15 != null && aih.a(var15, this, var3)) {
                     var10.add(var15);
                  }
               }

               var2.add(var5);
            }

            this.removeAll(var2);
            this.addAll(var10);
            var10.forEach(var1x -> {
               if (var1x.get(var1x.size() - 1).equals(this.aRj)) {
                  this.aRm = var1x;
               }
            });
            this.sort(Comparator.comparingDouble(var1x -> (double)((int)var1x.get(var1x.size() - 1).j(this.aRj))));
            int var11 = (int)this.get(0).get(this.get(0).size() - 1).j(this.aRj);
            this.removeRange(Math.max(1, Math.min(25, this.size() - 1)), this.size());
            if (var11 < this.aRo) {
               this.aRo = var11;
            }
         }
      } catch (Exception var9) {
         ChatUtil.c("Exception in Console");
         var9.printStackTrace();
         this.clear();
      }
   }

   private aif a(aif var1, int var2, int var3, int var4) {
      aif var5 = new aif(var1);
      aig var6 = var5.get(var5.size() - 1);
      var6 = new aig(var6.D(var2, var3, var4));
      if (this.aRk.b(var6)) {
         return null;
      } else {
         var5.add(var6);
         this.aRk.a(var6);
         return var5;
      }
   }

   public void cj() {
      GlStateManager.KH();
      GlStateManager.Ki();
      GlStateManager.uk();
      GlStateManager.KA();
      GlStateManager.Km();
      GL11.glDepthMask(false);
      RenderUtil.e(ajd.d(this.sj().sk(), 100));
      double var1 = 0.6;

      for (aif var4 : new ArrayList<>(this)) {
         if (var4 != null) {
            for (aig var6 : var4) {
               RenderUtil.g(
                  new AxisAlignedBB(
                     (double)var6.xf() + (1.0 - var1),
                     (double)var6.xg() + (1.0 - var1),
                     (double)var6.xj() + (1.0 - var1),
                     (double)var6.xf() + var1,
                     (double)var6.xg() + var1,
                     (double)var6.xj() + var1
                  )
               );
            }
         }
      }

      GlStateManager.Kz();
      GlStateManager.Kl();
      GlStateManager.ul();
      GL11.glDepthMask(true);
      GlStateManager.Kj();
      GlStateManager.KI();
      GlStateManager.KJ();
      if (this.aRm != null) {
         aig var7 = null;

         for (aig var9 : this.aRm) {
            if (var7 != null) {
               RenderUtil.a(
                  (double)var7.xf() + 0.5,
                  (double)var7.xg() + 0.5,
                  (double)var7.xj() + 0.5,
                  (double)var9.xf() + 0.5,
                  (double)var9.xg() + 0.5,
                  (double)var9.xj() + 0.5,
                  Color.WHITE,
                  1.0F
               );
            }

            var7 = var9;
         }
      }
   }
}
