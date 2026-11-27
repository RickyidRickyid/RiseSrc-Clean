package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.server.bd;
import net.minecraft.util.ba;

public class ScriptPacketServerUpdateSign extends ScriptPacket<bd> {
   public ScriptPacketServerUpdateSign(bd var1) {
      super(var1);
   }

   public ScriptBlockPos getPosition() {
      return new ScriptBlockPos(this.wrapped.AN());
   }

   public String getLine(int var1) {
      ba[] var2 = this.wrapped.agQ();
      return var1 >= 0 && var1 < var2.length ? var2[var1].asc() : "";
   }
}
