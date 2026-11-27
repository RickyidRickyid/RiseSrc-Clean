package net.minecraft.client.gui;

import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import hackclient.rise.RiseFontRenderer;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.c;

public class bi extends Gui {
   public static final Ordering<net.minecraft.client.network.o> bum = Ordering.from(new bj());
   private final net.minecraft.client.d bun;
   private final z buo;
   private net.minecraft.util.ba bup;
   private net.minecraft.util.ba buq;
   private long bur;
   private boolean bus;

   public bi(net.minecraft.client.d var1, z var2) {
      this.bun = var1;
      this.buo = var2;
   }

   public String a(net.minecraft.client.network.o var1) {
      String var2 = var1.yJ() != null ? var1.yJ().getFormattedText() : net.minecraft.scoreboard.h.a(var1.IU(), var1.IQ().getName());
      return hackclient.rise.bf.c(var2, var1.IQ().getName());
   }

   public void ae(boolean var1) {
      if (var1 && !this.bus) {
         this.bur = net.minecraft.client.d.BV();
      }

      this.bus = var1;
   }

   public void a(int var1, net.minecraft.scoreboard.i var2, net.minecraft.scoreboard.g var3) {
      net.minecraft.client.network.h var4 = this.bun.bki.bnB;
      List var5 = bum.sortedCopy(var4.IP());
      int var6 = 0;
      int var7 = 0;

      for (net.minecraft.client.network.o var9 : var5) {
         int var10 = this.bun.fontRendererObj.bQ(this.a(var9));
         var6 = Math.max(var6, var10);
         if (var3 != null && var3.akU() != c.dmP) {
            var10 = this.bun.fontRendererObj.bQ(" " + var2.b(var9.IQ().getName(), var3).akY());
            var7 = Math.max(var7, var10);
         }
      }

      var5 = var5.subList(0, Math.min(var5.size(), 80));
      int var34 = var5.size();
      int var35 = var34;

      int var37;
      for (var37 = 1; var35 > 20; var35 = (var34 + var37 - 1) / var37) {
         var37++;
      }

      boolean var11 = this.bun.BR() || this.bun.BG().dt().afP();
      int var12;
      if (var3 != null) {
         if (var3.akU() == c.dmP) {
            var12 = 90;
         } else {
            var12 = var7;
         }
      } else {
         var12 = 0;
      }

      int var13 = Math.min(var37 * ((var11 ? 9 : 0) + var6 + var12 + 13), var1 - 50) / var37;
      int var14 = var1 / 2 - (var13 * var37 + (var37 - 1) * 5) / 2;
      int var15 = 10;
      int var16 = var13 * var37 + (var37 - 1) * 5;
      List var17 = null;
      List var18 = null;
      if (this.buq != null) {
         var17 = this.bun.fontRendererObj.m(this.buq.getFormattedText(), var1 - 50);

         for (String var20 : var17) {
            var16 = Math.max(var16, this.bun.fontRendererObj.bQ(var20));
         }
      }

      if (this.bup != null) {
         var18 = this.bun.fontRendererObj.m(this.bup.getFormattedText(), var1 - 50);

         for (String var43 : var18) {
            var16 = Math.max(var16, this.bun.fontRendererObj.bQ(var43));
         }
      }

      if (var17 != null) {
         drawRect(var1 / 2 - var16 / 2 - 1, var15 - 1, var1 / 2 + var16 / 2 + 1, var15 + var17.size() * RiseFontRenderer.aLi, Integer.MIN_VALUE);

         for (String var44 : var17) {
            int var21 = this.bun.fontRendererObj.bQ(var44);
            this.bun.fontRendererObj.b(var44, (double)((float)(var1 / 2 - var21 / 2)), (double)((float)var15), -1);
            var15 += RiseFontRenderer.aLi;
         }

         var15++;
      }

      drawRect(var1 / 2 - var16 / 2 - 1, var15 - 1, var1 / 2 + var16 / 2 + 1, var15 + var35 * 9, Integer.MIN_VALUE);

      for (int var41 = 0; var41 < var34; var41++) {
         int var45 = var41 / var35;
         int var47 = var41 % var35;
         int var22 = var14 + var45 * var13 + var45 * 5;
         int var23 = var15 + var47 * 9;
         drawRect(var22, var23, var22 + var13, var23 + 8, 553648127);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.uf();
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         if (var41 < var5.size()) {
            net.minecraft.client.network.o var24 = (net.minecraft.client.network.o)var5.get(var41);
            Object var25 = this.a(var24);
            GameProfile var26 = var24.IQ();
            if (var11) {
               EntityPlayer var27 = this.bun.bkd.n(var26.getId());
               boolean var28 = var27 != null
                  && var27.c(net.minecraft.entity.player.f.cMG)
                  && (var26.getName().equals("Dinnerbone") || var26.getName().equals("Grumm"));
               this.bun.Cc().a(var24.DP());
               int var29 = 8 + (var28 ? 8 : 0);
               int var30 = 8 * (var28 ? -1 : 1);
               Gui.drawScaledCustomSizeModalRect((double)var22, (double)var23, 8.0F, (float)var29, 8.0F, (float)var30, 8.0, 8.0, 64.0F, 64.0F);
               if (var27 != null && var27.c(net.minecraft.entity.player.f.cMM)) {
                  int var31 = 8 + (var28 ? 8 : 0);
                  int var32 = 8 * (var28 ? -1 : 1);
                  Gui.drawScaledCustomSizeModalRect((double)var22, (double)var23, 40.0F, (float)var31, 8.0F, (float)var32, 8.0, 8.0, 64.0F, 64.0F);
               }

               var22 += 9;
            }

            if (var24.IR() == net.minecraft.world.ao.dHQ) {
               var25 = net.minecraft.util.an.dzw + var25;
               this.bun.fontRendererObj.b((String)var25, (double)((float)var22), (double)((float)var23 + 1.0F), -1862270977);
            } else {
               this.bun.fontRendererObj.b((String)var25, (double)((float)var22), (double)((float)var23 + 1.0F), -1);
            }

            if (var3 != null && var24.IR() != net.minecraft.world.ao.dHQ) {
               int var50 = var22 + var6 + 1;
               int var51 = var50 + var12;
               if (var51 - var50 > 5) {
                  this.a(var3, var23, var26.getName(), var50, var51, var24);
               }
            }

            this.a(var13, var22 - (var11 ? 9 : 0), var23, var24);
         }

         hackclient.rise.bf.aZ();
      }

      if (var18 != null) {
         var15 = var15 + var35 * 9 + 1;
         drawRect(var1 / 2 - var16 / 2 - 1, var15 - 1, var1 / 2 + var16 / 2 + 1, var15 + var18.size() * RiseFontRenderer.aLi, Integer.MIN_VALUE);

         for (String var46 : var18) {
            int var48 = this.bun.fontRendererObj.bQ(var46);
            this.bun.fontRendererObj.b(var46, (double)((float)(var1 / 2 - var48 / 2)), (double)((float)var15), -1);
            var15 += RiseFontRenderer.aLi;
         }
      }
   }

