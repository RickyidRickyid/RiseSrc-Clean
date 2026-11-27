package hackclient.rise;

import net.minecraft.init.Items;

public class LongJump_FireBallMode extends aks<LongJumpModule> {
   public BooleanModeValue lK = new BooleanModeValue("Mode", this).add(new SubMode("Custom")).add(new SubMode("Hypixel")).cr("Hypixel");
   private final NumberValue Nr = new NumberValue("Height", this, 1, 0.42, 9, 0.1, () -> !this.lK.xq().getName().equals("Custom"));
   private final NumberValue Ns = new NumberValue("Speed", this, 1, 0.1, 3, 0.1, () -> !this.lK.xq().getName().equals("Custom"));
   private int hQ;
   private double xw = 0.0;
   private float Nt;
   @EventLink
   public final dk<Event_ek> Nu = var1x -> {
      label49: {
         String var2x = this.lK.xq().getName();
         byte var3 = -1;
         switch (var2x.hashCode()) {
            case -1248403467:
               if (!var2x.equals("Hypixel")) {
                  break label49;
               }

               boolean var5 = false;
               break;
            case 2029746065:
               if (!var2x.equals("Custom")) {
                  break label49;
               }

               var3 = 1;
            default:
               switch (var3) {
                  case 0:
                     break;
                  case 1:
                     if (aHu.bki.ae <= 1) {
                        aHu.bki.ug = this.Nr.xq().doubleValue();
                        ait.strafe(this.Ns.xq().doubleValue());
                     }
                  default:
                     break label49;
               }
         }

         if (aHu.bki.cxN == 10) {
            this.Nt = aHu.bki.pn;
            aHu.bki.ug = 1.5;
            this.xw = 1.4;
         }

         if (aHu.bki.cxN == 9) {
            this.xw = 2.0 - Math.random() / 100.0;
         }

         if (aHu.bki.ae <= 11) {
            ait.a(this.xw, this.Nt);
            this.xw = this.xw - (this.xw / 249.9 + Math.random() / 100.0);
         }
      }

      int var4 = aiy.e(Items.cVf);
      if (aHu.bki.cuV == 1) {
         ait.stop();
      }

      if (var4 != -1) {
         this.hQ++;
         bu var10000 = this.d(bu.class);
         bu.setSlot(var4);
         if (this.hQ == 2) {
            bu var10002 = this.d(bu.class);
            ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
         }

         bs.a(new Vector2f(aHu.bki.pn, 90.0F), 10.0, cb.gG);
      }
   };

   public LongJump_FireBallMode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.hQ = 0;
      if (this.lK.xq().getName().equals("Hypixel")) {
         ChatUtil.b("Don't enable on bridges, the ac falses, also make sure you take the velocity when on the ground.");
      }
   }
}
