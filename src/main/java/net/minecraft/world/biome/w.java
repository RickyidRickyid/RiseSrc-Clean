package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.al;
import net.minecraft.world.gen.feature.am;
import net.minecraft.world.gen.feature.ao;

public class w extends j {
   private final boolean dLc;
   private static final IBlockState dLd = Blocks.cOJ.yz().a(BlockOldLog.baK, BlockPlanks$EnumType.bbk);
   private static final IBlockState dLe = Blocks.cOL.yz().a(BlockOldLeaf.baJ, BlockPlanks$EnumType.bbk).a(BlockLeaves.aZX, false);
   private static final IBlockState dLf = Blocks.cOL.yz().a(BlockOldLeaf.baJ, BlockPlanks$EnumType.bbh).a(BlockLeaves.aZX, false);

   public w(int var1, boolean var2) {
      super(var1);
      this.dLc = var2;
      if (var2) {
         this.dKx.dIR = 2;
      } else {
         this.dKx.dIR = 50;
      }

      this.dKx.dIT = 25;
      this.dKx.dIS = 4;
      if (!var2) {
         this.dKy.add(new m(net.minecraft.entity.passive.j.class, 2, 1, 1));
      }

      this.dKz.add(new m(net.minecraft.entity.passive.d.class, 10, 4, 4));
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return (net.minecraft.world.gen.feature.a)(var1.nextInt(10) == 0
         ? this.dKG
         : (
            var1.nextInt(2) == 0
               ? new net.minecraft.world.gen.feature.af(dLd, dLf)
               : (
                  !this.dLc && var1.nextInt(3) == 0
                     ? new net.minecraft.world.gen.feature.x(false, 10, 20, dLd, dLe)
                     : new al(false, 4 + var1.nextInt(7), dLd, dLe, true)
               )
         ));
   }

   @Override
   public ao k(Random var1) {
      return var1.nextInt(4) == 0
         ? new net.minecraft.world.gen.feature.ak(BlockTallGrass$EnumType.bfY)
         : new net.minecraft.world.gen.feature.ak(BlockTallGrass$EnumType.bfX);
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      super.a(var1, var2, var3);
      int var4 = var2.nextInt(16) + 8;
      int var5 = var2.nextInt(16) + 8;
      int var6 = var2.nextInt(var1.aQ(var3.C(var4, 0, var5)).xg() * 2);
      new net.minecraft.world.gen.feature.z().b(var1, var2, var3.C(var4, var6, var5));
      am var7 = new am();

      for (int var10 = 0; var10 < 50; var10++) {
         var6 = var2.nextInt(16) + 8;
         short var8 = 128;
         int var9 = var2.nextInt(16) + 8;
         var7.b(var1, var2, var3.C(var6, 128, var9));
      }
   }
}
