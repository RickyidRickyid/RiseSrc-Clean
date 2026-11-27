package net.minecraft.network.play.server;

import java.util.List;
import net.minecraft.network.Packet;

public class ad implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private List<net.minecraft.entity.b> dgs;

   public ad() {
   }

   public ad(int var1, net.minecraft.entity.a var2, boolean var3) {
      this.cuU = var1;
      if (var3) {
         this.dgs = var2.TU();
      } else {
         this.dgs = var2.TT();
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.dgs = net.minecraft.entity.a.d(var1);
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      net.minecraft.entity.a.a(this.dgs, var1);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public List<net.minecraft.entity.b> ahJ() {
      return this.dgs;
   }

   public int getEntityId() {
      return this.cuU;
   }
}
