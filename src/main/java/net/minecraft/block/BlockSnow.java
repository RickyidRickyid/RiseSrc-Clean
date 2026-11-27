package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.g;
import net.minecraft.world.l;

public class BlockSnow extends Block {
   public static final PropertyInteger ber = PropertyInteger.e("layers", 1, 8);

   protected BlockSnow() {
      super(Material.bik);
      this.h(this.aWe.AE().a(ber, 1));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
      this.P(true);
      this.a(a.csW);
      this.yj();
   }

   @Override
   public boolean a(l var1, b var2) {
      return var1.L(var2).b(ber) < 5;
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      int var4 = var3.b(ber) - 1;
      float var5 = 0.125F;
      return new AxisAlignedBB(
         (double)var2.xf() + this.aVT,
         (double)var2.xg() + this.aVU,
         (double)var2.xj() + this.aVV,
         (double)var2.xf() + this.aVW,
         (double)((float)var2.xg() + (float)var4 * 0.125F),
         (double)var2.xj() + this.aVY
      );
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
   public void yj() {
      this.bn(0);
   }

   @Override
   public void c(l var1, b var2) {
      IBlockState var3 = var1.L(var2);
      this.bn(var3.b(ber));
   }

   protected void bn(int var1) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, (float)var1 / 8.0F, 1.0F);
   }

   @Override
   public boolean d(World var1, b var2) {
      IBlockState var3 = var1.L(var2.arK());
      Block var4 = var3.dg();
      return var4 != Blocks.cQa && var4 != Blocks.cRT && (var4.xO() == Material.bhV || var4 == this && var3.b(ber) >= 7 || var4.xX() && var4.aWb.Ak());
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      this.G(var1, var2, var3);
   }

   private boolean G(World var1, b var2, IBlockState var3) {
      if (!this.d(var1, var2)) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, d var5) {
      a(var1, var3, new ItemStack(Items.cTX, var4.b(ber) + 1, 0));
      var1.aL(var3);
      var2.a(n.dtS[Block.i(this)]);
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cTX;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (var1.b(g.dFq, var2) > 11) {
         this.a(var1, var2, var1.L(var2), 0);
         var1.aL(var2);
      }
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return var3 == ao.dzH || super.a(var1, var2, var3);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(ber, (var1 & 7) + 1);
   }

   @Override
   public boolean a(World var1, b var2) {
      return var1.L(var2).b(ber) == 1;
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(ber) - 1;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, ber);
   }
}
