package net.minecraft.realms;

import java.net.InetAddress;
import java.net.UnknownHostException;

class i extends Thread {
   i(h var1, String var2, String var3, int var4) {
      super(var2);
      this.dlR = var1;
      this.dlP = var3;
      this.dlQ = var4;
   }

   @Override
   public void run() {
      InetAddress var1 = null;

      try {
         var1 = InetAddress.getByName(this.dlP);
         if (this.dlR.dlN) {
            return;
         }

         this.dlR.dlO = net.minecraft.network.r.a(var1, this.dlQ, net.minecraft.client.d.BL().aLB.RA());
         if (this.dlR.dlN) {
            return;
         }

         this.dlR.dlO.b(new net.minecraft.client.network.f(this.dlR.dlO, net.minecraft.client.d.BL(), this.dlR.dlM.getProxy()));
         if (this.dlR.dlN) {
            return;
         }

         this.dlR.dlO.B(new net.minecraft.network.handshake.client.a(47, this.dlP, this.dlQ, net.minecraft.network.a.dbY));
         if (this.dlR.dlN) {
            return;
         }

         this.dlR.dlO.B(new net.minecraft.network.login.client.a(net.minecraft.client.d.BL().BX().agw()));
      } catch (UnknownHostException var5) {
         b.aku();
         if (this.dlR.dlN) {
            return;
         }

         h.dlL.error("Couldn't connect to world", (Throwable)var5);
         net.minecraft.client.d.BL().Ce().Qz();
         b.a(new a(this.dlR.dlM, "connect.failed", new net.minecraft.util.t("disconnect.genericReason", "Unknown host '" + this.dlP + "'")));
      } catch (Exception var6) {
         b.aku();
         if (this.dlR.dlN) {
            return;
         }

         h.dlL.error("Couldn't connect to world", (Throwable)var6);
         String var3 = var6.toString();
         if (var1 != null) {
            String var4 = var1 + ":" + this.dlQ;
            var3 = var3.replaceAll(var4, "");
         }

         b.a(new a(this.dlR.dlM, "connect.failed", new net.minecraft.util.t("disconnect.genericReason", var3)));
      }
   }
}
