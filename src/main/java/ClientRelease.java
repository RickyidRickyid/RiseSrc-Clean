import java.io.InputStream;
import java.util.Properties;

public final class ClientRelease {
   private static final Properties metadata = new Properties();
   public static final String VERSION;
   public static final String LAUNCHER;

   private ClientRelease() {
   }

   static {
      try (InputStream var0 = ClientRelease.class.getResourceAsStream("/client-release.properties")) {
         if (var0 != null) {
            metadata.load(var0);
         }
      } catch (Exception var5) {
         throw new ExceptionInInitializerError(var5);
      }

      VERSION = metadata.getProperty("version", "Unknown");
      LAUNCHER = metadata.getProperty("launcher", "2.6");
   }
}
