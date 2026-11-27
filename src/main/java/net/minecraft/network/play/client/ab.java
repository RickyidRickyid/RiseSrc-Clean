package net.minecraft.network.play.client;

import java.io.IOException;
import lombok.Generated;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class ab implements Packet<net.minecraft.network.play.b> {
   private String dfj;
   public ak dfk;

   public ab() {
   }

   public ab(String var1, ak var2) {
      this.dfj = var1;
      this.dfk = var2;
      if (var2.writerIndex() > 32767) {
         throw new IllegalArgumentException("Payload may not be larger than 32767 bytes");
      }
   }

   @Override
   public void a(ak var1) {
      this.dfj = var1.gs(20);
      int var2 = var1.readableBytes();
      if (var2 >= 0 && var2 <= 32767) {
         this.dfk = new ak(var1.readBytes(var2));
      } else {
         throw new IOException("Payload may not be larger than 32767 bytes");
      }
   }

   @Override
   public void b(ak var1) {
      var1.eV(this.dfj);
      var1.writeBytes(this.dfk);
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   public String getChannelName() {
      return this.dfj;
   }

   public ak agV() {
      return this.dfk;
   }

   @Generated
   public void setChannel(String var1) {
      this.dfj = var1;
   }

   @Generated
   public void e(ak var1) {
      this.dfk = var1;
   }
}
