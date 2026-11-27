package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.p;

public class ScriptPacketInput extends ScriptPacket<p> {
   public ScriptPacketInput(p var1) {
      super(var1);
   }

   public float getStrafeSpeed() {
      return this.wrapped.getStrafeSpeed();
   }

   public float getForwardSpeed() {
      return this.wrapped.getForwardSpeed();
   }

   public boolean isJumping() {
      return this.wrapped.isJumping();
   }

   public boolean isSneaking() {
      return this.wrapped.isSneaking();
   }
}
