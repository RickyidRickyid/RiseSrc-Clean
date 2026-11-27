package rise.local.input;

import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Paths;
import java.util.regex.Pattern;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public final class RawMouseInput {
   private static final long FALLBACK = -9223372034707292160L;
   private static final boolean requested = Boolean.parseBoolean(System.getProperty("rise.rawMouse", "true"));
   private static boolean initialized;
   private static boolean available;
   private static boolean capturing;
   private static long polls;
   private static Field fieldX;
   private static Field fieldY;

   private static native int nStart();

   private static native void nCapture(boolean var0);

   private static native long nPoll();

   private static native boolean nRegistered();

   private static native void nStop();

   public static synchronized void initialize() {
      if (!initialized) {
         initialized = true;
         if (requested && System.getProperty("os.name", "").toLowerCase().contains("win")) {
            boolean var0 = false;

            try {
               String var1 = System.getProperty("rise.native.directory", System.getProperty("java.library.path").split(Pattern.quote(File.pathSeparator))[0]);
               System.load(Paths.get(var1, "rise_raw_input.dll").toAbsolutePath().toString());
               var0 = true;
               int var2 = nStart();
               if (var2 != 0) {
                  throw new IllegalStateException("Windows error " + var2);
               }

               available = true;
               Runtime.getRuntime().addShutdownHook(new Thread(RawMouseInput::shutdown, "raw-mouse-shutdown"));
               System.out.println("[RawMouse] Windows Raw Input ready.");
            } catch (Throwable var3) {
               if (var0) {
                  nStop();
               }

               System.err.println("[RawMouse] Using LWJGL fallback: " + var3.getMessage());
            }
         } else {
            System.out.println("[RawMouse] Disabled; using LWJGL input.");
         }
      }
   }

   public static void capture(boolean var0) {
      initialize();
      if (available) {
         boolean var1 = var0 && Display.isCreated() && Display.isActive();
         if (var1 != capturing) {
            nCapture(var1);
            capturing = var1;
         }
      }
   }

   public static void syncFocus() {
      if (requested) {
         capture(Mouse.isCreated() && Mouse.isGrabbed());
      }
   }

   public static void update(Object var0) {
      int var1 = Mouse.getDX();
      int var2 = Mouse.getDY();
      syncFocus();
      if (available && capturing) {
         long var3 = nPoll();
         if (var3 != -9223372034707292160L) {
            write(var0, (int)(var3 >> 32), (int)var3);
            if (polls++ == 0L) {
               System.out.println("[RawMouse] Camera is using raw relative motion.");
            }

            return;
         }
      }

      write(var0, var1, var2);
   }

   private static void write(Object var0, int var1, int var2) {
      try {
         if (fieldX == null) {
            fieldX = var0.getClass().getField("dCF");
            fieldY = var0.getClass().getField("dCG");
         }

         fieldX.setInt(var0, var1);
         fieldY.setInt(var0, var2);
      } catch (ReflectiveOperationException var4) {
         throw new IllegalStateException("Mouse input layout does not match this client.", var4);
      }
   }

   public static boolean isAvailable() {
      initialize();
      return available;
   }

   public static boolean isRegistered() {
      return available && nRegistered();
   }

   public static boolean isCapturing() {
      return capturing;
   }

   public static long polls() {
      return polls;
   }

   public static synchronized void shutdown() {
      if (available) {
         available = false;
         capturing = false;
         nStop();
      }
   }
}
