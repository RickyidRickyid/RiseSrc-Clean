package hackclient.rise;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

public class Mimic_ClickerMode extends aks<MimicModule> {
   private long se;
   private HashMap<String, net.minecraft.util.cw<ArrayList<Integer>, Integer>> sf = new HashMap<>();
   @EventLink(
      cH = 0
   )
   public final dk<Event_fi> sg = var1x -> {
      if (var1x.ds() instanceof net.minecraft.network.play.server.m var3) {
         int var4 = var3.getEntityID();
         if (var4 == aHu.bki.getEntityId()) {
            return;
         }

         String var5 = aHu.bkd.cn(var4).yH();
         int var6 = aHu.bki.aUE;
         if (!this.sf.containsKey(var5)) {
            this.sf.put(var5, new net.minecraft.util.cw<>(new ArrayList<>(), var6));
         }

         net.minecraft.util.cw var7 = this.sf.get(var5);
         ChatUtil.b("Recorded " + (var6 - (Integer)var7.wV()) + " von " + var5);
         ((ArrayList)var7.wU()).add(var6 - (Integer)var7.wV());
         var7.k(var6);
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_ek> sh = var1x -> {
      if (aHu.aLB.ckU.RQ()) {
         if (aHu.aLB.ckP.RQ()) {
            this.sf = new HashMap<>();
         }

         if (System.currentTimeMillis() > this.se) {
            long var2x = 0L;

            while (var2x == 0L || var2x >= 450L) {
               if (var2x != 0L) {
                  ChatUtil.b("Running again prev " + var2x);
               }

               Optional var4 = this.sf.keySet().stream().findFirst();
               if (!var4.isPresent()) {
                  ChatUtil.b("Empty");
                  return;
               }

               net.minecraft.util.cw var5 = this.sf.get(var4.get());
               if (((ArrayList)var5.wU()).isEmpty()) {
                  this.sf.remove(var4.get());
                  return;
               }

               var2x = (long)((Integer)((ArrayList)var5.wU()).get(0) * 50);
               ((ArrayList)var5.wU()).remove(0);
               ChatUtil.b("Running " + (String)var4.get() + " " + var2x);
            }

            this.se = System.currentTimeMillis() + var2x / 2L;
            aHu.Bz();
            aHu.bkt = 1;
         }
      }
   };

   public Mimic_ClickerMode(String var1, MimicModule var2) {
      super(var1, var2);
   }
}
