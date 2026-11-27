package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockFlowerPot$EnumFlowerType;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class g extends d {
   private boolean dTn;

   public g() {
   }

   public g(Random var1, int var2, int var3) {
      super(var1, var2, 64, var3, 7, 7, 9);
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Witch", this.dTn);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dTn = var1.eR("Witch");
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (!this.a(var1, var3, 0)) {
         return false;
      } else {
         this.a(var1, var3, 1, 1, 1, 5, 1, 7, Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), false);
         this.a(var1, var3, 1, 4, 2, 5, 4, 7, Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), false);
         this.a(var1, var3, 2, 1, 0, 4, 1, 0, Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), false);
         this.a(var1, var3, 2, 2, 2, 3, 3, 2, Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), false);
         this.a(var1, var3, 1, 2, 3, 1, 3, 6, Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), false);
         this.a(var1, var3, 5, 2, 3, 5, 3, 6, Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), false);
         this.a(var1, var3, 2, 2, 7, 4, 3, 7, Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), Blocks.cOx.aM(BlockPlanks$EnumType.bbi.yP()), false);
         this.a(var1, var3, 1, 0, 2, 1, 3, 2, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
         this.a(var1, var3, 5, 0, 2, 5, 3, 2, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
         this.a(var1, var3, 1, 0, 7, 1, 3, 7, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
         this.a(var1, var3, 5, 0, 7, 5, 3, 7, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
         this.a(var1, Blocks.cQg.yz(), 2, 3, 2, var3);
         this.a(var1, Blocks.cQg.yz(), 3, 3, 7, var3);
         this.a(var1, Blocks.cOs.yz(), 1, 3, 4, var3);
         this.a(var1, Blocks.cOs.yz(), 5, 3, 4, var3);
         this.a(var1, Blocks.cOs.yz(), 5, 3, 5, var3);
         this.a(var1, Blocks.cRs.yz().a(BlockFlowerPot.aYQ, BlockFlowerPot$EnumFlowerType.aZk), 1, 3, 5, var3);
         this.a(var1, Blocks.cPA.yz(), 3, 2, 6, var3);
         this.a(var1, Blocks.cQW.yz(), 4, 2, 6, var3);
         this.a(var1, Blocks.cQg.yz(), 1, 2, 1, var3);
         this.a(var1, Blocks.cQg.yz(), 5, 2, 1, var3);
         int var4 = this.g(Blocks.cPv, 3);
         int var5 = this.g(Blocks.cPv, 1);
         int var6 = this.g(Blocks.cPv, 0);
         int var7 = this.g(Blocks.cPv, 2);
         this.a(var1, var3, 0, 4, 1, 6, 4, 1, Blocks.cRm.aM(var4), Blocks.cRm.aM(var4), false);
         this.a(var1, var3, 0, 4, 2, 0, 4, 7, Blocks.cRm.aM(var6), Blocks.cRm.aM(var6), false);
         this.a(var1, var3, 6, 4, 2, 6, 4, 7, Blocks.cRm.aM(var5), Blocks.cRm.aM(var5), false);
         this.a(var1, var3, 0, 4, 8, 6, 4, 8, Blocks.cRm.aM(var7), Blocks.cRm.aM(var7), false);

         for (byte var8 = 2; var8 <= 7; var8 += 5) {
            for (byte var9 = 1; var9 <= 5; var9 += 4) {
               this.b(var1, Blocks.cOJ.yz(), var9, -1, var8, var3);
            }
         }

         if (!this.dTn) {
            int var12 = this.bp(2, 5);
            int var13 = this.iH(2);
            int var10 = this.bq(2, 5);
            if (var3.k(new net.minecraft.util.b(var12, var13, var10))) {
               this.dTn = true;
               net.minecraft.entity.monster.at var11 = new net.minecraft.entity.monster.at(var1);
               var11.b((double)var12 + 0.5, (double)var13, (double)var10 + 0.5, 0.0F, 0.0F);
               var11.a(var1.bg(new net.minecraft.util.b(var12, var13, var10)), null);
               var1.H(var11);
            }
         }

         return true;
      }
   }
}
