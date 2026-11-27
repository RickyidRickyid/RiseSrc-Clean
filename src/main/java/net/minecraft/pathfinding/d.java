package net.minecraft.pathfinding;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.aj;
import net.minecraft.entity.p;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public abstract class d {
   protected p cAC;
   protected World bes;
   protected b djq;
   protected double NV;
   private final net.minecraft.entity.ai.attributes.e djr;
   private int djs;
   private int djt;
   private Vec3 dju = new Vec3(0.0, 0.0, 0.0);
   private float djv = 1.0F;
   private final c djw;

   public d(p var1, World var2) {
      this.cAC = var1;
      this.bes = var2;
      this.djr = var1.a(aj.czG);
      this.djw = this.ajr();
   }

   protected abstract c ajr();

   public void setSpeed(double var1) {
      this.NV = var1;
   }

   public float ajs() {
      return (float)this.djr.Yn();
   }

   public final b X(double var1, double var3, double var5) {
      return this.al(new net.minecraft.util.b(bt.aI(var1), (int)var3, bt.aI(var5)));
   }

   public b al(net.minecraft.util.b var1) {
      if (!this.ajz()) {
         return null;
      } else {
         float var2 = this.ajs();
         this.bes.dGJ.fb("pathfind");
         net.minecraft.util.b var3 = new net.minecraft.util.b(this.cAC);
         int var4 = (int)(var2 + 8.0F);
         net.minecraft.world.a var5 = new net.minecraft.world.a(this.bes, var3.C(-var4, -var4, -var4), var3.C(var4, var4, var4), 0);
         b var6 = this.djw.a(var5, this.cAC, var1, var2);
         this.bes.dGJ.akh();
         return var6;
      }
   }

   public boolean n(double var1, double var3, double var5, double var7) {
      b var9 = this.X((double)bt.aI(var1), (double)((int)var3), (double)bt.aI(var5));
      return this.a(var9, var7);
   }

   public void bw(float var1) {
      this.djv = var1;
   }

   public b av(Entity var1) {
      if (!this.ajz()) {
         return null;
      } else {
         float var2 = this.ajs();
         this.bes.dGJ.fb("pathfind");
         net.minecraft.util.b var3 = new net.minecraft.util.b(this.cAC).arJ();
         int var4 = (int)(var2 + 16.0F);
         net.minecraft.world.a var5 = new net.minecraft.world.a(this.bes, var3.C(-var4, -var4, -var4), var3.C(var4, var4, var4), 0);
         b var6 = this.djw.a(var5, this.cAC, var1, var2);
         this.bes.dGJ.akh();
         return var6;
      }
   }

   public boolean e(Entity var1, double var2) {
      b var4 = this.av(var1);
      return var4 != null && this.a(var4, var2);
   }

   public boolean a(b var1, double var2) {
      if (var1 == null) {
         this.djq = null;
         return false;
      } else {
         if (!var1.a(this.djq)) {
            this.djq = var1;
         }

         this.ajB();
         if (this.djq.ajp() == 0) {
            return false;
         } else {
            this.NV = var2;
            Vec3 var4 = this.ajy();
            this.djt = this.djs;
            this.dju = var4;
            return true;
         }
      }
   }

   public b ajt() {
      return this.djq;
   }

   public void aju() {
      this.djs++;
      if (!this.ajw()) {
         if (this.ajz()) {
            this.ajv();
         } else if (this.djq != null && this.djq.ajq() < this.djq.ajp()) {
            Vec3 var1 = this.ajy();
            Vec3 var2 = this.djq.d(this.cAC, this.djq.ajq());
            if (var1.dDX > var2.dDX && !this.cAC.aO && bt.aI(var1.dDW) == bt.aI(var2.dDW) && bt.aI(var1.dDY) == bt.aI(var2.dDY)) {
               this.djq.gI(this.djq.ajq() + 1);
            }
         }

         if (!this.ajw()) {
            Vec3 var8 = this.djq.au(this.cAC);
            if (var8 != null) {
               AxisAlignedBB var9 = new AxisAlignedBB(var8.dDW, var8.dDX, var8.dDY, var8.dDW, var8.dDX, var8.dDY).af(0.5, 0.5, 0.5);
               List var3 = this.bes.a(this.cAC, var9.ae(0.0, -1.0, 0.0));
               double var4 = -1.0;
               var9 = var9.ag(0.0, 1.0, 0.0);

               for (AxisAlignedBB var7 : var3) {
                  var4 = var7.b(var9, var4);
               }

               this.cAC.VE().k(var8.dDW, var8.dDX + var4, var8.dDY, this.NV);
            }
         }
      }
   }

   protected void ajv() {
      Vec3 var1 = this.ajy();
      int var2 = this.djq.ajp();

      for (int var3 = this.djq.ajq(); var3 < this.djq.ajp(); var3++) {
         if (this.djq.gG(var3).djB != (int)var1.dDX) {
            var2 = var3;
            break;
         }
      }

      float var8 = this.cAC.width * this.cAC.width * this.djv;

      for (int var4 = this.djq.ajq(); var4 < var2; var4++) {
         Vec3 var5 = this.djq.d(this.cAC, var4);
         if (var1.y(var5) < (double)var8) {
            this.djq.gI(var4 + 1);
         }
      }

      int var9 = bt.bM(this.cAC.width);
      int var10 = (int)this.cAC.height + 1;
      int var6 = var9;

      for (int var7 = var2 - 1; var7 >= this.djq.ajq(); var7--) {
         if (this.a(var1, this.djq.d(this.cAC, var7), var9, var10, var6)) {
            this.djq.gI(var7);
            break;
         }
      }

      this.n(var1);
   }

   protected void n(Vec3 var1) {
      if (this.djs - this.djt > 100) {
         if (var1.y(this.dju) < 2.25) {
            this.ajx();
         }

         this.djt = this.djs;
         this.dju = var1;
      }
   }

   public boolean ajw() {
      return this.djq == null || this.djq.le();
   }

   public void ajx() {
      this.djq = null;
   }

   protected abstract Vec3 ajy();

   protected abstract boolean ajz();

   protected boolean ajA() {
      return this.cAC.isInWater() || this.cAC.isInLava();
   }

   protected void ajB() {
   }

   protected abstract boolean a(Vec3 var1, Vec3 var2, int var3, int var4, int var5);
}
