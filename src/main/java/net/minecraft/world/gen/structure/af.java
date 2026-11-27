package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class af extends y {
   private final List<w> dUl = Lists.newLinkedList();

   public af() {
   }

   public af(int var1, Random var2, int var3, int var4) {
      super(var1);
      this.dTY = new w(var3, 50, var4, var3 + 7 + var2.nextInt(6), 54 + var2.nextInt(6), var4 + 7 + var2.nextInt(6));
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      int var4 = this.azE();
      int var5 = this.dTY.azy() - 3 - 1;
      if (var5 <= 0) {
         var5 = 1;
      }

      int var6 = 0;
      boolean var7 = false;

      while (var6 < this.dTY.azx()) {
         var6 += var3.nextInt(this.dTY.azx());
         if (var6 + 3 > this.dTY.azx()) {
            break;
         }

         y var8 = ab.a(var1, var2, var3, this.dTY.dTR + var6, this.dTY.dTS + var3.nextInt(var5) + 1, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4);
         if (var8 != null) {
            w var9 = var8.azD();
            this.dUl.add(new w(var9.dTR, var9.dTS, this.dTY.dTT, var9.dTU, var9.dTV, this.dTY.dTT + 1));
         }

         var6 += 4;
      }

      var6 = 0;

      while (var6 < this.dTY.azx()) {
         var6 += var3.nextInt(this.dTY.azx());
         if (var6 + 3 > this.dTY.azx()) {
            break;
         }

         y var17 = ab.a(var1, var2, var3, this.dTY.dTR + var6, this.dTY.dTS + var3.nextInt(var5) + 1, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4);
         if (var17 != null) {
            w var20 = var17.azD();
            this.dUl.add(new w(var20.dTR, var20.dTS, this.dTY.dTW - 1, var20.dTU, var20.dTV, this.dTY.dTW));
         }

         var6 += 4;
      }

      var6 = 0;

      while (var6 < this.dTY.azz()) {
         var6 += var3.nextInt(this.dTY.azz());
         if (var6 + 3 > this.dTY.azz()) {
            break;
         }

         y var18 = ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var3.nextInt(var5) + 1, this.dTY.dTT + var6, net.minecraft.util.ao.dzK, var4);
         if (var18 != null) {
            w var21 = var18.azD();
            this.dUl.add(new w(this.dTY.dTR, var21.dTS, var21.dTT, this.dTY.dTR + 1, var21.dTV, var21.dTW));
         }

         var6 += 4;
      }

      var6 = 0;

      while (var6 < this.dTY.azz()) {
         var6 += var3.nextInt(this.dTY.azz());
         if (var6 + 3 > this.dTY.azz()) {
            break;
         }

         y var19 = ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var3.nextInt(var5) + 1, this.dTY.dTT + var6, net.minecraft.util.ao.dzL, var4);
         if (var19 != null) {
            w var22 = var19.azD();
            this.dUl.add(new w(this.dTY.dTU - 1, var22.dTS, var22.dTT, this.dTY.dTU, var22.dTV, var22.dTW));
         }

         var6 += 4;
      }
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, this.dTY.dTR, this.dTY.dTS, this.dTY.dTT, this.dTY.dTU, this.dTY.dTS, this.dTY.dTW, Blocks.cOv.yz(), Blocks.cOs.yz(), true);
         this.a(
            var1,
            var3,
            this.dTY.dTR,
            this.dTY.dTS + 1,
            this.dTY.dTT,
            this.dTY.dTU,
            Math.min(this.dTY.dTS + 3, this.dTY.dTV),
            this.dTY.dTW,
            Blocks.cOs.yz(),
            Blocks.cOs.yz(),
            false
         );

         for (w var5 : this.dUl) {
            this.a(var1, var3, var5.dTR, var5.dTV - 2, var5.dTT, var5.dTU, var5.dTV, var5.dTW, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         this.a(var1, var3, this.dTY.dTR, this.dTY.dTS + 4, this.dTY.dTT, this.dTY.dTU, this.dTY.dTV, this.dTY.dTW, Blocks.cOs.yz(), false);
         return true;
      }
   }

   @Override
   public void ae(int var1, int var2, int var3) {
      super.ae(var1, var2, var3);

      for (w var5 : this.dUl) {
         var5.ad(var1, var2, var3);
      }
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (w var4 : this.dUl) {
         var2.a(var4.azB());
      }

      var1.b("Entrances", var2);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      net.minecraft.nbt.v var2 = var1.D("Entrances", 11);

      for (int var3 = 0; var3 < var2.afE(); var3++) {
         this.dUl.add(new w(var2.gj(var3)));
      }
   }
}
