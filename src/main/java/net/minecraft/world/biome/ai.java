package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.ao;

public class ai extends j {
   private static final net.minecraft.world.gen.feature.ai dLt = new net.minecraft.world.gen.feature.ai();
   private static final net.minecraft.world.gen.feature.aj dLu = new net.minecraft.world.gen.feature.aj(false);
   private static final net.minecraft.world.gen.feature.y dLv = new net.minecraft.world.gen.feature.y(false, false);
   private static final net.minecraft.world.gen.feature.y dLw = new net.minecraft.world.gen.feature.y(false, true);
   private static final net.minecraft.world.gen.feature.e dLx = new net.minecraft.world.gen.feature.e(Blocks.cPq, 0);
   private final int dLy;

   public ai(int var1, int var2) {
      super(var1);
      this.dLy = var2;
      this.dKz.add(new m(net.minecraft.entity.passive.ai.class, 8, 4, 4));
      this.dKx.dIR = 10;
      if (var2 != 1 && var2 != 2) {
         this.dKx.dIT = 1;
         this.dKx.dIV = 1;
      } else {
         this.dKx.dIT = 7;
         this.dKx.dIU = 1;
         this.dKx.dIV = 3;
      }
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return (net.minecraft.world.gen.feature.a)((this.dLy == 1 || this.dLy == 2) && var1.nextInt(3) == 0
         ? (this.dLy != 2 && var1.nextInt(13) != 0 ? dLv : dLw)
         : (var1.nextInt(3) == 0 ? dLt : dLu));
   }

   @Override
   public ao k(Random var1) {
      return var1.nextInt(5) > 0
         ? new net.minecraft.world.gen.feature.ak(BlockTallGrass$EnumType.bfY)
         : new net.minecraft.world.gen.feature.ak(BlockTallGrass$EnumType.bfX);
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      if (this.dLy == 1 || this.dLy == 2) {
         int var4 = var2.nextInt(3);

         for (int var5 = 0; var5 < var4; var5++) {
            int var6 = var2.nextInt(16) + 8;
            int var7 = var2.nextInt(16) + 8;
            net.minecraft.util.b var8 = var1.aQ(var3.C(var6, 0, var7));
            dLx.b(var1, var2, var8);
         }
      }

      dKm.a(BlockDoublePlant$EnumPlantType.aXI);

      for (int var9 = 0; var9 < 7; var9++) {
         int var10 = var2.nextInt(16) + 8;
         int var11 = var2.nextInt(16) + 8;
         int var12 = var2.nextInt(var1.aQ(var3.C(var10, 0, var11)).xg() + 32);
         dKm.b(var1, var2, var3.C(var10, var12, var11));
      }

      super.a(var1, var2, var3);
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.world.chunk.f var3, int var4, int var5, double var6) {
      if (this.dLy == 1 || this.dLy == 2) {
         this.dKp = Blocks.cOu.yz();
         this.dKq = Blocks.cOv.yz();
         if (var6 > 1.75) {
            this.dKp = Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXd);
         } else if (var6 > -0.95) {
            this.dKp = Blocks.cOv.yz().a(BlockDirt.aXa, BlockDirt$DirtType.aXe);
         }
      }

      this.b(var1, var2, var3, var4, var5, var6);
   }

   @Override
   protected j in(int var1) {
      return this.dKE == j.dKb.dKE
         ? new ai(var1, 2).s(5858897, true).gG("Mega Spruce Taiga").ik(5159473).C(0.25F, 0.8F).a(new l(this.dKs, this.dKt))
         : super.in(var1);
   }
}
