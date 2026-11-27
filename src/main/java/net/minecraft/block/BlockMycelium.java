package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockMycelium extends Block {
   public static final PropertyBool baC = PropertyBool.cv("snowy");

   protected BlockMycelium() {
      super(Material.bhN, MapColor.bhy);
      this.h(this.aWe.AE().a(baC, false));
      this.P(true);
      this.a(a.csV);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      Block var4 = var2.L(var3.arJ()).dg();
      return var1.a(baC, var4 == Blocks.cQb || var4 == Blocks.cPZ);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM) {
         if (var1.aP(var2.arJ()) < 4 && var1.L(var2.arJ()).dg().xK() > 2) {
            var1.d(var2, Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXc));
         } else if (var1.aP(var2.arJ()) >= 9) {
            for (int var5 = 0; var5 < 4; var5++) {
               b var6 = var2.C(var4.nextInt(3) - 1, var4.nextInt(5) - 3, var4.nextInt(3) - 1);
               IBlockState var7 = var1.L(var6);
               Block var8 = var1.L(var6.arJ()).dg();
               if (var7.dg() == Blocks.cOv && var7.b(BlockDirt.aXa) == BlockDirt$DirtType.aXc && var1.aP(var6.arJ()) >= 4 && var8.xK() <= 2) {
                  var1.d(var6, this.yz());
               }
            }
         }
      }
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      super.c(var1, var2, var3, var4);
      if (var4.nextInt(10) == 0) {
         var1.a(
            as.dAI,
            (double)((float)var2.xf() + var4.nextFloat()),
            (double)((float)var2.xg() + 1.1F),
            (double)((float)var2.xj() + var4.nextFloat()),
            0.0,
            0.0,
            0.0
         );
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Blocks.cOv.a(Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXc), var2, var3);
   }

   @Override
   public int c(IBlockState var1) {
      return 0;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, baC);
   }
}
