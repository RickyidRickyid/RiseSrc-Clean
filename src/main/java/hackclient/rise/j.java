package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.z;

@e(
   R = "Speed",
   S = "Limit",
   description = "Detects speeds"
)
public final class j extends d {
   private double ah;
   private double ai;
   private rip.vantage.commons.util.time.a aj = new rip.vantage.commons.util.time.a();

   public j(m var1) {
      super(var1);
   }

   @Override
   public void a(Packet<?> var1) {
      if (o.b(var1) && ((v)var1).cuU == this.R.Y().getEntityId() || var1 instanceof z && ((z)var1).cuU == this.R.Y().getEntityId()) {
         net.minecraft.client.entity.b var2 = this.R.Y();
         if (var2.isInvisible()) {
            return;
         }

         if (this.R.ae() <= 10 + this.R.aH()) {
            return;
         }

         double var3 = 0.356;
         double var5 = Math.abs(this.R.aw() - this.R.ay());
         if (!this.R.aB()) {
            var3 *= 0.7;
         } else if (this.R.aI() <= 2) {
            var3 *= 0.75;
         }

         if (var5 < 180.0 && var5 > 20.0 && !this.R.isOnGround()) {
            var3 *= 1.0 - var5 / 300.0;
         }

         if (this.R.Y().acw()) {
            var3 *= 0.7;
         }

         this.ah = this.ah + this.R.ao();
         this.ai = this.ai + (double)((float)this.aj.aLy() / 50.0F) * var3;
         this.ai = Math.min(this.ai, this.ah + 2.0);
         if (this.R.aj() == 0.65625 && this.R.am() == 0.75) {
            this.J();
         }

         if (this.ah > this.ai) {
            if (this.Q() > 6.0) {
               this.J();
            }

            this.K();
            this.ai = this.ah;
         } else {
            this.b(0.2F);
         }

         this.aj.aX();
      }
   }
}
