package hackclient.rise;

import net.minecraft.init.Items;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;

public class NoFall_ClutchMode extends aks<NoFallModule> {
   private ux ali = ux.alu;
   private net.minecraft.util.b alj = null;
   private net.minecraft.util.b CI = null;
   private rip.vantage.commons.util.time.a alk = new rip.vantage.commons.util.time.a();
   private rip.vantage.commons.util.time.a all = new rip.vantage.commons.util.time.a();
   private int CH = -1;
   private int alm = -1;
   private boolean aln = false;
   private boolean alo = false;
   private boolean alp = false;
   private Vector2f alq = null;
   @EventLink(
      cH = 2
   )
   public final dk<Event_ek> alr = var1x -> {
      switch (this.ali) {
         case alu:
            if (aHu.bki.aO || aHu.bki.ug >= 0.0 || aHu.bki.cvA < 2.0F) {
               return;
            }

            this.CH = aiy.e(Items.cTR);
            if (this.CH == -1) {
               return;
            }

            this.ali = ux.alv;
            this.alk.aX();
            break;
         case alv:
            this.alj = this.lh();
            if (this.alj == null) {
               return;
            }

            double var2x = aHu.bki.gX - (double)this.alj.xg();
            double var5 = 8.0;
            if (var2x < var5 && var2x > 3.0) {
               this.ali = ux.alw;
               this.alk.aX();
            } else if (this.alk.T(50L)) {
               this.ali = ux.alu;
            }
            break;
         case alw:
            bu var10 = this.d(bu.class);
            bu.setSlot(this.CH);
            bs.a(new Vector2f(aHu.bki.pn, 90.0F), 5.0, cb.gH);
            if (Math.abs(aHu.bki.po - 90.0F) < 15.0F || this.alk.T(200L)) {
               this.alo = true;
               this.alq = new Vector2f(aHu.bki.pn, 90.0F);
               this.ali = ux.alx;
               this.alk.aX();
            }
            break;
         case alx:
            this.alo = true;
            break;
         case aly:
            if (aHu.bki.aO || this.alk.T(3000L)) {
               if (this.CI != null) {
                  this.alm = aiy.e(Items.cTQ);
                  ChatUtil.b("S");
                  if (this.alm != -1) {
                     this.ali = ux.alz;
                     this.alk.aX();
                  } else {
                     this.li();
                  }
               } else {
                  this.li();
               }
            }
            break;
         case alz:
            if (this.CI == null) {
               this.li();
            } else {
               double var7 = aHu.bki.getDistance((double)this.CI.xf() + 0.5, (double)this.CI.xg() + 0.5, (double)this.CI.xj() + 0.5);
               if (var7 < 5.0) {
                  bu var10000 = this.d(bu.class);
                  bu.setSlot(this.alm);
                  aHu.bki.cLn.cMU = this.alm;
                  Vec3 var9 = new Vec3((double)this.CI.xf() + 0.5, (double)this.CI.xg() + 0.5, (double)this.CI.xj() + 0.5);
                  this.alq = ajj.h(var9);
                  bs.a(this.alq, 10.0, cb.gH);
                  this.alp = true;
               } else {
                  this.li();
               }
            }
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<ej> als = var1x -> {
      if (this.ali == ux.alx && this.alo) {
         bs.a(this.alq, 10.0, cb.gH);
         float var4 = aHu.bki.po;
         aHu.bki.pn = this.alq.x;
         aHu.bki.po = this.alq.y;
         aHu.bkr.al(1.0F);
         bu var10000 = this.d(bu.class);
         bu.setSlot(this.CH);
         aHu.bkJ = 0;
         aHu.BA();
         aHu.bki.po = var4;
         this.CI = new net.minecraft.util.b(aHu.bki.gW, aHu.bki.gX - 1.0, aHu.bki.gY);
         this.aln = true;
         this.all.aX();
         ChatUtil.b("MLG water placed at distance: " + (aHu.bki.gX - (double)this.alj.xg()));
         this.ali = ux.aly;
         this.alk.aX();
         this.alo = false;
      } else if (this.ali == ux.alz && this.alp) {
         float var3 = aHu.bki.po;
         aHu.bkr.al(1.0F);
         aHu.bkJ = 0;
         ChatUtil.b("Picked up water MLG");
         this.li();
         this.alp = false;
      }
   };
   @EventLink
   public final dk<Event_fj> alt = var1x -> {
      if (this.ali == ux.alx && this.alo) {
         var1x.setCancelled(true);
         this.alo = false;
      } else if (this.ali == ux.alz && this.alp) {
         var1x.setCancelled(true);
         this.alp = false;
      }
   };

   public NoFall_ClutchMode(String var1, NoFallModule var2) {
      super(var1, var2);
   }

   private net.minecraft.util.b lh() {
      double var1 = aHu.bki.gW;
      double var3 = aHu.bki.gX;
      double var5 = aHu.bki.gY;
      double var7 = aHu.bki.uf;
      double var9 = aHu.bki.ug;
      double var11 = aHu.bki.uh;
      AxisAlignedBB var13 = aHu.bki.Ve();
      int var14 = 0;

      while (var3 > 0.0 && var14++ < 200) {
         float var15 = aHu.bki.bnP.dCI;
         float var16 = aHu.bki.bnP.cyp;
         float var17 = aHu.bki.pn;
         float var18 = var15 * var15 + var16 * var16;
         if (var18 >= 1.0E-4F) {
            float var19 = net.minecraft.util.bt.bK(var18);
            if (var19 < 1.0F) {
               var19 = 1.0F;
            }

            var19 = 0.02F / var19;
            float var20 = var15 * var19;
            float var21 = var16 * var19;
            float var22 = net.minecraft.util.bt.bx(var17 * (float) Math.PI / 180.0F);
            float var23 = net.minecraft.util.bt.bB(var17 * (float) Math.PI / 180.0F);
            var7 += (double)(var20 * var23 - var21 * var22);
            var11 += (double)(var21 * var23 + var20 * var22);
         }

         var9 -= 0.08;
         var9 *= 0.98F;
         var7 *= 0.91F;
         var11 *= 0.91F;
         double var45 = var7;
         double var46 = var9;
         double var47 = var11;
         AxisAlignedBB var25 = var13.ae(var7, 0.0, 0.0);

         for (AxisAlignedBB var28 : aHu.bkd.a(aHu.bki, var25)) {
            var45 = var28.a(var13, var45);
         }

         var13 = var13.ag(var45, 0.0, 0.0);
         var1 += var45;
         AxisAlignedBB var29 = var13.ae(0.0, var9, 0.0);

         for (AxisAlignedBB var32 : aHu.bkd.a(aHu.bki, var29)) {
            var46 = var32.b(var13, var46);
         }

         var13 = var13.ag(0.0, var46, 0.0);
         var3 += var46;
         AxisAlignedBB var48 = var13.ae(0.0, 0.0, var11);

         for (AxisAlignedBB var34 : aHu.bkd.a(aHu.bki, var48)) {
            var47 = var34.c(var13, var47);
         }

         var13 = var13.ag(0.0, 0.0, var47);
         var5 += var47;
         if (var46 != var9 && var9 < 0.0) {
            return new net.minecraft.util.b(var1, var3, var5);
         }

         if (Math.abs(var7) < 0.003) {
            var7 = 0.0;
         }

         if (Math.abs(var9) < 0.003) {
            var9 = 0.0;
         }

         if (Math.abs(var11) < 0.003) {
            var11 = 0.0;
         }

         var7 = var45;
         var9 = var46;
         var11 = var47;
      }

      return null;
   }

   private void li() {
      this.ali = ux.alu;
      this.alj = null;
      this.CI = null;
      this.CH = -1;
      this.alm = -1;
      this.aln = false;
      this.alk.aX();
      this.all.aX();
      this.alo = false;
      this.alp = false;
      this.alq = null;
   }
}
