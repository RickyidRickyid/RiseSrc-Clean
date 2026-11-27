package net.minecraft.network.play.server;

import net.minecraft.block.state.IBlockState;

public class am {
   private final short dgL;
   private final IBlockState dgM;

   public am(al var1, short var2, IBlockState var3) {
      this.dgN = var1;
      this.dgL = var2;
      this.dgM = var3;
   }

   public am(al var1, short var2, net.minecraft.world.chunk.a var3) {
      this.dgN = var1;
      this.dgL = var2;
      this.dgM = var3.L(this.AN());
   }

   public net.minecraft.util.b AN() {
      return new net.minecraft.util.b(this.dgN.dgJ.J(this.dgL >> 12 & 15, this.dgL & 255, this.dgL >> 8 & 15));
   }

   public short ahV() {
      return this.dgL;
   }

   public IBlockState zG() {
      return this.dgM;
   }
}
