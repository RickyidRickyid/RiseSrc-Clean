package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.g;

public class ScriptPacketUpdateHealth extends ScriptPacket<g> {
   public ScriptPacketUpdateHealth(g var1) {
      super(var1);
   }

   public float getHealth() {
      return this.wrapped.getHealth();
   }

   public int getFoodLevel() {
      return this.wrapped.getFoodLevel();
   }

   public float getSaturationLevel() {
      return this.wrapped.getSaturationLevel();
   }
}
