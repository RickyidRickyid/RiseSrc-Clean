package net.optifine.render;

public class e {
   private boolean enabled;
   private int bOy;
   private float bOz;

   public e() {
      this(false, 519, 0.0F);
   }

   public e(boolean var1) {
      this(var1, 519, 0.0F);
   }

   public e(boolean var1, int var2, float var3) {
      this.enabled = var1;
      this.bOy = var2;
      this.bOz = var3;
   }

   public void a(boolean var1, int var2, float var3) {
      this.enabled = var1;
      this.bOy = var2;
      this.bOz = var3;
   }

   public void d(e var1) {
      this.enabled = var1.enabled;
      this.bOy = var1.bOy;
      this.bOz = var1.bOz;
   }

   public void j(int var1, float var2) {
      this.bOy = var1;
      this.bOz = var2;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public void KS() {
      this.enabled = true;
   }

   public void KR() {
      this.enabled = false;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public int aEA() {
      return this.bOy;
   }

   public float aEB() {
      return this.bOz;
   }

   @Override
   public String toString() {
      return "enabled: " + this.enabled + ", func: " + this.bOy + ", ref: " + this.bOz;
   }
}
