package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class d implements Packet<net.minecraft.network.play.a> {
   private long dfu;
   private long dfv;

   public d() {
   }

   public d(long var1, long var3, boolean var5) {
      this.dfu = var1;
      this.dfv = var3;
      if (!var5) {
         this.dfv = -this.dfv;
         if (this.dfv == 0L) {
            this.dfv = -1L;
         }
      }
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dfu = var1.readLong();
      this.dfv = var1.readLong();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeLong(this.dfu);
      var1.writeLong(this.dfv);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public long getTotalWorldTime() {
      return this.dfu;
   }

   public long getWorldTime() {
      return this.dfv;
   }
}
