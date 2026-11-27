package net.minecraft.network;

public class ap {
   private final String ddS;
   private final int ddT;

   public ap(String var1, int var2) {
      this.ddS = var1;
      this.ddT = var2;
   }

   public String getName() {
      return this.ddS;
   }

   public int agr() {
      return this.ddT;
   }
}
