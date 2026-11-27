package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class r extends j {
   private final int dKS;
   protected static final net.minecraft.world.gen.feature.o dKT = new net.minecraft.world.gen.feature.o(false, true);
   protected static final net.minecraft.world.gen.feature.o dKU = new net.minecraft.world.gen.feature.o(false, false);
   protected static final net.minecraft.world.gen.feature.g dKV = new net.minecraft.world.gen.feature.g(false);

   public r(int var1, int var2) {
      super(var1);
      this.dKS = var2;
      this.dKx.dIR = 10;
      this.dKx.dIT = 2;
      if (this.dKS == 1) {
         this.dKx.dIR = 6;
         this.dKx.dIS = 100;
         this.dKx.dIT = 1;
      }

      this.ik(5159473);
      this.C(0.7F, 0.8F);
      if (this.dKS == 2) {
         this.dKo = 353825;
         this.lr = 3175492;
         this.C(0.6F, 0.6F);
      }

      if (this.dKS == 0) {
         this.dKz.add(new m(net.minecraft.entity.passive.ai.class, 5, 4, 4));
      }

      if (this.dKS == 3) {
         this.dKx.dIR = -999;
      }
   }

   @Override
   protected j s(int var1, boolean var2) {
      if (this.dKS == 2) {
         this.dKo = 353825;
         this.lr = var1;
         if (var2) {
            this.dKo = (this.dKo & 16711422) >> 1;
         }

         return this;
      } else {
         return super.s(var1, var2);
      }
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return (net.minecraft.world.gen.feature.a)(this.dKS == 3 && var1.nextInt(3) > 0 ? dKV : (this.dKS != 2 && var1.nextInt(5) != 0 ? this.dKF : dKU));
   }

   @Override
   public BlockFlower$EnumFlowerType a(Random var1, net.minecraft.util.b var2) {
      if (this.dKS == 1) {
         double var3 = bt.aj((1.0 + dKl.E((double)var2.xf() / 48.0, (double)var2.xj() / 48.0)) / 2.0, 0.0, 0.9999);
         BlockFlower$EnumFlowerType var5 = BlockFlower$EnumFlowerType.values()[(int)(var3 * (double)BlockFlower$EnumFlowerType.values().length)];
         return var5 == BlockFlower$EnumFlowerType.aYA ? BlockFlower$EnumFlowerType.aYz : var5;
      } else {
         return super.a(var1, var2);
      }
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      if (this.dKS == 3) {
         for (int var4 = 0; var4 < 4; var4++) {
            for (int var5 = 0; var5 < 4; var5++) {
               int var6 = var4 * 4 + 1 + 8 + var2.nextInt(3);
               int var7 = var5 * 4 + 1 + 8 + var2.nextInt(3);
               net.minecraft.util.b var8 = var1.aQ(var3.C(var6, 0, var7));
               if (var2.nextInt(20) == 0) {
                  net.minecraft.world.gen.feature.b var9 = new net.minecraft.world.gen.feature.b();
                  var9.b(var1, var2, var8);
               } else {
                  net.minecraft.world.gen.feature.a var16 = this.j(var2);
                  var16.azj();
                  if (var16.b(var1, var2, var8)) {
                     var16.c(var1, var2, var8);
                  }
               }
            }
         }
      }

      int var11 = var2.nextInt(5) - 3;
      if (this.dKS == 1) {
         var11 += 2;
      }

      for (int var12 = 0; var12 < var11; var12++) {
         int var13 = var2.nextInt(3);
         if (var13 == 0) {
            dKm.a(BlockDoublePlant$EnumPlantType.aXG);
         } else if (var13 == 1) {
            dKm.a(BlockDoublePlant$EnumPlantType.aXJ);
         } else if (var13 == 2) {
            dKm.a(BlockDoublePlant$EnumPlantType.aXK);
         }

         for (int var14 = 0; var14 < 5; var14++) {
            int var15 = var2.nextInt(16) + 8;
            int var17 = var2.nextInt(16) + 8;
            int var10 = var2.nextInt(var1.aQ(var3.C(var15, 0, var17)).xg() + 32);
            if (dKm.b(var1, var2, new net.minecraft.util.b(var3.xf() + var15, var10, var3.xj() + var17))) {
               break;
            }
         }
      }

      super.a(var1, var2, var3);
   }

   @Override
   public int bj(net.minecraft.util.b var1) {
      int var2 = super.bj(var1);
      return this.dKS == 3 ? (var2 & 16711422) + 2634762 >> 1 : var2;
   }

   @Override
   protected j in(int var1) {
      if (this.dKE == j.dJz.dKE) {
         r var2 = new r(var1, 1);
         var2.a(new l(this.dKs, this.dKt + 0.2F));
         var2.gG("Flower Forest");
         var2.s(6976549, true);
         var2.ik(8233509);
         return var2;
      } else {
         return (j)(this.dKE != j.dJW.dKE && this.dKE != j.dJX.dKE ? new s(this, var1, this) : new t(this, var1, this));
      }
   }
}
