package net.minecraft.client.gui;

import net.minecraft.client.resources.I18n;

public class ci extends f {
   @Override
   public void initGui() {
      super.initGui();
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height - 40, I18n.b("multiplayer.stopSleeping")));
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         this.GD();
      } else if (var2 != 28 && var2 != 156) {
         super.keyTyped(var1, var2);
      } else {
         String var3 = this.bov.getText().trim();
         if (!var3.isEmpty()) {
            aHu.bki.sendChatMessage(var3);
         }

         this.bov.bX("");
         aHu.bky.Fk().FG();
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) {
      if (var1.id == 1) {
         this.GD();
      } else {
         super.actionPerformed(var1);
      }
   }

   private void GD() {
      net.minecraft.client.network.h var1 = aHu.bki.bnB;
      var1.u(new net.minecraft.network.play.client.n(aHu.bki, net.minecraft.network.play.client.o.deH));
   }
}
