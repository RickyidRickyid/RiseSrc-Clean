package net.minecraft.server.management;

import com.mojang.authlib.GameProfile;
import java.util.Date;

class PlayerProfileCache$ProfileEntry {
   private final GameProfile dpK;
   final Date dpL;

   PlayerProfileCache$ProfileEntry(PlayerProfileCache var1, GameProfile var2, Date var3) {
      this.dpK = var2;
      this.dpL = var3;
   }

   public GameProfile IQ() {
      return this.dpK;
   }

   public Date amZ() {
      return this.dpL;
   }
}
