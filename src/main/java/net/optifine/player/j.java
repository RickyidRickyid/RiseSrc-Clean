package net.optifine.player;

import net.minecraft.client.model.ag;

public class j {
   private int eqq = 0;
   private ag ejA = null;

   public j(int var1, ag var2) {
      this.eqq = var1;
      this.ejA = var2;
   }

   public ag aCV() {
      return this.ejA;
   }

   public void a(net.minecraft.client.model.f var1, float var2) {
      ag var3 = h.b(var1, this.eqq);
      if (var3 != null) {
         var3.ac(var2);
      }

      this.ejA.aa(var2);
   }
}
