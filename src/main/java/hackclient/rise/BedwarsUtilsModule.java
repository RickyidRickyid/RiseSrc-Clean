package hackclient.rise;

import java.util.Collection;
import java.util.HashSet;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.aa;
import net.minecraft.item.y;

@gm(
   aliases = {"module.other.bwutils.name"},
   description = "module.other.bwutils.description",
   category = Category.PLAYER
)
public final class BedwarsUtilsModule extends gj {
   private final Collection<EntityPlayer> Wi = new HashSet<>();
   private final Collection<EntityPlayer> Wj = new HashSet<>();
   private final Collection<EntityPlayer> Wk = new HashSet<>();
   private final Collection<EntityPlayer> Wl = new HashSet<>();
   private final Collection<EntityPlayer> Wm = new HashSet<>();
   private final Collection<EntityPlayer> Wn = new HashSet<>();
   private final Collection<EntityPlayer> Wo = new HashSet<>();
   private final BooleanValue Wp = new BooleanValue("Sword Reveal", this, true);
   private final BooleanValue Wq = new BooleanValue("Include Stone", this, false, () -> !this.Wp.xq());
   private final BooleanValue Wr = new BooleanValue("Armor Reveal", this, true);
   private final BooleanValue Ws = new BooleanValue("Invisible Check", this, true);
   private final BooleanValue Wt = new BooleanValue("Invisibility Status", this, false);
   private boolean Wu = false;
   @EventLink
   private final dk<Event_ek> Wv = var1 -> {
      for (EntityPlayer var3 : aHu.bkd.dGo) {
         if (aHu.bki == null && aHu.bkd == null) {
            this.Wj.clear();
            this.Wi.clear();
            this.Wk.clear();
            this.Wl.clear();
            this.Wn.clear();
            this.Wm.clear();
            this.Wo.clear();
         } else {
            if (var3.VW() != null) {
               Item var4 = var3.VW().bP();
               if (this.Wp.xq() && var4 instanceof net.minecraft.item.cp) {
                  String var5 = ((net.minecraft.item.cp)var4).afj().toLowerCase();
                  if (var5.contains("iron") && !this.Wi.contains(var3)) {
                     this.Wi.add(var3);
                     ChatUtil.b(
                        "Player " + net.minecraft.util.an.dzn + var3.yH() + net.minecraft.util.an.dzq + " has an " + net.minecraft.util.an.dzm + "Iron Sword"
                     );
                  }

                  if (var5.contains("emerald") && !this.Wj.contains(var3)) {
                     this.Wj.add(var3);
                     ChatUtil.b(
                        "Player " + net.minecraft.util.an.dzn + var3.yH() + net.minecraft.util.an.dzq + " has a " + net.minecraft.util.an.dzm + "Diamond Sword"
                     );
                  }

                  if (var5.contains("stone") && !this.Wk.contains(var3)) {
                     this.Wk.add(var3);
                     if (this.Wq.xq()) {
                        ChatUtil.b(
                           "Player "
                              + net.minecraft.util.an.dzn
                              + var3.yH()
                              + net.minecraft.util.an.dzq
                              + " has a "
                              + net.minecraft.util.an.dzm
                              + "Stone Sword"
                        );
                     }
                  }

                  if (var5.contains("wood")) {
                     this.Wk.remove(var3);
                     this.Wi.remove(var3);
                     this.Wj.remove(var3);
                  }
               }
            }

            if (this.Wr.xq()) {
               ItemStack var6 = var3.eH(1);
               if (var6 != null && var6.bP() instanceof y) {
                  if (((y)var6.bP()).aez().equals(aa.cZc) && !this.Wm.contains(var3)) {
                     this.Wm.add(var3);
                     ChatUtil.b(
                        "Player " + net.minecraft.util.an.dzn + var3.yH() + net.minecraft.util.an.dzq + " has " + net.minecraft.util.an.dzo + "Chain Armor"
                     );
                  }

                  if (((y)var6.bP()).aez().equals(aa.cZd) && !this.Wn.contains(var3)) {
                     this.Wn.add(var3);
                     ChatUtil.b(
                        "Player " + net.minecraft.util.an.dzn + var3.yH() + net.minecraft.util.an.dzq + " has " + net.minecraft.util.an.dzo + "Iron Armor"
                     );
                  }

                  if (((y)var6.bP()).aez().equals(aa.cZf) && !this.Wl.contains(var3)) {
                     this.Wl.add(var3);
                     ChatUtil.b(
                        "Player " + net.minecraft.util.an.dzn + var3.yH() + net.minecraft.util.an.dzq + " has " + net.minecraft.util.an.dzo + "Diamond Armor"
                     );
                  }

                  if (((y)var6.bP()).aez().equals(aa.cZb)) {
                     this.Wl.remove(var3);
                     this.Wn.remove(var3);
                     this.Wm.remove(var3);
                  }
               }
            }

            if (this.Ws.xq()) {
               if (var3.b(net.minecraft.potion.a.djZ) != null) {
                  if (!this.Wo.contains(var3)) {
                     this.Wo.add(var3);
                     ChatUtil.b(
                        "Player " + net.minecraft.util.an.dzn + var3.yH() + net.minecraft.util.an.dzq + " is now " + net.minecraft.util.an.dzh + "Invisible"
                     );
                  }
               } else if (this.Wo.contains(var3)) {
                  this.Wo.remove(var3);
                  ChatUtil.b("Player " + net.minecraft.util.an.dzn + var3.yH() + net.minecraft.util.an.dzq + " is now " + net.minecraft.util.an.dzh + "Visible");
               }
            }

            if (this.Wt.xq()) {
               if (aHu.bki.b(net.minecraft.potion.a.djZ) != null) {
                  this.Wu = true;
                  if (aHu.bki.aUE % 200 == 0) {
                     ChatUtil.b(
                        "Your Invisibility"
                           + net.minecraft.util.an.dzn
                           + " expires "
                           + net.minecraft.util.an.dzx
                           + "in "
                           + net.minecraft.util.an.dzn
                           + aHu.bki.b(net.minecraft.potion.a.djZ).getDuration() / 20
                           + net.minecraft.util.an.dzx
                           + " second(s)"
                     );
                  }
               }
            } else if (this.Wu) {
               ChatUtil.b("Invisibility" + net.minecraft.util.an.dzn + " Expired");
               this.Wu = false;
            }
         }
      }
   };
   @EventLink
   private final dk<fh> Ww = var1 -> {
      this.Wj.clear();
      this.Wi.clear();
      this.Wk.clear();
      this.Wm.clear();
      this.Wn.clear();
      this.Wl.clear();
      this.Wo.clear();
   };
}
