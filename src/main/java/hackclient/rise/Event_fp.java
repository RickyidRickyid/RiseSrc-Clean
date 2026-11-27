package hackclient.rise;

import lombok.Generated;
import net.minecraft.client.gui.ScaledResolution;

public final class Event_fp implements Event {
   private final ScaledResolution ka;
   private final float kb;

   @Generated
   public ScaledResolution dz() {
      return this.ka;
   }

   @Generated
   public float getPartialTicks() {
      return this.kb;
   }

   @Generated
   public Event_fp(ScaledResolution var1, float var2) {
      this.ka = var1;
      this.kb = var2;
   }
}
