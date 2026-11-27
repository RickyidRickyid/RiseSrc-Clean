package net.minecraft.server.network;

import net.minecraft.network.r;
import net.minecraft.network.handshake.a;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ba;
import net.minecraft.util.s;

public class NetHandlerHandshakeTCP implements a {
   private final MinecraftServer dqy;
   private final r dqz;

   public NetHandlerHandshakeTCP(MinecraftServer var1, r var2) {
      this.dqy = var1;
      this.dqz = var2;
   }

   @Override
   public void a(net.minecraft.network.handshake.client.a var1) {
      switch (var1.agu()) {
         case dbY:
            this.dqz.a(net.minecraft.network.a.dbY);
            if (var1.agv() > 47) {
               s var2 = new s("Outdated server! I'm still on 1.8.9");
               this.dqz.B(new net.minecraft.network.login.server.a(var2));
               this.dqz.i(var2);
            } else if (var1.agv() < 47) {
               s var3 = new s("Outdated client! Please use 1.8.9");
               this.dqz.B(new net.minecraft.network.login.server.a(var3));
               this.dqz.i(var3);
            } else {
               this.dqz.b(new NetHandlerLoginServer(this.dqy, this.dqz));
            }
            break;
         case dbX:
            this.dqz.a(net.minecraft.network.a.dbX);
            this.dqz.b(new NetHandlerStatusServer(this.dqy, this.dqz));
            break;
         default:
            throw new UnsupportedOperationException("Invalid intention " + var1.agu());
      }
   }

   @Override
   public void f(ba var1) {
   }
}
