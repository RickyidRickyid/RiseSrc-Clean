package net.minecraft.world.storage;

import net.minecraft.world.ao;

public class j implements Comparable<j> {
   private final String dWO;
   private final String dWP;
   private final long dWQ;
   private final long dWR;
   private final boolean dWS;
   private final ao dWT;
   private final boolean dWU;
   private final boolean dWV;

   public j(String var1, String var2, long var3, long var5, ao var7, boolean var8, boolean var9, boolean var10) {
      this.dWO = var1;
      this.dWP = var2;
      this.dWQ = var3;
      this.dWR = var5;
      this.dWT = var7;
      this.dWS = var8;
      this.dWU = var9;
      this.dWV = var10;
   }

   public String aAp() {
      return this.dWO;
   }

   public String getDisplayName() {
      return this.dWP;
   }

   public long akK() {
      return this.dWR;
   }

   public boolean aAq() {
      return this.dWS;
   }

   public long aAe() {
      return this.dWQ;
   }

   public int a(j var1) {
      return this.dWQ < var1.dWQ ? 1 : (this.dWQ > var1.dWQ ? -1 : this.dWO.compareTo(var1.dWO));
   }

   public ao aAr() {
      return this.dWT;
   }

   public boolean aAh() {
      return this.dWU;
   }

   public boolean aAs() {
      return this.dWV;
   }
}
