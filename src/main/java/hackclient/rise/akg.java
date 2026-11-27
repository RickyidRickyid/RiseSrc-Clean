package hackclient.rise;

import lombok.Generated;

public final class akg implements aeh {
   private static int aUE;

   public static void M(boolean var0) {
      if (aHu.bki != null && aHu.bki.aUE != aUE) {
         if (var0) {
            cq("rise.toggle.enable");
         } else {
            cq("rise.toggle.disable");
         }

         aUE = aHu.bki.aUE;
      }
   }

   public static void cq(String var0) {
      a(var0, 1.0F, 1.0F);
   }

   public static void a(String var0, float var1, float var2) {
      aHu.bkd.a(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, var0, var1, var2, false);
   }

   @Generated
   private akg() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
