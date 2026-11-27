package net.minecraft.client.gui;

import hackclient.rise.BossBarModule;
import hackclient.rise.Event_fw;
import hackclient.rise.RiseFontRenderer;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.b;
import net.minecraft.world.border.c;

public class z extends Gui {
   private static final ResourceLocation bqS = new ResourceLocation("textures/misc/vignette.png");
   private static final ResourceLocation bqT = new ResourceLocation("textures/gui/widgets.png");
   private static final ResourceLocation bqU = new ResourceLocation("textures/misc/pumpkinblur.png");
   public final Random bqV = new Random();
   private final net.minecraft.client.d bqW;
   private final RenderItem bqX;
   private float arb;
   public ar bqY;
   public int bqZ;
   private String bra = "";
   private int brb;
   private boolean brc;
   public float brd = 1.0F;
   private int bre;
   private ItemStack brf;
   private final ay brg;
   private final cp brh;
   public final bi bri;
   private int brj;
   private String aDm = "";
   private String brk = "";
   private int brl;
   private int brm;
   private int brn;
   private int bro = 0;
   private int brp = 0;
   public long brq = 0L;
   public long brr = 0L;
   public int brs;
   private static ScaledResolution ka = new ScaledResolution(net.minecraft.client.d.BL());

   public z(net.minecraft.client.d var1) {
      this.bqW = var1;
      this.bqX = var1.Cs();
      this.brg = new ay(var1);
      this.brh = new cp(var1);
      this.bqY = new ar(var1);
      this.bri = new bi(var1, this);
      this.Fg();
   }

   public void Fg() {
      this.brl = 10;
      this.brm = 70;
      this.brn = 20;
   }

   public void w(float var1) {
      if (ka.getScaledWidth() != this.bqW.bjX || ka.getScaledHeight() != this.bqW.bjY) {
         ka = new ScaledResolution(this.bqW);
      }

      int var2 = ka.getScaledWidth();
      int var3 = ka.getScaledHeight();
      GlStateManager.uk();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      this.bqW.Cc().a(Gui.icons);
      GlStateManager.uk();
      if (this.bqW.bjS.DL()) {
         this.brh.a(ka, var1);
      }

      GlStateManager.uf();
      GlStateManager.h(770, 771, 1, 0);
      this.bqW.bkU.fb("bossHealth");
      boolean var4 = true;

      try {
         BossBarModule var5 = hackclient.rise.a.a != null && hackclient.rise.a.a.g() != null ? hackclient.rise.a.a.g().c(BossBarModule.class) : null;
         if (var5 != null) {
            var4 = var5.isEnabled();
         }
      } catch (Throwable var9) {
      }

      if (var4) {
         this.Fi();
      }

      this.bqW.bkU.akh();
      if (this.bqW.bjS.Ib()) {
         this.g(ka);
      }

      GlStateManager.ul();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      int var10 = var2 / 2 - 91;
      if (this.bqW.aLB.ckp && !this.bqW.bjS.DL()) {
         this.e(ka);
      } else if (this.bqW.bki.DL()) {
         this.brh.k(ka);
      }

      if (this.bqW.aLB.bNq) {
         this.brg.i(ka);
      }

      if (this.brj > 0) {
         this.bqW.bkU.fb("titleAndSubtitle");
         float var6 = (float)this.brj - var1;
         int var7 = 255;
         if (this.brj > this.brn + this.brm) {
            float var8 = (float)(this.brl + this.brm + this.brn) - var6;
            var7 = (int)(var8 * 255.0F / (float)this.brl);
         }

         if (this.brj <= this.brn) {
            var7 = (int)(var6 * 255.0F / (float)this.brn);
         }

         var7 = net.minecraft.util.bt.F(var7, 0, 255);
         if (var7 > 8) {
            GlStateManager.KH();
            GlStateManager.j((float)(var2 / 2), (float)(var3 / 2), 0.0F);
            GlStateManager.uk();
            GlStateManager.h(770, 771, 1, 0);
            GlStateManager.KH();
            GlStateManager.i(4.0F, 4.0F, 4.0F);
            int var14 = var7 << 24 & 0xFF000000;
            this.Fm().b(this.aDm, (double)((float)(-this.Fm().bQ(this.aDm) / 2)), -10.0, 16777215 | var14, true);
            GlStateManager.KI();
            GlStateManager.KH();
            GlStateManager.i(2.0F, 2.0F, 2.0F);
            this.Fm().b(this.brk, (double)((float)(-this.Fm().bQ(this.brk) / 2)), 5.0, 16777215 | var14, true);
            GlStateManager.KI();
            GlStateManager.ul();
            GlStateManager.KI();
            if (this.bqW.bki.aUE <= 20) {
               this.a("", "", -1, -1, -1);
               this.Fg();
            }
         }

         this.bqW.bkU.akh();
      }

      GlStateManager.uk();
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.Kk();
      GlStateManager.KH();
      GlStateManager.j(0.0F, (float)(var3 - 48), 0.0F);
      this.bqW.bkU.fb("chat");
      this.bqW.bkU.akh();
      GlStateManager.KI();
      net.minecraft.scoreboard.i var11 = this.bqW.bkd.Tp();
      net.minecraft.scoreboard.g var13 = var11.gY(0);
      if (!this.bqW.aLB.ckX.RQ() || this.bqW.BR() && this.bqW.bki.bnB.IP().size() <= 1 && var13 == null) {
         this.bri.ae(false);
      } else {
         this.bri.ae(true);
         this.bri.a(var2, var11, var13);
      }
   }

