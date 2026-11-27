package net.optifine.expr;

public enum y {
   emD("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_:."),
   emE("0123456789", "0123456789."),
   emF("+-*/%!&|<>=", "&|="),
   emG(","),
   emH("("),
   emI(")");

   private final String emJ;
   private final String emK;
   public static final y[] emL = values();

   private y(String var3) {
      this(var3, "");
   }

   private y(String var3, String var4) {
      this.emJ = var3;
      this.emK = var4;
   }

   public String aDs() {
      return this.emJ;
   }

   public String aDt() {
      return this.emK;
   }

   public static y p(char var0) {
      for (int var1 = 0; var1 < emL.length; var1++) {
         y var2 = emL[var1];
         if (var2.aDs().indexOf(var0) >= 0) {
            return var2;
         }
      }

      return null;
   }

   public boolean q(char var1) {
      return this.emK.indexOf(var1) >= 0;
   }
}
