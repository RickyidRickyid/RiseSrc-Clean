package hackclient.rise;

import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.item.ai;
import net.minecraft.item.y;

@gm(
   aliases = {"module.player.stealer.name", "Stealer"},
   description = "module.player.stealer.description",
   category = Category.PLAYER
)
public class ChestStealerModule extends gj {
   private final BoundsNumberValue akh = new BoundsNumberValue("Delay", this, 100, 150, 0, 500, 50);
   private final BoundsNumberValue aki = new BoundsNumberValue("First Item Delay", this, 0, 0, 0, 500, 50);
   private final BooleanValue akj = new BooleanValue("Ignore Trash", this, true);
   private final BooleanValue akk = new BooleanValue("Respect Manager Rules", this, true);
   private final BooleanValue akl = new BooleanValue("Gui Detection", this, true);
   private final rip.vantage.commons.util.time.a akm = new rip.vantage.commons.util.time.a();
   private long agv;
   private int akn;
   private int ako;
   private int akp;
   private boolean fY;
   private boolean akq;
   @EventLink
   public final dk<ej> akr = var1 -> {
      if (aHu.bkp instanceof net.minecraft.client.gui.inventory.h) {
         this.akp++;
         this.fY = false;
         net.minecraft.inventory.h var2 = (net.minecraft.inventory.h)aHu.bki.cLq;
         if (this.akp == 1 && !this.akq) {
            int var3 = this.aki.xq().intValue();
            int var4 = this.aki.xC().intValue();
            if (var3 > 0 || var4 > 0) {
               this.agv = Math.round(ahr.l((double)var3, (double)var4));
               this.akm.aX();
               this.akq = true;
               return;
            }

            this.akq = true;
         }

         if (this.akl.xq() && be.aY() || !this.akm.T(this.agv)) {
            return;
         }

         this.ako++;

         for (int var5 = 0; var5 < var2.cWa.size(); var5++) {
            ItemStack var6 = var2.adR().fi(var5);
            if (var6 != null && this.ako > 1 && (!this.akj.xq() || ais.v(var6)) && (!this.akk.xq() || !this.s(var6))) {
               this.agv = Math.round(ahr.l((double)this.akh.xq().intValue(), (double)this.akh.xC().intValue()));
               aHu.bjS.a(var2.cWb, var5, 0, 1, aHu.bki);
               this.akm.aX();
               this.akn = 0;
               if (this.agv > 0L) {
                  return;
               }
            }
         }

         this.akn++;
         if (this.akn > 1 && (double)this.akp > 2.0 + 2.0 * Math.random()) {
            aHu.bki.Ec();
            this.fY = true;
         }
      } else {
         this.akn = 0;
         this.akp = 0;
         this.ako = 0;
         this.akq = false;
      }
   };

   public boolean le() {
      return this.fY;
   }

   private boolean s(ItemStack var1) {
      if (var1 != null && var1.bP() != null) {
         Item var2 = var1.bP();
         InventoryManagerModule var3 = this.e(InventoryManagerModule.class);
         net.minecraft.inventory.b var4 = aHu.bki.cLp;
         if (var3 != null && bt.a(var1, true) && var3.kv()) {
            return true;
         } else if (!ais.v(var1)) {
            return true;
         } else if (var2 instanceof net.minecraft.item.cp) {
            return !ais.b(var1, var4);
         } else if (var2 instanceof net.minecraft.item.cq) {
            return !ais.b(var1, var4, ais.d((net.minecraft.item.cq)var2));
         } else if (var2 instanceof ai) {
            return !ais.c(var1, var4);
         } else if (var2 instanceof y) {
            return !ais.a(var1, var4, ((y)var2).cYX);
         } else if (var2 instanceof net.minecraft.item.be) {
            return this.a(var0 -> var0 instanceof net.minecraft.item.be) >= 1;
         } else {
            int var5 = var3 != null ? var3.kr() : 128;
            int var6 = var3 != null ? var3.ks() : 1;
            int var7 = var3 != null ? var3.kt() : 16;
            int var8 = var3 != null ? var3.ku() : 16;
            int var9 = var3 != null ? var3.kq() : 512;
            if (var2 == Items.cSA) {
               return this.a(Items.cSA) + var1.dap > var5;
            } else if (var2 == Items.cUO) {
               return this.a(Items.cUO) + var1.dap > var8;
            } else if (var2 == Items.cTQ || var2 == Items.cTR || var2 == Items.cTS || var2 == Items.cUa) {
               int var12 = this.a(Items.cTQ) + this.a(Items.cTR) + this.a(Items.cTS) + this.a(Items.cUa) + var1.dap;
               return var12 > var6;
            } else if (var2 == Items.cTX || var2 == Items.cUj) {
               int var11 = this.a(Items.cTX) + this.a(Items.cUj) + var1.dap;
               return var11 > var7;
            } else if (var2 instanceof af) {
               int var10 = this.a(var0 -> var0 instanceof af) + var1.dap;
               return var10 > var9;
            } else {
               return false;
            }
         }
      } else {
         return true;
      }
   }

   private int a(Item var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= 39; var3++) {
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         if (var4 != null && var4.bP() == var1) {
            var2 += var4.dap;
         }
      }

      return var2;
   }

   private int a(Predicate<Item> var1) {
      int var2 = 0;

      for (int var3 = 0; var3 <= 39; var3++) {
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         if (var4 != null && var1.test(var4.bP())) {
            var2 += var4.dap;
         }
      }

      return var2;
   }

   @Generated
   public int lf() {
      return this.akp;
   }
}
