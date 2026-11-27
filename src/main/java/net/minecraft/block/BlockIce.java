package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.enchantment.l;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.n;
import net.minecraft.tileentity.d;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.g;

public class BlockIce extends BlockBreakable {
   public BlockIce() {
      super(Material.bii, false);
      this.aWd = 0.98F;
      this.P(true);
      this.a(a.csV);
   }

   @Override
   public av ya() {
      return av.dBo;
   }

   @Override
   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, d var5) {
      var2.a(n.dtS[Block.i(this)]);
      var2.bs(0.025F);
      if (this.yk() && l.L(var2)) {
         ItemStack var8 = this.f(var4);
         if (var8 != null) {
            a(var1, var3, var8);
         }
      } else {
         if (var1.dGB.awQ()) {
            var1.aL(var3);
            return;
         }

         int var6 = l.M(var2);
         this.a(var1, var3, var4, var6);
         Material var7 = var1.L(var3.arK()).dg().xO();
         if (var7.Ak() || var7.Ah()) {
            var1.d(var3, Blocks.cOA.yz());
         }
      }
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (var1.b(g.dFq, var2) > 11 - this.xK()) {
         if (var1.dGB.awQ()) {
            var1.aL(var2);
         } else {
            this.a(var1, var2, var1.L(var2), 0);
            var1.d(var2, Blocks.cOB.yz());
         }
      }
   }

   @Override
   public int yr() {
      return 0;
   }
}
