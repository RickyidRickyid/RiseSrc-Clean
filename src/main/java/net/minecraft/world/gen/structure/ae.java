package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ae extends y {
   private net.minecraft.util.ao dUj;
   private boolean dUk;

   public ae() {
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      var1.o("tf", this.dUk);
      var1.B("D", this.dUj.atm());
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      this.dUk = var1.eR("tf");
      this.dUj = net.minecraft.util.ao.hz(var1.eJ("D"));
   }

   public ae(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dUj = var4;
      this.dTY = var3;
      this.dUk = var3.azy() > 3;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static w b(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5) {
      w var6 = new w(var2, var3, var4, var2, var3 + 2, var4);
      if (var1.nextInt(4) == 0) {
         var6.dTV += 4;
      }

      switch (ac.dUe[var5.ordinal()]) {
         case 1:
            var6.dTR = var2 - 1;
            var6.dTU = var2 + 3;
            var6.dTT = var4 - 4;
            break;
         case 2:
            var6.dTR = var2 - 1;
            var6.dTU = var2 + 3;
            var6.dTW = var4 + 4;
            break;
         case 3:
            var6.dTR = var2 - 4;
            var6.dTT = var4 - 1;
            var6.dTW = var4 + 3;
            break;
         case 4:
            var6.dTU = var2 + 4;
            var6.dTT = var4 - 1;
            var6.dTW = var4 + 3;
      }

      return y.a(var0, var6) != null ? null : var6;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      int var4 = this.azE();
      switch (this.dUj) {
         case dzI:
            ab.a(var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTS, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4);
            ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS, this.dTY.dTT + 1, net.minecraft.util.ao.dzK, var4);
            ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS, this.dTY.dTT + 1, net.minecraft.util.ao.dzL, var4);
            break;
         case dzJ:
            ab.a(var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTS, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4);
            ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS, this.dTY.dTT + 1, net.minecraft.util.ao.dzK, var4);
            ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS, this.dTY.dTT + 1, net.minecraft.util.ao.dzL, var4);
            break;
         case dzK:
            ab.a(var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTS, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4);
            ab.a(var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTS, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4);
            ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS, this.dTY.dTT + 1, net.minecraft.util.ao.dzK, var4);
            break;
         case dzL:
            ab.a(var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTS, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4);
            ab.a(var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTS, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4);
            ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS, this.dTY.dTT + 1, net.minecraft.util.ao.dzL, var4);
      }

      if (this.dUk) {
         if (var3.nextBoolean()) {
            ab.a(var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTS + 3 + 1, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4);
         }

         if (var3.nextBoolean()) {
            ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + 3 + 1, this.dTY.dTT + 1, net.minecraft.util.ao.dzK, var4);
         }

         if (var3.nextBoolean()) {
            ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + 3 + 1, this.dTY.dTT + 1, net.minecraft.util.ao.dzL, var4);
         }

         if (var3.nextBoolean()) {
            ab.a(var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTS + 3 + 1, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4);
         }
      }
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         if (this.dUk) {
            this.a(
               var1,
               var3,
               this.dTY.dTR + 1,
               this.dTY.dTS,
               this.dTY.dTT,
               this.dTY.dTU - 1,
               this.dTY.dTS + 3 - 1,
               this.dTY.dTW,
               Blocks.cOs.yz(),
               Blocks.cOs.yz(),
               false
            );
            this.a(
               var1,
               var3,
               this.dTY.dTR,
               this.dTY.dTS,
               this.dTY.dTT + 1,
               this.dTY.dTU,
               this.dTY.dTS + 3 - 1,
               this.dTY.dTW - 1,
               Blocks.cOs.yz(),
               Blocks.cOs.yz(),
               false
            );
            this.a(
               var1,
               var3,
               this.dTY.dTR + 1,
               this.dTY.dTV - 2,
               this.dTY.dTT,
               this.dTY.dTU - 1,
               this.dTY.dTV,
               this.dTY.dTW,
               Blocks.cOs.yz(),
               Blocks.cOs.yz(),
               false
            );
            this.a(
               var1,
               var3,
               this.dTY.dTR,
               this.dTY.dTV - 2,
               this.dTY.dTT + 1,
               this.dTY.dTU,
               this.dTY.dTV,
               this.dTY.dTW - 1,
               Blocks.cOs.yz(),
               Blocks.cOs.yz(),
               false
            );
            this.a(
               var1,
               var3,
               this.dTY.dTR + 1,
               this.dTY.dTS + 3,
               this.dTY.dTT + 1,
               this.dTY.dTU - 1,
               this.dTY.dTS + 3,
               this.dTY.dTW - 1,
               Blocks.cOs.yz(),
               Blocks.cOs.yz(),
               false
            );
         } else {
            this.a(
               var1, var3, this.dTY.dTR + 1, this.dTY.dTS, this.dTY.dTT, this.dTY.dTU - 1, this.dTY.dTV, this.dTY.dTW, Blocks.cOs.yz(), Blocks.cOs.yz(), false
            );
            this.a(
               var1, var3, this.dTY.dTR, this.dTY.dTS, this.dTY.dTT + 1, this.dTY.dTU, this.dTY.dTV, this.dTY.dTW - 1, Blocks.cOs.yz(), Blocks.cOs.yz(), false
            );
         }

         this.a(
            var1,
            var3,
            this.dTY.dTR + 1,
            this.dTY.dTS,
            this.dTY.dTT + 1,
            this.dTY.dTR + 1,
            this.dTY.dTV,
            this.dTY.dTT + 1,
            Blocks.cOx.yz(),
            Blocks.cOs.yz(),
            false
         );
         this.a(
            var1,
            var3,
            this.dTY.dTR + 1,
            this.dTY.dTS,
            this.dTY.dTW - 1,
            this.dTY.dTR + 1,
            this.dTY.dTV,
            this.dTY.dTW - 1,
            Blocks.cOx.yz(),
            Blocks.cOs.yz(),
            false
         );
         this.a(
            var1,
            var3,
            this.dTY.dTU - 1,
            this.dTY.dTS,
            this.dTY.dTT + 1,
            this.dTY.dTU - 1,
            this.dTY.dTV,
            this.dTY.dTT + 1,
            Blocks.cOx.yz(),
            Blocks.cOs.yz(),
            false
         );
         this.a(
            var1,
            var3,
            this.dTY.dTU - 1,
            this.dTY.dTS,
            this.dTY.dTW - 1,
            this.dTY.dTU - 1,
            this.dTY.dTV,
            this.dTY.dTW - 1,
            Blocks.cOx.yz(),
            Blocks.cOs.yz(),
            false
         );

         for (int var4 = this.dTY.dTR; var4 <= this.dTY.dTU; var4++) {
            for (int var5 = this.dTY.dTT; var5 <= this.dTY.dTW; var5++) {
               if (this.a(var1, var4, this.dTY.dTS - 1, var5, var3).dg().xO() == Material.bhM) {
                  this.a(var1, Blocks.cOx.yz(), var4, this.dTY.dTS - 1, var5, var3);
               }
            }
         }

         return true;
      }
   }
}
