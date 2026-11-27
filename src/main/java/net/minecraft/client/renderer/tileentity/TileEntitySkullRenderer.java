package net.minecraft.client.renderer.tileentity;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.d;
import net.minecraft.client.model.am;
import net.minecraft.client.model.v;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.aj;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ao;

public class TileEntitySkullRenderer extends TileEntitySpecialRenderer<aj> {
   private static final ResourceLocation ceI = new ResourceLocation("textures/entity/skeleton/skeleton.png");
   private static final ResourceLocation ceJ = new ResourceLocation("textures/entity/skeleton/wither_skeleton.png");
   private static final ResourceLocation ceK = new ResourceLocation("textures/entity/zombie/zombie.png");
   private static final ResourceLocation ceL = new ResourceLocation("textures/entity/creeper/creeper.png");
   public static TileEntitySkullRenderer ceM;
   private final am ceN = new am(0, 0, 64, 32);
   private final am ceO = new v();

   public void a(aj var1, double var2, double var4, double var6, float var8, int var9) {
      ao var10 = ao.hy(var1.zS() & 7);
      this.a((float)var2, (float)var4, (float)var6, var10, (float)(var1.arG() * 360) / 16.0F, var1.arF(), var1.arD(), var9);
   }

   public void b(aj var1, double var2, double var4, double var6, float var8, int var9) {
   }

   @Override
   public void a(TileEntityRendererDispatcher var1) {
      super.a(var1);
      ceM = this;
   }

   public void a(float var1, float var2, float var3, ao var4, float var5, int var6, GameProfile var7, int var8) {
      am var9 = this.ceN;
      if (var8 >= 0) {
         this.a(ceQ[var8]);
         GlStateManager.cR(5890);
         GlStateManager.KH();
         GlStateManager.i(4.0F, 2.0F, 1.0F);
         GlStateManager.j(0.0625F, 0.0625F, 0.0625F);
         GlStateManager.cR(5888);
      } else {
         switch (var6) {
            case 0:
            default:
               this.a(ceI);
               break;
            case 1:
               this.a(ceJ);
               break;
            case 2:
               this.a(ceK);
               var9 = this.ceO;
               break;
            case 3:
               var9 = this.ceO;
               ResourceLocation var10 = DefaultPlayerSkin.PS();
               if (var7 != null) {
                  d var11 = d.BL();
                  Map var12 = var11.Cn().c(var7);
                  if (var12.containsKey(Type.SKIN)) {
                     var10 = var11.Cn().a((MinecraftProfileTexture)var12.get(Type.SKIN), Type.SKIN);
                  } else {
                     UUID var13 = EntityPlayer.e(var7);
                     var10 = DefaultPlayerSkin.e(var13);
                  }
               }

               this.a(var10);
               break;
            case 4:
               this.a(ceL);
         }
      }

      GlStateManager.KH();
      GlStateManager.Ku();
      if (var4 != ao.dzH) {
         switch (var4) {
            case dzI:
               GlStateManager.j(var1 + 0.5F, var2 + 0.25F, var3 + 0.74F);
               break;
            case dzJ:
               GlStateManager.j(var1 + 0.5F, var2 + 0.25F, var3 + 0.26F);
               var5 = 180.0F;
               break;
            case dzK:
               GlStateManager.j(var1 + 0.74F, var2 + 0.25F, var3 + 0.5F);
               var5 = 270.0F;
               break;
            case dzL:
            default:
               GlStateManager.j(var1 + 0.26F, var2 + 0.25F, var3 + 0.5F);
               var5 = 90.0F;
         }
      } else {
         GlStateManager.j(var1 + 0.5F, var2, var3 + 0.5F);
      }

      float var14 = 0.0625F;
      GlStateManager.KE();
      GlStateManager.i(-1.0F, -1.0F, 1.0F);
      GlStateManager.uf();
      var9.a(null, 0.0F, 0.0F, 0.0F, var5, 0.0F, 0.0625F);
      GlStateManager.KI();
      if (var8 >= 0) {
         GlStateManager.cR(5890);
         GlStateManager.KI();
         GlStateManager.cR(5888);
      }
   }
}
