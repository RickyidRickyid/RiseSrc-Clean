package net.minecraft.entity.monster;

import java.util.Collections;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

class g extends net.minecraft.entity.ai.ag {
   private EntityPlayer blH;
   private int cHw;
   private int cHx;
   private final e cHy;

   public g(e var1) {
      super(var1, EntityPlayer.class, true);
      this.cHy = var1;
   }

   @Override
   public boolean Xo() {
      double var1 = this.XH();
      List var3 = this.cCS.bes.a(EntityPlayer.class, this.cCS.Ve().af(var1, 4.0, var1), this.cCo);
      Collections.sort(var3, this.cCn);
      if (var3.isEmpty()) {
         return false;
      } else {
         this.blH = (EntityPlayer)var3.get(0);
         return true;
      }
   }

   @Override
   public void Xs() {
      this.cHw = 5;
      this.cHx = 0;
   }

   @Override
   public void Xq() {
      this.blH = null;
      this.cHy.bb(false);
      net.minecraft.entity.ai.attributes.e var1 = this.cHy.a(net.minecraft.entity.aj.czI);
      var1.d(e.cHt);
      super.Xq();
   }

   @Override
   public boolean Xp() {
      if (this.blH != null) {
         if (!this.cHy.y(this.blH)) {
            return false;
         } else {
            this.cHy.cHv = true;
            this.cHy.a(this.blH, 10.0F, 10.0F);
            return true;
         }
      } else {
         return super.Xp();
      }
   }

   @Override
   public void Xr() {
      if (this.blH != null) {
         if (--this.cHw <= 0) {
            this.qZ = this.blH;
            this.blH = null;
            super.Xs();
            this.cHy.a("mob.endermen.stare", 1.0F, 1.0F);
            this.cHy.bb(true);
            net.minecraft.entity.ai.attributes.e var1 = this.cHy.a(net.minecraft.entity.aj.czI);
            var1.c(e.cHt);
         }
      } else {
         if (this.qZ != null) {
            if (this.qZ instanceof EntityPlayer && this.cHy.y((EntityPlayer)this.qZ)) {
               if (this.qZ.U(this.cHy) < 16.0) {
                  this.cHy.ZS();
               }

               this.cHx = 0;
            } else if (this.qZ.U(this.cHy) > 256.0 && this.cHx++ >= 30 && this.cHy.an(this.qZ)) {
               this.cHx = 0;
            }
         }

         super.Xr();
      }
   }
}
