package net.minecraft.client.renderer.tileentity;

import com.mojang.authlib.GameProfile;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.aa;
import net.minecraft.nbt.n;
import net.minecraft.tileentity.aj;
import net.minecraft.tileentity.h;
import net.minecraft.tileentity.m;
import net.minecraft.tileentity.w;
import net.minecraft.util.ao;

public class TileEntityItemStackRenderer {
   public static TileEntityItemStackRenderer cel = new TileEntityItemStackRenderer();
   private final m cem = new m(0);
   private final m cen = new m(1);
   private final w ceo = new w();
   private final h cep = new h();
   private final aj ceq = new aj();

   public void S(ItemStack var1) {
      if (var1.bP() == Items.cVY) {
         this.cep.aQ(var1);
         TileEntityRendererDispatcher.cet.a(this.cep, 0.0, 0.0, 0.0, 0.0F);
      } else if (var1.bP() == Items.cVr) {
         GameProfile var2 = null;
         if (var1.aeV()) {
            n var3 = var1.aeW();
            if (var3.C("SkullOwner", 10)) {
               var2 = aa.x(var3.eQ("SkullOwner"));
            } else if (var3.C("SkullOwner", 8) && var3.eN("SkullOwner").length() > 0) {
               GameProfile var4 = new GameProfile(null, var3.eN("SkullOwner"));
               var2 = aj.t(var4);
               var3.eS("SkullOwner");
               var3.b("SkullOwner", aa.a(new n(), var2));
            }
         }

         if (TileEntitySkullRenderer.ceM != null) {
            GlStateManager.KH();
            GlStateManager.j(-0.5F, 0.0F, -0.5F);
            GlStateManager.i(2.0F, 2.0F, 2.0F);
            GlStateManager.Ku();
            TileEntitySkullRenderer.ceM.a(0.0F, 0.0F, 0.0F, ao.dzH, 0.0F, var1.yP(), var2, -1);
            GlStateManager.Kt();
            GlStateManager.KI();
         }
      } else {
         Block var5 = Block.f(var1.bP());
         if (var5 == Blocks.cRi) {
            TileEntityRendererDispatcher.cet.a(this.ceo, 0.0, 0.0, 0.0, 0.0F);
         } else if (var5 == Blocks.cRy) {
            TileEntityRendererDispatcher.cet.a(this.cen, 0.0, 0.0, 0.0, 0.0F);
         } else {
            TileEntityRendererDispatcher.cet.a(this.cem, 0.0, 0.0, 0.0, 0.0F);
         }
      }
   }
}
