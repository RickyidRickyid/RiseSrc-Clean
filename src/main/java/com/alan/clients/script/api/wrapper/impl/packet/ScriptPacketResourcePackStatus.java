package com.alan.clients.script.api.wrapper.impl.packet;

import java.lang.reflect.Field;
import net.minecraft.network.play.client.ad;

public class ScriptPacketResourcePackStatus extends ScriptPacket<ad> {
   public ScriptPacketResourcePackStatus(ad var1) {
      super(var1);
   }

   public String getHash() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("hash");
         var1.setAccessible(true);
         return (String)var1.get(this.wrapped);
      } catch (Exception var2) {
         return "";
      }
   }

   public String getStatus() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("status");
         var1.setAccessible(true);
         Object var2 = var1.get(this.wrapped);
         return var2 != null ? var2.toString() : "";
      } catch (Exception var3) {
         return "";
      }
   }
}
