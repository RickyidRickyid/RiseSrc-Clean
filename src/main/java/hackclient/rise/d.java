package hackclient.rise;

import lombok.Generated;
import net.minecraft.network.Packet;

public abstract class d implements ahk {
   public final m R;
   c O = new c();
   private final e S;
   protected double T;
   protected double U;

   public d(m var1) {
      this.R = var1;
      if (this.getClass().isAnnotationPresent(e.class)) {
         this.S = this.getClass().getAnnotation(e.class);
      } else {
         this.S = null;
         throw new RuntimeException("CheckInfo annotation not found in " + this.getClass().getSimpleName());
      }
   }

   public abstract void a(Packet<?> var1);

   public final void J() {
      this.T++;
      this.O.a(this);
   }

   public final double K() {
      return this.U = Math.min(10000.0, this.U + 1.0);
   }

   public final double a(double var1) {
      return this.U = Math.min(10000.0, this.U + var1);
   }

   public final double L() {
      return this.U = Math.max(0.0, this.U - 1.0);
   }

   public final double b(double var1) {
      return this.U = Math.max(0.0, this.U - var1);
   }

   public final void M() {
      this.U = 0.0;
   }

   public final void c(double var1) {
      this.U = var1;
   }

   public final void d(double var1) {
      this.U *= var1;
   }

   @Generated
   public m N() {
      return this.R;
   }

   @Generated
   public c I() {
      return this.O;
   }

   @Generated
   public e O() {
      return this.S;
   }

   @Generated
   public double P() {
      return this.T;
   }

   @Generated
   public double Q() {
      return this.U;
   }
}
