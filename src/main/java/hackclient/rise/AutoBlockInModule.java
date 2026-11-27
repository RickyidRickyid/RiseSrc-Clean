package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

@gm(
   aliases = {"Auto Block-In", "Auto Enclose", "Block In", "Self Trap", "Surround", "Instant Bunker"},
   description = "Builds a block enclosure around you.",
   category = Category.PLAYER
)
public final class AutoBlockInModule extends gj {
   private static final double aec = 4.5;
   private static final int[][] aed = new int[][]{{0, 1}, {-1, 0}, {0, -1}, {1, 0}};
   private static final double[] aee = new double[]{0.5, 0.2, 0.8};
   private final BoundsNumberValue aef = new BoundsNumberValue("Rotation Speed", this, 5, 10, 0, 10, 1);
   private final BooleanValue aeg = new BooleanValue("Disable When Airborne", this, false);
   private int aeh;
   private int aei;
   private int aej = -1;
   private int aek = -1;
   private tm ael;
   @EventLink
   private final dk<fh> aem = var1 -> this.setEnabled(false);
   @EventLink(
      cH = 1
   )
   private final dk<Event_ek> aen = var1 -> {
      this.clear();
      if (aHu.bki != null && aHu.bkd != null && !aHu.bki.cvw && (!this.aeg.xq() || aHu.bki.aO)) {
         if (this.jW() && !aHu.bki.cLn.cMW && !this.jV()) {
            this.aek = this.jT();
            if (this.aek < 0) {
               this.setEnabled(false);
            } else {
               this.ael = this.jS();
               if (this.ael == null && this.jU() && aHu.bki.aO && Math.hypot(aHu.bki.uf, aHu.bki.uh) < 0.03) {
                  this.setEnabled(false);
               } else {
                  this.aej = aHu.bki.aUE;
                  if (this.ael != null) {
                     bu.setSlot(this.aek);
                     double var2 = this.aef.xx().doubleValue();
                     if (var2 != 0.0) {
                        bs.a(this.ael.aev, var2, cb.gI);
                     }
                  }
               }
            }
         }
      } else {
         this.setEnabled(false);
      }
   };
   @EventLink(
      cH = -1
   )
   private final dk<Event_eh> aeo = var1 -> {
      if (this.jX()
         && this.ael != null
         && bu.bQ() == this.aek
         && this.j(bu.bO())
         && !bb.a(false, true, true, true, true)
         && (this.aei == Integer.MIN_VALUE || aHu.bki.aUE - this.aei >= 2)) {
         net.minecraft.util.ce var2 = hackclient.rise.aep.c(bs.fn, 4.5);
         if (this.a(var2, this.ael.aet, this.ael.aeu) && this.k(this.ael.aes)) {
            if (aHu.bjS.a(aHu.bki, aHu.bkd, bu.bO(), var2.dh(), var2.dCL, var2.dei)) {
               aHu.bki.swingItem();
               this.aei = aHu.bki.aUE;
            }
         }
      }
   };
   @EventLink(
      cH = -1
   )
   private final dk<Event_ea> aep = var1 -> {
      if (this.jX()) {
         var1.setForward(0.0F);
         var1.setStrafe(0.0F);
         if (!this.jU()) {
            double var2 = Math.floor(aHu.bki.gW) + 0.5 - aHu.bki.gW;
            double var4 = Math.floor(aHu.bki.gY) + 0.5 - aHu.bki.gY;
            double var6 = Math.toDegrees(Math.atan2(var4, var2)) - 90.0;
            float var8 = bs.bd() && bs.fk != null ? bs.fk.x : aHu.bki.pn;
            double var9 = Double.POSITIVE_INFINITY;

            for (int var11 = -1; var11 <= 1; var11++) {
               for (int var12 = -1; var12 <= 1; var12++) {
                  if (var11 != 0 || var12 != 0) {
                     double var13 = Math.toDegrees(ait.direction(var8, (double)var11, (double)var12));
                     double var15 = Math.abs(net.minecraft.util.bt.aM(var13 - var6));
                     if (var15 < var9) {
                        var9 = var15;
                        var1.setForward((float)var11);
                        var1.setStrafe((float)var12);
                     }
                  }
               }
            }
         }
      }
   };
   @EventLink(
      cH = -1
   )
   private final dk<Event_ep> aeq = var1 -> {
      if (this.jX()) {
         aHu.bki.setSprinting(false);
      }
   };
   @EventLink(
      cH = -1
   )
   private final dk<ej> aer = var1 -> {
      if (this.jX()) {
         aHu.bki.setSprinting(false);
         var1.setSprinting(false);
      }
   };

   @Override
   public void onEnable() {
      this.clear();
      this.aei = Integer.MIN_VALUE;
      if (aHu.bki != null && aHu.bkd != null) {
         this.aeh = Math.floorMod(Math.round(aHu.bki.pn / 90.0F), 4);
      } else {
         this.setEnabled(false);
      }
   }

   @Override
   public void onDisable() {
      this.clear();
   }

