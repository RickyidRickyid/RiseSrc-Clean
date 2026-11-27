package hackclient.rise;

import lombok.Generated;
import net.minecraft.network.Packet;

@gm(
   aliases = {"module.render.freecam.name"},
   description = "module.render.freecam.description",
   category = Category.RENDER
)
public final class FreeCamModule extends gj {
   private final NumberValue aqF = new NumberValue("Speed", this, 1, 0.1, 9.5, 0.1);
   private Vector3d Fv;
   private Vector3d aqG;
   private Vector2f kc;
   private boolean bh;
   @EventLink
   public final dk<Event_et> aqH = Event_dh::cF;
   @EventLink
   public final dk<Event_fj> aqI = var0 -> {
      Packet var1 = var0.ds();
      if (var1 instanceof net.minecraft.network.play.client.m
         || var1 instanceof net.minecraft.network.play.client.e
         || var1 instanceof net.minecraft.network.play.client.c
         || var1 instanceof net.minecraft.network.play.client.n
         || var1 instanceof net.minecraft.network.play.client.k
         || var1 instanceof net.minecraft.network.play.client.i
         || var1 instanceof net.minecraft.network.play.client.i) {
         var0.cF();
      }
   };
   @EventLink
   public final dk<Event_ep> aqJ = var1 -> {
      float var2 = this.aqF.xq().floatValue();
      var1.setSpeed((double)var2);
   };
   @EventLink
   public final dk<ej> aqK = var1 -> {
      float var2 = this.aqF.xq().floatValue();
      aHu.bki.ug = 0.0 + (aHu.aLB.ckO.RQ() ? (double)var2 : 0.0) - (aHu.aLB.ckP.RQ() ? (double)var2 : 0.0);
   };
   @EventLink
   public final dk<Event_ea> aqL = var0 -> var0.setSneak(false);

   @Override
   public void onEnable() {
      this.Fv = new Vector3d(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY);
      this.aqG = new Vector3d(aHu.bki.uf, aHu.bki.ug, aHu.bki.uh);
      this.kc = new Vector2f(aHu.bki.pn, aHu.bki.po);
      this.bh = aHu.aLB.ckQ.RQ();
   }

   @Override
   public void onDisable() {
      aHu.bki.setPosition(this.Fv.getX(), this.Fv.getY(), this.Fv.getZ());
      aHu.bki.pn = this.kc.getX();
      aHu.bki.po = this.kc.getY();
      aHu.bki.uf = this.aqG.getX();
      aHu.bki.ug = this.aqG.getY();
      aHu.bki.uh = this.aqG.getZ();
      aHu.aLB.ckQ.az(this.bh);
   }

   @Generated
   public NumberValue km() {
      return this.aqF;
   }

   @Generated
   public Vector3d ma() {
      return this.Fv;
   }

   @Generated
   public Vector3d mb() {
      return this.aqG;
   }

   @Generated
   public Vector2f dA() {
      return this.kc;
   }

   @Generated
   public boolean isSprinting() {
      return this.bh;
   }

   @Generated
   public dk<Event_et> mc() {
      return this.aqH;
   }

   @Generated
   public dk<Event_fj> md() {
      return this.aqI;
   }

   @Generated
   public dk<Event_ep> me() {
      return this.aqJ;
   }

   @Generated
   public dk<ej> lv() {
      return this.aqK;
   }

   @Generated
   public dk<Event_ea> mf() {
      return this.aqL;
   }
}
