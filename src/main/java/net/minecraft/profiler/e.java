package net.minecraft.profiler;

public final class e implements Comparable<e> {
   public double dlz;
   public double dlA;
   public String dlB;

   public e(String var1, double var2, double var4) {
      this.dlB = var1;
      this.dlz = var2;
      this.dlA = var4;
   }

   public int a(e var1) {
      return var1.dlz < this.dlz ? -1 : (var1.dlz > this.dlz ? 1 : var1.dlB.compareTo(this.dlB));
   }

   public int akj() {
      return (this.dlB.hashCode() & 11184810) + 4473924;
   }
}
