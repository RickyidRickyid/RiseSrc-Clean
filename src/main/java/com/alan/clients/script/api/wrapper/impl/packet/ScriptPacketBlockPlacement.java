package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.client.k;

public class ScriptPacketBlockPlacement extends ScriptPacket<k> {
   public ScriptPacketBlockPlacement(k var1) {
      super(var1);
   }

   public ScriptBlockPos getPosition() {
      return new ScriptBlockPos(this.wrapped.yY());
   }

   public int getPlacedBlockDirection() {
      return this.wrapped.getPlacedBlockDirection();
   }

   public float getFacingX() {
      return this.wrapped.getFacingX();
   }

   public float getFacingY() {
      return this.wrapped.getFacingY();
   }

   public float getFacingZ() {
      return this.wrapped.getFacingZ();
   }

   public void setFacingX(float var1) {
      this.wrapped.dey = var1;
   }

   public void setFacingY(float var1) {
      this.wrapped.dez = var1;
   }

   public void setFacingZ(float var1) {
      this.wrapped.deA = var1;
   }
}
