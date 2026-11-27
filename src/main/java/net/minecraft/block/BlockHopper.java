package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ab;
import net.minecraft.inventory.ah;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.z;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockHopper extends BlockContainer {
   public static final PropertyDirection aZw = PropertyDirection.a("facing", new BlockHopper$1());
   public static final PropertyBool aZx = PropertyBool.cv("enabled");

   public BlockHopper() {
      super(Material.bhR, MapColor.bhl);
      this.h(this.aWe.AE().a(aZw, ao.dzG).a(aZx, true));
      this.a(a.csX);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void c(l var1, b var2) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.625F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      float var7 = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, 0.125F, 1.0F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.125F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.a(0.875F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.a(0.0F, 0.0F, 0.875F, 1.0F, 1.0F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      ao var9 = var3.ato();
      if (var9 == ao.dzH) {
         var9 = ao.dzG;
      }

      return this.yz().a(aZw, var9).a(aZx, true);
   }

   @Override
   public d a(World var1, int var2) {
      return new z();
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      super.a(var1, var2, var3, var4, var5);
      if (var5.aeZ()) {
         d var6 = var1.K(var2);
         if (var6 instanceof z) {
            ((z)var6).ev(var5.getDisplayName());
         }
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      this.r(var1, var2, var3);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         d var9 = var1.K(var2);
         if (var9 instanceof z) {
            var4.a((ab)((z)var9));
            var4.a(n.dtG);
         }

         return true;
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      this.r(var1, var2, var3);
   }

   private void r(World var1, b var2, IBlockState var3) {
      boolean var4 = !var1.bb(var2);
      if (var4 != var3.b(aZx)) {
         var1.a(var2, var3.a(aZx, var4), 4);
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      d var4 = var1.K(var2);
      if (var4 instanceof z) {
         ah.a(var1, var2, (z)var4);
         var1.f(var2, this);
      }

      super.d(var1, var2, var3);
   }

   @Override
   public int xT() {
      return 3;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return true;
   }

   public static ao aQ(int var0) {
      return ao.hy(var0 & 7);
   }

   public static boolean aX(int var0) {
      return (var0 & 8) != 8;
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
      return av.dBm;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aZw, aQ(var1)).a(aZx, aX(var1));
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aZw).PK();
      if (!var1.b(aZx)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aZw, aZx);
   }
}
