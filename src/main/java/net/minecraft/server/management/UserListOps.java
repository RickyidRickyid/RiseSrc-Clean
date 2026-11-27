package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class UserListOps extends UserList<GameProfile, UserListOpsEntry> {
   public UserListOps(File var1) {
      super(var1);
   }

   @Override
   protected UserListEntry<GameProfile> y(JsonObject var1) {
      return new UserListOpsEntry(var1);
   }

   @Override
   public String[] anp() {
      String[] var1 = new String[this.anr().size()];
      int var2 = 0;

      for (UserListOpsEntry var4 : this.anr().values()) {
         var1[var2++] = var4.xq().getName();
      }

      return var1;
   }

   public boolean q(GameProfile var1) {
      UserListOpsEntry var2 = this.r(var1);
      return var2 != null && var2.anu();
   }

   protected String p(GameProfile var1) {
      return var1.getId().toString();
   }

   public GameProfile fM(String var1) {
      for (UserListOpsEntry var3 : this.anr().values()) {
         if (var1.equalsIgnoreCase(var3.xq().getName())) {
            return var3.xq();
         }
      }

      return null;
   }
}
