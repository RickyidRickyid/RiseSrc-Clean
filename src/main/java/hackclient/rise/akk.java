package hackclient.rise;

public class akk {
   private static final String aUJ = System.getProperty("os.name").toLowerCase();

   public static akl xc() {
      if (aUJ.contains("win")) {
         return akl.aUK;
      } else if (aUJ.contains("mac")) {
         return akl.aUL;
      } else if (!aUJ.contains("nix") && !aUJ.contains("nux") && !aUJ.contains("aix")) {
         System.exit(0);
         return null;
      } else {
         return akl.aUM;
      }
   }
}
