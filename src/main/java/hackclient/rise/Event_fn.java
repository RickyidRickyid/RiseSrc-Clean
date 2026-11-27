package hackclient.rise;

import lombok.Generated;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.item.ItemStack;

public final class Event_fn extends Event_dh {
   private boolean jW;
   private boolean fX;
   private ItemStack jX;
   private IBakedModel jY;

   @Generated
   public boolean dv() {
      return this.jW;
   }

   @Generated
   public boolean dw() {
      return this.fX;
   }

   @Generated
   public ItemStack bO() {
      return this.jX;
   }

   @Generated
   public IBakedModel dx() {
      return this.jY;
   }

   @Generated
   public void m(boolean var1) {
      this.jW = var1;
   }

   @Generated
   public void n(boolean var1) {
      this.fX = var1;
   }

   @Generated
   public void e(ItemStack var1) {
      this.jX = var1;
   }

   @Generated
   public void a(IBakedModel var1) {
      this.jY = var1;
   }

   @Generated
   public Event_fn(boolean var1, boolean var2, ItemStack var3, IBakedModel var4) {
      this.jW = var1;
      this.fX = var2;
      this.jX = var3;
      this.jY = var4;
   }
}
