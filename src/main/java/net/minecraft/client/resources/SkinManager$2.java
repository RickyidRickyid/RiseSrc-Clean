package net.minecraft.client.resources;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.util.ResourceLocation;

class SkinManager$2 implements IImageBuffer {
   SkinManager$2(SkinManager var1, IImageBuffer var2, SkinManager$SkinAvailableCallback var3, Type var4, ResourceLocation var5, MinecraftProfileTexture var6) {
      this.chH = var2;
      this.chI = var3;
      this.chJ = var4;
      this.chK = var5;
      this.chL = var6;
   }

   @Override
   public BufferedImage d(BufferedImage var1) {
      if (this.chH != null) {
         var1 = this.chH.d(var1);
      }

      return var1;
   }

   @Override
   public void KU() {
      if (this.chH != null) {
         this.chH.KU();
      }

      if (this.chI != null) {
         this.chI.a(this.chJ, this.chK, this.chL);
      }
   }
}
