package net.minecraft.network.play.client;

import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class t implements Packet<net.minecraft.network.play.b> {
   private int deB;
   private ItemStack ahh;

   public t() {
   }

   public t(int var1, ItemStack var2) {
      this.deB = var1;
      this.ahh = var2 != null ? var2.aeS() : null;
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   @Override
   public void a(ak var1) {
      this.deB = var1.readShort();
      this.ahh = var1.agm();
   }

   @Override
   public void b(ak var1) {
      var1.writeShort(this.deB);
      var1.aO(this.ahh);
   }

   public int getSlotId() {
      return this.deB;
   }

   public ItemStack lN() {
      return this.ahh;
   }
}
