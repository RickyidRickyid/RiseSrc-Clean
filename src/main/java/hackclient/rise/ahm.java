package hackclient.rise;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HttpsURLConnection;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import org.apache.commons.lang3.StringUtils;

public class ahm implements aeh {
   public static String aSD;
   public static Pattern aSB;
   public static String ooo00oo0Ooo0;
   public static String Oo0o00000O00;
   public static Map<String, Boolean> aSV;
   public static String o0o000o0O0o0;
   public static String oO00O0OO0ooO;
   public static Pattern aSz;
   public static String[] oooO0ooOOooO = new String[1];
   public static int aSI;
   public static Object aSS;
   public static Object[] ooO00oO0OoO0 = new Object[59];
   public static Object oOO00OO0OOO0;
   public static String O0OoOO0OOOOO;
   public static String[] o0oO00oOO0oO = new String[4];
   public static Map<String, aix> aSH;
   public static String aSR;
   public static String oo000o00Oo00;
   public static int aST;
   public static long aSG;
   public static String oOo00Oo0OOo0;
   public static Pattern aSy;
   public static String oO000O00OO00;
   public static Object aSP;
   public static boolean aSO;
   public static String o0Oo000O0oO;
   public static Pattern aSC;
   public static Object aSM;
   public static long aSF;
   public static net.minecraft.client.network.r aSW;
   public static Object[] o0O000O0O0O0;
   public static int aSL;
   public static Pattern aSA;
   public static int aSN;
   public static boolean aSU;
   public static boolean aSJ;
   public static String _obf_5;
   public static String aSK;
   public static String _obf_6;
   public static String o0000000O000;
   public static String aSE;
   public static int aSQ;
   private static int oo0O0o0OOo0O;
   private static boolean o00O000OO00O;

   public static boolean b(net.minecraft.scoreboard.d var0) {
      return var0.getPlayerName() != null && !var0.getPlayerName().startsWith((String)ooO00oO0OoO0[-550636824 * -799063683 * -39]);
   }

   public static boolean oD() {
      long[] var17 = new long[16];
      if (aHu != null && aHu.bki != null && aHu.bkd != null) {
         int var10000 = (int)aHu.bkd.getTotalWorldTime();
         long var18 = 7801726057692729272L;
         var17[10] = var18;
         var18 = var17[10] ^ ((long)var10000 << 32 ^ var17[10]) & -4294967296L;
         var17[10] = var18;
         if (aST == (int)(var17[10] >>> 32)) {
            return aSU;
         } else {
            var18 = -5784251843871544599L;
            var17[4] = var18;
            var18 = var17[4] ^ ((long)0 << 32 ^ var17[4]) & -4294967296L;
            var17[4] = var18;
            var18 = var17[10] ^ ((long)net.minecraft.util.bt.aI(aHu.bki.gW) ^ var17[10]) & 4294967295L;
            var17[10] = var18;
            var18 = var17[4] ^ ((long)net.minecraft.util.bt.aI(aHu.bki.gY) ^ var17[4]) & 4294967295L;
            var17[4] = var18;
            var18 = -22520245411951959L;
            var17[13] = var18;
            var18 = var17[13] ^ ((long)-2 << 32 ^ var17[13]) & -4294967296L;
            var17[13] = var18;

            while ((int)(var17[13] >>> 32) <= 2) {
               var18 = var17[13] ^ (-2L ^ var17[13]) & 4294967295L;
               var17[13] = var18;

               while ((int)var17[13] <= 2) {
                  if (i((int)var17[10] + (int)(var17[13] >>> 32), (int)var17[4] + (int)var17[13])) {
                     var18 = var17[4] + 4294967296L;
                     var17[4] = var18;
                  }

                  var18 = var17[13] ^ (var17[13] ^ var17[13] + 1L) & 4294967295L;
                  var17[13] = var18;
               }

               var18 = var17[13] + 4294967296L;
               var17[13] = var18;
            }

            aSU = (int)(var17[4] >>> 32) >= 16;
            aST = (int)(var17[10] >>> 32);
            return aSU;
         }
      } else {
         return false;
      }
   }

   public static String cm(String var0) {
      Object[] var4 = new Object[]{StringUtils.trimToEmpty(var0).toLowerCase(Locale.ROOT), null, null};
      if (((String)var4[0]).isEmpty()) {
         return "";
      } else {
         var4[1] = Normalizer.normalize((String)var4[0], Form.NFD).replaceAll("\\p{M}+", "");
         return ((String)var4[1]).replaceAll("\\s+", " ");
      }
   }

   public static String aC(String var0) {
      long[] var7 = new long[5];
      String var1 = StringUtils.trimToEmpty(var0);
      int var10000 = var1.indexOf(58);
      long var8 = 7590643463258112698L;
      var7[1] = var8;
      var8 = var7[1] ^ ((long)var10000 << 32 ^ var7[1]) & -4294967296L;
      var7[1] = var8;
      return (int)(var7[1] >>> 32) >= 0 ? var1.substring(0, (int)(var7[1] >>> 32)) : var1;
   }

   public static boolean i(int var0, int var1) {
      return c(var0, 0, var1) == Blocks.cOz
         && c(var0, 1, var1) == Blocks.cOv
         && c(var0, 2, var1) == Blocks.cOv
         && c(var0, 3, var1) == Blocks.cOu
         && c(var0, 4, var1) == Blocks.cOs
         && c(var0, 5, var1) == Blocks.cOs;
   }

   public static boolean wm() {
      Object[] var2 = new Object[2];

      try {
         var2[0] = wn();
         if ((Path)var2[0] != null && Files.exists((Path)var2[0]) && Files.isReadable((Path)var2[0])) {
            var2[1] = new String(Files.readAllBytes((Path)var2[0])).toLowerCase(Locale.ENGLISH);
            return ((String)var2[1]).contains("riseclient.com")
               || ((String)var2[1]).contains("vantage")
               || ((String)var2[1]).contains("hypixel.net")
               || ((String)var2[1]).contains("www.hypixel.net")
               || ((String)var2[1]).contains("hypixel");
         } else {
            return false;
         }
      } catch (Exception var3) {
         var2[0] = var3;
         return false;
      }
   }

   public static boolean wh() {
      Object[] var8 = new Object[8];
      long[] var9 = new long[8];
      if (aHu != null && aHu.bki != null && aHu.bkd != null) {
         int var10000 = aHu.bki.aUE / 20;
         long var10 = 5241039849439208350L;
         var9[2] = var10;
         var10 = var9[2] ^ ((long)var10000 << 32 ^ var9[2]) & -4294967296L;
         var9[2] = var10;
         var8[3] = StringUtils.trimToEmpty(bi.dx);
         var10 = var9[2] ^ ((long)bi.dy ^ var9[2]) & 4294967295L;
         var9[2] = var10;
         if (aSM == aHu.bkd && aSI == (int)(var9[2] >>> 32) && aSL == (int)var9[2] && StringUtils.equals(aSK, (String)var8[3])) {
            return aSJ;
         } else {
            aSJ = wi();
            aSI = (int)(var9[2] >>> 32);
            aSK = (String)var8[3];
            aSL = (int)var9[2];
            aSM = aHu.bkd;
            return aSJ;
         }
      } else {
         return false;
      }
   }

