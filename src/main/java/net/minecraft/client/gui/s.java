package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import hackclient.rise.RiseFontRenderer;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.util.glu.Project;

public class s extends net.minecraft.client.gui.inventory.i {
   private static final ResourceLocation bqi = new ResourceLocation("textures/gui/container/enchanting_table.png");
   private static final ResourceLocation bqj = new ResourceLocation("textures/entity/enchanting_table_book.png");
   private static final net.minecraft.client.model.i bqk = new net.minecraft.client.model.i();
   private final net.minecraft.entity.player.g bql;
   private final Random bqm = new Random();
   private final net.minecraft.inventory.j bqn;
   public int bqo;
   public float bqp;
   public float bqq;
   public float bqr;
   public float bqs;
   public float bqt;
   public float bqu;
   ItemStack bqv;
   private final net.minecraft.world.p bqw;

   public s(net.minecraft.entity.player.g var1, World var2, net.minecraft.world.p var3) {
      super(new net.minecraft.inventory.j(var1, var2));
      this.bql = var1;
      this.bqn = (net.minecraft.inventory.j)this.bzG;
      this.bqw = var3;
   }

   @Override
   protected void u(int var1, int var2) {
      this.fontRendererObj.a(this.bqw.yJ().asc(), 12.0, 5.0, 4210752);
      this.fontRendererObj.a(this.bql.yJ().asc(), 8.0, (double)(this.bzF - 96 + 2), 4210752);
   }

   @Override
   public void updateScreen() {
      super.updateScreen();
      this.Fd();
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;

      for (int var6 = 0; var6 < 3; var6++) {
         int var7 = var1 - (var4 + 60);
         int var8 = var2 - (var5 + 14 + 19 * var6);
         if (var7 >= 0 && var8 >= 0 && var7 < 108 && var8 < 19 && this.bqn.c(aHu.bki, var6)) {
            aHu.bjS.K(this.bqn.cWb, var6);
         }
      }
   }

