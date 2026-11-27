package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptMoveEvent;
import lombok.Generated;

public final class Event_fa extends Event_dh {
   private double gW;
   private double gX;
   private double gY;

   @Override
   public ScriptEvent<?> cG() {
      return new ScriptMoveEvent(this);
   }

   @Generated
   public double getPosX() {
      return this.gW;
   }

   @Generated
   public double getPosY() {
      return this.gX;
   }

   @Generated
   public double getPosZ() {
      return this.gY;
   }

   @Generated
   public void setPosX(double var1) {
      this.gW = var1;
   }

   @Generated
   public void setPosY(double var1) {
      this.gX = var1;
   }

   @Generated
   public void setPosZ(double var1) {
      this.gY = var1;
   }

   @Generated
   public Event_fa(double var1, double var3, double var5) {
      this.gW = var1;
      this.gX = var3;
      this.gY = var5;
   }
}
