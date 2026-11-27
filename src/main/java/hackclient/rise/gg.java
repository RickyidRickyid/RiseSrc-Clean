package hackclient.rise;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;

public class gg {
   private final LinkedHashMap<Integer, LinkedHashMap<gh, gf>> kO = new LinkedHashMap<>();
   private final int kP = 3;
   private boolean kQ;
   @EventLink(
      cH = -1
   )
   public final dk<Event_fv> kR = var1x -> this.b(ajo.aUd);
   @EventLink(
      cH = -1
   )
   public final dk<ft> kS = var1x -> {
      adn.w(0.0F);
      this.b(ajo.aUd);
   };
   @EventLink
   public final dk<ex> kT = var1x -> this.kQ = a.a.g().c(InterfaceModule.class).arp.xq();
   @EventLink(
      cH = -1
   )
   public final dk<Event_fu> kU = var1x -> this.b(ajo.aUc);

   public gg() {
      try {
         for (int var1 = 0; var1 <= 3; var1++) {
            this.kO.put(Integer.valueOf(var1), new LinkedHashMap<>());

            for (gh var5 : gh.values()) {
               this.kO.get(var1).put(var5, new gf(var5.dY().ea() == null ? null : (ajm)var5.dY().ea().newInstance()));
            }
         }

         a.a.e().b(this);
      } catch (Throwable var6) {
         throw _sneakyThrow(var6);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }

   public gf a(gh var1) {
      return this.a(var1, 0);
   }

   public gf a(gh var1, int var2) {
      return this.kO.get(var2).get(var1);
   }

   private void b(ajo var1) {
      try {
         this.kO.forEach((var2, var3) -> var3.values().forEach(var2x -> {
               if (var2x.dW() == null || this.kQ) {
                  var2x.a(var1);
               }
            }));
      } finally {
         this.kO.forEach((var0, var1x) -> var1x.forEach((var0x, var1xx) -> var1xx.clear()));
      }

      GlStateManager.e(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.Km();
      GlStateManager.uf();
   }

   @Generated
   public LinkedHashMap<Integer, LinkedHashMap<gh, gf>> dX() {
      return this.kO;
   }

   private static void a(AtomicInteger var0, Integer var1, LinkedHashMap<gh, gf> var2) {
      var2.values().forEach(var1x -> {
         if (var1x.dW() != null && !var1x.dV().isEmpty()) {
            var0.getAndIncrement();
         }
      });
   }
}
