package net.minecraft.client.resources;

import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.InsecureTextureException;
import java.util.HashMap;
import net.minecraft.client.d;

class SkinManager$3 implements Runnable {
   SkinManager$3(SkinManager var1, GameProfile var2, boolean var3, SkinManager$SkinAvailableCallback var4) {
      this.chP = var1;
      this.chM = var2;
      this.chN = var3;
      this.chO = var4;
   }

   @Override
   public void run() {
      HashMap var1 = Maps.newHashMap();

      try {
         var1.putAll(this.chP.chF.getTextures(this.chM, this.chN));
      } catch (InsecureTextureException var3) {
      }

      if (var1.isEmpty() && this.chM.getId().equals(d.BL().BX().agw().getId())) {
         this.chM.getProperties().clear();
         this.chM.getProperties().putAll(d.BL().Ca());
         var1.putAll(this.chP.chF.getTextures(this.chM, false));
      }

      d.BL().f(new SkinManager$3$1(this, var1));
   }
}
