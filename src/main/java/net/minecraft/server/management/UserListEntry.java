package net.minecraft.server.management;

import com.google.gson.JsonObject;

public class UserListEntry<T> {
   private final T dqv;

   public UserListEntry(T var1) {
      this.dqv = (T)var1;
   }

   protected UserListEntry(T var1, JsonObject var2) {
      this.dqv = (T)var1;
   }

   T xq() {
      return this.dqv;
   }

   boolean amR() {
      return false;
   }

   protected void x(JsonObject var1) {
   }
}
