package nl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class Loader {
   public static native void registerNativesForClass(int var0, Class<?> var1);

   static {
      String osName;
      String platformTypeName;
      label125: {
         label124: {
            label123: {
               label122: {
                  String platform;
                  osName = System.getProperty("os.name").toLowerCase();
                  platform = System.getProperty("os.arch").toLowerCase();
                  byte libFileName = -1;
                  label121:
                  switch (platform.hashCode()) {
                     case -1221096139:
                        if (platform.equals("aarch64")) {
                           libFileName = 2;
                           break label123;
                        }
                        break;
                     case -806050265:
                        if (platform.equals("x86_64")) {
                           boolean var19 = false;
                           break label124;
                        }
                        break;
                     case 96860:
                        if (platform.equals("arm")) {
                           libFileName = 3;
                           break label122;
                        }
                        break;
                     case 117110:
                        if (!platform.equals("x86")) {
                           break;
                        }

                        libFileName = 4;
                     default:
                        switch (libFileName) {
                           case 0:
                           case 1:
                              break label124;
                           case 2:
                              break label123;
                           case 3:
                              break label122;
                           case 4:
                              platformTypeName = "x86";
                              break label125;
                           default:
                              break label121;
                        }
                     case 92926582:
                        if (platform.equals("amd64")) {
                           boolean var17 = true;
                           break label124;
                        }
                  }

                  platformTypeName = platform;
                  break label125;
               }

               platformTypeName = "aarch32";
               break label125;
            }

            platformTypeName = "aarch64";
            break label125;
         }

         platformTypeName = "x64";
      }

      String osTypeName;
      if (osName.contains("nix") || osName.contains("nux") || osName.contains("aix")) {
         osTypeName = "linux.so";
      } else if (osName.contains("win")) {
         osTypeName = "windows.dll";
      } else if (osName.contains("mac")) {
         osTypeName = "macos.dylib";
      } else {
         osTypeName = osName;
      }

      String libFileName = String.format("/%s/%s-%s", Loader.class.getName().replace('.', '/').replace("/Loader", ""), platformTypeName, osTypeName);

      File libFile;
      try {
         libFile = File.createTempFile("lib", null);
         libFile.deleteOnExit();
         if (!libFile.exists()) {
            throw new IOException();
         }
      } catch (IOException var16) {
         throw new UnsatisfiedLinkError("Failed to create temp file");
      }

      byte[] arrayOfByte = new byte[2048];

      try {
         InputStream inputStream = Loader.class.getResourceAsStream(libFileName);
         if (inputStream == null) {
            throw new UnsatisfiedLinkError(String.format("Failed to open lib file: %s", libFileName));
         }

         try {
            FileOutputStream fileOutputStream = new FileOutputStream(libFile);

            try {
               int size;
               while ((size = inputStream.read(arrayOfByte)) != -1) {
                  fileOutputStream.write(arrayOfByte, 0, size);
               }

               fileOutputStream.close();
            } catch (Throwable var13) {
               try {
                  fileOutputStream.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }

               throw var13;
            }

            inputStream.close();
         } catch (Throwable var14) {
            try {
               inputStream.close();
            } catch (Throwable var11) {
               var14.addSuppressed(var11);
            }

            throw var14;
         }
      } catch (IOException var15) {
         throw new UnsatisfiedLinkError(String.format("Failed to copy file: %s", var15.getMessage()));
      }

      System.load(libFile.getAbsolutePath());
   }
}
