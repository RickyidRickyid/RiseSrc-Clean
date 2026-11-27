package hackclient.rise;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ai;

public class NoSlow_LegitMode extends aks<NoSlowModule> {
   private static final int PD = 32;
   private static final int PE = 12;
   private static final int PF = 0;
   private int PG;
   private boolean PH;
   private boolean PI;
   private boolean PJ;
   private int PK;
   @EventLink
   public final dk<ej> PL = var1x -> {
      if (aHu.bki != null && aHu.bki.VW() != null) {
         if (bc.cR) {
            this.PG++;
         }

         if (this.ib()) {
            if (!bc.cR) {
               bc.cR = true;
               this.PG = aHu.bki.act();
            }

            aHu.bki.acu();
            aHu.aLB.ckS.az(false);
         }

         if (bc.cR && (this.PG >= 32 || this.PH)) {
            this.gz();
         }
      }
   };
   @EventLink
   public final dk<Event_en> PM = var1x -> {
      if (!this.ic()) {
         this.ie();
      } else {
         boolean var2x = aHu.bki.act() % 3 != 0;
         if (var2x) {
            if (!this.PI) {
               this.PJ = true;
               this.PK = 0;
               this.PI = true;
            } else if (this.PJ) {
               this.PK--;
               if (this.PK <= 0) {
                  this.PJ = false;
                  aHu.bki.setSprinting(true);
               }
            } else {
               aHu.bki.setSprinting(true);
            }
         } else {
            this.ie();
         }
      }
   };
   @EventLink
   public final dk<Event_fi> PN = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.at) {
         net.minecraft.network.play.server.at var2x = (net.minecraft.network.play.server.at)var1x.ds();
         if (var2x.getSoundName() != null && var2x.getSoundName().contains("random.burp")) {
            this.PH = true;
         }
      }
   };

   public NoSlow_LegitMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }

   @Override
   public void onDisable() {
      this.gz();
      this.ie();
      aHu.aLB.ckS.az(net.minecraft.client.settings.a.a(aHu.aLB.ckS));
   }

   private boolean ib() {
      if (!aHu.bki.isUsingItem()) {
         return false;
      } else {
         ItemStack var1 = aHu.bki.VW();
         if (var1 == null) {
            return false;
         } else {
            Item var2 = var1.bP();
            return aHu.bki.act() > 12 && !(var2 instanceof ai) && this.b(var1, false);
         }
      }
   }

   private boolean ic() {
      if (!aHu.bki.isUsingItem()) {
         return false;
      } else {
         ItemStack var1 = aHu.bki.VW();
         return var1 != null && this.b(var1, true);
      }
   }

   private boolean b(ItemStack var1, boolean var2) {
      Item var3 = var1.bP();
      if (var3 instanceof net.minecraft.item.bg) {
         return this.xk().DQ.xq();
      } else if (var3 instanceof net.minecraft.item.by) {
         return this.xk().DR.xq() && !net.minecraft.item.by.gb(var1.yP());
      } else {
         return var3 instanceof net.minecraft.item.cp ? this.xk().DS.xq() : var2 && var3 instanceof ai && this.xk().DT.xq();
      }
   }

   private void gz() {
      if (bc.cR) {
         bc.dispatch();
         bc.cR = false;
      }

      this.PH = false;
      this.PG = 0;
   }

   private void ie() {
      this.PI = false;
      this.PJ = false;
      this.PK = 0;
   }
}
