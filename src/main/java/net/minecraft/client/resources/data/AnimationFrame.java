package net.minecraft.client.resources.data;

public class AnimationFrame {
   private final int chS;
   private final int chT;

   public AnimationFrame(int var1) {
      this(var1, -1);
   }

   public AnimationFrame(int var1, int var2) {
      this.chS = var1;
      this.chT = var2;
   }

   public boolean QH() {
      return this.chT == -1;
   }

   public int QI() {
      return this.chT;
   }

   public int QJ() {
      return this.chS;
   }
}
