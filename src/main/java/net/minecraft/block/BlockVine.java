package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.c;
import net.minecraft.world.l;

public class BlockVine extends Block {
   public static final PropertyBool bgA = PropertyBool.cv("up");
   public static final PropertyBool bgB = PropertyBool.cv("north");
   public static final PropertyBool bgC = PropertyBool.cv("east");
   public static final PropertyBool bgD = PropertyBool.cv("south");
   public static final PropertyBool bgE = PropertyBool.cv("west");
   public static final PropertyBool[] bgF = new PropertyBool[]{bgA, bgB, bgD, bgE, bgC};

   public BlockVine() {
      super(Material.bhX);
      this.h(this.aWe.AE().a(bgA, false).a(bgB, false).a(bgC, false).a(bgD, false).a(bgE, false));
      this.P(true);
      this.a(a.csW);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      return var1.a(bgA, var2.L(var3.arJ()).dg().xP());
   }

   @Override
   public void yj() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean a(World var1, b var2) {
      return true;
   }

   @Override
   public void c(l var1, b var2) {
      float var3 = 0.0625F;
      float var4 = 1.0F;
      float var5 = 1.0F;
      float var6 = 1.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      float var9 = 0.0F;
      boolean var10 = false;
      if (var1.L(var2).b(bgE)) {
         var7 = Math.max(var7, 0.0625F);
         var4 = 0.0F;
         var5 = 0.0F;
         var8 = 1.0F;
         var6 = 0.0F;
         var9 = 1.0F;
         var10 = true;
      }

      if (var1.L(var2).b(bgC)) {
         var4 = Math.min(var4, 0.9375F);
         var7 = 1.0F;
         var5 = 0.0F;
         var8 = 1.0F;
         var6 = 0.0F;
         var9 = 1.0F;
         var10 = true;
      }

      if (var1.L(var2).b(bgB)) {
         var9 = Math.max(var9, 0.0625F);
         var6 = 0.0F;
         var4 = 0.0F;
         var7 = 1.0F;
         var5 = 0.0F;
         var8 = 1.0F;
         var10 = true;
      }

      if (var1.L(var2).b(bgD)) {
         var6 = Math.min(var6, 0.9375F);
         var9 = 1.0F;
         var4 = 0.0F;
         var7 = 1.0F;
         var5 = 0.0F;
         var8 = 1.0F;
         var10 = true;
      }

      if (!var10 && this.w(var1.L(var2.arJ()).dg())) {
         var5 = Math.min(var5, 0.9375F);
         var8 = 1.0F;
         var4 = 0.0F;
         var7 = 1.0F;
         var6 = 0.0F;
         var9 = 1.0F;
      }

      this.a(var4, var5, var6, var7, var8, var9);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public boolean a(World var1, b var2, ao var3) {
      switch (var3) {
         case dzH:
            return this.w(var1.L(var2.arJ()).dg());
         case dzI:
         case dzJ:
         case dzL:
         case dzK:
            return this.w(var1.L(var2.x(var3.ato())).dg());
         default:
            return false;
      }
   }

   private boolean w(Block var1) {
      return var1.xS() && var1.aWb.Ak();
   }

   private boolean M(World var1, b var2, IBlockState var3) {
      IBlockState var4 = var3;

      for (ao var6 : ar.dAj) {
         PropertyBool var7 = e(var6);
         if (var3.b(var7) && !this.w(var1.L(var2.x(var6)).dg())) {
            IBlockState var8 = var1.L(var2.arJ());
            if (var8.dg() != this || !var8.b(var7)) {
               var3 = var3.a(var7, false);
            }
         }
      }

      if (z(var3) == 0) {
         return false;
      } else {
         if (var4 != var3) {
            var1.a(var2, var3, 2);
         }

         return true;
      }
   }

   @Override
   public int yh() {
      return c.avI();
   }

   @Override
   public int e(IBlockState var1) {
      return c.avI();
   }

   @Override
   public int a(l var1, b var2, int var3) {
      return var1.aF(var2).bk(var2);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!var1.dGM && !this.M(var1, var2, var3)) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM && var1.dGA.nextInt(4) == 0) {
         byte var5 = 4;
         int var6 = 5;
         boolean var7 = false;

         label182:
         for (int var8 = -4; var8 <= 4; var8++) {
            for (int var9 = -4; var9 <= 4; var9++) {
               for (int var10 = -1; var10 <= 1; var10++) {
                  if (var1.L(var2.C(var8, var10, var9)).dg() == this) {
                     if (--var6 <= 0) {
                        var7 = true;
                        break label182;
                     }
                  }
               }
            }
         }

         ao var18 = ao.g(var4);
         b var19 = var2.arJ();
         if (var18 == ao.dzH && var2.xg() < 255 && var1.aG(var19)) {
            if (!var7) {
               IBlockState var22 = var3;

               for (ao var26 : ar.dAj) {
                  if (var4.nextBoolean() || !this.w(var1.L(var19.x(var26)).dg())) {
                     var22 = var22.a(e(var26), false);
                  }
               }

               if (var22.b(bgB) || var22.b(bgC) || var22.b(bgD) || var22.b(bgE)) {
                  var1.a(var19, var22, 2);
               }
            }
         } else if (!var18.atx().atB() || var3.b(e(var18))) {
            if (var2.xg() > 1) {
               b var21 = var2.arK();
               IBlockState var23 = var1.L(var21);
               Block var25 = var23.dg();
               if (var25.aWb == Material.bhM) {
                  IBlockState var27 = var3;

                  for (ao var31 : ar.dAj) {
                     if (var4.nextBoolean()) {
                        var27 = var27.a(e(var31), false);
                     }
                  }

                  if (var27.b(bgB) || var27.b(bgC) || var27.b(bgD) || var27.b(bgE)) {
                     var1.a(var21, var27, 2);
                  }
               } else if (var25 == this) {
                  IBlockState var28 = var23;

                  for (ao var32 : ar.dAj) {
                     PropertyBool var33 = e(var32);
                     if (var4.nextBoolean() && var3.b(var33)) {
                        var28 = var28.a(var33, true);
                     }
                  }

                  if (var28.b(bgB) || var28.b(bgC) || var28.b(bgD) || var28.b(bgE)) {
                     var1.a(var21, var28, 2);
                  }
               }
            }
         } else if (!var7) {
            b var20 = var2.x(var18);
            Block var11 = var1.L(var20).dg();
            if (var11.aWb == Material.bhM) {
               ao var12 = var18.atp();
               ao var13 = var18.ats();
               boolean var14 = var3.b(e(var12));
               boolean var15 = var3.b(e(var13));
               b var16 = var20.x(var12);
               b var17 = var20.x(var13);
               if (var14 && this.w(var1.L(var16).dg())) {
                  var1.a(var20, this.yz().a(e(var12), true), 2);
               } else if (var15 && this.w(var1.L(var17).dg())) {
                  var1.a(var20, this.yz().a(e(var13), true), 2);
               } else if (var14 && var1.aG(var16) && this.w(var1.L(var2.x(var12)).dg())) {
                  var1.a(var16, this.yz().a(e(var18.ato()), true), 2);
               } else if (var15 && var1.aG(var17) && this.w(var1.L(var2.x(var13)).dg())) {
                  var1.a(var17, this.yz().a(e(var18.ato()), true), 2);
               } else if (this.w(var1.L(var20.arJ()).dg())) {
                  var1.a(var20, this.yz(), 2);
               }
            } else if (var11.aWb.isOpaque() && var11.xS()) {
               var1.a(var2, var3.a(e(var18), true), 2);
            }
         }
      }
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      IBlockState var9 = this.yz().a(bgA, false).a(bgB, false).a(bgC, false).a(bgD, false).a(bgE, false);
      return var3.atx().atB() ? var9.a(e(var3.ato()), true) : var9;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, d var5) {
      if (!var1.dGM && var2.acA() != null && var2.acA().bP() == Items.cUy) {
         var2.a(n.dtS[Block.i(this)]);
         a(var1, var3, new ItemStack(Blocks.cQF, 1, 0));
      } else {
         super.a(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bgD, (var1 & 1) > 0).a(bgE, (var1 & 2) > 0).a(bgB, (var1 & 4) > 0).a(bgC, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      byte var2 = 0;
      if (var1.b(bgD)) {
         var2 |= 1;
      }

      if (var1.b(bgE)) {
         var2 |= 2;
      }

      if (var1.b(bgB)) {
         var2 |= 4;
      }

      if (var1.b(bgC)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bgA, bgB, bgC, bgD, bgE);
   }

   public static PropertyBool e(ao var0) {
      switch (var0) {
         case dzH:
            return bgA;
         case dzI:
            return bgB;
         case dzJ:
            return bgD;
         case dzL:
            return bgC;
         case dzK:
            return bgE;
         default:
            throw new IllegalArgumentException(var0 + " is an invalid choice");
      }
   }

   public static int z(IBlockState var0) {
      int var1 = 0;

      for (PropertyBool var5 : bgF) {
         if (var0.b(var5)) {
            var1++;
         }
      }

      return var1;
   }
}
