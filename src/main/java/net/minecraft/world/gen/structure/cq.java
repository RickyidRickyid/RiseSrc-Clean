package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cq extends cv {
   private boolean dVD;

   public cq() {
   }

   public cq(int var1, Random var2, int var3, int var4) {
      super(var1);
      this.dVD = true;
      this.dTZ = net.minecraft.util.ar.dAj.g(var2);
      this.dVJ = cw.dVK;
      switch (this.dTZ) {
         case dzJ:
         case dzI:
            this.dTY = new w(var3, 64, var4, var3 + 5 - 1, 74, var4 + 5 - 1);
            break;
         default:
            this.dTY = new w(var3, 64, var4, var3 + 5 - 1, 74, var4 + 5 - 1);
      }
   }

   public cq(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dVD = false;
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Source", this.dVD);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVD = var1.eR("Source");
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      if (this.dVD) {
         cc.dVl = ci.class;
      }

      this.a((cr)var1, var2, var3, 1, 1);
   }

   public static cq u(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -1, -7, 0, 5, 11, 5, var5);
      return e(var7) && y.a(var0, var7) == null ? new cq(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 4, 10, 4, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 1, 7, 0);
         this.a(var1, var2, var3, cw.dVK, 1, 1, 4);
         this.a(var1, Blocks.cQx.yz(), 2, 6, 1, var3);
         this.a(var1, Blocks.cQx.yz(), 1, 5, 1, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfy.yP()), 1, 6, 1, var3);
         this.a(var1, Blocks.cQx.yz(), 1, 5, 2, var3);
         this.a(var1, Blocks.cQx.yz(), 1, 4, 3, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfy.yP()), 1, 5, 3, var3);
         this.a(var1, Blocks.cQx.yz(), 2, 4, 3, var3);
         this.a(var1, Blocks.cQx.yz(), 3, 3, 3, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfy.yP()), 3, 4, 3, var3);
         this.a(var1, Blocks.cQx.yz(), 3, 3, 2, var3);
         this.a(var1, Blocks.cQx.yz(), 3, 2, 1, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfy.yP()), 3, 3, 1, var3);
         this.a(var1, Blocks.cQx.yz(), 2, 2, 1, var3);
         this.a(var1, Blocks.cQx.yz(), 1, 1, 1, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfy.yP()), 1, 2, 1, var3);
         this.a(var1, Blocks.cQx.yz(), 1, 1, 2, var3);
         this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfy.yP()), 1, 1, 3, var3);
         return true;
      }
   }
}
