package hackclient.rise;

import com.alan.clients.script.api.wrapper.impl.event.ScriptEvent;
import com.alan.clients.script.api.wrapper.impl.event.impl.ScriptStrafeEvent;
import lombok.Generated;

public final class Event_ep extends Event_dh implements aeh {
   private float jp;
   private float jq;
   private float jD;
   private float gZ;

   public void setSpeed(double var1, double var3) {
      this.setFriction((float)(this.getForward() != 0.0F && this.getStrafe() != 0.0F ? var1 * 0.98F : var1));
      aHu.bki.uf *= var3;
      aHu.bki.uh *= var3;
   }

   public void setSpeed(double var1) {
      this.setFriction((float)(this.getForward() != 0.0F && this.getStrafe() != 0.0F ? var1 * 0.98F : var1));
      ait.stop();
   }

   @Override
   public ScriptEvent<? extends Event> cG() {
      return new ScriptStrafeEvent(this);
   }

   @Generated
   public float getForward() {
      return this.jp;
   }

   @Generated
   public float getStrafe() {
      return this.jq;
   }

   @Generated
   public float getFriction() {
      return this.jD;
   }

   @Generated
   public float getYaw() {
      return this.gZ;
   }

   @Generated
   public void setForward(float var1) {
      this.jp = var1;
   }

   @Generated
   public void setStrafe(float var1) {
      this.jq = var1;
   }

   @Generated
   public void setFriction(float var1) {
      this.jD = var1;
   }

   @Generated
   public void setYaw(float var1) {
      this.gZ = var1;
   }

   @Generated
   public Event_ep(float var1, float var2, float var3, float var4) {
      this.jp = var1;
      this.jq = var2;
      this.jD = var3;
      this.gZ = var4;
   }
}
