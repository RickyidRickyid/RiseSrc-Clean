package net.minecraft.world.gen.feature;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockLog$EnumAxis;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class c extends a {
   private Random tc;
   private World jH;
   private net.minecraft.util.b dRi = net.minecraft.util.b.dxd;
   int dRj;
   int height;
   double dRk = 0.618;
   double dRl = 0.381;
   double dRm = 1.0;
   double dRn = 1.0;
   int dRo = 1;
   int dRp = 12;
   int dRq = 4;
   List<d> dRr;

   public c(boolean var1) {
      super(var1);
   }

   void azf() {
      this.height = (int)((double)this.dRj * this.dRk);
      if (this.height >= this.dRj) {
         this.height = this.dRj - 1;
      }

      int var1 = (int)(1.382 + Math.pow(this.dRn * (double)this.dRj / 13.0, 2.0));
      if (var1 < 1) {
         var1 = 1;
      }

      int var2 = this.dRi.xg() + this.height;
      int var3 = this.dRj - this.dRq;
      this.dRr = Lists.newArrayList();
      this.dRr.add(new d(this.dRi.hq(var3), var2));

      for (; var3 >= 0; var3--) {
         float var4 = this.iy(var3);
         if (var4 >= 0.0F) {
            for (int var5 = 0; var5 < var1; var5++) {
               double var6 = this.dRm * (double)var4 * ((double)this.tc.nextFloat() + 0.328);
               double var8 = (double)(this.tc.nextFloat() * 2.0F) * Math.PI;
               double var10 = var6 * Math.sin(var8) + 0.5;
               double var12 = var6 * Math.cos(var8) + 0.5;
               net.minecraft.util.b var14 = this.dRi.ai(var10, (double)(var3 - 1), var12);
               net.minecraft.util.b var15 = var14.hq(this.dRq);
               if (this.h(var14, var15) == -1) {
                  int var16 = this.dRi.xf() - var14.xf();
                  int var17 = this.dRi.xj() - var14.xj();
                  double var18 = (double)var14.xg() - Math.sqrt((double)(var16 * var16 + var17 * var17)) * this.dRl;
                  int var20 = var18 > (double)var2 ? var2 : (int)var18;
                  net.minecraft.util.b var21 = new net.minecraft.util.b(this.dRi.xf(), var20, this.dRi.xj());
                  if (this.h(var21, var14) == -1) {
                     this.dRr.add(new d(var14, var21.xg()));
                  }
               }
            }
         }
      }
   }

   void a(net.minecraft.util.b var1, float var2, IBlockState var3) {
      int var4 = (int)((double)var2 + 0.618);

      for (int var5 = -var4; var5 <= var4; var5++) {
         for (int var6 = -var4; var6 <= var4; var6++) {
            if (Math.pow((double)Math.abs(var5) + 0.5, 2.0) + Math.pow((double)Math.abs(var6) + 0.5, 2.0) <= (double)(var2 * var2)) {
               net.minecraft.util.b var7 = var1.C(var5, 0, var6);
               Material var8 = this.jH.L(var7).dg().xO();
               if (var8 == Material.bhM || var8 == Material.bhV) {
                  this.N(this.jH, var7, var3);
               }
            }
         }
      }
   }

   float iy(int var1) {
      if ((float)var1 < (float)this.dRj * 0.3F) {
         return -1.0F;
      } else {
         float var2 = (float)this.dRj / 2.0F;
         float var3 = var2 - (float)var1;
         float var4 = bt.bK(var2 * var2 - var3 * var3);
         if (var3 == 0.0F) {
            var4 = var2;
         } else if (Math.abs(var3) >= var2) {
            return 0.0F;
         }

         return var4 * 0.5F;
      }
   }

   float iz(int var1) {
      return var1 >= 0 && var1 < this.dRq ? (var1 != 0 && var1 != this.dRq - 1 ? 3.0F : 2.0F) : -1.0F;
   }

   void bs(net.minecraft.util.b var1) {
      for (int var2 = 0; var2 < this.dRq; var2++) {
         this.a(var1.hq(var2), this.iz(var2), Blocks.cOL.yz().a(BlockLeaves.aZX, false));
      }
   }

   void a(net.minecraft.util.b var1, net.minecraft.util.b var2, Block var3) {
      net.minecraft.util.b var4 = var2.C(-var1.xf(), -var1.xg(), -var1.xj());
      int var5 = this.bt(var4);
      float var6 = (float)var4.xf() / (float)var5;
      float var7 = (float)var4.xg() / (float)var5;
      float var8 = (float)var4.xj() / (float)var5;

      for (int var9 = 0; var9 <= var5; var9++) {
         net.minecraft.util.b var10 = var1.ai((double)(0.5F + (float)var9 * var6), (double)(0.5F + (float)var9 * var7), (double)(0.5F + (float)var9 * var8));
         BlockLog$EnumAxis var11 = this.g(var1, var10);
         this.N(this.jH, var10, var3.yz().a(BlockLog.bau, var11));
      }
   }

   private int bt(net.minecraft.util.b var1) {
      int var2 = bt.hN(var1.xf());
      int var3 = bt.hN(var1.xg());
      int var4 = bt.hN(var1.xj());
      return var4 > var2 && var4 > var3 ? var4 : (var3 > var2 ? var3 : var2);
   }

   private BlockLog$EnumAxis g(net.minecraft.util.b var1, net.minecraft.util.b var2) {
      BlockLog$EnumAxis var3 = BlockLog$EnumAxis.bax;
      int var4 = Math.abs(var2.xf() - var1.xf());
      int var5 = Math.abs(var2.xj() - var1.xj());
      int var6 = Math.max(var4, var5);
      if (var6 > 0) {
         if (var4 == var6) {
            var3 = BlockLog$EnumAxis.baw;
         } else if (var5 == var6) {
            var3 = BlockLog$EnumAxis.bay;
         }
      }

      return var3;
   }

   void azg() {
      for (d var2 : this.dRr) {
         this.bs(var2);
      }
   }

   boolean iA(int var1) {
      return (double)var1 >= (double)this.dRj * 0.2;
   }

   void azh() {
      net.minecraft.util.b var1 = this.dRi;
      net.minecraft.util.b var2 = this.dRi.hq(this.height);
      Block var3 = Blocks.cOJ;
      this.a(var1, var2, var3);
      if (this.dRo == 2) {
         this.a(var1.arO(), var2.arO(), var3);
         this.a(var1.arO().arM(), var2.arO().arM(), var3);
         this.a(var1.arM(), var2.arM(), var3);
      }
   }

   void azi() {
      for (d var2 : this.dRr) {
         int var3 = var2.azl();
         net.minecraft.util.b var4 = new net.minecraft.util.b(this.dRi.xf(), var3, this.dRi.xj());
         if (!var4.equals(var2) && this.iA(var3 - this.dRi.xg())) {
            this.a(var4, var2, Blocks.cOJ);
         }
      }
   }

   int h(net.minecraft.util.b var1, net.minecraft.util.b var2) {
      net.minecraft.util.b var3 = var2.C(-var1.xf(), -var1.xg(), -var1.xj());
      int var4 = this.bt(var3);
      float var5 = (float)var3.xf() / (float)var4;
      float var6 = (float)var3.xg() / (float)var4;
      float var7 = (float)var3.xj() / (float)var4;
      if (var4 == 0) {
         return -1;
      } else {
         for (int var8 = 0; var8 <= var4; var8++) {
            net.minecraft.util.b var9 = var1.ai((double)(0.5F + (float)var8 * var5), (double)(0.5F + (float)var8 * var6), (double)(0.5F + (float)var8 * var7));
            if (!this.L(this.jH.L(var9).dg())) {
               return var8;
            }
         }

         return -1;
      }
   }

   @Override
   public void azj() {
      this.dRq = 5;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      this.jH = var1;
      this.dRi = var3;
      this.tc = new Random(var2.nextLong());
      if (this.dRj == 0) {
         this.dRj = 5 + this.tc.nextInt(this.dRp);
      }

      if (!this.azk()) {
         return false;
      } else {
         this.azf();
         this.azg();
         this.azh();
         this.azi();
         return true;
      }
   }

   private boolean azk() {
      Block var1 = this.jH.L(this.dRi.arK()).dg();
      if (var1 != Blocks.cOv && var1 != Blocks.cOu && var1 != Blocks.cPC) {
         return false;
      } else {
         int var2 = this.h(this.dRi, this.dRi.hq(this.dRj - 1));
         if (var2 == -1) {
            return true;
         } else if (var2 < 6) {
            return false;
         } else {
            this.dRj = var2;
            return true;
         }
      }
   }
}
