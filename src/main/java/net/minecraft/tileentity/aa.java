package net.minecraft.tileentity;

import net.minecraft.util.ba;

public abstract class aa extends d implements net.minecraft.world.m, net.minecraft.world.n {
   private net.minecraft.world.q dwA = net.minecraft.world.q.dFO;

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dwA = net.minecraft.world.q.L(var1);
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      if (this.dwA != null) {
         this.dwA.K(var1);
      }
   }

   @Override
   public boolean Jt() {
      return this.dwA != null && !this.dwA.isEmpty();
   }

   @Override
   public net.minecraft.world.q Ju() {
      return this.dwA;
   }

   @Override
   public void a(net.minecraft.world.q var1) {
      this.dwA = var1;
   }

   @Override
   public ba yJ() {
      return (ba)(this.yI() ? new net.minecraft.util.s(this.yH()) : new net.minecraft.util.t(this.yH()));
   }
}
