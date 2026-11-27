package net.minecraft.entity.monster;

import net.minecraft.entity.ai.bk;

class an extends bk {
   private float cIy;
   private int cIz;
   private final ai cIA;
   private boolean cIB;

   public an(ai var1) {
      super(var1);
      this.cIA = var1;
   }

   public void c(float var1, boolean var2) {
      this.cIy = var1;
      this.cIB = var2;
   }

   public void setSpeed(double var1) {
      this.NV = var1;
      this.cDM = true;
   }

   @Override
   public void XY() {
      this.cDF.pn = this.w(this.cDF.pn, this.cIy, 30.0F);
      this.cDF.pp = this.cDF.pn;
      this.cDF.cxY = this.cDF.pn;
      if (!this.cDM) {
         this.cDF.aW(0.0F);
      } else {
         this.cDM = false;
         if (this.cDF.aO) {
            this.cDF.aX((float)(this.NV * this.cDF.a(net.minecraft.entity.aj.czI).Yn()));
            if (this.cIz-- <= 0) {
               this.cIz = this.cIA.aak();
               if (this.cIB) {
                  this.cIz /= 3;
               }

               this.cIA.VF().XN();
               if (this.cIA.aaw()) {
                  this.cIA.a(this.cIA.aao(), this.cIA.WL(), ((this.cIA.Wn().nextFloat() - this.cIA.Wn().nextFloat()) * 0.2F + 1.0F) * 0.8F);
               }
            } else {
               this.cIA.cyo = this.cIA.cyp = 0.0F;
               this.cDF.aX(0.0F);
            }
         } else {
            this.cDF.aX((float)(this.NV * this.cDF.a(net.minecraft.entity.aj.czI).Yn()));
         }
      }
   }
}
