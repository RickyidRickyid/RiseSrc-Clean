package hackclient.rise;

import java.util.ArrayDeque;
import java.util.Deque;

@gm(
   aliases = {"module.player.watchdogblink.name"},
   description = "module.player.watchdogblink.description",
   category = Category.PLAYER
)
public class WatchdogBlinkModule extends gj {
   public NumberValue aku = new NumberValue("Interval", this, 4, 1, 20, 1);
   public NumberValue akv = new NumberValue("Disable Ticks", this, 15, 1, 40, 1);
   private final Deque<Integer> akw = new ArrayDeque<>();
   private int akx;
   private int qJ;
   private boolean aky;
   private boolean akz;
   @EventLink
   public final dk<ej> akA = var0 -> bm.blink();
   @EventLink
   public final dk<Event_eh> akB = var1 -> {
      int var2 = bm.bg();
      int var3 = var2 - this.akx;
      if (var3 > 0) {
         this.akw.add(var3);
      }

      if (this.aky) {
         this.N(this.akv.xq().intValue());
         if (this.akw.isEmpty() && !bm.bh()) {
            this.akz = true;
            super.setEnabled(false);
            this.akz = false;
            return;
         }
      } else {
         this.qJ++;
         if (this.qJ >= this.aku.xq().intValue()) {
            this.qJ = 0;
            this.N(1);
         }
      }

      this.akx = bm.bg();
   };
   @EventLink
   public final dk<fh> akC = var1 -> {
      this.akw.clear();
      this.qJ = 0;
      this.aky = false;
      this.akx = bm.bg();
   };

   @Override
   public void setEnabled(boolean var1) {
      if (!var1 && this.isEnabled() && !this.akz) {
         if (this.aky) {
            return;
         }

         if (!this.akw.isEmpty() || bm.bh()) {
            this.aky = true;
            this.qJ = 0;
            return;
         }
      }

      super.setEnabled(var1);
   }

   @Override
   public void onEnable() {
      this.aky = false;
      this.akz = false;
      this.akw.clear();
      this.akx = bm.bg();
      this.qJ = 0;
   }

   @Override
   public void onDisable() {
      this.aky = false;
      this.akz = false;
      this.akw.clear();
      this.qJ = 0;
      bm.dispatch();
   }

   private void N(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         Integer var3 = this.akw.poll();
         if (var3 == null) {
            break;
         }

         if (var3 > 0) {
            this.d(var3);
         }
      }
   }

   private void d(int var1) {
      bm.d(var1);
   }
}
