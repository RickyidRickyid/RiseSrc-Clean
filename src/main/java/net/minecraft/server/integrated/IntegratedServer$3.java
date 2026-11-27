package net.minecraft.server.integrated;

import com.google.common.collect.Lists;
import net.minecraft.entity.player.e;

class IntegratedServer$3 implements Runnable {
   IntegratedServer$3(IntegratedServer var1) {
      this.doU = var1;
   }

   @Override
   public void run() {
      for (e var2 : Lists.newArrayList(this.doU.amq().ann())) {
         this.doU.amq().s(var2);
      }
   }
}
