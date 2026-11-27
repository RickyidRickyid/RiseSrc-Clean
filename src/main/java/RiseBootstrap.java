import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public final class RiseBootstrap {
   private static final List<String> OWNED = Arrays.asList("--username", "--uuid", "--accessToken", "--userType", "--version");

   public static void main(String[] var0) throws Exception {
      String var1 = arg(var0, "--username", System.getProperty("rise.offline.username", "Player"));
      if (!var1.matches("[A-Za-z0-9_]{1,16}")) {
         System.out.println("[Rise] Username '" + var1 + "' is not a valid MC name, fallback to Player.");
         var1 = "Player";
      }

      String var2 = arg(var0, "--gameDir", System.getProperty("user.dir"));
      String var3 = arg(var0, "--uuid", "");
      String accessToken = arg(var0, "--accessToken", "0");
      boolean isMsa = !accessToken.isEmpty() && !"0".equals(accessToken);
      String userType = arg(var0, "--userType", isMsa ? "msa" : "legacy");
      String version = arg(var0, "--version", "Rise-6.9.95");
      System.out.println((isMsa ? "[Rise] Microsoft session: " : "[Rise] Local session: ") + var1);
      System.out.println("[Rise] Game directory: " + var2);
      invokeStatic("NativeRuntime", "prepare");
      invokeStatic("rise.local.input.RawMouseInput", "initialize");
      Class var4 = Class.forName("rise.local.config.ConfigRuntime");
      var4.getMethod("configure", Path.class).invoke(null, Paths.get(var2));
      ArrayList var5 = new ArrayList();
      var5.add("--username");
      var5.add(var1);
      var5.add("--uuid");
      var5.add(var3.isEmpty() ? offlineUuid(var1) : var3);
      var5.add("--accessToken");
      var5.add(accessToken);
      var5.add("--userType");
      var5.add(userType);
      var5.add("--version");
      var5.add(version);
      var5.addAll(stripOwned(var0));

      try {
         Class.forName("net.minecraft.client.main.Main").getMethod("main", String[].class).invoke(null, (Object)var5.toArray(new String[0]));
      } catch (InvocationTargetException var8) {
         Throwable var7 = var8.getCause();
         if (var7 instanceof Exception) {
            throw (Exception)var7;
         } else {
            throw new RuntimeException(var7);
         }
      }
   }

   private static void invokeStatic(String var0, String var1) throws Exception {
      try {
         Class.forName(var0).getMethod(var1).invoke(null);
      } catch (InvocationTargetException var4) {
         Throwable var3 = var4.getCause();
         System.err.println("[Rise] " + var0 + "." + var1 + " failed: " + var3);
      } catch (ClassNotFoundException var5) {
         System.err.println("[Rise] Missing class " + var0 + " (bootstrap jar incomplete?)");
      }
   }

   private static String arg(String[] var0, String var1, String var2) {
      for (int var3 = 0; var3 < var0.length - 1; var3++) {
         if (var1.equals(var0[var3])) {
            return var0[var3 + 1];
         }
      }

      return var2;
   }

   private static List<String> stripOwned(String[] var0) {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < var0.length; var2++) {
         if (OWNED.contains(var0[var2])) {
            var2++;
         } else {
            var1.add(var0[var2]);
         }
      }

      return var1;
   }

   private static String offlineUuid(String var0) {
      return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8)).toString().replace("-", "");
   }
}