   protected void a(ScaledResolution var1, float var2) {
      if (this.bqW.Co() instanceof EntityPlayer) {
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.bqW.Cc().a(bqT);
         EntityPlayer var3 = (EntityPlayer)this.bqW.Co();
         int var4 = var1.getScaledWidth() / 2;
         float var5 = zLevel;
         zLevel = -90.0F;
         this.drawTexturedModalRect((float)(var4 - 91), var1.getScaledHeight() - 22, 0, 0, 182, 22);
         this.drawTexturedModalRect(this.arb, var1.getScaledHeight() - 22 - 1, 0, 22, 24, 22);
         zLevel = var5;
         GlStateManager.KE();
         GlStateManager.uk();
         GlStateManager.h(770, 771, 1, 0);
         RenderHelper.LT();

         for (int var6 = 0; var6 < 9; var6++) {
            int var7 = var1.getScaledWidth() / 2 - 90 + var6 * 20 + 2;
            int var8 = var1.getScaledHeight() - 16 - 3;
            this.b(var6, var7, var8, var2, var3);
         }

         RenderHelper.LR();
         GlStateManager.KF();
         GlStateManager.ul();
      }
   }

   public void a(ScaledResolution var1, int var2) {
      this.bqW.bkU.fb("jumpBar");
      this.bqW.Cc().a(Gui.icons);
      float var3 = this.bqW.bki.Em();
      short var4 = 182;
      int var5 = (int)(var3 * 183.0F);
      int var6 = var1.getScaledHeight() - 32 + 3;
      this.drawTexturedModalRect((float)var2, var6, 0, 84, 182, 5);
      if (var5 > 0) {
         this.drawTexturedModalRect((float)var2, var6, 0, 89, var5, 5);
      }

      this.bqW.bkU.akh();
   }

