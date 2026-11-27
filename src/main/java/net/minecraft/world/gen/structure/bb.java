package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

public class bb extends o {
   private int dUD = 32;
   private int dUE = 5;
   public static final List<net.minecraft.world.biome.j> dUF = Arrays.asList(
      net.minecraft.world.biome.j.dJv,
      net.minecraft.world.biome.j.dJT,
      net.minecraft.world.biome.j.dJC,
      net.minecraft.world.biome.j.dJF,
      net.minecraft.world.biome.j.dJG
   );
   private static final List<net.minecraft.world.biome.m> dUG = Lists.newArrayList();

   public bb() {
   }

   public bb(Map<String, String> var1) {
      this();

      for (Entry var3 : var1.entrySet()) {
         if (((String)var3.getKey()).equals("spacing")) {
            this.dUD = net.minecraft.util.bt.j((String)var3.getValue(), this.dUD, 1);
         } else if (((String)var3.getKey()).equals("separation")) {
            this.dUE = net.minecraft.util.bt.j((String)var3.getValue(), this.dUE, 1);
         }
      }
   }

   @Override
   public String azq() {
      return "Monument";
   }

   @Override
   protected boolean bm(int var1, int var2) {
      int var3 = var1;
      int var4 = var2;
      if (var1 < 0) {
         var1 -= this.dUD - 1;
      }

      if (var2 < 0) {
         var2 -= this.dUD - 1;
      }

      int var5 = var1 / this.dUD;
      int var6 = var2 / this.dUD;
      Random var7 = this.bes.K(var5, var6, 10387313);
      var5 *= this.dUD;
      var6 *= this.dUD;
      var5 += (var7.nextInt(this.dUD - this.dUE) + var7.nextInt(this.dUD - this.dUE)) / 2;
      var6 += (var7.nextInt(this.dUD - this.dUE) + var7.nextInt(this.dUD - this.dUE)) / 2;
      if (var3 == var5 && var4 == var6) {
         return this.bes.awb().b(new net.minecraft.util.b(var3 * 16 + 8, 64, var4 * 16 + 8), null) != net.minecraft.world.biome.j.dJT
            ? false
            : this.bes.awb().a(var3 * 16 + 8, var4 * 16 + 8, 29, dUF);
      } else {
         return false;
      }
   }

   @Override
   protected cb bn(int var1, int var2) {
      return new bc(this.bes, this.tc, var1, var2);
   }

   public List<net.minecraft.world.biome.m> azJ() {
      return dUG;
   }

   static {
      dUG.add(new net.minecraft.world.biome.m(net.minecraft.entity.monster.r.class, 1, 2, 4));
   }
}
