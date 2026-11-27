package net.minecraft.network.play.server;

import net.minecraft.block.Block;
import net.minecraft.network.Packet;

public class ao implements Packet<net.minecraft.network.play.a> {
   private net.minecraft.util.b dgO;
   private int dgP;
   private int dfW;
   private Block jI;

   public ao() {
   }

   public ao(net.minecraft.util.b var1, Block var2, int var3, int var4) {
      this.dgO = var1;
      this.dgP = var3;
      this.dfW = var4;
      this.jI = var2;
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.dgO = var1.agg();
      this.dgP = var1.readUnsignedByte();
      this.dfW = var1.readUnsignedByte();
      this.jI = Block.aK(var1.agi() & 4095);
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.ak(this.dgO);
      var1.writeByte(this.dgP);
      var1.writeByte(this.dfW);
      var1.gr(Block.i(this.jI) & 4095);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public net.minecraft.util.b ahW() {
      return this.dgO;
   }

   public int getData1() {
      return this.dgP;
   }

   public int getData2() {
      return this.dfW;
   }

   public Block ahX() {
      return this.jI;
   }
}
