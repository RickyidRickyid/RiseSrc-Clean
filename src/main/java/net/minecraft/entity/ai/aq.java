package net.minecraft.entity.ai;

public class aq extends e {
   private final net.minecraft.entity.j cCK;
   private net.minecraft.village.f cCL;

   public aq(net.minecraft.entity.j var1) {
      this.cCK = var1;
      if (!(var1.VG() instanceof net.minecraft.pathfinding.f)) {
         throw new IllegalArgumentException("Unsupported mob type for RestrictOpenDoorGoal");
      }
   }

   @Override
   public boolean Xo() {
      if (this.cCK.bes.awd()) {
         return false;
      } else {
         net.minecraft.util.b var1 = new net.minecraft.util.b(this.cCK);
         net.minecraft.village.c var2 = this.cCK.bes.awE().e(var1, 16);
         if (var2 == null) {
            return false;
         } else {
            this.cCL = var2.as(var1);
            return this.cCL != null && (double)this.cCL.aC(var1) < 2.25;
         }
      }
   }

   @Override
   public boolean Xp() {
      return !this.cCK.bes.awd() && !this.cCL.avw() && this.cCL.aD(new net.minecraft.util.b(this.cCK));
   }

   @Override
   public void Xs() {
      ((net.minecraft.pathfinding.f)this.cCK.VG()).bS(false);
      ((net.minecraft.pathfinding.f)this.cCK.VG()).bT(false);
   }

   @Override
   public void Xq() {
      ((net.minecraft.pathfinding.f)this.cCK.VG()).bS(true);
      ((net.minecraft.pathfinding.f)this.cCK.VG()).bT(true);
      this.cCL = null;
   }

   @Override
   public void Xr() {
      this.cCL.avp();
   }
}
