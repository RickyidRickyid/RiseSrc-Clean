package net.minecraft.command;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.util.bt;
import net.minecraft.world.World;

class aj {
   double crL;
   double crM;

   aj() {
   }

   aj(double var1, double var3) {
      this.crL = var1;
      this.crM = var3;
   }

   double a(aj var1) {
      double var2 = this.crL - var1.crL;
      double var4 = this.crM - var1.crM;
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   void Tc() {
      double var1 = (double)this.Td();
      this.crL /= var1;
      this.crM /= var1;
   }

   float Td() {
      return bt.aG(this.crL * this.crL + this.crM * this.crM);
   }

   public void b(aj var1) {
      this.crL = this.crL - var1.crL;
      this.crM = this.crM - var1.crM;
   }

   public boolean j(double var1, double var3, double var5, double var7) {
      boolean var9 = false;
      if (this.crL < var1) {
         this.crL = var1;
         var9 = true;
      } else if (this.crL > var5) {
         this.crL = var5;
         var9 = true;
      }

      if (this.crM < var3) {
         this.crM = var3;
         var9 = true;
      } else if (this.crM > var7) {
         this.crM = var7;
         var9 = true;
      }

      return var9;
   }

   public int f(World var1) {
      net.minecraft.util.b var2 = new net.minecraft.util.b(this.crL, 256.0, this.crM);

      while (var2.xg() > 0) {
         var2 = var2.arK();
         if (var1.L(var2).dg().xO() != Material.bhM) {
            return var2.xg() + 1;
         }
      }

      return 257;
   }

   public boolean g(World var1) {
      net.minecraft.util.b var2 = new net.minecraft.util.b(this.crL, 256.0, this.crM);

      while (var2.xg() > 0) {
         var2 = var2.arK();
         Material var3 = var1.L(var2).dg().xO();
         if (var3 != Material.bhM) {
            return !var3.Ah() && var3 != Material.bia;
         }
      }

      return false;
   }

   public void a(Random var1, double var2, double var4, double var6, double var8) {
      this.crL = bt.b(var1, var2, var6);
      this.crM = bt.b(var1, var4, var8);
   }
}
