package net.optifine.shaders.config;

import net.optifine.shaders.ah;

public class s extends o {
   public s(String var1) {
      super(var1, null, null, new String[0], null, null);
   }

   @Override
   public String aIT() {
      return ah.ak("screen." + this.getName(), this.getName());
   }

   @Override
   public String aIP() {
      return ah.ak("screen." + this.getName() + ".comment", null);
   }
}
