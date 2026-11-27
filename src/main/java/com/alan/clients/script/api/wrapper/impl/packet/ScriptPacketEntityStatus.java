package com.alan.clients.script.api.wrapper.impl.packet;

import java.lang.reflect.Field;
import net.minecraft.network.play.server.ab;

public class ScriptPacketEntityStatus extends ScriptPacket<ab> {
   public ScriptPacketEntityStatus(ab var1) {
      super(var1);
   }

   public int getEntityId() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("entityId");
         var1.setAccessible(true);
         return var1.getInt(this.wrapped);
      } catch (Exception var2) {
         return -1;
      }
   }

   public byte getOpCode() {
      return this.wrapped.getOpCode();
   }
}
