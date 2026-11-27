package net.minecraft.client.gui;

import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler;

class av extends GuiButton {
   av(au var1, int var2, int var3, int var4, int var5, int var6, String var7) {
      super(var2, var3, var4, var5, var6, var7);
   }

   @Override
   public void playPressSound(SoundHandler var1) {
      SoundEventAccessorComposite var2 = var1.a(SoundCategory.bml, SoundCategory.bmj, SoundCategory.bmk, SoundCategory.bmm, SoundCategory.bmi);
      if (var2 != null) {
         var1.a(PositionedSoundRecord.a(var2.Dj(), 0.5F));
      }
   }
}
