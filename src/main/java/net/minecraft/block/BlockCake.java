package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.stats.n;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockCake extends Block {
   public static final PropertyInteger aWN = PropertyInteger.e("bites", 0, 6);

   protected BlockCake() {
      super(Material.bir);
      this.h(this.aWe.AE().a(aWN, 0));
      this.P(true);
   }

   @Override
   public void c(l var1, b var2) {
      float var3 = 0.0625F;
      float var4 = (float)(1 + var1.L(var2).b(aWN) * 2) / 16.0F;
      float var5 = 0.5F;
      this.a(var4, 0.0F, 0.0625F, 0.9375F, 0.5F, 0.9375F);
   }

   @Override
   public void yj() {
      float var1 = 0.0625F;
      float var2 = 0.5F;
      this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.5F, 0.9375F);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      float var4 = 0.0625F;
      float var5 = (float)(1 + var3.b(aWN) * 2) / 16.0F;
      float var6 = 0.5F;
      return new AxisAlignedBB(
         (double)((float)var2.xf() + var5),
         (double)var2.xg(),
         (double)((float)var2.xj() + 0.0625F),
         (double)((float)(var2.xf() + 1) - 0.0625F),
         (double)((float)var2.xg() + 0.5F),
         (double)((float)(var2.xj() + 1) - 0.0625F)
      );
   }

   @Override
   public AxisAlignedBB c(World var1, b var2) {
      return this.a(var1, var2, var1.L(var2));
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
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      this.b(var1, var2, var3, var4);
      return true;
   }

   @Override
   public void a(World var1, b var2, EntityPlayer var3) {
      this.b(var1, var2, var1.L(var2), var3);
   }

   private void b(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      if (var4.bK(false)) {
         var4.a(n.dty);
         var4.acK().h(2, 0.1F);
         int var5 = var3.b(aWN);
         if (var5 < 6) {
            var1.a(var2, var3.a(aWN, var5 + 1), 3);
         } else {
            var1.aL(var2);
         }
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      return super.d(var1, var2) && this.p(var1, var2);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!this.p(var1, var2)) {
         var1.aL(var2);
      }
   }

   private boolean p(World var1, b var2) {
      return var1.L(var2.arK()).dg().xO().Ai();
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cUt;
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWN, var1);
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWN);
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWN);
   }

   @Override
   public int h(World var1, b var2) {
      return (7 - var1.L(var2).b(aWN)) * 2;
   }

   @Override
   public boolean yw() {
      return true;
   }
}
