package net.minecraft.client.audio;

import paulscode.sound.SoundSystemLogger;

class SoundManager$1 extends SoundSystemLogger {
   SoundManager$1(SoundManager var1) {
   }

   public void message(String var1, int var2) {
      if (!var1.isEmpty()) {
         SoundManager.bmW.info(var1);
      }
   }

   public void importantMessage(String var1, int var2) {
      if (!var1.isEmpty()) {
         SoundManager.bmW.warn(var1);
      }
   }

   public void errorMessage(String var1, String var2, int var3) {
      if (!var2.isEmpty()) {
         SoundManager.bmW.error("Error in class '" + var1 + "'");
         SoundManager.bmW.error(var2);
      }
   }
}
