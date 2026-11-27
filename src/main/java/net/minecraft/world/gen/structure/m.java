package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

public class m extends o {
   private final List<net.minecraft.world.biome.j> dTu;
   private boolean dTv;
   private net.minecraft.world.b[] dTw = new net.minecraft.world.b[3];
   private double dTx = 32.0;
   private int dTy = 3;

   public m() {
      this.dTu = Lists.newArrayList();

      for (net.minecraft.world.biome.j var4 : net.minecraft.world.biome.j.axS()) {
         if (var4 != null && var4.dKs > 0.0F) {
            this.dTu.add(var4);
         }
      }
   }

   public m(Map<String, String> var1) {
      this();

      for (Entry var3 : var1.entrySet()) {
         if (((String)var3.getKey()).equals("distance")) {
            this.dTx = net.minecraft.util.bt.c((String)var3.getValue(), this.dTx, 1.0);
         } else if (((String)var3.getKey()).equals("count")) {
            this.dTw = new net.minecraft.world.b[net.minecraft.util.bt.j((String)var3.getValue(), this.dTw.length, 1)];
         } else if (((String)var3.getKey()).equals("spread")) {
            this.dTy = net.minecraft.util.bt.j((String)var3.getValue(), this.dTy, 1);
         }
      }
   }

   @Override
   public String azq() {
      return "Stronghold";
   }

   @Override
   protected boolean bm(int var1, int var2) {
      if (!this.dTv) {
         Random var3 = new Random();
         var3.setSeed(this.bes.awp());
         double var4 = var3.nextDouble() * Math.PI * 2.0;
         int var6 = 1;

         for (int var7 = 0; var7 < this.dTw.length; var7++) {
            double var8 = (1.25 * (double)var6 + var3.nextDouble()) * this.dTx * (double)var6;
            int var10 = (int)Math.round(Math.cos(var4) * var8);
            int var11 = (int)Math.round(Math.sin(var4) * var8);
            net.minecraft.util.b var12 = this.bes.awb().a((var10 << 4) + 8, (var11 << 4) + 8, 112, this.dTu, var3);
            if (var12 != null) {
               var10 = var12.xf() >> 4;
               var11 = var12.xj() >> 4;
            }

            this.dTw[var7] = new net.minecraft.world.b(var10, var11);
            var4 += (Math.PI * 2) * (double)var6 / (double)this.dTy;
            if (var7 == this.dTy) {
               var6 += 2 + var3.nextInt(5);
               this.dTy = this.dTy + 1 + var3.nextInt(2);
            }
         }

         this.dTv = true;
      }

      for (net.minecraft.world.b var15 : this.dTw) {
         if (var1 == var15.dFa && var2 == var15.dFb) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected List<net.minecraft.util.b> azt() {
      ArrayList var1 = Lists.newArrayList();

      for (net.minecraft.world.b var5 : this.dTw) {
         if (var5 != null) {
            var1.add(var5.ia(64));
         }
      }

      return var1;
   }

   @Override
   protected cb bn(int var1, int var2) {
      n var3 = new n(this.bes, this.tc, var1, var2);

      while (var3.azO().isEmpty() || ((cr)var3.azO().get(0)).dVF == null) {
         var3 = new n(this.bes, this.tc, var1, var2);
      }

      return var3;
   }
}
