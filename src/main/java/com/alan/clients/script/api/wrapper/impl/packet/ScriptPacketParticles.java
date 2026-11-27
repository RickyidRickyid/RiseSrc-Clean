package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.au;

public class ScriptPacketParticles extends ScriptPacket<au> {
   public ScriptPacketParticles(au var1) {
      super(var1);
   }

   public String getParticleType() {
      return this.wrapped.aai() != null ? this.wrapped.aai().atJ() : "";
   }

   public float getX() {
      return (float)this.wrapped.aid();
   }

   public float getY() {
      return (float)this.wrapped.aie();
   }

   public float getZ() {
      return (float)this.wrapped.aif();
   }

   public float getXOffset() {
      return this.wrapped.getXOffset();
   }

   public float getYOffset() {
      return this.wrapped.getYOffset();
   }

   public float getZOffset() {
      return this.wrapped.getZOffset();
   }

   public float getParticleSpeed() {
      return this.wrapped.getParticleSpeed();
   }

   public int getParticleCount() {
      return this.wrapped.getParticleCount();
   }

   public boolean isLongDistance() {
      return this.wrapped.isLongDistance();
   }
}
