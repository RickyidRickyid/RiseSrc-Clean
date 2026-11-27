package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.t;

public class ScriptPacketVelocity extends ScriptPacket<t> {
   public ScriptPacketVelocity(t var1) {
      super(var1);
   }

   public int getEntityID() {
      return this.wrapped.getEntityID();
   }

   public int getMotionXRaw() {
      return this.wrapped.dgh;
   }

   public int getMotionYRaw() {
      return this.wrapped.dgi;
   }

   public int getMotionZRaw() {
      return this.wrapped.dgj;
   }

   public double getMotionX() {
      return (double)this.wrapped.dgh / 8000.0;
   }

   public double getMotionY() {
      return (double)this.wrapped.dgi / 8000.0;
   }

   public double getMotionZ() {
      return (double)this.wrapped.dgj / 8000.0;
   }

   public void setMotionX(double var1) {
      this.wrapped.dgh = (int)(var1 * 8000.0);
   }

   public void setMotionY(double var1) {
      this.wrapped.dgi = (int)(var1 * 8000.0);
   }

   public void setMotionZ(double var1) {
      this.wrapped.dgj = (int)(var1 * 8000.0);
   }

   public void setMotionXRaw(int var1) {
      this.wrapped.dgh = var1;
   }

   public void setMotionYRaw(int var1) {
      this.wrapped.dgi = var1;
   }

   public void setMotionZRaw(int var1) {
      this.wrapped.dgj = var1;
   }
}
