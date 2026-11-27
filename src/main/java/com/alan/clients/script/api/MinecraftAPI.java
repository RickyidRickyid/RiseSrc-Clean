package com.alan.clients.script.api;

import net.minecraft.client.d;

public class MinecraftAPI extends API {
   public int getDisplayWidth() {
      return MC.bjX;
   }

   public int getDisplayHeight() {
      return MC.bjY;
   }

   public float getTimerSpeed() {
      return MC.BY().dDF;
   }

   public void setTimerSpeed(float var1) {
      MC.BY().dDF = var1;
   }

   public float getPartialTicks() {
      return MC.bka.dDG;
   }

   public float getRenderPartialTicks() {
      return MC.bka.caw;
   }

   public int getFPS() {
      return d.Cu();
   }
}