   public void b(ScaledResolution var1, int var2) {
      this.bqW.bkU.fb("expBar");
      this.bqW.Cc().a(Gui.icons);
      int var3 = this.bqW.bki.acJ();
      if (var3 > 0) {
         short var4 = 182;
         int var5 = (int)(this.bqW.bki.cLM * 183.0F);
         int var6 = var1.getScaledHeight() - 32 + 3;
         this.drawTexturedModalRect((float)var2, var6, 0, 64, 182, 5);
         if (var5 > 0) {
            this.drawTexturedModalRect((float)var2, var6, 0, 69, var5, 5);
         }
      }

      this.bqW.bkU.akh();
      if (this.bqW.bki.cLK > 0) {
         this.bqW.bkU.fb("expLevel");
         int var8 = 8453920;
         if (net.minecraft.src.a.api()) {
            var8 = net.optifine.s.jb(var8);
         }

         String var9 = this.bqW.bki.cLK + "";
         int var10 = (var1.getScaledWidth() - this.Fm().bQ(var9)) / 2;
         int var7 = var1.getScaledHeight() - 31 - 4;
         this.Fm().a(var9, (double)(var10 + 1), (double)(var7 - 7), 0);
         this.Fm().a(var9, (double)(var10 - 1), (double)(var7 - 7), 0);
         this.Fm().a(var9, (double)var10, (double)(var7 + 1 - 7), 0);
         this.Fm().a(var9, (double)var10, (double)(var7 - 1 - 7), 0);
         this.Fm().a(var9, (double)var10, (double)(var7 - 7), var8);
         this.bqW.bkU.akh();
      }
   }

   public void e(ScaledResolution var1) {
      this.bqW.bkU.fb("selectedItemName");
      if (this.bre > 0 && this.brf != null) {
         Object var2 = this.brf.getDisplayName();
         if (this.brf.aeZ()) {
            var2 = net.minecraft.util.an.dzw + var2;
         }

         int var3 = (var1.getScaledWidth() - this.Fm().bQ((String)var2)) / 2;
         int var4 = var1.getScaledHeight() - 59;
         if (!this.bqW.bjS.Ib()) {
            var4 += 14;
         }

         int var5 = (int)((float)this.bre * 256.0F / 10.0F);
         if (var5 > 255) {
            var5 = 255;
         }

         if (var5 > 0) {
            GlStateManager.KH();
            GlStateManager.uk();
            GlStateManager.h(770, 771, 1, 0);
            this.Fm().b((String)var2, (double)((float)var3), (double)((float)var4), 16777215 + (var5 << 24));
            GlStateManager.ul();
            GlStateManager.KI();
         }
      }

      this.bqW.bkU.akh();
   }

   public void f(ScaledResolution var1) {
      this.bqW.bkU.fb("demo");
      String var2;
      if (this.bqW.bkd.getTotalWorldTime() >= 120500L) {
         var2 = I18n.b("demo.demoExpired");
      } else {
         var2 = I18n.b("demo.remainingTime", net.minecraft.util.ct.hU((int)(120500L - this.bqW.bkd.getTotalWorldTime())));
      }

      int var3 = this.Fm().bQ(var2);
      this.Fm().b(var2, (double)((float)(var1.getScaledWidth() - var3 - 10)), 5.0, 16777215);
      this.bqW.bkU.akh();
   }

