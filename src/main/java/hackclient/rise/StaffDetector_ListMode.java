package hackclient.rise;

import java.util.Locale;

public class StaffDetector_ListMode extends aks<StaffDetectorModule> {
   @EventLink
   public final dk<Event_fi> Al = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.bi) {
         net.minecraft.network.play.server.bi var2x = (net.minecraft.network.play.server.bi)var1x.ds();
         if (var2x.aiA() != net.minecraft.network.play.server.bj.dhO) {
            return;
         }

         for (net.minecraft.network.play.server.bk var4 : var2x.aiz()) {
            if (var4 != null && var4.agw() != null && var4.agw().getName() != null) {
               String var5 = var4.agw().getName();
               if (!var5.equals("SHOP") && !var5.equals("UPGRADES") && this.xk().w(var5.toLowerCase(Locale.ROOT))) {
                  ChatUtil.b("§cStaff Detected: " + var5);
                  if (this.xk().gF()) {
                     ahu.m(new net.minecraft.network.play.client.b("/hub"));
                  }
               }
            }
         }
      }
   };

   public StaffDetector_ListMode(String var1, StaffDetectorModule var2) {
      super(var1, var2);
   }
}
