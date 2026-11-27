package hackclient.rise;

import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;

@gm(
   aliases = {"KB Displacement", "Manual KB Displacement"},
   description = "Silently steers your post-hit server yaw toward nearby hazards for manual fights.",
   category = Category.GHOST
)
public final class KBDisplacementModule extends gj {
   private final NumberValue Bp = new NumberValue("Rotation Speed", this, 8, 1, 20, 1);
   private final NumberValue Bq = new NumberValue("Tracking Range", this, 6.0, 3.0, 8.0, 0.1);
   private final BooleanValue Br = new BooleanValue("Debug", this, false);
   private EntityLivingBase Bs;
   private le Bt;
   private int Bu;
   private String Bv = "";
   private int Bw = -1;
   @EventLink
   public final dk<fh> Bx = var1 -> this.gS();
   @EventLink
   public final dk<Event_er> By = var1 -> {
      KillAuraModule var2 = this.e(KillAuraModule.class);
      if (var2 == null || !var2.isEnabled()) {
         if (!var1.isCancelled() && var1.dd() != null) {
            this.Bs = var1.dd();
            this.Bu = 2;
            this.a("armed", null, this.Bs);
         }
      }
   };
   @EventLink
   public final dk<Event_ek> Bz = var1 -> {
      if (this.Bs != null) {
         if (this.Bu > 0) {
            this.Bu--;
         }

         if (!this.x(this.Bs)) {
            this.a("rejected:no-target", null, this.Bs);
            this.gS();
         } else if (!this.eV()) {
            this.a("rejected:no-kb-source", null, this.Bs);
         } else if (this.Bs.cxN <= 0 && this.Bu <= 0) {
            this.a("rejected:hurt-time-ended", null, this.Bs);
            this.gS();
         } else if (this.h(this.Bs)) {
            this.a("rejected:crit-priority", null, this.Bs);
         } else {
            this.Bt = this.y(this.Bs);
            if (this.Bt == null) {
               this.a("rejected:no-plan", null, this.Bs);
            } else {
               Vector2f var2 = ajj.a(this.Bs, true, this.Bq.xq().doubleValue());
               Vector2f var3 = new Vector2f(this.Bt.BB, var2.getY());
               bs.a(var3, this.Bp.xq().doubleValue(), cb.gH, null, true);
               this.f(var3);
               this.a("applied", this.Bt, this.Bs);
            }
         }
      }
   };

   @Override
   public void onEnable() {
      this.gS();
   }

   @Override
   public void onDisable() {
      this.gS();
   }

   private void gS() {
      this.Bs = null;
      this.Bt = null;
      this.Bu = 0;
      this.Bv = "";
      this.Bw = -1;
   }

   private boolean x(EntityLivingBase var1) {
      return var1 != null && !var1.cvw && aHu.bki != null && aHu.bkd != null && (double)aHu.bki.T((Entity)var1) <= this.Bq.xq().doubleValue() + 1.0;
   }

   private boolean eV() {
      return aHu.bki != null && (aHu.bki.isSprinting() || net.minecraft.enchantment.l.I(aHu.bki) > 0);
   }

   private boolean g(EntityLivingBase var1) {
      return var1 != null
         && aHu.bki.cvA > 0.0F
         && !aHu.bki.aO
         && !aHu.bki.isOnLadder()
         && !aHu.bki.isInWater()
         && !aHu.bki.a(net.minecraft.potion.a.dka)
         && aHu.bki.cva == null;
   }

   private boolean h(EntityLivingBase var1) {
      return this.g(var1) && aHu.bki.ug < 0.0;
   }

   private le y(EntityLivingBase var1) {
      AxisAlignedBB var2 = var1.Ve();
      le var3 = null;

      for (int var4 = 0; var4 < 32; var4++) {
         double var5 = (Math.PI * 2) * (double)var4 / 32.0;
         double var7 = -Math.sin(var5);
         double var9 = Math.cos(var5);

         for (double var11 = 0.8; var11 <= 5.0; var11 += 0.35) {
            AxisAlignedBB var13 = var2.ag(var7 * var11, 0.0, var9 * var11);
            le var14 = this.b(var1, var13, var7, var9, var11);
            if (var14 != null && (var3 == null || var14.BE > var3.BE)) {
               var3 = var14;
            }

            if (!aHu.bkd.a(var1, var13.ah(0.02, 0.0, 0.02)).isEmpty()) {
               break;
            }
         }
      }

      return var3 != null && var3.BE >= 45.0 ? var3 : null;
   }

