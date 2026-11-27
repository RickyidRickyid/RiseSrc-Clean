package net.minecraft.network.play.server;

import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;

public class e implements Packet<net.minecraft.network.play.a> {
   private int deC;
   private int dfw;
   private ItemStack jX;

   public e() {
   }

   public e(int var1, int var2, ItemStack var3) {
      this.deC = var1;
      this.dfw = var2;
      this.jX = var3 == null ? null : var3.aeS();
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.deC = var1.agi();
      this.dfw = var1.readShort();
      this.jX = var1.agm();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.deC);
      var1.writeShort(this.dfw);
      var1.aO(this.jX);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public ItemStack bO() {
      return this.jX;
   }

   public int getEntityID() {
      return this.deC;
   }

   public int getEquipmentSlot() {
      return this.dfw;
   }
}
