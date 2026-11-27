package com.alan.clients.script.api.wrapper.impl.packet;

import java.lang.reflect.Field;
import net.minecraft.network.play.client.ac;

public class ScriptPacketSpectate extends ScriptPacket<ac> {
   public ScriptPacketSpectate(ac var1) {
      super(var1);
   }

   public String getEntityUUID() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("id");
         var1.setAccessible(true);
         Object var2 = var1.get(this.wrapped);
         return var2 != null ? var2.toString() : "";
      } catch (Exception var3) {
         return "";
      }
   }
}
