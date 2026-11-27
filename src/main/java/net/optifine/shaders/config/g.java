package net.optifine.shaders.config;

public class g extends f {
   public static final String[] eJN = new String[]{"default", "fast", "fancy", "off"};
   public static final String[] eJO = new String[]{"Default", "Fast", "Fancy", "OFF"};

   public g(String var1, String var2, int var3) {
      super(var1, eJN, var2, eJO, var3);
   }

   public boolean aCv() {
      return this.aIf() == 0;
   }

   public boolean aIl() {
      return this.aIf() == 1;
   }

   public boolean aIm() {
      return this.aIf() == 2;
   }

   public boolean aIn() {
      return this.aIf() == 3;
   }

   @Override
   public boolean jg(String var1) {
      if (net.minecraft.src.a.a(var1, "none")) {
         var1 = "off";
      }

      return super.jg(var1);
   }
}
