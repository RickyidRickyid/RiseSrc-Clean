package net.minecraft.client.audio;

public enum SoundList$SoundEntry$Type {
   bmR("file"),
   bmS("event");

   private final String bmT;

   private SoundList$SoundEntry$Type(String var3) {
      this.bmT = var3;
   }

   public static SoundList$SoundEntry$Type cG(String var0) {
      for (SoundList$SoundEntry$Type var4 : values()) {
         if (var4.bmT.equals(var0)) {
            return var4;
         }
      }

      return null;
   }
}
