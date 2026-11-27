package net.minecraft.client.multiplayer;

import java.net.InetAddress;
import java.net.UnknownHostException;
import net.minecraft.client.gui.q;
import net.minecraft.network.r;
import net.minecraft.util.t;

class c extends Thread {
   c(b var1, String var2, String var3, int var4) {
      super(var2);
      this.bGP = var1;
      this.bGN = var3;
      this.bGO = var4;
   }

   @Override
   public void run() {
      InetAddress var1 = null;

      try {
         if (this.bGP.bGL) {
            return;
         }

         var1 = InetAddress.getByName(this.bGN);
         this.bGP.jU = r.a(var1, this.bGO, b.aHu.aLB.RA());
         this.bGP.jU.b(new net.minecraft.client.network.f(this.bGP.jU, b.aHu, this.bGP.bGM));
         this.bGP.jU.B(new net.minecraft.network.handshake.client.a(47, this.bGN, this.bGO, net.minecraft.network.a.dbY));
         this.bGP.jU.B(new net.minecraft.network.login.client.a(b.aHu.BX().agw()));
      } catch (UnknownHostException var5) {
         if (this.bGP.bGL) {
            return;
         }

         b.bGK.error("Couldn't connect to server", (Throwable)var5);
         b.aHu.a(new q(this.bGP.bGM, "connect.failed", new t("disconnect.genericReason", "Unknown host")));
      } catch (Exception var6) {
         if (this.bGP.bGL) {
            return;
         }

         b.bGK.error("Couldn't connect to server", (Throwable)var6);
         String var3 = var6.toString();
         if (var1 != null) {
            String var4 = var1 + ":" + this.bGO;
            var3 = var3.replaceAll(var4, "");
         }

         b.aHu.a(new q(this.bGP.bGM, "connect.failed", new t("disconnect.genericReason", var3)));
      }
   }
}
