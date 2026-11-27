package net.minecraft.entity.ai;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ax {
   private static final Logger cCZ = LogManager.getLogger();
   private final List<ay> cDa = Lists.newArrayList();
   private final List<ay> cDb = Lists.newArrayList();
   private final net.minecraft.profiler.d cDc;
   private int cDd;
   private final int cDe = 3;

   public ax(net.minecraft.profiler.d var1) {
      this.cDc = var1;
   }

   public void a(int var1, e var2) {
      this.cDa.add(new ay(this, var1, var2));
   }

   public void a(e var1) {
      Iterator var2 = this.cDa.iterator();

      while (var2.hasNext()) {
         ay var3 = (ay)var2.next();
         e var4 = var3.cDf;
         if (var4 == var1) {
            if (this.cDb.contains(var3)) {
               var4.Xq();
               this.cDb.remove(var3);
            }

            var2.remove();
         }
      }
   }

   public void XI() {
      this.cDc.fb("goalSetup");
      if (this.cDd++ % 3 == 0) {
         for (ay var2 : this.cDa) {
            boolean var3 = this.cDb.contains(var2);
            if (var3) {
               if (this.b(var2) && this.a(var2)) {
                  continue;
               }

               var2.cDf.Xq();
               this.cDb.remove(var2);
            }

            if (this.b(var2) && var2.cDf.Xo()) {
               var2.cDf.Xs();
               this.cDb.add(var2);
            }
         }
      } else {
         Iterator var4 = this.cDb.iterator();

         while (var4.hasNext()) {
            ay var6 = (ay)var4.next();
            if (!this.a(var6)) {
               var6.cDf.Xq();
               var4.remove();
            }
         }
      }

      this.cDc.akh();
      this.cDc.fb("goalTick");

      for (ay var7 : this.cDb) {
         var7.cDf.Xr();
      }

      this.cDc.akh();
   }

   private boolean a(ay var1) {
      return var1.cDf.Xp();
   }

   private boolean b(ay var1) {
      for (ay var3 : this.cDa) {
         if (var3 != var1) {
            if (var1.hH >= var3.hH) {
               if (!this.a(var1, var3) && this.cDb.contains(var3)) {
                  return false;
               }
            } else if (!var3.cDf.Xt() && this.cDb.contains(var3)) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean a(ay var1, ay var2) {
      return (var1.cDf.Xu() & var2.cDf.Xu()) == 0;
   }
}
