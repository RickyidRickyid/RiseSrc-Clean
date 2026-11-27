package hackclient.rise;

import io.netty.buffer.ByteBuf;
import lombok.Generated;

public final class Event_fk extends Event_dh {
   private ByteBuf jV;
   private int id;

   @Generated
   public ByteBuf du() {
      return this.jV;
   }

   @Generated
   public int getId() {
      return this.id;
   }

   @Generated
   public void a(ByteBuf var1) {
      this.jV = var1;
   }

   @Generated
   public void k(int var1) {
      this.id = var1;
   }

   @Generated
   public Event_fk(ByteBuf var1, int var2) {
      this.jV = var1;
      this.id = var2;
   }
}
