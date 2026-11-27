package hackclient.rise;

import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class NoFall_GrimServer19Mode extends aks<NoFallModule> {
   private boolean alK;
   public static boolean dj = false;
   public static boolean tv;
   private int tT;
   private final ArrayList<Packet<?>> alL = new ArrayList<>();
   private float ud;
   private double vD;
   private double vE;
   private final BooleanValue alM = new BooleanValue("Newest Grim, may flag the anticheat", this, false);
   private boolean gD;
   @EventLink(
      cH = 2
   )
   public final dk<Event_fi> alN = var1x -> {
      if (!tv && aHu.bki.aUE >= 10 && !aHu.bki.cvm) {
         Packet var10000 = var1x.ds();
         Objects.requireNonNull(var10000);
         Object var2x = var10000;
         switch (var2x) {
            case t var4:
               if (var4.getEntityID() == aHu.bki.getEntityId() && !var1x.isCancelled()) {
                  if (var4.getEntityID() == aHu.bki.getEntityId() && var4.dgi > 0 || aHu.bki.ae <= 14 || aHu.bki.cuV <= 1) {
                     this.gD = true;
                  }

                  if (!aHu.bki.aO && this.alK) {
                     dj = true;
                  }
               }
               break;
            case net.minecraft.network.play.server.bc var5:
               if (dj) {
               }
               break;
            case net.minecraft.network.play.server.a var6:
               if (dj) {
               }
               break;
         
            default:
               break;
         }
      }
   };
   @EventLink
   public final dk<ej> alO = var1x -> {
      if (!aHu.bki.cvm) {
         float var2x = bd.cY;
         if (aHu.bki.ug > 0.1) {
            this.alK = false;
         }

         if (var2x > 3.0F) {
            this.alK = true;
         }

         if (this.alK && aHu.bki.aO) {
            if (!this.alM.xq()) {
               var1x.setCancelled(true);
            } else {
               ahu.m(new net.minecraft.network.play.client.f(aHu.bki.gW, aHu.bki.gX + 0.01, aHu.bki.gY, true));
            }

            var1x.setCancelled(true);
            ahu.m(new net.minecraft.network.play.client.e(true));
            aHu.aLB.ckO.az(false);
            var2x = 0.0F;
         }

         if (this.alK) {
            aHu.aLB.ckO.az(false);
         }

         if (aiv.wc() > 5.0 && aHu.bki.tT == 9 && aHu.bki.abP > 200 && this.alM.xq()) {
            aHu.bki.ug = ait.predictedMotion(aHu.bki.ug, 10);
         }

         bd.cY = var2x;
      }
   };
   @EventLink(
      cH = 2
   )
   public final dk<Event_ek> alP = var1x -> {
      if (dj && aHu.bki.aO) {
         tv = true;
         dj = false;
         this.alL.forEach(ahu::q);
         this.alL.clear();
         tv = false;
      }
   };
   @EventLink
   public final dk<Event_ea> alQ = var1x -> {
      if (!aHu.bki.cvm) {
         if (this.gD && this.alK) {
            var1x.setJump(true);
            this.gD = false;
         } else if (this.alK) {
         }
      }
   };

   public NoFall_GrimServer19Mode(String var1, NoFallModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.alK = false;
   }
}
