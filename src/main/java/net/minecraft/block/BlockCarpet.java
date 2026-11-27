package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.b;
import net.minecraft.util.ao;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockCarpet extends Block {
   public static final PropertyEnum<b> aWO = PropertyEnum.c("color", b.class);

   protected BlockCarpet() {
      super(Material.bid);
      this.h(this.aWe.AE().a(aWO, b.cXS));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
      this.P(true);
      this.a(a.csW);
      this.aO(0);
   }

   @Override
   public MapColor b(IBlockState var1) {
      return var1.b(aWO).lQ();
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
      this.aO(0);
   }

   @Override
   public void c(l var1, net.minecraft.util.b var2) {
      this.aO(0);
   }

   protected void aO(int var1) {
      boolean var2 = false;
      float var3 = 0.0625F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
   }

   @Override
   public boolean d(World var1, net.minecraft.util.b var2) {
      return super.d(var1, var2) && this.p(var1, var2);
   }

   @Override
   public void a(World var1, net.minecraft.util.b var2, IBlockState var3, Block var4) {
      this.g(var1, var2, var3);
   }

   private boolean g(World var1, net.minecraft.util.b var2, IBlockState var3) {
      if (!this.p(var1, var2)) {
         this.a(var1, var2, var3, 0);
         var1.aL(var2);
         return false;
      } else {
         return true;
      }
   }

   private boolean p(World var1, net.minecraft.util.b var2) {
      return !var1.aG(var2.arK());
   }

   @Override
   public boolean a(l var1, net.minecraft.util.b var2, ao var3) {
      return var3 == ao.dzH || super.a(var1, var2, var3);
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(aWO).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (int var4 = 0; var4 < 16; var4++) {
         var3.add(new ItemStack(var1, 1, var4));
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWO, b.fS(var1));
   }

   @Override
   public int c(IBlockState var1) {
      return var1.b(aWO).yP();
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWO);
   }
}
