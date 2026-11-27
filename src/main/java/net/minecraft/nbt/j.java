package net.minecraft.nbt;

public class j {
   public static final j dbC = new k(0L);
   private final long dbD;
   private long dbE;

   public j(long var1) {
      this.dbD = var1;
   }

   public void v(long var1) {
      this.dbE += var1 / 8L;
      if (this.dbE > this.dbD) {
         throw new RuntimeException("Tried to read NBT tag that was too big; tried to allocate: " + this.dbE + "bytes where max allowed: " + this.dbD);
      }
   }
}
