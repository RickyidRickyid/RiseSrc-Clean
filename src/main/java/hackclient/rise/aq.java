package hackclient.rise;

import net.minecraft.network.Packet;

public class aq extends am {
   private boolean bI;
   private boolean bJ;
   private boolean bK;
   private int bL;
   private float bM;
   public final rip.vantage.commons.util.time.a bN = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<ej> bO = var1 -> {
      if (aHu.bki.aUE % 100 == 0 || this.bK || aHu.aLB.ckX.RQ() != this.bI || aHu.aLB.bNq != this.bJ || aHu.bki.aUE <= 10 || this.bL > 0) {
         adn.aEZ = true;
         this.bI = aHu.aLB.ckX.RQ();
         this.bJ = aHu.aLB.bNq;
         this.bK = false;
      }

      if (this.bM != aHu.bki.getHealth()) {
         this.bL = 3;
         this.bM = aHu.bki.getHealth();
      }

      this.bL--;
   };
   @EventLink
   public final dk<ft> bP = var1 -> {
      if (aHu.bkp != null) {
         this.bK = true;
         adn.aEZ = true;
      }
   };
   @EventLink
   public final dk<Event_fi> bQ = var1 -> {
      Packet var2 = var1.ds();
      if (var2 instanceof net.minecraft.network.play.server.c
         || var2 instanceof net.minecraft.network.play.server.ba
         || var2 instanceof net.minecraft.network.play.server.az) {
         this.bN.aX();
         this.bK = true;
      }

      if (var2 instanceof net.minecraft.network.play.server.o) {
         this.bL = 5;
      }
   };
}