   private tm jS() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(aHu.bki);
      net.minecraft.util.b var2 = var1.hq(2);
      if (this.j(var2)) {
         tm var3 = this.i(var2);
         if (var3 != null) {
            return var3;
         }

         for (int var4 = 0; var4 < 4; var4++) {
            int[] var5 = aed[(this.aeh + var4) % 4];
            var3 = this.i(var2.C(var5[0], 0, var5[1]));
            if (var3 != null) {
               return var3;
            }
         }
      }

      for (int var8 = 0; var8 < 4; var8++) {
         int[] var9 = aed[(this.aeh + var8) % 4];

         for (int var10 = -1; var10 <= 1; var10++) {
            tm var6 = this.i(var1.C(var9[0], var10, var9[1]));
            if (var6 != null) {
               return var6;
            }
         }
      }

      return null;
   }

   private tm i(net.minecraft.util.b var1) {
      if (!this.k(var1)) {
         return null;
      } else {
         tm var2 = null;
         double var3 = Double.POSITIVE_INFINITY;
         Vec3 var5 = aHu.bki.aQ(1.0F);

         for (net.minecraft.util.ao var9 : net.minecraft.util.ao.values()) {
            net.minecraft.util.b var10 = var1.x(var9.ato());
            if (aHu.bkd.aJ(var10)) {
               Block var11 = aHu.bkd.L(var10).dg();
               if (var11.xS() && !(var11 instanceof BlockContainer) && !aiy.aSZ.contains(var11)) {
                  for (double var15 : aee) {
                     for (double var20 : aee) {
                        double var22 = var9.atx() == net.minecraft.util.ap.dzX ? (double)(var9 == net.minecraft.util.ao.dzL ? 1 : 0) : var15;
                        double var24 = var9.atx() == net.minecraft.util.ap.dzY
                           ? (double)(var9 == net.minecraft.util.ao.dzH ? 1 : 0)
                           : (var9.atx() == net.minecraft.util.ap.dzX ? var15 : var20);
                        double var26 = var9.atx() == net.minecraft.util.ap.dzZ ? (double)(var9 == net.minecraft.util.ao.dzJ ? 1 : 0) : var20;
                        Vec3 var28 = new Vec3((double)var10.xf() + var22, (double)var10.xg() + var24, (double)var10.xj() + var26);
                        double var29 = var5.x(var28);
                        if (!(var29 > 4.5)) {
                           Vector2f var31 = ajj.h(var28);
                           double var32 = var29 + (double)Math.abs(net.minecraft.util.bt.bN(var31.x - aHu.bki.pn)) * 0.01;
                           if (var32 < var3 && this.a(hackclient.rise.aep.c(var31, 4.5), var10, var9)) {
                              var2 = new tm(var1, var10, var9, var31);
                              var3 = var32;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var2;
      }
   }

   private boolean a(net.minecraft.util.ce var1, net.minecraft.util.b var2, net.minecraft.util.ao var3) {
      return var1 != null && var1.dCK == net.minecraft.util.cf.dCO && var2.equals(var1.dh()) && var1.dCL == var3;
   }

   private boolean j(net.minecraft.util.b var1) {
      return aHu.bkd.aJ(var1) && aHu.bkd.L(var1).dg().a((World)aHu.bkd, var1);
   }

   private boolean k(net.minecraft.util.b var1) {
      return this.j(var1) && aHu.bkd.Th().bm(var1) && aHu.bkd.s(new AxisAlignedBB(var1, var1.C(1, 1, 1)));
   }

   private boolean j(ItemStack var1) {
      if (var1 != null && var1.dap > 0 && var1.bP() instanceof af) {
         Block var2 = ((af)var1.bP()).dg();
         return var2.xS() && !aiy.aSY.contains(var2);
      } else {
         return false;
      }
   }

   private int jT() {
      int var1 = aHu.bki.cLn.cMU;

      for (int var2 = 0; var2 < 9; var2++) {
         int var3 = (var1 + var2) % 9;
         if (this.j(aHu.bki.cLn.fi(var3))) {
            return var3;
         }
      }

      return -1;
   }

   private boolean jU() {
      double var1 = aHu.bki.gW - Math.floor(aHu.bki.gW);
      double var3 = aHu.bki.gY - Math.floor(aHu.bki.gY);
      return var1 >= 0.31 && var1 <= 0.69 && var3 >= 0.31 && var3 <= 0.69;
   }

   private boolean jV() {
      return bs.bd() && bs.bK();
   }

   private boolean jW() {
      return aHu.bki != null
         && aHu.bkd != null
         && !aHu.bki.cvw
         && aHu.bkp == null
         && !aHu.bki.isUsingItem()
         && !aHu.bjS.Il()
         && !aHu.bjS.In()
         && aHu.bki.cLq == aHu.bki.cLp;
   }

   private boolean jX() {
      return aHu.bki != null && this.aej == aHu.bki.aUE && this.jW();
   }

   private void clear() {
      this.aej = -1;
      this.aek = -1;
      this.ael = null;
   }
}
