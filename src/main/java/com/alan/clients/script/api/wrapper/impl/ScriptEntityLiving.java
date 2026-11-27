package com.alan.clients.script.api.wrapper.impl;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.p;
import net.minecraft.entity.monster.aa;
import net.minecraft.entity.passive.b;
import net.minecraft.entity.player.EntityPlayer;

public class ScriptEntityLiving extends ScriptEntity {
   public EntityLivingBase wrappedLiving;

   public ScriptEntityLiving(EntityLivingBase var1) {
      super(var1);
      this.wrappedLiving = var1;
   }

   private static ScriptEntityLiving tryInstantiate(Entity var0) {
      return var0 instanceof p ? new ScriptEntityLiving((p)var0) : null;
   }

   public boolean isAnimal() {
      return this.wrappedLiving instanceof b;
   }

   public boolean isMob() {
      return this.wrappedLiving instanceof aa;
   }

   public boolean isPlayer() {
      return this.wrappedLiving instanceof EntityPlayer;
   }

   public float getHealth() {
      return this.wrappedLiving.getHealth();
   }

   public float getMaxHealth() {
      return this.wrappedLiving.getMaxHealth();
   }

   public int getHurtTime() {
      return this.wrappedLiving.cxN;
   }

   public int getMaxHurtTime() {
      return this.wrappedLiving.cxO;
   }

   public int getLastHurtTime() {
      return this.wrappedLiving.zd;
   }

   public ScriptItemStack getHeldItemStack() {
      return new ScriptItemStack(this.wrappedLiving.VW());
   }

   @Override
   public boolean isDead() {
      return this.wrappedLiving.cvw;
   }
}
