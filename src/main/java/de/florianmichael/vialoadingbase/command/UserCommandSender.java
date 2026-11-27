package de.florianmichael.vialoadingbase.command;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.UUID;

public class UserCommandSender implements ViaCommandSender {
   private final UserConnection user;

   public UserCommandSender(UserConnection var1) {
      this.user = var1;
   }

   public boolean hasPermission(String var1) {
      return false;
   }

   public void sendMessage(String var1) {
      Via.getPlatform().sendMessage(this.user, var1);
   }

   public UUID getUUID() {
      return this.user.getProtocolInfo().getUuid();
   }

   public String getName() {
      return this.user.getProtocolInfo().getUsername();
   }
}
