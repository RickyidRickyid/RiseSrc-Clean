package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.a;
import net.minecraft.dispenser.c;
import net.minecraft.dispenser.e;
import net.minecraft.dispenser.h;
import net.minecraft.dispenser.i;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ah;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.s;
import net.minecraft.tileentity.t;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.ch;
import net.minecraft.world.World;

public class BlockDispenser extends BlockContainer {
   public static final PropertyDirection aXl = PropertyDirection.cw("facing");
   public static final PropertyBool aXm = PropertyBool.cv("triggered");
   public static final ch<Item, c> aXn = new ch<>(new a());
   protected Random tc = new Random();

   protected BlockDispenser() {
      super(Material.bhQ);
      this.h(this.aWe.AE().a(aXl, ao.dzI).a(aXm, false));
      this.a(net.minecraft.creativetab.a.csX);
   }

   @Override
   public int c(World var1) {
      return 4;
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      super.c(var1, var2, var3);
      this.m(var1, var2, var3);
   }

   private void m(World var1, b var2, IBlockState var3) {
      if (!var1.dGM) {
         ao var4 = var3.b(aXl);
         boolean var5 = var1.L(var2.arL()).dg().isFullBlock();
         boolean var6 = var1.L(var2.arM()).dg().isFullBlock();
         if (var4 == ao.dzI && var5 && !var6) {
            var4 = ao.dzJ;
         } else if (var4 == ao.dzJ && var6 && !var5) {
            var4 = ao.dzI;
         } else {
            boolean var7 = var1.L(var2.arN()).dg().isFullBlock();
            boolean var8 = var1.L(var2.arO()).dg().isFullBlock();
            if (var4 == ao.dzK && var7 && !var8) {
               var4 = ao.dzL;
            } else if (var4 == ao.dzL && var8 && !var7) {
               var4 = ao.dzK;
            }
         }

         var1.a(var2, var3.a(aXl, var4).a(aXm, false), 2);
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         d var9 = var1.K(var2);
         if (var9 instanceof s) {
            var4.a((ab)((s)var9));
            if (var9 instanceof t) {
               var4.a(n.dtF);
            } else {
               var4.a(n.dtH);
            }
         }

         return true;
      }
   }

   protected void x(World var1, b var2) {
      BlockSourceImpl var3 = new BlockSourceImpl(var1, var2);
      s var4 = var3.zT();
      if (var4 != null) {
         int var5 = var4.ari();
         if (var5 < 0) {
            var1.e(1001, var2, 0);
         } else {
            ItemStack var6 = var4.fi(var5);
            c var7 = this.D(var6);
            if (var7 != c.cto) {
               ItemStack var8 = var7.a(var3, var6);
               var4.g(var5, var8.dap <= 0 ? null : var8);
            }
         }
      }
   }

   protected c D(ItemStack var1) {
      return aXn.w(var1 == null ? null : var1.bP());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      boolean var5 = var1.bb(var2) || var1.bb(var2.arJ());
      boolean var6 = var3.b(aXm);
      if (var5 && !var6) {
         var1.a(var2, this, this.c(var1));
         var1.a(var2, var3.a(aXm, true), 4);
      } else if (!var5 && var6) {
         var1.a(var2, var3.a(aXm, false), 4);
      }
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM) {
         this.x(var1, var2);
      }
   }

   @Override
   public d a(World var1, int var2) {
      return new s();
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aXl, BlockPistonBase.a(var1, var2, var8)).a(aXm, false);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      var1.a(var2, var3.a(aXl, BlockPistonBase.a(var1, var2, var4)), 2);
      if (var5.aeZ()) {
         d var6 = var1.K(var2);
         if (var6 instanceof s) {
            ((s)var6).ev(var5.getDisplayName());
         }
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      d var4 = var1.K(var2);
      if (var4 instanceof s) {
         ah.a(var1, var2, (s)var4);
         var1.f(var2, this);
      }

      super.d(var1, var2, var3);
   }

   public static h a(e var0) {
      ao var1 = aQ(var0.zS());
      double var2 = var0.getX() + 0.7 * (double)var1.att();
      double var4 = var0.getY() + 0.7 * (double)var1.atu();
      double var6 = var0.getZ() + 0.7 * (double)var1.atv();
      return new i(var2, var4, var6);
   }

   public static ao aQ(int var0) {
      return ao.hy(var0 & 7);
   }

   @Override
   public boolean yw() {
      return true;
   }

   @Override
   public int h(World var1, b var2) {
      return net.minecraft.inventory.b.d(var1.K(var2));
   }

   @Override
   public int xT() {
      return 3;
   }

   @Override
   public IBlockState g(IBlockState var1) {
      return this.yz().a(aXl, ao.dzJ);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aXl, aQ(var1)).a(aXm, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aXl).PK();
      if (var1.b(aXm)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aXl, aXm);
   }
}
