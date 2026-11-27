package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import hackclient.rise.UnlimitedChatModule;
import hackclient.rise.gj;
import java.util.Iterator;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.c;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ar extends Gui {
   private static final Logger btt = LogManager.getLogger();
   protected final net.minecraft.client.d btu;
   private final List<String> btv = Lists.newArrayList();
   public final List<a> btw = Lists.newArrayList();
   public final List<a> btx = Lists.newArrayList();
   public int bty;
   public boolean btz;

   public ar(net.minecraft.client.d var1) {
      this.btu = var1;
   }

   public void bD(int var1) {
      if (this.btu.aLB.cjX != c.cLZ) {
         int var2 = this.ny();
         boolean var3 = false;
         int var4 = 0;
         int var5 = this.btx.size();
         float var6 = this.btu.aLB.ckb * 0.9F + 0.1F;
         if (var5 > 0) {
            if (this.FH()) {
               var3 = true;
            }

            float var7 = this.FK();
            int var8 = net.minecraft.util.bt.bM((float)this.FI() / var7);
            GlStateManager.KH();
            GlStateManager.j(2.0F, 20.0F, 0.0F);
            GlStateManager.i(var7, var7, 1.0F);

            for (int var9 = 0; var9 + this.bty < this.btx.size() && var9 < var2; var9++) {
               a var10 = this.btx.get(var9 + this.bty);
               if (var10 != null) {
                  int var11 = var1 - var10.Ez();
                  if (var11 < 200 || var3) {
                     double var12 = (double)var11 / 200.0;
                     var12 = 1.0 - var12;
                     var12 *= 10.0;
                     var12 = net.minecraft.util.bt.aj(var12, 0.0, 1.0);
                     var12 *= var12;
                     int var14 = (int)(255.0 * var12);
                     if (var3) {
                        var14 = 255;
                     }

                     var14 = (int)((float)var14 * var6);
                     var4++;
                     if (var14 > 3) {
                        int var15 = -var9 * 9;
                        drawRect(0, var15 - 9, var8 + 4, var15, 2130706432);
                     }
                  }
               }
            }

            if (var3) {
               int var16 = RiseFontRenderer.aLi;
               GlStateManager.j(-3.0F, 0.0F, 0.0F);
               int var17 = var5 * var16 + var5;
               int var18 = var4 * var16 + var4;
               int var23 = this.bty * var18 / var5;
               int var13 = var18 * var18 / var17;
               if (var17 != var18) {
                  int var25 = this.btz ? 13382451 : 3355562;
                  drawRect(0, -var23, 2, -var23 - var13, var25);
                  drawRect(2, -var23, 1, -var23 - var13, 13421772);
               }
            }

            GlStateManager.KI();
         }
      }
   }

   public void bE(int var1) {
      if (this.btu.aLB.cjX != c.cLZ) {
         int var2 = this.ny();
         boolean var3 = false;
         int var4 = this.btx.size();
         float var5 = this.btu.aLB.ckb * 0.9F + 0.1F;
         if (var4 > 0) {
            if (this.FH()) {
               var3 = true;
            }

            float var6 = this.FK();
            GlStateManager.KH();
            GlStateManager.j(2.0F, 20.0F, 0.0F);
            GlStateManager.i(var6, var6, 1.0F);

            for (int var7 = 0; var7 + this.bty < this.btx.size() && var7 < var2; var7++) {
               a var8 = this.btx.get(var7 + this.bty);
               if (var8 != null) {
                  int var9 = var1 - var8.Ez();
                  if (var9 < 200 || var3) {
                     double var10 = (double)var9 / 200.0;
                     var10 = 1.0 - var10;
                     var10 *= 10.0;
                     var10 = net.minecraft.util.bt.aj(var10, 0.0, 1.0);
                     var10 *= var10;
                     int var12 = (int)(255.0 * var10);
                     if (var3) {
                        var12 = 255;
                     }

                     var12 = (int)((float)var12 * var5);
                     if (var12 > 4) {
                        int var13 = -var7 * 9;
                        String var14 = var8.Ey().getFormattedText();
                        GlStateManager.uk();
                        this.btu.fontRendererObj.b(var14, 0.0, (double)((float)(var13 - 7)), 16777215);
                        GlStateManager.Kk();
                     }
                  }
               }
            }

            GlStateManager.KI();
         }
      }
   }

   public void FD() {
      this.btx.clear();
      this.btw.clear();
      this.btv.clear();
   }

   public void c(net.minecraft.util.ba var1) {
      this.a(var1, 0);
   }

   public void a(net.minecraft.util.ba var1, int var2) {
      this.a(var1, var2, this.btu.bky.Fl(), false);
      btt.info("[CHAT] " + var1.asc());
   }

   public void a(net.minecraft.util.ba var1, int var2, int var3, boolean var4) {
      if (var2 != 0) {
         this.bF(var2);
      }

      int var5 = net.minecraft.util.bt.bL((float)this.FI() / this.FK());
      List var6 = cr.a(var1, var5, this.btu.fontRendererObj, false, false);
      boolean var7 = this.FH();

      for (net.minecraft.util.ba var9 : var6) {
         if (var7 && this.bty > 0) {
            this.btz = true;
            this.scroll(1);
         }

         this.btx.add(0, new a(var3, var9, var2));
      }

      gj var10 = hackclient.rise.a.a.g().c(UnlimitedChatModule.class);
      int var11 = var10 != null && var10.isEnabled() ? 10000 : 200;

      while (this.btx.size() > var11) {
         this.btx.remove(this.btx.size() - 1);
      }

      if (!var4) {
         this.btw.add(0, new a(var3, var1, var2));

         while (this.btw.size() > var11) {
            this.btw.remove(this.btw.size() - 1);
         }
      }
   }

   public void FE() {
      this.btx.clear();
      this.FG();

      for (int var1 = this.btw.size() - 1; var1 >= 0; var1--) {
         a var2 = this.btw.get(var1);
         this.a(var2.Ey(), var2.EA(), var2.Ez(), true);
      }
   }

   public List<String> FF() {
      return this.btv;
   }

   public void cR(String var1) {
      if (this.btv.isEmpty() || !this.btv.get(this.btv.size() - 1).equals(var1)) {
         this.btv.add(var1);
      }
   }

   public void FG() {
      this.bty = 0;
      this.btz = false;
   }

   public void scroll(int var1) {
      this.bty += var1;
      int var2 = this.btx.size();
      if (this.bty > var2 - this.ny()) {
         this.bty = var2 - this.ny();
      }

      if (this.bty <= 0) {
         this.bty = 0;
         this.btz = false;
      }
   }

   public net.minecraft.util.ba y(int var1, int var2) {
      if (!this.FH()) {
         return null;
      } else {
         ScaledResolution var3 = new ScaledResolution(this.btu);
         int var4 = var3.getScaleFactor();
         float var5 = this.FK();
         int var6 = var1 / var4 - 3;
         int var7 = var2 / var4 - 27;
         var6 = net.minecraft.util.bt.bL((float)var6 / var5);
         var7 = net.minecraft.util.bt.bL((float)var7 / var5);
         if (var6 >= 0 && var7 >= 0) {
            int var8 = Math.min(this.ny(), this.btx.size());
            if (var6 <= net.minecraft.util.bt.bL((float)this.FI() / this.FK()) && var7 < RiseFontRenderer.aLi * var8 + var8) {
               int var9 = var7 / RiseFontRenderer.aLi + this.bty;
               if (var9 >= 0 && var9 < this.btx.size()) {
                  a var10 = this.btx.get(var9);
                  int var11 = 0;

                  for (net.minecraft.util.ba var13 : var10.Ey()) {
                     if (var13 instanceof net.minecraft.util.s) {
                        var11 += this.btu.fontRendererObj.bQ(cr.h(((net.minecraft.util.s)var13).asd(), false));
                        if (var11 > var6) {
                           return var13;
                        }
                     }
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      }
   }

   public boolean FH() {
      return this.btu.bkp instanceof f;
   }

   public void bF(int var1) {
      Iterator var2 = this.btx.iterator();

      while (var2.hasNext()) {
         a var3 = (a)var2.next();
         if (var3.EA() == var1) {
            var2.remove();
         }
      }

      var2 = this.btw.iterator();

      while (var2.hasNext()) {
         a var5 = (a)var2.next();
         if (var5.EA() == var1) {
            var2.remove();
            break;
         }
      }
   }

   public int FI() {
      return T(this.btu.aLB.ckr);
   }

   public int FJ() {
      return U(this.FH() ? this.btu.aLB.ckt : this.btu.aLB.cks);
   }

   public float FK() {
      return this.btu.aLB.ckq;
   }

   public static int T(float var0) {
      short var1 = 320;
      byte var2 = 40;
      return net.minecraft.util.bt.bL(var0 * 280.0F + 40.0F);
   }

   public static int U(float var0) {
      short var1 = 180;
      byte var2 = 20;
      return net.minecraft.util.bt.bL(var0 * 160.0F + 20.0F);
   }

   public int ny() {
      return this.FJ() / 9;
   }

   @Generated
   public List<a> FL() {
      return this.btw;
   }
}
