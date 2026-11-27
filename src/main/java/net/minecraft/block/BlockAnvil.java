package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.g;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.ar;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockAnvil extends BlockFalling {
   public static final PropertyDirection aWp = PropertyDirection.a("facing", ar.dAj);
   public static final PropertyInteger aWq = PropertyInteger.e("damage", 0, 2);

   protected BlockAnvil() {
      super(Material.bhS);
      this.h(this.aWe.AE().a(aWp, ao.dzI).a(aWq, 0));
      this.aN(0);
      this.a(a.csW);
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
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      ao var9 = var8.Vc().atp();
      return super.a(var1, var2, var3, var4, var5, var6, var7, var8).a(aWp, var9).a(aWq, var7 >> 2);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (!var1.dGM) {
         var4.a(new BlockAnvil$Anvil(var1, var2));
      }

      return true;
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(aWq);
   }

   @Override
   public void c(l var1, b var2) {
      ao var3 = var1.L(var2).b(aWp);
      if (var3.atx() == ap.dzX) {
         this.a(0.0F, 0.0F, 0.125F, 1.0F, 1.0F, 0.875F);
      } else {
         this.a(0.125F, 0.0F, 0.0F, 0.875F, 1.0F, 1.0F);
      }
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, 0));
      var3.add(new ItemStack(var1, 1, 1));
      var3.add(new ItemStack(var1, 1, 2));
   }

   @Override
   protected void a(g var1) {
      var1.aW(true);
   }

   @Override
   public void i(World var1, b var2) {
      var1.e(1022, var2, 0);
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return true;
   }

   @Override
   public IBlockState g(IBlockState var1) {
      return this.yz().a(aWp, ao.dzJ);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(aWp, ao.hz(var1 & 3)).a(aWq, (var1 & 15) >> 2);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aWp).atm();
      return var2 | var1.b(aWq) << 2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWp, aWq);
   }
}
