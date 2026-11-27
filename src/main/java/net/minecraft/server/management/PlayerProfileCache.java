package net.minecraft.server.management;

import com.google.common.base.Charsets;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;

public class PlayerProfileCache {
   public static final SimpleDateFormat dpB = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
   private final Map<String, PlayerProfileCache$ProfileEntry> dpC = Maps.newHashMap();
   private final Map<UUID, PlayerProfileCache$ProfileEntry> dpD = Maps.newHashMap();
   private final LinkedList<GameProfile> dpE = Lists.newLinkedList();
   private final MinecraftServer dpF;
   protected final Gson dpG;
   private final File dpH;
   private static final ParameterizedType dpI = new PlayerProfileCache$1();

   public PlayerProfileCache(MinecraftServer var1, File var2) {
      this.dpF = var1;
      this.dpH = var2;
      GsonBuilder var3 = new GsonBuilder();
      var3.registerTypeHierarchyAdapter(PlayerProfileCache$ProfileEntry.class, new PlayerProfileCache$Serializer(this));
      this.dpG = var3.create();
      this.load();
   }

   private static GameProfile a(MinecraftServer var0, String var1) {
      GameProfile[] var2 = new GameProfile[1];
      PlayerProfileCache$2 var3 = new PlayerProfileCache$2(var2);
      var0.amD().findProfilesByNames(new String[]{var1}, Agent.MINECRAFT, var3);
      if (!var0.amg() && var2[0] == null) {
         UUID var4 = EntityPlayer.e(new GameProfile(null, var1));
         GameProfile var5 = new GameProfile(var4, var1);
         var3.onProfileLookupSucceeded(var5);
      }

      return var2[0];
   }

   public void f(GameProfile var1) {
      this.a(var1, null);
   }

   private void a(GameProfile var1, Date var2) {
      UUID var3 = var1.getId();
      if (var2 == null) {
         Calendar var4 = Calendar.getInstance();
         var4.setTime(new Date());
         var4.add(2, 1);
         var2 = var4.getTime();
      }

      String var7 = var1.getName().toLowerCase(Locale.ROOT);
      PlayerProfileCache$ProfileEntry var5 = new PlayerProfileCache$ProfileEntry(this, var1, var2);
      if (this.dpD.containsKey(var3)) {
         PlayerProfileCache$ProfileEntry var6 = this.dpD.get(var3);
         this.dpC.remove(var6.IQ().getName().toLowerCase(Locale.ROOT));
         this.dpE.remove(var1);
      }

      this.dpC.put(var1.getName().toLowerCase(Locale.ROOT), var5);
      this.dpD.put(var3, var5);
      this.dpE.addFirst(var1);
      this.td();
   }

   public GameProfile fH(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      PlayerProfileCache$ProfileEntry var3 = this.dpC.get(var2);
      if (var3 != null && new Date().getTime() >= var3.dpL.getTime()) {
         this.dpD.remove(var3.IQ().getId());
         this.dpC.remove(var3.IQ().getName().toLowerCase(Locale.ROOT));
         this.dpE.remove(var3.IQ());
         var3 = null;
      }

      if (var3 != null) {
         GameProfile var4 = var3.IQ();
         this.dpE.remove(var4);
         this.dpE.addFirst(var4);
      } else {
         GameProfile var5 = a(this.dpF, var2);
         if (var5 != null) {
            this.f(var5);
            var3 = this.dpC.get(var2);
         }
      }

      this.td();
      return var3 == null ? null : var3.IQ();
   }

   public String[] SX() {
      ArrayList var1 = Lists.newArrayList(this.dpC.keySet());
      return var1.toArray(new String[var1.size()]);
   }

   public GameProfile k(UUID var1) {
      PlayerProfileCache$ProfileEntry var2 = this.dpD.get(var1);
      return var2 == null ? null : var2.IQ();
   }

   private PlayerProfileCache$ProfileEntry l(UUID var1) {
      PlayerProfileCache$ProfileEntry var2 = this.dpD.get(var1);
      if (var2 != null) {
         GameProfile var3 = var2.IQ();
         this.dpE.remove(var3);
         this.dpE.addFirst(var3);
      }

      return var2;
   }

   public void load() {
      BufferedReader var1 = null;

      try {
         var1 = Files.newReader(this.dpH, Charsets.UTF_8);
         List var2 = (List)this.dpG.fromJson(var1, dpI);
         this.dpC.clear();
         this.dpD.clear();
         this.dpE.clear();
         if (var2 != null) {
            for (PlayerProfileCache$ProfileEntry var4 : Lists.reverse(var2)) {
               if (var4 != null) {
                  this.a(var4.IQ(), var4.amZ());
               }
            }
         }
      } catch (FileNotFoundException var9) {
      } catch (JsonParseException var10) {
      } finally {
         IOUtils.closeQuietly(var1);
      }
   }

   public void td() {
      String var1 = this.dpG.toJson(this.hf(1000));
      BufferedWriter var2 = null;

      try {
         var2 = Files.newWriter(this.dpH, Charsets.UTF_8);
         var2.write(var1);
         return;
      } catch (FileNotFoundException var8) {
         return;
      } catch (IOException var9) {
      } finally {
         IOUtils.closeQuietly(var2);
      }
   }

   private List<PlayerProfileCache$ProfileEntry> hf(int var1) {
      ArrayList var2 = Lists.newArrayList();

      for (GameProfile var4 : Lists.newArrayList(Iterators.limit(this.dpE.iterator(), var1))) {
         PlayerProfileCache$ProfileEntry var5 = this.l(var4.getId());
         if (var5 != null) {
            var2.add(var5);
         }
      }

      return var2;
   }
}
