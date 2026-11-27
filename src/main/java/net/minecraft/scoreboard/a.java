package net.minecraft.scoreboard;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.an;

public class a implements b {
   private final String dmE;

   public a(String var1, an var2) {
      this.dmE = var1 + var2.atk();
      b.dmF.put(this.dmE, this);
   }

   @Override
   public String getName() {
      return this.dmE;
   }

   @Override
   public int H(List<EntityPlayer> var1) {
      return 0;
   }

   @Override
   public boolean akT() {
      return false;
   }

   @Override
   public c akU() {
      return c.dmO;
   }
}
