package hackclient.rise;

import lombok.Generated;

public final class aen {
   public static aeo sF() {
      String var0 = System.getProperty("os.name").toLowerCase();
      return var0.contains("win")
         ? aeo.aHA
         : (
            var0.contains("mac")
               ? aeo.aHB
               : (
                  var0.contains("solaris")
                     ? aeo.aHz
                     : (var0.contains("sunos") ? aeo.aHz : (var0.contains("linux") ? aeo.aHy : (var0.contains("unix") ? aeo.aHy : aeo.aHC)))
               )
         );
   }

   @Generated
   private aen() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
