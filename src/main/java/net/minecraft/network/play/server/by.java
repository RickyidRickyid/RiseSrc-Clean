package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class by implements Packet<net.minecraft.network.play.a> {
   private bz diD;
   private int apW;
   private double diE;
   private double diF;
   private double diG;
   private double diH;
   private long diI;
   private int diJ;
   private int diK;

   public by() {
   }

   public by(net.minecraft.world.border.c var1, bz var2) {
      this.diD = var2;
      this.diE = var1.getCenterX();
      this.diF = var1.getCenterZ();
      this.diH = var1.ayc();
      this.diG = var1.getTargetSize();
      this.diI = var1.getTimeUntilTarget();
      this.apW = var1.getSize();
      this.diK = var1.getWarningDistance();
      this.diJ = var1.getWarningTime();
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.diD = var1.k(bz.class);
      switch (this.diD) {
         case diL:
            this.diG = var1.readDouble();
            break;
         case diM:
            this.diH = var1.readDouble();
            this.diG = var1.readDouble();
            this.diI = var1.agj();
            break;
         case diN:
            this.diE = var1.readDouble();
            this.diF = var1.readDouble();
            break;
         case diO:
            this.diE = var1.readDouble();
            this.diF = var1.readDouble();
            this.diH = var1.readDouble();
            this.diG = var1.readDouble();
            this.diI = var1.agj();
            this.apW = var1.agi();
            this.diK = var1.agi();
            this.diJ = var1.agi();
            break;
         case diP:
            this.diJ = var1.agi();
            break;
         case diQ:
            this.diK = var1.agi();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.b(this.diD);
      switch (this.diD) {
         case diL:
            var1.writeDouble(this.diG);
            break;
         case diM:
            var1.writeDouble(this.diH);
            var1.writeDouble(this.diG);
            var1.w(this.diI);
            break;
         case diN:
            var1.writeDouble(this.diE);
            var1.writeDouble(this.diF);
            break;
         case diO:
            var1.writeDouble(this.diE);
            var1.writeDouble(this.diF);
            var1.writeDouble(this.diH);
            var1.writeDouble(this.diG);
            var1.w(this.diI);
            var1.gr(this.apW);
            var1.gr(this.diK);
            var1.gr(this.diJ);
            break;
         case diP:
            var1.gr(this.diJ);
            break;
         case diQ:
            var1.gr(this.diK);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public void a(net.minecraft.world.border.c var1) {
      switch (this.diD) {
         case diL:
            var1.aQ(this.diG);
            break;
         case diM:
            var1.a(this.diH, this.diG, this.diI);
            break;
         case diN:
            var1.D(this.diE, this.diF);
            break;
         case diO:
            var1.D(this.diE, this.diF);
            if (this.diI > 0L) {
               var1.a(this.diH, this.diG, this.diI);
            } else {
               var1.aQ(this.diG);
            }

            var1.ip(this.apW);
            var1.ir(this.diK);
            var1.iq(this.diJ);
            break;
         case diP:
            var1.iq(this.diJ);
            break;
         case diQ:
            var1.ir(this.diK);
      }
   }
}
