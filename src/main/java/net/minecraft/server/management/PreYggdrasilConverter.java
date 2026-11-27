package net.minecraft.server.management;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ct;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PreYggdrasilConverter {
   static final Logger dpN = LogManager.getLogger();
   public static final File dpO = new File("banned-ips.txt");
   public static final File dpP = new File("banned-players.txt");
   public static final File dpQ = new File("ops.txt");
   public static final File dpR = new File("white-list.txt");

   private static void a(MinecraftServer var0, Collection<String> var1, ProfileLookupCallback var2) {
      String[] var3 = (String[])Iterators.toArray(Iterators.filter(var1.iterator(), new PreYggdrasilConverter$1()), String.class);
      if (var0.amg()) {
         var0.amD().findProfilesByNames(var3, Agent.MINECRAFT, var2);
      } else {
         for (String var7 : var3) {
            UUID var8 = EntityPlayer.e(new GameProfile(null, var7));
            GameProfile var9 = new GameProfile(var8, var7);
            var2.onProfileLookupSucceeded(var9);
         }
      }
   }

   public static String fI(String var0) {
      if (!ct.cX(var0) && var0.length() <= 16) {
         MinecraftServer var1 = MinecraftServer.age();
         GameProfile var2 = var1.amE().fH(var0);
         if (var2 != null && var2.getId() != null) {
            return var2.getId().toString();
         } else if (!var1.alX() && var1.amg()) {
            ArrayList var3 = Lists.newArrayList();
            PreYggdrasilConverter$2 var4 = new PreYggdrasilConverter$2(var1, var3);
            a(var1, Lists.newArrayList(new String[]{var0}), var4);
            return var3.size() > 0 && ((GameProfile)var3.get(0)).getId() != null ? ((GameProfile)var3.get(0)).getId().toString() : "";
         } else {
            return EntityPlayer.e(new GameProfile(null, var0)).toString();
         }
      } else {
         return var0;
      }
   }
}
