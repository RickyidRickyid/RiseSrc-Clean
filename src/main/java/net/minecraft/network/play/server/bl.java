package net.minecraft.network.play.server;

import net.minecraft.network.Packet;

public class bl implements Packet<net.minecraft.network.play.a> {
   private boolean cwp;
   private boolean deX;
   private boolean cNb;
   private boolean deY;
   private float cNe;
   private float cNf;

   public bl() {
   }

   public bl(net.minecraft.entity.player.i var1) {
      this.setInvulnerable(var1.cMZ);
      this.setFlying(var1.cNa);
      this.setAllowFlying(var1.cNb);
      this.setCreativeMode(var1.cNc);
      this.bt(var1.getFlySpeed());
      this.bv(var1.getWalkSpeed());
   }

   @Override
   public void a(net.minecraft.network.ak var1) {
      byte var2 = var1.readByte();
      this.setInvulnerable((var2 & 1) > 0);
      this.setFlying((var2 & 2) > 0);
      this.setAllowFlying((var2 & 4) > 0);
      this.setCreativeMode((var2 & 8) > 0);
      this.bt(var1.readFloat());
      this.bv(var1.readFloat());
   }

   @Override
   public void b(net.minecraft.network.ak var1) {
      byte var2 = 0;
      if (this.isInvulnerable()) {
         var2 = (byte)(var2 | 1);
      }

      if (this.isFlying()) {
         var2 = (byte)(var2 | 2);
      }

      if (this.isAllowFlying()) {
         var2 = (byte)(var2 | 4);
      }

      if (this.isCreativeMode()) {
         var2 = (byte)(var2 | 8);
      }

      var1.writeByte(var2);
      var1.writeFloat(this.cNe);
      var1.writeFloat(this.cNf);
   }

   public void a(net.minecraft.network.play.a var1) {
      var1.a(this);
   }

   public boolean isInvulnerable() {
      return this.cwp;
   }

   public void setInvulnerable(boolean var1) {
      this.cwp = var1;
   }

   public boolean isFlying() {
      return this.deX;
   }

   public void setFlying(boolean var1) {
      this.deX = var1;
   }

   public boolean isAllowFlying() {
      return this.cNb;
   }

   public void setAllowFlying(boolean var1) {
      this.cNb = var1;
   }

   public boolean isCreativeMode() {
      return this.deY;
   }

   public void setCreativeMode(boolean var1) {
      this.deY = var1;
   }

   public float getFlySpeed() {
      return this.cNe;
   }

   public void bt(float var1) {
      this.cNe = var1;
   }

   public float getWalkSpeed() {
      return this.cNf;
   }

   public void bv(float var1) {
      this.cNf = var1;
   }
}
