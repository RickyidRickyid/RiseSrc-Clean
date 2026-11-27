package net.minecraft.scoreboard;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.bt;

public class f extends e {
   public f(String var1) {
      super(var1);
   }

   @Override
   public int H(List<EntityPlayer> var1) {
      float var2 = 0.0F;

      for (EntityPlayer var4 : var1) {
         var2 += var4.getHealth() + var4.WU();
      }

      if (var1.size() > 0) {
         var2 /= (float)var1.size();
      }

      return bt.bM(var2);
   }

   @Override
   public boolean akT() {
      return true;
   }

   @Override
   public c akU() {
      return c.dmP;
   }
}
