package net.minecraft.world.biome;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class af extends j {
   private final boolean dLq;
   private final net.minecraft.world.gen.feature.u dLr = new net.minecraft.world.gen.feature.u();
   private final net.minecraft.world.gen.feature.t dLs = new net.minecraft.world.gen.feature.t(4);

   public af(int var1, boolean var2) {
      super(var1);
      this.dLq = var2;
      if (var2) {
         this.dKp = Blocks.cQb.yz();
      }

      this.dKz.clear();
   }

   @Override
   public void a(World var1, Random var2, net.minecraft.util.b var3) {
      if (this.dLq) {
         for (int var4 = 0; var4 < 3; var4++) {
            int var5 = var2.nextInt(16) + 8;
            int var6 = var2.nextInt(16) + 8;
            this.dLr.b(var1, var2, var1.aQ(var3.C(var5, 0, var6)));
         }

         for (int var7 = 0; var7 < 2; var7++) {
            int var8 = var2.nextInt(16) + 8;
            int var9 = var2.nextInt(16) + 8;
            this.dLs.b(var1, var2, var1.aQ(var3.C(var8, 0, var9)));
         }
      }

      super.a(var1, var2, var3);
   }

   @Override
   public net.minecraft.world.gen.feature.a j(Random var1) {
      return new net.minecraft.world.gen.feature.aj(false);
   }

   @Override
   protected j in(int var1) {
      j var2 = new af(var1, true).s(13828095, true).gG(this.dKn + " Spikes").axH().C(0.0F, 0.5F).a(new l(this.dKs + 0.1F, this.dKt + 0.1F));
      var2.dKs = this.dKs + 0.3F;
      var2.dKt = this.dKt + 0.4F;
      return var2;
   }
}
