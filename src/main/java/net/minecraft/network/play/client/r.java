package net.minecraft.network.play.client;

import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class r implements Packet<net.minecraft.network.play.b> {
   private int cWb;
   private int deB;
   private int deQ;
   private short deR;
   private ItemStack deS;
   private int bOS;

   public r() {
   }

   public r(int var1, int var2, int var3, int var4, ItemStack var5, short var6) {
      this.cWb = var1;
      this.deB = var2;
      this.deQ = var3;
      this.deS = var5 != null ? var5.aeS() : null;
      this.deR = var6;
      this.bOS = var4;
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.a(this);
   }

   @Override
   public void a(ak var1) {
      this.cWb = var1.readByte();
      this.deB = var1.readShort();
      this.deQ = var1.readByte();
      this.deR = var1.readShort();
      this.bOS = var1.readByte();
      this.deS = var1.agm();
   }

   @Override
   public void b(ak var1) {
      var1.writeByte(this.cWb);
      var1.writeShort(this.deB);
      var1.writeByte(this.deQ);
      var1.writeShort(this.deR);
      var1.writeByte(this.bOS);
      var1.aO(this.deS);
   }

   public int getWindowId() {
      return this.cWb;
   }

   public int getSlotId() {
      return this.deB;
   }

   public int getUsedButton() {
      return this.deQ;
   }

   public short getActionNumber() {
      return this.deR;
   }

   public ItemStack agP() {
      return this.deS;
   }

   public int getMode() {
      return this.bOS;
   }
}
