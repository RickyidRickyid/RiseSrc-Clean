package net.minecraft.server.management;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;

class PlayerProfileCache$2 implements ProfileLookupCallback {
   PlayerProfileCache$2(GameProfile[] var1) {
      this.dpJ = var1;
   }

   public void onProfileLookupSucceeded(GameProfile var1) {
      this.dpJ[0] = var1;
   }

   public void onProfileLookupFailed(GameProfile var1, Exception var2) {
      this.dpJ[0] = null;
   }
}
