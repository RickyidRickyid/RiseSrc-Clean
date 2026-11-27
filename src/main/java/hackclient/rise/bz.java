package hackclient.rise;

import lombok.Generated;

public enum bz {
   gw("b"),
   gx("a"),
   gy("c"),
   gz("b");

   private final String gA;
   private static final bz[] gB = cc();

   private bz(String var3) {
      this.gA = var3;
   }

   @Generated
   public String bU() {
      return this.gA;
   }

   private static bz[] cc() {
      return new bz[]{gw, gx, gy, gz};
   }
}
