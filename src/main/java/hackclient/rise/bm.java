package hackclient.rise;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.ab;
import net.minecraft.network.play.client.ac;
import net.minecraft.network.play.client.s;
import net.minecraft.network.play.server.aa;
import net.minecraft.network.play.server.ad;
import net.minecraft.network.play.server.ah;
import net.minecraft.network.play.server.t;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.w;
import net.minecraft.network.play.server.x;
import net.minecraft.network.play.server.y;
import net.minecraft.network.play.server.z;

public final class bm extends am {
   public static ConcurrentLinkedQueue<ahv> cQ = new ConcurrentLinkedQueue<>();
   static rip.vantage.commons.util.time.a dP = new rip.vantage.commons.util.time.a();
   public static boolean enabled;
   static long dQ;
   private static final Object dR = new Object();
   private static final Map<String, bp> dS = new LinkedHashMap<>();
   private static final long dT = 100L;
   static final AtomicLong dU = new AtomicLong();
   static net.minecraft.util.cw<Class[], Boolean> dV = new net.minecraft.util.cw<>(
      new Class[]{s.class, net.minecraft.network.play.client.a.class, ad.class}, false
   );
   static net.minecraft.util.cw<Class[], Boolean> dW = new net.minecraft.util.cw<>(new Class[]{t.class, net.minecraft.network.play.server.ar.class}, false);
   static net.minecraft.util.cw<Class[], Boolean> dX = new net.minecraft.util.cw<>(
      new Class[]{net.minecraft.network.play.server.i.class, net.minecraft.network.play.server.bl.class, net.minecraft.network.play.server.k.class}, false
   );
   static net.minecraft.util.cw<Class[], Boolean> dY = new net.minecraft.util.cw<>(
      new Class[]{net.minecraft.network.play.server.u.class, v.class, x.class, w.class, y.class, z.class, ah.class, aa.class}, false
   );
   static net.minecraft.util.cw<Class[], Boolean> dZ = new net.minecraft.util.cw<>(
      new Class[]{
         net.minecraft.network.play.client.c.class,
         net.minecraft.network.play.client.q.class,
         net.minecraft.network.play.client.r.class,
         net.minecraft.network.play.client.p.class,
         net.minecraft.network.play.client.n.class,
         net.minecraft.network.play.client.k.class,
         net.minecraft.network.play.client.i.class,
         net.minecraft.network.play.client.l.class,
         net.minecraft.network.play.client.w.class,
         net.minecraft.network.play.client.y.class,
         net.minecraft.network.play.client.z.class,
         ab.class,
         ac.class,
         net.minecraft.network.play.client.ad.class,
         net.minecraft.network.play.client.e.class,
         net.minecraft.network.play.client.f.class,
         net.minecraft.network.play.client.g.class,
         net.minecraft.network.play.client.h.class,
         net.minecraft.network.play.client.m.class
      },
      false
   );
   static net.minecraft.util.cw<Class[], Boolean> ea = new net.minecraft.util.cw<>(
      new Class[]{
         net.minecraft.network.play.client.e.class,
         net.minecraft.network.play.client.f.class,
         net.minecraft.network.play.client.g.class,
         net.minecraft.network.play.client.h.class,
         net.minecraft.network.play.client.m.class
      },
      false
   );
   static net.minecraft.util.cw<Class[], Boolean> eb = new net.minecraft.util.cw<>(
      new Class[]{
         net.minecraft.network.play.client.c.class,
         net.minecraft.network.play.client.q.class,
         net.minecraft.network.play.client.r.class,
         net.minecraft.network.play.client.n.class,
         net.minecraft.network.play.client.k.class,
         net.minecraft.network.play.client.i.class,
         net.minecraft.network.play.client.w.class,
         net.minecraft.network.play.client.y.class,
         ab.class,
         ac.class,
         net.minecraft.network.play.client.ad.class,
         net.minecraft.network.play.client.e.class,
         net.minecraft.network.play.client.f.class,
         net.minecraft.network.play.client.g.class,
         net.minecraft.network.play.client.h.class,
         net.minecraft.network.play.client.m.class
      },
      false
   );
   public static net.minecraft.util.cw<Class[], Boolean>[] ec = new net.minecraft.util.cw[]{dV, dW, dX, dY, dZ, ea, eb};
   @EventLink
   public final dk<Event_fj> ed = var1 -> var1.setCancelled(this.a(var1.ds(), var1).isCancelled());
   @EventLink
   public final dk<Event_fi> ee = var1 -> var1.setCancelled(this.a(var1.ds(), var1).isCancelled());
   @EventLink
   public final dk<fh> ef = var0 -> bl();
   @EventLink
   public final dk<Event_eh> eg = var0 -> {
      if (aHu.bkp instanceof net.minecraft.client.gui.r) {
         bl();
      } else {
         long var1 = System.currentTimeMillis();
         synchronized (dR) {
            b(var1);
         }

         bk();
         a(var1);
         synchronized (dR) {
            dS.values().forEach(bp::br);
            bm();
         }
      }
   };

