package hackclient.rise;

import net.minecraft.entity.player.EntityPlayer;

@gm(
   aliases = {"module.exploit.blocktracker.name"},
   description = "module.exploit.blocktracker.description",
   category = Category.EXPLOIT
)
public class BlockTrackerModule extends gj {
   private final StringValue wg = new StringValue("Name", this, "");
   private boolean nS;
   private boolean wh;
   private int oa;
   @EventLink
   public final dk<Event_ff> wi = var1 -> {
      String var2 = this.wg.xq().isEmpty() ? aHu.BX().bX() : this.wg.xq();
      EntityPlayer var3 = null;

      for (EntityPlayer var5 : aHu.bkd.dGo) {
         if (var5 != aHu.bki && var5.yH().contains(var2)) {
            var3 = var5;
            break;
         }
      }

      if (var3 == null) {
         this.nS = false;
         this.wh = false;
         this.oa = 0;
      } else {
         boolean var6 = var3.acw();
         if (this.wh && var6 != this.nS) {
            if (var6) {
               ChatUtil.b(var3.yH() + " §astarted§r blocking");
            } else {
               ChatUtil.b(var3.yH() + " §cstopped§r blocking after §e" + this.oa + "§r tick" + (this.oa == 1 ? "" : "s"));
            }
         }

         if (var6) {
            this.oa = this.nS ? this.oa + 1 : 1;
         } else {
            this.oa = 0;
         }

         this.nS = var6;
         this.wh = true;
      }
   };

   @Override
   public void onEnable() {
      this.nS = false;
      this.wh = false;
      this.oa = 0;
   }
}
