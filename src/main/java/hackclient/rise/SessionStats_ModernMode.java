package hackclient.rise;

import java.awt.Color;
import java.util.concurrent.TimeUnit;

public final class SessionStats_ModernMode extends aks<SessionStatsModule> {
   private final DragValue awV = this.xk().mS();
   private aad awW = new aad(0, 0, 0, 0, 0.0, 0.0);
   private String awX = "0 seconds";
   @EventLink
   public final dk<ej> awY = var1x -> {
      if (aHu.bki.aUE % 20 == 0) {
         long var2x = System.currentTimeMillis() - this.awW.axj;
         long var4 = TimeUnit.MILLISECONDS.toHours(var2x);
         long var6 = TimeUnit.MILLISECONDS.toMinutes(var2x) % 60L;
         long var8 = TimeUnit.MILLISECONDS.toSeconds(var2x) % 60L;
         String var10 = "";
         var10 = var10 + var4 + aho.cf("h ");
         var10 = var10 + var6 + aho.cf("m ");
         var10 = var10 + var8 + aho.cf("s ");
         this.awX = var10;
      }
   };
   @EventLink
   public final dk<ft> awZ = var1x -> {
      double var2x = 10.0;
      this.awV.aKs = new Vector2d(130.0, 50.0);
      if (!aHu.aLB.bNq) {
         if (this.e(InterfaceModule.class).arp.xq()) {
            this.b(gh.kW).c(() -> {
               RenderUtil.a(this.awV.atb.x, this.awV.atb.y - 14.0, this.awV.aKs.x, 14.0, 6.0, acg.aCE.qG(), true, true, false, false);
               RenderUtil.a(this.awV.atb.x, this.awV.atb.y, this.awV.aKs.x, this.awV.aKs.y, 6.0, acg.aCD.qG(), false, false, true, true);
            });
            this.b(gh.kV).c(() -> {
               RenderUtil.c(this.awV.atb.x, this.awV.atb.y - 14.0, this.awV.aKs.x, this.awV.aKs.y + 14.0, 7.0, this.sj().so());
               double var1xx = this.awV.atb.x + this.awV.aKs.x / 2.0 - ((double)gc.ku.a(18, ge.kI).bQ("Information") / 2.0 + 1.0);
               gc.ku.a(18, ge.kJ).c(aho.cf("session"), var1xx, this.awV.atb.y - 9.0, ajd.d(this.sj().sk(), 200).getRGB());
            });
         }

         this.b(gh.kX, 1)
            .c(
               () -> {
                  Color var3 = this.sj().sk();
                  Color var4 = new Color(
                     Math.min(255, acg.aCD.qG().getRed() + var3.getRed() / 26),
                     Math.min(255, acg.aCD.qG().getGreen() + var3.getGreen() / 26),
                     Math.min(255, acg.aCD.qG().getBlue() + var3.getBlue() / 26),
                     245
                  );
                  RenderUtil.a(this.awV.atb.x, this.awV.atb.y - 14.0, this.awV.aKs.x, 14.0, 6.0, ajd.d(acg.aCE.qG(), 170), true, true, false, false);
                  RenderUtil.a(this.awV.atb.x, this.awV.atb.y, this.awV.aKs.x, this.awV.aKs.y, 6.0, var4, false, false, true, true);
                  double var5 = this.awV.atb.x + this.awV.aKs.x / 2.0 - ((double)gc.ku.a(18, ge.kI).bQ("Information") / 2.0 + 1.0);
                  gc.ku.a(18, ge.kJ).c(aho.cf("session"), var5, this.awV.atb.y - 9.0, this.sj().sn().getRGB());
                  gc.ku
                     .a(18, ge.kI)
                     .c(
                        aho.cf("Information"),
                        this.awV.atb.x + this.awV.aKs.x / 2.0 + (double)gc.ku.a(18, ge.kJ).bQ("session") / 2.0 + 1.0,
                        this.awV.atb.y - 9.0,
                        acg.aCF.qH()
                     );
                  gc.ku.a(24, ge.kJ).a(this.awX, this.awV.atb.x + var2x, this.awV.atb.y + var2x - 1.8, acg.aCF.qH());
                  gc.ku
                     .a(16, ge.kI)
                     .a(
                        aho.cf("You have gotten ") + this.awW.axd + " kills",
                        this.awV.atb.x + var2x,
                        this.awV.atb.y + var2x + (double)gc.ku.a(24, ge.kJ).tZ(),
                        acg.aCH.qH()
                     );
                  gc.ku
                     .a(16, ge.kI)
                     .a(
                        aho.cf("You have won " + this.awW.axe) + " games",
                        this.awV.atb.x + var2x,
                        this.awV.atb.y + var2x + (double)gc.ku.a(24, ge.kJ).tZ() + (double)gc.ku.a(16, ge.kI).tZ() + 2.0,
                        acg.aCH.qH()
                     );
               }
            );
      }
   };
   @EventLink
   public final dk<AttackEvent> axa = var1x -> this.awW.axd++;
   @EventLink
   public final dk<Event_fi> axb = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.ca) {
         net.minecraft.network.play.server.ca var2x = (net.minecraft.network.play.server.ca)var1x.ds();
         if (var2x.ajc() == null) {
            return;
         }

         if (net.minecraft.util.ct.gu(var2x.ajc().asc()).equals("VICTORY!")) {
            this.awW.axe++;
         }
      }
   };
   @EventLink
   public final dk<ChatInputEvent> axc = var1x -> this.awW = new aad(0, 0, 0, 0, 0.0, 0.0);

   public SessionStats_ModernMode(String var1, SessionStatsModule var2) {
      super(var1, var2);
   }
}
