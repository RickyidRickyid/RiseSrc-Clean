package hackclient.rise;

import lombok.Generated;

public enum cb {
   gG("Off"),
   gH("Rise"),
   gI("Traditional"),
   gJ("Backwards Sprint");

   final String gK;
   private static final cb[] gL = cd();

   @Override
   public String toString() {
      return this.gK;
   }

   @Generated
   private cb(String var3) {
      this.gK = var3;
   }

   private static cb[] cd() {
      return new cb[]{gG, gH, gI, gJ};
   }
}
