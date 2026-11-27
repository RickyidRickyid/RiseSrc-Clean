package net.minecraft.world;

import net.minecraft.block.Block;

public class s implements Comparable<s> {
   private static long dFQ;
   private final Block dFR;
   public final net.minecraft.util.b dFS;
   public long dFT;
   public int hH;
   private final long dFU;

   public s(net.minecraft.util.b var1, Block var2) {
      this.dFU = dFQ++;
      this.dFS = var1;
      this.dFR = var2;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof s var2) ? false : this.dFS.equals(var2.dFS) && Block.c(this.dFR, var2.dFR);
   }

   @Override
   public int hashCode() {
      return this.dFS.hashCode();
   }

   public s G(long var1) {
      this.dFT = var1;
      return this;
   }

   public void ic(int var1) {
      this.hH = var1;
   }

   public int a(s var1) {
      return this.dFT < var1.dFT
         ? -1
         : (this.dFT > var1.dFT ? 1 : (this.hH != var1.hH ? this.hH - var1.hH : (this.dFU < var1.dFU ? -1 : (this.dFU > var1.dFU ? 1 : 0))));
   }

   @Override
   public String toString() {
      return Block.i(this.dFR) + ": " + this.dFS + ", " + this.dFT + ", " + this.hH + ", " + this.dFU;
   }

   public Block dg() {
      return this.dFR;
   }
}
