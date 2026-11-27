package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptSlowDownEvent;
import lombok.Generated;

public class Event_en extends Event_dh {
   private float jA;
   private float jB;
   private boolean jC;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptSlowDownEvent(this);
   }

   @Generated
   public float getStrafeMultiplier() {
      return this.jA;
   }

   @Generated
   public float getForwardMultiplier() {
      return this.jB;
   }

   @Generated
   public boolean dc() {
      return this.jC;
   }

   @Generated
   public void setStrafeMultiplier(float var1) {
      this.jA = var1;
   }

   @Generated
   public void setForwardMultiplier(float var1) {
      this.jB = var1;
   }

   @Generated
   public void l(boolean var1) {
      this.jC = var1;
   }

   @Generated
   public Event_en(float var1, float var2, boolean var3) {
      this.jA = var1;
      this.jB = var2;
      this.jC = var3;
   }
}
