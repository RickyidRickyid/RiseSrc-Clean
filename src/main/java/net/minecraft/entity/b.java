package net.minecraft.entity;

public class b {
   private final int cuO;
   private final int cuP;
   private Object cuQ;
   boolean cuR;

   public b(int var1, int var2, Object var3) {
      this.cuP = var2;
      this.cuQ = var3;
      this.cuO = var1;
      this.cuR = true;
   }

   public int TX() {
      return this.cuP;
   }

   public void q(Object var1) {
      this.cuQ = var1;
   }

   public Object TY() {
      return this.cuQ;
   }

   public int getObjectType() {
      return this.cuO;
   }

   public boolean TZ() {
      return this.cuR;
   }

   public void aD(boolean var1) {
      this.cuR = var1;
   }
}
