package net.minecraft.network.play.server;

import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;

public class az implements Packet<net.minecraft.network.play.a> {
   private int cWb;
   private int dl;
   private ItemStack dhx;

   public az() {
   }

   public az(int var1, int var2, ItemStack var3) {
      this.cWb = var1;
      this.dl = var2;
      this.dhx = var3 == null ? null : var3.aeS();
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cWb = var1.readByte();
      this.dl = var1.readShort();
      this.dhx = var1.agm();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.cWb);
      var1.writeShort(this.dl);
      var1.aO(this.dhx);
   }

   public int aio() {
      return this.cWb;
   }

   public int aip() {
      return this.dl;
   }

   public ItemStack aiq() {
      return this.dhx;
   }
}
