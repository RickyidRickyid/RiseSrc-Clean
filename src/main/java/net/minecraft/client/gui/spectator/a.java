package net.minecraft.client.gui.spectator;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.util.ba;
import net.minecraft.util.s;

public class a implements d {
   private final List<b> bAK = Lists.newArrayList();

   public a() {
      this.bAK.add(new net.minecraft.client.gui.spectator.categories.b());
      this.bAK.add(new net.minecraft.client.gui.spectator.categories.d());
   }

   @Override
   public List<b> Hz() {
      return this.bAK;
   }

   @Override
   public ba HA() {
      return new s("Press a key to select a command, and again to use it.");
   }
}
