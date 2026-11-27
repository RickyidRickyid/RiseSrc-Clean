package net.minecraft.client.network;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

public class d extends Thread {
   private final c bHW;
   private final InetAddress bHX;
   private final MulticastSocket bHY;

   public d(c var1) {
      super("LanServerDetector #" + a.bHP.incrementAndGet());
      this.bHW = var1;
      this.setDaemon(true);
      this.bHY = new MulticastSocket(4445);
      this.bHX = InetAddress.getByName("224.0.2.60");
      this.bHY.setSoTimeout(5000);
      this.bHY.joinGroup(this.bHX);
   }

   @Override
   public void run() {
      byte[] var1 = new byte[1024];

      while (!this.isInterrupted()) {
         DatagramPacket var2 = new DatagramPacket(var1, var1.length);

         try {
            this.bHY.receive(var2);
         } catch (SocketTimeoutException var5) {
            continue;
         } catch (IOException var6) {
            a.bHQ.error("Couldn't ping server", (Throwable)var6);
            break;
         }

         String var3 = new String(var2.getData(), var2.getOffset(), var2.getLength());
         a.bHQ.debug(var2.getAddress() + ": " + var3);
         this.bHW.a(var3, var2.getAddress());
      }

      try {
         this.bHY.leaveGroup(this.bHX);
      } catch (IOException var4) {
      }

      this.bHY.close();
   }
}
