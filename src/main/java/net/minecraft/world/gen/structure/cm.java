package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cm extends cv {
   private boolean dUC;

   public cm() {
   }

   public cm(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Mob", this.dUC);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dUC = var1.eR("Mob");
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      if (var1 != null) {
         ((cr)var1).dVF = this;
      }
   }

   public static cm r(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -4, -1, 0, 11, 8, 16, var5);
      return e(var7) && y.a(var0, var7) == null ? new cm(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      this.a(var1, var3, 0, 0, 0, 10, 7, 15, false, var2, cc.dVm);
      this.a(var1, var2, var3, cw.dVM, 4, 1, 0);
      int var4 = 6;
      this.a(var1, var3, 1, var4, 1, 1, var4, 14, false, var2, cc.dVm);
      this.a(var1, var3, 9, var4, 1, 9, var4, 14, false, var2, cc.dVm);
      this.a(var1, var3, 2, var4, 1, 8, var4, 2, false, var2, cc.dVm);
      this.a(var1, var3, 2, var4, 14, 8, var4, 14, false, var2, cc.dVm);
      this.a(var1, var3, 1, 1, 1, 2, 1, 4, false, var2, cc.dVm);
      this.a(var1, var3, 8, 1, 1, 9, 1, 4, false, var2, cc.dVm);
      this.a(var1, var3, 1, 1, 1, 1, 1, 3, Blocks.cOC.yz(), Blocks.cOC.yz(), false);
      this.a(var1, var3, 9, 1, 1, 9, 1, 3, Blocks.cOC.yz(), Blocks.cOC.yz(), false);
      this.a(var1, var3, 3, 1, 8, 7, 1, 12, false, var2, cc.dVm);
      this.a(var1, var3, 4, 1, 9, 6, 1, 11, Blocks.cOC.yz(), Blocks.cOC.yz(), false);

      for (byte var5 = 3; var5 < 14; var5 += 2) {
         this.a(var1, var3, 0, 3, var5, 0, 4, var5, Blocks.cQA.yz(), Blocks.cQA.yz(), false);
         this.a(var1, var3, 10, 3, var5, 10, 4, var5, Blocks.cQA.yz(), Blocks.cQA.yz(), false);
      }

      for (byte var13 = 2; var13 < 9; var13 += 2) {
         this.a(var1, var3, var13, 3, 15, var13, 4, 15, Blocks.cQA.yz(), Blocks.cQA.yz(), false);
      }

      int var14 = this.g(Blocks.cQN, 3);
      this.a(var1, var3, 4, 1, 5, 6, 1, 7, false, var2, cc.dVm);
      this.a(var1, var3, 4, 2, 6, 6, 2, 7, false, var2, cc.dVm);
      this.a(var1, var3, 4, 3, 7, 6, 3, 7, false, var2, cc.dVm);

      for (int var6 = 4; var6 <= 6; var6++) {
         this.a(var1, Blocks.cQN.aM(var14), var6, 1, 4, var3);
         this.a(var1, Blocks.cQN.aM(var14), var6, 2, 5, var3);
         this.a(var1, Blocks.cQN.aM(var14), var6, 3, 6, var3);
      }

      int var15 = net.minecraft.util.ao.dzI.atm();
      int var7 = net.minecraft.util.ao.dzJ.atm();
      int var8 = net.minecraft.util.ao.dzL.atm();
      int var9 = net.minecraft.util.ao.dzK.atm();
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzJ:
               var15 = net.minecraft.util.ao.dzJ.atm();
               var7 = net.minecraft.util.ao.dzI.atm();
               break;
            case dzK:
               var15 = net.minecraft.util.ao.dzK.atm();
               var7 = net.minecraft.util.ao.dzL.atm();
               var8 = net.minecraft.util.ao.dzJ.atm();
               var9 = net.minecraft.util.ao.dzI.atm();
               break;
            case dzL:
               var15 = net.minecraft.util.ao.dzL.atm();
               var7 = net.minecraft.util.ao.dzK.atm();
               var8 = net.minecraft.util.ao.dzJ.atm();
               var9 = net.minecraft.util.ao.dzI.atm();
         }
      }

      this.a(var1, Blocks.cQY.aM(var15).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 4, 3, 8, var3);
      this.a(var1, Blocks.cQY.aM(var15).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 5, 3, 8, var3);
      this.a(var1, Blocks.cQY.aM(var15).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 6, 3, 8, var3);
      this.a(var1, Blocks.cQY.aM(var7).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 4, 3, 12, var3);
      this.a(var1, Blocks.cQY.aM(var7).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 5, 3, 12, var3);
      this.a(var1, Blocks.cQY.aM(var7).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 6, 3, 12, var3);
      this.a(var1, Blocks.cQY.aM(var8).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 3, 3, 9, var3);
      this.a(var1, Blocks.cQY.aM(var8).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 3, 3, 10, var3);
      this.a(var1, Blocks.cQY.aM(var8).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 3, 3, 11, var3);
      this.a(var1, Blocks.cQY.aM(var9).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 7, 3, 9, var3);
      this.a(var1, Blocks.cQY.aM(var9).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 7, 3, 10, var3);
      this.a(var1, Blocks.cQY.aM(var9).a(BlockEndPortalFrame.aXT, var2.nextFloat() > 0.9F), 7, 3, 11, var3);
      if (!this.dUC) {
         var4 = this.iH(3);
         net.minecraft.util.b var10 = new net.minecraft.util.b(this.bp(5, 6), var4, this.bq(5, 6));
         if (var3.k(var10)) {
            this.dUC = true;
            var1.a(var10, Blocks.cPu.yz(), 2);
            net.minecraft.tileentity.d var11 = var1.K(var10);
            if (var11 instanceof net.minecraft.tileentity.ab) {
               ((net.minecraft.tileentity.ab)var11).aru().fY("Silverfish");
            }
         }
      }

      return true;
   }
}
