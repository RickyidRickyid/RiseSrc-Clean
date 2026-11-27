package net.minecraft.world;

public final class an {
   private final long dHF;
   private final ao dHG;
   private final boolean dHH;
   private final boolean dHI;
   private final ap dHJ;
   private boolean dHK;
   private boolean dHL;
   private String dop = "";

   public an(long var1, ao var3, boolean var4, boolean var5, ap var6) {
      this.dHF = var1;
      this.dHG = var3;
      this.dHH = var4;
      this.dHI = var5;
      this.dHJ = var6;
   }

   public an(net.minecraft.world.storage.o var1) {
      this(var1.awp(), var1.IR(), var1.axn(), var1.aAh(), var1.axo());
   }

   public an axj() {
      this.dHL = true;
      return this;
   }

   public an axk() {
      this.dHK = true;
      return this;
   }

   public an gD(String var1) {
      this.dop = var1;
      return this;
   }

   public boolean axl() {
      return this.dHL;
   }

   public long awp() {
      return this.dHF;
   }

   public ao IR() {
      return this.dHG;
   }

   public boolean axm() {
      return this.dHI;
   }

   public boolean axn() {
      return this.dHH;
   }

   public ap axo() {
      return this.dHJ;
   }

   public boolean axp() {
      return this.dHK;
   }

   public static ao ih(int var0) {
      return ao.ii(var0);
   }

   public String alZ() {
      return this.dop;
   }
}
