package net.minecraft.world.storage;

import java.util.concurrent.Callable;

class v implements Callable<String> {
   v(o var1) {
      this.dXP = var1;
   }

   public String IH() {
      String var1 = "Unknown?";

      try {
         switch (this.dXP.dXs) {
            case 19132:
               var1 = "McRegion";
               break;
            case 19133:
               var1 = "Anvil";
         }
      } catch (Throwable var3) {
      }

      return String.format("0x%05X - %s", this.dXP.dXs, var1);
   }
}
