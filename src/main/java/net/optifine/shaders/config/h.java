package net.optifine.shaders.config;

import net.optifine.aw;

public class h extends f {
   public static final String[] eJP = new String[]{"default", "true", "false"};
   public static final String[] eJQ = new String[]{"Default", "ON", "OFF"};

   public h(String var1, String var2, int var3) {
      super(var1, eJP, var2, eJQ, var3);
   }

   @Override
   public String aIg() {
      return this.aCv() ? aw.aCr() : (this.aIo() ? aw.aCn() : (this.aIp() ? aw.aCo() : super.aIg()));
   }

   public boolean aCv() {
      return this.aIf() == 0;
   }

   public boolean aIo() {
      return this.aIf() == 1;
   }

   public boolean aIp() {
      return this.aIf() == 2;
   }
}