   public boolean Fh() {
      if (this.bqW.aLB.bNq && !this.bqW.bki.acP() && !this.bqW.aLB.ckh) {
         return false;
      } else if (this.bqW.bjS.DL()) {
         if (this.bqW.bkk != null) {
            return true;
         } else if (this.bqW.bkA != null && this.bqW.bkA.dCK == net.minecraft.util.cf.dCO) {
            b var1 = this.bqW.bkA.dh();
            return this.bqW.bkd.K(var1) instanceof net.minecraft.inventory.ab;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   private void g(ScaledResolution var1) {
      if (this.bqW.Co() instanceof EntityPlayer) {
         EntityPlayer var2 = (EntityPlayer)this.bqW.Co();
         int var3 = net.minecraft.util.bt.bM(var2.getHealth());
         boolean var4 = this.brr > (long)this.bqZ && (this.brr - (long)this.bqZ) / 3L % 2L == 1L;
         if (this.brq == -50L) {
            this.bqW.bjS.d(null, null);
         }

         if (var3 < this.bro && var2.cvV > 0) {
            this.brq = net.minecraft.client.d.BV();
            this.brr = (long)(this.bqZ + 20);
         } else if (var3 > this.bro && var2.cvV > 0) {
            this.brq = net.minecraft.client.d.BV();
            this.brr = (long)(this.bqZ + 10);
         }

         if (net.minecraft.client.d.BV() - this.brq > 1000L) {
            this.bro = var3;
            this.brp = var3;
            this.brq = net.minecraft.client.d.BV();
         }

         this.bro = var3;
         int var5 = this.brp;
         this.bqV.setSeed((long)this.bqZ * 312871L);
         boolean var6 = false;
         net.minecraft.util.aw var7 = var2.acK();
         int var8 = var7.getFoodLevel();
         net.minecraft.entity.ai.attributes.e var9 = var2.a(net.minecraft.entity.aj.czF);
         int var10 = var1.getScaledWidth() / 2 - 91;
         int var11 = var1.getScaledWidth() / 2 + 91;
         int var12 = var1.getScaledHeight() - 39;
         float var13 = (float)var9.Yn();
         float var14 = var2.WU();
         int var15 = net.minecraft.util.bt.bM((var13 + var14) / 2.0F / 10.0F);
         int var16 = Math.max(10 - (var15 - 2), 3);
         int var17 = var12 - (var15 - 1) * var16 - 10;
         float var18 = var14;
         int var19 = var2.WC();
         int var20 = -1;
         if (var2.a(net.minecraft.potion.a.djV)) {
            var20 = this.bqZ % net.minecraft.util.bt.bM(var13 + 5.0F);
         }

         this.bqW.bkU.fb("armor");

         for (int var21 = 0; var21 < 10; var21++) {
            if (var19 > 0) {
               int var22 = var10 + var21 * 8;
               if (var21 * 2 + 1 < var19) {
                  this.drawTexturedModalRect((float)var22, var17, 34, 9, 9, 9);
               }

               if (var21 * 2 + 1 == var19) {
                  this.drawTexturedModalRect((float)var22, var17, 25, 9, 9, 9);
               }

               if (var21 * 2 + 1 > var19) {
                  this.drawTexturedModalRect((float)var22, var17, 16, 9, 9, 9);
               }
            }
         }

         this.bqW.bkU.fd("health");

         for (int var32 = net.minecraft.util.bt.bM((var13 + var14) / 2.0F) - 1; var32 >= 0; var32--) {
            byte var34 = 16;
            if (var2.a(net.minecraft.potion.a.dke)) {
               var34 += 36;
            } else if (var2.a(net.minecraft.potion.a.dkf)) {
               var34 += 72;
            }

            byte var23 = 0;
            if (var4) {
               var23 = 1;
            }

            int var24 = net.minecraft.util.bt.bM((float)(var32 + 1) / 10.0F) - 1;
            int var25 = var10 + var32 % 10 * 8;
            int var26 = var12 - var24 * var16;
            if (var3 <= 4) {
               var26 += this.bqV.nextInt(2);
            }

            if (var32 == var20) {
               var26 -= 2;
            }

            byte var27 = 0;
            if (var2.bes.awt().aAh()) {
               var27 = 5;
            }

            this.drawTexturedModalRect((float)var25, var26, 16 + var23 * 9, 9 * var27, 9, 9);
            if (var4) {
               if (var32 * 2 + 1 < var5) {
                  this.drawTexturedModalRect((float)var25, var26, var34 + 54, 9 * var27, 9, 9);
               }

               if (var32 * 2 + 1 == var5) {
                  this.drawTexturedModalRect((float)var25, var26, var34 + 63, 9 * var27, 9, 9);
               }
            }

            if (var18 <= 0.0F) {
               if (var32 * 2 + 1 < var3) {
                  this.drawTexturedModalRect((float)var25, var26, var34 + 36, 9 * var27, 9, 9);
               }

               if (var32 * 2 + 1 == var3) {
                  this.drawTexturedModalRect((float)var25, var26, var34 + 45, 9 * var27, 9, 9);
               }
            } else {
               if (var18 == var14 && var14 % 2.0F == 1.0F) {
                  this.drawTexturedModalRect((float)var25, var26, var34 + 153, 9 * var27, 9, 9);
               } else {
                  this.drawTexturedModalRect((float)var25, var26, var34 + 144, 9 * var27, 9, 9);
               }

               var18 -= 2.0F;
            }
         }

         Entity var33 = var2.cva;
         if (var33 == null) {
            this.bqW.bkU.fd("food");

            for (int var36 = 0; var36 < 10; var36++) {
               int var39 = var12;
               byte var42 = 16;
               byte var45 = 0;
               if (var2.a(net.minecraft.potion.a.dkc)) {
                  var42 += 36;
                  var45 = 13;
               }

               if (var2.acK().getSaturationLevel() <= 0.0F && this.bqZ % (var8 * 3 + 1) == 0) {
                  var39 = var12 + (this.bqV.nextInt(3) - 1);
               }

               int var48 = var11 - var36 * 8 - 9;
               this.drawTexturedModalRect((float)var48, var39, 16 + var45 * 9, 27, 9, 9);
               if (var36 * 2 + 1 < var8) {
                  this.drawTexturedModalRect((float)var48, var39, var42 + 36, 27, 9, 9);
               }

               if (var36 * 2 + 1 == var8) {
                  this.drawTexturedModalRect((float)var48, var39, var42 + 45, 27, 9, 9);
               }
            }

            hackclient.rise.a.a.e().d(new Event_fw(var1));
         } else if (var33 instanceof EntityLivingBase) {
            this.bqW.bkU.fd("mountHealth");
            EntityLivingBase var35 = (EntityLivingBase)var33;
            int var38 = (int)Math.ceil((double)var35.getHealth());
            float var41 = var35.getMaxHealth();
            int var44 = (int)(var41 + 0.5F) / 2;
            if (var44 > 30) {
               var44 = 30;
            }

            int var47 = var12;

            for (byte var49 = 0; var44 > 0; var49 += 20) {
               int var28 = Math.min(var44, 10);
               var44 -= var28;

               for (int var29 = 0; var29 < var28; var29++) {
                  byte var30 = 52;
                  int var31 = var11 - var29 * 8 - 9;
                  this.drawTexturedModalRect((float)var31, var47, 52, 9, 9, 9);
                  if (var29 * 2 + 1 + var49 < var38) {
                     this.drawTexturedModalRect((float)var31, var47, 88, 9, 9, 9);
                  }

                  if (var29 * 2 + 1 + var49 == var38) {
                     this.drawTexturedModalRect((float)var31, var47, 97, 9, 9, 9);
                  }
               }

               var47 -= 10;
            }
         }

         this.bqW.bkU.fd("air");
         if (var2.c(Material.bhT)) {
            int var37 = this.bqW.bki.UO();
            int var40 = net.minecraft.util.bt.aL((double)(var37 - 2) * 10.0 / 300.0);
            int var43 = net.minecraft.util.bt.aL((double)var37 * 10.0 / 300.0) - var40;

            for (int var46 = 0; var46 < var40 + var43; var46++) {
               if (var46 < var40) {
                  this.drawTexturedModalRect((float)(var11 - var46 * 8 - 9), var17, 16, 18, 9, 9);
               } else {
                  this.drawTexturedModalRect((float)(var11 - var46 * 8 - 9), var17, 25, 18, 9, 9);
               }
            }
         }

         this.bqW.bkU.akh();
      }
   }

   private void Fi() {
      if (net.minecraft.entity.boss.a.cEq != null && net.minecraft.entity.boss.a.cEp > 0) {
         net.minecraft.entity.boss.a.cEp--;
         ScaledResolution var1 = this.bqW.ka;
         int var2 = var1.getScaledWidth();
         short var3 = 182;
         int var4 = var2 / 2 - 91;
         int var5 = (int)(net.minecraft.entity.boss.a.cEo * 183.0F);
         byte var6 = 12;
         this.drawTexturedModalRect((float)var4, 12, 0, 74, 182, 5);
         this.drawTexturedModalRect((float)var4, 12, 0, 74, 182, 5);
         if (var5 > 0) {
            this.drawTexturedModalRect((float)var4, 12, 0, 79, var5, 5);
         }

         String var7 = net.minecraft.entity.boss.a.cEq;
         this.Fm().b(var7, (double)((float)(var2 / 2 - this.Fm().bQ(var7) / 2)), 2.0, 16777215);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         this.bqW.Cc().a(icons);
      }
   }

   private void h(ScaledResolution var1) {
      GlStateManager.Kp();
      GlStateManager.ao(false);
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.Kk();
      this.bqW.Cc().a(bqU);
      Tessellator var2 = Tessellator.LU();
      WorldRenderer var3 = var2.LV();
      var3.a(7, DefaultVertexFormats.cfe);
      var3.H(0.0, (double)var1.getScaledHeight(), -90.0).s(0.0, 1.0).Mj();
      var3.H((double)var1.getScaledWidth(), (double)var1.getScaledHeight(), -90.0).s(1.0, 1.0).Mj();
      var3.H((double)var1.getScaledWidth(), 0.0, -90.0).s(1.0, 0.0).Mj();
      var3.H(0.0, 0.0, -90.0).s(0.0, 0.0).Mj();
      var2.qu();
      GlStateManager.ao(true);
      GlStateManager.Kq();
      GlStateManager.uf();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void a(float var1, ScaledResolution var2) {
      if (!net.minecraft.src.a.aoL()) {
         GlStateManager.Kq();
         GlStateManager.h(770, 771, 1, 0);
      } else {
         var1 = 1.0F - var1;
         var1 = net.minecraft.util.bt.I(var1, 0.0F, 1.0F);
         c var3 = this.bqW.bkd.Th();
         float var4 = (float)var3.aE(this.bqW.bki);
         double var5 = Math.min(var3.ayg() * (double)var3.getWarningTime() * 1000.0, Math.abs(var3.getTargetSize() - var3.ayc()));
         double var7 = Math.max((double)var3.getWarningDistance(), var5);
         if ((double)var4 < var7) {
            var4 = 1.0F - (float)((double)var4 / var7);
         } else {
            var4 = 0.0F;
         }

         this.brd = (float)((double)this.brd + (double)(var1 - this.brd) * 0.01);
         GlStateManager.Kp();
         GlStateManager.ao(false);
         GlStateManager.h(0, 769, 1, 0);
         if (var4 > 0.0F) {
            GlStateManager.e(0.0F, var4, var4, 1.0F);
         } else {
            GlStateManager.e(this.brd, this.brd, this.brd, 1.0F);
         }

         this.bqW.Cc().a(bqS);
         Tessellator var9 = Tessellator.LU();
         WorldRenderer var10 = var9.LV();
         var10.a(7, DefaultVertexFormats.cfe);
         var10.H(0.0, (double)var2.getScaledHeight(), -90.0).s(0.0, 1.0).Mj();
         var10.H((double)var2.getScaledWidth(), (double)var2.getScaledHeight(), -90.0).s(1.0, 1.0).Mj();
         var10.H((double)var2.getScaledWidth(), 0.0, -90.0).s(1.0, 0.0).Mj();
         var10.H(0.0, 0.0, -90.0).s(0.0, 0.0).Mj();
         var9.qu();
         GlStateManager.ao(true);
         GlStateManager.Kq();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.h(770, 771, 1, 0);
      }
   }

   private void b(float var1, ScaledResolution var2) {
      if (var1 < 1.0F) {
         var1 *= var1;
         var1 *= var1;
         var1 = var1 * 0.8F + 0.2F;
      }

      GlStateManager.Kk();
      GlStateManager.Kp();
      GlStateManager.ao(false);
      GlStateManager.h(770, 771, 1, 0);
      GlStateManager.e(1.0F, 1.0F, 1.0F, var1);
      this.bqW.Cc().a(TextureMap.cdc);
      TextureAtlasSprite var3 = this.bqW.Cq().JK().A(Blocks.cQq.yz());
      float var4 = var3.OK();
      float var5 = var3.OM();
      float var6 = var3.OL();
      float var7 = var3.ON();
      Tessellator var8 = Tessellator.LU();
      WorldRenderer var9 = var8.LV();
      var9.a(7, DefaultVertexFormats.cfe);
      var9.H(0.0, (double)var2.getScaledHeight(), -90.0).s((double)var4, (double)var7).Mj();
      var9.H((double)var2.getScaledWidth(), (double)var2.getScaledHeight(), -90.0).s((double)var6, (double)var7).Mj();
      var9.H((double)var2.getScaledWidth(), 0.0, -90.0).s((double)var6, (double)var5).Mj();
      var9.H(0.0, 0.0, -90.0).s((double)var4, (double)var5).Mj();
      var8.qu();
      GlStateManager.ao(true);
      GlStateManager.Kq();
      GlStateManager.uf();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void b(int var1, int var2, int var3, float var4, EntityPlayer var5) {
      ItemStack var6 = var5.cLn.cMS[var1];
      if (var6 != null) {
         float var7 = (float)var6.das - var4;
         if (var7 > 0.0F) {
            GlStateManager.KH();
            float var8 = 1.0F + var7 / 5.0F;
            GlStateManager.j((float)(var2 + 8), (float)(var3 + 12), 0.0F);
            GlStateManager.i(1.0F / var8, (var8 + 1.0F) / 2.0F, 1.0F);
            GlStateManager.j((float)(-(var2 + 8)), (float)(-(var3 + 12)), 0.0F);
         }

         this.bqX.b(var6, (double)var2, (double)var3);
         if (var7 > 0.0F) {
            GlStateManager.KI();
         }

         this.bqX.a(this.bqW.fontRendererObj, var6, var2, var3);
      }
   }

   public void Fj() {
      if (this.brb > 0) {
         this.brb--;
      }

      if (this.brj > 0) {
         this.brj--;
         if (this.brj <= 0) {
            this.aDm = "";
            this.brk = "";
         }
      }

      this.bqZ++;
      if (this.bqW.bki != null) {
         ItemStack var1 = this.bqW.bki.cLn.cMS[this.bqW.bki.cLn.cMU];
         if (var1 == null) {
            this.bre = 0;
         } else if (this.brf != null && var1.bP() == this.brf.bP() && ItemStack.c(var1, this.brf) && (var1.aeP() || var1.yP() == this.brf.yP())) {
            if (this.bre > 0) {
               this.bre--;
            }
         } else {
            this.bre = 40;
         }

         this.brf = var1;
      }
   }

   public void cO(String var1) {
      this.g(I18n.b("record.nowPlaying", var1), true);
   }

   public void g(String var1, boolean var2) {
      this.bra = var1;
      this.brb = 60;
      this.brc = var2;
   }

   public void a(String var1, String var2, int var3, int var4, int var5) {
      if (var1 == null && var2 == null && var3 < 0 && var4 < 0 && var5 < 0) {
         this.aDm = "";
         this.brk = "";
         this.brj = 0;
      } else if (var1 != null) {
         this.aDm = var1;
         this.brj = this.brl + this.brm + this.brn;
      } else if (var2 != null) {
         this.brk = var2;
      } else {
         if (var3 >= 0) {
            this.brl = var3;
         }

         if (var4 >= 0) {
            this.brm = var4;
         }

         if (var5 >= 0) {
            this.brn = var5;
         }

         if (this.brj > 0) {
            this.brj = this.brl + this.brm + this.brn;
         }
      }
   }

   public void a(net.minecraft.util.ba var1, boolean var2) {
      this.g(var1.asc(), var2);
   }

   public ar Fk() {
      return this.bqY;
   }

   public int Fl() {
      return this.bqZ;
   }

   public RiseFontRenderer Fm() {
      return this.bqW.fontRendererObj;
   }

   public cp Fn() {
      return this.brh;
   }

   public bi Fo() {
      return this.bri;
   }

   public void Fp() {
      this.bri.Gk();
   }
}
