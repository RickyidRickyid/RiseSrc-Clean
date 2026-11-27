package com.alan.clients.script.api.wrapper.impl;

import com.alan.clients.script.api.wrapper.ScriptWrapper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class ScriptWorld extends ScriptWrapper<World> {
   public ScriptWorld(World var1) {
      super(var1);
   }

   public String getDimensionName() {
      return this.wrapped.dGB.getDimensionName();
   }

   public int getDimensionId() {
      return this.wrapped.dGB.getDimensionId();
   }

   public long getTime() {
      return this.wrapped.getWorldTime();
   }

   public ScriptEntityLiving[] getLivingEntities() {
      return this.wrapped
         .dGi
         .stream()
         .filter(var0 -> var0 instanceof EntityLivingBase)
         .map(var0 -> new ScriptEntityLiving((EntityLivingBase)var0))
         .toArray(ScriptEntityLiving[]::new);
   }

   public ScriptEntityLiving[] getPlayers() {
      return this.wrapped.dGo.stream().map(ScriptEntityLiving::new).toArray(ScriptEntityLiving[]::new);
   }
}
