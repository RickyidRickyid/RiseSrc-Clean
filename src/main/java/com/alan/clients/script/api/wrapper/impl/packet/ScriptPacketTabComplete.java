package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.client.x;

public class ScriptPacketTabComplete extends ScriptPacket<x> {
   public ScriptPacketTabComplete(x var1) {
      super(var1);
   }

   public String getMessage() {
      return this.wrapped.getMessage();
   }

   public ScriptBlockPos getTargetBlock() {
      return this.wrapped.agR() != null ? new ScriptBlockPos(this.wrapped.agR()) : null;
   }
}
