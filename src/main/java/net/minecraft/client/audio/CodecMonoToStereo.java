package net.minecraft.client.audio;

import javax.sound.sampled.AudioFormat;
import paulscode.sound.SoundBuffer;
import paulscode.sound.codecs.CodecJOrbis;

public class CodecMonoToStereo extends CodecJOrbis {
   private static final String blx = System.getProperty("os.name").toLowerCase();
   private static final boolean bly = blx.contains("mac") || blx.contains("darwin");
   private AudioFormat blz = null;

   public SoundBuffer read() {
      SoundBuffer var1 = super.read();
      if (var1 != null && bly) {
         AudioFormat var2 = super.getAudioFormat();
         return var2 != null && var2.getChannels() == 1 ? this.a(var1, var2) : var1;
      } else {
         return var1;
      }
   }

   public SoundBuffer readAll() {
      SoundBuffer var1 = super.readAll();
      if (var1 != null && bly) {
         AudioFormat var2 = super.getAudioFormat();
         return var2 != null && var2.getChannels() == 1 ? this.a(var1, var2) : var1;
      } else {
         return var1;
      }
   }

   public AudioFormat getAudioFormat() {
      return this.blz != null ? this.blz : super.getAudioFormat();
   }

   private SoundBuffer a(SoundBuffer var1, AudioFormat var2) {
      byte[] var3 = var1.audioData;
      int var4 = var2.getSampleSizeInBits() / 8;
      byte[] var5 = new byte[var3.length * 2];
      int var6 = 0;

      for (int var7 = 0; var6 < var3.length; var6 += var4) {
         for (int var8 = 0; var8 < var4 && var6 + var8 < var3.length; var8++) {
            var5[var7++] = var3[var6 + var8];
         }

         for (int var10 = 0; var10 < var4 && var6 + var10 < var3.length; var10++) {
            var5[var7++] = var3[var6 + var10];
         }
      }

      AudioFormat var9 = new AudioFormat(
         var2.getEncoding(), var2.getSampleRate(), var2.getSampleSizeInBits(), 2, var2.getFrameSize() * 2, var2.getFrameRate(), var2.isBigEndian()
      );
      this.blz = var9;
      return new SoundBuffer(var5, var9);
   }

   public void reverseByteOrder(boolean var1) {
      super.reverseByteOrder(var1);
   }
}
