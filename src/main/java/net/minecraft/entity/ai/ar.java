package net.minecraft.entity.ai;

public class ar extends e {
   private final net.minecraft.entity.j cCM;

   public ar(net.minecraft.entity.j var1) {
      this.cCM = var1;
   }

   @Override
   public boolean Xo() {
      return this.cCM.bes.awd();
   }

   @Override
   public void Xs() {
      ((net.minecraft.pathfinding.f)this.cCM.VG()).bV(true);
   }

   @Override
   public void Xq() {
      ((net.minecraft.pathfinding.f)this.cCM.VG()).bV(false);
   }
}
