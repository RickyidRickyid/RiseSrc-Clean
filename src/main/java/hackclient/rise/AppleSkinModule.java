package hackclient.rise;

import java.util.Random;
import java.util.Vector;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;

@gm(
   aliases = {"module.render.appleskin.name"},
   description = "module.render.appleskin.description",
   category = Category.RENDER
)
public class AppleSkinModule extends gj {
   private final NumberValue aoe = new NumberValue("Max Flash Alpha", this, 0.65, 0, 1, 0.05);
   public final Vector<wq> aof = new Vector<>();
   private final Random aog = new Random();
   private float aoh;
   private float aoi;
   private byte aoj = 1;
   @EventLink
   public final dk<Event_fw> aok = var1 -> {
      ScaledResolution var2 = var1.dz();
      net.minecraft.util.aw var3 = aHu.bki.acK();
      int var4 = var2.getScaledWidth() / 2 + 91;
      int var5 = var2.getScaledHeight() - 39;
      this.b(var4, 0, aHu.bky.bqZ);
      this.a(0.0F, var3.getSaturationLevel(), 0, var3.getFoodLevel(), var4, var5, 1.0F);
      ItemStack var6 = aHu.bki.VW();
      boolean var7 = var6 != null && var6.bP() instanceof net.minecraft.item.bg;
      if (!var7) {
         this.lx();
      } else {
         ym var8 = yl.t(var6);
         int var9 = var8.atF;
         float var10 = var8.mY();
         int var11 = var3.getFoodLevel() + var9;
         float var12 = var3.getSaturationLevel() + var10;
         float var13 = var12 > (float)var11 ? (float)var11 - var3.getSaturationLevel() : var10;
         this.a(var9, var3.getFoodLevel(), var4, var5, this.aoi, yl.u(var6));
         this.a(var13, var3.getSaturationLevel(), var9, var3.getFoodLevel(), var4, var5, this.aoi);
      }
   };
   @EventLink
   public final dk<Event_ff> aol = var1 -> {
      this.aoh = this.aoh + (float)this.aoj * 0.125F;
      if (this.aoh >= 1.5F) {
         this.aoj = -1;
      } else if (this.aoh <= -0.5F) {
         this.aoj = 1;
      }

      this.aoi = Math.max(0.0F, Math.min(1.0F, this.aoh)) * Math.min(1.0F, this.aoe.xq().floatValue());
   };

   private void b(int var1, int var2, int var3) {
      this.aog.setSeed((long)var3 * 312871L);
      net.minecraft.util.aw var5 = aHu.bki.acK();
      float var6 = var5.getSaturationLevel();
      int var7 = var5.getFoodLevel();
      boolean var8 = var6 <= 0.0F && aHu.bky.bqZ % (var7 * 3 + 1) == 0;
      if (this.aof.size() != 10) {
         this.aof.setSize(10);
      }

      for (int var9 = 0; var9 < 10; var9++) {
         int var10 = var1 - var9 * 8 - 9;
         int var11 = var2;
         if (var8) {
            var11 = var2 + (this.aog.nextInt(3) - 1);
         }

         wq var12 = this.aof.get(var9);
         if (var12 == null) {
            var12 = new wq();
            this.aof.set(var9, var12);
         }

         var12.aom = var10 - var1;
         var12.aon = var11;
      }
   }

   private void a(float var1, float var2, int var3, int var4, int var5, int var6, float var7) {
      if (!(var2 + var1 < 0.0F)) {
         GlStateManager.uk();
         GlStateManager.e(1.0F, 1.0F, 1.0F, var7);
         GlStateManager.R(770, 771);
         float var8 = Math.max(0.0F, Math.min(20.0F, var2 + var1));
         int var9 = Math.max(0, Math.min(20, var4 + var3));
         int var10 = 0;
         int var11 = (int)Math.ceil((double)(var8 / 2.0F));
         if (var1 != 0.0F) {
            var10 = (int)Math.max(var2 / 2.0F, 0.0F);
         }

         for (int var14 = var10; var14 < var11; var14++) {
            wq var15 = this.aof.get(var14);
            if (var15 != null) {
               int var16 = var5 + var15.aom;
               int var17 = var6 + var15.aon;
               byte var19 = 52;
               byte var20 = 25;

               for (net.minecraft.potion.d var22 : aHu.bki.Wx()) {
                  if (var22.ajQ() == net.minecraft.potion.a.dkc.getId()) {
                     var19 += 36;
                     break;
                  }
               }

               int var23 = var16;
               byte var24 = 9;
               if (var14 * 2 + 1 == (int)var8) {
                  var23 = var16 + 4;
                  var20 += 4;
                  var24 -= 4;
               }

               if (var14 * 2 + 1 == var9) {
                  var19 += 9;
               }

               GlStateManager.e(0.75F, 0.65F, 0.0F, var7);
               aHu.bky.drawTexturedModalRect((float)var23, var17, var20, 27, var24, 9);
               if (!(var8 > (float)var9)) {
                  GlStateManager.e(1.0F, 1.0F, 1.0F, var7);
                  aHu.bky.drawTexturedModalRect((float)var16, var17, var19, 27, 9, 9);
               }
            }
         }

         GlStateManager.ul();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void a(int var1, int var2, int var3, int var4, float var5, boolean var6) {
      if (var1 > 0) {
         GlStateManager.uk();
         GlStateManager.e(1.0F, 1.0F, 1.0F, var5);
         GlStateManager.R(770, 771);
         int var7 = Math.max(0, Math.min(20, var2 + var1));
         int var8 = Math.max(0, var2 / 2);
         int var9 = (int)Math.ceil((double)((float)var7 / 2.0F));

         for (int var12 = var8; var12 < var9; var12++) {
            wq var13 = this.aof.get(var12);
            if (var13 != null) {
               int var14 = var3 + var13.aom;
               int var15 = var4 + var13.aon;
               byte var17 = 52;
               byte var18 = 25;
               if (var6) {
                  var17 += 36;
                  var18 += 108;
               }

               if (var12 * 2 + 1 == var7) {
                  var17 += 9;
               }

               GlStateManager.e(1.0F, 1.0F, 1.0F, var5 * 0.25F);
               aHu.bky.drawTexturedModalRect((float)var14, var15, var18, 27, 9, 9);
               GlStateManager.e(1.0F, 1.0F, 1.0F, var5);
               aHu.bky.drawTexturedModalRect((float)var14, var15, var17, 27, 9, 9);
            }
         }

         GlStateManager.ul();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void lx() {
      this.aoh = 0.0F;
      this.aoi = 0.0F;
      this.aoj = 1;
   }
}
