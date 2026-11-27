package hackclient.rise;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;

public class StaffDetector_HypixelMode extends aks<StaffDetectorModule> {
   private final BooleanValue Ah = new BooleanValue("Show Invisible Staff", this, true);
   private final Set<String> Ai = new HashSet<>();
   @EventLink
   public final dk<Event_fi> Aj = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.br var2x) {
         String var6 = var2x.aiI();
         if (y(var6) || var2x.aiJ().equals("§6§lSPEC §6")) {
            Collection var4 = var2x.aiL();
            String var5 = a(var4);
            this.Ai.addAll(var4);
            if (var2x.getAction() == 3) {
               ChatUtil.b("§cStaff Added: " + var5);
            } else {
               ChatUtil.b("§cStaff Joined: " + var5 + " §7(Team: " + var6 + ")");
            }

            if (this.xk().gF()) {
               ahu.m(new net.minecraft.network.play.client.b("/hub"));
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fu> Ak = var1x -> {
      if (this.Ah.xq() && !this.Ai.isEmpty()) {
         for (EntityPlayer var3 : aHu.bkd.dGo) {
            if (var3 != null && var3.IQ() != null && this.Ai.contains(var3.IQ().getName()) && (var3.isInvisible() || var3.DL())) {
               var3.al(false);
            }
         }
      }
   };

   public StaffDetector_HypixelMode(String var1, StaffDetectorModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Ai.clear();
   }

   @Override
   public void onDisable() {
      this.Ai.clear();
   }

   private static String a(Collection<String> var0) {
      StringBuilder var1 = new StringBuilder();
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         String var3 = (String)var2.next();
         var1.append(var3);
         if (var2.hasNext()) {
            var1.append(", ");
         }
      }

      return var1.toString();
   }

   public static boolean y(String var0) {
      if (var0.matches("spec\\d{2}")) {
         return true;
      } else if (var0.equals("a9990")) {
         return true;
      } else if (var0.startsWith("000pre")) {
         return true;
      } else if (var0.startsWith("a008-")) {
         return true;
      } else {
         if (var0.contains("§")) {
            String var1 = var0.split("§")[0];
            if (var1.endsWith("00")) {
               return true;
            }
         }

         return z(var0) && var0.endsWith("01");
      }
   }

   private static boolean z(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         try {
            Integer.parseInt(var0);
            return true;
         } catch (NumberFormatException var1) {
            return false;
         }
      } else {
         return false;
      }
   }
}
