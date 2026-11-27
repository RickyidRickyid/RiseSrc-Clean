package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptPacketSendEvent;
import lombok.Generated;
import net.minecraft.network.Packet;

public final class Event_fj extends Event_dh {
   private Packet<?> jT;
   private net.minecraft.network.r jU;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptPacketSendEvent(this);
   }

   @Generated
   public Packet<?> ds() {
      return this.jT;
   }

   @Generated
   public net.minecraft.network.r dt() {
      return this.jU;
   }

   @Generated
   public void e(Packet<?> var1) {
      this.jT = var1;
   }

   @Generated
   public void a(net.minecraft.network.r var1) {
      this.jU = var1;
   }

   @Generated
   public Event_fj(Packet<?> var1, net.minecraft.network.r var2) {
      this.jT = var1;
      this.jU = var2;
   }
}
