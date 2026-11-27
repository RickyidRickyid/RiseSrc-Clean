package hackclient.rise;

import net.minecraft.item.af;

@gm(
   aliases = {"module.ghost.safewalk.name"},
   description = "module.ghost.safewalk.description",
   category = Category.GHOST
)
public class SafeWalkModule extends gj {
   private final BooleanValue Cc = new BooleanValue("Blocks Only", this, false);
   private final BooleanValue Cd = new BooleanValue("Backwards Only", this, false);
   @EventLink
   public final dk<Event_ek> Ce = var1 -> {
      boolean var3;
      label26: {
         label30: {
            if (aHu.bki.aO && (!aHu.aLB.ckK.RQ() || !this.Cd.xq())) {
               bu var10001 = this.d(bu.class);
               if (bu.bO() != null) {
                  bu var2 = this.d(bu.class);
                  if (bu.bO().bP() instanceof af) {
                     break label30;
                  }
               }

               if (!this.Cc.xq()) {
                  break label30;
               }
            }

            var3 = false;
            break label26;
         }

         var3 = true;
      }

      aHu.bki.cvk = var3;
   };
}
