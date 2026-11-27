package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.client.y;

public class ScriptPacketClientSettings extends ScriptPacket<y> {
   public ScriptPacketClientSettings(y var1) {
      super(var1);
   }

   public String getLanguage() {
      return this.wrapped.agS();
   }

   public String getChatVisibility() {
      return this.wrapped.adf().name();
   }

   public boolean isColorsEnabled() {
      return this.wrapped.isColorsEnabled();
   }

   public int getModelPartFlags() {
      return this.wrapped.getModelPartFlags();
   }
}
