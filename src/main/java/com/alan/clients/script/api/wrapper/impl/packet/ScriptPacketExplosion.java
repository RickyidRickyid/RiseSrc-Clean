package com.alan.clients.script.api.wrapper.impl.packet;

import java.lang.reflect.Field;
import net.minecraft.network.play.server.ar;

public class ScriptPacketExplosion extends ScriptPacket<ar> {
   public ScriptPacketExplosion(ar var1) {
      super(var1);
   }

   public double getX() {
      return this.wrapped.getX();
   }

   public double getY() {
      return this.wrapped.getY();
   }

   public double getZ() {
      return this.wrapped.getZ();
   }

   public float getStrength() {
      return this.wrapped.getStrength();
   }

   public float getPlayerMotionX() {
      return this.wrapped.ahY();
   }

   public float getPlayerMotionY() {
      return this.wrapped.ahZ();
   }

   public float getPlayerMotionZ() {
      return this.wrapped.aia();
   }

   public void setPlayerMotionX(float var1) {
      try {
         Field var2 = this.wrapped.getClass().getDeclaredField("field_149153_g");
         var2.setAccessible(true);
         var2.setFloat(this.wrapped, var1);
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public void setPlayerMotionY(float var1) {
      try {
         Field var2 = this.wrapped.getClass().getDeclaredField("field_149152_f");
         var2.setAccessible(true);
         var2.setFloat(this.wrapped, var1);
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public void setPlayerMotionZ(float var1) {
      try {
         Field var2 = this.wrapped.getClass().getDeclaredField("field_149159_h");
         var2.setAccessible(true);
         var2.setFloat(this.wrapped, var1);
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }
}
