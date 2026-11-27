package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.av;

public class ScriptPacketChangeGameState extends ScriptPacket<av> {
   public ScriptPacketChangeGameState(av var1) {
      super(var1);
   }

   public int getGameState() {
      return this.wrapped.getGameState();
   }

   public float getValue() {
      return this.wrapped.aih();
   }
}
