package net.optifine.render;

public class f {
   private boolean enabled;
   private int bOB;
   private int bOC;
   private int bOD;
   private int bOE;

   public f() {
      this(false, 1, 0);
   }

   public f(boolean var1) {
      this(var1, 1, 0);
   }

   public f(boolean var1, int var2, int var3, int var4, int var5) {
      this.enabled = var1;
      this.bOB = var2;
      this.bOC = var3;
      this.bOD = var4;
      this.bOE = var5;
   }

   public f(boolean var1, int var2, int var3) {
      this(var1, var2, var3, var2, var3);
   }

   public void a(boolean var1, int var2, int var3, int var4, int var5) {
      this.enabled = var1;
      this.bOB = var2;
      this.bOC = var3;
      this.bOD = var4;
      this.bOE = var5;
   }

   public void d(f var1) {
      this.enabled = var1.enabled;
      this.bOB = var1.bOB;
      this.bOC = var1.bOC;
      this.bOD = var1.bOD;
      this.bOE = var1.bOE;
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

   public void bK(int var1, int var2) {
      this.bOB = var1;
      this.bOC = var2;
      this.bOD = var1;
      this.bOE = var2;
   }

   public void J(int var1, int var2, int var3, int var4) {
      this.bOB = var1;
      this.bOC = var2;
      this.bOD = var3;
      this.bOE = var4;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public int aEC() {
      return this.bOB;
   }

   public int aED() {
      return this.bOC;
   }

   public int aEE() {
      return this.bOD;
   }

   public int aEF() {
      return this.bOE;
   }

   public boolean aEG() {
      return this.bOB != this.bOD || this.bOC != this.bOE;
   }

   @Override
   public String toString() {
      return "enabled: " + this.enabled + ", src: " + this.bOB + ", dst: " + this.bOC + ", srcAlpha: " + this.bOD + ", dstAlpha: " + this.bOE;
   }
}