   private le b(EntityLivingBase var1, AxisAlignedBB var2, double var3, double var5, double var7) {
      AxisAlignedBB var9 = var2.ah(0.05, 0.0, 0.05);
      AxisAlignedBB var10 = var9.ag(0.0, -0.35, 0.0);
      String var11 = null;
      double var12 = Double.NEGATIVE_INFINITY;
      if (this.a(var9, Material.bhU) || this.a(var10, Material.bhU)) {
         var11 = "Lava";
         var12 = 150.0 - var7 * 8.0;
      } else if (this.a(var9, BlockWeb.class) || this.a(var10, BlockWeb.class)) {
         var11 = "Web";
         var12 = 125.0 - var7 * 7.0;
      } else if (this.b(var9) || this.b(var10)) {
         var11 = "Fire";
         var12 = 100.0 - var7 * 7.0;
      } else if (!this.a(var9, Blocks.cQc) && !this.a(var10, Blocks.cQc)) {
         double var14 = this.a(var10, 24);
         if (var14 < 0.0) {
            var11 = var10.dwY <= 8.0 ? "Void" : "Deep Drop";
            var12 = (var10.dwY <= 8.0 ? 145.0 : 108.0) - var7 * 7.0;
         } else if (var14 >= 4.0) {
            var11 = "Ditch";
            var12 = 88.0 + Math.min(var14, 10.0) * 3.5 - var7 * 6.0;
         } else if (this.a(var9, Material.bhT) || this.a(var10, Material.bhT)) {
            var11 = "Water";
            var12 = 58.0 + Math.max(0.0, var14) * 2.0 - var7 * 5.0;
         }
      } else {
         var11 = "Cactus";
         var12 = 96.0 - var7 * 6.0;
      }

      if (var11 == null) {
         return null;
      } else {
         float var16 = (float)Math.toDegrees(Math.atan2(var5, var3)) - 90.0F;
         float var15 = ajj.a(var1, true, this.Bq.xq().doubleValue()).getY();
         return new le(var1.getEntityId(), var16, var15, var7, var12, var11);
      }
   }

   private double a(AxisAlignedBB var1, int var2) {
      int var5 = net.minecraft.util.bt.aI(var1.dwX + 1.0E-4);
      int var6 = net.minecraft.util.bt.aI(var1.dxa - 1.0E-4);
      int var7 = net.minecraft.util.bt.aI(var1.dwZ + 1.0E-4);
      int var8 = net.minecraft.util.bt.aI(var1.dxc - 1.0E-4);
      int var9 = net.minecraft.util.bt.aI(var1.dwY) - 1;
      int var10 = Math.max(0, var9 - var2);
      double var11 = Double.POSITIVE_INFINITY;

      for (int var13 = var5; var13 <= var6; var13++) {
         for (int var14 = var7; var14 <= var8; var14++) {
            boolean var15 = false;

            for (int var16 = var9; var16 >= var10; var16--) {
               net.minecraft.util.b var17 = new net.minecraft.util.b(var13, var16, var14);
               IBlockState var18 = aHu.bkd.L(var17);
               AxisAlignedBB var19 = var18.dg().a(aHu.bkd, var17, var18);
               if (var19 != null) {
                  double var20 = Math.max(0.0, var1.dwY - var19.dxb);
                  var11 = Math.min(var11, var20);
                  var15 = true;
                  break;
               }
            }

            if (!var15) {
               return -1.0;
            }
         }
      }

      return var11 == Double.POSITIVE_INFINITY ? -1.0 : var11;
   }

   private boolean a(AxisAlignedBB var1, Material var2) {
      return this.a(var1, var1x -> var1x.xO() == var2);
   }

   private boolean a(AxisAlignedBB var1, Class<? extends Block> var2) {
      return this.a(var1, var2::isInstance);
   }

   private boolean a(AxisAlignedBB var1, Block var2) {
      return this.a(var1, var1x -> var1x == var2);
   }

   private boolean b(AxisAlignedBB var1) {
      return this.a(var1, var0 -> var0 == Blocks.cPt || var0 == Blocks.cOC || var0 == Blocks.cOD);
   }

   private boolean a(AxisAlignedBB var1, Predicate<Block> var2) {
      int var5 = net.minecraft.util.bt.aI(var1.dwX + 1.0E-4);
      int var6 = net.minecraft.util.bt.aI(var1.dxa - 1.0E-4);
      int var7 = net.minecraft.util.bt.aI(var1.dwY + 1.0E-4);
      int var8 = net.minecraft.util.bt.aI(var1.dxb - 1.0E-4);
      int var9 = net.minecraft.util.bt.aI(var1.dwZ + 1.0E-4);
      int var10 = net.minecraft.util.bt.aI(var1.dxc - 1.0E-4);

      for (int var11 = var5; var11 <= var6; var11++) {
         for (int var12 = var7; var12 <= var8; var12++) {
            for (int var13 = var9; var13 <= var10; var13++) {
               Block var14 = aHu.bkd.L(new net.minecraft.util.b(var11, var12, var13)).dg();
               if (var2.test(var14)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void f(Vector2f var1) {
      if (var1 != null) {
         float var10000 = aHu.bki.pn + net.minecraft.util.bt.bN(var1.getX() - aHu.bki.pn);
      }
   }

   private void a(String var1, le var2, EntityLivingBase var3) {
      if (this.Br.xq() && aHu.bki != null) {
         String var4 = var2 == null
            ? String.format("%s hurt=%d", var1, var3 == null ? -1 : var3.cxN)
            : String.format(
               "%s %s score=%.1f yaw=%.1f pitch=%.1f dist=%.2f hurt=%d", var1, var2.BF, var2.BE, var2.BB, var2.BC, var2.BD, var3 == null ? -1 : var3.cxN
            );
         if (!var4.equals(this.Bv) || aHu.bki.aUE - this.Bw >= 8) {
            this.Bv = var4;
            this.Bw = aHu.bki.aUE;
            ChatUtil.c(ChatUtil.getPrefix() + "[KB Module] " + var4);
         }
      }
   }
}
