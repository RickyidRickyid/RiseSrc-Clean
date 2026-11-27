package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockPistonExtension extends Block {
   public static final PropertyDirection baW = PropertyDirection.cw("facing");
   public static final PropertyEnum<BlockPistonExtension$EnumPistonType> baX = PropertyEnum.c("type", BlockPistonExtension$EnumPistonType.class);
   public static final PropertyBool baY = PropertyBool.cv("short");

   public BlockPistonExtension() {
      super(Material.bit);
      this.h(this.aWe.AE().a(baW, ao.dzI).a(baX, BlockPistonExtension$EnumPistonType.bba).a(baY, false));
      this.a(aVA);
      this.L(0.5F);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      if (var4.cLJ.cNc) {
         ao var5 = var3.b(baW);
         if (var5 != null) {
            b var6 = var2.x(var5.ato());
            Block var7 = var1.L(var6).dg();
            if (var7 == Blocks.cPb || var7 == Blocks.cOX) {
               var1.aL(var6);
            }
         }
      }

      super.a(var1, var2, var3, var4);
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      super.d(var1, var2, var3);
      ao var4 = var3.b(baW).ato();
      var2 = var2.x(var4);
      IBlockState var5 = var1.L(var2);
      if ((var5.dg() == Blocks.cPb || var5.dg() == Blocks.cOX) && var5.b(BlockPistonBase.baT)) {
         var5.dg().a(var1, var2, var5, 0);
         var1.aL(var2);
      }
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
   public boolean d(World var1, b var2) {
      return false;
   }

   @Override
   public boolean a(World var1, b var2, ao var3) {
      return false;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      this.n(var3);
      super.a(var1, var2, var3, var4, var5, var6);
      this.m(var3);
      super.a(var1, var2, var3, var4, var5, var6);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   private void m(IBlockState var1) {
      float var2 = 0.25F;
      float var3 = 0.375F;
      float var4 = 0.625F;
      float var5 = 0.25F;
      float var6 = 0.75F;
      switch ((ao)var1.b(baW)) {
         case dzG:
            this.a(0.375F, 0.25F, 0.375F, 0.625F, 1.0F, 0.625F);
            break;
         case dzH:
            this.a(0.375F, 0.0F, 0.375F, 0.625F, 0.75F, 0.625F);
            break;
         case dzI:
            this.a(0.25F, 0.375F, 0.25F, 0.75F, 0.625F, 1.0F);
            break;
         case dzJ:
            this.a(0.25F, 0.375F, 0.0F, 0.75F, 0.625F, 0.75F);
            break;
         case dzK:
            this.a(0.375F, 0.25F, 0.25F, 0.625F, 0.75F, 1.0F);
            break;
         case dzL:
            this.a(0.0F, 0.375F, 0.25F, 0.75F, 0.625F, 0.75F);
      }
   }

   @Override
   public void c(l var1, b var2) {
      this.n(var1.L(var2));
   }

   public void n(IBlockState var1) {
      float var2 = 0.25F;
      ao var3 = var1.b(baW);
      if (var3 != null) {
         switch (var3) {
            case dzG:
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.25F, 1.0F);
               break;
            case dzH:
               this.a(0.0F, 0.75F, 0.0F, 1.0F, 1.0F, 1.0F);
               break;
            case dzI:
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.25F);
               break;
            case dzJ:
               this.a(0.0F, 0.0F, 0.75F, 1.0F, 1.0F, 1.0F);
               break;
            case dzK:
               this.a(0.0F, 0.0F, 0.0F, 0.25F, 1.0F, 1.0F);
               break;
            case dzL:
               this.a(0.75F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      ao var5 = var3.b(baW);
      b var6 = var2.x(var5.ato());
      IBlockState var7 = var1.L(var6);
      if (var7.dg() != Blocks.cPb && var7.dg() != Blocks.cOX) {
         var1.aL(var2);
      } else {
         var7.dg().a(var1, var6, var7, var4);
      }
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return true;
   }

   public static ao aQ(int var0) {
      int var1 = var0 & 7;
      return var1 > 5 ? null : ao.hy(var1);
   }

   @Override
   public Item e(World var1, b var2) {
      return var1.L(var2).b(baX) == BlockPistonExtension$EnumPistonType.bbb ? Item.I(Blocks.cOX) : Item.I(Blocks.cPb);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(baW, aQ(var1)).a(baX, (var1 & 8) > 0 ? BlockPistonExtension$EnumPistonType.bbb : BlockPistonExtension$EnumPistonType.bba);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(baW).PK();
      if (var1.b(baX) == BlockPistonExtension$EnumPistonType.bbb) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, baW, baX, baY);
   }
}
