package net.minecraft.world;

import java.util.Set;
import java.util.TreeMap;

public class i {
   private final TreeMap<String, j> dFE = new TreeMap<>();

   public i() {
      this.a("doFireTick", "true", k.dFL);
      this.a("mobGriefing", "true", k.dFL);
      this.a("keepInventory", "false", k.dFL);
      this.a("doMobSpawning", "true", k.dFL);
      this.a("doMobLoot", "true", k.dFL);
      this.a("doTileDrops", "true", k.dFL);
      this.a("doEntityDrops", "true", k.dFL);
      this.a("commandBlockOutput", "true", k.dFL);
      this.a("naturalRegeneration", "true", k.dFL);
      this.a("doDaylightCycle", "true", k.dFL);
      this.a("logAdminCommands", "true", k.dFL);
      this.a("showDeathMessages", "true", k.dFL);
      this.a("randomTickSpeed", "3", k.dFM);
      this.a("sendCommandFeedback", "true", k.dFL);
      this.a("reducedDebugInfo", "false", k.dFL);
   }

   public void a(String var1, String var2, k var3) {
      this.dFE.put(var1, new j(var2, var3));
   }

   public void Y(String var1, String var2) {
      j var3 = this.dFE.get(var1);
      if (var3 != null) {
         var3.cs(var2);
      } else {
         this.a(var1, var2, k.dFK);
      }
   }

   public String gx(String var1) {
      j var2 = this.dFE.get(var1);
      return var2 != null ? var2.avV() : "";
   }

   public boolean gy(String var1) {
      j var2 = this.dFE.get(var1);
      return var2 != null && var2.avW();
   }

   public int gz(String var1) {
      j var2 = this.dFE.get(var1);
      return var2 != null ? var2.afw() : 0;
   }

   public net.minecraft.nbt.n avT() {
      net.minecraft.nbt.n var1 = new net.minecraft.nbt.n();

      for (String var3 : this.dFE.keySet()) {
         j var4 = this.dFE.get(var3);
         var1.R(var3, var4.avV());
      }

      return var1;
   }

   public void a(net.minecraft.nbt.n var1) {
      for (String var3 : var1.afC()) {
         String var4 = var1.eN(var3);
         this.Y(var3, var4);
      }
   }

   public String[] avU() {
      Set var1 = this.dFE.keySet();
      return var1.toArray(new String[var1.size()]);
   }

   public boolean gA(String var1) {
      return this.dFE.containsKey(var1);
   }

   public boolean a(String var1, k var2) {
      j var3 = this.dFE.get(var1);
      return var3 != null && (var3.avX() == var2 || var2 == k.dFK);
   }
}
