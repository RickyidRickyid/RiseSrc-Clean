package net.optifine.http;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;

public class g extends Thread {
   private f eoh = null;
   private static final Charset eoi = StandardCharsets.US_ASCII;
   private static final String eoj = "Content-Length";
   private static final char eok = '\r';
   private static final char eol = '\n';

   public g(f var1) {
      super("HttpPipelineReceiver");
      this.eoh = var1;
   }

   @Override
   public void run() {
      while (!Thread.interrupted()) {
         h var1 = null;

         try {
            var1 = this.eoh.aDE();
            InputStream var2 = this.eoh.getInputStream();
            k var3 = this.l(var2);
            this.eoh.a(var1, var3);
         } catch (InterruptedException var4) {
            return;
         } catch (Exception var5) {
            this.eoh.b(var1, var5);
         }
      }
   }

   private k l(InputStream var1) {
      String var2 = this.n(var1);
      String[] var3 = net.minecraft.src.a.V(var2, " ");
      if (var3.length < 3) {
         throw new IOException("Invalid status line: " + var2);
      } else {
         String var4 = var3[0];
         int var5 = net.minecraft.src.a.x(var3[1], 0);
         String var6 = var3[2];
         LinkedHashMap var7 = new LinkedHashMap();

         while (true) {
            String var8 = this.n(var1);
            if (var8.length() <= 0) {
               byte[] var12 = null;
               String var13 = (String)var7.get("Content-Length");
               if (var13 != null) {
                  int var14 = net.minecraft.src.a.x(var13, -1);
                  if (var14 > 0) {
                     var12 = new byte[var14];
                     this.a(var12, var1);
                  }
               } else {
                  String var15 = (String)var7.get("Transfer-Encoding");
                  if (net.minecraft.src.a.a(var15, "chunked")) {
                     var12 = this.m(var1);
                  }
               }

               return new k(var5, var2, var7, var12);
            }

            int var9 = var8.indexOf(":");
            if (var9 > 0) {
               String var10 = var8.substring(0, var9).trim();
               String var11 = var8.substring(var9 + 1).trim();
               var7.put(var10, var11);
            }
         }
      }
   }

   private byte[] m(InputStream var1) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      int var5;
      do {
         String var3 = this.n(var1);
         String[] var4 = net.minecraft.src.a.V(var3, "; ");
         var5 = Integer.parseInt(var4[0], 16);
         byte[] var6 = new byte[var5];
         this.a(var6, var1);
         var2.write(var6);
         this.n(var1);
      } while (var5 != 0);

      return var2.toByteArray();
   }

   private void a(byte[] var1, InputStream var2) {
      int var4 = 0;

      while (var4 < var1.length) {
         int var3 = var2.read(var1, var4, var1.length - var4);
         if (var3 < 0) {
            throw new EOFException();
         }

         var4 += var3;
      }
   }

   private String n(InputStream var1) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      int var3 = -1;
      boolean var4 = false;

      while (true) {
         int var5 = var1.read();
         if (var5 < 0) {
            break;
         }

         var2.write(var5);
         if (var3 == 13 && var5 == 10) {
            var4 = true;
            break;
         }

         var3 = var5;
      }

      byte[] var7 = var2.toByteArray();
      String var6 = new String(var7, eoi);
      if (var4) {
         var6 = var6.substring(0, var6.length() - 2);
      }

      return var6;
   }
}
