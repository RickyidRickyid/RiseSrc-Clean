package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.util.ResourceLocation;

public class SoundEventAccessorComposite implements ISoundEventAccessor<SoundPoolEntry> {
   private final List<ISoundEventAccessor<SoundPoolEntry>> bmv = Lists.newArrayList();
   private final Random bmw = new Random();
   private final ResourceLocation bmx;
   private final SoundCategory bmy;
   private final double bmz;
   private final double bmA;

   public SoundEventAccessorComposite(ResourceLocation var1, double var2, double var4, SoundCategory var6) {
      this.bmx = var1;
      this.bmA = var4;
      this.bmz = var2;
      this.bmy = var6;
   }

   @Override
   public int CX() {
      int var1 = 0;

      for (ISoundEventAccessor var3 : this.bmv) {
         var1 += var3.CX();
      }

      return var1;
   }

   public SoundPoolEntry Di() {
      int var1 = this.CX();
      if (!this.bmv.isEmpty() && var1 != 0) {
         int var2 = this.bmw.nextInt(var1);

         for (ISoundEventAccessor var4 : this.bmv) {
            var2 -= var4.CX();
            if (var2 < 0) {
               SoundPoolEntry var5 = (SoundPoolEntry)var4.CY();
               var5.ak(var5.ax() * this.bmz);
               var5.al(var5.DH() * this.bmA);
               return var5;
            }
         }

         return SoundHandler.bmE;
      } else {
         return SoundHandler.bmE;
      }
   }

   public void a(ISoundEventAccessor<SoundPoolEntry> var1) {
      this.bmv.add(var1);
   }

   public ResourceLocation Dj() {
      return this.bmx;
   }

   public SoundCategory Dk() {
      return this.bmy;
   }
}
