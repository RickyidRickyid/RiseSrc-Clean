package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.world.World;

public class v extends cb {
   private boolean dTQ;

   public v() {
   }

   public v(World var1, Random var2, int var3, int var4, int var5) {
      super(var3, var4);
      List var6 = cx.a(var2, var5);
      dk var7 = new dk(var1.awb(), 0, var2, (var3 << 4) + 2, (var4 << 4) + 2, var6, var5);
      this.dVg.add(var7);
      var7.a(var7, this.dVg, var2);
      List var8 = var7.dWg;
      List var9 = var7.dWf;

      while (!var8.isEmpty() || !var9.isEmpty()) {
         if (var8.isEmpty()) {
            int var10 = var2.nextInt(var9.size());
            y var11 = (y)var9.remove(var10);
            var11.a(var7, this.dVg, var2);
         } else {
            int var13 = var2.nextInt(var8.size());
            y var15 = (y)var8.remove(var13);
            var15.a(var7, this.dVg, var2);
         }
      }

      this.Vv();
      int var14 = 0;

      for (y var12 : this.dVg) {
         if (!(var12 instanceof dj)) {
            var14++;
         }
      }

      this.dTQ = var14 > 2;
   }

   @Override
   public boolean azu() {
      return this.dTQ;
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      var1.o("Valid", this.dTQ);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dTQ = var1.eR("Valid");
   }
}
