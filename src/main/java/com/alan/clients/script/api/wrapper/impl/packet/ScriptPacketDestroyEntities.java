package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.u;

public class ScriptPacketDestroyEntities extends ScriptPacket<u> {
   public ScriptPacketDestroyEntities(u var1) {
      super(var1);
   }

   public int getEntityCount() {
      return this.wrapped.ahC() != null ? this.wrapped.ahC().length : 0;
   }

   public int getEntityId(int var1) {
      int[] var2 = this.wrapped.ahC();
      return var2 != null && var1 >= 0 && var1 < var2.length ? var2[var1] : -1;
   }
}
