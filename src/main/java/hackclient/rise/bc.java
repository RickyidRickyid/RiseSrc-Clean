package hackclient.rise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.Packet;

public final class bc extends am {
   private static boolean cP = true;
   public static final ConcurrentLinkedQueue<Packet<?>> cQ = new ConcurrentLinkedQueue<>();
   public static boolean cR;
   public static boolean cS;
   public static ArrayList<Class<?>> cT = new ArrayList<>();
   public static rip.vantage.commons.util.time.a cU = new rip.vantage.commons.util.time.a();
   @EventLink(
      cH = 0
   )
   public final dk<Event_fj> cV = var0 -> {
      if (aHu.bki == null) {
         cQ.clear();
         cT.clear();
      } else {
         if (aHu.bki.aUE < 10 && cP) {
            a.a.p().tW();
            cP = false;
         }

         if (!aHu.bki.cvw && !aHu.isSingleplayer() && aHu.BG().bIo) {
            Packet var1 = var0.ds();
            if (!(var1 instanceof net.minecraft.network.handshake.client.a)
               && !(var1 instanceof net.minecraft.network.login.client.a)
               && !(var1 instanceof net.minecraft.network.status.client.a)
               && !(var1 instanceof net.minecraft.network.status.client.b)
               && !(var1 instanceof net.minecraft.network.login.client.b)) {
               if (cR && !cS) {
                  if (cU.T(100L)) {
                     cU.aX();
                     cT.clear();
                  }

                  if (!var0.isCancelled() && cT.stream().noneMatch(var1x -> var1x == var1.getClass())) {
                     cQ.add(var1);
                     var0.cF();
                  }
               } else if (var1 instanceof net.minecraft.network.play.client.e) {
                  cQ.forEach(ahu::n);
                  cQ.clear();
                  cS = false;
               }
            }
         } else {
            cQ.forEach(ahu::n);
            cQ.clear();
            cR = false;
            cT.clear();
            if (aHu.bki.aUE < 10 && cP) {
               a.a.p().tW();
               cP = false;
            }
         }
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<fh> cW = var0 -> {
      cQ.clear();
      cR = false;
   };
   @EventLink(
      cH = 0
   )
   public final dk<ChatInputEvent> cX = var0 -> {
      ChatUtil.b("s");
      cQ.clear();
      cR = false;
   };

   public static void a(Class<?>... var0) {
      cT = new ArrayList<>(Arrays.asList(var0));
      cU.aX();
   }

   public static void dispatch() {
      cS = true;
   }
}
