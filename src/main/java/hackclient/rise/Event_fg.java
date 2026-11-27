package hackclient.rise;

import net.minecraft.entity.player.EntityPlayer;

public final class Event_fg extends Event_dh {
   private final EntityPlayer jR;
   private final net.minecraft.client.model.f jS;

   public Event_fg(EntityPlayer var1, net.minecraft.client.model.f var2) {
      this.jR = var1;
      this.jS = var2;
   }

   public EntityPlayer dq() {
      return this.jR;
   }

   public net.minecraft.client.model.f dr() {
      return this.jS;
   }
}
