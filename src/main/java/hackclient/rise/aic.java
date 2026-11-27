package hackclient.rise;

import net.minecraft.network.ak;

public final class aic extends aia {
   private int aRg;

   public aic(int var1) {
      super(0, net.minecraft.network.a.dbW);
      this.aRg = var1;
   }

   @Override
   public void a(ak var1) {
      this.aRg = var1.readInt();
   }

   @Override
   public void b(ak var1) {
      var1.writeInt(this.aRg);
   }

   @Override
   public int vF() {
      return 29;
   }
}
