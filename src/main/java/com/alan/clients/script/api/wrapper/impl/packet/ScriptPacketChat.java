package com.alan.clients.script.api.wrapper.impl.packet;

import net.minecraft.network.play.server.c;

public class ScriptPacketChat extends ScriptPacket<c> {
   public ScriptPacketChat(c var1) {
      super(var1);
   }

   public String getText() {
      return this.wrapped.Ey().asc();
   }

   public String getFormattedText() {
      return this.wrapped.Ey().getFormattedText();
   }

   public byte getChatType() {
      return this.wrapped.aha();
   }

   public boolean isChat() {
      return this.wrapped.isChat();
   }
}
