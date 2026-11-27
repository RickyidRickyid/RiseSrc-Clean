package net.minecraft.profiler;

import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.TimerTask;
import net.minecraft.util.ay;

class c extends TimerTask {
   c(b var1) {
      this.dlg = var1;
   }

   @Override
   public void run() {
      if (this.dlg.dlb.BP()) {
         HashMap var1;
         synchronized (this.dlg.dld) {
            var1 = Maps.newHashMap(this.dlg.dkY);
            if (this.dlg.dlf == 0) {
               var1.putAll(this.dlg.dkX);
            }

            var1.put("snooper_count", this.dlg.dlf++);
            var1.put("snooper_token", this.dlg.dkZ);
         }

         ay.a(this.dlg.dla, var1, true);
      }
   }
}
