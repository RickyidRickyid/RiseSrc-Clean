package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ah;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.l;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.world.World;

public class BlockBrewingStand extends BlockContainer {
   public static final PropertyBool[] aWH = new PropertyBool[]{
      PropertyBool.cv("has_bottle_0"), PropertyBool.cv("has_bottle_1"), PropertyBool.cv("has_bottle_2")
   };

   public BlockBrewingStand() {
      super(Material.bhR);
      this.h(this.aWe.AE().a(aWH[0], false).a(aWH[1], false).a(aWH[2], false));
   }

   @Override
   public String yn() {
      return cr.go("item.brewingStand.name");
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public int xT() {
      return 3;
   }

   @Override
   public d a(World var1, int var2) {
      return new l();
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      this.a(0.4375F, 0.0F, 0.4375F, 0.5625F, 0.875F, 0.5625F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.yj();
      super.a(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void yj() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         d var9 = var1.K(var2);
         if (var9 instanceof l) {
            var4.a((ab)((l)var9));
            var4.a(n.dtD);
         }

         return true;
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      if (var5.aeZ()) {
         d var6 = var1.K(var2);
         if (var6 instanceof l) {
            ((l)var6).setName(var5.getDisplayName());
         }
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      double var5 = (double)((float)var2.xf() + 0.4F + var4.nextFloat() * 0.2F);
      double var7 = (double)((float)var2.xg() + 0.7F + var4.nextFloat() * 0.3F);
      double var9 = (double)((float)var2.xj() + 0.4F + var4.nextFloat() * 0.2F);
      var1.a(as.dAx, var5, var7, var9, 0.0, 0.0, 0.0);
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      d var4 = var1.K(var2);
      if (var4 instanceof l) {
         ah.a(var1, var2, (l)var4);
      }

      super.d(var1, var2, var3);
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cUZ;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cUZ;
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
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      IBlockState var2 = this.yz();

      for (int var3 = 0; var3 < 3; var3++) {
         var2 = var2.a(aWH[var3], (var1 & 1 << var3) > 0);
      }

      return var2;
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 3; var3++) {
         if (var1.b(aWH[var3])) {
            var2 |= 1 << var3;
         }
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWH[0], aWH[1], aWH[2]);
   }
}
