package net.minecraft.server.integrated;

import java.util.concurrent.Callable;
import net.minecraft.client.b;
import net.minecraft.client.d;

class IntegratedServer$2 implements Callable<String> {
   IntegratedServer$2(IntegratedServer var1) {
      this.doT = var1;
   }

   public String IH() {
      String var1 = b.AZ();
      if (!var1.equals("vanilla")) {
         return "Definitely; Client brand changed to '" + var1 + "'";
      } else {
         var1 = this.doT.alS();
         return !var1.equals("vanilla")
            ? "Definitely; Server brand changed to '" + var1 + "'"
            : (
               d.class.getSigners() == null
                  ? "Very likely; Jar signature invalidated"
                  : "Probably not. Jar signature remains and both client + server brands are untouched."
            );
      }
   }
}
