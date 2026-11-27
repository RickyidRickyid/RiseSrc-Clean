package hackclient.rise;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class aft {
   private static final aft aKa = new aft();
   private final Map<String, Long> aKb = new HashMap<>();
   private final Map<String, Long> aKc = new HashMap<>();
   private final Map<String, Long> aKd = new HashMap<>();
   private final long aKe = System.currentTimeMillis();
   private long aKf;
   private long aKg;
   private final Map<String, String> aKh = new HashMap<>();
   private String aKi;
   private String aKj;
   private String aKk;
   private String aKl;
   private long aKm;
   private long aKn;
   private String aKo;
   private boolean loaded;

   public static aft ts() {
      return aKa;
   }

   private aft() {
   }

   private File tt() {
      return new File(agj.aLe, "command_usage.json");
   }

   private synchronized void tu() {
      if (!this.loaded) {
         this.loaded = true;
         this.load();
      }
   }

   public long bA(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.tu();
         synchronized (this) {
            return this.aKb.getOrDefault(var1, 0L);
         }
      } else {
         return 0L;
      }
   }

   public String tv() {
      this.tu();
      synchronized (this) {
         return this.aKi;
      }
   }

   public String tw() {
      this.tu();
      synchronized (this) {
         return this.aKj;
      }
   }

   public String tx() {
      this.tu();
      synchronized (this) {
         return this.aKl;
      }
   }

   public long ty() {
      this.tu();
      synchronized (this) {
         return this.aKm;
      }
   }

   public long tz() {
      this.tu();
      synchronized (this) {
         return this.aKn;
      }
   }

   public String tA() {
      this.tu();
      synchronized (this) {
         return this.aKo;
      }
   }

   public void bB(String var1) {
      this.tu();
      synchronized (this) {
         String var3 = this.bC(var1);
         if (var3 != null) {
            String var4 = this.bC(this.aKo);
            if (var4 == null || !var3.equalsIgnoreCase(var4) || this.aKn < this.aKe) {
               this.aKn = System.currentTimeMillis();
               this.aKo = var3;
               this.aKd.put("event:serverJoin", this.aKn);
               this.td();
            }
         }
      }
   }

   private String bC(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.trim();
         if (var2.isEmpty()) {
            return null;
         } else {
            if (var2.startsWith("http://")) {
               var2 = var2.substring("http://".length());
            }

            if (var2.startsWith("https://")) {
               var2 = var2.substring("https://".length());
            }

            int var3 = var2.indexOf(58);
            if (var3 > 0) {
               var2 = var2.substring(0, var3);
            }

            var2 = var2.trim();
            return var2.isEmpty() ? null : var2.toLowerCase(Locale.ROOT);
         }
      }
   }

   public void bD(String var1) {
      if (var1 != null) {
         String var2 = var1.trim();
         if (!var2.isEmpty()) {
            if (!"latest".equalsIgnoreCase(var2)) {
               this.tu();

               try {
                  JsonObject var3 = agg.b(false, false);
                  String var4 = this.a(var3);
                  synchronized (this) {
                     this.aKj = var2;
                     this.aKl = var4;
                     this.aKm = System.currentTimeMillis();
                     this.aKh.clear();
                     this.aKh.putAll(this.d(var3));
                  }

                  this.td();
               } catch (Throwable var8) {
               }
            }
         }
      }
   }

   public void tB() {
      synchronized (this) {
         this.aKg = this.aKf;
         this.aKf = System.currentTimeMillis();
      }
   }

   public long tC() {
      synchronized (this) {
         return this.aKg > 0L && this.aKf > 0L ? Math.max(0L, this.aKf - this.aKg) : -1L;
      }
   }

   public int tD() {
      try {
         JsonObject var1 = agg.b(false, false);
         Map var2 = this.d(var1);
         synchronized (this) {
            if (this.aKh.isEmpty()) {
               return -1;
            } else {
               int var4 = 0;

               for (Entry var6 : this.aKh.entrySet()) {
                  String var7 = (String)var6.getKey();
                  String var8 = (String)var6.getValue();
                  String var9 = (String)var2.get(var7);
                  if (var9 != null && var8 != null && !var9.equals(var8)) {
                     var4++;
                  }
               }

               return var4;
            }
         }
      } catch (Throwable var12) {
         return -1;
      }
   }

   public String tE() {
      this.tu();
      synchronized (this) {
         return this.aKk;
      }
   }

   public void bE(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.tu();
         synchronized (this) {
            this.aKb.put(var1, this.aKb.getOrDefault(var1, 0L) + 1L);
            this.td();
         }
      }
   }

   public boolean c(String var1, long var2) {
      if (var1 == null || var1.isEmpty()) {
         return false;
      } else if (var2 <= 0L) {
         return false;
      } else {
         this.tu();
         synchronized (this) {
            long var5 = this.aKd.getOrDefault(var1, 0L);
            return var5 > 0L && System.currentTimeMillis() - var5 <= var2;
         }
      }
   }

   public String a(String var1, String[] var2) {
      if (var1 != null && !var1.trim().isEmpty()) {
         if (var2 != null && var2.length != 0) {
            this.tu();
            String var3 = var1.trim().toLowerCase(Locale.ROOT);
            synchronized (this) {
               String var5 = null;
               long var6 = -1L;
               long var8 = -1L;
               int var10 = Integer.MAX_VALUE;

               for (String var14 : var2) {
                  if (var14 != null) {
                     String var15 = var14.trim();
                     if (!var15.isEmpty()) {
                        String var16 = var15.toLowerCase(Locale.ROOT);
                        String var17 = "cmd.alias:" + var3 + ":" + var16;
                        long var18 = this.aKb.getOrDefault(var17, 0L);
                        long var20 = this.aKd.getOrDefault(var17, 0L);
                        int var22 = var15.length();
                        if (var18 > var6 || var18 == var6 && var20 > var8 || var18 == var6 && var20 == var8 && var22 < var10) {
                           var5 = var15;
                           var6 = var18;
                           var8 = var20;
                           var10 = var22;
                        }
                     }
                  }
               }

               if (var6 <= 0L) {
                  var5 = null;
                  var10 = Integer.MAX_VALUE;

                  for (String var29 : var2) {
                     if (var29 != null) {
                        String var30 = var29.trim();
                        if (!var30.isEmpty()) {
                           int var31 = var30.length();
                           if (var31 < var10) {
                              var10 = var31;
                              var5 = var30;
                           }
                        }
                     }
                  }
               }

               return var5;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void bF(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.tu();
         synchronized (this) {
            long var3 = System.currentTimeMillis();
            this.aKd.put(var1, var3);
            this.aKb.put(var1, this.aKb.getOrDefault(var1, 0L) + 1L);
            this.td();
         }
      }
   }

   public List<String> j(String var1, int var2) {
      if (var1 == null || var1.isEmpty()) {
         return Collections.emptyList();
      } else if (var2 <= 0) {
         return Collections.emptyList();
      } else {
         this.tu();
         synchronized (this) {
            ArrayList var4 = new ArrayList();

            for (Entry var6 : this.aKb.entrySet()) {
               String var7 = (String)var6.getKey();
               Long var8 = (Long)var6.getValue();
               if (var7 != null && var8 != null && var7.startsWith(var1) && var8 > 0L) {
                  var4.add(var6);
               }
            }

            var4.sort(Comparator.<Entry>comparingLong(var0 -> (Long)var0.getValue()).reversed());
            ArrayList var11 = new ArrayList();

            for (int var12 = 0; var12 < Math.min(var2, var4.size()); var12++) {
               var11.add((String)((Entry)var4.get(var12)).getKey());
            }

            return var11;
         }
      }
   }

   public boolean bG(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.tu();
         synchronized (this) {
            long var3 = System.currentTimeMillis();
            long var5 = this.aKc.getOrDefault(var1, 0L);
            return var3 >= var5;
         }
      } else {
         return true;
      }
   }

   public void bH(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.tu();
         synchronized (this) {
            this.aKb.put("suggest.shown:" + var1, this.aKb.getOrDefault("suggest.shown:" + var1, 0L) + 1L);
            this.td();
         }
      }
   }

   public void bI(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.tu();
         synchronized (this) {
            long var3 = System.currentTimeMillis();
            this.aKc.put(var1, Math.max(this.aKc.getOrDefault(var1, 0L), var3 + 60000L));
            this.aKb.put("suggest.accepted:" + var1, this.aKb.getOrDefault("suggest.accepted:" + var1, 0L) + 1L);
            this.td();
         }
      }
   }

   public void bJ(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.tu();
         synchronized (this) {
            long var3 = System.currentTimeMillis();
            String var5 = "suggest.ignored:" + var1;
            long var6 = this.aKb.getOrDefault(var5, 0L) + 1L;
            this.aKb.put(var5, var6);
            long var8 = Math.min(4L, var6 - 1L);
            long var10;
            if (var1.startsWith("config.save.dirty:")) {
               var10 = Math.min(1800000L, 300000L * (1L << (int)var8));
            } else {
               var10 = Math.min(600000L, 30000L * (1L << (int)var8));
            }

            this.aKc.put(var1, Math.max(this.aKc.getOrDefault(var1, 0L), var3 + var10));
            this.td();
         }
      }
   }

   public void a(Command var1, String[] var2) {
      if (var1 != null) {
         if (var2 != null && var2.length != 0) {
            try {
               String var3 = String.join(" ", var2).trim();
               if (!var3.isEmpty()) {
                  this.tu();
                  synchronized (this) {
                     this.aKi = "." + var3;
                  }
               }
            } catch (Throwable var14) {
            }

            String[] var15 = var1.getExpressions();
            String var4 = var15 != null && var15.length != 0 ? var15[0] : null;
            if (var4 == null || var4.trim().isEmpty()) {
               var4 = var2[0];
            }

            if (var4 != null && !var4.trim().isEmpty()) {
               String var5 = var4.trim().toLowerCase(Locale.ROOT);
               this.bF("cmd:" + var5);

               try {
                  String var6 = var2[0] == null ? "" : var2[0].trim();
                  if (!var6.isEmpty()) {
                     this.bF("cmd.alias:" + var5 + ":" + var6.toLowerCase(Locale.ROOT));
                  }
               } catch (Throwable var12) {
               }

               for (int var16 = 1; var16 < var2.length; var16++) {
                  String var7 = var2[var16];
                  if (var7 != null) {
                     var7 = var7.trim();
                     if (!var7.isEmpty()) {
                        String var8 = var7.toLowerCase(Locale.ROOT);
                        int var9 = var16 - 1;
                        this.bF("arg:" + var5 + ":" + var9 + ":" + var8);
                        String var10 = this.bK(var7);
                        if (var10 != null) {
                           String var11 = var10.toLowerCase(Locale.ROOT);
                           if (!var11.isEmpty() && !var11.equals(var8)) {
                              this.bF("arg:" + var5 + ":" + var9 + ":" + var11);
                           }
                        }
                     }
                  }
               }

               if (var5.equals("config")) {
                  this.d(var2);
               } else if (var5.equals("bind")) {
                  this.e(var2);
               }
            }
         }
      }
   }

   private void d(String[] var1) {
      if (var1.length >= 3) {
         String var2 = var1[1];
         String var3 = var1[2];
         if (var2 != null && var3 != null) {
            if (var2.equalsIgnoreCase("load")) {
               String var4 = var3.trim();
               if (!var4.isEmpty()) {
                  this.bF("config.load:" + var4.toLowerCase(Locale.ROOT));

                  try {
                     synchronized (this) {
                        if (!"latest".equalsIgnoreCase(var4)) {
                           this.aKj = var4;
                           this.aKl = null;
                           this.aKm = 0L;
                        }
                     }

                     this.td();
                  } catch (Throwable var8) {
                  }
               }
            }
         }
      }
   }

   private void e(String[] var1) {
      if (var1.length >= 2) {
         String var2 = var1[1];
         if (var2 != null) {
            String var3 = var2.trim();
            if (!var3.isEmpty()) {
               this.bF("bind.target:" + var3.toLowerCase(Locale.ROOT));

               try {
                  synchronized (this) {
                     this.aKk = var3.replace(" ", "");
                  }

                  this.td();
               } catch (Throwable var7) {
               }
            }
         }
      }
   }

   private String bK(String var1) {
      try {
         String var2 = var1 == null ? "" : var1.trim();
         if (var2.isEmpty()) {
            return null;
         }

         try {
            p var3 = a.a.t().a(var2);
            if (var3 != null) {
               return this.b(var3.getAliases(), var3.getName());
            }
         } catch (Throwable var5) {
         }

         try {
            gj var7 = a.a.g().q(var2);
            if (var7 != null) {
               return this.b(var7.getAliases(), var7.getName());
            }
         } catch (Throwable var4) {
         }
      } catch (Throwable var6) {
      }

      return null;
   }

   private String b(String[] var1, String var2) {
      String var3 = null;
      if (var1 != null) {
         for (String var7 : var1) {
            if (var7 != null) {
               String var8 = var7.trim();
               if (!var8.isEmpty()) {
                  String var9 = var8.replace(" ", "");
                  if (!var9.isEmpty()) {
                     if (!var8.contains(" ")) {
                        return var9;
                     }

                     if (var3 == null) {
                        var3 = var9;
                     }
                  }
               }
            }
         }
      }

      if (var3 != null) {
         return var3;
      } else if (var2 == null) {
         return null;
      } else {
         String var10 = var2.trim().replace(" ", "");
         return var10.isEmpty() ? null : var10;
      }
   }

   private void load() {
      try {
         File var1 = this.tt();
         if (var1.exists()) {
            try (BufferedReader var2 = new BufferedReader(new FileReader(var1))) {
               JsonObject var3 = (JsonObject)a.a.A().fromJson(var2, JsonObject.class);
               if (var3 == null) {
                  return;
               }

               if (var3.has("lastExecuted") && var3.get("lastExecuted").isJsonPrimitive()) {
                  try {
                     String var4 = var3.get("lastExecuted").getAsString();
                     if (var4 != null && !var4.trim().isEmpty()) {
                        this.aKi = var4.trim();
                     }
                  } catch (Throwable var18) {
                  }
               }

               if (var3.has("lastLoadedConfig") && var3.get("lastLoadedConfig").isJsonPrimitive()) {
                  try {
                     String var22 = var3.get("lastLoadedConfig").getAsString();
                     if (var22 != null && !var22.trim().isEmpty()) {
                        this.aKj = var22.trim();
                     }
                  } catch (Throwable var17) {
                  }
               }

               if (var3.has("lastLoadedConfigFingerprint") && var3.get("lastLoadedConfigFingerprint").isJsonPrimitive()) {
                  try {
                     String var23 = var3.get("lastLoadedConfigFingerprint").getAsString();
                     if (var23 != null && !var23.trim().isEmpty()) {
                        this.aKl = var23.trim();
                     }
                  } catch (Throwable var16) {
                  }
               }

               if (var3.has("lastLoadedConfigAt") && var3.get("lastLoadedConfigAt").isJsonPrimitive()) {
                  try {
                     this.aKm = var3.get("lastLoadedConfigAt").getAsLong();
                  } catch (Throwable var15) {
                  }
               }

               if (var3.has("lastBindTarget") && var3.get("lastBindTarget").isJsonPrimitive()) {
                  try {
                     String var24 = var3.get("lastBindTarget").getAsString();
                     if (var24 != null && !var24.trim().isEmpty()) {
                        this.aKk = var24.trim();
                     }
                  } catch (Throwable var14) {
                  }
               }

               if (var3.has("lastServerJoinAt") && var3.get("lastServerJoinAt").isJsonPrimitive()) {
                  try {
                     this.aKn = var3.get("lastServerJoinAt").getAsLong();
                  } catch (Throwable var13) {
                  }
               }

               if (var3.has("lastServerHost") && var3.get("lastServerHost").isJsonPrimitive()) {
                  try {
                     String var25 = var3.get("lastServerHost").getAsString();
                     if (var25 != null && !var25.trim().isEmpty()) {
                        this.aKo = var25.trim();
                     }
                  } catch (Throwable var12) {
                  }
               }

               if (var3.has("suggestionNextEligibleAt") && var3.get("suggestionNextEligibleAt").isJsonObject()) {
                  try {
                     JsonObject var26 = var3.getAsJsonObject("suggestionNextEligibleAt");

                     for (Entry var6 : var26.entrySet()) {
                        String var7 = (String)var6.getKey();
                        JsonElement var8 = (JsonElement)var6.getValue();
                        if (var7 != null && !var7.isEmpty() && var8 != null && var8.isJsonPrimitive() && var8.getAsJsonPrimitive().isNumber()) {
                           long var9 = var8.getAsLong();
                           if (var9 > 0L) {
                              this.aKc.put(var7, var9);
                           }
                        }
                     }
                  } catch (Throwable var19) {
                  }
               }

               JsonObject var27 = var3.has("counts") && var3.get("counts").isJsonObject() ? var3.getAsJsonObject("counts") : null;
               if (var27 != null) {
                  for (Entry var29 : var27.entrySet()) {
                     String var30 = (String)var29.getKey();
                     JsonElement var31 = (JsonElement)var29.getValue();
                     if (var30 != null && !var30.isEmpty() && var31 != null && var31.isJsonPrimitive() && var31.getAsJsonPrimitive().isNumber()) {
                        long var32 = var31.getAsLong();
                        if (var32 > 0L) {
                           this.aKb.put(var30, var32);
                        }
                     }
                  }

                  return;
               }
            }
         }
      } catch (Throwable var21) {
      }
   }

   private void td() {
      try {
         File var1 = this.tt();
         File var2 = var1.getParentFile();
         if (var2 != null && !var2.exists()) {
            var2.mkdirs();
         }

         JsonObject var3 = new JsonObject();
         var3.addProperty("version", "6.9.95");
         if (this.aKi != null && !this.aKi.trim().isEmpty()) {
            var3.addProperty("lastExecuted", this.aKi.trim());
         }

         if (this.aKj != null && !this.aKj.trim().isEmpty()) {
            var3.addProperty("lastLoadedConfig", this.aKj.trim());
         }

         if (this.aKl != null && !this.aKl.trim().isEmpty()) {
            var3.addProperty("lastLoadedConfigFingerprint", this.aKl.trim());
         }

         if (this.aKm > 0L) {
            var3.addProperty("lastLoadedConfigAt", this.aKm);
         }

         if (this.aKk != null && !this.aKk.trim().isEmpty()) {
            var3.addProperty("lastBindTarget", this.aKk.trim());
         }

         if (this.aKn > 0L) {
            var3.addProperty("lastServerJoinAt", this.aKn);
         }

         if (this.aKo != null && !this.aKo.trim().isEmpty()) {
            var3.addProperty("lastServerHost", this.aKo.trim());
         }

         JsonObject var4 = new JsonObject();

         for (Entry var6 : this.aKc.entrySet()) {
            String var7 = (String)var6.getKey();
            Long var8 = (Long)var6.getValue();
            if (var7 != null && !var7.isEmpty() && var8 != null && var8 > 0L) {
               var4.addProperty(var7, var8);
            }
         }

         var3.add("suggestionNextEligibleAt", var4);
         JsonObject var13 = new JsonObject();

         for (Entry var16 : this.aKb.entrySet()) {
            String var17 = (String)var16.getKey();
            Long var9 = (Long)var16.getValue();
            if (var17 != null && !var17.isEmpty() && var9 != null && var9 > 0L) {
               var13.addProperty(var17, var9);
            }
         }

         var3.add("counts", var13);

         try (BufferedWriter var15 = new BufferedWriter(new FileWriter(var1))) {
            a.a.A().toJson(var3, var15);
         }
      } catch (Throwable var12) {
      }
   }

   private String a(JsonObject var1) {
      try {
         if (var1 == null) {
            return null;
         } else {
            JsonObject var2 = var1.deepCopy();
            var2.remove("Metadata");
            var2.remove("theme");
            String var3 = a.a.A().toJson(var2);
            return aO(var3);
         }
      } catch (Throwable var4) {
         return null;
      }
   }

   private Map<String, String> d(JsonObject var1) {
      HashMap var2 = new HashMap();

      try {
         if (var1 == null) {
            return var2;
         }

         for (Entry var4 : var1.entrySet()) {
            String var5 = (String)var4.getKey();
            JsonElement var6 = (JsonElement)var4.getValue();
            if (var5 != null && !var5.isEmpty() && var6 != null && !"Metadata".equalsIgnoreCase(var5) && !"theme".equalsIgnoreCase(var5) && var6.isJsonObject()
               )
             {
               String var7 = a.a.A().toJson(var6);
               String var8 = aO(var7);
               if (var8 != null) {
                  var2.put(var5, var8);
               }
            }
         }
      } catch (Throwable var9) {
      }

      return var2;
   }

   private static String aO(String var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            MessageDigest var1 = MessageDigest.getInstance("SHA-256");
            byte[] var2 = var0.getBytes(StandardCharsets.UTF_8);
            byte[] var3 = var1.digest(var2);
            StringBuilder var4 = new StringBuilder(var3.length * 2);

            for (byte var8 : var3) {
               var4.append(String.format("%02x", var8));
            }

            return var4.toString();
         } catch (Throwable var9) {
            return null;
         }
      }
   }
}
