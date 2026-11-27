package net.minecraft.block;

public class Block$SoundType {
   public final String aWl;
   public final float aWm;
   public final float aWn;

   public Block$SoundType(String var1, float var2, float var3) {
      this.aWl = var1;
      this.aWm = var2;
      this.aWn = var3;
   }

   public float getVolume() {
      return this.aWm;
   }

   public float yG() {
      return this.aWn;
   }

   public String yC() {
      return "dig." + this.aWl;
   }

   public String yE() {
      return "step." + this.aWl;
   }

   public String yD() {
      return this.yC();
   }
}
