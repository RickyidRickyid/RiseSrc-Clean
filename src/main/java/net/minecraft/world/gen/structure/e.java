package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockTripWireHook;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class e extends d {
   private boolean dTg;
   private boolean dTh;
   private boolean dTi;
   private boolean dTj;
   private static final List<net.minecraft.util.dg> dTk = Lists.newArrayList(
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
   private static final List<net.minecraft.util.dg> dTl = Lists.newArrayList(new net.minecraft.util.dg[]{new net.minecraft.util.dg(Items.cSA, 0, 2, 7, 30)});
   private static final f dTm = new f();

   public e() {
   }

   public e(Random var1, int var2, int var3) {
      super(var1, var2, 64, var3, 12, 10, 15);
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("placedMainChest", this.dTg);
      var1.o("placedHiddenChest", this.dTh);
      var1.o("placedTrap1", this.dTi);
      var1.o("placedTrap2", this.dTj);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dTg = var1.eR("placedMainChest");
      this.dTh = var1.eR("placedHiddenChest");
      this.dTi = var1.eR("placedTrap1");
      this.dTj = var1.eR("placedTrap2");
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (!this.a(var1, var3, 0)) {
         return false;
      } else {
         int var4 = this.g(Blocks.cPO, 3);
         int var5 = this.g(Blocks.cPO, 2);
         int var6 = this.g(Blocks.cPO, 0);
         int var7 = this.g(Blocks.cPO, 1);
         this.a(var1, var3, 0, -4, 0, this.dTc - 1, 0, this.dTe - 1, false, var2, dTm);
         this.a(var1, var3, 2, 1, 2, 9, 2, 2, false, var2, dTm);
         this.a(var1, var3, 2, 1, 12, 9, 2, 12, false, var2, dTm);
         this.a(var1, var3, 2, 1, 3, 2, 2, 11, false, var2, dTm);
         this.a(var1, var3, 9, 1, 3, 9, 2, 11, false, var2, dTm);
         this.a(var1, var3, 1, 3, 1, 10, 6, 1, false, var2, dTm);
         this.a(var1, var3, 1, 3, 13, 10, 6, 13, false, var2, dTm);
         this.a(var1, var3, 1, 3, 2, 1, 6, 12, false, var2, dTm);
         this.a(var1, var3, 10, 3, 2, 10, 6, 12, false, var2, dTm);
         this.a(var1, var3, 2, 3, 2, 9, 3, 12, false, var2, dTm);
         this.a(var1, var3, 2, 6, 2, 9, 6, 12, false, var2, dTm);
         this.a(var1, var3, 3, 7, 3, 8, 7, 11, false, var2, dTm);
         this.a(var1, var3, 4, 8, 4, 7, 8, 10, false, var2, dTm);
         this.a(var1, var3, 3, 1, 3, 8, 2, 11);
         this.a(var1, var3, 4, 3, 6, 7, 3, 9);
         this.a(var1, var3, 2, 4, 2, 9, 5, 12);
         this.a(var1, var3, 4, 6, 5, 7, 6, 9);
         this.a(var1, var3, 5, 7, 6, 6, 7, 8);
         this.a(var1, var3, 5, 1, 2, 6, 2, 2);
         this.a(var1, var3, 5, 2, 12, 6, 2, 12);
         this.a(var1, var3, 5, 5, 1, 6, 5, 1);
         this.a(var1, var3, 5, 5, 13, 6, 5, 13);
         this.a(var1, Blocks.cOs.yz(), 1, 5, 5, var3);
         this.a(var1, Blocks.cOs.yz(), 10, 5, 5, var3);
         this.a(var1, Blocks.cOs.yz(), 1, 5, 9, var3);
         this.a(var1, Blocks.cOs.yz(), 10, 5, 9, var3);

         for (byte var8 = 0; var8 <= 14; var8 += 14) {
            this.a(var1, var3, 2, 4, var8, 2, 5, var8, false, var2, dTm);
            this.a(var1, var3, 4, 4, var8, 4, 5, var8, false, var2, dTm);
            this.a(var1, var3, 7, 4, var8, 7, 5, var8, false, var2, dTm);
            this.a(var1, var3, 9, 4, var8, 9, 5, var8, false, var2, dTm);
         }

         this.a(var1, var3, 5, 6, 0, 6, 6, 0, false, var2, dTm);

         for (byte var10 = 0; var10 <= 11; var10 += 11) {
            for (byte var9 = 2; var9 <= 12; var9 += 2) {
               this.a(var1, var3, var10, 4, var9, var10, 5, var9, false, var2, dTm);
            }

            this.a(var1, var3, var10, 6, 5, var10, 6, 5, false, var2, dTm);
            this.a(var1, var3, var10, 6, 9, var10, 6, 9, false, var2, dTm);
         }

         this.a(var1, var3, 2, 7, 2, 2, 9, 2, false, var2, dTm);
         this.a(var1, var3, 9, 7, 2, 9, 9, 2, false, var2, dTm);
         this.a(var1, var3, 2, 7, 12, 2, 9, 12, false, var2, dTm);
         this.a(var1, var3, 9, 7, 12, 9, 9, 12, false, var2, dTm);
         this.a(var1, var3, 4, 9, 4, 4, 9, 4, false, var2, dTm);
         this.a(var1, var3, 7, 9, 4, 7, 9, 4, false, var2, dTm);
         this.a(var1, var3, 4, 9, 10, 4, 9, 10, false, var2, dTm);
         this.a(var1, var3, 7, 9, 10, 7, 9, 10, false, var2, dTm);
         this.a(var1, var3, 5, 9, 7, 6, 9, 7, false, var2, dTm);
         this.a(var1, Blocks.cPO.aM(var4), 5, 9, 6, var3);
         this.a(var1, Blocks.cPO.aM(var4), 6, 9, 6, var3);
         this.a(var1, Blocks.cPO.aM(var5), 5, 9, 8, var3);
         this.a(var1, Blocks.cPO.aM(var5), 6, 9, 8, var3);
         this.a(var1, Blocks.cPO.aM(var4), 4, 0, 0, var3);
         this.a(var1, Blocks.cPO.aM(var4), 5, 0, 0, var3);
         this.a(var1, Blocks.cPO.aM(var4), 6, 0, 0, var3);
         this.a(var1, Blocks.cPO.aM(var4), 7, 0, 0, var3);
         this.a(var1, Blocks.cPO.aM(var4), 4, 1, 8, var3);
         this.a(var1, Blocks.cPO.aM(var4), 4, 2, 9, var3);
         this.a(var1, Blocks.cPO.aM(var4), 4, 3, 10, var3);
         this.a(var1, Blocks.cPO.aM(var4), 7, 1, 8, var3);
         this.a(var1, Blocks.cPO.aM(var4), 7, 2, 9, var3);
         this.a(var1, Blocks.cPO.aM(var4), 7, 3, 10, var3);
         this.a(var1, var3, 4, 1, 9, 4, 1, 9, false, var2, dTm);
         this.a(var1, var3, 7, 1, 9, 7, 1, 9, false, var2, dTm);
         this.a(var1, var3, 4, 1, 10, 7, 2, 10, false, var2, dTm);
         this.a(var1, var3, 5, 4, 5, 6, 4, 5, false, var2, dTm);
         this.a(var1, Blocks.cPO.aM(var6), 4, 4, 5, var3);
         this.a(var1, Blocks.cPO.aM(var7), 7, 4, 5, var3);

         for (int var11 = 0; var11 < 4; var11++) {
            this.a(var1, Blocks.cPO.aM(var5), 5, 0 - var11, 6 + var11, var3);
            this.a(var1, Blocks.cPO.aM(var5), 6, 0 - var11, 6 + var11, var3);
            this.a(var1, var3, 5, 0 - var11, 7 + var11, 6, 0 - var11, 9 + var11);
         }

         this.a(var1, var3, 1, -3, 12, 10, -1, 13);
         this.a(var1, var3, 1, -3, 1, 3, -1, 13);
         this.a(var1, var3, 1, -3, 1, 9, -1, 5);

         for (byte var12 = 1; var12 <= 13; var12 += 2) {
            this.a(var1, var3, 1, -3, var12, 1, -2, var12, false, var2, dTm);
         }

         for (byte var13 = 2; var13 <= 12; var13 += 2) {
            this.a(var1, var3, 1, -1, var13, 3, -1, var13, false, var2, dTm);
         }

         this.a(var1, var3, 2, -2, 1, 5, -2, 1, false, var2, dTm);
         this.a(var1, var3, 7, -2, 1, 9, -2, 1, false, var2, dTm);
         this.a(var1, var3, 6, -3, 1, 6, -3, 1, false, var2, dTm);
         this.a(var1, var3, 6, -1, 1, 6, -1, 1, false, var2, dTm);
         this.a(var1, Blocks.cRj.aM(this.g(Blocks.cRj, net.minecraft.util.ao.dzL.atm())).a(BlockTripWireHook.bgx, true), 1, -3, 8, var3);
         this.a(var1, Blocks.cRj.aM(this.g(Blocks.cRj, net.minecraft.util.ao.dzK.atm())).a(BlockTripWireHook.bgx, true), 4, -3, 8, var3);
         this.a(var1, Blocks.cRk.yz().a(BlockTripWire.bgp, true), 2, -3, 8, var3);
         this.a(var1, Blocks.cRk.yz().a(BlockTripWire.bgp, true), 3, -3, 8, var3);
         this.a(var1, Blocks.cPx.yz(), 5, -3, 7, var3);
         this.a(var1, Blocks.cPx.yz(), 5, -3, 6, var3);
         this.a(var1, Blocks.cPx.yz(), 5, -3, 5, var3);
         this.a(var1, Blocks.cPx.yz(), 5, -3, 4, var3);
         this.a(var1, Blocks.cPx.yz(), 5, -3, 3, var3);
         this.a(var1, Blocks.cPx.yz(), 5, -3, 2, var3);
         this.a(var1, Blocks.cPx.yz(), 5, -3, 1, var3);
         this.a(var1, Blocks.cPx.yz(), 4, -3, 1, var3);
         this.a(var1, Blocks.cPq.yz(), 3, -3, 1, var3);
         if (!this.dTi) {
            this.dTi = this.a(var1, var3, var2, 3, -2, 1, net.minecraft.util.ao.dzI.PK(), dTl, 2);
         }

         this.a(var1, Blocks.cQF.aM(15), 3, -2, 2, var3);
         this.a(var1, Blocks.cRj.aM(this.g(Blocks.cRj, net.minecraft.util.ao.dzI.atm())).a(BlockTripWireHook.bgx, true), 7, -3, 1, var3);
         this.a(var1, Blocks.cRj.aM(this.g(Blocks.cRj, net.minecraft.util.ao.dzJ.atm())).a(BlockTripWireHook.bgx, true), 7, -3, 5, var3);
         this.a(var1, Blocks.cRk.yz().a(BlockTripWire.bgp, true), 7, -3, 2, var3);
         this.a(var1, Blocks.cRk.yz().a(BlockTripWire.bgp, true), 7, -3, 3, var3);
         this.a(var1, Blocks.cRk.yz().a(BlockTripWire.bgp, true), 7, -3, 4, var3);
         this.a(var1, Blocks.cPx.yz(), 8, -3, 6, var3);
         this.a(var1, Blocks.cPx.yz(), 9, -3, 6, var3);
         this.a(var1, Blocks.cPx.yz(), 9, -3, 5, var3);
         this.a(var1, Blocks.cPq.yz(), 9, -3, 4, var3);
         this.a(var1, Blocks.cPx.yz(), 9, -2, 4, var3);
         if (!this.dTj) {
            this.dTj = this.a(var1, var3, var2, 9, -2, 3, net.minecraft.util.ao.dzK.PK(), dTl, 2);
         }

         this.a(var1, Blocks.cQF.aM(15), 8, -1, 3, var3);
         this.a(var1, Blocks.cQF.aM(15), 8, -2, 3, var3);
         if (!this.dTg) {
            this.dTg = this.a(var1, var3, var2, 8, -3, 3, net.minecraft.util.dg.a(dTk, Items.cVx.f(var2)), 2 + var2.nextInt(5));
         }

         this.a(var1, Blocks.cPq.yz(), 9, -3, 2, var3);
         this.a(var1, Blocks.cPq.yz(), 8, -3, 1, var3);
         this.a(var1, Blocks.cPq.yz(), 4, -3, 5, var3);
         this.a(var1, Blocks.cPq.yz(), 5, -2, 5, var3);
         this.a(var1, Blocks.cPq.yz(), 5, -1, 5, var3);
         this.a(var1, Blocks.cPq.yz(), 6, -3, 5, var3);
         this.a(var1, Blocks.cPq.yz(), 7, -2, 5, var3);
         this.a(var1, Blocks.cPq.yz(), 7, -1, 5, var3);
         this.a(var1, Blocks.cPq.yz(), 8, -3, 5, var3);
         this.a(var1, var3, 9, -1, 1, 9, -1, 5, false, var2, dTm);
         this.a(var1, var3, 8, -3, 8, 10, -1, 10);
         this.a(var1, Blocks.cQx.aM(BlockStoneBrick.bfm), 8, -2, 11, var3);
         this.a(var1, Blocks.cQx.aM(BlockStoneBrick.bfm), 9, -2, 11, var3);
         this.a(var1, Blocks.cQx.aM(BlockStoneBrick.bfm), 10, -2, 11, var3);
         this.a(var1, Blocks.cPQ.aM(BlockLever.c(net.minecraft.util.ao.hy(this.g(Blocks.cPQ, net.minecraft.util.ao.dzI.PK())))), 8, -2, 12, var3);
         this.a(var1, Blocks.cPQ.aM(BlockLever.c(net.minecraft.util.ao.hy(this.g(Blocks.cPQ, net.minecraft.util.ao.dzI.PK())))), 9, -2, 12, var3);
         this.a(var1, Blocks.cPQ.aM(BlockLever.c(net.minecraft.util.ao.hy(this.g(Blocks.cPQ, net.minecraft.util.ao.dzI.PK())))), 10, -2, 12, var3);
         this.a(var1, var3, 8, -3, 8, 8, -3, 10, false, var2, dTm);
         this.a(var1, var3, 10, -3, 8, 10, -3, 10, false, var2, dTm);
         this.a(var1, Blocks.cPq.yz(), 10, -2, 9, var3);
         this.a(var1, Blocks.cPx.yz(), 8, -2, 9, var3);
         this.a(var1, Blocks.cPx.yz(), 8, -2, 10, var3);
         this.a(var1, Blocks.cPx.yz(), 10, -1, 9, var3);
         this.a(var1, Blocks.cOX.aM(net.minecraft.util.ao.dzH.PK()), 9, -2, 8, var3);
         this.a(var1, Blocks.cOX.aM(this.g(Blocks.cOX, net.minecraft.util.ao.dzK.PK())), 10, -2, 8, var3);
         this.a(var1, Blocks.cOX.aM(this.g(Blocks.cOX, net.minecraft.util.ao.dzK.PK())), 10, -1, 8, var3);
         this.a(var1, Blocks.cQt.aM(this.g(Blocks.cQt, net.minecraft.util.ao.dzI.atm())), 10, -2, 10, var3);
         if (!this.dTh) {
            this.dTh = this.a(var1, var3, var2, 9, -3, 10, net.minecraft.util.dg.a(dTk, Items.cVx.f(var2)), 2 + var2.nextInt(5));
         }

         return true;
      }
   }
}
