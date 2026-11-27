package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.server.bf;

public class ScriptPacketUpdateTileEntity extends ScriptPacket<bf> {
   public ScriptPacketUpdateTileEntity(bf var1) {
      super(var1);
   }

   public ScriptBlockPos getPosition() {
      return new ScriptBlockPos(this.wrapped.AN());
   }

   public int getTileEntityType() {
      return this.wrapped.getTileEntityType();
   }
}
