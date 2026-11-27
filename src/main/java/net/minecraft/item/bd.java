package net.minecraft.item;

import com.google.common.collect.Maps;
import java.util.Map;

public enum bd {
   cZu(0, "cod", 2, 0.1F, 5, 0.6F),
   cZv(1, "salmon", 2, 0.1F, 6, 0.8F),
   cZw(2, "clownfish", 1, 0.1F),
   cZx(3, "pufferfish", 1, 0.1F);

   private static final Map<Integer, bd> cZy = Maps.newHashMap();
   private final int cZz;
   private final String cZA;
   private final int cZB;
   private final float cZC;
   private final int cZD;
   private final float cZE;
   private boolean cZF = false;

   private bd(int var3, String var4, int var5, float var6, int var7, float var8) {
      this.cZz = var3;
      this.cZA = var4;
      this.cZB = var5;
      this.cZC = var6;
      this.cZD = var7;
      this.cZE = var8;
      this.cZF = true;
   }

   private bd(int var3, String var4, int var5, float var6) {
      this.cZz = var3;
      this.cZA = var4;
      this.cZB = var5;
      this.cZC = var6;
      this.cZD = 0;
      this.cZE = 0.0F;
      this.cZF = false;
   }

   public int yP() {
      return this.cZz;
   }

   public String yo() {
      return this.cZA;
   }

   public int aeB() {
      return this.cZB;
   }

   public float aeC() {
      return this.cZC;
   }

   public int aeD() {
      return this.cZD;
   }

   public float aeE() {
      return this.cZE;
   }

   public boolean aeF() {
      return this.cZF;
   }

   public static bd fZ(int var0) {
      bd var1 = cZy.get(var0);
      return var1 == null ? cZu : var1;
   }

   public static bd aG(ItemStack var0) {
      return var0.bP() instanceof bc ? fZ(var0.yP()) : cZu;
   }

   static {
      for (bd var3 : values()) {
         cZy.put(var3.yP(), var3);
      }
   }
}
