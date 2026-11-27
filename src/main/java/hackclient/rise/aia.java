package hackclient.rise;

import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public abstract class aia implements Packet {
   private final int aRd;
   private final net.minecraft.network.a aRe;

   @Override
   public void a(ak var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void b(ak var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void a(net.minecraft.network.g var1) {
   }

   @Generated
   public aia(int var1, net.minecraft.network.a var2) {
      this.aRd = var1;
      this.aRe = var2;
   }

   @Generated
   public int vF() {
      return this.aRd;
   }

   @Generated
   public net.minecraft.network.a vG() {
      return this.aRe;
   }
}
