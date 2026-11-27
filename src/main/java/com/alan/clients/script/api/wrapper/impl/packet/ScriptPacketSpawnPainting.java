package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.server.r;

public class ScriptPacketSpawnPainting extends ScriptPacket<r> {
   public ScriptPacketSpawnPainting(r var1) {
      super(var1);
   }

   public int getEntityId() {
      return this.wrapped.getEntityID();
   }

   public ScriptBlockPos getPosition() {
      return new ScriptBlockPos(this.wrapped.yY());
   }

   public int getFacing() {
      return this.wrapped.zj().atm();
   }

   public String getTitle() {
      return this.wrapped.getTitle();
   }
}
