package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.world.World;

public class ad extends j {
   private static final net.minecraft.world.gen.feature.ae dLp = new net.minecraft.world.gen.feature.ae(false);

   protected ad(int var1) {
      super(var1);
      this.dKz.add(new m(net.minecraft.entity.passive.f.class, 1, 2, 6));
      this.dKx.dIR = 1;
      this.dKx.dIS = 4;
      this.dKx.dIT = 20;
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return (net.minecraft.world.gen.feature.a)(var1.nextInt(5) > 0 ? dLp : this.dKF);
   }

   @Override
   protected j in(int var1) {
      ae var2 = new ae(var1, this);
      var2.dKu = (this.dKu + 1.0F) * 0.5F;
      var2.dKs = this.dKs * 0.5F + 0.3F;
      var2.dKt = this.dKt * 0.5F + 1.2F;
      return var2;
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      dKm.a(BlockDoublePlant$EnumPlantType.aXH);

      for (int var4 = 0; var4 < 7; var4++) {
         int var5 = var2.nextInt(16) + 8;
         int var6 = var2.nextInt(16) + 8;
         int var7 = var2.nextInt(var1.aQ(var3.C(var5, 0, var6)).xg() + 32);
         dKm.b(var1, var2, var3.C(var5, var7, var6));
      }

      super.a(var1, var2, var3);
   }
}
