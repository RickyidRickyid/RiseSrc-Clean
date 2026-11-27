package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockTripWire extends Block {
   public static final PropertyBool bgn = PropertyBool.cv("powered");
   public static final PropertyBool bgo = PropertyBool.cv("suspended");
   public static final PropertyBool bgp = PropertyBool.cv("attached");
   public static final PropertyBool bgq = PropertyBool.cv("disarmed");
   public static final PropertyBool bgr = PropertyBool.cv("north");
   public static final PropertyBool bgs = PropertyBool.cv("east");
   public static final PropertyBool bgt = PropertyBool.cv("south");
   public static final PropertyBool bgu = PropertyBool.cv("west");

   public BlockTripWire() {
      super(Material.bic);
      this.h(this.aWe.AE().a(bgn, false).a(bgo, false).a(bgp, false).a(bgq, false).a(bgr, false).a(bgs, false).a(bgt, false).a(bgu, false));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.15625F, 1.0F);
      this.P(true);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      return var1.a(bgr, c(var2, var3, var1, ao.dzI))
         .a(bgs, c(var2, var3, var1, ao.dzL))
         .a(bgt, c(var2, var3, var1, ao.dzJ))
         .a(bgu, c(var2, var3, var1, ao.dzK));
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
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
   public av ya() {
      return av.dBo;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cSZ;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cSZ;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      boolean var5 = var3.b(bgo);
      boolean var6 = !World.v(var1, var2.arK());
      if (var5 != var6) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
      }
   }

   @Override
   public void c(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      boolean var4 = var3.b(bgp);
      boolean var5 = var3.b(bgo);
      if (!var5) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.09375F, 1.0F);
      } else if (!var4) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      } else {
         this.a(0.0F, 0.0625F, 0.0F, 1.0F, 0.15625F, 1.0F);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      var3 = var3.a(bgo, !World.v(var1, var2.arK()));
      var1.a(var2, var3, 3);
      this.L(var1, var2, var3);
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      this.L(var1, var2, var3.a(bgn, true));
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      if (!var1.dGM && var4.acA() != null && var4.acA().bP() == Items.cUy) {
         var1.a(var2, var3.a(bgq, true), 4);
      }
   }

   private void L(World var1, b var2, IBlockState var3) {
      for (ao var7 : new ao[]{ao.dzJ, ao.dzK}) {
         for (int var8 = 1; var8 < 42; var8++) {
            b var9 = var2.d(var7, var8);
            IBlockState var10 = var1.L(var9);
            if (var10.dg() == Blocks.cRj) {
               if (var10.b(BlockTripWireHook.bgv) == var7.ato()) {
                  Blocks.cRj.a(var1, var9, var10, false, true, var8, var3);
               }
               break;
            }

            if (var10.dg() != Blocks.cRk) {
               break;
            }
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      if (!var1.dGM && !var3.b(bgn)) {
         this.X(var1, var2);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Random var4) {
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM && var1.L(var2).b(bgn)) {
         this.X(var1, var2);
      }
   }

   private void X(World var1, b var2) {
      IBlockState var3 = var1.L(var2);
      boolean var4 = var3.b(bgn);
      boolean var5 = false;
      List var6 = var1.b(
         null,
         new AxisAlignedBB(
            (double)var2.xf() + this.aVT,
            (double)var2.xg() + this.aVU,
            (double)var2.xj() + this.aVV,
            (double)var2.xf() + this.aVW,
            (double)var2.xg() + this.aVX,
            (double)var2.xj() + this.aVY
         )
      );
      if (!var6.isEmpty()) {
         for (Entity var8 : var6) {
            if (!var8.UV()) {
               var5 = true;
               break;
            }
         }
      }

      if (var5 != var4) {
         var3 = var3.a(bgn, var5);
         var1.a(var2, var3, 3);
         this.L(var1, var2, var3);
      }

      if (var5) {
         var1.a(var2, this, this.c(var1));
      }
   }

   public static boolean c(l var0, b var1, IBlockState var2, ao var3) {
      b var4 = var1.x(var3);
      IBlockState var5 = var0.L(var4);
      Block var6 = var5.dg();
      if (var6 == Blocks.cRj) {
         ao var9 = var3.ato();
         return var5.b(BlockTripWireHook.bgv) == var9;
      } else if (var6 == Blocks.cRk) {
         boolean var7 = var2.b(bgo);
         boolean var8 = var5.b(bgo);
         return var7 == var8;
      } else {
         return false;
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bgn, (var1 & 1) > 0).a(bgo, (var1 & 2) > 0).a(bgp, (var1 & 4) > 0).a(bgq, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      byte var2 = 0;
      if (var1.b(bgn)) {
         var2 |= 1;
      }

      if (var1.b(bgo)) {
         var2 |= 2;
      }

      if (var1.b(bgp)) {
         var2 |= 4;
      }

      if (var1.b(bgq)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bgn, bgo, bgp, bgq, bgr, bgs, bgu, bgt);
   }
}
