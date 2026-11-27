package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.g;

public class ScriptPacketLook extends ScriptPacket<g> {
   public ScriptPacketLook(g var1) {
      super(var1);
   }

   public float getYaw() {
      return this.wrapped.getYaw();
   }

   public float getPitch() {
      return this.wrapped.getPitch();
   }

   public boolean isOnGround() {
      return this.wrapped.isOnGround();
   }

   public void setYaw(float var1) {
      this.wrapped.gZ = var1;
   }

   public void setPitch(float var1) {
      this.wrapped.ha = var1;
   }

   public void setOnGround(boolean var1) {
      this.wrapped.setOnGround(var1);
   }
}
