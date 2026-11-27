package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptHitSlowDownEvent;
import lombok.Generated;

public final class Event_ed extends Event_dh {
   public double jt;
   public boolean jk;

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptHitSlowDownEvent(this);
   }

   @Generated
   public double getSlowDown() {
      return this.jt;
   }

   @Generated
   public boolean isSprint() {
      return this.jk;
   }

   @Generated
   public void setSlowDown(double var1) {
      this.jt = var1;
   }

   @Generated
   public void setSprint(boolean var1) {
      this.jk = var1;
   }

   @Generated
   public Event_ed(double var1, boolean var3) {
      this.jt = var1;
      this.jk = var3;
   }
}
