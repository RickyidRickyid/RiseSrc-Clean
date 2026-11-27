package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockSlime extends BlockBreakable {
   public BlockSlime() {
      super(Material.bin, false, MapColor.bhb);
      this.a(a.csW);
      this.aWd = 0.8F;
   }

   @Override
   public av ya() {
      return av.dBo;
   }

   @Override
   public void a(World var1, b var2, Entity var3, float var4) {
      if (var3.isSneaking()) {
         super.a(var1, var2, var3, var4);
      } else {
         var3.r(var4, 0.0F);
      }
   }

   @Override
   public void a(World var1, Entity var2) {
      if (var2.isSneaking()) {
         super.a(var1, var2);
      } else if (var2.ug < 0.0) {
         var2.ug = -var2.ug;
      }
   }

   @Override
   public void a(World var1, b var2, Entity var3) {
      if (Math.abs(var3.ug) < 0.1 && !var3.isSneaking()) {
         double var4 = 0.4 + Math.abs(var3.ug) * 0.2;
         var3.uf *= var4;
         var3.uh *= var4;
      }

      super.a(var1, var2, var3);
   }
}
