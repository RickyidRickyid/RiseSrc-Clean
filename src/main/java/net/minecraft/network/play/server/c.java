package net.minecraft.network.play.server;

import lombok.Generated;
import net.minecraft.network.Packet;

public class c implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.ba bsZ;
   private byte dft;

   public c() {
   }

   public c(net.minecraft.util.ba var1) {
      this(var1, (byte)1);
   }

   public c(net.minecraft.util.ba var1, byte var2) {
      this.bsZ = var1;
      this.dft = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.bsZ = var1.agh();
      this.dft = var1.readByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.j(this.bsZ);
      var1.writeByte(this.dft);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public net.minecraft.util.ba Ey() {
      return this.bsZ;
   }

   public boolean isChat() {
      return this.dft == 1 || this.dft == 2;
   }

   public byte aha() {
      return this.dft;
   }

   @Generated
   public void l(net.minecraft.util.ba var1) {
      this.bsZ = var1;
   }

   @Generated
   public void c(byte var1) {
      this.dft = var1;
   }
}
