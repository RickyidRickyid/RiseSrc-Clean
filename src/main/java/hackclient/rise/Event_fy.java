package hackclient.rise;

import net.minecraft.entity.EntityLivingBase;

public final class Event_fy implements Event {
   private final EntityLivingBase kq;
   private Runnable kr;
   private Runnable ks;

   public Event_fy(EntityLivingBase var1, Runnable var2, Runnable var3) {
      this.kq = var1;
      this.kr = var2;
      this.ks = var3;
   }

   public EntityLivingBase dJ() {
      return this.kq;
   }

   public Runnable dK() {
      return this.kr;
   }

   public Runnable dL() {
      return this.ks;
   }

   public void a(Runnable var1) {
      this.kr = var1;
   }

   public void b(Runnable var1) {
      this.ks = var1;
   }
}
