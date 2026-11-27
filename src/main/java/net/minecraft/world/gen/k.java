package net.minecraft.world.gen;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;

public class k {
   private final int dQI;
   private IBlockState dQJ;
   private int dQK = 1;
   private int dQL;

   public k(int var1, Block var2) {
      this(3, var1, var2);
   }

   public k(int var1, int var2, Block var3) {
      this.dQI = var1;
      this.dQK = var2;
      this.dQJ = var3.yz();
   }

   public k(int var1, int var2, Block var3, int var4) {
      this(var1, var2, var3);
      this.dQJ = var3.aM(var4);
   }

   public int aza() {
      return this.dQK;
   }

   public IBlockState azb() {
      return this.dQJ;
   }

   private Block azc() {
      return this.dQJ.dg();
   }

   private int azd() {
      return this.dQJ.dg().c(this.dQJ);
   }

   public int aze() {
      return this.dQL;
   }

   public void ix(int var1) {
      this.dQL = var1;
   }

   @Override
   public String toString() {
      String var1;
      if (this.dQI >= 3) {
         ResourceLocation var2 = Block.aVt.y(this.azc());
         var1 = var2 == null ? "null" : var2.toString();
         if (this.dQK > 1) {
            var1 = this.dQK + "*" + var1;
         }
      } else {
         var1 = Integer.toString(Block.i(this.azc()));
         if (this.dQK > 1) {
            var1 = this.dQK + "x" + var1;
         }
      }

      int var3 = this.azd();
      if (var3 > 0) {
         var1 = var1 + ":" + var3;
      }

      return var1;
   }
}
