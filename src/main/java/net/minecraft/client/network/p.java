package net.minecraft.client.network;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import net.minecraft.client.resources.SkinManager$SkinAvailableCallback;
import net.minecraft.util.ResourceLocation;

class p implements SkinManager$SkinAvailableCallback {
   p(o var1) {
      this.bIS = var1;
   }

   @Override
   public void a(Type var1, ResourceLocation var2, MinecraftProfileTexture var3) {
      switch (var1) {
         case SKIN:
            this.bIS.bIJ = var2;
            this.bIS.bIL = var3.getMetadata("model");
            if (this.bIS.bIL == null) {
               this.bIS.bIL = "default";
            }
            break;
         case CAPE:
            this.bIS.bIK = var2;
      }
   }
}
