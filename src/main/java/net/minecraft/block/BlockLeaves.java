package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.g;
import net.minecraft.world.World;
import net.minecraft.world.c;
import net.minecraft.world.l;

public abstract class BlockLeaves extends BlockLeavesBase {
   public static final PropertyBool aZW = PropertyBool.cv("decayable");
   public static final PropertyBool aZX = PropertyBool.cv("check_decay");
   int[] aZY;
   protected int aZZ;
   protected boolean baa;

   public BlockLeaves() {
      super(Material.bhV, false);
      this.P(true);
      this.a(a.csW);
      this.L(0.2F);
      this.aN(1);
      this.a(aVz);
   }

   @Override
   public int yh() {
      return c.A(0.5, 1.0);
   }

   @Override
   public int e(IBlockState var1) {
      return c.avI();
   }

   @Override
   public int a(l var1, b var2, int var3) {
      return net.minecraft.world.biome.c.x(var1, var2);
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      boolean var4 = true;
      byte var5 = 2;
      int var6 = var2.xf();
      int var7 = var2.xg();
      int var8 = var2.xj();
      if (var1.e(new b(var6 - 2, var7 - 2, var8 - 2), new b(var6 + 2, var7 + 2, var8 + 2))) {
         for (int var9 = -1; var9 <= 1; var9++) {
            for (int var10 = -1; var10 <= 1; var10++) {
               for (int var11 = -1; var11 <= 1; var11++) {
                  b var12 = var2.C(var9, var10, var11);
                  IBlockState var13 = var1.L(var12);
                  if (var13.dg().xO() == Material.bhV && !var13.b(aZX)) {
                     var1.a(var12, var13.a(aZX, true), 4);
                  }
               }
            }
         }
      }
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM && var3.b(aZX) && var3.b(aZW)) {
         byte var5 = 4;
         byte var6 = 5;
         int var7 = var2.xf();
         int var8 = var2.xg();
         int var9 = var2.xj();
         byte var10 = 32;
         short var11 = 1024;
         byte var12 = 16;
         if (this.aZY == null) {
            this.aZY = new int[32768];
         }

         if (var1.e(new b(var7 - 5, var8 - 5, var9 - 5), new b(var7 + 5, var8 + 5, var9 + 5))) {
            g var13 = new g();

            for (int var14 = -4; var14 <= 4; var14++) {
               for (int var15 = -4; var15 <= 4; var15++) {
                  for (int var16 = -4; var16 <= 4; var16++) {
                     Block var17 = var1.L(var13.E(var7 + var14, var8 + var15, var9 + var16)).dg();
                     if (var17 != Blocks.cOJ && var17 != Blocks.cOK) {
                        if (var17.xO() == Material.bhV) {
                           this.aZY[(var14 + 16) * 1024 + (var15 + 16) * 32 + var16 + 16] = -2;
                        } else {
                           this.aZY[(var14 + 16) * 1024 + (var15 + 16) * 32 + var16 + 16] = -1;
                        }
                     } else {
                        this.aZY[(var14 + 16) * 1024 + (var15 + 16) * 32 + var16 + 16] = 0;
                     }
                  }
               }
            }

            for (int var19 = 1; var19 <= 4; var19++) {
               for (int var20 = -4; var20 <= 4; var20++) {
                  for (int var21 = -4; var21 <= 4; var21++) {
                     for (int var22 = -4; var22 <= 4; var22++) {
                        if (this.aZY[(var20 + 16) * 1024 + (var21 + 16) * 32 + var22 + 16] == var19 - 1) {
                           if (this.aZY[(var20 + 16 - 1) * 1024 + (var21 + 16) * 32 + var22 + 16] == -2) {
                              this.aZY[(var20 + 16 - 1) * 1024 + (var21 + 16) * 32 + var22 + 16] = var19;
                           }

                           if (this.aZY[(var20 + 16 + 1) * 1024 + (var21 + 16) * 32 + var22 + 16] == -2) {
                              this.aZY[(var20 + 16 + 1) * 1024 + (var21 + 16) * 32 + var22 + 16] = var19;
                           }

                           if (this.aZY[(var20 + 16) * 1024 + (var21 + 16 - 1) * 32 + var22 + 16] == -2) {
                              this.aZY[(var20 + 16) * 1024 + (var21 + 16 - 1) * 32 + var22 + 16] = var19;
                           }

                           if (this.aZY[(var20 + 16) * 1024 + (var21 + 16 + 1) * 32 + var22 + 16] == -2) {
                              this.aZY[(var20 + 16) * 1024 + (var21 + 16 + 1) * 32 + var22 + 16] = var19;
                           }

                           if (this.aZY[(var20 + 16) * 1024 + (var21 + 16) * 32 + (var22 + 16 - 1)] == -2) {
                              this.aZY[(var20 + 16) * 1024 + (var21 + 16) * 32 + (var22 + 16 - 1)] = var19;
                           }

                           if (this.aZY[(var20 + 16) * 1024 + (var21 + 16) * 32 + var22 + 16 + 1] == -2) {
                              this.aZY[(var20 + 16) * 1024 + (var21 + 16) * 32 + var22 + 16 + 1] = var19;
                           }
                        }
                     }
                  }
               }
            }
         }

         int var18 = this.aZY[16912];
         if (var18 >= 0) {
            var1.a(var2, var3.a(aZX, false), 4);
         } else {
            this.J(var1, var2);
         }
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      if (var1.be(var2.arJ()) && !World.v(var1, var2.arK()) && var4.nextInt(15) == 1) {
         double var5 = (double)((float)var2.xf() + var4.nextFloat());
         double var7 = (double)var2.xg() - 0.05;
         double var9 = (double)((float)var2.xj() + var4.nextFloat());
         var1.a(as.dAE, var5, var7, var9, 0.0, 0.0, 0.0);
      }
   }

   private void J(World var1, b var2) {
      this.a(var1, var2, var1.L(var2), 0);
      var1.aL(var2);
   }

   @Override
   public int a(Random var1) {
      return var1.nextInt(20) == 0 ? 1 : 0;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(Blocks.cOy);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      if (!var1.dGM) {
         int var6 = this.l(var3);
         if (var5 > 0) {
            var6 -= 2 << var5;
            if (var6 < 10) {
               var6 = 10;
            }
         }

         if (var1.dGA.nextInt(var6) == 0) {
            Item var7 = this.a(var3, var1.dGA, var5);
            a(var1, var2, new ItemStack(var7, 1, this.d(var3)));
         }

         var6 = 200;
         if (var5 > 0) {
            var6 -= 10 << var5;
            if (var6 < 40) {
               var6 = 40;
            }
         }

         this.e(var1, var2, var3, var6);
      }
   }

   protected void e(World var1, b var2, IBlockState var3, int var4) {
   }

   protected int l(IBlockState var1) {
      return 20;
   }

   @Override
   public boolean xX() {
      return !this.bab;
   }

   public void Q(boolean var1) {
      this.baa = var1;
      this.bab = var1;
      this.aZZ = var1 ? 0 : 1;
   }

   @Override
   public av ya() {
      return this.baa ? av.dBm : av.dBl;
   }

   @Override
   public boolean xR() {
      return false;
   }

   public abstract BlockPlanks$EnumType aZ(int var1);
}
