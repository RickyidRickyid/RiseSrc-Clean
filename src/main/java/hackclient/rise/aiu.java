package hackclient.rise;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.concurrent.Callable;

public class aiu implements Callable<Long> {
   private final SocketAddress aSw;

   public aiu(String var1) {
      net.minecraft.client.multiplayer.e var2 = net.minecraft.client.multiplayer.e.dd(var1);
      this.aSw = new InetSocketAddress(var2.Io(), var2.getPort());
   }

   public Long vZ() {
      try {
         Socket var1 = new Socket();
         long var2 = System.currentTimeMillis();
         var1.connect(this.aSw);
         var1.close();
         return System.currentTimeMillis() - var2;
      } catch (Exception var4) {
         return 0L;
      }
   }

   @Override
   public Long call() {
      return this.vZ();
   }
}
