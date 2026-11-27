package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

class SoundHandler$2 implements ISoundEventAccessor<SoundPoolEntry> {
   final ResourceLocation bmI;

   SoundHandler$2(SoundHandler var1, String var2, SoundList$SoundEntry var3) {
      this.bmL = var1;
      this.bmJ = var2;
      this.bmK = var3;
      this.bmI = new ResourceLocation(this.bmJ, this.bmK.Dr());
   }

   @Override
   public int CX() {
      SoundEventAccessorComposite var1 = this.bmL.bmF.w(this.bmI);
      return var1 == null ? 0 : var1.CX();
   }

   public SoundPoolEntry Di() {
      SoundEventAccessorComposite var1 = this.bmL.bmF.w(this.bmI);
      return var1 == null ? SoundHandler.bmE : var1.Di();
   }
}
