package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

public class k extends o {
   private static final List<net.minecraft.world.biome.j> dTq = Arrays.asList(
      net.minecraft.world.biome.j.dJx,
      net.minecraft.world.biome.j.dJM,
      net.minecraft.world.biome.j.dJQ,
      net.minecraft.world.biome.j.dJR,
      net.minecraft.world.biome.j.dJB
   );
   private final List<net.minecraft.world.biome.m> dTr = Lists.newArrayList();
   private int dTs = 32;
   private final int dTt = 8;

   public k() {
      this.dTr.add(new net.minecraft.world.biome.m(net.minecraft.entity.monster.at.class, 1, 1, 1));
   }

   public k(Map<String, String> var1) {
      this();

      for (Entry var3 : var1.entrySet()) {
         if (((String)var3.getKey()).equals("distance")) {
            this.dTs = net.minecraft.util.bt.j((String)var3.getValue(), this.dTs, this.dTt + 1);
         }
      }
   }

   @Override
   public String azq() {
      return "Temple";
   }

   @Override
   protected boolean bm(int var1, int var2) {
      int var3 = var1;
      int var4 = var2;
      if (var1 < 0) {
         var1 -= this.dTs - 1;
      }

      if (var2 < 0) {
         var2 -= this.dTs - 1;
      }

      int var5 = var1 / this.dTs;
      int var6 = var2 / this.dTs;
      Random var7 = this.bes.K(var5, var6, 14357617);
      var5 *= this.dTs;
      var6 *= this.dTs;
      var5 += var7.nextInt(this.dTs - this.dTt);
      var6 += var7.nextInt(this.dTs - this.dTt);
      if (var3 == var5 && var4 == var6) {
         net.minecraft.world.biome.j var8 = this.bes.awb().bl(new net.minecraft.util.b(var3 * 16 + 8, 0, var4 * 16 + 8));
         if (var8 == null) {
            return false;
         }

         for (net.minecraft.world.biome.j var10 : dTq) {
            if (var8 == var10) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   protected cb bn(int var1, int var2) {
      return new l(this.bes, this.tc, var1, var2);
   }

   public boolean bu(net.minecraft.util.b var1) {
      cb var2 = this.bw(var1);
      if (var2 != null && var2 instanceof l && !var2.dVg.isEmpty()) {
         y var3 = var2.dVg.getFirst();
         return var3 instanceof g;
      } else {
         return false;
      }
   }

   public List<net.minecraft.world.biome.m> azs() {
      return this.dTr;
   }
}