   protected void a(int var1, int var2, int var3, net.minecraft.client.network.o var4) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      this.bun.Cc().a(icons);
      boolean var5 = false;
      byte var6 = 0;
      if (var4.IS() < 0) {
         var6 = 5;
      } else if (var4.IS() < 150) {
         var6 = 0;
      } else if (var4.IS() < 300) {
         var6 = 1;
      } else if (var4.IS() < 600) {
         var6 = 2;
      } else if (var4.IS() < 1000) {
         var6 = 3;
      } else {
         var6 = 4;
      }

      zLevel += 100.0F;
      this.drawTexturedModalRect((float)(var2 + var1 - 11), var3, 0, 176 + var6 * 8, 10, 8);
      zLevel -= 100.0F;
   }

   private void a(net.minecraft.scoreboard.g var1, int var2, String var3, int var4, int var5, net.minecraft.client.network.o var6) {
      int var7 = var1.Tp().b(var3, var1).akY();
      if (var1.akU() == c.dmP) {
         this.bun.Cc().a(icons);
         if (this.bur == var6.Ja()) {
            if (var7 < var6.IW()) {
               var6.p(net.minecraft.client.d.BV());
               var6.q((long)(this.buo.Fl() + 20));
            } else if (var7 > var6.IW()) {
               var6.p(net.minecraft.client.d.BV());
               var6.q((long)(this.buo.Fl() + 10));
            }
         }

         if (net.minecraft.client.d.BV() - var6.IY() > 1000L || this.bur != var6.Ja()) {
            var6.cq(var7);
            var6.cr(var7);
            var6.p(net.minecraft.client.d.BV());
         }

         var6.r(this.bur);
         var6.cq(var7);
         int var8 = net.minecraft.util.bt.bM((float)Math.max(var7, var6.IX()) / 2.0F);
         int var9 = Math.max(net.minecraft.util.bt.bM((float)(var7 / 2)), Math.max(net.minecraft.util.bt.bM((float)(var6.IX() / 2)), 10));
         boolean var10 = var6.IZ() > (long)this.buo.Fl() && (var6.IZ() - (long)this.buo.Fl()) / 3L % 2L == 1L;
         if (var8 > 0) {
            float var11 = Math.min((float)(var5 - var4 - 4) / (float)var9, 9.0F);
            if (var11 > 3.0F) {
               for (int var12 = var8; var12 < var9; var12++) {
                  this.drawTexturedModalRect((float)var4 + (float)var12 * var11, (float)var2, var10 ? 25 : 16, 0, 9, 9);
               }

               for (int var16 = 0; var16 < var8; var16++) {
                  this.drawTexturedModalRect((float)var4 + (float)var16 * var11, (float)var2, var10 ? 25 : 16, 0, 9, 9);
                  if (var10) {
                     if (var16 * 2 + 1 < var6.IX()) {
                        this.drawTexturedModalRect((float)var4 + (float)var16 * var11, (float)var2, 70, 0, 9, 9);
                     }

                     if (var16 * 2 + 1 == var6.IX()) {
                        this.drawTexturedModalRect((float)var4 + (float)var16 * var11, (float)var2, 79, 0, 9, 9);
                     }
                  }

                  if (var16 * 2 + 1 < var7) {
                     this.drawTexturedModalRect((float)var4 + (float)var16 * var11, (float)var2, var16 >= 10 ? 160 : 52, 0, 9, 9);
                  }

                  if (var16 * 2 + 1 == var7) {
                     this.drawTexturedModalRect((float)var4 + (float)var16 * var11, (float)var2, var16 >= 10 ? 169 : 61, 0, 9, 9);
                  }
               }
            } else {
               float var17 = net.minecraft.util.bt.I((float)var7 / 20.0F, 0.0F, 1.0F);
               int var13 = (int)((1.0F - var17) * 255.0F) << 16 | (int)(var17 * 255.0F) << 8;
               String var14 = (float)var7 / 2.0F + "";
               if (var5 - this.bun.fontRendererObj.bQ(var14 + "hp") >= var4) {
                  var14 = var14 + "hp";
               }

               this.bun.fontRendererObj.b(var14, (double)((float)((var5 + var4) / 2 - this.bun.fontRendererObj.bQ(var14) / 2)), (double)((float)var2), var13);
            }
         }
      } else {
         String var15 = "" + net.minecraft.util.an.dzp + var7;
         this.bun.fontRendererObj.b(var15, (double)((float)(var5 - this.bun.fontRendererObj.bQ(var15))), (double)((float)var2), 16777215);
      }
   }

   public void d(net.minecraft.util.ba var1) {
      this.bup = var1;
   }

   public void e(net.minecraft.util.ba var1) {
      this.buq = var1;
   }

   public void Gk() {
      this.buq = null;
      this.bup = null;
   }
}