   @Override
   protected void b(float var1, int var2, int var3) {
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      aHu.Cc().a(bqi);
      int var4 = (this.width - this.bzE) / 2;
      int var5 = (this.height - this.bzF) / 2;
      this.drawTexturedModalRect((float)var4, var5, 0, 0, this.bzE, this.bzF);
      GlStateManager.KH();
      GlStateManager.cR(5889);
      GlStateManager.KH();
      GlStateManager.KG();
      ScaledResolution var6 = new ScaledResolution(aHu);
      GlStateManager.i(
         (var6.getScaledWidth() - 320) / 2 * var6.getScaleFactor(),
         (var6.getScaledHeight() - 240) / 2 * var6.getScaleFactor(),
         320 * var6.getScaleFactor(),
         240 * var6.getScaleFactor()
      );
      GlStateManager.j(-0.34F, 0.23F, 0.0F);
      Project.gluPerspective(90.0F, 1.3333334F, 9.0F, 80.0F);
      float var7 = 1.0F;
      GlStateManager.cR(5888);
      GlStateManager.KG();
      RenderHelper.LS();
      GlStateManager.j(0.0F, 3.3F, -16.0F);
      GlStateManager.i(1.0F, 1.0F, 1.0F);
      float var8 = 5.0F;
      GlStateManager.i(5.0F, 5.0F, 5.0F);
      GlStateManager.d(180.0F, 0.0F, 0.0F, 1.0F);
      aHu.Cc().a(bqj);
      GlStateManager.d(20.0F, 1.0F, 0.0F, 0.0F);
      float var9 = this.bqu + (this.bqt - this.bqu) * var1;
      GlStateManager.j((1.0F - var9) * 0.2F, (1.0F - var9) * 0.1F, (1.0F - var9) * 0.25F);
      GlStateManager.d(-(1.0F - var9) * 90.0F - 90.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.d(180.0F, 1.0F, 0.0F, 0.0F);
      float var10 = this.bqq + (this.bqp - this.bqq) * var1 + 0.25F;
      float var11 = this.bqq + (this.bqp - this.bqq) * var1 + 0.75F;
      var10 = (var10 - (float)net.minecraft.util.bt.aH((double)var10)) * 1.6F - 0.3F;
      var11 = (var11 - (float)net.minecraft.util.bt.aH((double)var11)) * 1.6F - 0.3F;
      if (var10 < 0.0F) {
         var10 = 0.0F;
      }

      if (var11 < 0.0F) {
         var11 = 0.0F;
      }

      if (var10 > 1.0F) {
         var10 = 1.0F;
      }

      if (var11 > 1.0F) {
         var11 = 1.0F;
      }

      GlStateManager.KE();
      bqk.a(null, 0.0F, var10, var11, var9, 0.0F, 0.0625F);
      GlStateManager.KF();
      RenderHelper.LR();
      GlStateManager.cR(5889);
      GlStateManager.i(0, 0, aHu.bjX, aHu.bjY);
      GlStateManager.KI();
      GlStateManager.cR(5888);
      GlStateManager.KI();
      RenderHelper.LR();
      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      net.minecraft.util.ae.atd().y((long)this.bqn.cLN);
      int var12 = this.bqn.adS();

      for (int var13 = 0; var13 < 3; var13++) {
         int var14 = var4 + 60;
         int var15 = var14 + 20;
         byte var16 = 86;
         String var17 = net.minecraft.util.ae.atd().ate();
         zLevel = 0.0F;
         aHu.Cc().a(bqi);
         int var18 = this.bqn.cWv[var13];
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         if (var18 == 0) {
            this.drawTexturedModalRect((float)var14, var5 + 14 + 19 * var13, 0, 185, 108, 19);
         } else {
            String var19 = var18 + "";
            RiseFontRenderer var20 = aHu.bko;
            int var21 = 6839882;
            if ((var12 < var13 + 1 || aHu.bki.cLK < var18) && !aHu.bki.cLJ.cNc) {
               this.drawTexturedModalRect((float)var14, var5 + 14 + 19 * var13, 0, 185, 108, 19);
               this.drawTexturedModalRect((float)(var14 + 1), var5 + 15 + 19 * var13, 16 * var13, 239, 16, 16);
               var20.a(var17, var15, var5 + 16 + 19 * var13, 86, (var21 & 16711422) >> 1);
               var21 = 4226832;
            } else {
               int var22 = var2 - (var4 + 60);
               int var23 = var3 - (var5 + 14 + 19 * var13);
               if (var22 >= 0 && var23 >= 0 && var22 < 108 && var23 < 19) {
                  this.drawTexturedModalRect((float)var14, var5 + 14 + 19 * var13, 0, 204, 108, 19);
                  var21 = 16777088;
               } else {
                  this.drawTexturedModalRect((float)var14, var5 + 14 + 19 * var13, 0, 166, 108, 19);
               }

               this.drawTexturedModalRect((float)(var14 + 1), var5 + 15 + 19 * var13, 16 * var13, 223, 16, 16);
               var20.a(var17, var15, var5 + 16 + 19 * var13, 86, var21);
               var21 = 8453920;
            }

            var20 = aHu.fontRendererObj;
            var20.b(var19, (double)((float)(var15 + 86 - var20.bQ(var19))), (double)((float)(var5 + 16 + 19 * var13 + 7)), var21);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      super.drawScreen(var1, var2, var3);
      boolean var4 = aHu.bki.cLJ.cNc;
      int var5 = this.bqn.adS();

      for (int var6 = 0; var6 < 3; var6++) {
         int var7 = this.bqn.cWv[var6];
         int var8 = this.bqn.cWw[var6];
         int var9 = var6 + 1;
         if (this.c(60, 14 + 19 * var6, 108, 17, var1, var2) && var7 > 0 && var8 >= 0) {
            ArrayList var10 = Lists.newArrayList();
            if (net.minecraft.enchantment.a.eh(var8 & 0xFF) != null) {
               String var11 = net.minecraft.enchantment.a.eh(var8 & 0xFF).ek((var8 & 0xFF00) >> 8);
               var10.add(net.minecraft.util.an.dzq.toString() + net.minecraft.util.an.dzw + I18n.b("container.enchant.clue", var11));
            }

            if (!var4) {
               var10.add("");
               if (aHu.bki.cLK < var7) {
                  var10.add(net.minecraft.util.an.dzn + "Level Requirement: " + this.bqn.cWv[var6]);
               } else {
                  String var12 = "";
                  if (var9 == 1) {
                     var12 = I18n.b("container.enchant.lapis.one");
                  } else {
                     var12 = I18n.b("container.enchant.lapis.many", var9);
                  }

                  if (var5 >= var9) {
                     var10.add(net.minecraft.util.an.dzi + var12);
                  } else {
                     var10.add(net.minecraft.util.an.dzn + var12);
                  }

                  if (var9 == 1) {
                     var12 = I18n.b("container.enchant.level.one");
                  } else {
                     var12 = I18n.b("container.enchant.level.many", var9);
                  }

                  var10.add(net.minecraft.util.an.dzi + var12);
               }
            }

            this.drawHoveringText(var10, var1, var2);
            break;
         }
      }
   }

   public void Fd() {
      ItemStack var1 = this.bzG.fM(0).lN();
      if (!ItemStack.d(var1, this.bqv)) {
         this.bqv = var1;

         do {
            this.bqr = this.bqr + (float)(this.bqm.nextInt(4) - this.bqm.nextInt(4));
         } while (!(this.bqp > this.bqr + 1.0F) && !(this.bqp < this.bqr - 1.0F));
      }

      this.bqo++;
      this.bqq = this.bqp;
      this.bqu = this.bqt;
      boolean var2 = false;

      for (int var3 = 0; var3 < 3; var3++) {
         if (this.bqn.cWv[var3] != 0) {
            var2 = true;
            break;
         }
      }

      if (var2) {
         this.bqt += 0.2F;
      } else {
         this.bqt -= 0.2F;
      }

      this.bqt = net.minecraft.util.bt.I(this.bqt, 0.0F, 1.0F);
      float var5 = (this.bqr - this.bqp) * 0.4F;
      float var4 = 0.2F;
      var5 = net.minecraft.util.bt.I(var5, -0.2F, 0.2F);
      this.bqs = this.bqs + (var5 - this.bqs) * 0.9F;
      this.bqp = this.bqp + this.bqs;
   }
}
