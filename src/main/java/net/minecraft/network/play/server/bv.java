package net.minecraft.network.play.server;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;

public class bv implements Packet<net.minecraft.network.play.a> {
   public bw diu;
   public int div;
   public int diw;
   public int dix;
   public String diy;

   public bv() {
   }

   public bv(net.minecraft.util.ab var1, bw var2) {
      this.diu = var2;
      EntityLivingBase var3 = var1.asC();
      switch (var2) {
         case diA:
            this.dix = var1.asE();
            this.diw = var3 == null ? -1 : var3.getEntityId();
            break;
         case diB:
            this.div = var1.asG().getEntityId();
            this.diw = var3 == null ? -1 : var3.getEntityId();
            this.diy = var1.asB().asc();
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.diu = var1.k(bw.class);
      if (this.diu == bw.diA) {
         this.dix = var1.agi();
         this.diw = var1.readInt();
      } else if (this.diu == bw.diB) {
         this.div = var1.agi();
         this.diw = var1.readInt();
         this.diy = var1.gs(32767);
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.b(this.diu);
      if (this.diu == bw.diA) {
         var1.gr(this.dix);
         var1.writeInt(this.diw);
      } else if (this.diu == bw.diB) {
         var1.gr(this.div);
         var1.writeInt(this.diw);
         var1.eV(this.diy);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }
}
