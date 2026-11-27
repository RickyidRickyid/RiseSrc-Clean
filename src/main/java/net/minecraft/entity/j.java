package net.minecraft.entity;

import java.util.UUID;
import net.minecraft.world.World;

public abstract class j extends p {
   public static final UUID cwL = UUID.fromString("E199AD21-BA8A-4C53-8D13-6182D5C69D3A");
   public static final net.minecraft.entity.ai.attributes.a cwM = new net.minecraft.entity.ai.attributes.a(cwL, "Fleeing speed bonus", 2.0, 2).aN(false);
   private net.minecraft.util.b cwN = net.minecraft.util.b.dxd;
   private float cwO = -1.0F;
   private final net.minecraft.entity.ai.e cwP = new net.minecraft.entity.ai.ae(this, 1.0);
   private boolean cwQ;

   public j(World var1) {
      super(var1);
   }

   public float ad(net.minecraft.util.b var1) {
      return 0.0F;
   }

   @Override
   public boolean Vn() {
      return super.Vn() && this.ad(new net.minecraft.util.b(this.gW, this.Ve().dwY, this.gY)) >= 0.0F;
   }

   public boolean Vo() {
      return !this.cxm.ajw();
   }

   public boolean Vp() {
      return this.ae(new net.minecraft.util.b(this));
   }

   public boolean ae(net.minecraft.util.b var1) {
      return this.cwO == -1.0F || this.cwN.i(var1) < (double)(this.cwO * this.cwO);
   }

   public void c(net.minecraft.util.b var1, int var2) {
      this.cwN = var1;
      this.cwO = (float)var2;
   }

   public net.minecraft.util.b Vq() {
      return this.cwN;
   }

   public float Vr() {
      return this.cwO;
   }

   public void Vs() {
      this.cwO = -1.0F;
   }

   public boolean Vt() {
      return this.cwO != -1.0F;
   }

   @Override
   protected void Vu() {
      super.Vu();
      if (this.Wc() && this.Wd() != null && this.Wd().bes == this.bes) {
         Entity var1 = this.Wd();
         this.c(new net.minecraft.util.b((int)var1.gW, (int)var1.gX, (int)var1.gY), 5);
         float var2 = this.T(var1);
         if (this instanceof net.minecraft.entity.passive.y && ((net.minecraft.entity.passive.y)this).abY()) {
            if (var2 > 10.0F) {
               this.h(true, true);
            }

            return;
         }

         if (!this.cwQ) {
            this.cxn.a(2, this.cwP);
            if (this.VG() instanceof net.minecraft.pathfinding.f) {
               ((net.minecraft.pathfinding.f)this.VG()).bR(false);
            }

            this.cwQ = true;
         }

         this.aV(var2);
         if (var2 > 4.0F) {
            this.VG().e(var1, 1.0);
         }

         if (var2 > 6.0F) {
            double var3 = (var1.gW - this.gW) / (double)var2;
            double var5 = (var1.gX - this.gX) / (double)var2;
            double var7 = (var1.gY - this.gY) / (double)var2;
            this.uf = this.uf + var3 * Math.abs(var3) * 0.4;
            this.ug = this.ug + var5 * Math.abs(var5) * 0.4;
            this.uh = this.uh + var7 * Math.abs(var7) * 0.4;
         }

         if (var2 > 10.0F) {
            this.h(true, true);
         }
      } else if (!this.Wc() && this.cwQ) {
         this.cwQ = false;
         this.cxn.a(this.cwP);
         if (this.VG() instanceof net.minecraft.pathfinding.f) {
            ((net.minecraft.pathfinding.f)this.VG()).bR(true);
         }

         this.Vs();
      }
   }

   protected void aV(float var1) {
   }
}
