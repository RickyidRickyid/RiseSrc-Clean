package net.minecraft.client.audio;

import java.util.Random;
import net.minecraft.client.d;
import net.minecraft.util.bi;
import net.minecraft.util.bt;

public class MusicTicker implements bi {
   private final Random blJ = new Random();
   private final d blK;
   private ISound blL;
   private int blM = 100;

   public MusicTicker(d var1) {
      this.blK = var1;
   }

   @Override
   public void jR() {
      MusicTicker$MusicType var1 = this.blK.Ck();
      if (this.blL != null) {
         if (!var1.Db().equals(this.blL.CO())) {
            this.blK.Cj().b(this.blL);
            this.blM = bt.b(this.blJ, 0, var1.Dc() / 2);
         }

         if (!this.blK.Cj().c(this.blL)) {
            this.blL = null;
            this.blM = Math.min(bt.b(this.blJ, var1.Dc(), var1.Dd()), this.blM);
         }
      }

      if (this.blL == null && this.blM-- <= 0) {
         this.a(var1);
      }
   }

   public void a(MusicTicker$MusicType var1) {
      this.blL = PositionedSoundRecord.c(var1.Db());
      this.blK.Cj().a(this.blL);
      this.blM = Integer.MAX_VALUE;
   }

   public void Da() {
      if (this.blL != null) {
         this.blK.Cj().b(this.blL);
         this.blL = null;
         this.blM = 0;
      }
   }
}
