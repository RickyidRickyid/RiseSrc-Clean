import hackclient.rise.a;
import java.io.File;
import java.util.Arrays;
import net.minecraft.client.main.Main;

public class Start {
   public static void main(String[] var0) {
      String var1 = System.getProperty("user.home", ".");
      String var2 = System.getenv("APPDATA");
      String var3 = var2 != null ? var2 : var1;
      File var4 = new File(var3, ".minecraft/");
      boolean var5 = !System.getProperty("os.name").toLowerCase().contains("mac");
      Main.main(
         concat(
            new String[]{
               "--version",
               a.b,
               "--accessToken",
               "0",
               var5 ? "--gameDir" : "",
               var5 ? new File(var4, ".").getAbsolutePath() : "",
               "--assetsDir",
               var5 ? new File(var4, "assets/").getAbsolutePath() : "assets",
               "--assetIndex",
               "1.8",
               "--userProperties",
               "{}"
            },
            var0
         )
      );
   }

   public static <T> T[] concat(T[] var0, T[] var1) {
      Object[] var2 = Arrays.copyOf(var0, var0.length + var1.length);
      System.arraycopy(var1, 0, var2, var0.length, var1.length);
      return (T[])var2;
   }
}