   public static boolean a(net.minecraft.scoreboard.g var0) {
      Object[] var5 = new Object[4];
      if (var0 == null) {
         return false;
      } else {
         var5[3] = var0.Tp().b(var0).iterator();

         while (((Iterator)var5[3]).hasNext()) {
            var5[2] = (net.minecraft.scoreboard.d)((Iterator)var5[3]).next();
            if ((net.minecraft.scoreboard.d)var5[2] != null
               && ((net.minecraft.scoreboard.d)var5[2]).getPlayerName() != null
               && !((net.minecraft.scoreboard.d)var5[2]).getPlayerName().startsWith("#")) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean wj() {
      Object[] var11 = new Object[11];
      var11[3] = aC(StringUtils.trimToEmpty(bi.dx).toLowerCase(Locale.ENGLISH));
      if (((String)var11[3]).isEmpty()) {
         return false;
      } else if (!((String)var11[3]).equals("localhost")
         && !((String)var11[3]).startsWith("127.")
         && !((String)var11[3]).equals((String)ooO00oO0OoO0[-(-91 - -57)])
         && !((String)var11[3]).equals("0:0:0:0:0:0:0:1")) {
         var11[1] = aSz.matcher((String)var11[3]);
         if (((Matcher)var11[1]).matches()) {
            String var12 = (String)var11[3];
            var11[9] = ((Matcher)var11[1]).group(1);
            StringBuilder var13 = new StringBuilder();
            String var14 = o0Oo000O0oO;
            if (o0Oo000O0oO == null) {
               var14 = o0Oo000O0oO = "https://api.fisproxy.org/api/v1/public/on" + "line-routes/";
            }

            var11[4] = c(var12, var13.append(var14).append((String)var11[9]).toString(), "target");
            return ((String)var11[4]).isEmpty() || aSy.matcher((String)var11[4]).matches();
         } else {
            var11[4] = aSA.matcher((String)var11[3]);
            if (((Matcher)var11[4]).matches()) {
               String var10000 = (String)var11[3];
               var11[5] = ((Matcher)var11[4]).group(1);
               StringBuilder var10001 = new StringBuilder();
               String var10002 = _obf_5;
               if (_obf_5 == null) {
                  var10002 = _obf_5 = "https://api.liquidbounce.net/api/v2/" + "proxy/lookup-route/";
               }

               var11[10] = c(var10000, var10001.append(var10002).append((String)var11[5]).toString(), "domain");
               return ((String)var11[10]).isEmpty() || aSy.matcher((String)var11[10]).matches();
            } else {
               return aSy.matcher((String)var11[3]).matches() && bi.dy == 25565;
            }
         }
      } else {
         return false;
      }
   }

   public static boolean a(Pattern[] var0) {
      return b(var0) != null;
   }

   public static boolean wg() {
      long[] var6 = new long[5];
      if (aHu != null && aHu.bkd != null && aHu.bki != null) {
         int var10000 = (int)(aHu.bkd.getTotalWorldTime() / 5L);
         long var7 = 6221896310804659348L;
         var6[0] = var7;
         var7 = var6[0] ^ ((long)var10000 << 32 ^ var6[0]) & -4294967296L;
         var6[0] = var7;
         if (aSP == aHu.bkd && aSN == (int)(var6[0] >>> 32)) {
            return aSO;
         } else {
            aSO = wp() || cl("www.hypixel");
            aSN = (int)(var6[0] >>> 32);
            aSP = aHu.bkd;
            return aSO;
         }
      } else {
         return false;
      }
   }

   public static boolean d(net.minecraft.scoreboard.d var0) {
      return var0.getPlayerName() != null && !var0.getPlayerName().startsWith("#");
   }

   public static boolean wi() {
      if (a.a.s().oy()) {
         return false;
      } else if (aHu == null || aHu.bki == null || aHu.bkd == null || aHu.BR()) {
         return false;
      } else if (StringUtils.containsIgnoreCase(bi.dx, "test")) {
         return false;
      } else if (wm()) {
         return false;
      } else if (oD()) {
         return false;
      } else {
         return !wj() ? false : wk() && wg();
      }
   }

   public static boolean a(Pattern var0) {
      Object[] var6 = new Object[5];
      if (var0 == null) {
         return false;
      } else {
         var6[3] = aC(StringUtils.trimToEmpty(bi.dx).toLowerCase(Locale.ENGLISH));
         if (((String)var6[3]).isEmpty()) {
            return false;
         } else if (var0.matcher((String)var6[3]).find()) {
            return true;
         } else {
            var6[1] = ck((String)var6[3]);
            return (String)var6[1] != null && !((String)var6[1]).isEmpty() && var0.matcher((String)var6[1]).find();
         }
      }
   }

   public static boolean cl(String var0) {
      Object[] var14 = new Object[13];
      var14[9] = wq();
      if ((net.minecraft.scoreboard.g)var14[9] == null) {
         return false;
      } else {
         var14[2] = ((net.minecraft.scoreboard.g)var14[9]).Tp().b((net.minecraft.scoreboard.g)var14[9]);
         @SuppressWarnings("unchecked")
         List<net.minecraft.scoreboard.d> var3 = ((Collection<net.minecraft.scoreboard.d>)var14[2]).stream().filter(ahm::d).collect(Collectors.toList());
         List<net.minecraft.scoreboard.d> var4 = var3.size() > 15 ? Lists.newArrayList(Iterables.skip(var3, var3.size() - 15)) : var3;
         var14[1] = var4.iterator();

         while (((Iterator)var14[1]).hasNext()) {
            var14[11] = (net.minecraft.scoreboard.d)((Iterator)var14[1]).next();
            var14[7] = ((net.minecraft.scoreboard.g)var14[9]).Tp().fv(((net.minecraft.scoreboard.d)var14[11]).getPlayerName());
            var14[8] = net.minecraft.util.an.gg(
               net.minecraft.scoreboard.h.a((net.minecraft.scoreboard.h)var14[7], ((net.minecraft.scoreboard.d)var14[11]).getPlayerName())
            );
            if (StringUtils.containsIgnoreCase((String)var14[8], var0)) {
               return true;
            }
         }

         return false;
      }
   }

   public static void a(HttpsURLConnection var0) {
      try {
      Object[] var4 = new Object[3];

      try {
         var4[1] = var0.getErrorStream();

         label66: {
            try {
               if ((InputStream)var4[1] == null) {
                  break label66;
               }

               var4[0] = new byte[512];

               while (((InputStream)var4[1]).read((byte[])var4[0]) >= 0) {
               }
            } catch (Throwable var6) {
               var4[0] = var6;
               if ((InputStream)var4[1] != null) {
                  try {
                     ((InputStream)var4[1]).close();
                  } catch (Throwable var5) {
                     var4[2] = var5;
                     ((Throwable)var4[0]).addSuppressed((Throwable)var4[2]);
                  }
               }

               throw (Throwable)var4[0];
            }

            if ((InputStream)var4[1] != null) {
               ((InputStream)var4[1]).close();
            }

            return;
         }

         if ((InputStream)var4[1] != null) {
            ((InputStream)var4[1]).close();
         }
      } catch (Exception var7) {
         var4[1] = var7;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String c(String var0, String var1, String var2) {
      try {
      Object[] var18 = new Object[15];
      long[] var19 = new long[15];
      long var20 = System.currentTimeMillis();
      var19[3] = var20;
      var18[11] = aSH.get(var0);
      if ((aix)var18[11] != null && ((aix)var18[11]).azX > var19[3]) {
         return ((aix)var18[11]).aSX;
      } else {
         aix var6 = new aix();

         try {
            var18[6] = (HttpsURLConnection)new URL(var1).openConnection();
            ((HttpsURLConnection)var18[6]).setRequestMethod("GET");
            ((HttpsURLConnection)var18[6]).setConnectTimeout(2500);
            ((HttpsURLConnection)var18[6]).setReadTimeout(2500);
            ((HttpsURLConnection)var18[6]).setUseCaches(false);

            try {
               int var10000 = ((HttpsURLConnection)var18[6]).getResponseCode();
               var20 = 7661608407242855256L;
               var19[13] = var20;
               var20 = var19[13] ^ ((long)var10000 << 32 ^ var19[13]) & -4294967296L;
               var19[13] = var20;
               if ((int)(var19[13] >>> 32) >= 200 && (int)(var19[13] >>> 32) <= 299) {
                  try (BufferedReader var9 = new BufferedReader(new InputStreamReader(((HttpsURLConnection)var18[6]).getInputStream()))) {
                     StringBuilder var10 = new StringBuilder();

                     while ((var18[5] = var9.readLine()) != null) {
                        var10.append((String)var18[5]);
                     }

                     var18[10] = new JsonParser().parse(var10.toString()).getAsJsonObject();
                     var20 = var19[13]
                        ^ (
                              (long)(
                                    ((JsonObject)var18[10]).has("active")
                                          && !((JsonObject)var18[10]).get("active").isJsonNull()
                                          && !((JsonObject)var18[10]).get("active").getAsBoolean()
                                       ? 0
                                       : 1
                                 )
                                 ^ var19[13]
                           )
                           & 4294967295L;
                     var19[13] = var20;
                     var6.aSX = (int)var19[13] != 0 && ((JsonObject)var18[10]).has(var2) && !((JsonObject)var18[10]).get(var2).isJsonNull()
                        ? aC(StringUtils.trimToEmpty(((JsonObject)var18[10]).get(var2).getAsString()).toLowerCase(Locale.ENGLISH))
                        : "";
                     var6.azX = var19[3] + 300000L;
                  }
               } else {
                  a((HttpsURLConnection)var18[6]);
                  var6.aSX = "";
                  var6.azX = var19[3] + 30000L;
               }
            } catch (Throwable var28) {
               var18[8] = var28;
               ((HttpsURLConnection)var18[6]).disconnect();
               throw (Throwable)var18[8];
            }

            ((HttpsURLConnection)var18[6]).disconnect();
         } catch (Exception var29) {
            var18[6] = var29;
            var6.aSX = "";
            var6.azX = var19[3] + 30000L;
         }

         aSH.put(var0, var6);
         return var6.aSX;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @Generated
   ahm() {
      String var10002 = _obf_6;
      if (_obf_6 == null) {
         var10002 = _obf_6 = "This is a utility class and cannot be instantia" + "ted";
      }

      UnsupportedOperationException var10000 = new UnsupportedOperationException(var10002);
      throw var10000;
   }

   public static boolean wk() {
      Object[] var2 = new Object[]{null, aHu.bki.Ei()};
      return StringUtils.isBlank((String)var2[1]) || aSB.matcher((String)var2[1]).matches();
   }

   public static boolean wl() {
      Object[] var3 = new Object[3];
      if (aHu != null && aHu.bki != null) {
         var3[0] = aHu.bki.Ei();
         return !StringUtils.isBlank((String)var3[0]) && aSB.matcher((String)var3[0]).matches();
      } else {
         return false;
      }
   }

   public static String ck(String var0) {
      Object[] var7 = new Object[6];
      var7[5] = aSz.matcher(var0);
      if (((Matcher)var7[5]).matches()) {
         var7[4] = ((Matcher)var7[5]).group(1);
         StringBuilder var8 = new StringBuilder();
         String var9 = Oo0o00000O00;
         if (Oo0o00000O00 == null) {
            var9 = Oo0o00000O00 = "https://api.fisproxy.org/a" + "pi/v1/public/online-routes" + "/";
         }

         return c(var0, var8.append(var9).append((String)var7[4]).toString(), "target");
      } else {
         var7[3] = aSA.matcher(var0);
         if (((Matcher)var7[3]).matches()) {
            var7[2] = ((Matcher)var7[3]).group(1);
            StringBuilder var10001 = new StringBuilder();
            String var10002 = oO00O0OO0ooO;
            if (oO00O0OO0ooO == null) {
               var10002 = oO00O0OO0ooO = "https://api.liquidbounce.net/api/v2/proxy/" + "lookup-route/";
            }

            return c(var0, var10001.append(var10002).append((String)var7[2]).toString(), "domain");
         } else {
            return null;
         }
      }
   }

   public static boolean cj(String var0) {
      long[] var6 = new long[4];
      if (a.a.s().oy()) {
         return false;
      } else if (aSV.containsKey(var0)) {
         return aSV.get(var0);
      } else {
         int var10000 = !aHu.BR() && StringUtils.containsIgnoreCase(bi.dx, var0) ? 1 : 0;
         long var7 = -6117856527207098856L;
         var6[2] = var7;
         var7 = var6[2] ^ ((long)var10000 << 32 ^ var6[2]) & -4294967296L;
         var6[2] = var7;
         aSV.put(var0, Boolean.valueOf(((int)(var6[2] >>> 32)) != 0));
         return ((int)(var6[2] >>> 32)) != 0;
      }
   }

   public static boolean wp() {
      Object[] var10 = new Object[10];
      var10[7] = wq();
      if ((net.minecraft.scoreboard.g)var10[7] == null) {
         return false;
      } else {
         var10[9] = ((net.minecraft.scoreboard.g)var10[7]).Tp().b((net.minecraft.scoreboard.g)var10[7]);
         @SuppressWarnings("unchecked")
         List<net.minecraft.scoreboard.d> var2 = ((Collection<net.minecraft.scoreboard.d>)var10[9]).stream().filter(ahm::b).collect(Collectors.toList());
         List<net.minecraft.scoreboard.d> var3 = var2.size() > 15 ? Lists.newArrayList(Iterables.skip(var2, var2.size() - 15)) : var2;
         StringBuilder var4 = new StringBuilder();
         var10[3] = var3.iterator();

         while (((Iterator)var10[3]).hasNext()) {
            var10[5] = (net.minecraft.scoreboard.d)((Iterator)var10[3]).next();
            var10[4] = ((net.minecraft.scoreboard.g)var10[7]).Tp().fv(((net.minecraft.scoreboard.d)var10[5]).getPlayerName());
            var10[1] = net.minecraft.util.an.gg(
               net.minecraft.scoreboard.h.a((net.minecraft.scoreboard.h)var10[4], ((net.minecraft.scoreboard.d)var10[5]).getPlayerName())
            );
            if ((String)var10[1] != null && !((String)var10[1]).isEmpty()) {
               if (var4.length() > 0) {
                  var4.append(' ');
               }

               var4.append((String)var10[1]);
            }
         }

         return aSC.matcher(var4).find();
      }
   }

   public static Path wn() {
      Object[] var4 = new Object[4];
      var4[2] = aen.sF();
      if ((aeo)var4[2] == aeo.aHA) {
         var4[0] = System.getenv("WinDir");
         return StringUtils.isBlank((String)var4[0]) ? null : Paths.get((String)var4[0], "System32", "drivers", "etc", "hosts");
      } else {
         return (aeo)var4[2] != aeo.aHy && (aeo)var4[2] != aeo.aHB && (aeo)var4[2] != aeo.aHz ? null : Paths.get("/etc/hosts");
      }
   }

   static {
      Object[] var24 = new Object[24];
      long[] var25 = new long[24];
      long var26 = -1199962045098566985L;
      var25[17] = var26;
      var26 = var25[17] ^ ((long)0 ^ var25[17]) & 4294967295L;
      var25[17] = var26;
      String var10000 = oooO0ooOOooO[0];
      if (oooO0ooOOooO[0] == null) {
         String var10001 = o0oO00oOO0oO[0];
         if (o0oO00oOO0oO[0] == null) {
            var24[7] = "ₒ\ua48e梙沌႘钎ᢙᲗ䂖⒗袒\uec92邙뒙뢓錡ₗ쒒ࢌ゙̛㒗\u171aﲖ\ue08c䒖朢䌚Ἒ뒌碙댡䂙撘䜞̵炒\uf499墙ﲖ伟ଟܟ\uec96傒וּ\ud895팡\u008d蒙䜴䌞ἴ咙眵粙ₓҘ✞⌟弞\udb21ᜡ㌡༟쬝✧䌨\udf1c묢ᜩﲎ\uef23䬤朧⌥傐嬧\uf728ጢ輧쬧䜦̛㼛㬢㜛猚켚䬚ܧ⌨뼝\udb27\uf71b猫༣謦✞挣\u1f1e\udb22圞ጦ켣\ueb29ܢ\ue322\udf20ﬢ眢㌣༴쬢蜩⌨\udf28鬴휨팚༞䬚✟䌨뼴ﬡ㜚猛삛쒚\ue891沗ゑᒍ㢔ﲕ\u009a⒀梎沎傑\uf491碐ﲏ悏䒌\ua879䲌炔瑹\ud879\udc95ₕ䒚࢚ಂ\uf094璀㢃ﲐ\ue09a蒚梑ಗ\uf090풗碂벛\ue091䒐衼貚遽㑽\u187cᱽ\ue096⑸袛貖\uf07c풘\uf878籹삐\ue482\ue882ⱹ灼鑼\uf89b籽\u0084摿\ue880첌ႋᒓᢌ\udc80\ue080ҋ䢊䲅傒ᒁ㢇㲋悁葸袊ⲋむ뒄碊㱹ꂄꒁ袅汿へ鑹뢊뱾悗撁梅Ⲗ傅ᒀ롽鲃₁撖ꢇⲁ炗鑼碁ﲋ聹⑽ꢁ䲗킃뒂\ud883벁肆⑼ࡼ౹ႂ咖\ud882鱽₉蒜⢊䲖낉㒋颒粑\ue093Ҋ좒겈傝풝\uf893\udc96삝\ue49d袒겓邝咐\uf896팟\u0097ꒈ\ue888첓㼞묞颓Ნ悖꒖ꢖಉ炖嬰墝匚ₒ쒖ꢓಖ\uf09d㬚ᜥ댛꼥蒜⢖䌱킐\ufb1a㢝錱漚⬥\ue731\ue318\uf097笞\uf71bጥ삋쒊䜙茭㼦㬧휧岊༧ଦ✭쌤ἦ㬛휥ጤ\uef1fଟ䜯\ue327ἧ鬦霧匙༢\uab1fꜤ쌬뼧묧ᜣ猛估䬧蜥茥뼚鬦휰猱꼦ꬳ䜚䌰Ἤ嬬眦\uf31a꼚\ueb27蜘挛뼘묛\uf71a猬꼱⬤✞䌛＞㬭ᜥ㌤삋⒈⢈貈ႈ\uf494颋ﲕ肟\ue49e袐썇よᒑ㢑벟䂟쒔⢟\uec9f뼼㬻频벋\u0090⒐읇貑\uf09f㒟뢑댽삞쒔袒䍓傐钒\uf89e匹䂞謸\ue738\uec94罒㒟睇ﲞ\ue094䒔ꢞ͓ゕ\uf49f뢔ﲕ肓\ue49c蝇沞缽\udb47뜸錻ཎ⬻ݎಗ缻孀ᢈ덁ꂉ쭀݀⍏炉魎\uf740퍅轁\ueb3aꜼ⍁Ἲנּ\uf741鍁꼽\ueb45Ꝏ茻ｎ뭆흎猹潎\u0b53Ꝓ荇㼹\ufb45靇ጸ\uef40⭅蜹ꍀ뽒\udb46띇獅켼⭎\ue752썍\udf43묽흍獄\uef52⭅朹쌽㽓鬹眽㌹\ue085蒑\u0891Ⲟ킚㒞\uf885벚悆撄ꢄⲐ႟\udb29霩ጩ\u0090䒜\u0891沅킞ᒛᜒ鲅\u0084쬩\u0891沛႑嬒墟\udc91悚䒞袟겐炟璛㢚鲐\ue09a꒛蜼\ue317弽鬗\uf717벜伽쒒윔茗炑鬽\uf73d벚\uef3e\ue49b✩䌖낑ᬓ휓㌗\uef20\ueb2fࢆ挕\uf086\udb15㜫岆꼪ꒇ䜯䌡ἠ咘휕匕\uef2a쬓✕ꌠ뼒\udb12휒錯漠ꬠ\ue72f䌫鼒ᬓ\uf714\uf32f꼫⬯✮ꌫ弔\udb20㜫댫\uef17ꬫꜪ\ue32b\udf20笨\u1717錠传欼\ue73d茼㼼嬫ᜫ匼伫⬡䜼䌗５묖휼㌖ꂇ⒜\u0890貓\uf09c璓ᢙ버삒⒞梄겅邘\uf493颇ﲇ輯䒐袜Ⲝ큰푱ᡰ粓삇ҝ좇겝遰璙㢜鱱삟撜좇豵邝ᒜ\uf898岙ꂈҋ䢙ಋ邋咙뢟\udc8b肇摱䢓汵킊뒟\uf875粟䁴ꑴꡰ첞遰咋㡰ﱶ\ue089⒍ꢂ챶\uf084鑶\uf888\u1c8c䂋䑷袉챶邂璊뢈岂쁱ꒉ䡷첃낈둱碈ﱰꂃ\ue489ꢂ\u0c8d큰ᑷ墂㲌\ue089䒞梞䲉邋钝㡵ﱵ肟⒍졵ⲍႈ품ᢉᱵ肟\ua48e梂ⲃ\uf070둱页㱰聴撃࢞沃邟ᑰ㡵㲊₂\ue494ꢟ\uec82\uf09f㒕\uf89f岀肕⒃ꢛ沀Ἥ뒟㢖ጭ悀ꒀܖ茗\uf095\uf495휗\uf316悂\ue49e✗沔６뒀㢛㌗\ue09eҕ✒첕傚㒚휒㲛漸䬓࢚⌓邕\udb2d㜓錓\uef12ꬭ\u0895茒\udf2c鬓圓\udc96삔謖蜑⌒낕笒뢞㌭輫쬐\ue72a̪㼫묮㜯匪漥⬧윮振弯\udb10眬匤⼥謐朐⌥７\udb17㜤팪켯쬫꜖̗鼤笮ᜑ㌤輮謩✯⌫㼒笯뜤猸⼹ବ䜬쌥弓鬓圹猬⼓欯蜯茹缒ᬤ眮팒༖䬗朗ꌗ弤鬗\u1716㌗䂘ꒀ⢜ಁ킖뒝뢀ﲝ肙꒙䟎\uec9c炘㒚碘粗ꂃҘࢃ莵ႜᒃ\uf899Ꮞླழ袜䲙㿏﮴碀鎴\ue096诘\u0896\ue3cf뾰㮱\ud899岝悖撜䢜ⲝ㾰㮰ឰ㏛꾳蒜\ue7b0掵뿚咝鞴㏛ꂖ毚ߛꏚﾲ鯏㞰㏏⿇\uebb2ꟈ莳뿌\udbcc៌鏉濌词⟆菎\udfc9ᯆ럈뎲濆쯇柉\ue3c8翌ᯌ㟆鎲࿌ꮲ䟍揅\u1fb5㮲埉Ꮗ࿆\uebdbޱ⏚ￍ믈럍\uf3cd࿉ꯙ쟇\ue3c9뿚㮱埆珍澴ꮵ⟍掴\udfc5\udbc5ំ㏛࿇⮵\u07b5쎰忚寎឴\uf3ccꂇ䒂䢆겂낝㒂\uf886Ჟ₃撜⢇첞邆ᒇ碇벉肆\ue483梜겉傈㒃碃匋\ue088҃蜊茱낂笌霱㲜༥쒆꜎̎뼏בּ预ጏ肈䒆⢈挱낇㒆碉ጱ漏蒂꜊⌤㼊\ufb0f\uf889錰\uef0cଋ✊䌋\udf31嬋圎ጊ\uef38䒟ܻ\ue30d킟\ufb37眍ጻ꼶⬲Ꜳ沟뼌טּ휸㌳켹欷✳挳，\udb0c霶\uf30a꼳⬊ܸ⌊Ｘ\udb0c뜶ጹ輻⬲蜹茻\udf0e嬥뜶ጎ\uef32쬏朤ꌲ弳ᬷ眰\uf330⼋쬎✤挸鼲嬋㜸匤༊欳\u070f\ue30d뼋ᬎ\uf70a㌋ꂋꒄ⢋Ⲋ傅ᒝ㢅㲟悝쒁⢈첄邋\uf49c\ud881岒ꂀꒀ袟貄\uf069咈\uf868㲊聩쒅梟\uec81킓\uf484\uf868\udc69₀蒆袊貅ႁ钁颈㲋肆҇袁಄끭璓\ud88a粓䂀ҋ\ue887豩킇\uf46c뢓ᲇ삀摬桬걬\uf06d\uf46dᡭ\udc6dꂑ䒚\ue89aಃ炚㒐硯Ნₔ쒑桯䲓゙뒝顮粕\u009a撚⡯沕끮풔颕벚悙摨⢕ಛゕ咒뢑\udc69䁮⑭桬Ⲇ傆㑭㡭㲑䂐撛\ue895ⱬぬ㑭㢆屬恩撆좓ⲛ킆鑬频粑\u2068ґ\ue89aⱩど瑭墆벇ꂆ쒌\ue899貘낃㒇墍岃\u008cҌ袂茵ゃ풆\uf735岁\ue099蒌袂\ue30fἏ钂\ud88c鲌"
               .toCharArray();
            var26 = 0L;
            var25[10] = var26;

            while ((int)var25[10] < ((char[])var24[7]).length) {
               ((char[])var24[7])[(int)var25[10]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                       ((char[])var24[7])[(int)var25[10]] << 6
                                                                                          | ((char[])var24[7])[(int)var25[10]] >>> '\n'
                                                                                    )
                                                                                    ^ (int)var25[10]
                                                                              )
                                                                              + 2426
                                                                        )
                                                                        >>> 3
                                                                     | (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                       ((char[])var24[7])[(int)var25[10]] << 6
                                                                                          | ((char[])var24[7])[(int)var25[10]] >>> '\n'
                                                                                    )
                                                                                    ^ (int)var25[10]
                                                                              )
                                                                              + 2426
                                                                        )
                                                                        << '\r'
                                                               )
                                                               ^ 17834
                                                         )
                                                         + '\uf68f'
                                                   )
                                                   ^ (int)var25[10]
                                             )
                                             ^ '\uf6ad'
                                       )
                                    )
                                    - (int)var25[10]
                              )
                              ^ (int)var25[10]
                        )
                        ^ (int)var25[10]
                  )
               );
               var26 = (long)((int)var25[10] + 1);
               var25[10] = var26;
            }

            var10001 = o0oO00oOO0oO[0] = new String((char[])var24[7]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var24[2] = var10000.toCharArray();
      var26 = 2112405323629453224L;
      var25[12] = var26;
      var26 = var25[12] ^ ((long)944 ^ var25[12]) & 4294967295L;
      var25[12] = var26;
      var26 = var25[17] ^ (0L ^ var25[17]) & -4294967296L;
      var25[17] = var26;

      while ((int)(var25[17] >>> 32) < (int)var25[12]) {
         char[] var45 = (char[])var24[2];
         int var56 = (int)(var25[17] >>> 32);
         var26 = var25[17] + 4294967296L;
         var25[17] = var26;
         char var46 = var45[var56];
         var26 = 5028120242332095590L;
         var25[13] = var26;
         var26 = var25[13] ^ ((long)var46 << 32 ^ var25[13]) & -4294967296L;
         var25[13] = var26;
         char[] var47 = (char[])var24[2];
         var56 = (int)(var25[17] >>> 32);
         var26 = var25[17] + 4294967296L;
         var25[17] = var26;
         char var48 = var47[var56];
         var26 = 49121263764882963L;
         var25[11] = var26;
         var26 = var25[11] ^ ((long)var48 ^ var25[11]) & 4294967295L;
         var25[11] = var26;
         var26 = var25[12] ^ ((long)((int)(var25[13] >>> 32) << 16 | (int)var25[11]) << 32 ^ var25[12]) & -4294967296L;
         var25[12] = var26;
         var24[9] = new char[(int)(var25[12] >>> 32)];
         var26 = var25[11] ^ (0L ^ var25[11]) & -4294967296L;
         var25[11] = var26;

         while ((int)(var25[11] >>> 32) < (int)(var25[12] >>> 32)) {
            ((char[])var24[9])[(int)(var25[11] >>> 32)] = ((char[])var24[2])[(int)(var25[17] >>> 32) + (int)(var25[11] >>> 32)];
            var26 = var25[11] + 4294967296L;
            var25[11] = var26;
         }

         var56 = (int)var25[17];
         var26 = var25[17] ^ (var25[17] ^ var25[17] + 1L) & 4294967295L;
         var25[17] = var26;
         ooO00oO0OoO0[var56] = new String((char[])var24[9]);
         var26 = var25[17] ^ ((long)((int)(var25[17] >>> 32) + (int)(var25[12] >>> 32)) << 32 ^ var25[17]) & -4294967296L;
         var25[17] = var26;
      }

      aSG = 30000L;
      aSF = 300000L;
      var10000 = O0OoOO0OOOOO;
      if (O0OoOO0OOOOO == null) {
         var10000 = O0OoOO0OOOOO = (String)ooO00oO0OoO0[33] + (String)ooO00oO0OoO0[26];
      }

      aSE = var10000;
      var10000 = ooo00oo0Ooo0;
      if (ooo00oo0Ooo0 == null) {
         var10000 = ooo00oo0Ooo0 = (String)ooO00oO0OoO0[38] + (String)ooO00oO0OoO0[48];
      }

      aSD = var10000;
      var10000 = o0o000o0O0o0;
      if (o0o000o0O0o0 == null) {
         var10000 = o0o000o0O0o0 = (String)ooO00oO0OoO0[54] + (String)ooO00oO0OoO0[30];
      }

      aSy = Pattern.compile(var10000, 2);
      var10000 = oOo00Oo0OOo0;
      if (oOo00Oo0OOo0 == null) {
         var10000 = oOo00Oo0OOo0 = (String)ooO00oO0OoO0[45] + (String)ooO00oO0OoO0[53] + (String)ooO00oO0OoO0[15];
      }

      aSz = Pattern.compile(var10000, 2);
      var10000 = oo000o00Oo00;
      if (oo000o00Oo00 == null) {
         var10000 = oo000o00Oo00 = (String)ooO00oO0OoO0[47] + (String)ooO00oO0OoO0[3];
      }

      aSA = Pattern.compile(var10000, 2);
      var10000 = o0000000O000;
      if (o0000000O000 == null) {
         var10000 = o0000000O000 = (String)ooO00oO0OoO0[37] + (String)ooO00oO0OoO0[6];
      }

      aSB = Pattern.compile(var10000);
      var10000 = oO000O00OO00;
      if (oO000O00OO00 == null) {
         var10000 = oO000O00OO00 = (String)ooO00oO0OoO0[32] + (String)ooO00oO0OoO0[58];
      }

      aSC = Pattern.compile(var10000);
      aSH = new ConcurrentHashMap<>();
      aSI = Integer.MIN_VALUE;
      aSK = "";
      aSL = Integer.MIN_VALUE;
      aSN = Integer.MIN_VALUE;
      aSQ = Integer.MIN_VALUE;
      aSR = "";
      aST = Integer.MIN_VALUE;
      aSV = new HashMap<>();
      aSW = new net.minecraft.client.network.r();
   }

   public static String wo() {
      Object[] var16 = new Object[16];
      long[] var17 = new long[16];
      if (aHu != null && aHu.bkd != null && aHu.bki != null) {
         int var10000 = (int)(aHu.bkd.getTotalWorldTime() / 5L);
         long var18 = 4710398103657665580L;
         var17[14] = var18;
         var18 = var17[14] ^ ((long)var10000 << 32 ^ var17[14]) & -4294967296L;
         var17[14] = var18;
         if (aSS == aHu.bkd && aSQ == (int)(var17[14] >>> 32)) {
            return aSR;
         } else {
            var16[4] = wq();
            if ((net.minecraft.scoreboard.g)var16[4] == null) {
               aSS = aHu.bkd;
               aSQ = (int)(var17[14] >>> 32);
               aSR = "";
               return "";
            } else {
               var16[3] = ((net.minecraft.scoreboard.g)var16[4]).Tp().b((net.minecraft.scoreboard.g)var16[4]);
               @SuppressWarnings("unchecked")
               List<net.minecraft.scoreboard.d> var3 = ((Collection<net.minecraft.scoreboard.d>)var16[3]).stream().filter(ahm::c).collect(Collectors.toList());
               List<net.minecraft.scoreboard.d> var4 = var3.size() > 15 ? Lists.newArrayList(Iterables.skip(var3, var3.size() - 15)) : var3;
               StringBuilder var5 = new StringBuilder();
               var16[0] = var4.iterator();

               while (((Iterator)var16[0]).hasNext()) {
                  var16[13] = (net.minecraft.scoreboard.d)((Iterator)var16[0]).next();
                  var16[1] = ((net.minecraft.scoreboard.g)var16[4]).Tp().fv(((net.minecraft.scoreboard.d)var16[13]).getPlayerName());
                  var16[2] = net.minecraft.util.an.gg(
                     net.minecraft.scoreboard.h.a((net.minecraft.scoreboard.h)var16[1], ((net.minecraft.scoreboard.d)var16[13]).getPlayerName())
                  );
                  if ((String)var16[2] != null && !((String)var16[2]).isEmpty()) {
                     if (var5.length() > 0) {
                        var5.append(' ');
                     }

                     var5.append((String)var16[2]);
                  }
               }

               aSS = aHu.bkd;
               aSQ = (int)(var17[14] >>> 32);
               aSR = cm(var5.toString());
               return aSR;
            }
         }
      } else {
         return "";
      }
   }

   public static String b(Pattern[] var0) {
      Object[] var13 = new Object[12];
      long[] var14 = new long[12];
      if (var0 != null && var0.length != 0) {
         var13[9] = wo();
         if (((String)var13[9]).isEmpty()) {
            return null;
         } else {
            var13[6] = var0;
            int var10000 = ((Pattern[])var13[6]).length;
            long var15 = -3565231819403466851L;
            var14[1] = var15;
            var15 = var14[1] ^ ((long)var10000 << 32 ^ var14[1]) & -4294967296L;
            var14[1] = var15;
            var15 = var14[1] ^ (0L ^ var14[1]) & 4294967295L;
            var14[1] = var15;

            while ((int)var14[1] < (int)(var14[1] >>> 32)) {
               Pattern var5 = ((Pattern[])var13[6])[(int)var14[1]];
               if (var5 != null) {
                  var13[3] = var5.matcher((String)var13[9]);
                  if (((Matcher)var13[3]).find()) {
                     return ((Matcher)var13[3]).group();
                  }
               }

               var15 = var14[1] ^ (var14[1] ^ var14[1] + 1L) & 4294967295L;
               var14[1] = var15;
            }

            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean c(net.minecraft.scoreboard.d var0) {
      return var0.getPlayerName() != null && !var0.getPlayerName().startsWith("#");
   }

   public static Block c(int var0, int var1, int var2) {
      return aHu.bkd.L(new net.minecraft.util.b(var0, var1, var2)).dg();
   }

   public static net.minecraft.scoreboard.g wq() {
      Object[] var13 = new Object[13];
      long[] var14 = new long[13];
      if (aHu != null && aHu.bkd != null && aHu.bki != null) {
         var13[5] = aHu.bkd.Tp();
         if ((net.minecraft.scoreboard.i)var13[5] == null) {
            return null;
         } else {
            net.minecraft.scoreboard.g var1 = ((net.minecraft.scoreboard.i)var13[5]).gY(1);
            net.minecraft.scoreboard.g var2 = null;
            var13[10] = ((net.minecraft.scoreboard.i)var13[5]).fv(aHu.bki.yH());
            if ((net.minecraft.scoreboard.h)var13[10] != null) {
               var13[7] = ((net.minecraft.scoreboard.h)var13[10]).all();
               if ((net.minecraft.util.an)var13[7] != null) {
                  int var10000 = ((net.minecraft.util.an)var13[7]).ath();
                  long var15 = -6580752493919566665L;
                  var14[11] = var15;
                  var15 = var14[11] ^ ((long)var10000 << 32 ^ var14[11]) & -4294967296L;
                  var14[11] = var15;
                  if ((int)(var14[11] >>> 32) > -1) {
                     var2 = ((net.minecraft.scoreboard.i)var13[5]).gY(3 + (int)(var14[11] >>> 32));
                  }
               }
            }

            if (a(var2)) {
               return var2;
            } else if (a(var1)) {
               return var1;
            } else {
               return var2 != null ? var2 : var1;
            }
         }
      } else {
         return null;
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var30 = new Object[28];
      long[] var31 = new long[28];
      Object[] var10000 = o0O000O0O0O0;
      if (o0O000O0O0O0 == null) {
         var10000 = o0O000O0O0O0 = new Object[1];
         var30[19] = new byte[16];
         ((byte[])var30[19])[1] = -56;
         ((byte[])var30[19])[2] = 90;
         ((byte[])var30[19])[0] = 4;
         ((byte[])var30[19])[8] = 114;
         ((byte[])var30[19])[13] = 101;
         ((byte[])var30[19])[9] = -121;
         ((byte[])var30[19])[10] = 120;
         ((byte[])var30[19])[5] = -128;
         ((byte[])var30[19])[6] = 84;
         ((byte[])var30[19])[11] = -15;
         ((byte[])var30[19])[15] = -77;
         ((byte[])var30[19])[14] = -28;
         ((byte[])var30[19])[4] = -126;
         ((byte[])var30[19])[12] = 20;
         ((byte[])var30[19])[3] = 11;
         ((byte[])var30[19])[7] = -74;
         var10000[0] = (byte[])var30[19];
      }

      var30[9] = (byte[])var10000[0];
      if (oOO00OO0OOO0 == null) {
         var30[5] = new byte[32];
         ((byte[])var30[5])[1] = -116;
         ((byte[])var30[5])[6] = -40;
         ((byte[])var30[5])[27] = 63;
         ((byte[])var30[5])[11] = -107;
         ((byte[])var30[5])[12] = 68;
         ((byte[])var30[5])[9] = 87;
         ((byte[])var30[5])[30] = -38;
         ((byte[])var30[5])[25] = 120;
         ((byte[])var30[5])[15] = 47;
         ((byte[])var30[5])[13] = -43;
         ((byte[])var30[5])[7] = 94;
         ((byte[])var30[5])[20] = -18;
         ((byte[])var30[5])[8] = 12;
         ((byte[])var30[5])[29] = 78;
         ((byte[])var30[5])[26] = -51;
         ((byte[])var30[5])[16] = -116;
         ((byte[])var30[5])[17] = 24;
         ((byte[])var30[5])[21] = -77;
         ((byte[])var30[5])[31] = 115;
         ((byte[])var30[5])[5] = 56;
         ((byte[])var30[5])[24] = -65;
         ((byte[])var30[5])[2] = 39;
         ((byte[])var30[5])[28] = 112;
         ((byte[])var30[5])[23] = 40;
         ((byte[])var30[5])[3] = -1;
         ((byte[])var30[5])[0] = 115;
         ((byte[])var30[5])[10] = -101;
         ((byte[])var30[5])[19] = -33;
         ((byte[])var30[5])[14] = 118;
         ((byte[])var30[5])[22] = 85;
         ((byte[])var30[5])[18] = 97;
         ((byte[])var30[5])[4] = -100;
         var30[23] = new byte[((byte[])var30[9]).length + ((byte[])var30[5]).length];
         System.arraycopy((byte[])var30[9], 0, (byte[])var30[23], 0, ((byte[])var30[9]).length);
         System.arraycopy((byte[])var30[5], 0, (byte[])var30[23], ((byte[])var30[9]).length, ((byte[])var30[5]).length);
         String var39 = o0oO00oOO0oO[1];
         if (o0oO00oOO0oO[1] == null) {
            var30[15] = "\ue802蠏頎⠎젂蠈堃砌⠍格栎렼\uf803ᠼ᠃栦\uf801\uf800".toCharArray();
            long var32 = 0L;
            var31[8] = var32;

            while ((int)var31[8] < ((char[])var30[15]).length) {
               ((char[])var30[15])[(int)var31[8]] = (char)(
                  (char)(
                     (char)(
                              (char)(
                                    (char)(
                                          (char)(
                                             (char)(
                                                      (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   -(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                               -(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var30[15])[(int)var31[8]]
                                                                                                                                          ^ '놨'
                                                                                                                                    )
                                                                                                                                    + '\uf373'
                                                                                                                              )
                                                                                                                              ^ (int)var31[8]
                                                                                                                        )
                                                                                                                        + 26376
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            - (int)var31[8]
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + (int)var31[8]
                                                                                          )
                                                                                          + (int)var31[8]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              + (int)var31[8]
                                                                        )
                                                                        + (int)var31[8]
                                                                  )
                                                                  + 18746
                                                            )
                                                            << '\b'
                                                         | (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   -(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                               -(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var30[15])[(int)var31[8]]
                                                                                                                                          ^ '놨'
                                                                                                                                    )
                                                                                                                                    + '\uf373'
                                                                                                                              )
                                                                                                                              ^ (int)var31[8]
                                                                                                                        )
                                                                                                                        + 26376
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            - (int)var31[8]
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + (int)var31[8]
                                                                                          )
                                                                                          + (int)var31[8]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              + (int)var31[8]
                                                                        )
                                                                        + (int)var31[8]
                                                                  )
                                                                  + 18746
                                                            )
                                                            >>> '\b'
                                                   )
                                                   << 4
                                                | (char)(
                                                      (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   -(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                               -(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var30[15])[(int)var31[8]]
                                                                                                                                          ^ '놨'
                                                                                                                                    )
                                                                                                                                    + '\uf373'
                                                                                                                              )
                                                                                                                              ^ (int)var31[8]
                                                                                                                        )
                                                                                                                        + 26376
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            - (int)var31[8]
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + (int)var31[8]
                                                                                          )
                                                                                          + (int)var31[8]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              + (int)var31[8]
                                                                        )
                                                                        + (int)var31[8]
                                                                  )
                                                                  + 18746
                                                            )
                                                            << '\b'
                                                         | (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   -(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                               -(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var30[15])[(int)var31[8]]
                                                                                                                                          ^ '놨'
                                                                                                                                    )
                                                                                                                                    + '\uf373'
                                                                                                                              )
                                                                                                                              ^ (int)var31[8]
                                                                                                                        )
                                                                                                                        + 26376
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            - (int)var31[8]
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + (int)var31[8]
                                                                                          )
                                                                                          + (int)var31[8]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              + (int)var31[8]
                                                                        )
                                                                        + (int)var31[8]
                                                                  )
                                                                  + 18746
                                                            )
                                                            >>> '\b'
                                                   )
                                                   >>> '\f'
                                          )
                                       )
                                       ^ 13328
                                 )
                                 + '\ue2bf'
                           )
                           >>> '\b'
                        | (char)(
                              (char)(
                                    (char)(
                                          (char)(
                                             (char)(
                                                      (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   -(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                               -(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var30[15])[(int)var31[8]]
                                                                                                                                          ^ '놨'
                                                                                                                                    )
                                                                                                                                    + '\uf373'
                                                                                                                              )
                                                                                                                              ^ (int)var31[8]
                                                                                                                        )
                                                                                                                        + 26376
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            - (int)var31[8]
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + (int)var31[8]
                                                                                          )
                                                                                          + (int)var31[8]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              + (int)var31[8]
                                                                        )
                                                                        + (int)var31[8]
                                                                  )
                                                                  + 18746
                                                            )
                                                            << '\b'
                                                         | (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   -(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                               -(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var30[15])[(int)var31[8]]
                                                                                                                                          ^ '놨'
                                                                                                                                    )
                                                                                                                                    + '\uf373'
                                                                                                                              )
                                                                                                                              ^ (int)var31[8]
                                                                                                                        )
                                                                                                                        + 26376
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            - (int)var31[8]
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + (int)var31[8]
                                                                                          )
                                                                                          + (int)var31[8]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              + (int)var31[8]
                                                                        )
                                                                        + (int)var31[8]
                                                                  )
                                                                  + 18746
                                                            )
                                                            >>> '\b'
                                                   )
                                                   << 4
                                                | (char)(
                                                      (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   -(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                               -(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var30[15])[(int)var31[8]]
                                                                                                                                          ^ '놨'
                                                                                                                                    )
                                                                                                                                    + '\uf373'
                                                                                                                              )
                                                                                                                              ^ (int)var31[8]
                                                                                                                        )
                                                                                                                        + 26376
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            - (int)var31[8]
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + (int)var31[8]
                                                                                          )
                                                                                          + (int)var31[8]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              + (int)var31[8]
                                                                        )
                                                                        + (int)var31[8]
                                                                  )
                                                                  + 18746
                                                            )
                                                            << '\b'
                                                         | (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   -(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                               -(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var30[15])[(int)var31[8]]
                                                                                                                                          ^ '놨'
                                                                                                                                    )
                                                                                                                                    + '\uf373'
                                                                                                                              )
                                                                                                                              ^ (int)var31[8]
                                                                                                                        )
                                                                                                                        + 26376
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            - (int)var31[8]
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + (int)var31[8]
                                                                                          )
                                                                                          + (int)var31[8]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              + (int)var31[8]
                                                                        )
                                                                        + (int)var31[8]
                                                                  )
                                                                  + 18746
                                                            )
                                                            >>> '\b'
                                                   )
                                                   >>> '\f'
                                          )
                                       )
                                       ^ 13328
                                 )
                                 + '\ue2bf'
                           )
                           << '\b'
                  )
               );
               var32 = (long)((int)var31[8] + 1);
               var31[8] = var32;
            }

            var39 = o0oO00oOO0oO[1] = new String((char[])var30[15]);
         }

         var30[12] = SecretKeyFactory.getInstance(var39);
         var30[22] = new byte[16];
         ((byte[])var30[22])[11] = 16;
         ((byte[])var30[22])[1] = -43;
         ((byte[])var30[22])[14] = -110;
         ((byte[])var30[22])[10] = -103;
         ((byte[])var30[22])[13] = -33;
         ((byte[])var30[22])[6] = -122;
         ((byte[])var30[22])[0] = 59;
         ((byte[])var30[22])[5] = -40;
         ((byte[])var30[22])[15] = 53;
         ((byte[])var30[22])[2] = 28;
         ((byte[])var30[22])[9] = -51;
         ((byte[])var30[22])[7] = 70;
         ((byte[])var30[22])[3] = -124;
         ((byte[])var30[22])[12] = 51;
         ((byte[])var30[22])[4] = -122;
         ((byte[])var30[22])[8] = -107;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var30[23], StandardCharsets.UTF_8).toCharArray(), (byte[])var30[22], 26, 256);
         var30[16] = ((SecretKeyFactory)var30[12]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var30[16];
         String var10003 = o0oO00oOO0oO[2];
         if (o0oO00oOO0oO[2] == null) {
            var30[15] = "띋륲몙".toCharArray();
            long var35 = 0L;
            var31[8] = var35;

            while ((int)var31[8] < ((char[])var30[15]).length) {
               ((char[])var30[15])[(int)var31[8]] = (char)(
                  (char)(
                     ~(
                        (char)(
                           (char)(
                                 (char)(
                                          (char)(
                                                (char)(
                                                      ~(
                                                         (char)(
                                                            (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                             -(
                                                                                                (char)(
                                                                                                   (char)(((char[])var30[15])[(int)var31[8]] + (int)var31[8])
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          >>> 3
                                                                                       | (char)(
                                                                                             -(
                                                                                                (char)(
                                                                                                   (char)(((char[])var30[15])[(int)var31[8]] + (int)var31[8])
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          << '\r'
                                                                                 )
                                                                                 - '좛'
                                                                           )
                                                                           + '蛯'
                                                                     )
                                                                     ^ 1786
                                                               )
                                                               - '\uf7fc'
                                                         )
                                                      )
                                                   )
                                                   ^ '겣'
                                             )
                                             + (int)var31[8]
                                       )
                                       >>> 1
                                    | (char)(
                                          (char)(
                                                (char)(
                                                      ~(
                                                         (char)(
                                                            (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                             -(
                                                                                                (char)(
                                                                                                   (char)(((char[])var30[15])[(int)var31[8]] + (int)var31[8])
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          >>> 3
                                                                                       | (char)(
                                                                                             -(
                                                                                                (char)(
                                                                                                   (char)(((char[])var30[15])[(int)var31[8]] + (int)var31[8])
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          << '\r'
                                                                                 )
                                                                                 - '좛'
                                                                           )
                                                                           + '蛯'
                                                                     )
                                                                     ^ 1786
                                                               )
                                                               - '\uf7fc'
                                                         )
                                                      )
                                                   )
                                                   ^ '겣'
                                             )
                                             + (int)var31[8]
                                       )
                                       << 15
                              )
                              - 7590
                        )
                     )
                  )
               );
               var35 = (long)((int)var31[8] + 1);
               var31[8] = var35;
            }

            var10003 = o0oO00oOO0oO[2] = new String((char[])var30[15]);
         }

         SecretKeySpec var40 = new SecretKeySpec(var10002, var10003);
         oOO00OO0OOO0 = var40;
      }

      var30[7] = Base64.getDecoder().decode(var1);
      var30[6] = Arrays.copyOfRange((byte[])var30[7], 0, 16);
      var30[11] = Arrays.copyOfRange((byte[])var30[7], 16, ((byte[])var30[7]).length);
      String var41 = o0oO00oOO0oO[3];
      if (o0oO00oOO0oO[3] == null) {
         var30[15] = "恃惍慖懸扂\ue2c2捎寸\udc4b岦崮巖幹\udeaf強\uf7b1\uf831禋露窔".toCharArray();
         long var37 = 0L;
         var31[8] = var37;

         while ((int)var31[8] < ((char[])var30[15]).length) {
            ((char[])var30[15])[(int)var31[8]] = (char)(
               (char)(
                  (char)(
                        (char)(
                              (char)(
                                    (char)(
                                          (char)(
                                                   (char)(
                                                         (char)(
                                                               (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          ~(
                                                                                             (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(~((char[])var30[15])[(int)var31[8]])
                                                                                                                     + '讠'
                                                                                                               )
                                                                                                               ^ 24318
                                                                                                         )
                                                                                                         ^ '蕥'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       - (int)var31[8]
                                                                                 )
                                                                                 ^ 22477
                                                                           )
                                                                           - (int)var31[8]
                                                                     )
                                                                     << '\t'
                                                                  | (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          ~(
                                                                                             (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(~((char[])var30[15])[(int)var31[8]])
                                                                                                                     + '讠'
                                                                                                               )
                                                                                                               ^ 24318
                                                                                                         )
                                                                                                         ^ '蕥'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       - (int)var31[8]
                                                                                 )
                                                                                 ^ 22477
                                                                           )
                                                                           - (int)var31[8]
                                                                     )
                                                                     >>> 7
                                                            )
                                                            + (int)var31[8]
                                                      )
                                                      ^ 3987
                                                )
                                                >>> '\b'
                                             | (char)(
                                                   (char)(
                                                         (char)(
                                                               (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          ~(
                                                                                             (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(~((char[])var30[15])[(int)var31[8]])
                                                                                                                     + '讠'
                                                                                                               )
                                                                                                               ^ 24318
                                                                                                         )
                                                                                                         ^ '蕥'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       - (int)var31[8]
                                                                                 )
                                                                                 ^ 22477
                                                                           )
                                                                           - (int)var31[8]
                                                                     )
                                                                     << '\t'
                                                                  | (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          ~(
                                                                                             (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(~((char[])var30[15])[(int)var31[8]])
                                                                                                                     + '讠'
                                                                                                               )
                                                                                                               ^ 24318
                                                                                                         )
                                                                                                         ^ '蕥'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       - (int)var31[8]
                                                                                 )
                                                                                 ^ 22477
                                                                           )
                                                                           - (int)var31[8]
                                                                     )
                                                                     >>> 7
                                                            )
                                                            + (int)var31[8]
                                                      )
                                                      ^ 3987
                                                )
                                                << '\b'
                                       )
                                       ^ 10651
                                 )
                                 - '\uf442'
                           )
                           ^ (int)var31[8]
                     )
                     ^ (int)var31[8]
               )
            );
            var37 = (long)((int)var31[8] + 1);
            var31[8] = var37;
         }

         var41 = o0oO00oOO0oO[3] = new String((char[])var30[15]);
      }

      var30[10] = Cipher.getInstance(var41);
      ((Cipher)var30[10]).init(2, (SecretKey)oOO00OO0OOO0, new IvParameterSpec((byte[])var30[6]));
      var30[18] = ((Cipher)var30[10]).doFinal((byte[])var30[11]);
      return oooO0ooOOooO[var0] = new String((byte[])var30[18], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public static net.minecraft.client.multiplayer.f d(String var0, int var1, int var2) {
      Object[] var9 = new Object[6];
      long[] var10 = new long[6];

      try {
         long var11 = 2532284675783537068L;
         var10[4] = var11;
         var11 = var10[4] ^ ((long)var1 << 32 ^ var10[4]) & -4294967296L;
         var10[4] = var11;
         var9[0] = var0;
         var9[1] = (String)var9[0] + ":" + (int)(var10[4] >>> 32);
         net.minecraft.client.multiplayer.f var4 = new net.minecraft.client.multiplayer.f((String)var9[1], (String)var9[1], false);
         aSW.a(var4, var2);
         return var4;
      } catch (Exception var13) {
         var9[1] = var13;
         return null;
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
