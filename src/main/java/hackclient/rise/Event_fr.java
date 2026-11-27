package hackclient.rise;

import lombok.Generated;
import net.minecraft.item.ItemStack;

public final class Event_fr implements Event {
   private final ItemStack kd;
   private int ke;

   @Generated
   public ItemStack bO() {
      return this.kd;
   }

   @Generated
   public int dB() {
      return this.ke;
   }

   @Generated
   public void l(int var1) {
      this.ke = var1;
   }

   @Generated
   public Event_fr(ItemStack var1, int var2) {
      this.kd = var1;
      this.ke = var2;
   }
}
