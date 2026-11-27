package net.minecraft.client.entity;

public record d(boolean boc, boolean bod, boolean boe, boolean bof, boolean bog, boolean boh, boolean boi) {
   public d(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      this.boc = var1;
      this.bod = var2;
      this.boe = var3;
      this.bof = var4;
      this.bog = var5;
      this.boh = var6;
      this.boi = var7;
   }

   public byte Eq() {
      byte var1 = 0;
      if (this.boc) {
         var1 = (byte)(var1 | 1);
      }

      if (this.bod) {
         var1 = (byte)(var1 | 2);
      }

      if (this.boe) {
         var1 = (byte)(var1 | 4);
      }

      if (this.bof) {
         var1 = (byte)(var1 | 8);
      }

      if (this.bog) {
         var1 = (byte)(var1 | 16);
      }

      if (this.boh) {
         var1 = (byte)(var1 | 32);
      }

      if (this.boi) {
         var1 = (byte)(var1 | 64);
      }

      return var1;
   }

   public boolean Er() {
      return this.boc;
   }

   public boolean Es() {
      return this.bod;
   }

   public boolean Et() {
      return this.boe;
   }

   public boolean Eu() {
      return this.bof;
   }

   public boolean Ev() {
      return this.bog;
   }

   public boolean Ew() {
      return this.boh;
   }

   public boolean Ex() {
      return this.boi;
   }
}
