package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptJumpEvent;
import lombok.Generated;

public class Event_ee extends Event_dh {
   private float ju;
   private float gZ;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptJumpEvent(this);
   }

   @Generated
   public float getJumpMotion() {
      return this.ju;
   }

   @Generated
   public float getYaw() {
      return this.gZ;
   }

   @Generated
   public void setJumpMotion(float var1) {
      this.ju = var1;
   }

   @Generated
   public void setYaw(float var1) {
      this.gZ = var1;
   }

   @Generated
   public Event_ee(float var1, float var2) {
      this.ju = var1;
      this.gZ = var2;
   }
}
