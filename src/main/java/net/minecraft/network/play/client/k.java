package net.minecraft.network.play.client;

import lombok.Generated;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;

public class k implements Packet<net.minecraft.network.play.b> {
   private static final net.minecraft.util.b dew = new net.minecraft.util.b(-1, -1, -1);
   private net.minecraft.util.b aes;
   private int dex;
   private ItemStack ahh;
   public float dey;
   public float dez;
   public float deA;

   public k() {
   }

   public k(ItemStack var1) {
      this(dew, 255, var1, 0.0F, 0.0F, 0.0F);
   }

   public k(net.minecraft.util.b var1, int var2, ItemStack var3, float var4, float var5, float var6) {
      this.aes = var1;
      this.dex = var2;
      this.ahh = var3 != null ? var3.aeS() : null;
      this.dey = var4;
      this.dez = var5;
      this.deA = var6;
   }

   @Override
   public void a(ak var1) {
      this.aes = var1.agg();
      this.dex = var1.readUnsignedByte();
      this.ahh = var1.agm();
      this.dey = (float)var1.readUnsignedByte() / 16.0F;
      this.dez = (float)var1.readUnsignedByte() / 16.0F;
      this.deA = (float)var1.readUnsignedByte() / 16.0F;
   }

   @Override
   public void b(ak var1) {
      var1.ak(this.aes);
      var1.writeByte(this.dex);
      var1.aO(this.ahh);
      var1.writeByte((int)(this.dey * 16.0F));
      var1.writeByte((int)(this.dez * 16.0F));
      var1.writeByte((int)(this.deA * 16.0F));
   }

   public void a(net.minecraft.network.play.b var1) {
      var1.b(this);
   }

   public net.minecraft.util.b yY() {
      return this.aes;
   }

   public int getPlacedBlockDirection() {
      return this.dex;
   }

   public ItemStack lN() {
      return this.ahh;
   }

   public float agK() {
      return this.dey;
   }

   public float agL() {
      return this.dez;
   }

   public float agM() {
      return this.deA;
   }

   @Generated
   public void S(net.minecraft.util.b var1) {
      this.aes = var1;
   }

   @Generated
   public void gt(int var1) {
      this.dex = var1;
   }

   @Generated
   public void aP(ItemStack var1) {
      this.ahh = var1;
   }

   @Generated
   public void setFacingX(float var1) {
      this.dey = var1;
   }

   @Generated
   public void setFacingY(float var1) {
      this.dez = var1;
   }

   @Generated
   public void setFacingZ(float var1) {
      this.deA = var1;
   }

   @Generated
   public float getFacingX() {
      return this.dey;
   }

   @Generated
   public float getFacingY() {
      return this.dez;
   }

   @Generated
   public float getFacingZ() {
      return this.deA;
   }
}
