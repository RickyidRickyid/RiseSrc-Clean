package net.minecraft.network.play.server;

import java.util.List;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;

public class n implements Packet<net.minecraft.network.play.a> {
   private int cuU;
   private UUID dfN;
   private int aom;
   private int aon;
   private int aUP;
   private byte dfO;
   private byte dfP;
   private int cMU;
   private net.minecraft.entity.a dfQ;
   private List<net.minecraft.entity.b> dfR;

   public n() {
   }

   public n(EntityPlayer var1) {
      this.cuU = var1.getEntityId();
      this.dfN = var1.IQ().getId();
      this.aom = net.minecraft.util.bt.aI(var1.gW * 32.0);
      this.aon = net.minecraft.util.bt.aI(var1.gX * 32.0);
      this.aUP = net.minecraft.util.bt.aI(var1.gY * 32.0);
      this.dfO = (byte)((int)(var1.pn * 256.0F / 360.0F));
      this.dfP = (byte)((int)(var1.po * 256.0F / 360.0F));
      ItemStack var2 = var1.cLn.adq();
      this.cMU = var2 == null ? 0 : Item.p(var2.bP());
      this.dfQ = var1.Ub();
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.cuU = var1.agi();
      this.dfN = var1.agk();
      this.aom = var1.readInt();
      this.aon = var1.readInt();
      this.aUP = var1.readInt();
      this.dfO = var1.readByte();
      this.dfP = var1.readByte();
      this.cMU = var1.readShort();
      this.dfR = net.minecraft.entity.a.d(var1);
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.gr(this.cuU);
      var1.i(this.dfN);
      var1.writeInt(this.aom);
      var1.writeInt(this.aon);
      var1.writeInt(this.aUP);
      var1.writeByte(this.dfO);
      var1.writeByte(this.dfP);
      var1.writeShort(this.cMU);
      if (this.dfQ != null) {
         this.dfQ.c(var1);
      } else {
         net.minecraft.entity.a.a(this.dfR, var1);
      }
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.b(this);
   }

   public List<net.minecraft.entity.b> ahh() {
      if (this.dfR == null && this.dfQ != null) {
         this.dfR = this.dfQ.TU();
      }

      return this.dfR;
   }

   public int getEntityID() {
      return this.cuU;
   }

   public UUID ahi() {
      return this.dfN;
   }

   public int xf() {
      return this.aom;
   }

   public int xg() {
      return this.aon;
   }

   public int xj() {
      return this.aUP;
   }

   public byte ahj() {
      return this.dfO;
   }

   public byte ahk() {
      return this.dfP;
   }

   public int ahl() {
      return this.cMU;
   }
}
