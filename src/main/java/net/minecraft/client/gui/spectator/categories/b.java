package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import com.google.common.collect.Ordering;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.cp;
import net.minecraft.client.gui.spectator.f;
import net.minecraft.client.network.o;
import net.minecraft.util.ba;
import net.minecraft.util.s;
import net.minecraft.world.ao;

public class b implements net.minecraft.client.gui.spectator.b, net.minecraft.client.gui.spectator.d {
   private static final Ordering<o> bBc = Ordering.from(new c());
   private final List<net.minecraft.client.gui.spectator.b> bBd = Lists.newArrayList();

   public b() {
      this(bBc.sortedCopy(net.minecraft.client.d.BL().BG().IP()));
   }

   public b(Collection<o> var1) {
      for (o var3 : bBc.sortedCopy(var1)) {
         if (var3.IR() != ao.dHQ) {
            this.bBd.add(new net.minecraft.client.gui.spectator.e(var3.IQ()));
         }
      }
   }

   @Override
   public List<net.minecraft.client.gui.spectator.b> Hz() {
      return this.bBd;
   }

   @Override
   public ba HA() {
      return new s("Select a player to teleport to");
   }

   @Override
   public void b(f var1) {
      var1.a(this);
   }

   @Override
   public ba HB() {
      return new s("Teleport to player");
   }

   @Override
   public void a(float var1, int var2) {
      net.minecraft.client.d.BL().Cc().a(cp.bwG);
      Gui.drawModalRectWithCustomSizedTexture(0.0F, 0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 256.0F, 256.0F);
   }

   @Override
   public boolean HC() {
      return !this.bBd.isEmpty();
   }
}
