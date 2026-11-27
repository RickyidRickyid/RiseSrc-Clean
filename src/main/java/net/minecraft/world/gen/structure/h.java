package net.minecraft.world.gen.structure;

import java.util.Map;
import java.util.Map.Entry;

public class h extends o {
   private double dTo = 0.004;

   public h() {
   }

   @Override
   public String azq() {
      return "Mineshaft";
   }

   public h(Map<String, String> var1) {
      for (Entry var3 : var1.entrySet()) {
         if (((String)var3.getKey()).equals("chance")) {
            this.dTo = net.minecraft.util.bt.d((String)var3.getValue(), this.dTo);
         }
      }
   }

   @Override
   protected boolean bm(int var1, int var2) {
      return this.tc.nextDouble() < this.dTo && this.tc.nextInt(80) < Math.max(Math.abs(var1), Math.abs(var2));
   }

   @Override
   protected cb bn(int var1, int var2) {
      return new ah(this.bes, this.tc, var1, var2);
   }
}
