package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;

public class c<T extends Entity> extends e {
   private final Predicate<Entity> cAa = new d(this);
   protected net.minecraft.entity.j cAb;
   private final double cAc;
   private final double cAd;
   protected T cAe;
   private final float cAf;
   private net.minecraft.pathfinding.b czX;
   private final net.minecraft.pathfinding.d cAg;
   private final Class<T> cAh;
   private final Predicate<? super T> cAi;

   public c(net.minecraft.entity.j var1, Class<T> var2, float var3, double var4, double var6) {
      this(var1, var2, Predicates.alwaysTrue(), var3, var4, var6);
   }

   public c(net.minecraft.entity.j var1, Class<T> var2, Predicate<? super T> var3, float var4, double var5, double var7) {
      this.cAb = var1;
      this.cAh = var2;
      this.cAi = var3;
      this.cAf = var4;
      this.cAc = var5;
      this.cAd = var7;
      this.cAg = var1.VG();
      this.eO(1);
   }

   @Override
   public boolean Xo() {
      List var1 = this.cAb
         .bes
         .a(this.cAh, this.cAb.Ve().af((double)this.cAf, 3.0, (double)this.cAf), Predicates.and(new Predicate[]{net.minecraft.util.ah.dyZ, this.cAa, this.cAi}));
      if (var1.isEmpty()) {
         return false;
      } else {
         this.cAe = (T)var1.get(0);
         Vec3 var2 = bm.b(this.cAb, 16, 7, new Vec3(this.cAe.gW, this.cAe.gX, this.cAe.gY));
         if (var2 == null) {
            return false;
         } else if (this.cAe.O(var2.dDW, var2.dDX, var2.dDY) < this.cAe.U(this.cAb)) {
            return false;
         } else {
            this.czX = this.cAg.X(var2.dDW, var2.dDX, var2.dDY);
            return this.czX != null && this.czX.m(var2);
         }
      }
   }

   @Override
   public boolean Xp() {
      return !this.cAg.ajw();
   }

   @Override
   public void Xs() {
      this.cAg.a(this.czX, this.cAc);
   }

   @Override
   public void Xq() {
      this.cAe = null;
   }

   @Override
   public void Xr() {
      if (this.cAb.U(this.cAe) < 49.0) {
         this.cAb.VG().setSpeed(this.cAd);
      } else {
         this.cAb.VG().setSpeed(this.cAc);
      }
   }
}
