package hackclient.rise;

import lombok.Generated;
import net.minecraft.world.World;

public final class Event_ev extends Event_dh {
   private net.minecraft.client.entity.c jM;
   private World jH;
   private net.minecraft.util.b jJ;

   public Event_ev(net.minecraft.client.entity.c var1, World var2, net.minecraft.util.b var3) {
      this.jM = var1;
      this.jH = var2;
      this.jJ = var3;
   }

   @Generated
   public net.minecraft.client.entity.c dk() {
      return this.jM;
   }

   @Generated
   public World df() {
      return this.jH;
   }

   @Generated
   public net.minecraft.util.b dh() {
      return this.jJ;
   }

   @Generated
   public void a(net.minecraft.client.entity.c var1) {
      this.jM = var1;
   }

   @Generated
   public void b(World var1) {
      this.jH = var1;
   }

   @Generated
   public void a(net.minecraft.util.b var1) {
      this.jJ = var1;
   }
}
