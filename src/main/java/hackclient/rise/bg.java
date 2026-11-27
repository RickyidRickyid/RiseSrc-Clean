package hackclient.rise;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public final class bg extends am {
   public static boolean dj;
   private static boolean dk;
   private static int dl;
   private static int dm;
   public static bh dn;
   @EventLink(
      cH = 0
   )
   public final dk<ej> kw_do = var1 -> {
      if (dj) {
         int var2 = aiy.e(Items.cSz);
         int var3 = aiy.e(Items.cUl);
         int var4 = aiy.e(Items.cUc);
         int var5 = aiy.e(Items.cTX);
         int var6 = aiy.e(Items.cUj);
         if (var2 != -1 && this.ba()) {
            bu var10 = this.d(bu.class);
            bu.setSlot(var2);
            dn = bh.ds;
         } else if (var3 != -1) {
            bu var10000 = this.d(bu.class);
            bu.setSlot(var3);
            dn = bh.dt;
         } else if (var4 != -1) {
            bu var7 = this.d(bu.class);
            bu.setSlot(var4);
            dn = bh.du;
         } else if (var5 != -1) {
            bu var8 = this.d(bu.class);
            bu.setSlot(var5);
            dn = bh.dv;
         } else if (var6 != -1) {
            bu var9 = this.d(bu.class);
            bu.setSlot(var6);
            dn = bh.dv;
         }

         if (bb.a(true, false, false, false, true)) {
            dm = 0;
         }

         if (!bb.a(true, false, false, false, true)) {
            dm++;
            if (dn != null) {
               label54:
               switch (dn) {
                  case ds:
                     switch (dm) {
                        case 3:
                           bu var14 = this.d(bu.class);
                           ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
                           break label54;
                        case 7:
                           ahu.m(
                              new net.minecraft.network.play.client.i(
                                 net.minecraft.network.play.client.j.deu, net.minecraft.util.b.dxd, net.minecraft.util.ao.dzG
                              )
                           );
                           break label54;
                        case 40:
                           dj = false;
                        default:
                           break label54;
                     }
                  case dt:
                     switch (dm) {
                        case 3:
                           bu var12 = this.d(bu.class);
                           ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
                           break;
                        case 95:
                           dj = false;
                     }

                     if (aHu.bki.cxN == 9) {
                        bu var13 = this.d(bu.class);
                        ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
                     }
                     break;
                  case du:
                     if (dm == 3) {
                        bu var11 = this.d(bu.class);
                        ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
                     }
                     break;
                  case dv:
                     switch (dm) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                           bu var10002 = this.d(bu.class);
                           ahu.m(new net.minecraft.network.play.client.k(bu.bO()));
                           break label54;
                        case 100:
                           dj = false;
                        default:
                           break label54;
                     }
                  default:
                     dj = false;
               }
            } else {
               dj = false;
            }

            if (aHu.bki.cxN == 9) {
               dj = false;
            }

            dk = true;
         }
      }
   };
   @EventLink
   public final dk<Event_ea> dp = var0 -> {
      if (dk && dj) {
         var0.setForward(0.0F);
         var0.setStrafe(0.0F);
      }
   };
   @EventLink
   public final dk<Event_ek> dq = var0 -> {
      if (dj) {
         bs.a(new Vector2f(aHu.bki.pn, -90.0F), ahr.l(8.0, 10.0), cb.gH);
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_fi> dr = var0 -> {
      Packet var1 = var0.ds();
      if (var1 instanceof t var2) {
         if (var2.getEntityID() == aHu.bki.getEntityId()) {
            dj = false;
         }
      } else if (var1 instanceof net.minecraft.network.play.server.ar) {
         dj = false;
      }
   };

   public static void damage(boolean var0) {
      dj = true;
      dk = var0;
      dl = aHu.bki.cLn.cMU;
      dm = 0;
      dn = null;
   }

   public boolean ba() {
      for (int var1 = 0; var1 < aHu.bki.cLn.cMS.length; var1++) {
         ItemStack var2 = aHu.bki.cLn.cMS[var1];
         if (var2 != null && var2.bP().yo().contains("arrow")) {
            return true;
         }
      }

      return false;
   }
}
