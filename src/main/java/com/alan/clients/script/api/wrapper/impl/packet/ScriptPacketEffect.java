package com.alan.clients.script.api.wrapper.impl.packet;

import com.alan.clients.script.api.wrapper.impl.ScriptBlockPos;
import net.minecraft.network.play.server.as;

public class ScriptPacketEffect extends ScriptPacket<as> {
   public ScriptPacketEffect(as var1) {
      super(var1);
   }

   public int getSoundType() {
      return this.wrapped.getSoundType();
   }

   public ScriptBlockPos getPosition() {
      return new ScriptBlockPos(this.wrapped.aic());
   }

   public int getSoundData() {
      return this.wrapped.getSoundData();
   }

   public boolean isSoundServerwide() {
      return this.wrapped.isSoundServerwide();
   }
}
