package net.minecraft.server.network;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import java.math.BigInteger;
import net.minecraft.util.ac;

class NetHandlerLoginServer$2 extends Thread {
   NetHandlerLoginServer$2(NetHandlerLoginServer var1, String var2) {
      super(var2);
      this.dqO = var1;
   }

   @Override
   public void run() {
      GameProfile var1 = this.dqO.dqJ;

      try {
         String var2 = new BigInteger(ac.a("", this.dqO.dqF.alV().getPublic(), this.dqO.dqL)).toString(16);
         this.dqO.dqJ = this.dqO.dqF.amC().hasJoinedServer(new GameProfile(null, var1.getName()), var2);
         if (this.dqO.dqJ != null) {
            NetHandlerLoginServer.dqC.info("UUID of player " + this.dqO.dqJ.getName() + " is " + this.dqO.dqJ.getId());
            this.dqO.dqH = NetHandlerLoginServer$LoginState.dqS;
         } else if (this.dqO.dqF.alX()) {
            NetHandlerLoginServer.dqC.warn("Failed to verify username but will let them in anyway!");
            this.dqO.dqJ = this.dqO.r(var1);
            this.dqO.dqH = NetHandlerLoginServer$LoginState.dqS;
         } else {
            this.dqO.fO("Failed to verify username!");
            NetHandlerLoginServer.dqC.error("Username '" + this.dqO.dqJ.getName() + "' tried to join with an invalid session");
         }
      } catch (AuthenticationUnavailableException var3) {
         if (this.dqO.dqF.alX()) {
            NetHandlerLoginServer.dqC.warn("Authentication servers are down but will let them in anyway!");
            this.dqO.dqJ = this.dqO.r(var1);
            this.dqO.dqH = NetHandlerLoginServer$LoginState.dqS;
         } else {
            this.dqO.fO("Authentication servers are down. Please try again later, sorry!");
            NetHandlerLoginServer.dqC.error("Couldn't verify username because servers are unavailable");
         }
      }
   }
}
