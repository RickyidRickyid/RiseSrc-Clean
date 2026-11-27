package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockRedstoneRepeater extends BlockRedstoneDiode {
   public static final PropertyBool bdh = PropertyBool.cv("locked");
   public static final PropertyInteger bdi = PropertyInteger.e("delay", 1, 4);

   protected BlockRedstoneRepeater(boolean var1) {
      super(var1);
      this.h(this.aWe.AE().a(aWZ, ao.dzI).a(bdi, 1).a(bdh, false));
   }

   @Override
   public String yn() {
      return cr.go("item.diode.name");
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      return var1.a(bdh, this.b(var2, var3, var1));
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (!var4.cLJ.cNd) {
         return false;
      } else {
         var1.a(var2, var3.c(bdi), 3);
         return true;
      }
   }

   @Override
   protected int q(IBlockState var1) {
      return var1.b(bdi) * 2;
   }

   @Override
   protected IBlockState r(IBlockState var1) {
      Integer var2 = var1.b(bdi);
      Boolean var3 = var1.b(bdh);
      ao var4 = var1.b(aWZ);
      return Blocks.cQu.yz().a(aWZ, var4).a(bdi, var2).a(bdh, var3);
   }

   @Override
   protected IBlockState s(IBlockState var1) {
      Integer var2 = var1.b(bdi);
      Boolean var3 = var1.b(bdh);
      ao var4 = var1.b(aWZ);
      return Blocks.cQt.yz().a(aWZ, var4).a(bdi, var2).a(bdh, var3);
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cUv;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cUv;
   }

   @Override
   public boolean b(l var1, b var2, IBlockState var3) {
      return this.c(var1, var2, var3) > 0;
   }

   @Override
   protected boolean q(Block var1) {
      return r(var1);
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      if (this.bde) {
         ao var5 = var3.b(aWZ);
         double var6 = (double)((float)var2.xf() + 0.5F) + (double)(var4.nextFloat() - 0.5F) * 0.2;
         double var8 = (double)((float)var2.xg() + 0.4F) + (double)(var4.nextFloat() - 0.5F) * 0.2;
         double var10 = (double)((float)var2.xj() + 0.5F) + (double)(var4.nextFloat() - 0.5F) * 0.2;
         float var12 = -5.0F;
         if (var4.nextBoolean()) {
            var12 = (float)(var3.b(bdi) * 2 - 1);
         }

         var12 /= 16.0F;
         double var13 = (double)(var12 * (float)var5.att());
         double var15 = (double)(var12 * (float)var5.atv());
         var1.a(as.dAQ, var6 + var13, var8, var10 + var15, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      super.d(var1, var2, var3);
      this.B(var1, var2, var3);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWZ, ao.hz(var1)).a(bdh, false).a(bdi, 1 + (var1 >> 2));
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aWZ).atm();
      return var2 | var1.b(bdi) - 1 << 2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWZ, bdi, bdh);
   }
}
