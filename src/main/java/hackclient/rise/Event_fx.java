package hackclient.rise;

import lombok.Generated;
import net.minecraft.item.ItemStack;

public final class Event_fx extends Event_dh {
   private net.minecraft.item.a km;
   private boolean jC;
   private float kn;
   private float kb;
   private float ko;
   private ItemStack kp;

   @Generated
   public net.minecraft.item.a dF() {
      return this.km;
   }

   @Generated
   public boolean dc() {
      return this.jC;
   }

   @Generated
   public float dG() {
      return this.kn;
   }

   @Generated
   public float getPartialTicks() {
      return this.kb;
   }

   @Generated
   public float dH() {
      return this.ko;
   }

   @Generated
   public ItemStack dI() {
      return this.kp;
   }

   @Generated
   public void a(net.minecraft.item.a var1) {
      this.km = var1;
   }

   @Generated
   public void l(boolean var1) {
      this.jC = var1;
   }

   @Generated
   public void d(float var1) {
      this.kn = var1;
   }

   @Generated
   public void e(float var1) {
      this.kb = var1;
   }

   @Generated
   public void f(float var1) {
      this.ko = var1;
   }

   @Generated
   public void f(ItemStack var1) {
      this.kp = var1;
   }

   @Generated
   public Event_fx(net.minecraft.item.a var1, boolean var2, float var3, float var4, float var5, ItemStack var6) {
      this.km = var1;
      this.jC = var2;
      this.kn = var3;
      this.kb = var4;
      this.ko = var5;
      this.kp = var6;
   }
}
