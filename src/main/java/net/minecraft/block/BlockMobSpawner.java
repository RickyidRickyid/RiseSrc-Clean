package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.tileentity.ab;
import net.minecraft.tileentity.d;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockMobSpawner extends BlockContainer {
   protected BlockMobSpawner() {
      super(Material.bhQ);
   }

   @Override
   public d a(World var1, int var2) {
      return new ab();
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return null;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      super.a(var1, var2, var3, var4, var5);
      int var6 = 15 + var1.dGA.nextInt(15) + var1.dGA.nextInt(15);
      this.a(var1, var2, var6);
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
   public av ya() {
      return av.dBn;
   }

   @Override
   public Item e(World var1, b var2) {
      return null;
   }
}
