package net.optifine.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.Proxy;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class d {
   private static final Map enF = new HashMap();
   public static final String enG = "User-Agent";
   public static final String enH = "Host";
   public static final String enI = "Accept";
   public static final String enJ = "Location";
   public static final String enK = "Keep-Alive";
   public static final String enL = "Connection";
   public static final String enM = "keep-alive";
   public static final String enN = "Transfer-Encoding";
   public static final String enO = "chunked";

   public static void a(String var0, c var1) {
      a(var0, var1, Proxy.NO_PROXY);
   }

   public static void a(String var0, c var1, Proxy var2) {
      j var3 = a(var0, var2);
      h var4 = new h(var3, var1);
      a(var4);
   }

   public static j a(String var0, Proxy var1) {
      URL var2 = new URL(var0);
      if (!var2.getProtocol().equals("http")) {
         throw new IOException("Only protocol http is supported: " + var2);
      } else {
         String var3 = var2.getFile();
         String var4 = var2.getHost();
         int var5 = var2.getPort();
         if (var5 <= 0) {
            var5 = 80;
         }

         String var6 = "GET";
         String var7 = "HTTP/1.1";
         LinkedHashMap var8 = new LinkedHashMap();
         var8.put("User-Agent", "Java/" + System.getProperty("java.version"));
         var8.put("Host", var4);
         var8.put("Accept", "text/html, image/gif, image/png");
         var8.put("Connection", "keep-alive");
         byte[] var9 = new byte[0];
         return new j(var4, var5, var1, "GET", var3, "HTTP/1.1", var8, var9);
      }
   }

   public static void a(h var0) {
      j var1 = var0.aDJ();

      for (f var2 = a(var1.akL(), var1.getPort(), var1.Cb()); !var2.b(var0); var2 = a(var1.akL(), var1.getPort(), var1.Cb())) {
         a(var1.akL(), var1.getPort(), var1.Cb(), var2);
      }
   }

   private static synchronized f a(String var0, int var1, Proxy var2) {
      String var3 = b(var0, var1, var2);
      f var4 = (f)enF.get(var3);
      if (var4 == null) {
         var4 = new f(var0, var1, var2);
         enF.put(var3, var4);
      }

      return var4;
   }

   private static synchronized void a(String var0, int var1, Proxy var2, f var3) {
      String var4 = b(var0, var1, var2);
      f var5 = (f)enF.get(var4);
      if (var5 == var3) {
         enF.remove(var4);
      }
   }

   private static String b(String var0, int var1, Proxy var2) {
      return var0 + ":" + var1 + "-" + var2;
   }

   public static byte[] iq(String var0) {
      return b(var0, Proxy.NO_PROXY);
   }

   public static byte[] b(String var0, Proxy var1) {
      if (var0.startsWith("file:")) {
         URL var5 = new URL(var0);
         InputStream var6 = var5.openStream();
         return net.minecraft.src.a.i(var6);
      } else {
         j var2 = a(var0, var1);
         k var3 = a(var2);
         if (var3.aDQ() / 100 != 2) {
            throw new IOException("HTTP response: " + var3.aDQ());
         } else {
            return var3.aDO();
         }
      }
   }

   public static k a(j var0) {
      HashMap var1 = new HashMap();
      String var2 = "Response";
      String var3 = "Exception";
      e var4 = new e(var1);
      synchronized (var1) {
         h var6 = new h(var0, var4);
         a(var6);

         try {
            var1.wait();
         } catch (InterruptedException var10) {
            throw new InterruptedIOException("Interrupted");
         }

         Exception var7 = (Exception)var1.get("Exception");
         if (var7 != null) {
            if (var7 instanceof IOException) {
               throw (IOException)var7;
            } else if (var7 instanceof RuntimeException) {
               throw (RuntimeException)var7;
            } else {
               throw new RuntimeException(var7.getMessage(), var7);
            }
         } else {
            k var8 = (k)var1.get("Response");
            if (var8 == null) {
               throw new IOException("Response is null");
            } else {
               return var8;
            }
         }
      }
   }

   public static boolean aDB() {
      for (Object var1 : enF.values()) {
         f var2 = (f)var1;
         if (var2.aDB()) {
            return true;
         }
      }

      return false;
   }
}
