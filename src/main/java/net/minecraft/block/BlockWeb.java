package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockWeb extends Block {
   public BlockWeb() {
      super(Material.bis);
      this.a(a.csW);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Entity var4) {
      var4.UP();
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cSZ;
   }

   @Override
   protected boolean yk() {
      return true;
   }

   @Override
   public av ya() {
      return av.dBn;
   }
}
