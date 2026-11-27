package net.minecraft.world;

public enum f {
   dFh(0, "options.difficulty.peaceful"),
   dFi(1, "options.difficulty.easy"),
   dFj(2, "options.difficulty.normal"),
   dFk(3, "options.difficulty.hard");

   private static final f[] dFl = new f[values().length];
   private final int dFm;
   private final String dFn;

   private f(int var3, String var4) {
      this.dFm = var3;
      this.dFn = var4;
   }

   public int avL() {
      return this.dFm;
   }

   public static f ib(int var0) {
      return dFl[var0 % dFl.length];
   }

   public String avM() {
      return this.dFn;
   }

   static {
      for (f var3 : values()) {
         dFl[var3.dFm] = var3;
      }
   }
}
