package hackclient.rise;

import lombok.Generated;

public final class ChatInputEvent implements Event {
   public String dx;
   public int dy;

   @Generated
   public String getIp() {
      return this.dx;
   }

   @Generated
   public int getPort() {
      return this.dy;
   }

   @Generated
   public ChatInputEvent(String var1, int var2) {
      this.dx = var1;
      this.dy = var2;
   }
}
