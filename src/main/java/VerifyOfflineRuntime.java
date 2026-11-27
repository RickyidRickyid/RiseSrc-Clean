import java.awt.Font;
import java.io.InputStream;
import rise.local.input.RawMouseInput;

public final class VerifyOfflineRuntime {
   public static void main(String[] var0) throws Exception {
      Class var1 = Class.forName("org.apache.logging.log4j.LogManager");
      String var2 = var1.getProtectionDomain().getCodeSource().getLocation().toString();
      if (!var2.endsWith("/client-restored.jar")) {
         throw new AssertionError("Client logging was shadowed by " + var2);
      } else if (var1.getMethod("getLogger").invoke(null) == null) {
         throw new AssertionError("Client logger did not initialize");
      } else {
         System.out.println("Client logger precedence passed.");
         if (System.getProperty("rise.native.directory") != null) {
            NativeRuntime.prepare();
            Class var3 = Class.forName("org.lwjgl.openal.AL");
            var3.getMethod("create").invoke(null);
            if (!Boolean.TRUE.equals(var3.getMethod("isCreated").invoke(null))) {
               throw new AssertionError("OpenAL did not initialize");
            }

            var3.getMethod("destroy").invoke(null);
            Class var4 = Class.forName("com.alan.clients.security.NativeDecryptor");
            var4.getMethod("oV").invoke(null);
            if (!Boolean.TRUE.equals(var4.getMethod("isLoaded").invoke(null))) {
               throw new AssertionError(var4.getMethod("oW").invoke(null));
            }

            try (InputStream var5 = VerifyOfflineRuntime.class.getResourceAsStream("/Inter.ttf")) {
               if (!Font.createFont(0, var5).getFamily().contains("Inter")) {
                  throw new AssertionError("Inter font missing");
               }
            }

            System.out.println("Bundled audio, native decryptor and Inter font passed.");
            if (!RawMouseInput.isAvailable() || !RawMouseInput.isRegistered()) {
               throw new AssertionError("Bundled raw input receiver failed");
            }

            RawMouseInput.shutdown();
            System.out.println("Bundled Windows Raw Input receiver passed.");
         }

         Class var16 = Class.forName("rip.vantage.network.core.a");
         Object var17 = var16.getMethod("aLC").invoke(null);
         Object var18 = var16.getMethod("aLL").invoke(var17);
         Class var6 = var18.getClass();
         if (var6.getField("eVF").get(null) == null) {
            throw new AssertionError("Missing shared timer");
         } else {
            var16.getMethod("km", String.class).invoke(var17, "aurorq3");
            if (!"aurorq3".equals(var16.getMethod("bX").invoke(var17))) {
               throw new AssertionError("Profile name was lost");
            } else {
               for (String var10 : new String[]{"Singleplayer", "Main menu", "Multiplayer"}) {
                  Class var11 = Class.forName("rip.vantage.commons.packet.impl.client.community.f");
                  Object var12 = var11.getConstructor(String.class).newInstance(var10);
                  String var13 = (String)var11.getMethod("aKl").invoke(var12);
                  var6.getMethod("sendMessage", String.class).invoke(var18, var13);
               }

               System.out.println("Runtime linkage and world/menu status updates passed.");
            }
         }
      }
   }
}
