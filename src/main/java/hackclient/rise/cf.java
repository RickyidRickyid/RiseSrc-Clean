package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.entity.EntityLivingBase;

public class cf extends am {
   public static ConcurrentLinkedQueue<cm> hc = new ConcurrentLinkedQueue<>();
   @EventLink(
      cH = 4
   )
   public final dk<ft> hd = var0 -> {
      if (!hc.isEmpty()) {
         hc.forEach(cm::co);
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_fg> he = var0 -> {
      if (hc != null && !hc.isEmpty()) {
         for (cm var2 : hc) {
            var2.a(var0.dq(), var0.dr());
         }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_fu> hf = var0 -> {
      if (hc != null && !hc.isEmpty()) {
         hc.forEach(cm::cp);
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> hg = var0 -> {
      KillAuraModule var1 = a.a.g().c(KillAuraModule.class);
      List<EntityLivingBase> var2 = var1.isEnabled() ? var1.oO : new ArrayList<>();
      hc.removeIf(var1x -> var1x.hQ + 10 < aHu.bki.aUE || !var2.contains(var1x.by));

      for (cm var4 : hc) {
         var4.cq();
      }
   };
   @EventLink
   public final dk<fh> hh = var0 -> hc.clear();

   public static void a(cm var0) {
      hc.removeIf(var1 -> var0.getClass() == var1.getClass() && var0.by == var1.by);
      hc.add(var0);
   }
}
