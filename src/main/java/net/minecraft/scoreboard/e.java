package net.minecraft.scoreboard;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

public class e implements b {
   private final String dna;

   public e(String var1) {
      this.dna = var1;
      b.dmF.put(var1, this);
   }

   @Override
   public String getName() {
      return this.dna;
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
