package hackclient.rise;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class aeq {
   public static Class<?>[] ba(String var0) {
      try {
         var var1 = a(Paths.get(sH()).toFile());
         var var8 = new ArrayList<Class<?>>();

         for (String var4 : var1) {
            try {
               if (var4.startsWith(var0)) {
                  Class var5 = Class.forName(var4);
                  var8.add(var5);
               }
            } catch (ClassNotFoundException | UnsupportedClassVersionError | NoClassDefFoundError var6) {
            }
         }

         return var8.toArray(new Class[0]);
      } catch (Exception var7) {
         File var2 = bb(var0);
         if (!var2.exists()) {
            throw new IllegalArgumentException("Could not get directory resource for package " + var0);
         } else {
            return b(var0, var2);
         }
      }
   }

   public static Set<String> a(File var0) {
      try {
      var var1 = new HashSet();

      HashSet var8;
      try (JarFile var2 = new JarFile(var0)) {
         Enumeration var3 = var2.entries();

         while (var3.hasMoreElements()) {
            JarEntry var4 = (JarEntry)var3.nextElement();
            if (var4.getName().endsWith(".class")) {
               String var5 = var4.getName().replace("/", ".").replace(".class", "");
               var1.add(var5);
            }
         }

         var8 = var1;
      }

      return var8;
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   private static Class<?>[] b(String var0, File var1) {
      var var2 = new ArrayList<Class<?>>();

      for (String var6 : Objects.requireNonNull(var1.list())) {
         if (var6.endsWith(".class")) {
            String var7 = u(var0, var6);

            try {
               var2.add(Class.forName(var7));
            } catch (ClassNotFoundException var8) {
               System.err.println("Error creating class " + var7);
            }
         } else if (!var6.contains(".")) {
            String var9 = var0 + (var0.endsWith(".") ? "" : ".") + var6;
            var2.addAll(Arrays.asList(b(var9, bb(var9))));
         }
      }

      return var2.toArray(new Class[0]);
   }

   public static String u(String var0, String var1) {
      return var0 + "." + var1.replace(".class", "");
   }

   private static File bb(String var0) {
      ClassLoader var1 = Thread.currentThread().getContextClassLoader();
      if (var1 == null) {
         throw new IllegalStateException("Can't get class loader.");
      } else {
         URL var2 = var1.getResource(var0.replace('.', '/'));
         if (var2 == null) {
            throw new RuntimeException("Package " + var0 + " not found on classpath.");
         } else {
            return new File(var2.getFile());
         }
      }
   }

   public static boolean bc(String var0) {
      ClassLoader var1 = Thread.currentThread().getContextClassLoader();
      URL var2 = var1.getResource(var0.replace('.', '/'));
      return var2 != null;
   }

   public static String sH() {
      try {
      return new File(a.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getPath();
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public static Field a(String var0, Class<?> var1) {
      try {
         Field var2 = var1.getField(var0);
         var2.setAccessible(true);
         return var2;
      } catch (NoSuchFieldException var3) {
         var3.printStackTrace();
         return null;
      }
   }

   public static void a(Class<?> var0, String var1, Object var2) {
      try {
      Field var3 = var0.getDeclaredField(var1);
      var3.setAccessible(true);
      Field var4 = Field.class.getDeclaredField("modifiers");
      var4.setAccessible(true);
      var4.setInt(var3, var3.getModifiers() & -17);
      var3.set(null, var2);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public static Method b(String var0, Class<?> var1) {
      try {
         Method var2 = var1.getMethod(var0);
         var2.setAccessible(true);
         return var2;
      } catch (NoSuchMethodException var3) {
         var3.printStackTrace();
         return null;
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
