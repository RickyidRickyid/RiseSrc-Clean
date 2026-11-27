package hackclient.rise;

import lombok.Generated;

public enum gh {
   kV(gi.lb),
   kW(gi.lc),
   kX(gi.la);

   final gi kY;
   private static final gh[] kZ = dZ();

   @Generated
   public gi dY() {
      return this.kY;
   }

   @Generated
   private gh(gi var3) {
      this.kY = var3;
   }

   private static gh[] dZ() {
      return new gh[]{kV, kW, kX};
   }
}
