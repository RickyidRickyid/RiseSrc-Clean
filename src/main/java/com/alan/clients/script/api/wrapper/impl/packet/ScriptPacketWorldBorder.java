package com.alan.clients.script.api.wrapper.impl.packet;

import java.lang.reflect.Field;
import net.minecraft.network.play.server.by;

public class ScriptPacketWorldBorder extends ScriptPacket<by> {
   public ScriptPacketWorldBorder(by var1) {
      super(var1);
   }

   public String getAction() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("action");
         var1.setAccessible(true);
         Object var2 = var1.get(this.wrapped);
         return var2 != null ? var2.toString() : "";
      } catch (Exception var3) {
         return "";
      }
   }

   public double getTargetSize() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("targetSize");
         var1.setAccessible(true);
         return var1.getDouble(this.wrapped);
      } catch (Exception var2) {
         return 0.0;
      }
   }

   public double getCenterX() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("centerX");
         var1.setAccessible(true);
         return var1.getDouble(this.wrapped);
      } catch (Exception var2) {
         return 0.0;
      }
   }

   public double getCenterZ() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("centerZ");
         var1.setAccessible(true);
         return var1.getDouble(this.wrapped);
      } catch (Exception var2) {
         return 0.0;
      }
   }

   public long getTimeUntilTarget() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("timeUntilTarget");
         var1.setAccessible(true);
         return var1.getLong(this.wrapped);
      } catch (Exception var2) {
         return 0L;
      }
   }

   public int getWarningTime() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("warningTime");
         var1.setAccessible(true);
         return var1.getInt(this.wrapped);
      } catch (Exception var2) {
         return 0;
      }
   }

   public int getWarningDistance() {
      try {
         Field var1 = this.wrapped.getClass().getDeclaredField("warningDistance");
         var1.setAccessible(true);
         return var1.getInt(this.wrapped);
      } catch (Exception var2) {
         return 0;
      }
   }
}
