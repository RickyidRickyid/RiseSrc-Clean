package net.minecraft.server.management;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.util.List;
import net.minecraft.server.MinecraftServer;

class PreYggdrasilConverter$2 implements ProfileLookupCallback {
   PreYggdrasilConverter$2(MinecraftServer var1, List var2) {
      this.dpS = var1;
      this.dpT = var2;
   }

   public void onProfileLookupSucceeded(GameProfile var1) {
      this.dpS.amE().f(var1);
      this.dpT.add(var1);
   }

   public void onProfileLookupFailed(GameProfile var1, Exception var2) {
      PreYggdrasilConverter.dpN.warn("Could not lookup user whitelist entry for " + var1.getName(), (Throwable)var2);
   }
}
