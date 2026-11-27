package net.minecraft.client.network;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.NetHandlerLoginServer;
import net.minecraft.util.ba;

public class e implements net.minecraft.network.handshake.a {
   private final MinecraftServer bHZ;
   private final net.minecraft.network.r bIa;

   public e(MinecraftServer var1, net.minecraft.network.r var2) {
      this.bHZ = var1;
      this.bIa = var2;
   }

   @Override
   public void a(net.minecraft.network.handshake.client.a var1) {
      this.bIa.a(var1.agu());
      this.bIa.b(new NetHandlerLoginServer(this.bHZ, this.bIa));
   }

   @Override
   public void f(ba var1) {
   }
}
