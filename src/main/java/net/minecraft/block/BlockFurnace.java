package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ah;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.y;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.ar;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockFurnace extends BlockContainer {
   public static final PropertyDirection aZr = PropertyDirection.a("facing", ar.dAj);
   private final boolean aZs;
   private static boolean aZt;

   protected BlockFurnace(boolean var1) {
      super(Material.bhQ);
      this.h(this.aWe.AE().a(aZr, ao.dzI));
      this.aZs = var1;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(Blocks.cPD);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      this.q(var1, var2, var3);
   }

   private void q(World var1, b var2, IBlockState var3) {
      if (!var1.dGM) {
         Block var4 = var1.L(var2.arL()).dg();
         Block var5 = var1.L(var2.arM()).dg();
         Block var6 = var1.L(var2.arN()).dg();
         Block var7 = var1.L(var2.arO()).dg();
         ao var8 = var3.b(aZr);
         if (var8 == ao.dzI && var4.isFullBlock() && !var5.isFullBlock()) {
            var8 = ao.dzJ;
         } else if (var8 == ao.dzJ && var5.isFullBlock() && !var4.isFullBlock()) {
            var8 = ao.dzI;
         } else if (var8 == ao.dzK && var6.isFullBlock() && !var7.isFullBlock()) {
            var8 = ao.dzL;
         } else if (var8 == ao.dzL && var7.isFullBlock() && !var6.isFullBlock()) {
            var8 = ao.dzK;
         }

         var1.a(var2, var3.a(aZr, var8), 2);
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      if (this.aZs) {
         ao var5 = var3.b(aZr);
         double var6 = (double)var2.xf() + 0.5;
         double var8 = (double)var2.xg() + var4.nextDouble() * 6.0 / 16.0;
         double var10 = (double)var2.xj() + 0.5;
         double var12 = 0.52;
         double var14 = var4.nextDouble() * 0.6 - 0.3;
         switch (var5) {
            case dzK:
               var1.a(as.dAx, var6 - 0.52, var8, var10 + var14, 0.0, 0.0, 0.0);
               var1.a(as.dAM, var6 - 0.52, var8, var10 + var14, 0.0, 0.0, 0.0);
               break;
            case dzL:
               var1.a(as.dAx, var6 + 0.52, var8, var10 + var14, 0.0, 0.0, 0.0);
               var1.a(as.dAM, var6 + 0.52, var8, var10 + var14, 0.0, 0.0, 0.0);
               break;
            case dzI:
               var1.a(as.dAx, var6 + var14, var8, var10 - 0.52, 0.0, 0.0, 0.0);
               var1.a(as.dAM, var6 + var14, var8, var10 - 0.52, 0.0, 0.0, 0.0);
               break;
            case dzJ:
               var1.a(as.dAx, var6 + var14, var8, var10 + 0.52, 0.0, 0.0, 0.0);
               var1.a(as.dAM, var6 + var14, var8, var10 + 0.52, 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         d var9 = var1.K(var2);
         if (var9 instanceof y) {
            var4.a((ab)((y)var9));
            var4.a(n.dtP);
         }

         return true;
      }
   }

   public static void a(boolean var0, World var1, b var2) {
      IBlockState var3 = var1.L(var2);
      d var4 = var1.K(var2);
      aZt = true;
      if (var0) {
         var1.a(var2, Blocks.cPE.yz().a(aZr, var3.b(aZr)), 3);
         var1.a(var2, Blocks.cPE.yz().a(aZr, var3.b(aZr)), 3);
      } else {
         var1.a(var2, Blocks.cPD.yz().a(aZr, var3.b(aZr)), 3);
         var1.a(var2, Blocks.cPD.yz().a(aZr, var3.b(aZr)), 3);
      }

      aZt = false;
      if (var4 != null) {
         var4.aqF();
         var1.a(var2, var4);
      }
   }

   @Override
   public d a(World var1, int var2) {
      return new y();
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aZr, var8.Vc().ato());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      var1.a(var2, var3.a(aZr, var4.Vc().ato()), 2);
      if (var5.aeZ()) {
         d var6 = var1.K(var2);
         if (var6 instanceof y) {
            ((y)var6).ga(var5.getDisplayName());
         }
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      if (!aZt) {
         d var4 = var1.K(var2);
         if (var4 instanceof y) {
            ah.a(var1, var2, (y)var4);
            var1.f(var2, this);
         }
      }

      super.d(var1, var2, var3);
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
   public Item e(World var1, b var2) {
      return Item.I(Blocks.cPD);
   }

   @Override
   public int xT() {
      return 3;
   }

   @Override
   public IBlockState g(IBlockState var1) {
      return this.yz().a(aZr, ao.dzJ);
   }

   @Override
   public IBlockState aM(int var1) {
      ao var2 = ao.hy(var1);
      if (var2.atx() == ap.dzY) {
         var2 = ao.dzI;
      }

      return this.yz().a(aZr, var2);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aZr).PK();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aZr);
   }
}
