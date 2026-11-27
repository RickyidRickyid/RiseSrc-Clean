import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import rise.local.config.ConfigRuntime;
import rise.local.input.RawMouseInput;

public final class OfflineBootstrap {
   public static void clientReady() {
      System.out.println("[Launcher] Client ready.");
   }

   public static void main(String[] var0) throws Exception {
      String var1 = System.getProperty("rise.offline.username", "User");
      if (!var1.matches("[A-Za-z0-9_]{1,16}")) {
         throw new IllegalArgumentException("Username must contain 1-16 letters, numbers or underscores.");
      } else {
         System.out.println("[Offline] Local session: " + var1);
         NativeRuntime.prepare();
         RawMouseInput.initialize();
         int var2 = Arrays.asList(var0).indexOf("--gameDir");
         ConfigRuntime.configure(Paths.get(var2 >= 0 && var2 + 1 < var0.length ? var0[var2 + 1] : System.getProperty("user.dir")));
         String var3 = UUID.nameUUIDFromBytes(("OfflinePlayer:" + var1).getBytes(StandardCharsets.UTF_8)).toString().replace("-", "");
         ArrayList var4 = new ArrayList<>(
            Arrays.asList("--username", var1, "--uuid", var3, "--accessToken", "0", "--userType", "legacy", "--version", ClientRelease.VERSION + "-offline")
         );
         var4.addAll(Arrays.asList(var0));

         try {
            Class.forName("net.minecraft.client.main.Main").getMethod("main", String[].class).invoke(null, (Object)var4.toArray(new String[0]));
         } catch (InvocationTargetException var6) {
            throw new RuntimeException(var6.getCause());
         }
      }
   }
}
