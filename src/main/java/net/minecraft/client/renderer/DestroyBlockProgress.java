package net.minecraft.client.renderer;

import net.minecraft.util.b;

public class DestroyBlockProgress {
   private final int bMg;
   private final b bMh;
   private int bMi;
   private int bMj;

   public DestroyBlockProgress(int var1, b var2) {
      this.bMg = var1;
      this.bMh = var2;
   }

   public b yY() {
      return this.bMh;
   }

   public void cy(int var1) {
      if (var1 > 10) {
         var1 = 10;
      }

      this.bMi = var1;
   }

   public int JM() {
      return this.bMi;
   }

   public void cz(int var1) {
      this.bMj = var1;
   }

   public int JN() {
      return this.bMj;
   }
}
