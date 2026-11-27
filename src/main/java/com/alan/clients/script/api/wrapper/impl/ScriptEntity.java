package com.alan.clients.script.api.wrapper.impl;

import com.alan.clients.script.api.wrapper.ScriptWrapper;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector2f;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector3d;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.bt;

public class ScriptEntity extends ScriptWrapper<Entity> {
   public ScriptEntity(Entity var1) {
      super(var1);
   }

   static ScriptEntity getById(int var0) {
      Entity var1 = MC.bkd.cn(var0);
      return tryInstantiate(var1);
   }

   static ScriptEntity getByName(String var0) {
      EntityPlayer var1 = MC.bkd.gB(var0);
      return tryInstantiate(var1);
   }

   private static ScriptEntity tryInstantiate(Entity var0) {
      return new ScriptEntity(var0);
   }

   public boolean isLiving() {
      return this.wrapped instanceof EntityLivingBase;
   }

   public void setYaw(float var1) {
      this.wrapped.pn = var1;
   }

   public void setPitch(float var1) {
      this.wrapped.po = var1;
   }

   public ScriptVector3d getPosition() {
      return new ScriptVector3d(this.wrapped.gW, this.wrapped.gX, this.wrapped.gY);
   }

   public ScriptVector3d getLastPosition() {
      return new ScriptVector3d(this.wrapped.cvC, this.wrapped.cvD, this.wrapped.cvE);
   }

   public ScriptVector3d getMotion() {
      return new ScriptVector3d(this.wrapped.uf, this.wrapped.ug, this.wrapped.uh);
   }

   public void setMotion(ScriptVector3d var1) {
      this.wrapped.uf = var1.getX();
      this.wrapped.ug = var1.getY();
      this.wrapped.uh = var1.getZ();
   }

   public void setMotionX(double var1) {
      this.wrapped.uf = var1;
   }

   public void setMotionY(double var1) {
      this.wrapped.ug = var1;
   }

   public void setMotionZ(double var1) {
      this.wrapped.uh = var1;
   }

   public int getAirTicks() {
      return this.wrapped.tT;
   }

   public int getGroundTicks() {
      return this.wrapped.cuV;
   }

   public boolean isSprinting() {
      return this.wrapped.isSprinting();
   }

   public boolean isSneaking() {
      return this.wrapped.isSneaking();
   }

   public boolean isInvisible() {
      return this.wrapped.isInvisible();
   }

   public boolean isDead() {
      return this.wrapped.cvw;
   }

   public boolean isRiding() {
      return this.wrapped.isRiding();
   }

   public boolean isEating() {
      return this.wrapped.isEating();
   }

   public boolean isBurning() {
      return this.wrapped.isBurning();
   }

   public ScriptVector2f getRotation() {
      return new ScriptVector2f(this.wrapped.pn, this.wrapped.po);
   }

   public ScriptVector2f getLastRotation() {
      return new ScriptVector2f(this.wrapped.cvh, this.wrapped.cvj);
   }

   public int getTicksExisted() {
      return this.wrapped.aUE;
   }

   public int getEntityId() {
      return this.wrapped.getEntityId();
   }

   public String getDisplayName() {
      return this.wrapped.yJ().arV();
   }

   public float getDistanceToEntity(ScriptEntity var1) {
      float var2 = (float)(this.wrapped.gW - var1.getPosition().getX());
      float var3 = (float)(this.wrapped.gX - var1.getPosition().getY());
      float var4 = (float)(this.wrapped.gY - var1.getPosition().getZ());
      return bt.bK(var2 * var2 + var3 * var3 + var4 * var4);
   }

   public double getDistance(double var1, double var3, double var5) {
      double var7 = this.wrapped.gW - var1;
      double var9 = this.wrapped.gX - var3;
      double var11 = this.wrapped.gY - var5;
      return (double)bt.aG(var7 * var7 + var9 * var9 + var11 * var11);
   }
}