   public Event_dh a(Packet<?> var1, Event_dh var2) {
      if (!var2.isCancelled() && enabled) {
         boolean var3;
         synchronized (dR) {
            var var5 = dS.values().stream().filter(bp::bd).filter(var1x -> var1x.d(var1)).collect(Collectors.toCollection(HashSet::new));
            var var6 = var5.stream().map(var0 -> var0.ek).collect(Collectors.toCollection(HashSet::new));
            var3 = !var6.isEmpty();
            if (var3) {
               var5.forEach(bp::bq);
               cQ.add(new br(var1, var6));
            }
         }

         if (var3) {
            var2.cF();
         }

         return var2;
      } else {
         return var2;
      }
   }

   public static void dispatch() {
      e(bn());
   }

   public static void bf() {
      f(bn());
   }

   public static int bg() {
      return g(bn());
   }

   public static boolean bh() {
      return bg() > 0;
   }

   public static void d(int var0) {
      a(bn(), var0);
   }

   public static void bi() {
      e(1);
   }

   public static void e(int var0) {
      b(bn(), var0);
   }

   public static void f(int var0) {
      e(var0);
   }

   public static void bj() {
      bi();
   }

   private static void e(String var0) {
      bn var1;
      synchronized (dR) {
         bp var3 = dS.get(var0);
         var1 = var3 == null ? null : var3.bp();
      }

      if (var1 != null) {
         a(var1, Integer.MAX_VALUE);
      }
   }

   public static void disable() {
      bn var0;
      synchronized (dR) {
         bp var2 = dS.get(bn());
         var0 = var2 == null ? null : var2.bp();
         bm();
      }

      if (var0 != null) {
         a(var0, Integer.MAX_VALUE);
      }

      synchronized (dR) {
         bm();
      }

      dP.i(dP.aJv - 999999999L);
   }

   public static void a(int var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      a(var0, var1, var2, var3, var4, false, false, false);
   }

   public static void a(int var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      a(var0, var1, var2, var3, var4, var5, false, false);
   }

   public static void a(int var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      a(var0, var1, var2, var3, var4, var5, var6, false);
   }

   public static void a(int var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      dP.aX();
      synchronized (dR) {
         bp var9 = dS.computeIfAbsent(bn(), bp::new);
         var9.a((long)var0, var1, var2, var3, var4, var5, var6, var7);
         bm();
      }

      dV.k(var1);
      dW.k(var2);
      dX.k(var3);
      dY.k(var4);
      dZ.k(var5);
      ea.k(var6);
      eb.k(var7);
      dQ = (long)var0;
   }

   public static void blink() {
      a(9999999, true, false, false, false, true);
   }

   private static void f(String var0) {
      bn var1;
      synchronized (dR) {
         bp var3 = dS.get(var0);
         var1 = var3 == null ? null : var3.bp();
         if (var3 != null) {
            var3.bo();
         }

         bm();
      }

      if (var1 != null) {
         a(var1, Integer.MAX_VALUE);
      }
   }

   private static int g(String var0) {
      synchronized (dR) {
         bp var2 = dS.get(var0);
         if (var2 != null && var2.ek != null) {
            int var3 = 0;

            for (ahv var5 : cQ) {
               if (var5 instanceof br && ((br)var5).b(var2.ek)) {
                  var3++;
               }
            }

            return var3;
         } else {
            return 0;
         }
      }
   }

