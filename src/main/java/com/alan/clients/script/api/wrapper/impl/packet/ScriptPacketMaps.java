package com.alan.clients.script.api.wrapper.impl.packet;

import java.lang.reflect.Field;
import net.minecraft.network.play.server.be;

public class ScriptPacketMaps extends ScriptPacket<be> {
   public ScriptPacketMaps(be var1) {
      super(var1);
   }

   public int getMapId() {
      return this.wrapped.getMapId();
   }

   public byte getMapScale() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("mapScale");
         var1.setAccessible(true);
         return var1.getByte(this.wrapped);
      } catch (Exception var2) {
         return 0;
      }
   }
}
