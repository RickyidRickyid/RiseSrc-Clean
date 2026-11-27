package com.alan.clients.security;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;

public class NativeDecryptor {
   private static boolean loaded = false;
   private static String aAo = null;

   public static synchronized void oV() {
      if (!loaded) {
         String var0 = System.getProperty("os.name", "").toLowerCase();
         String var1;
         if (var0.contains("win")) {
            var1 = "rise_native.dll";
         } else if (!var0.contains("mac") && !var0.contains("darwin")) {
            var1 = "librise_native.so";
         } else {
            var1 = "librise_native.dylib";
         }

         try {
            InputStream var2 = NativeDecryptor.class.getResourceAsStream("/native/" + var1);
            if (var2 == null) {
               aAo = "Native library not found in resources: /native/" + var1;
               System.err.println("[NativeDecryptor] " + aAo);
               return;
            }

            File var3 = Files.createTempDirectory("rise_native_").toFile();
            var3.deleteOnExit();
            if (var1.endsWith(".dll")) {
               a("/native/libcrypto-3-x64.dll", new File(var3, "libcrypto-3-x64.dll"));
               a("/native/libssl-3-x64.dll", new File(var3, "libssl-3-x64.dll"));
            }

            File var4 = new File(var3, var1);
            var4.deleteOnExit();

            try (FileOutputStream var5 = new FileOutputStream(var4)) {
               byte[] var6 = new byte[8192];

               int var7;
               while ((var7 = var2.read(var6)) != -1) {
                  var5.write(var6, 0, var7);
               }
            }

            var2.close();
            System.setProperty("java.library.path", var3.getAbsolutePath() + File.pathSeparator + System.getProperty("java.library.path", ""));
            System.load(var4.getAbsolutePath());
            loaded = true;
         } catch (Throwable var10) {
            aAo = var10.getMessage();
            System.err.println("[NativeDecryptor] Failed to load native library: " + var10.getMessage());
         }
      }
   }

   public static boolean isLoaded() {
      return loaded;
   }

   public static String oW() {
      return aAo;
   }

   private static void a(String var0, File var1) {
      try {
         InputStream var2 = NativeDecryptor.class.getResourceAsStream(var0);
         if (var2 == null) {
            return;
         }

         var1.deleteOnExit();

         try (FileOutputStream var3 = new FileOutputStream(var1)) {
            byte[] var4 = new byte[8192];

            int var5;
            while ((var5 = var2.read(var4)) != -1) {
               var3.write(var4, 0, var5);
            }
         }

         var2.close();
      } catch (Exception var8) {
      }
   }

   public static native byte[] nativeDecryptAndDefine(byte[] var0, byte[] var1, String var2, ClassLoader var3);
}
