package hackclient.rise;

import java.util.concurrent.ConcurrentLinkedQueue;

public class ch extends am implements ahk {
   public static ConcurrentLinkedQueue<aji> hu = new ConcurrentLinkedQueue<>();
   public static int hv;
   public static int hw;
   @EventLink(
      cH = 4
   )
   public final dk<ft> hx = var1 -> {
      if (!hu.isEmpty()) {
      }
   };

   public static void ci() {
      hu.forEach(aji::ci);
      hw = aHu.bky.brs;
   }

   public static void cj() {
      hv = aHu.bky.brs;
      hu.forEach(var0 -> {
         var0.cj();
         if (var0.hj.aLy() > 3000L) {
            hu.remove(var0);
         }
      });
      if (!hu.isEmpty()) {
         aQf.execute(() -> hu.forEach(aji::jR));
      }
   }

   public static void a(aji var0) {
      hu.add(var0);
   }
}
