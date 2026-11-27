package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ag;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.w;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.ar;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockEnderChest extends BlockContainer {
   public static final PropertyDirection aXU = PropertyDirection.a("facing", ar.dAj);

   protected BlockEnderChest() {
      super(Material.bhQ);
      this.h(this.aWe.AE().a(aXU, ao.dzI));
      this.a(a.csW);
      this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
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
      return 2;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(Blocks.cPr);
   }

   @Override
   public int a(Random var1) {
      return 8;
   }

   @Override
   protected boolean yk() {
      return true;
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(aXU, var8.Vc().ato());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      var1.a(var2, var3.a(aXU, var4.Vc().ato()), 2);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      ag var9 = var4.acN();
      d var10 = var1.K(var2);
      if (var9 == null || !(var10 instanceof w)) {
         return true;
      } else if (var1.L(var2.arJ()).dg().xQ()) {
         return true;
      } else if (var1.dGM) {
         return true;
      } else {
         var9.a((w)var10);
         var4.a(var9);
         var4.a(n.dtM);
         return true;
      }
   }

   @Override
   public d a(World var1, int var2) {
      return new w();
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      for (int var5 = 0; var5 < 3; var5++) {
         int var6 = var4.nextInt(2) * 2 - 1;
         int var7 = var4.nextInt(2) * 2 - 1;
         double var8 = (double)var2.xf() + 0.5 + 0.25 * (double)var6;
         double var10 = (double)((float)var2.xg() + var4.nextFloat());
         double var12 = (double)var2.xj() + 0.5 + 0.25 * (double)var7;
         double var14 = (double)(var4.nextFloat() * (float)var6);
         double var16 = ((double)var4.nextFloat() - 0.5) * 0.125;
         double var18 = (double)(var4.nextFloat() * (float)var7);
         var1.a(as.dAK, var8, var10, var12, var14, var16, var18);
      }
   }

   @Override
   public IBlockState aM(int var1) {
      ao var2 = ao.hy(var1);
      if (var2.atx() == ap.dzY) {
         var2 = ao.dzI;
      }

      return this.yz().a(aXU, var2);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aXU).PK();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aXU);
   }
}
