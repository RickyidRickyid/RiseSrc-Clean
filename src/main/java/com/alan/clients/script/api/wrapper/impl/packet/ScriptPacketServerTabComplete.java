package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.bm;

public class ScriptPacketServerTabComplete extends ScriptPacket<bm> {
   public ScriptPacketServerTabComplete(bm var1) {
      super(var1);
   }

   public int getMatchCount() {
      return this.wrapped.aiD() != null ? this.wrapped.aiD().length : 0;
   }

   public String getMatch(int var1) {
      String[] var2 = this.wrapped.aiD();
      return var2 != null && var1 >= 0 && var1 < var2.length ? var2[var1] : "";
   }
}
