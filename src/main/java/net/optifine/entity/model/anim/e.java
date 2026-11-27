package net.optifine.entity.model.anim;

import net.minecraft.client.model.ag;
import net.optifine.expr.o;

public class e implements o {
   private final String ejN;
   private final ag ejO;
   private final f ejP;

   public e(String var1, ag var2, f var3) {
      this.ejN = var1;
      this.ejO = var2;
      this.ejP = var3;
   }

   @Override
   public net.optifine.expr.f aDc() {
      return net.optifine.expr.f.ele;
   }

   @Override
   public float aDd() {
      return this.getValue();
   }

   public float getValue() {
      return this.ejP.d(this.ejO);
   }

   public void cf(float var1) {
      this.ejP.a(this.ejO, var1);
   }

   @Override
   public String toString() {
      return this.ejN;
   }
}
