package net.optifine.shaders.uniform;

import net.optifine.shaders.w;

public class a {
   private final String eMa;
   private final r eMb;
   private final net.optifine.expr.l eMc;
   private final n eMd;

   public a(String var1, r var2, net.optifine.expr.l var3) {
      this.eMa = var1;
      this.eMb = var2;
      this.eMc = var3;
      this.eMd = var2.ka(var1);
   }

   public void kp(int var1) {
      this.eMd.kp(var1);
   }

   public void jR() {
      if (this.eMd.aJB()) {
         try {
            this.eMb.a(this.eMc, this.eMd);
         } catch (RuntimeException var2) {
            w.iI("Error updating custom uniform: " + this.eMd.getName());
            w.iI(var2.getClass().getName() + ": " + var2.getMessage());
            this.eMd.disable();
            w.iI("Custom uniform disabled: " + this.eMd.getName());
         }
      }
   }

   public void aX() {
      this.eMd.aX();
   }

   public String getName() {
      return this.eMa;
   }

   public r aJn() {
      return this.eMb;
   }

   public net.optifine.expr.l aJo() {
      return this.eMc;
   }

   public n aJp() {
      return this.eMd;
   }

   @Override
   public String toString() {
      return this.eMb.name().toLowerCase() + " " + this.eMa;
   }
}
