package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ab;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.j;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.ay;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockBeacon extends BlockContainer {
   public BlockBeacon() {
      super(Material.bie, MapColor.bhF);
      this.L(3.0F);
      this.a(a.csZ);
   }

   @Override
   public d a(World var1, int var2) {
      return new j();
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (!var1.dGM) {
         d var9 = var1.K(var2);
         if (var9 instanceof j) {
            var4.a((ab)((j)var9));
            var4.a(n.dtE);
         }
      }

      return true;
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
   public int xT() {
      return 3;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      super.a(var1, var2, var3, var4, var5);
      if (var5.aeZ()) {
         d var6 = var1.K(var2);
         if (var6 instanceof j) {
            ((j)var6).setName(var5.getDisplayName());
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      d var5 = var1.K(var2);
      if (var5 instanceof j) {
         ((j)var5).aqV();
         var1.c(var2, this, 1, 0);
      }
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   public static void m(World var0, b var1) {
      ay.dBz.submit(new BlockBeacon$1(var0, var1));
   }
}
