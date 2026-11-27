package net.minecraft.client.renderer.tileentity;

import java.util.Calendar;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.client.model.k;
import net.minecraft.client.model.x;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.m;
import net.minecraft.util.ResourceLocation;

public class TileEntityChestRenderer extends TileEntitySpecialRenderer<m> {
   private static final ResourceLocation cdU = new ResourceLocation("textures/entity/chest/trapped_double.png");
   private static final ResourceLocation cdV = new ResourceLocation("textures/entity/chest/christmas_double.png");
   private static final ResourceLocation cdW = new ResourceLocation("textures/entity/chest/normal_double.png");
   private static final ResourceLocation cdX = new ResourceLocation("textures/entity/chest/trapped.png");
   private static final ResourceLocation cdY = new ResourceLocation("textures/entity/chest/christmas.png");
   private static final ResourceLocation cdZ = new ResourceLocation("textures/entity/chest/normal.png");
   private final k cea = new k();
   private final k ceb = new x();
   private boolean cec;

   public TileEntityChestRenderer() {
      Calendar var1 = Calendar.getInstance();
      if (var1.get(2) + 1 == 12 && var1.get(5) >= 24 && var1.get(5) <= 26) {
         this.cec = true;
      }
   }

   public void a(m var1, double var2, double var4, double var6, float var8, int var9) {
      GlStateManager.Kq();
      GlStateManager.cJ(515);
      GlStateManager.ao(true);
      int var10;
      if (!var1.aqA()) {
         var10 = 0;
      } else {
         Block var11 = var1.ahX();
         var10 = var1.zS();
         if (var11 instanceof BlockChest && var10 == 0) {
            ((BlockChest)var11).i(var1.df(), var1.AN(), var1.df().L(var1.AN()));
            var10 = var1.zS();
         }

         var1.arf();
      }

      if (var1.dvO == null && var1.dvQ == null) {
         k var15;
         if (var1.dvP == null && var1.dvR == null) {
            var15 = this.cea;
            if (var9 >= 0) {
               this.a(ceQ[var9]);
               GlStateManager.cR(5890);
               GlStateManager.KH();
               GlStateManager.i(4.0F, 4.0F, 1.0F);
               GlStateManager.j(0.0625F, 0.0625F, 0.0625F);
               GlStateManager.cR(5888);
            } else if (this.cec) {
               this.a(cdY);
            } else if (var1.arg() == 1) {
               this.a(cdX);
            } else {
               this.a(cdZ);
            }
         } else {
            var15 = this.ceb;
            if (var9 >= 0) {
               this.a(ceQ[var9]);
               GlStateManager.cR(5890);
               GlStateManager.KH();
               GlStateManager.i(8.0F, 4.0F, 1.0F);
               GlStateManager.j(0.0625F, 0.0625F, 0.0625F);
               GlStateManager.cR(5888);
            } else if (this.cec) {
               this.a(cdV);
            } else if (var1.arg() == 1) {
               this.a(cdU);
            } else {
               this.a(cdW);
            }
         }

         GlStateManager.KH();
         GlStateManager.KE();
         if (var9 < 0) {
            GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         }

         GlStateManager.j((float)var2, (float)var4 + 1.0F, (float)var6 + 1.0F);
         GlStateManager.i(1.0F, -1.0F, -1.0F);
         GlStateManager.j(0.5F, 0.5F, 0.5F);
         short var12 = 0;
         if (var10 == 2) {
            var12 = 180;
         }

         if (var10 == 3) {
            var12 = 0;
         }

         if (var10 == 4) {
            var12 = 90;
         }

         if (var10 == 5) {
            var12 = -90;
         }

         if (var10 == 2 && var1.dvP != null) {
            GlStateManager.j(1.0F, 0.0F, 0.0F);
         }

         if (var10 == 5 && var1.dvR != null) {
            GlStateManager.j(0.0F, 0.0F, -1.0F);
         }

         GlStateManager.d((float)var12, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(-0.5F, -0.5F, -0.5F);
         float var13 = var1.dvT + (var1.dvS - var1.dvT) * var8;
         if (var1.dvO != null) {
            float var14 = var1.dvO.dvT + (var1.dvO.dvS - var1.dvO.dvT) * var8;
            if (var14 > var13) {
               var13 = var14;
            }
         }

         if (var1.dvQ != null) {
            float var18 = var1.dvQ.dvT + (var1.dvQ.dvS - var1.dvQ.dvT) * var8;
            if (var18 > var13) {
               var13 = var18;
            }
         }

         var13 = 1.0F - var13;
         var13 = 1.0F - var13 * var13 * var13;
         var15.bCB.bFd = -(var13 * (float) Math.PI / 2.0F);
         var15.HL();
         GlStateManager.KF();
         GlStateManager.KI();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         if (var9 >= 0) {
            GlStateManager.cR(5890);
            GlStateManager.KI();
            GlStateManager.cR(5888);
         }
      }
   }

   public void b(m var1, double var2, double var4, double var6, float var8, int var9) {
      GlStateManager.Kq();
      int var10;
      if (!var1.aqA()) {
         var10 = 0;
      } else {
         Block var11 = var1.ahX();
         var10 = var1.zS();
         if (var11 instanceof BlockChest && var10 == 0) {
            ((BlockChest)var11).i(var1.df(), var1.AN(), var1.df().L(var1.AN()));
            var10 = var1.zS();
         }

         var1.arf();
      }

      if (var1.dvO == null && var1.dvQ == null) {
         k var15;
         if (var1.dvP == null && var1.dvR == null) {
            var15 = this.cea;
            if (var9 >= 0) {
               this.a(ceQ[var9]);
               GlStateManager.cR(5890);
               GlStateManager.KH();
               GlStateManager.i(4.0F, 4.0F, 1.0F);
               GlStateManager.j(0.0625F, 0.0625F, 0.0625F);
               GlStateManager.cR(5888);
            } else if (this.cec) {
               this.a(cdY);
            } else if (var1.arg() == 1) {
               this.a(cdX);
            } else {
               this.a(cdZ);
            }
         } else {
            var15 = this.ceb;
            if (var9 >= 0) {
               this.a(ceQ[var9]);
               GlStateManager.cR(5890);
               GlStateManager.KH();
               GlStateManager.i(8.0F, 4.0F, 1.0F);
               GlStateManager.j(0.0625F, 0.0625F, 0.0625F);
               GlStateManager.cR(5888);
            } else if (this.cec) {
               this.a(cdV);
            } else if (var1.arg() == 1) {
               this.a(cdU);
            } else {
               this.a(cdW);
            }
         }

         GlStateManager.KH();
         GlStateManager.KE();
         if (var9 < 0) {
            GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         }

         GlStateManager.j((float)var2, (float)var4 + 1.0F, (float)var6 + 1.0F);
         GlStateManager.i(1.0F, -1.0F, -1.0F);
         GlStateManager.j(0.5F, 0.5F, 0.5F);
         short var12 = 0;
         if (var10 == 2) {
            var12 = 180;
         }

         if (var10 == 3) {
            var12 = 0;
         }

         if (var10 == 4) {
            var12 = 90;
         }

         if (var10 == 5) {
            var12 = -90;
         }

         if (var10 == 2 && var1.dvP != null) {
            GlStateManager.j(1.0F, 0.0F, 0.0F);
         }

         if (var10 == 5 && var1.dvR != null) {
            GlStateManager.j(0.0F, 0.0F, -1.0F);
         }

         GlStateManager.d((float)var12, 0.0F, 1.0F, 0.0F);
         GlStateManager.j(-0.5F, -0.5F, -0.5F);
         float var13 = var1.dvT + (var1.dvS - var1.dvT) * var8;
         if (var1.dvO != null) {
            float var14 = var1.dvO.dvT + (var1.dvO.dvS - var1.dvO.dvT) * var8;
            if (var14 > var13) {
               var13 = var14;
            }
         }

         if (var1.dvQ != null) {
            float var18 = var1.dvQ.dvT + (var1.dvQ.dvS - var1.dvQ.dvT) * var8;
            if (var18 > var13) {
               var13 = var18;
            }
         }

         var13 = 1.0F - var13;
         var13 = 1.0F - var13 * var13 * var13;
         var15.bCB.bFd = -(var13 * (float) Math.PI / 2.0F);
         var15.HL();
         GlStateManager.KF();
         GlStateManager.KI();
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         if (var9 >= 0) {
            GlStateManager.cR(5890);
            GlStateManager.KI();
            GlStateManager.cR(5888);
         }
      }
   }
}
