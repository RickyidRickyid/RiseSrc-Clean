package net.minecraft.network;

import com.mojang.authlib.GameProfile;

public class ar {
   private final int ddU;
   private final int ddV;
   private GameProfile[] ddW;

   public ar(int var1, int var2) {
      this.ddU = var1;
      this.ddV = var2;
   }

   public int getMaxPlayers() {
      return this.ddU;
   }

   public int ags() {
      return this.ddV;
   }

   public GameProfile[] agt() {
      return this.ddW;
   }

   public void a(GameProfile[] var1) {
      this.ddW = var1;
   }
}
