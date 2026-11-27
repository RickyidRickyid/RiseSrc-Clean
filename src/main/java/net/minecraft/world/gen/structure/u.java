package net.minecraft.world.gen.structure;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

public class u extends o {
   public static final List<net.minecraft.world.biome.j> dTM = Arrays.asList(
      net.minecraft.world.biome.j.dJw, net.minecraft.world.biome.j.dJx, net.minecraft.world.biome.j.dKe
   );
   private int dTN;
   private int dTO = 32;
   private final int dTP = 8;

   public u() {
   }

   public u(Map<String, String> var1) {
      this();

      for (Entry var3 : var1.entrySet()) {
         if (((String)var3.getKey()).equals("size")) {
            this.dTN = net.minecraft.util.bt.j((String)var3.getValue(), this.dTN, 0);
         } else if (((String)var3.getKey()).equals("distance")) {
            this.dTO = net.minecraft.util.bt.j((String)var3.getValue(), this.dTO, this.dTP + 1);
         }
      }
   }

   @Override
   public String azq() {
      return "Village";
   }

   @Override
   protected boolean bm(int var1, int var2) {
      int var3 = var1;
      int var4 = var2;
      if (var1 < 0) {
         var1 -= this.dTO - 1;
      }

      if (var2 < 0) {
         var2 -= this.dTO - 1;
      }

      int var5 = var1 / this.dTO;
      int var6 = var2 / this.dTO;
      Random var7 = this.bes.K(var5, var6, 10387312);
      var5 *= this.dTO;
      var6 *= this.dTO;
      var5 += var7.nextInt(this.dTO - this.dTP);
      var6 += var7.nextInt(this.dTO - this.dTP);
      return var3 == var5 && var4 == var6 ? this.bes.awb().a(var3 * 16 + 8, var4 * 16 + 8, 0, dTM) : false;
   }

   @Override
   protected cb bn(int var1, int var2) {
      return new v(this.bes, this.tc, var1, var2, this.dTN);
   }
}
