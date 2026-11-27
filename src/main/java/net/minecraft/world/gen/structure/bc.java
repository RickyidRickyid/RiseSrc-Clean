package net.minecraft.world.gen.structure;

import com.google.common.collect.Sets;
import java.util.Random;
import java.util.Set;
import net.minecraft.world.World;

public class bc extends cb {
   private final Set<net.minecraft.world.b> dUH = Sets.newHashSet();
   private boolean dUI;

   public bc() {
   }

   public bc(World var1, Random var2, int var3, int var4) {
      super(var3, var4);
      this.a(var1, var2, var3, var4);
   }

   private void a(World var1, Random var2, int var3, int var4) {
      var2.setSeed(var1.awp());
      long var5 = var2.nextLong();
      long var7 = var2.nextLong();
      long var9 = (long)var3 * var5;
      long var11 = (long)var4 * var7;
      var2.setSeed(var9 ^ var11 ^ var1.awp());
      int var13 = var3 * 16 + 8 - 29;
      int var14 = var4 * 16 + 8 - 29;
      net.minecraft.util.ao var15 = net.minecraft.util.ar.dAj.g(var2);
      this.dVg.add(new bn(var2, var13, var14, var15));
      this.Vv();
      this.dUI = true;
   }

   @Override
   public void b(World var1, Random var2, w var3) {
      if (!this.dUI) {
         this.dVg.clear();
         this.a(var1, var2, this.azP(), this.azQ());
      }

      super.b(var1, var2, var3);
   }

   @Override
   public boolean b(net.minecraft.world.b var1) {
      return !this.dUH.contains(var1) && super.b(var1);
   }

   @Override
   public void c(net.minecraft.world.b var1) {
      super.c(var1);
      this.dUH.add(var1);
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      net.minecraft.nbt.v var2 = new net.minecraft.nbt.v();

      for (net.minecraft.world.b var4 : this.dUH) {
         net.minecraft.nbt.n var5 = new net.minecraft.nbt.n();
         var5.B("X", var4.dFa);
         var5.B("Z", var4.dFb);
         var2.a(var5);
      }

      var1.b("Processed", var2);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      if (var1.C("Processed", 9)) {
         net.minecraft.nbt.v var2 = var1.D("Processed", 10);

         for (int var3 = 0; var3 < var2.afE(); var3++) {
            net.minecraft.nbt.n var4 = var2.gi(var3);
            this.dUH.add(new net.minecraft.world.b(var4.eJ("X"), var4.eJ("Z")));
         }
      }
   }
}
