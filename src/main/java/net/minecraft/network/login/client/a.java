package net.minecraft.network.login.client;

import com.mojang.authlib.GameProfile;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class a implements Packet<net.minecraft.network.login.b> {
   private GameProfile bAL;

   public a() {
   }

   public a(GameProfile var1) {
      this.bAL = var1;
   }

   @Override
   public void a(ak var1) {
      this.bAL = new GameProfile(null, var1.gs(16));
   }

   @Override
   public void b(ak var1) {
      var1.eV(this.bAL.getName());
   }

   public void a(net.minecraft.network.login.b var1) {
      var1.a(this);
   }

   public GameProfile agw() {
      return this.bAL;
   }
}
