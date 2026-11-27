import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.regex.Pattern;

public final class NativeRuntime {
   public static void prepare() {
      if (System.getProperty("os.name", "").toLowerCase().contains("win")) {
         String var0 = System.getProperty("rise.native.directory", System.getProperty("java.library.path").split(Pattern.quote(File.pathSeparator))[0]);
         Path var1 = Paths.get(var0).toAbsolutePath();

         for (String var5 : new String[]{"libcrypto-3-x64.dll", "libssl-3-x64.dll", "OpenAL64.dll"}) {
            Path var6 = var1.resolve(var5);
            if (!Files.isRegularFile(var6)) {
               throw new UnsatisfiedLinkError("Missing bundled native library: " + var6);
            }

            System.load(var6.toString());
         }

         System.out.println("[Native] Bundled OpenSSL and OpenAL loaded.");
      }
   }
}
