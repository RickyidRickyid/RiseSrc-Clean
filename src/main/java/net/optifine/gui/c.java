package net.optifine.gui;

import net.minecraft.client.gui.cs;
import net.optifine.shaders.ah;

public class c extends net.minecraft.client.gui.f {
   private static final String emS = "/reloadShaders";
   private static final String emT = "/reloadChunks";

   public c(net.minecraft.client.gui.f var1) {
      super(cs.a(var1));
   }

   @Override
   public void sendChatMessage(String var1) {
      if (this.im(var1)) {
         aHu.bky.Fk().cR(var1);
      } else {
         super.sendChatMessage(var1);
      }
   }

   private boolean im(String var1) {
      if (var1 == null) {
         return false;
      } else {
         var1 = var1.trim();
         if (var1.equals("/reloadShaders")) {
            if (net.minecraft.src.a.aps()) {
               ah.aGj();
               ah.aFL();
            }

            return true;
         } else if (var1.equals("/reloadChunks")) {
            aHu.bke.Lu();
            return true;
         } else {
            return false;
         }
      }
   }
}
