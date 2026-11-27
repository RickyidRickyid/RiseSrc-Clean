package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;

public class bs implements Packet<net.minecraft.network.play.a> {
   private String dfj;
   private net.minecraft.network.ak dfk;

   public bs() {
   }

   public bs(String var1, net.minecraft.network.ak var2) {
      this.dfj = var1;
      this.dfk = var2;
      if (var2.writerIndex() > 1048576) {
         throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes");
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dfj = var1.gs(20);
      int var2 = var1.readableBytes();
      if (var2 >= 0 && var2 <= 1048576) {
         this.dfk = new net.minecraft.network.ak(var1.readBytes(var2));
      } else {
         throw new IOException("Payload may not be larger than 1048576 bytes");
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.eV(this.dfj);
      var1.writeBytes(this.dfk, this.dfk.readerIndex(), this.dfk.readableBytes());
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public String getChannelName() {
      return this.dfj;
   }

   public net.minecraft.network.ak agV() {
      return this.dfk;
   }
}
