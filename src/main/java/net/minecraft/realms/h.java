package net.minecraft.realms;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class h {
   static final Logger dlL = LogManager.getLogger();
   final n dlM;
   volatile boolean dlN = false;
   net.minecraft.network.r dlO;

   public h(n var1) {
      this.dlM = var1;
   }

   public void v(String var1, int var2) {
      b.bY(true);
      new i(this, "Realms-connect-task", var1, var2).start();
   }

   public void akC() {
      this.dlN = true;
   }

   public void tick() {
      if (this.dlO != null) {
         if (this.dlO.afQ()) {
            this.dlO.afM();
         } else {
            this.dlO.afV();
         }
      }
   }
}
