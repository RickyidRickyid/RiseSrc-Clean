package net.optifine.expr;

public class c implements n, o {
   private final o elb;
   private boolean ekZ;
   private float value;

   public c(o var1) {
      this.elb = var1;
   }

   @Override
   public float aDd() {
      if (!this.ekZ) {
         this.value = this.elb.aDd();
         this.ekZ = true;
      }

      return this.value;
   }

   @Override
   public void aX() {
      this.ekZ = false;
   }

   @Override
   public f aDc() {
      return f.ele;
   }

   @Override
   public String toString() {
      return "cached(" + this.elb + ")";
   }
}
