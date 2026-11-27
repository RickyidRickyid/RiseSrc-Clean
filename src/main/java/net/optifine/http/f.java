package net.optifine.http;

import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

public class f {
   private String dmm = null;
   private int dy = 0;
   private Proxy bkG = Proxy.NO_PROXY;
   private final List<h> enQ = new LinkedList<>();
   private final List<h> enR = new LinkedList<>();
   private Socket enS = null;
   private InputStream enT = null;
   private OutputStream enU = null;
   private i enV = null;
   private g enW = null;
   private int enX = 0;
   private boolean enY = false;
   private long enZ = 5000L;
   private int eoa = 1000;
   private long eob = System.currentTimeMillis();
   private boolean eoc = false;
   private static final String eod = "\n";
   public static final int eoe = 5000;
   public static final int eof = 5000;
   private static final Pattern eog = Pattern.compile("^[a-zA-Z]+://.*");

   public f(String var1, int var2) {
      this(var1, var2, Proxy.NO_PROXY);
   }

   public f(String var1, int var2, Proxy var3) {
      this.dmm = var1;
      this.dy = var2;
      this.bkG = var3;
      this.enV = new i(this);
      this.enV.start();
      this.enW = new g(this);
      this.enW.start();
   }

   public synchronized boolean b(h var1) {
      if (this.aDH()) {
         return false;
      } else {
         this.a(var1, this.enQ);
         this.a(var1, this.enR);
         this.enX++;
         return true;
      }
   }

   private void a(h var1, List<h> var2) {
      var2.add(var1);
      this.notifyAll();
   }

   public synchronized void a(Socket var1) {
      if (!this.eoc) {
         if (this.enS != null) {
            throw new IllegalArgumentException("Already connected");
         }

         this.enS = var1;
         this.enS.setTcpNoDelay(true);
         this.enT = this.enS.getInputStream();
         this.enU = new BufferedOutputStream(this.enS.getOutputStream());
         this.aDG();
         this.notifyAll();
      }
   }

   public synchronized OutputStream aDC() {
      while (this.enU == null) {
         this.aDF();
         this.wait(1000L);
      }

      return this.enU;
   }

   public synchronized InputStream getInputStream() {
      while (this.enT == null) {
         this.aDF();
         this.wait(1000L);
      }

      return this.enT;
   }

   public synchronized h aDD() {
      if (this.enR.size() <= 0 && this.enU != null) {
         this.enU.flush();
      }

      return this.a(this.enR, true);
   }

   public synchronized h aDE() {
      return this.a(this.enQ, false);
   }

   private h a(List<h> var1, boolean var2) {
      while (var1.size() <= 0) {
         this.aDF();
         this.wait(1000L);
      }

      this.aDG();
      return var2 ? (h)var1.remove(0) : (h)var1.get(0);
   }

   private void aDF() {
      if (this.enS != null) {
         long var1 = this.enZ;
         if (this.enQ.size() > 0) {
            var1 = 5000L;
         }

         long var3 = System.currentTimeMillis();
         if (var3 > this.eob + var1) {
            this.b(new InterruptedException("Timeout " + var1));
         }
      }
   }

   private void aDG() {
      this.eob = System.currentTimeMillis();
   }

   public synchronized void c(h var1) {
      if (!this.eoc) {
         this.aDG();
      }
   }

   public synchronized void a(h var1, k var2) {
      if (!this.eoc) {
         this.enY = true;
         this.aDG();
         if (this.enQ.size() <= 0 || this.enQ.get(0) != var1) {
            throw new IllegalArgumentException("Response out of order: " + var1);
         }

         this.enQ.remove(0);
         var1.cN(true);
         String var3 = var2.ir("Location");
         if (var2.aDQ() / 100 == 3 && var3 != null && var1.aDJ().aDP() < 5) {
            try {
               var3 = this.a(var3, var1.aDJ());
               j var8 = d.a(var3, var1.aDJ().Cb());
               var8.jy(var1.aDJ().aDP() + 1);
               h var5 = new h(var8, var1.aDK());
               d.a(var5);
            } catch (IOException var6) {
               var1.aDK().a(var1.aDJ(), var6);
            }
         } else {
            c var4 = var1.aDK();
            var4.a(var1.aDJ(), var2);
         }

         this.a(var2);
      }
   }

   private String a(String var1, j var2) {
      if (eog.matcher(var1).matches()) {
         return var1;
      } else if (var1.startsWith("//")) {
         return "http:" + var1;
      } else {
         String var3 = var2.akL();
         if (var2.getPort() != 80) {
            var3 = var3 + ":" + var2.getPort();
         }

         if (var1.startsWith("/")) {
            return "http://" + var3 + var1;
         } else {
            String var4 = var2.vn();
            int var5 = var4.lastIndexOf("/");
            return var5 >= 0 ? "http://" + var3 + var4.substring(0, var5 + 1) + var1 : "http://" + var3 + "/" + var1;
         }
      }
   }

   private void a(k var1) {
      String var2 = var1.ir("Connection");
      if (var2 != null && !var2.equalsIgnoreCase("keep-alive")) {
         this.b(new EOFException("Connection not keep-alive"));
      }

      String var3 = var1.ir("Keep-Alive");
      if (var3 != null) {
         String[] var4 = net.minecraft.src.a.V(var3, ",;");

         for (int var5 = 0; var5 < var4.length; var5++) {
            String var6 = var4[var5];
            String[] var7 = this.b(var6, '=');
            if (var7.length >= 2) {
               if (var7[0].equals("timeout")) {
                  int var8 = net.minecraft.src.a.x(var7[1], -1);
                  if (var8 > 0) {
                     this.enZ = (long)(var8 * 1000);
                  }
               }

               if (var7[0].equals("max")) {
                  int var9 = net.minecraft.src.a.x(var7[1], -1);
                  if (var9 > 0) {
                     this.eoa = var9;
                  }
               }
            }
         }
      }
   }

   private String[] b(String var1, char var2) {
      int var3 = var1.indexOf(var2);
      if (var3 < 0) {
         return new String[]{var1};
      } else {
         String var4 = var1.substring(0, var3);
         String var5 = var1.substring(var3 + 1);
         return new String[]{var4, var5};
      }
   }

   public synchronized void a(h var1, Exception var2) {
      this.b(var2);
   }

   public synchronized void b(h var1, Exception var2) {
      this.b(var2);
   }

   private synchronized void b(Exception var1) {
      if (!this.eoc) {
         this.eoc = true;
         this.c(var1);
         if (this.enV != null) {
            this.enV.interrupt();
         }

         if (this.enW != null) {
            this.enW.interrupt();
         }

         try {
            if (this.enS != null) {
               this.enS.close();
            }
         } catch (IOException var3) {
         }

         this.enS = null;
         this.enT = null;
         this.enU = null;
      }
   }

   private void c(Exception var1) {
      if (this.enQ.size() > 0) {
         if (!this.enY) {
            h var2 = this.enQ.remove(0);
            var2.aDK().a(var2.aDJ(), var1);
            var2.cN(true);
         }

         while (this.enQ.size() > 0) {
            h var3 = this.enQ.remove(0);
            d.a(var3);
         }
      }
   }

   public synchronized boolean aDH() {
      return this.eoc || this.enX >= this.eoa;
   }

   public int aDI() {
      return this.enX;
   }

   public synchronized boolean aDB() {
      return this.enQ.size() > 0;
   }

   public String akL() {
      return this.dmm;
   }

   public int getPort() {
      return this.dy;
   }

   public Proxy Cb() {
      return this.bkG;
   }
}
