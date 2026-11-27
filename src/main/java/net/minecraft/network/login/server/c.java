package net.minecraft.network.login.server;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class c implements Packet<net.minecraft.network.login.a> {
   private GameProfile bAL;

   public c() {
   }

   public c(GameProfile var1) {
      this.bAL = var1;
   }

   @Override
   public void a(ak var1) {
      String var2 = var1.gs(36);
      String var3 = var1.gs(16);
      UUID var4 = UUID.fromString(var2);
      this.bAL = new GameProfile(var4, var3);
   }

   @Override
   public void b(ak var1) {
      UUID var2 = this.bAL.getId();
      var1.eV(var2 == null ? "" : var2.toString());
      var1.eV(this.bAL.getName());
   }

   public void a(net.minecraft.network.login.a var1) {
      var1.a(this);
   }

   public GameProfile agw() {
      return this.bAL;
   }
}
