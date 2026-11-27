package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockCocoa extends BlockDirectional implements IGrowable {
   public static final PropertyInteger aWS = PropertyInteger.e("age", 0, 2);

   public BlockCocoa() {
      super(Material.bhW);
      this.h(this.aWe.AE().a(aWZ, ao.dzI).a(aWS, 0));
      this.P(true);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!this.f(var1, var2, var3)) {
         this.k(var1, var2, var3);
      } else if (var1.dGA.nextInt(5) == 0) {
         int var5 = var3.b(aWS);
         if (var5 < 2) {
            var1.a(var2, var3.a(aWS, var5 + 1), 2);
         }
      }
   }

   public boolean f(World var1, b var2, IBlockState var3) {
      var2 = var2.x(var3.b(aWZ));
      IBlockState var4 = var1.L(var2);
      return var4.dg() == Blocks.cOJ && var4.b(BlockPlanks.bbg) == BlockPlanks$EnumType.bbk;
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
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      this.c((l)var1, var2);
      return super.a(var1, var2, var3);
   }

   @Override
   public AxisAlignedBB c(World var1, b var2) {
      this.c((l)var1, var2);
      return super.c(var1, var2);
   }

   @Override
   public void c(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      ao var4 = var3.b(aWZ);
      int var5 = var3.b(aWS);
      int var6 = 4 + var5 * 2;
      int var7 = 5 + var5 * 2;
      float var8 = (float)var6 / 2.0F;
      switch (var4) {
         case dzJ:
            this.a((8.0F - var8) / 16.0F, (12.0F - (float)var7) / 16.0F, (15.0F - (float)var6) / 16.0F, (8.0F + var8) / 16.0F, 0.75F, 0.9375F);
            break;
         case dzI:
            this.a((8.0F - var8) / 16.0F, (12.0F - (float)var7) / 16.0F, 0.0625F, (8.0F + var8) / 16.0F, 0.75F, (1.0F + (float)var6) / 16.0F);
            break;
         case dzK:
            this.a(0.0625F, (12.0F - (float)var7) / 16.0F, (8.0F - var8) / 16.0F, (1.0F + (float)var6) / 16.0F, 0.75F, (8.0F + var8) / 16.0F);
            break;
         case dzL:
            this.a((15.0F - (float)var6) / 16.0F, (12.0F - (float)var7) / 16.0F, (8.0F - var8) / 16.0F, 0.9375F, 0.75F, (8.0F + var8) / 16.0F);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
      ao var6 = ao.aF((double)var4.pn);
      var1.a(var2, var3.a(aWZ, var6), 2);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      if (!var3.atx().atB()) {
         var3 = ao.dzI;
      }

      return this.yz().a(aWZ, var3.ato()).a(aWS, 0);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!this.f(var1, var2, var3)) {
         this.k(var1, var2, var3);
      }
   }

   private void k(World var1, b var2, IBlockState var3) {
      var1.a(var2, Blocks.cOs.yz(), 3);
      this.a(var1, var2, var3, 0);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      int var6 = var3.b(aWS);
      byte var7 = 1;
      if (var6 >= 2) {
         var7 = 3;
      }

      for (int var8 = 0; var8 < var7; var8++) {
         a(var1, var2, new ItemStack(Items.cUq, 1, net.minecraft.item.b.cYe.aea()));
      }
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cUq;
   }

   @Override
   public int f(World var1, b var2) {
      return net.minecraft.item.b.cYe.aea();
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, boolean var4) {
      return var3.b(aWS) < 2;
   }

   @Override
   public boolean a(World var1, Random var2, b var3, IBlockState var4) {
      return true;
   }

   @Override
   public void b(World var1, Random var2, b var3, IBlockState var4) {
      var1.a(var3, var4.a(aWS, var4.b(aWS) + 1), 2);
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWZ, ao.hz(var1)).a(aWS, (var1 & 15) >> 2);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aWZ).atm();
      return var2 | var1.b(aWS) << 2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWZ, aWS);
   }
}
