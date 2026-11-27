package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class da extends dm {
   private Block dVQ;
   private Block dVR;
   private Block dVS;
   private Block dVT;

   public da() {
   }

   public da(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
      this.dVQ = this.p(var3);
      this.dVR = this.p(var3);
      this.dVS = this.p(var3);
      this.dVT = this.p(var3);
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.B("CA", Block.aVt.z(this.dVQ));
      var1.B("CB", Block.aVt.z(this.dVR));
      var1.B("CC", Block.aVt.z(this.dVS));
      var1.B("CD", Block.aVt.z(this.dVT));
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVQ = Block.aK(var1.eJ("CA"));
      this.dVR = Block.aK(var1.eJ("CB"));
      this.dVS = Block.aK(var1.eJ("CC"));
      this.dVT = Block.aK(var1.eJ("CD"));
   }

   private Block p(Random var1) {
      switch (var1.nextInt(5)) {
         case 0:
            return Blocks.cRt;
         case 1:
            return Blocks.cRu;
         default:
            return Blocks.cPB;
      }
   }

   public static da e(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      w var8 = w.a(var3, var4, var5, 0, 0, 0, 13, 4, 9, var6);
      return f(var8) && y.a(var1, var8) == null ? new da(var0, var7, var2, var8, var6) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dWh < 0) {
         this.dWh = this.b(var1, var3);
         if (this.dWh < 0) {
            return true;
         }

         this.dTY.ad(0, this.dWh - this.dTY.dTV + 4 - 1, 0);
      }

      this.a(var1, var3, 0, 1, 0, 12, 4, 8, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 1, 0, 1, 2, 0, 7, Blocks.cPC.yz(), Blocks.cPC.yz(), false);
      this.a(var1, var3, 4, 0, 1, 5, 0, 7, Blocks.cPC.yz(), Blocks.cPC.yz(), false);
      this.a(var1, var3, 7, 0, 1, 8, 0, 7, Blocks.cPC.yz(), Blocks.cPC.yz(), false);
      this.a(var1, var3, 10, 0, 1, 11, 0, 7, Blocks.cPC.yz(), Blocks.cPC.yz(), false);
      this.a(var1, var3, 0, 0, 0, 0, 0, 8, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 6, 0, 0, 6, 0, 8, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 12, 0, 0, 12, 0, 8, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 1, 0, 0, 11, 0, 0, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 1, 0, 8, 11, 0, 8, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 3, 0, 1, 3, 0, 7, Blocks.cOB.yz(), Blocks.cOB.yz(), false);
      this.a(var1, var3, 9, 0, 1, 9, 0, 7, Blocks.cOB.yz(), Blocks.cOB.yz(), false);

      for (int var4 = 1; var4 <= 7; var4++) {
         this.a(var1, this.dVQ.aM(net.minecraft.util.bt.b(var2, 2, 7)), 1, 1, var4, var3);
         this.a(var1, this.dVQ.aM(net.minecraft.util.bt.b(var2, 2, 7)), 2, 1, var4, var3);
         this.a(var1, this.dVR.aM(net.minecraft.util.bt.b(var2, 2, 7)), 4, 1, var4, var3);
         this.a(var1, this.dVR.aM(net.minecraft.util.bt.b(var2, 2, 7)), 5, 1, var4, var3);
         this.a(var1, this.dVS.aM(net.minecraft.util.bt.b(var2, 2, 7)), 7, 1, var4, var3);
         this.a(var1, this.dVS.aM(net.minecraft.util.bt.b(var2, 2, 7)), 8, 1, var4, var3);
         this.a(var1, this.dVT.aM(net.minecraft.util.bt.b(var2, 2, 7)), 10, 1, var4, var3);
         this.a(var1, this.dVT.aM(net.minecraft.util.bt.b(var2, 2, 7)), 11, 1, var4, var3);
      }

      for (int var6 = 0; var6 < 9; var6++) {
         for (int var5 = 0; var5 < 13; var5++) {
            this.b(var1, var5, 4, var6, var3);
            this.b(var1, Blocks.cOv.yz(), var5, -1, var6, var3);
         }
      }

      return true;
   }
}
