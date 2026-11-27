package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

abstract class cv extends y {
   protected cw dVJ = cw.dVK;

   public cv() {
   }

   protected cv(int var1) {
      super(var1);
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      var1.R("EntryDoor", this.dVJ.name());
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      this.dVJ = cw.valueOf(var1.eN("EntryDoor"));
   }

   protected void a(World var1, Random var2, w var3, cw var4, int var5, int var6, int var7) {
      switch (var4) {
         case dVK:
         default:
            this.a(var1, var3, var5, var6, var7, var5 + 3 - 1, var6 + 3 - 1, var7, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
            break;
         case dVL:
            this.a(var1, Blocks.cQx.yz(), var5, var6, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5, var6 + 1, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5 + 1, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5 + 2, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5 + 2, var6 + 1, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5 + 2, var6, var7, var3);
            this.a(var1, Blocks.cPG.yz(), var5 + 1, var6, var7, var3);
            this.a(var1, Blocks.cPG.aM(8), var5 + 1, var6 + 1, var7, var3);
            break;
         case dVM:
            this.a(var1, Blocks.cOs.yz(), var5 + 1, var6, var7, var3);
            this.a(var1, Blocks.cOs.yz(), var5 + 1, var6 + 1, var7, var3);
            this.a(var1, Blocks.cQA.yz(), var5, var6, var7, var3);
            this.a(var1, Blocks.cQA.yz(), var5, var6 + 1, var7, var3);
            this.a(var1, Blocks.cQA.yz(), var5, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQA.yz(), var5 + 1, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQA.yz(), var5 + 2, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQA.yz(), var5 + 2, var6 + 1, var7, var3);
            this.a(var1, Blocks.cQA.yz(), var5 + 2, var6, var7, var3);
            break;
         case dVN:
            this.a(var1, Blocks.cQx.yz(), var5, var6, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5, var6 + 1, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5 + 1, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5 + 2, var6 + 2, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5 + 2, var6 + 1, var7, var3);
            this.a(var1, Blocks.cQx.yz(), var5 + 2, var6, var7, var3);
            this.a(var1, Blocks.cPS.yz(), var5 + 1, var6, var7, var3);
            this.a(var1, Blocks.cPS.aM(8), var5 + 1, var6 + 1, var7, var3);
            this.a(var1, Blocks.cPY.aM(this.g(Blocks.cPY, 4)), var5 + 2, var6 + 1, var7 + 1, var3);
            this.a(var1, Blocks.cPY.aM(this.g(Blocks.cPY, 3)), var5 + 2, var6 + 1, var7 - 1, var3);
      }
   }

   protected cw o(Random var1) {
      int var2 = var1.nextInt(5);
      switch (var2) {
         case 0:
         case 1:
         default:
            return cw.dVK;
         case 2:
            return cw.dVL;
         case 3:
            return cw.dVM;
         case 4:
            return cw.dVN;
      }
   }

   protected y a(cr var1, List<y> var2, Random var3, int var4, int var5) {
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzJ:
               return cc.b(var1, var2, var3, this.dTY.dTR + var4, this.dTY.dTS + var5, this.dTY.dTW + 1, this.dTZ, this.azE());
            case dzK:
               return cc.b(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var5, this.dTY.dTT + var4, this.dTZ, this.azE());
            case dzL:
               return cc.b(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var5, this.dTY.dTT + var4, this.dTZ, this.azE());
            case dzI:
               return cc.b(var1, var2, var3, this.dTY.dTR + var4, this.dTY.dTS + var5, this.dTY.dTT - 1, this.dTZ, this.azE());
         }
      }

      return null;
   }

   protected y b(cr var1, List<y> var2, Random var3, int var4, int var5) {
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzJ:
               return cc.b(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzK, this.azE());
            case dzK:
               return cc.b(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE());
            case dzL:
               return cc.b(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE());
            case dzI:
               return cc.b(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzK, this.azE());
         }
      }

      return null;
   }

   protected y c(cr var1, List<y> var2, Random var3, int var4, int var5) {
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzJ:
               return cc.b(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzL, this.azE());
            case dzK:
               return cc.b(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE());
            case dzL:
               return cc.b(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE());
            case dzI:
               return cc.b(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzL, this.azE());
         }
      }

      return null;
   }

   protected static boolean e(w var0) {
      return var0 != null && var0.dTS > 10;
   }
}