   private static void a(String var0, int var1) {
      bn var2;
      synchronized (dR) {
         bp var4 = dS.get(var0);
         var2 = var4 == null ? null : var4.ek;
      }

      if (var2 != null) {
         b(var2, var1);
      }
   }

   private static void b(String var0, int var1) {
      if (var1 > 0) {
         bn var2;
         int var3;
         synchronized (dR) {
            bp var5 = dS.get(var0);
            if (var5 == null || var5.ek == null) {
               return;
            }

            var5.br();
            var2 = var5.ek;
            var3 = var5.g(var1);
         }

         if (var3 > 0) {
            b(var2, var3);
         }
      }
   }

   private static void a(bn var0, int var1) {
      var var2 = new ArrayList();
      synchronized (dR) {
         var0.dj = false;
         int var4 = 0;
         var var5 = cQ.iterator();

         while (var5.hasNext() && var4 < var1) {
            ahv var6 = (ahv)var5.next();
            if (var6 instanceof br var7) {
               if (var7.bt()) {
                  break;
               }

               var4++;
               var5.remove();
               var2.add(var7.ds());
            }
         }

         bm();
      }

      a(var2);
   }

   private static void b(bn var0, int var1) {
      var var2 = new ArrayList();
      synchronized (dR) {
         int var4 = 0;
         var var5 = cQ.iterator();

         while (var5.hasNext() && var4 < var1) {
            ahv var6 = (ahv)var5.next();
            if (var6 instanceof br var7) {
               if (!var7.b(var0)) {
                  break;
               }

               var7.a(var0);
               var4++;
               if (var7.bt()) {
                  break;
               }

               var5.remove();
               var2.add(var7.ds());
            }
         }

         bm();
      }

      a(var2);
   }

   private static void bk() {
      var var0 = new ArrayList();
      synchronized (dR) {
         a(var0, Integer.MAX_VALUE);
         bm();
      }

      a(var0);
   }

   private static void bl() {
      var var0 = new ArrayList();
      synchronized (dR) {
         for (ahv var3 : cQ) {
            var0.add(var3.ds());
         }

         cQ.clear();
         dS.values().forEach(bp::bp);
         bm();
      }

      a(var0);
   }

   private static void a(long var0) {
      var var2 = new ArrayList();
      synchronized (dR) {
         var var4 = cQ.iterator();

         while (var4.hasNext()) {
            ahv var5 = (ahv)var4.next();
            if (!(var5 instanceof br var6)) {
               if (var5.getTime() + dQ >= var0) {
                  break;
               }

               var4.remove();
               var2.add(var5.ds());
            } else {
               var6.c(var0);
               if (var6.bt()) {
                  break;
               }

               var4.remove();
               var2.add(var6.ds());
            }
         }
      }

      a(var2);
   }

   private static void a(List<Packet<?>> var0, int var1) {
      int var2 = 0;

      for (Iterator var3 = cQ.iterator(); var3.hasNext() && var2 < var1; var2++) {
         ahv var4 = (ahv)var3.next();
         if (var4 instanceof br && ((br)var4).bt()) {
            break;
         }

         var3.remove();
         var0.add(var4.ds());
      }
   }

   private static void a(List<Packet<?>> var0) {
      if (!var0.isEmpty()) {
         boolean var1 = enabled;
         enabled = false;
         var0.forEach(ahu::o);
         enabled = var1;
      }
   }

   private static void b(long var0) {
      if (aHu.bkp instanceof net.minecraft.client.gui.r) {
         dS.values().forEach(bp::bp);
         bm();
      } else {
         dS.values().stream().filter(var2 -> var2.bd() && var0 - var2.el > 100L).forEach(bp::bp);
         bm();
      }
   }

   private static void bm() {
      enabled = dS.values().stream().anyMatch(bp::bd);
   }

   private static String bn() {
      String var0 = bm.class.getName();

      for (StackTraceElement var4 : Thread.currentThread().getStackTrace()) {
         String var5 = var4.getClassName();
         if (!var5.equals(var0) && !var5.equals(Thread.class.getName())) {
            return var5;
         }
      }

      return var0;
   }
}
