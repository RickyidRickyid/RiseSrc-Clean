package hackclient.rise;

import net.minecraft.entity.Entity;

public class an extends am implements ahk {
   Entity by = null;
   @EventLink(
      cH = 1
   )
   public final dk<ej> bz = var1 -> {
      if (this.by != null && !aHu.bkd.dGi.contains(this.by)) {
         a.a.e().d(new AttackEvent(this.by));
         this.by = null;
      }
   };
   @EventLink(
      cH = 1
   )
   public final dk<Event_er> bA = var1 -> this.by = var1.dd();
   @EventLink(
      cH = 1
   )
   public final dk<fh> bB = var1 -> this.by = null;
}
