package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.r;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.g;
import net.minecraft.world.l;

public class BlockDaylightDetector extends BlockContainer {
   public static final PropertyInteger aWX = PropertyInteger.e("power", 0, 15);
   private final boolean aWY;

   public BlockDaylightDetector(boolean var1) {
      super(Material.bhP);
      this.aWY = var1;
      this.h(this.aWe.AE().a(aWX, 0));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.375F, 1.0F);
      this.a(a.csX);
      this.L(0.2F);
      this.a(aVx);
      this.cu("daylightDetector");
   }

   @Override
   public void c(l var1, b var2) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.375F, 1.0F);
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return var3.b(aWX);
   }

   public void w(World var1, b var2) {
      if (!var1.dGB.awR()) {
         IBlockState var3 = var1.L(var2);
         int var4 = var1.b(g.dFp, var2) - var1.awB();
         float var5 = var1.bU(1.0F);
         float var6 = var5 < (float) Math.PI ? 0.0F : (float) (Math.PI * 2);
         var5 += (var6 - var5) * 0.2F;
         var4 = Math.round((float)var4 * bt.bB(var5));
         var4 = bt.F(var4, 0, 15);
         if (this.aWY) {
            var4 = 15 - var4;
         }

         if (var3.b(aWX) != var4) {
            var1.a(var2, var3.a(aWX, var4), 3);
         }
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var4.acM()) {
         if (var1.dGM) {
            return true;
         } else {
            if (this.aWY) {
               var1.a(var2, Blocks.cRD.yz().a(aWX, var3.b(aWX)), 4);
               Blocks.cRD.w(var1, var2);
            } else {
               var1.a(var2, Blocks.cRE.yz().a(aWX, var3.b(aWX)), 4);
               Blocks.cRE.w(var1, var2);
            }

            return true;
         }
      } else {
         return super.a(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(Blocks.cRD);
   }

   @Override
   public Item e(World var1, b var2) {
      return Item.I(Blocks.cRD);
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
   public int xT() {
      return 3;
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public d a(World var1, int var2) {
      return new r();
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWX, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWX);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWX);
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      if (!this.aWY) {
         super.a(var1, var2, var3);
      }
   }
}
