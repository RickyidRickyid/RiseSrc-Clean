package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.item.i;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.d;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockJukebox extends BlockContainer {
   public static final PropertyBool aZR = PropertyBool.cv("has_record");

   protected BlockJukebox() {
      super(Material.bhP, MapColor.bhk);
      this.h(this.aWe.AE().a(aZR, false));
      this.a(a.csW);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var3.b(aZR)) {
         this.s(var1, var2, var3);
         var3 = var3.a(aZR, false);
         var1.a(var2, var3, 2);
         return true;
      } else {
         return false;
      }
   }

   public void a(World var1, b var2, IBlockState var3, ItemStack var4) {
      if (!var1.dGM) {
         d var5 = var1.K(var2);
         if (var5 instanceof BlockJukebox$TileEntityJukebox) {
            ((BlockJukebox$TileEntityJukebox)var5).E(new ItemStack(var4.bP(), 1, var4.yP()));
            var1.a(var2, var3.a(aZR, true), 2);
         }
      }
   }

   private void s(World var1, b var2, IBlockState var3) {
      if (!var1.dGM && var1.K(var2) instanceof BlockJukebox$TileEntityJukebox var5) {
         ItemStack var6 = var5.zi();
         if (var6 != null) {
            var1.e(1005, var2, 0);
            var1.a(var2, null);
            var5.E(null);
            float var7 = 0.7F;
            double var8 = (double)(var1.dGA.nextFloat() * 0.7F) + 0.15F;
            double var10 = (double)(var1.dGA.nextFloat() * 0.7F) + 0.060000002F + 0.6;
            double var12 = (double)(var1.dGA.nextFloat() * 0.7F) + 0.15F;
            ItemStack var14 = var6.aeS();
            i var15 = new i(var1, (double)var2.xf() + var8, (double)var2.xg() + var10, (double)var2.xj() + var12, var14);
            var15.YZ();
            var1.H(var15);
         }
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      this.s(var1, var2, var3);
      super.d(var1, var2, var3);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      if (!var1.dGM) {
         super.a(var1, var2, var3, var4, 0);
      }
   }

   @Override
   public d a(World var1, int var2) {
      return new BlockJukebox$TileEntityJukebox();
   }

   @Override
   public boolean yw() {
      return true;
   }

   @Override
   public int h(World var1, b var2) {
      d var3 = var1.K(var2);
      if (var3 instanceof BlockJukebox$TileEntityJukebox) {
         ItemStack var4 = ((BlockJukebox$TileEntityJukebox)var3).zi();
         if (var4 != null) {
            return Item.p(var4.bP()) + 1 - Item.p(Items.cVK);
         }
      }

      return 0;
   }

   @Override
   public int xT() {
      return 3;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aZR, var1 > 0);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aZR) ? 1 : 0;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aZR);
   }
}
