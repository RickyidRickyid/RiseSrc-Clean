package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.ae;
import net.minecraft.world.gen.feature.aj;
import net.minecraft.world.gen.feature.al;
import net.minecraft.world.gen.feature.ao;
import net.minecraft.world.gen.feature.c;
import net.minecraft.world.gen.feature.g;
import net.minecraft.world.gen.feature.o;
import net.minecraft.world.gen.feature.x;
import net.minecraft.world.gen.feature.y;

public class BlockSapling extends BlockBush implements IGrowable {
   public static final PropertyEnum<BlockPlanks$EnumType> bdR = PropertyEnum.c("type", BlockPlanks$EnumType.class);
   public static final PropertyInteger bdS = PropertyInteger.e("stage", 0, 1);

   protected BlockSapling() {
      this.h(this.aWe.AE().a(bdR, BlockPlanks$EnumType.bbh).a(bdS, 0));
      float var1 = 0.4F;
      this.a(0.099999994F, 0.0F, 0.099999994F, 0.9F, 0.8F, 0.9F);
      this.a(a.csW);
   }

   @Override
   public String yn() {
      return cr.go(this.yo() + "." + BlockPlanks$EnumType.bbh.yo() + ".name");
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      if (!var1.dGM) {
         super.b(var1, var2, var3, var4);
         if (var1.aP(var2.arJ()) >= 9 && var4.nextInt(7) == 0) {
            this.e(var1, var2, var3, var4);
         }
      }
   }

   public void e(World var1, b var2, IBlockState var3, Random var4) {
      if (var3.b(bdS) == 0) {
         var1.a(var2, var3.c(bdS), 4);
      } else {
         this.f(var1, var2, var3, var4);
      }
   }

   public void f(World var1, b var2, IBlockState var3, Random var4) {
      Object var5 = var4.nextInt(10) == 0 ? new c(true) : new al(true);
      int var6 = 0;
      int var7 = 0;
      boolean var8 = false;
      switch ((BlockPlanks$EnumType)var3.b(bdR)) {
         case bbi:
            label68:
            for (var6 = 0; var6 >= -1; var6--) {
               for (var7 = 0; var7 >= -1; var7--) {
                  if (this.a(var1, var2, var6, var7, BlockPlanks$EnumType.bbi)) {
                     var5 = new y(false, var4.nextBoolean());
                     var8 = true;
                     break label68;
                  }
               }
            }

            if (!var8) {
               var7 = 0;
               var6 = 0;
               var5 = new aj(true);
            }
            break;
         case bbj:
            var5 = new o(true, false);
            break;
         case bbk:
            IBlockState var9 = Blocks.cOJ.yz().a(BlockOldLog.baK, BlockPlanks$EnumType.bbk);
            IBlockState var10 = Blocks.cOL.yz().a(BlockOldLeaf.baJ, BlockPlanks$EnumType.bbk).a(BlockLeaves.aZX, false);

            label82:
            for (var6 = 0; var6 >= -1; var6--) {
               for (var7 = 0; var7 >= -1; var7--) {
                  if (this.a(var1, var2, var6, var7, BlockPlanks$EnumType.bbk)) {
                     var5 = new x(true, 10, 20, var9, var10);
                     var8 = true;
                     break label82;
                  }
               }
            }

            if (!var8) {
               var7 = 0;
               var6 = 0;
               var5 = new al(true, 4 + var4.nextInt(7), var9, var10, false);
            }
            break;
         case bbl:
            var5 = new ae(true);
            break;
         case bbm:
            label96:
            for (var6 = 0; var6 >= -1; var6--) {
               for (var7 = 0; var7 >= -1; var7--) {
                  if (this.a(var1, var2, var6, var7, BlockPlanks$EnumType.bbm)) {
                     var5 = new g(true);
                     var8 = true;
                     break label96;
                  }
               }
            }

            if (!var8) {
               return;
            }
         case bbh:
      }

      IBlockState var11 = Blocks.cOs.yz();
      if (var8) {
         var1.a(var2.C(var6, 0, var7), var11, 4);
         var1.a(var2.C(var6 + 1, 0, var7), var11, 4);
         var1.a(var2.C(var6, 0, var7 + 1), var11, 4);
         var1.a(var2.C(var6 + 1, 0, var7 + 1), var11, 4);
      } else {
         var1.a(var2, var11, 4);
      }

      if (!((ao)var5).b(var1, var4, var2.C(var6, 0, var7))) {
         if (var8) {
            var1.a(var2.C(var6, 0, var7), var3, 4);
            var1.a(var2.C(var6 + 1, 0, var7), var3, 4);
            var1.a(var2.C(var6, 0, var7 + 1), var3, 4);
            var1.a(var2.C(var6 + 1, 0, var7 + 1), var3, 4);
         } else {
            var1.a(var2, var3, 4);
         }
      }
   }

   private boolean a(World var1, b var2, int var3, int var4, BlockPlanks$EnumType var5) {
      return this.a(var1, var2.C(var3, 0, var4), var5)
         && this.a(var1, var2.C(var3 + 1, 0, var4), var5)
         && this.a(var1, var2.C(var3, 0, var4 + 1), var5)
         && this.a(var1, var2.C(var3 + 1, 0, var4 + 1), var5);
   }

   public boolean a(World var1, b var2, BlockPlanks$EnumType var3) {
      IBlockState var4 = var1.L(var2);
      return var4.dg() == this && var4.b(bdR) == var3;
   }

   @Override
   public int d(IBlockState var1) {
      return var1.b(bdR).yP();
   }

   @Override
   public void a(Item var1, a var2, List<ItemStack> var3) {
      for (BlockPlanks$EnumType var7 : BlockPlanks$EnumType.values()) {
         var3.add(new ItemStack(var1, 1, var7.yP()));
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, boolean var4) {
      return true;
   }

   @Override
   public boolean a(World var1, Random var2, b var3, IBlockState var4) {
      return (double)var1.dGA.nextFloat() < 0.45;
   }

   @Override
   public void b(World var1, Random var2, b var3, IBlockState var4) {
      this.e(var1, var3, var4, var2);
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(bdR, BlockPlanks$EnumType.bd(var1 & 7)).a(bdS, (var1 & 8) >> 3);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(bdR).yP();
      return var2 | var1.b(bdS) << 3;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, bdR, bdS);
   }
}
