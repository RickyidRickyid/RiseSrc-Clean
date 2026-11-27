package hackclient.rise;

import java.awt.Color;
import java.util.concurrent.TimeUnit;

public final class SessionStats_RueMode extends aks<SessionStatsModule> {
   private final DragValue axk = this.xk().mS();
   private aaf axl = new aaf(0, 0, 0, 0, 0.0, 0.0);
   private String awX = "0 seconds";
   @EventLink
   public final dk<ej> axm = var1x -> {
      if (aHu.bki.aUE % 20 == 0) {
         long var2x = System.currentTimeMillis() - this.axl.axr;
         long var4 = TimeUnit.MILLISECONDS.toHours(var2x);
         long var6 = TimeUnit.MILLISECONDS.toMinutes(var2x) % 60L;
         long var8 = TimeUnit.MILLISECONDS.toSeconds(var2x) % 60L;
         String var10 = "";
         if (var4 > 0L) {
            var10 = var10 + var4 + " " + (var4 == 1L ? aho.cf("ui.sessionstats.hour") : aho.cf("ui.sessionstats.hours")) + (var6 == 0L ? "" : " ");
         }

         if (var6 > 0L) {
            var10 = var10
               + var6
               + " "
               + (var6 == 1L ? aho.cf("ui.sessionstats.minute") : aho.cf("ui.sessionstats.minutes"))
               + (var8 != 0L && var4 <= 0L ? " " : "");
         }

         if (var8 > 0L && var4 == 0L) {
            var10 = var10 + var8 + " " + (var8 == 1L ? aho.cf("ui.sessionstats.second") : aho.cf("ui.sessionstats.seconds"));
         }

         this.awX = var10;
      }
   };
   @EventLink
   public final dk<ft> axn = var1x -> {
      double var2x = 8.0;
      this.axk.aKs = new Vector2d(130.0, 55.0);
      if (!aHu.aLB.bNq) {
         this.b(gh.kW).c(() -> RenderUtil.c(this.axk.atb.x, this.axk.atb.y, this.axk.aKs.x, this.axk.aKs.y, 11.0, Color.BLACK));
         this.b(gh.kX, 1)
            .c(
               () -> {
                  RenderUtil.c(this.axk.atb.x, this.axk.atb.y, this.axk.aKs.x, this.axk.aKs.y, 11.0, ajd.d(Color.black, 100));
                  RenderUtil.a(
                     this.axk.atb.x, this.axk.atb.y, this.axk.aKs.x, this.axk.aKs.y, 11.0, 0.5, ajd.d(this.sj().sk(), 200), ajd.d(this.sj().sl(), 200)
                  );
                  gc.ku.a(24, ge.kI).c(aho.cf("ui.sessionstats.name"), this.axk.atb.x + this.axk.aKs.x / 2.0, this.axk.atb.y + var2x, this.sj().sn().getRGB());
                  gc.ku.a(18, ge.kI).c(this.awX, this.axk.atb.x + this.axk.aKs.x / 2.0, this.axk.atb.y + var2x + 19.0, new Color(255, 255, 255, 200).getRGB());
                  gc.ku
                     .a(18, ge.kI)
                     .c(
                        aho.cf("ui.sessionstats.kills").toLowerCase() + " " + this.axl.axd,
                        this.axk.atb.x + 35.0,
                        this.axk.atb.y + var2x + 32.0,
                        new Color(255, 255, 255, 200).getRGB()
                     );
                  gc.ku
                     .a(18, ge.kI)
                     .c(
                        aho.cf("ui.sessionstats.wins").toLowerCase() + " " + this.axl.axe,
                        this.axk.atb.x + 95.0,
                        this.axk.atb.y + var2x + 32.0,
                        new Color(255, 255, 255, 200).getRGB()
                     );
               }
            );
      }
   };
   @EventLink
   public final dk<AttackEvent> axo = var1x -> this.axl.axd++;
   @EventLink
   public final dk<Event_fi> axp = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.ca) {
         net.minecraft.network.play.server.ca var2x = (net.minecraft.network.play.server.ca)var1x.ds();
         if (var2x.ajc() == null) {
            return;
         }

         if (net.minecraft.util.ct.gu(var2x.ajc().asc()).equals("VICTORY!")) {
            this.axl.axe++;
         }
      }
   };
   @EventLink
   public final dk<ChatInputEvent> axq = var1x -> this.axl = new aaf(0, 0, 0, 0, 0.0, 0.0);

   public SessionStats_RueMode(String var1, SessionStatsModule var2) {
      super(var1, var2);
   }
}
