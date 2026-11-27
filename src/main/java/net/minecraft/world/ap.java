package net.minecraft.world;

public class ap {
   public static final ap[] dHS = new ap[16];
   public static final ap dHT = new ap(0, "default", 1).axz();
   public static final ap dHU = new ap(1, "flat");
   public static final ap dHV = new ap(2, "largeBiomes");
   public static final ap dHW = new ap(3, "amplified").axD();
   public static final ap dHX = new ap(4, "customized");
   public static final ap dHY = new ap(5, "debug_all_block_states");
   public static final ap dHZ = new ap(8, "default_1_1", 0).cw(false);
   private final int dIa;
   private final String dIb;
   private final int dIc;
   private boolean dId;
   private boolean dIe;
   private boolean dIf;

   private ap(int var1, String var2) {
      this(var1, var2, 0);
   }

   private ap(int var1, String var2, int var3) {
      this.dIb = var2;
      this.dIc = var3;
      this.dId = true;
      this.dIa = var1;
      dHS[var1] = this;
   }

   public String axu() {
      return this.dIb;
   }

   public String axv() {
      return "generator." + this.dIb;
   }

   public String axw() {
      return this.axv() + ".info";
   }

   public int axx() {
      return this.dIc;
   }

   public ap ij(int var1) {
      return this == dHT && var1 == 0 ? dHZ : this;
   }

   private ap cw(boolean var1) {
      this.dId = var1;
      return this;
   }

   public boolean axy() {
      return this.dId;
   }

   private ap axz() {
      this.dIe = true;
      return this;
   }

   public boolean axA() {
      return this.dIe;
   }

   public static ap gF(String var0) {
      for (int var1 = 0; var1 < dHS.length; var1++) {
         if (dHS[var1] != null && dHS[var1].dIb.equalsIgnoreCase(var0)) {
            return dHS[var1];
         }
      }

      return null;
   }

   public int axB() {
      return this.dIa;
   }

   public boolean axC() {
      return this.dIf;
   }

   private ap axD() {
      this.dIf = true;
      return this;
   }
}
