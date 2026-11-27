package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockSandStone$EnumType;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class c extends d {
   private final boolean[] dTa = new boolean[4];
   private static final List<net.minecraft.util.dg> dTb = Lists.newArrayList(
      new net.minecraft.util.dg[]{
         new net.minecraft.util.dg(Items.cSC, 0, 1, 3, 3),
         new net.minecraft.util.dg(Items.cSD, 0, 1, 5, 10),
         new net.minecraft.util.dg(Items.cSE, 0, 2, 7, 15),
         new net.minecraft.util.dg(Items.cVi, 0, 1, 3, 2),
         new net.minecraft.util.dg(Items.cUr, 0, 4, 6, 20),
         new net.minecraft.util.dg(Items.cUN, 0, 3, 7, 16),
         new net.minecraft.util.dg(Items.cTU, 0, 1, 1, 3),
         new net.minecraft.util.dg(Items.cVE, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cVF, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cVG, 0, 1, 1, 1)
      }
   );

   public c() {
   }

   public c(Random var1, int var2, int var3) {
      super(var1, var2, 64, var3, 21, 15, 21);
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("hasPlacedChest0", this.dTa[0]);
      var1.o("hasPlacedChest1", this.dTa[1]);
      var1.o("hasPlacedChest2", this.dTa[2]);
      var1.o("hasPlacedChest3", this.dTa[3]);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dTa[0] = var1.eR("hasPlacedChest0");
      this.dTa[1] = var1.eR("hasPlacedChest1");
      this.dTa[2] = var1.eR("hasPlacedChest2");
      this.dTa[3] = var1.eR("hasPlacedChest3");
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, -4, 0, this.dTc - 1, 0, this.dTe - 1, Blocks.cOS.yz(), Blocks.cOS.yz(), false);

      for (int var4 = 1; var4 <= 9; var4++) {
         this.a(var1, var3, var4, var4, var4, this.dTc - 1 - var4, var4, this.dTe - 1 - var4, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
         this.a(var1, var3, var4 + 1, var4, var4 + 1, this.dTc - 2 - var4, var4, this.dTe - 2 - var4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      }

      for (int var14 = 0; var14 < this.dTc; var14++) {
         for (int var5 = 0; var5 < this.dTe; var5++) {
            byte var6 = -5;
            this.b(var1, Blocks.cOS.yz(), var14, -5, var5, var3);
         }
      }

      int var15 = this.g(Blocks.cRg, 3);
      int var16 = this.g(Blocks.cRg, 2);
      int var17 = this.g(Blocks.cRg, 0);
      int var7 = this.g(Blocks.cRg, 1);
      int var8 = ~net.minecraft.item.b.cXT.aea() & 15;
      int var9 = ~net.minecraft.item.b.cYd.aea() & 15;
      this.a(var1, var3, 0, 0, 0, 4, 9, 4, Blocks.cOS.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 1, 10, 1, 3, 10, 3, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, Blocks.cRg.aM(var15), 2, 10, 0, var3);
      this.a(var1, Blocks.cRg.aM(var16), 2, 10, 4, var3);
      this.a(var1, Blocks.cRg.aM(var17), 0, 10, 2, var3);
      this.a(var1, Blocks.cRg.aM(var7), 4, 10, 2, var3);
      this.a(var1, var3, this.dTc - 5, 0, 0, this.dTc - 1, 9, 4, Blocks.cOS.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, this.dTc - 4, 10, 1, this.dTc - 2, 10, 3, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, Blocks.cRg.aM(var15), this.dTc - 3, 10, 0, var3);
      this.a(var1, Blocks.cRg.aM(var16), this.dTc - 3, 10, 4, var3);
      this.a(var1, Blocks.cRg.aM(var17), this.dTc - 5, 10, 2, var3);
      this.a(var1, Blocks.cRg.aM(var7), this.dTc - 1, 10, 2, var3);
      this.a(var1, var3, 8, 0, 0, 12, 4, 4, Blocks.cOS.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 9, 1, 0, 11, 3, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 9, 1, 1, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 9, 2, 1, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 9, 3, 1, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 10, 3, 1, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 11, 3, 1, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 11, 2, 1, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 11, 1, 1, var3);
      this.a(var1, var3, 4, 1, 1, 8, 3, 3, Blocks.cOS.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 4, 1, 2, 8, 2, 2, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 12, 1, 1, 16, 3, 3, Blocks.cOS.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 12, 1, 2, 16, 2, 2, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 5, 4, 5, this.dTc - 6, 4, this.dTe - 6, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, 9, 4, 9, 11, 4, 11, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 8, 1, 8, 8, 3, 8, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), false);
      this.a(var1, var3, 12, 1, 8, 12, 3, 8, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), false);
      this.a(var1, var3, 8, 1, 12, 8, 3, 12, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), false);
      this.a(var1, var3, 12, 1, 12, 12, 3, 12, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), false);
      this.a(var1, var3, 1, 1, 5, 4, 4, 11, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, this.dTc - 5, 1, 5, this.dTc - 2, 4, 11, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, 6, 7, 9, 6, 7, 11, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, this.dTc - 7, 7, 9, this.dTc - 7, 7, 11, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, 5, 5, 9, 5, 7, 11, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), false);
      this.a(
         var1,
         var3,
         this.dTc - 6,
         5,
         9,
         this.dTc - 6,
         7,
         11,
         Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()),
         Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()),
         false
      );
      this.a(var1, Blocks.cOs.yz(), 5, 5, 10, var3);
      this.a(var1, Blocks.cOs.yz(), 5, 6, 10, var3);
      this.a(var1, Blocks.cOs.yz(), 6, 6, 10, var3);
      this.a(var1, Blocks.cOs.yz(), this.dTc - 6, 5, 10, var3);
      this.a(var1, Blocks.cOs.yz(), this.dTc - 6, 6, 10, var3);
      this.a(var1, Blocks.cOs.yz(), this.dTc - 7, 6, 10, var3);
      this.a(var1, var3, 2, 4, 4, 2, 6, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, this.dTc - 3, 4, 4, this.dTc - 3, 6, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, Blocks.cRg.aM(var15), 2, 4, 5, var3);
      this.a(var1, Blocks.cRg.aM(var15), 2, 3, 4, var3);
      this.a(var1, Blocks.cRg.aM(var15), this.dTc - 3, 4, 5, var3);
      this.a(var1, Blocks.cRg.aM(var15), this.dTc - 3, 3, 4, var3);
      this.a(var1, var3, 1, 1, 3, 2, 2, 3, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, this.dTc - 3, 1, 3, this.dTc - 2, 2, 3, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, Blocks.cRg.yz(), 1, 1, 2, var3);
      this.a(var1, Blocks.cRg.yz(), this.dTc - 2, 1, 2, var3);
      this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfz.yP()), 1, 2, 2, var3);
      this.a(var1, Blocks.cPm.aM(BlockStoneSlab$EnumType.bfz.yP()), this.dTc - 2, 2, 2, var3);
      this.a(var1, Blocks.cRg.aM(var7), 2, 1, 2, var3);
      this.a(var1, Blocks.cRg.aM(var17), this.dTc - 3, 1, 2, var3);
      this.a(var1, var3, 4, 3, 5, 4, 3, 18, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, this.dTc - 5, 3, 5, this.dTc - 5, 3, 17, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, 3, 1, 5, 4, 2, 16, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, this.dTc - 6, 1, 5, this.dTc - 5, 2, 16, Blocks.cOs.yz(), Blocks.cOs.yz(), false);

      for (byte var10 = 5; var10 <= 17; var10 += 2) {
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 4, 1, var10, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), 4, 2, var10, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), this.dTc - 5, 1, var10, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), this.dTc - 5, 2, var10, var3);
      }

      this.a(var1, Blocks.cRM.aM(var8), 10, 0, 7, var3);
      this.a(var1, Blocks.cRM.aM(var8), 10, 0, 8, var3);
      this.a(var1, Blocks.cRM.aM(var8), 9, 0, 9, var3);
      this.a(var1, Blocks.cRM.aM(var8), 11, 0, 9, var3);
      this.a(var1, Blocks.cRM.aM(var8), 8, 0, 10, var3);
      this.a(var1, Blocks.cRM.aM(var8), 12, 0, 10, var3);
      this.a(var1, Blocks.cRM.aM(var8), 7, 0, 10, var3);
      this.a(var1, Blocks.cRM.aM(var8), 13, 0, 10, var3);
      this.a(var1, Blocks.cRM.aM(var8), 9, 0, 11, var3);
      this.a(var1, Blocks.cRM.aM(var8), 11, 0, 11, var3);
      this.a(var1, Blocks.cRM.aM(var8), 10, 0, 12, var3);
      this.a(var1, Blocks.cRM.aM(var8), 10, 0, 13, var3);
      this.a(var1, Blocks.cRM.aM(var9), 10, 0, 10, var3);

      for (int var18 = 0; var18 <= this.dTc - 1; var18 += this.dTc - 1) {
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 2, 1, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 2, 2, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 2, 3, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 3, 1, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 3, 2, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 3, 3, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 4, 1, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), var18, 4, 2, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 4, 3, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 5, 1, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 5, 2, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 5, 3, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 6, 1, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), var18, 6, 2, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 6, 3, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 7, 1, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 7, 2, var3);
         this.a(var1, Blocks.cRM.aM(var8), var18, 7, 3, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 8, 1, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 8, 2, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var18, 8, 3, var3);
      }

      for (int var19 = 2; var19 <= this.dTc - 3; var19 += this.dTc - 3 - 2) {
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19 - 1, 2, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19, 2, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19 + 1, 2, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19 - 1, 3, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19, 3, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19 + 1, 3, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19 - 1, 4, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), var19, 4, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19 + 1, 4, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19 - 1, 5, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19, 5, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19 + 1, 5, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19 - 1, 6, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), var19, 6, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19 + 1, 6, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19 - 1, 7, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19, 7, 0, var3);
         this.a(var1, Blocks.cRM.aM(var8), var19 + 1, 7, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19 - 1, 8, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19, 8, 0, var3);
         this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), var19 + 1, 8, 0, var3);
      }

      this.a(var1, var3, 8, 4, 0, 12, 6, 0, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), false);
      this.a(var1, Blocks.cOs.yz(), 8, 6, 0, var3);
      this.a(var1, Blocks.cOs.yz(), 12, 6, 0, var3);
      this.a(var1, Blocks.cRM.aM(var8), 9, 5, 0, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), 10, 5, 0, var3);
      this.a(var1, Blocks.cRM.aM(var8), 11, 5, 0, var3);
      this.a(var1, var3, 8, -14, 8, 12, -11, 12, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), false);
      this.a(var1, var3, 8, -10, 8, 12, -10, 12, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), false);
      this.a(var1, var3, 8, -9, 8, 12, -9, 12, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), false);
      this.a(var1, var3, 8, -8, 8, 12, -1, 12, Blocks.cOS.yz(), Blocks.cOS.yz(), false);
      this.a(var1, var3, 9, -11, 9, 11, -1, 11, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, Blocks.cPR.yz(), 10, -11, 10, var3);
      this.a(var1, var3, 9, -13, 9, 11, -13, 11, Blocks.cPo.yz(), Blocks.cOs.yz(), false);
      this.a(var1, Blocks.cOs.yz(), 8, -11, 10, var3);
      this.a(var1, Blocks.cOs.yz(), 8, -10, 10, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), 7, -10, 10, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 7, -11, 10, var3);
      this.a(var1, Blocks.cOs.yz(), 12, -11, 10, var3);
      this.a(var1, Blocks.cOs.yz(), 12, -10, 10, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), 13, -10, 10, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 13, -11, 10, var3);
      this.a(var1, Blocks.cOs.yz(), 10, -11, 8, var3);
      this.a(var1, Blocks.cOs.yz(), 10, -10, 8, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), 10, -10, 7, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 10, -11, 7, var3);
      this.a(var1, Blocks.cOs.yz(), 10, -11, 12, var3);
      this.a(var1, Blocks.cOs.yz(), 10, -10, 12, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdK.yP()), 10, -10, 13, var3);
      this.a(var1, Blocks.cOS.aM(BlockSandStone$EnumType.bdL.yP()), 10, -11, 13, var3);

      for (net.minecraft.util.ao var11 : net.minecraft.util.ar.dAj) {
         if (!this.dTa[var11.atm()]) {
            int var12 = var11.att() * 2;
            int var13 = var11.atv() * 2;
            this.dTa[var11.atm()] = this.a(var1, var3, var2, 10 + var12, -11, 10 + var13, net.minecraft.util.dg.a(dTb, Items.cVx.f(var2)), 2 + var2.nextInt(5));
         }
      }

      return true;
   }
}
