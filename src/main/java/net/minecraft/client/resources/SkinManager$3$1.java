package net.minecraft.client.resources;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;

class SkinManager$3$1 implements Runnable {
   SkinManager$3$1(SkinManager$3 var1, Map var2) {
      this.chR = var1;
      this.chQ = var2;
   }

   @Override
   public void run() {
      if (this.chQ.containsKey(Type.SKIN)) {
         this.chR.chP.a((MinecraftProfileTexture)this.chQ.get(Type.SKIN), Type.SKIN, this.chR.chO);
      }

      if (this.chQ.containsKey(Type.CAPE)) {
         this.chR.chP.a((MinecraftProfileTexture)this.chQ.get(Type.CAPE), Type.CAPE, this.chR.chO);
      }
   }
}
