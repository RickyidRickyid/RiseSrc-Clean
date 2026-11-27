package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.d;
import net.minecraft.world.l;
import net.minecraft.world.biome.c;

public class BlockGrass extends Block implements IGrowable {
   public static final PropertyBool aZv = PropertyBool.cv("snowy");

   protected BlockGrass() {
      super(Material.bhN);
      this.h(this.aWe.AE().a(aZv, Boolean.FALSE));
      this.P(true);
      this.a(a.csV);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      Block var4 = var2.L(var3.arJ()).dg();
      return var1.a(aZv, var4 == Blocks.cQb || var4 == Blocks.cPZ);
   }

   @Override
   public int yh() {
      return d.B(0.5, 1.0);
   }

   @Override
   public int e(IBlockState var1) {
      return this.yh();
   }

   @Override
   public int a(l var1, b var2, int var3) {
      return c.w(var1, var2);
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM) {
         if (var1.aP(var2.arJ()) < 4 && var1.L(var2.arJ()).dg().xK() > 2) {
            var1.d(var2, Blocks.cOv.yz());
         } else if (var1.aP(var2.arJ()) >= 9) {
            for (int var5 = 0; var5 < 4; var5++) {
               b var6 = var2.C(var4.nextInt(3) - 1, var4.nextInt(5) - 3, var4.nextInt(3) - 1);
               Block var7 = var1.L(var6.arJ()).dg();
               IBlockState var8 = var1.L(var6);
               if (var8.dg() == Blocks.cOv && var8.b(BlockDirt.aXa) == BlockDirt$DirtType.aXc && var1.aP(var6.arJ()) >= 4 && var7.xK() <= 2) {
                  var1.d(var6, Blocks.cOu.yz());
               }
            }
         }
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Blocks.cOv.a(Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXc), var2, var3);
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(World var1, Random var2, b var3, IBlockState var4) {
      return true;
   }

   @Override
   public void b(World var1, Random var2, b var3, IBlockState var4) {
      b var5 = var3.arJ();

      label38:
      for (int var6 = 0; var6 < 128; var6++) {
         b var7 = var5;

         for (int var8 = 0; var8 < var6 / 16; var8++) {
            var7 = var7.C(var2.nextInt(3) - 1, (var2.nextInt(3) - 1) * var2.nextInt(3) / 2, var2.nextInt(3) - 1);
            if (var1.L(var7.arK()).dg() != Blocks.cOu || var1.L(var7).dg().xQ()) {
               continue label38;
            }
         }

         if (var1.L(var7).dg().aWb == Material.bhM) {
            if (var2.nextInt(8) == 0) {
               BlockFlower$EnumFlowerType var9 = var1.aF(var7).a(var2, var7);
               BlockFlower var10 = var9.zb().zd();
               IBlockState var11 = var10.yz().a(var10.zc(), var9);
               if (var10.f(var1, var7, var11)) {
                  var1.a(var7, var11, 3);
               }
            } else {
               IBlockState var12 = Blocks.cOZ.yz().a(BlockTallGrass.bfV, BlockTallGrass$EnumType.bfX);
               if (Blocks.cOZ.f(var1, var7, var12)) {
                  var1.a(var7, var12, 3);
               }
            }
         }
      }
   }

   @Override
   public av ya() {
      return av.dBm;
   }

   @Override
   public int c(IBlockState var1) {
      return 0;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aZv);
   }
}
