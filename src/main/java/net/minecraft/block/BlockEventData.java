package net.minecraft.block;

import net.minecraft.util.b;

public class BlockEventData {
   private final b aXV;
   private final Block aXW;
   private final int aXX;
   private final int aXY;

   public BlockEventData(b var1, Block var2, int var3, int var4) {
      this.aXV = var1;
      this.aXX = var3;
      this.aXY = var4;
      this.aXW = var2;
   }

   public b yY() {
      return this.aXV;
   }

   public int yZ() {
      return this.aXX;
   }

   public int za() {
      return this.aXY;
   }

   public Block dg() {
      return this.aXW;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof BlockEventData var2) ? false : this.aXV.equals(var2.aXV) && this.aXX == var2.aXX && this.aXY == var2.aXY && this.aXW == var2.aXW;
   }

   @Override
   public String toString() {
      return "TE(" + this.aXV + ")," + this.aXX + "," + this.aXY + "," + this.aXW;
   }
}
