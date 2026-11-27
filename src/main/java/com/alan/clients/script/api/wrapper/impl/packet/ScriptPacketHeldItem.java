package com.alan.clients.script.api.wrapper.impl.packet;

import java.lang.reflect.Field;
import net.minecraft.network.play.client.l;

public class ScriptPacketHeldItem extends ScriptPacket<l> {
   public ScriptPacketHeldItem(l var1) {
      super(var1);
   }

   public int getSlotId() {
      return this.wrapped.getSlotId();
   }

   public void setSlotId(int var1) {
      try {
         Field var2 = this.wrapped.getClass().getDeclaredField("slotId");
         var2.setAccessible(true);
         var2.setInt(this.wrapped, var1);
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }
}
