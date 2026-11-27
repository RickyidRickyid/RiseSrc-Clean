package net.minecraft.block;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.ao;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockRedstoneTorch extends BlockTorch {
   private static final Map<World, List<BlockRedstoneTorch$Toggle>> bdj = Maps.newHashMap();
   private final boolean bdk;

   private boolean b(World var1, b var2, boolean var3) {
      if (!bdj.containsKey(var1)) {
         bdj.put(var1, Lists.newArrayList());
      }

      List var4 = bdj.get(var1);
      if (var3) {
         var4.add(new BlockRedstoneTorch$Toggle(var2, var1.getTotalWorldTime()));
      }

      int var5 = 0;

      for (int var6 = 0; var6 < var4.size(); var6++) {
         BlockRedstoneTorch$Toggle var7 = (BlockRedstoneTorch$Toggle)var4.get(var6);
         if (var7.bcD.equals(var2)) {
            if (++var5 >= 8) {
               return true;
            }
         }
      }

      return false;
   }

   protected BlockRedstoneTorch(boolean var1) {
      this.bdk = var1;
      this.P(true);
      this.a(null);
   }

   @Override
   public int c(World var1) {
      return 2;
   }

   @Override
   public void c(World var1, b var2, IBlockState var3) {
      if (this.bdk) {
         for (ao var7 : ao.values()) {
            var1.c(var2.x(var7), this);
         }
      }
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      if (this.bdk) {
         for (ao var7 : ao.values()) {
            var1.c(var2.x(var7), this);
         }
      }
   }

   @Override
   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return this.bdk && var3.b(bgd) != var4 ? 15 : 0;
   }

   private boolean D(World var1, b var2, IBlockState var3) {
      ao var4 = var3.b(bgd).ato();
      return var1.j(var2.x(var4), var4);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Random var4) {
   }

   @Override
   public void b(World var1, b var2, IBlockState var3, Random var4) {
      boolean var5 = this.D(var1, var2, var3);
      List var6 = bdj.get(var1);

      while (var6 != null && !var6.isEmpty() && var1.getTotalWorldTime() - ((BlockRedstoneTorch$Toggle)var6.get(0)).sm > 60L) {
         var6.remove(0);
      }

      if (this.bdk) {
         if (var5) {
            var1.a(var2, Blocks.cPW.yz().a(bgd, var3.b(bgd)), 3);
            if (this.b(var1, var2, true)) {
               var1.a(
                  (double)((float)var2.xf() + 0.5F),
                  (double)((float)var2.xg() + 0.5F),
                  (double)((float)var2.xj() + 0.5F),
                  "random.fizz",
                  0.5F,
                  2.6F + (var1.dGA.nextFloat() - var1.dGA.nextFloat()) * 0.8F
               );

               for (int var7 = 0; var7 < 5; var7++) {
                  double var8 = (double)var2.xf() + var4.nextDouble() * 0.6 + 0.2;
                  double var10 = (double)var2.xg() + var4.nextDouble() * 0.6 + 0.2;
                  double var12 = (double)var2.xj() + var4.nextDouble() * 0.6 + 0.2;
                  var1.a(as.dAx, var8, var10, var12, 0.0, 0.0, 0.0);
               }

               var1.a(var2, var1.L(var2).dg(), 160);
            }
         }
      } else if (!var5 && !this.b(var1, var2, false)) {
         var1.a(var2, Blocks.cPX.yz().a(bgd, var3.b(bgd)), 3);
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (!this.K(var1, var2, var3) && this.bdk == this.D(var1, var2, var3)) {
         var1.a(var2, this, this.c(var1));
      }
   }

   @Override
   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return var4 == ao.dzG ? this.a(var1, var2, var3, var4) : 0;
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(Blocks.cPX);
   }

   @Override
   public boolean yi() {
      return true;
   }

   @Override
   public void c(World var1, b var2, IBlockState var3, Random var4) {
      if (this.bdk) {
         double var5 = (double)var2.xf() + 0.5 + (var4.nextDouble() - 0.5) * 0.2;
         double var7 = (double)var2.xg() + 0.7 + (var4.nextDouble() - 0.5) * 0.2;
         double var9 = (double)var2.xj() + 0.5 + (var4.nextDouble() - 0.5) * 0.2;
         ao var11 = var3.b(bgd);
         if (var11.atx().atB()) {
            ao var12 = var11.ato();
            double var13 = 0.27;
            var5 += 0.27 * (double)var12.att();
            var7 += 0.22;
            var9 += 0.27 * (double)var12.atv();
         }

         var1.a(as.dAQ, var5, var7, var9, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public Item e(World var1, b var2) {
      return Item.I(Blocks.cPX);
   }

   @Override
   public boolean j(Block var1) {
      return var1 == Blocks.cPW || var1 == Blocks.cPX;
   }
}
