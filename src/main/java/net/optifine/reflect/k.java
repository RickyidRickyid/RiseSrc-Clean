package net.optifine.reflect;

public class k {
   private final h ews;
   private final Class ewt;
   private int ewu;
   private j[] ewv;

   public k(h var1, Class var2, int var3) {
      this.ews = var1;
      this.ewt = var2;
      if (var1.aEm() && var2 != null) {
         this.ewv = new j[var3];

         for (int var4 = 0; var4 < this.ewv.length; var4++) {
            this.ewv[var4] = new j(var1, var2, var4);
         }
      }
   }

   public h aEr() {
      return this.ews;
   }

   public Class aEs() {
      return this.ewt;
   }

   public int Js() {
      return this.ewu;
   }

   public j jA(int var1) {
      return var1 >= 0 && var1 < this.ewv.length ? this.ewv[var1] : null;
   }
}
