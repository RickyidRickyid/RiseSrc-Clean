package net.minecraft.client.gui;

import java.net.UnknownHostException;

class de implements Runnable {
   de(dd var1) {
      this.byc = var1;
   }

   @Override
   public void run() {
      try {
         this.byc.bxV.FB().a(this.byc.bxX, -1);
      } catch (UnknownHostException var2) {
         this.byc.bxX.bHi = -1L;
         this.byc.bxX.bHh = net.minecraft.util.an.dzf + "Can't resolve hostname";
      } catch (Exception var3) {
         this.byc.bxX.bHi = -1L;
         this.byc.bxX.bHh = net.minecraft.util.an.dzf + "Can't connect to server.";
      }
   }
}
