package rise.local.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleConsumer;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public final class Motion {
   private static final List<Motion.Animation> active = new ArrayList<>();
   private static final Timer clock = new Timer(16, var0 -> tick());
   private static boolean enabled = !"false".equalsIgnoreCase(System.getProperty("rise.ui.motion"));

   private Motion() {
   }

   private static void add(Motion.Animation var0) {
      if (!active.contains(var0)) {
         active.add(var0);
      }

      if (!clock.isRunning()) {
         clock.start();
      }
   }

   private static void remove(Motion.Animation var0) {
      active.remove(var0);
      if (active.isEmpty()) {
         clock.stop();
      }
   }

   private static void tick() {
      long var0 = System.nanoTime();

      for (Motion.Animation var3 : List.copyOf(active)) {
         if (active.contains(var3) && !var3.tick(var0)) {
            remove(var3);
         }
      }

      if (active.isEmpty()) {
         clock.stop();
      }
   }

   public static boolean enabled() {
      return enabled;
   }

   public static int activeCount() {
      return active.size();
   }

   public static void setEnabled(boolean var0) {
      enabled = var0;
      if (!var0) {
         for (Motion.Animation var2 : List.copyOf(active)) {
            if (var2 instanceof Motion.Tween var3) {
               var3.finish();
            } else if (var2 instanceof Motion.Pulse var4) {
               var4.stop();
            }
         }
      }
   }

   public static double ease(double var0) {
      double var2 = 1.0 - Math.max(0.0, Math.min(1.0, var0));
      return 1.0 - var2 * var2 * var2;
   }

   static {
      clock.setCoalesce(true);
   }

   private interface Animation {
      boolean tick(long var1);
   }

   public static final class Pulse implements Motion.Animation {
      private final Runnable changed;
      private boolean running;

      public Pulse(Runnable var1) {
         this.changed = var1;
      }

      public void start() {
         if (!this.running && Motion.enabled) {
            this.running = true;
            Motion.add(this);
         }
      }

      public void stop() {
         this.running = false;
         Motion.remove(this);
      }

      @Override
      public boolean tick(long var1) {
         if (this.running) {
            this.changed.run();
         }

         return this.running;
      }
   }

   public static final class Tween implements Motion.Animation {
      private double start;
      private double target;
      private double value;
      private long started;
      private long duration;
      private final DoubleConsumer changed;
      private Runnable finished;

      public Tween(double var1, DoubleConsumer var3) {
         this.start = this.target = this.value = var1;
         this.changed = var3;
      }

      private double sample(long var1) {
         return this.duration == 0L
            ? this.target
            : this.start + (this.target - this.start) * Motion.ease((double)(var1 - this.started) / (double)this.duration);
      }

      public double value() {
         return Motion.active.contains(this) ? this.sample(System.nanoTime()) : this.value;
      }

      public void to(double var1, int var3) {
         this.to(var1, var3, 0, null);
      }

      public void to(double var1, int var3, int var4, Runnable var5) {
         if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(() -> this.to(var1, var3, var4, var5));
         } else if (!Motion.active.contains(this) || !(Math.abs(var1 - this.target) < 1.0E-5) || var5 != null) {
            long var6 = System.nanoTime();
            this.start = this.value = this.value();
            this.target = var1;
            this.started = var6 + (long)var4 * 1000000L;
            this.duration = (long)Math.max(0, var3) * 1000000L;
            this.finished = var5;
            if (Motion.enabled && this.duration != 0L && !(Math.abs(this.start - this.target) < 1.0E-5)) {
               Motion.add(this);
               this.changed.accept(this.value);
            } else {
               this.finish();
            }
         }
      }

      public void snap(double var1) {
         Motion.remove(this);
         this.start = this.target = this.value = var1;
         this.duration = 0L;
         this.finished = null;
         this.changed.accept(this.value);
      }

      public void finish() {
         Motion.remove(this);
         this.value = this.start = this.target;
         this.duration = 0L;
         this.changed.accept(this.value);
         Runnable var1 = this.finished;
         this.finished = null;
         if (var1 != null) {
            var1.run();
         }
      }

      @Override
      public boolean tick(long var1) {
         this.value = this.sample(var1);
         this.changed.accept(this.value);
         if (var1 >= this.started + this.duration) {
            this.finish();
            return false;
         } else {
            return true;
         }
      }
   }
}
