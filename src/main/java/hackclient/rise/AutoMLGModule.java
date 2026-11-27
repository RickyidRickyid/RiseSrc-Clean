package hackclient.rise;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

@gm(
   aliases = {"module.movement.automlg.name"},
   description = "module.movement.automlg.description",
   category = Category.MOVEMENT
)
public class AutoMLGModule extends gj {
   private final NumberValue CC = new NumberValue("Fall Distance", this, 4.0, 3.0, 20.0, 0.5);
   private final NumberValue CD = new NumberValue("Pickup Delay", this, 4, 1, 20, 1);
   private final BooleanValue CE = new BooleanValue("Auto Pickup", this, true);
   private final BooleanValue CF = new BooleanValue("Auto Disable", this, false);
   private lt CG = lt.CL;
   private int CH = -1;
   private int qJ;
   private net.minecraft.util.b CI;
   @EventLink(
      cH = 3
   )
   public final dk<Event_ek> CJ = var1 -> {
      if (aHu.bki != null && aHu.bkd != null && !aHu.bki.cvw) {
         if (this.CG != lt.CL && this.CH != -1) {
            bu.b(this.CH, true);
         }

         switch (this.CG) {
            case CL:
               this.gX();
               break;
            case CM:
               this.gY();
               break;
            case CN:
               this.gZ();
               break;
            case CO:
               this.ha();
         }
      }
   };

   @Override
   public void onEnable() {
      this.gU();
   }

   @Override
   public void onDisable() {
      this.CG = lt.CL;
      this.CH = -1;
      this.CI = null;
   }

   private void gU() {
      this.CG = lt.CL;
      this.CH = -1;
      this.qJ = 0;
      this.CI = null;
   }

   private boolean o(double var1) {
      AxisAlignedBB var3 = aHu.bki.Ve().ag(0.0, var1, 0.0);
      return !aHu.bkd.a(aHu.bki, var3).isEmpty();
   }

   private Vec3 a(net.minecraft.util.b var1, net.minecraft.util.ao var2, net.minecraft.util.ce var3) {
      Vec3 var4 = new Vec3((double)var1.xf() + Math.random(), (double)var1.xg() + Math.random(), (double)var1.xj() + Math.random());
      switch (ls.CK[var2.ordinal()]) {
         case 1:
            var4.dDX = (double)var1.xg();
            break;
         case 2:
            var4.dDX = (double)(var1.xg() + 1);
            break;
         case 3:
            var4.dDY = (double)var1.xj();
            break;
         case 4:
            var4.dDY = (double)(var1.xj() + 1);
            break;
         case 5:
            var4.dDW = (double)var1.xf();
            break;
         case 6:
            var4.dDW = (double)(var1.xf() + 1);
      }

      if (var3 != null && var3.dei != null && var3.dh() != null && var3.dh().equals(var1) && var3.dCL == var2) {
         var4 = var3.dei;
      }

      return var4;
   }

   private net.minecraft.util.b d(net.minecraft.util.ce var1) {
      if (var1 != null && var1.dh() != null && var1.dCL != null) {
         net.minecraft.util.b var2 = var1.dh();
         net.minecraft.util.b var3 = var2.x(var1.dCL);
         Block var4 = aHu.bkd.L(var3).dg();
         return !var4.a((World)aHu.bkd, var3) && !var4.xO().Ah() ? var2 : var3;
      } else {
         return null;
      }
   }

   private boolean e(net.minecraft.util.b var1) {
      if (var1 == null) {
         return false;
      } else {
         IBlockState var2 = aHu.bkd.L(var1);
         Block var3 = var2.dg();
         return (var3 == Blocks.cOB || var3 == Blocks.cOA) && var3 instanceof BlockLiquid && var2.b(BlockLiquid.bat) == 0;
      }
   }

   private net.minecraft.util.b gV() {
      net.minecraft.util.b var1 = new net.minecraft.util.b(aHu.bki);
      net.minecraft.util.b var2 = null;
      double var3 = Double.MAX_VALUE;

      for (int var5 = -3; var5 <= 3; var5++) {
         for (int var6 = -2; var6 <= 2; var6++) {
            for (int var7 = -3; var7 <= 3; var7++) {
               net.minecraft.util.b var8 = var1.C(var5, var6, var7);
               if (this.e(var8)) {
                  double var9 = aHu.bki.O((double)var8.xf() + 0.5, (double)var8.xg() + 0.5, (double)var8.xj() + 0.5);
                  if (var9 < var3) {
                     var3 = var9;
                     var2 = var8;
                  }
               }
            }
         }
      }

      return var2;
   }

   private net.minecraft.util.b gW() {
      if (this.e(this.CI)) {
         return this.CI;
      } else {
         net.minecraft.util.b var1 = this.gV();
         if (var1 != null) {
            this.CI = var1;
         }

         return this.CI;
      }
   }

