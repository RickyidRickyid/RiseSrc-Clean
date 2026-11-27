package net.minecraft.entity.ai;

public class bg {
   private final net.minecraft.entity.p cDF;
   protected boolean cyn;

   public bg(net.minecraft.entity.p var1) {
      this.cDF = var1;
   }

   public void XN() {
      this.cyn = true;
   }

   public void XO() {
      this.cDF.aL(this.cyn);
      this.cyn = false;
   }
}
