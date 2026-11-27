package net.minecraft.world.pathfinder;

import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.h;
import net.minecraft.util.bj;
import net.minecraft.util.bt;
import net.minecraft.world.l;

public abstract class a {
   protected l dWm;
   protected bj<h> dWn = new bj<>();
   protected int dWo;
   protected int dWp;
   protected int dWq;

   public void a(l var1, Entity var2) {
      this.dWm = var1;
      this.dWn.DK();
      this.dWo = bt.bL(var2.width + 1.0F);
      this.dWp = bt.bL(var2.height + 1.0F);
      this.dWq = bt.bL(var2.width + 1.0F);
   }

   public void azY() {
   }

   protected h ag(int var1, int var2, int var3) {
      int var4 = h.y(var1, var2, var3);
      h var5 = this.dWn.hE(var4);
      if (var5 == null) {
         var5 = new h(var1, var2, var3);
         this.dWn.c(var4, var5);
      }

      return var5;
   }

   public abstract h aG(Entity var1);

   public abstract h b(Entity var1, double var2, double var4, double var6);

   public abstract int a(h[] var1, Entity var2, h var3, h var4, float var5);
}
