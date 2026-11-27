package net.optifine.render;

import net.optifine.util.v;

public class h {
   private int dii = -1;
   private int apW = 0;
   private final v<h> exB = new v<>(this);

   public int getPosition() {
      return this.dii;
   }

   public int getSize() {
      return this.apW;
   }

   public int aET() {
      return this.dii + this.apW;
   }

   public void setPosition(int var1) {
      this.dii = var1;
   }

   public void ip(int var1) {
      this.apW = var1;
   }

   public v<h> aEU() {
      return this.exB;
   }

   public h aEV() {
      v var1 = this.exB.aJW();
      return var1 == null ? null : (h)var1.aJV();
   }

   public h aEW() {
      v var1 = this.exB.aJX();
      return var1 == null ? null : (h)var1.aJV();
   }

   @Override
   public String toString() {
      return this.dii + "/" + this.apW + "/" + (this.dii + this.apW);
   }
}
