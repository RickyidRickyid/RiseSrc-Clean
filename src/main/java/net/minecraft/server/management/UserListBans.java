package net.minecraft.server.management;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class UserListBans extends UserList<GameProfile, UserListBansEntry> {
   public UserListBans(File var1) {
      super(var1);
   }

   @Override
   protected UserListEntry<GameProfile> y(JsonObject var1) {
      return new UserListBansEntry(var1);
   }

   public boolean o(GameProfile var1) {
      return this.u(var1);
   }

   @Override
   public String[] anp() {
      String[] var1 = new String[this.anr().size()];
      int var2 = 0;

      for (UserListBansEntry var4 : this.anr().values()) {
         var1[var2++] = var4.xq().getName();
      }

      return var1;
   }

   protected String p(GameProfile var1) {
      return var1.getId().toString();
   }

   public GameProfile fL(String var1) {
      for (UserListBansEntry var3 : this.anr().values()) {
         if (var1.equalsIgnoreCase(var3.xq().getName())) {
            return var3.xq();
         }
      }

      return null;
   }
}
