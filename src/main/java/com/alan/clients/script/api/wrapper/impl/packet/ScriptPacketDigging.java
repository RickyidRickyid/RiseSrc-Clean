package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.client.i;

public class ScriptPacketDigging extends ScriptPacket<i> {
   public ScriptPacketDigging(i var1) {
      super(var1);
   }

   public ScriptBlockPos getPosition() {
      return new ScriptBlockPos(this.wrapped.yY());
   }

   public int getFacing() {
      return this.wrapped.zj().PK();
   }

   public String getStatus() {
      return this.wrapped.agI().name();
   }
}
