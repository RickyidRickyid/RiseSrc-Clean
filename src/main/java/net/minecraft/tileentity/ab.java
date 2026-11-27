package net.minecraft.tileentity;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.bf;
import net.minecraft.util.bi;

public class ab extends d implements bi {
   private final b dwB = new ac(this);

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dwB.a(var1);
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      this.dwB.b(var1);
   }

   @Override
   public void jR() {
      this.dwB.aqu();
   }

   @Override
   public Packet aqC() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();
      this.b(var1);
      var1.eS("SpawnPotentials");
      return new bf(this.bcD, 1, var1);
   }

   @Override
   public boolean aE(int var1, int var2) {
      return this.dwB.hk(var1) || super.aE(var1, var2);
   }

   @Override
   public boolean aqH() {
      return true;
   }

   public b aru() {
      return this.dwB;
   }
}
