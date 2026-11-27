package net.minecraft.world.biome;

import net.minecraft.init.Blocks;
import net.minecraft.world.gen.feature.ao;

public class i extends h {
   protected ao dJd = new net.minecraft.world.gen.feature.ag(Blocks.cQZ);

   @Override
   protected void a(j var1) {
      this.axE();
      if (this.dIs.nextInt(5) == 0) {
         int var2 = this.dIs.nextInt(16) + 8;
         int var3 = this.dIs.nextInt(16) + 8;
         this.dJd.b(this.dIr, this.dIs, this.dIr.aT(this.dIt.C(var2, 0, var3)));
      }

      if (this.dIt.xf() == 0 && this.dIt.xj() == 0) {
         net.minecraft.entity.boss.b var4 = new net.minecraft.entity.boss.b(this.dIr);
         var4.b(0.0, 128.0, 0.0, this.dIs.nextFloat() * 360.0F, 0.0F);
         this.dIr.H(var4);
      }
   }
}
