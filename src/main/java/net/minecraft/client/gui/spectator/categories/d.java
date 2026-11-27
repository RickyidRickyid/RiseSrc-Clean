package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.cp;
import net.minecraft.client.gui.spectator.f;
import net.minecraft.scoreboard.h;
import net.minecraft.util.ba;
import net.minecraft.util.s;

public class d implements net.minecraft.client.gui.spectator.b, net.minecraft.client.gui.spectator.d {
   private final List<net.minecraft.client.gui.spectator.b> bBe = Lists.newArrayList();

   public d() {
      net.minecraft.client.d var1 = net.minecraft.client.d.BL();

      for (h var3 : var1.bkd.Tp().alq()) {
         this.bBe.add(new e(this, var3));
      }
   }

   @Override
   public List<net.minecraft.client.gui.spectator.b> Hz() {
      return this.bBe;
   }

   @Override
   public ba HA() {
      return new s("Select a team to teleport to");
   }

   @Override
   public void b(f var1) {
      var1.a(this);
   }

   @Override
   public ba HB() {
      return new s("Teleport to team member");
   }

   @Override
   public void a(float var1, int var2) {
      net.minecraft.client.d.BL().Cc().a(cp.bwG);
      Gui.drawModalRectWithCustomSizedTexture(0.0F, 0.0F, 16.0F, 0.0F, 16.0F, 16.0F, 256.0F, 256.0F);
   }

   @Override
   public boolean HC() {
      for (net.minecraft.client.gui.spectator.b var2 : this.bBe) {
         if (var2.HC()) {
            return true;
         }
      }

      return false;
   }
}
