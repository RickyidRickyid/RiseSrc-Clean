package hackclient.rise;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

@gm(
   aliases = {"module.other.murdermystery.name"},
   description = "module.other.murdermystery.description",
   category = Category.PLAYER
)
public final class MurderMysteryModule extends gj {
   private final BooleanValue XE = new BooleanValue("Newest Method", this, true);
   private final BooleanValue XF = new BooleanValue("Call Out", this, false);
   private EntityPlayer XG;
   private final Set<Integer> XH = new HashSet<>();
   @EventLink
   public final dk<Event_fi> XI = var1 -> {
      if (var1.ds() instanceof net.minecraft.network.play.server.e var2
         && var2.getEquipmentSlot() == 0
         && var2.bO() != null
         && this.i(var2.bO())
         && !this.XH.contains(var2.getEntityID())) {
         Entity var4 = aHu.bkd.cn(var2.getEntityID());
         if (var4 instanceof EntityPlayer) {
            ChatUtil.b(var4.yH() + " is The Murderer.");
            this.XH.add(var2.getEntityID());
            this.XG = (EntityPlayer)var4;
            if (this.XF.xq()) {
               aHu.bki.sendChatMessage(var4.yH() + " is The Murderer.");
            }
         }
      }
   };
   @EventLink
   public final dk<ej> XJ = var1 -> {
      if (aHu.bki.aUE % 2 != 0 && this.XG == null && !this.XE.xq()) {
         for (EntityPlayer var3 : aHu.bkd.dGo) {
            if (var3.VW() != null && var3.VW().getDisplayName().contains("Knife")) {
               ChatUtil.b(aiv.g(var3) + " is The Murderer.");
               this.XG = var3;
            }
         }
      }
   };
   @EventLink
   public final dk<fh> XK = var1 -> this.XG = null;

   private boolean i(ItemStack var1) {
      return var1.aeV() && var1.aeW().C("ExtraAttributes", 10) ? var1.aeW().eQ("ExtraAttributes").C("MELEE", 1) : false;
   }
}
