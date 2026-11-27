package net.minecraft.tileentity;

public class q extends d {
   private int dwa;

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      var1.B("OutputSignal", this.dwa);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dwa = var1.eJ("OutputSignal");
   }

   public int arh() {
      return this.dwa;
   }

   public void hm(int var1) {
      this.dwa = var1;
   }
}
