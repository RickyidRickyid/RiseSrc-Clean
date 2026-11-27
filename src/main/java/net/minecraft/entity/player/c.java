package net.minecraft.entity.player;

public enum c {
   cLX(0, "options.chat.visibility.full"),
   cLY(1, "options.chat.visibility.system"),
   cLZ(2, "options.chat.visibility.hidden");

   private static final c[] cMa = new c[values().length];
   private final int cMb;
   private final String cMc;

   private c(int var3, String var4) {
      this.cMb = var3;
      this.cMc = var4;
   }

   public int acQ() {
      return this.cMb;
   }

   public static c fH(int var0) {
      return cMa[var0 % cMa.length];
   }

   public String acR() {
      return this.cMc;
   }

   static {
      for (c var3 : values()) {
         cMa[var3.cMb] = var3;
      }
   }
}
