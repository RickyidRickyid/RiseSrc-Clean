package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;

public class n implements Runnable {
   private static final n dXe = new n();
   private final List<e> dXf = Collections.synchronizedList(Lists.newArrayList());
   private volatile long dXg;
   private volatile long dXh;
   private volatile boolean dXi;

   private n() {
      Thread var1 = new Thread(this, "File IO Thread");
      var1.setPriority(1);
      var1.start();
   }

   public static n aAu() {
      return dXe;
   }

   @Override
   public void run() {
      while (true) {
         this.aAv();
      }
   }

   private void aAv() {
      for (int var1 = 0; var1 < this.dXf.size(); var1++) {
         e var2 = this.dXf.get(var1);
         boolean var3 = var2.ayD();
         if (!var3) {
            this.dXf.remove(var1--);
            this.dXh++;
         }

         try {
            Thread.sleep(this.dXi ? 0L : 10L);
         } catch (InterruptedException var6) {
            var6.printStackTrace();
         }
      }

      if (this.dXf.isEmpty()) {
         try {
            Thread.sleep(25L);
         } catch (InterruptedException var5) {
            var5.printStackTrace();
         }
      }
   }

   public void a(e var1) {
      if (!this.dXf.contains(var1)) {
         this.dXg++;
         this.dXf.add(var1);
      }
   }

   public void aAw() {
      this.dXi = true;

      while (this.dXg != this.dXh) {
         Thread.sleep(10L);
      }

      this.dXi = false;
   }
}
