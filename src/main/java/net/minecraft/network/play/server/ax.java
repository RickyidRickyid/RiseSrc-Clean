package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class ax implements Packet<net.minecraft.network.play.a> {
   private int cWb;
   private String dhu;
   private net.minecraft.util.ba dhv;
   private int dhw;
   private int cuU;

   public ax() {
   }

   public ax(int var1, String var2, net.minecraft.util.ba var3) {
      this(var1, var2, var3, 0);
   }

   public ax(int var1, String var2, net.minecraft.util.ba var3, int var4) {
      this.cWb = var1;
      this.dhu = var2;
      this.dhv = var3;
      this.dhw = var4;
   }

   public ax(int var1, String var2, net.minecraft.util.ba var3, int var4, int var5) {
      this(var1, var2, var3, var4);
      this.cuU = var5;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cWb = var1.readUnsignedByte();
      this.dhu = var1.gs(32);
      this.dhv = var1.agh();
      this.dhw = var1.readUnsignedByte();
      if (this.dhu.equals("EntityHorse")) {
         this.cuU = var1.readInt();
      }
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.writeByte(this.cWb);
      var1.eV(this.dhu);
      var1.j(this.dhv);
      var1.writeByte(this.dhw);
      if (this.dhu.equals("EntityHorse")) {
         var1.writeInt(this.cuU);
      }
   }

   public int getWindowId() {
      return this.cWb;
   }

   public String getGuiId() {
      return this.dhu;
   }

   public net.minecraft.util.ba ain() {
      return this.dhv;
   }

   public int getSlotCount() {
      return this.dhw;
   }

   public int getEntityId() {
      return this.cuU;
   }

   public boolean hasSlots() {
      return this.dhw > 0;
   }
}