   private boolean a(ItemStack var1, net.minecraft.util.b var2) {
      if (var1 != null && var1.bP() == Items.cTQ && var2 != null) {
         Vector2f var3 = ajj.h(new Vec3((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5));
         float var4 = aHu.bki.pn;
         float var5 = aHu.bki.po;
         aHu.bki.pn = var3.x;
         aHu.bki.po = var3.y;
         boolean var6 = aHu.bjS.a(aHu.bki, aHu.bkd, var1);
         aHu.bki.pn = var4;
         aHu.bki.po = var5;
         if (var6) {
            aHu.bkJ = 0;
         }

         return var6;
      } else {
         return false;
      }
   }

   private void gX() {
      if (!(aHu.bki.cvA < this.CC.xq().floatValue()) && !(aHu.bki.ug >= 0.0) && !aHu.bki.isInWater() && !aHu.bki.isInLava() && !aHu.bki.aO && !aHu.bki.cLJ.cNa) {
         int var1 = aiy.e(Items.cTR);
         if (var1 != -1) {
            this.CH = var1;
            bu.b(this.CH, true);
            this.CG = lt.CM;
            this.qJ = 0;
         }
      }
   }

   private void gY() {
      this.qJ++;
      if (aHu.bki.aO || aHu.bki.isInWater() || aHu.bki.cvw || this.qJ > 100) {
         cg.e("Auto MLG", "Failed - couldn't place water in time");
         this.gU();
      } else if (aHu.bki.ug > 0.5) {
         this.gU();
      } else {
         ItemStack var1 = bu.bO();
         if (var1 != null && var1.bP() == Items.cTR) {
            bs.a(new Vector2f(aHu.bki.pn, 90.0F), 10.0, cb.gH);
            double var2 = Math.max(aHu.bki.ug * 2.0, -4.5);
            if (this.o(var2)) {
               net.minecraft.util.ce var4 = aep.c(bs.fk, (double)aHu.bjS.Id());
               if (var4 != null && var4.dCK == net.minecraft.util.cf.dCO && var4.dCL != null && var4.dh() != null && !((double)var4.dh().xg() >= aHu.bki.gX)) {
                  this.a(var4.dh(), var4.dCL, var4);
                  ItemStack var6 = bu.bO();
                  if (var6 != null && var6.bP() == Items.cTR) {
                     boolean var7 = false;
                     ahu.m(new net.minecraft.network.play.client.m());
                     if (!var7) {
                        ahu.m(new net.minecraft.network.play.client.k(var6));
                        var7 = true;
                     }

                     if (var7) {
                        this.CI = this.d(var4);
                        aHu.bkJ = 0;
                        this.CG = lt.CN;
                        this.qJ = 0;
                     }
                  } else {
                     cg.e("Auto MLG", "Failed - no water bucket in hand");
                     this.gU();
                  }
               }
            }
         } else {
            cg.e("Auto MLG", "Failed - no water bucket in hand");
            this.gU();
         }
      }
   }

   private void gZ() {
      this.qJ++;
      bs.a(new Vector2f(aHu.bki.pn, 90.0F), 10.0, cb.gH);
      if (!aHu.bki.aO && !aHu.bki.isInWater()) {
         if (this.qJ > 60) {
            cg.e("Auto MLG", "Failed - landing timed out");
            this.gU();
         }
      } else {
         if (this.CE.xq()) {
            this.CG = lt.CO;
            this.qJ = 0;
         } else {
            cg.e("Auto MLG", "Water placed successfully!");
            this.gU();
            if (this.CF.xq()) {
               this.toggle();
            }
         }
      }
   }

   private void ha() {
      this.qJ++;
      ItemStack var1 = bu.bO();
      if (var1 != null && var1.bP() == Items.cTR) {
         cg.e("Auto MLG", "MLG successful!");
         this.gU();
         if (this.CF.xq()) {
            this.toggle();
         }
      } else {
         net.minecraft.util.b var2 = this.gW();
         if (var2 != null) {
            bs.a(ajj.h(new Vec3((double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5)), 30.0, cb.gH);
         } else {
            bs.a(new Vector2f(aHu.bki.pn, 90.0F), 10.0, cb.gH);
         }

         if (this.qJ >= this.CD.xq().intValue()) {
            ItemStack var3 = bu.bO();
            if (var3 != null && var3.bP() == Items.cTQ && var2 != null && this.a(var3, var2)) {
               ahu.m(new net.minecraft.network.play.client.m());
               cg.e("Auto MLG", "MLG successful!");
               this.gU();
               if (this.CF.xq()) {
                  this.toggle();
               }
            }
         }

         if (this.qJ > this.CD.xq().intValue() + 40) {
            cg.e("Auto MLG", "Pickup timed out, resetting");
            this.gU();
         }
      }
   }
}
