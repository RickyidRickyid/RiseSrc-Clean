package net.minecraft.util;

import com.mojang.authlib.GameProfile;
import com.mojang.util.UUIDTypeAdapter;
import java.util.UUID;

public class cp {
   private final String dDh;
   private final String dDi;
   private final String dDj;
   private final cq dDk;

   public cp(String var1, String var2, String var3, String var4) {
      this.dDh = var1;
      this.dDi = var2;
      this.dDj = var3;
      this.dDk = cq.gn(var4);
   }

   public String aup() {
      return "token:" + this.dDj + ":" + this.dDi;
   }

   public String getPlayerID() {
      return this.dDi;
   }

   public String bX() {
      return this.dDh;
   }

   public String auq() {
      return this.dDj;
   }

   public GameProfile agw() {
      try {
         UUID var1 = UUIDTypeAdapter.fromString(this.getPlayerID());
         return new GameProfile(var1, this.bX());
      } catch (IllegalArgumentException var2) {
         return new GameProfile(null, this.bX());
      }
   }

   public cq aur() {
      return this.dDk;
   }
}
