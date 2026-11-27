package hackclient.rise;

import lombok.Generated;

public final class Event_ds extends Event_dh {
   private final int mouseX;
   private final int mouseY;
   private final int jd;

   @Generated
   public int cL() {
      return this.mouseX;
   }

   @Generated
   public int cM() {
      return this.mouseY;
   }

   @Generated
   public int cN() {
      return this.jd;
   }

   @Generated
   public Event_ds(int var1, int var2, int var3) {
      this.mouseX = var1;
      this.mouseY = var2;
      this.jd = var3;
   }
}
