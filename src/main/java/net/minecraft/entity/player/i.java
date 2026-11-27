package net.minecraft.entity.player;

import net.minecraft.nbt.n;

public class i {
   public boolean cMZ;
   public boolean cNa;
   public boolean cNb;
   public boolean cNc;
   public boolean cNd = true;
   private float cNe = 0.05F;
   private float cNf = 0.1F;

   public void o(n var1) {
      n var2 = new n();
      var2.o("invulnerable", this.cMZ);
      var2.o("flying", this.cNa);
      var2.o("mayfly", this.cNb);
      var2.o("instabuild", this.cNc);
      var2.o("mayBuild", this.cNd);
      var2.a("flySpeed", this.cNe);
      var2.a("walkSpeed", this.cNf);
      var1.b("abilities", var2);
   }

   public void p(n var1) {
      if (var1.C("abilities", 10)) {
         n var2 = var1.eQ("abilities");
         this.cMZ = var2.eR("invulnerable");
         this.cNa = var2.eR("flying");
         this.cNb = var2.eR("mayfly");
         this.cNc = var2.eR("instabuild");
         if (var2.C("flySpeed", 99)) {
            this.cNe = var2.eL("flySpeed");
            this.cNf = var2.eL("walkSpeed");
         }

         if (var2.C("mayBuild", 1)) {
            this.cNd = var2.eR("mayBuild");
         }
      }
   }

   public float getFlySpeed() {
      return this.cNe;
   }

   public void bt(float var1) {
      this.cNe = var1;
   }

   public float getWalkSpeed() {
      return this.cNf;
   }

   public void bu(float var1) {
      this.cNf = var1;
   }
}
