package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.server.an;

public class ScriptPacketBlockChange extends ScriptPacket<an> {
   public ScriptPacketBlockChange(an var1) {
      super(var1);
   }

   public ScriptBlockPos getPosition() {
      return new ScriptBlockPos(this.wrapped.ahW());
   }
}
