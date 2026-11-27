package net.minecraft.client.renderer.entity.layers;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.d;
import net.minecraft.client.model.ag;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.au;
import net.minecraft.entity.passive.z;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.nbt.aa;
import net.minecraft.nbt.n;
import net.minecraft.tileentity.aj;
import net.minecraft.util.ao;
import net.minecraft.util.ct;

public class LayerCustomHead implements LayerRenderer<EntityLivingBase> {
   private final ag caX;

   public LayerCustomHead(ag var1) {
      this.caX = var1;
   }

   @Override
   public void d(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      ItemStack var9 = var1.eH(3);
      if (var9 != null && var9.bP() != null) {
         Item var10 = var9.bP();
         d var11 = d.BL();
         GlStateManager.KH();
         if (var1.isSneaking()) {
            GlStateManager.j(0.0F, 0.2F, 0.0F);
         }

         boolean var12 = var1 instanceof z || var1 instanceof au && ((au)var1).aaA();
         if (!var12 && var1.Vl()) {
            float var13 = 2.0F;
            float var14 = 1.4F;
            GlStateManager.i(0.7F, 0.7F, 0.7F);
            GlStateManager.j(0.0F, 16.0F * var8, 0.0F);
         }

         this.caX.ac(0.0625F);
         GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
         if (var10 instanceof af) {
            float var17 = 0.625F;
            GlStateManager.j(0.0F, -0.25F, 0.0F);
            GlStateManager.d(180.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.i(0.625F, -0.625F, -0.625F);
            if (var12) {
               GlStateManager.j(0.0F, 0.1875F, 0.0F);
            }

            var11.Ct().a(var1, var9, ItemCameraTransforms$TransformType.bUM);
         } else if (var10 == Items.cVr) {
            float var18 = 1.1875F;
            GlStateManager.i(1.1875F, -1.1875F, -1.1875F);
            if (var12) {
               GlStateManager.j(0.0F, 0.0625F, 0.0F);
            }

            GameProfile var19 = null;
            if (var9.aeV()) {
               n var15 = var9.aeW();
               if (var15.C("SkullOwner", 10)) {
                  var19 = aa.x(var15.eQ("SkullOwner"));
               } else if (var15.C("SkullOwner", 8)) {
                  String var16 = var15.eN("SkullOwner");
                  if (!ct.cX(var16)) {
                     var19 = aj.t(new GameProfile(null, var16));
                     var15.b("SkullOwner", aa.a(new n(), var19));
                  }
               }
            }

            TileEntitySkullRenderer.ceM.a(-0.5F, 0.0F, -0.5F, ao.dzH, 180.0F, var9.yP(), var19, -1);
         }

         GlStateManager.KI();
      }
   }

   @Override
   public boolean Ot() {
      return true;
   }
}
