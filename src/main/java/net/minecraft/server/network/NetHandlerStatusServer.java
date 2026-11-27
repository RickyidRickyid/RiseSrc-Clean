package net.minecraft.server.network;

import net.minecraft.network.r;
import net.minecraft.network.status.b;
import net.minecraft.network.status.client.a;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ba;
import net.minecraft.util.s;

public class NetHandlerStatusServer implements b {
   private static final ba dqW = new s("Status request has been handled.");
   private final MinecraftServer dqX;
   private final r dqY;
   private boolean dqZ;

   public NetHandlerStatusServer(MinecraftServer var1, r var2) {
      this.dqX = var1;
      this.dqY = var2;
   }

   @Override
   public void f(ba var1) {
   }

   @Override
   public void a(a var1) {
      if (this.dqZ) {
         this.dqY.i(dqW);
      } else {
         this.dqZ = true;
         this.dqY.B(new net.minecraft.network.status.server.a(this.dqX.amF()));
      }
   }

   @Override
   public void a(net.minecraft.network.status.client.b var1) {
      this.dqY.B(new net.minecraft.network.status.server.b(var1.aji()));
      this.dqY.i(dqW);
   }
}
