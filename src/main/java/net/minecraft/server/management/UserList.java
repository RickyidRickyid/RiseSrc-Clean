package net.minecraft.server.management;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserList<K, V extends UserListEntry<K>> {
   protected static final Logger dqo = LogManager.getLogger();
   protected final Gson dqp;
   private final File dqq;
   private final Map<String, V> dqr = Maps.newHashMap();
   private boolean dqs = true;
   private static final ParameterizedType dqt = new UserList$1();

   public UserList(File var1) {
      this.dqq = var1;
      GsonBuilder var2 = new GsonBuilder().setPrettyPrinting();
      var2.registerTypeHierarchyAdapter(UserListEntry.class, new UserList$Serializer(this));
      this.dqp = var2.create();
   }

   public boolean ano() {
      return this.dqs;
   }

   public void cp(boolean var1) {
      this.dqs = var1;
   }

   public void a(V var1) {
      this.dqr.put(this.t((K)var1.xq()), (V)var1);

      try {
         this.ans();
      } catch (IOException var3) {
         dqo.warn("Could not save the list after adding a user.", (Throwable)var3);
      }
   }

   public V r(K var1) {
      this.anq();
      return this.dqr.get(this.t((K)var1));
   }

   public void s(K var1) {
      this.dqr.remove(this.t((K)var1));

      try {
         this.ans();
      } catch (IOException var3) {
         dqo.warn("Could not save the list after removing a user.", (Throwable)var3);
      }
   }

   public String[] anp() {
      return this.dqr.keySet().toArray(new String[this.dqr.size()]);
   }

   protected String t(K var1) {
      return var1.toString();
   }

   protected boolean u(K var1) {
      return this.dqr.containsKey(this.t((K)var1));
   }

   private void anq() {
      ArrayList var1 = Lists.newArrayList();

      for (UserListEntry var3 : this.dqr.values()) {
         if (var3.amR()) {
            var1.add(var3.xq());
         }
      }

      for (Object var5 : var1) {
         this.dqr.remove(var5);
      }
   }

   protected UserListEntry<K> y(JsonObject var1) {
      return new UserListEntry<>(null, var1);
   }

   protected Map<String, V> anr() {
      return this.dqr;
   }

   public void ans() {
      Collection var1 = this.dqr.values();
      String var2 = this.dqp.toJson(var1);
      BufferedWriter var3 = null;

      try {
         var3 = Files.newWriter(this.dqq, Charsets.UTF_8);
         var3.write(var2);
      } finally {
         IOUtils.closeQuietly(var3);
      }
   }
}
