package net.minecraft.client.gui.spectator.categories;

import com.google.common.base.Objects;
import java.util.List;
import net.minecraft.client.gui.spectator.f;

public class a {
   private final net.minecraft.client.gui.spectator.d bAZ;
   private final List<net.minecraft.client.gui.spectator.b> bBa;
   private final int bBb;

   public a(net.minecraft.client.gui.spectator.d var1, List<net.minecraft.client.gui.spectator.b> var2, int var3) {
      this.bAZ = var1;
      this.bBa = var2;
      this.bBb = var3;
   }

   public net.minecraft.client.gui.spectator.b ck(int var1) {
      return var1 >= 0 && var1 < this.bBa.size() ? (net.minecraft.client.gui.spectator.b)Objects.firstNonNull(this.bBa.get(var1), f.bAR) : f.bAR;
   }

   public int HJ() {
      return this.bBb;
   }
}
