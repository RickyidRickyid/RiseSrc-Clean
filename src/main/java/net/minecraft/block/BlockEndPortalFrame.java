package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockEndPortalFrame extends Block {
   public static final PropertyDirection aXS = PropertyDirection.a("facing", ar.dAj);
   public static final PropertyBool aXT = PropertyBool.cv("eye");

   public BlockEndPortalFrame() {
      super(Material.bhQ, MapColor.bhB);
      this.h(this.aWe.AE().a(aXS, ao.dzI).a(aXT, false));
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public void yj() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.8125F, 1.0F);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.8125F, 1.0F);
      super.a(var1, var2, var3, var4, var5, var6);
      if (var1.L(var2).b(aXT)) {
         this.a(0.3125F, 0.8125F, 0.3125F, 0.6875F, 1.0F, 0.6875F);
         super.a(var1, var2, var3, var4, var5, var6);
      }

      this.yj();
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aXS, var8.Vc().ato()).a(aXT, false);
   }

   @Override
   public boolean yw() {
      return true;
   }

   @Override
   public int h(World var1, b var2) {
      return var1.L(var2).b(aXT) ? 15 : 0;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aXT, (var1 & 4) != 0).a(aXS, ao.hz(var1 & 3));
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aXS).atm();
      if (var1.b(aXT)) {
         var2 |= 4;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aXS, aXT);
   }
}
