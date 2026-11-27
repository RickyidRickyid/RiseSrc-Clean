package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.world.World;

public class ab extends j {
   protected boolean dLo;

   protected ab(int var1) {
      super(var1);
      this.C(0.8F, 0.4F);
      this.a(dJj);
      this.dKz.add(new m(net.minecraft.entity.passive.f.class, 5, 2, 6));
      this.dKx.dIR = -999;
      this.dKx.dIS = 4;
      this.dKx.dIT = 10;
   }

   @Override
   public BlockFlower$EnumFlowerType a(Random var1, net.minecraft.util.b var2) {
      double var3 = dKl.E((double)var2.xf() / 200.0, (double)var2.xj() / 200.0);
      if (var3 < -0.8) {
         int var6 = var1.nextInt(4);
         switch (var6) {
            case 0:
               return BlockFlower$EnumFlowerType.aYE;
            case 1:
               return BlockFlower$EnumFlowerType.aYD;
            case 2:
               return BlockFlower$EnumFlowerType.aYG;
            case 3:
            default:
               return BlockFlower$EnumFlowerType.aYF;
         }
      } else if (var1.nextInt(3) > 0) {
         int var5 = var1.nextInt(3);
         return var5 == 0 ? BlockFlower$EnumFlowerType.aYz : (var5 == 1 ? BlockFlower$EnumFlowerType.aYC : BlockFlower$EnumFlowerType.aYH);
      } else {
         return BlockFlower$EnumFlowerType.aYy;
      }
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      double var4 = dKl.E((double)(var3.xf() + 8) / 200.0, (double)(var3.xj() + 8) / 200.0);
      if (var4 < -0.8) {
         this.dKx.dIS = 15;
         this.dKx.dIT = 5;
      } else {
         this.dKx.dIS = 4;
         this.dKx.dIT = 10;
         dKm.a(BlockDoublePlant$EnumPlantType.aXH);

         for (int var6 = 0; var6 < 7; var6++) {
            int var7 = var2.nextInt(16) + 8;
            int var8 = var2.nextInt(16) + 8;
            int var9 = var2.nextInt(var1.aQ(var3.C(var7, 0, var8)).xg() + 32);
            dKm.b(var1, var2, var3.C(var7, var9, var8));
         }
      }

      if (this.dLo) {
         dKm.a(BlockDoublePlant$EnumPlantType.aXF);

         for (int var10 = 0; var10 < 10; var10++) {
            int var11 = var2.nextInt(16) + 8;
            int var12 = var2.nextInt(16) + 8;
            int var13 = var2.nextInt(var1.aQ(var3.C(var11, 0, var12)).xg() + 32);
            dKm.b(var1, var2, var3.C(var11, var13, var12));
         }
      }

      super.a(var1, var2, var3);
   }

   @Override
   protected j in(int var1) {
      ab var2 = new ab(var1);
      var2.gG("Sunflower Plains");
      var2.dLo = true;
      var2.il(9286496);
      var2.dKo = 14273354;
      return var2;
   }
}
