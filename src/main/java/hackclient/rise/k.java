package hackclient.rise;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.z;

@e(
   R = "Tower",
   S = "Watchdog",
   description = "Impossible Motion"
)
public final class k extends d {
   public k(m var1) {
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

         if (this.R.aj() == 0.65625 && this.R.am() == 0.75) {
            this.J();
         }
      }
   }
}
