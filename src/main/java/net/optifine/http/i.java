package net.optifine.http;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class i extends Thread {
   private f eoh = null;
   private static final String eop = "\r\n";
   private static final Charset eoq = StandardCharsets.US_ASCII;

   public i(f var1) {
      super("HttpPipelineSender");
      this.eoh = var1;
   }

   @Override
   public void run() {
      h var1 = null;

      try {
         this.connect();

         while (!Thread.interrupted()) {
            var1 = this.eoh.aDD();
            j var2 = var1.aDJ();
            OutputStream var3 = this.eoh.aDC();
            this.a(var2, var3);
            this.eoh.c(var1);
         }
      } catch (InterruptedException var4) {
         return;
      } catch (Exception var5) {
         this.eoh.a(var1, var5);
      }
   }

   private void connect() {
      String var1 = this.eoh.akL();
      int var2 = this.eoh.getPort();
      Proxy var3 = this.eoh.Cb();
      Socket var4 = new Socket(var3);
      var4.connect(new InetSocketAddress(var1, var2), 5000);
      this.eoh.a(var4);
   }

   private void a(j var1, OutputStream var2) {
      this.a(var2, var1.aDL() + " " + var1.vn() + " " + var1.aDM() + "\r\n");
      Map var3 = var1.aDN();

      for (String var5 : var3.keySet()) {
         String var6 = var1.aDN().get(var5);
         this.a(var2, var5 + ": " + var6 + "\r\n");
      }

      this.a(var2, "\r\n");
   }

   private void a(OutputStream var1, String var2) {
      byte[] var3 = var2.getBytes(eoq);
      var1.write(var3);
   }
}
