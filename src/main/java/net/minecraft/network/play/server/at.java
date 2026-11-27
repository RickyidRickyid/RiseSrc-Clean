package net.minecraft.network.play.server;

import net.minecraft.network.Packet;
import org.apache.commons.lang3.Validate;

public class at implements Packet<net.minecraft.network.play.a> {
   private String aWl;
   private int dge;
   private int dgf = Integer.MAX_VALUE;
   private int dgg;
   private float dhe;
   private int dhf;

   public at() {
   }

   public at(String var1, double var2, double var4, double var6, float var8, float var9) {
      Validate.notNull(var1, "name", new Object[0]);
      this.aWl = var1;
      this.dge = (int)(var2 * 8.0);
      this.dgf = (int)(var4 * 8.0);
      this.dgg = (int)(var6 * 8.0);
      this.dhe = var8;
      this.dhf = (int)(var9 * 63.0F);
      var9 = net.minecraft.util.bt.I(var9, 0.0F, 255.0F);
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      this.aWl = var1.gs(256);
      this.dge = var1.readInt();
      this.dgf = var1.readInt();
      this.dgg = var1.readInt();
      this.dhe = var1.readFloat();
      this.dhf = var1.readUnsignedByte();
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      var1.eV(this.aWl);
      var1.writeInt(this.dge);
      var1.writeInt(this.dgf);
      var1.writeInt(this.dgg);
      var1.writeFloat(this.dhe);
      var1.writeByte(this.dhf);
   }

   public String getSoundName() {
      return this.aWl;
   }

   public double getX() {
      return (double)((float)this.dge / 8.0F);
   }

   public double getY() {
      return (double)((float)this.dgf / 8.0F);
   }

   public double getZ() {
      return (double)((float)this.dgg / 8.0F);
   }

   public float getVolume() {
      return this.dhe;
   }

   public float getPitch() {
      return (float)this.dhf / 63.0F;
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }
}
