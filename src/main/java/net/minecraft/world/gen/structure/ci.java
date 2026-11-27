package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ci extends cv {
   private boolean dVr;
   private boolean dVs;
   private boolean dVt;
   private boolean dVu;

   public ci() {
   }

   public ci(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
      this.dVr = var2.nextBoolean();
      this.dVs = var2.nextBoolean();
      this.dVt = var2.nextBoolean();
      this.dVu = var2.nextInt(3) > 0;
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("leftLow", this.dVr);
      var1.o("leftHigh", this.dVs);
      var1.o("rightLow", this.dVt);
      var1.o("rightHigh", this.dVu);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVr = var1.eR("leftLow");
      this.dVs = var1.eR("leftHigh");
      this.dVt = var1.eR("rightLow");
      this.dVu = var1.eR("rightHigh");
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      int var4 = 3;
      int var5 = 5;
      if (this.dTZ == net.minecraft.util.ao.dzK || this.dTZ == net.minecraft.util.ao.dzI) {
         var4 = 8 - var4;
         var5 = 8 - var5;
      }

      this.a((cr)var1, var2, var3, 5, 1);
      if (this.dVr) {
         this.b((cr)var1, var2, var3, var4, 1);
      }

      if (this.dVs) {
         this.b((cr)var1, var2, var3, var5, 7);
      }

      if (this.dVt) {
         this.c((cr)var1, var2, var3, var4, 1);
      }

      if (this.dVu) {
         this.c((cr)var1, var2, var3, var5, 7);
      }
   }

   public static ci o(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -4, -3, 0, 10, 9, 11, var5);
      return e(var7) && y.a(var0, var7) == null ? new ci(var6, var1, var7, var5) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 0, 0, 9, 8, 10, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 4, 3, 0);
         if (this.dVr) {
            this.a(var1, var3, 0, 3, 1, 0, 5, 3, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         if (this.dVt) {
            this.a(var1, var3, 9, 3, 1, 9, 5, 3, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         if (this.dVs) {
            this.a(var1, var3, 0, 5, 7, 0, 7, 9, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         if (this.dVu) {
            this.a(var1, var3, 9, 5, 7, 9, 7, 9, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         this.a(var1, var3, 5, 1, 10, 7, 3, 10, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         this.a(var1, var3, 1, 2, 1, 8, 2, 6, false, var2, cc.dVm);
         this.a(var1, var3, 4, 1, 5, 4, 4, 9, false, var2, cc.dVm);
         this.a(var1, var3, 8, 1, 5, 8, 4, 9, false, var2, cc.dVm);
         this.a(var1, var3, 1, 4, 7, 3, 4, 9, false, var2, cc.dVm);
         this.a(var1, var3, 1, 3, 5, 3, 3, 6, false, var2, cc.dVm);
         this.a(var1, var3, 1, 3, 4, 3, 3, 4, Blocks.cPm.yz(), Blocks.cPm.yz(), false);
         this.a(var1, var3, 1, 4, 6, 3, 4, 6, Blocks.cPm.yz(), Blocks.cPm.yz(), false);
         this.a(var1, var3, 5, 1, 7, 7, 1, 8, false, var2, cc.dVm);
         this.a(var1, var3, 5, 1, 9, 7, 1, 9, Blocks.cPm.yz(), Blocks.cPm.yz(), false);
         this.a(var1, var3, 5, 2, 7, 7, 2, 7, Blocks.cPm.yz(), Blocks.cPm.yz(), false);
         this.a(var1, var3, 4, 5, 7, 4, 5, 9, Blocks.cPm.yz(), Blocks.cPm.yz(), false);
         this.a(var1, var3, 8, 5, 7, 8, 5, 9, Blocks.cPm.yz(), Blocks.cPm.yz(), false);
         this.a(var1, var3, 5, 5, 7, 7, 5, 9, Blocks.cPl.yz(), Blocks.cPl.yz(), false);
         this.a(var1, Blocks.cPs.yz(), 6, 5, 6, var3);
         return true;
      }
   }
}
