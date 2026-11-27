package net.minecraft.client.audio;

public class SoundEventAccessor implements ISoundEventAccessor<SoundPoolEntry> {
   private final SoundPoolEntry bmt;
   private final int bmu;

   SoundEventAccessor(SoundPoolEntry var1, int var2) {
      this.bmt = var1;
      this.bmu = var2;
   }

   @Override
   public int CX() {
      return this.bmu;
   }

   public SoundPoolEntry Di() {
      return new SoundPoolEntry(this.bmt);
   }
}
