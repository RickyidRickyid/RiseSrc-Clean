package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.client.v;
import net.minecraft.util.ba;

public class ScriptPacketUpdateSign extends ScriptPacket<v> {
   public ScriptPacketUpdateSign(v var1) {
      super(var1);
   }

   public ScriptBlockPos getPosition() {
      return new ScriptBlockPos(this.wrapped.yY());
   }

   public String getLine(int var1) {
      ba[] var2 = this.wrapped.agQ();
      return var1 >= 0 && var1 < var2.length ? var2[var1].asc() : "";
   }
}
