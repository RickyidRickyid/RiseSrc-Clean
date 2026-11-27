package hackclient.rise;

import java.util.List;

public final class aw extends am {
   private static final String cw = "An exception occurred in your connection, so you have been routed to limbo!";
   private int cx;
   private boolean cy;
   @EventLink
   public final dk<Event_fi> cz = var1 -> {
      if (var1.ds() instanceof net.minecraft.network.play.server.c) {
         net.minecraft.network.play.server.c var2 = (net.minecraft.network.play.server.c)var1.ds();
         String var3 = var2.Ey().asc();
         if (var3 != null && var3.contains("An exception occurred in your connection, so you have been routed to limbo!")) {
            this.cy = true;
            this.cx = 100;
            return;
         }
      }

      if (this.cy && this.cx > 0 && (var1.ds() instanceof net.minecraft.network.play.server.b || var1.ds() instanceof net.minecraft.network.play.server.h)) {
         ;
      }
   };
   @EventLink
   public final dk<Event_ff> cA = var1 -> {
      if (this.cx > 0) {
         this.cx--;
         if (this.cx == 0) {
            this.cy = false;
         }
      }
   };
   @EventLink
   public final dk<Event_fc> cB = var1 -> {
      if (this.cy) {
         if (this.cx > 0) {
            List var2 = var1.dn();
            if (var2 != null && !var2.isEmpty()) {
               a.a.k().sj().sr();
               this.cy = false;
               this.cx = 0;
            }
         }
      }
   };

   @Override
   public void aT() {
      this.cx = 0;
      this.cy = false;
   }
}
