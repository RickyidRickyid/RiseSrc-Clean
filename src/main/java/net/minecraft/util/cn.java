package net.minecraft.util;

public class cn {
   protected final float dDc;
   protected final float dDd;
   protected final float dDe;

   public cn(float var1, float var2, float var3) {
      this.dDc = var1;
      this.dDd = var2;
      this.dDe = var3;
   }

   public cn(net.minecraft.nbt.v var1) {
      this.dDc = var1.gl(0);
      this.dDd = var1.gl(1);
      this.dDe = var1.gl(2);
   }

   public net.minecraft.nbt.v auo() {
      net.minecraft.nbt.v var1 = new net.minecraft.nbt.v();
      var1.a(new net.minecraft.nbt.s(this.dDc));
      var1.a(new net.minecraft.nbt.s(this.dDd));
      var1.a(new net.minecraft.nbt.s(this.dDe));
      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof cn var2) ? false : this.dDc == var2.dDc && this.dDd == var2.dDd && this.dDe == var2.dDe;
   }

   public float getX() {
      return this.dDc;
   }

   public float getY() {
      return this.dDd;
   }

   public float getZ() {
      return this.dDe;
   }
}
