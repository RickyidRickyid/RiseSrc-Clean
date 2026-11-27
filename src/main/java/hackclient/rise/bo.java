package hackclient.rise;

import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.y;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.Packet;
import net.minecraft.network.ak;
import net.minecraft.network.play.server.aa;
import net.minecraft.network.play.server.ad;
import net.minecraft.network.play.server.ae;
import net.minecraft.network.play.server.ag;
import net.minecraft.network.play.server.ah;
import net.minecraft.network.play.server.t;
import net.minecraft.network.play.server.w;
import net.minecraft.network.play.server.x;
import net.minecraft.network.play.server.z;
import net.minecraft.util.s;
import net.minecraft.world.World;

public class bo extends am {
   public long eI;
   public boolean eH;
   public boolean eG;
   public static String Oo0o00000O00;
   public static String[] oOo00Oo0OOo0 = new String[1];
   public DataOutputStream ff;
   public String fc;
   public ByteArrayOutputStream fe;
   public boolean eM;
   public long fa;
   private static int[] o0000000O000;
   public int fd;
   public int eN;
   public static Object[] ooo00oo0Ooo0;
   public static UUID ev;
   public static String _obf_9;
   public boolean eW;
   public Set<UUID> eC;
   public static String oO00O0OO0ooO;
   public static String _obf_10;
   public Field eA;
   public byte eS;
   @EventLink
   public dk<es> fg;
   public int eO;
   public Object ex = new Object();
   public ItemStack[] eU;
   public String eZ;
   public byte eQ;
   public int eX;
   public List<byte[]> eB;
   public byte eT;
   public static int ew;
   public boolean eJ;
   public boolean eL;
   public int fb;
   public byte eR;
   public int eE;
   public Object ey = new Object();
   public boolean eY;
   public static Object o0o000o0O0o0;
   public static String[] oo000o00Oo00 = new String[4];
   public static Object[] O0OoOO0OOOOO = new Object[38];
   public Map<UUID, GameProfile> eD;
   public static String o0Oo000O0oO;
   public int eP;
   public boolean eK;
   @EventLink
   public dk<fh> fi;
   public Method ez;
   @EventLink
   public dk<Event_ff> fh;
   public ItemStack eV;
   public volatile boolean eF;
   private static int oO000O00OO00;
   private static boolean ooO00oO0OoO0;

   public Packet<?> b(Entity var1) {
      Object[] var3 = new Object[1];

      try {
         if (var1 instanceof EntityPlayer) {
            return new net.minecraft.network.play.server.n((EntityPlayer)var1);
         } else {
            if (this.ez == null) {
               this.ez = y.class.getDeclaredMethod("Xe");
               this.ez.setAccessible(true);
            }

            return (Packet<?>)this.ez.invoke(new y(var1, 0, 0, true));
         }
      } catch (Exception var4) {
         var3[0] = var4;
         return null;
      }
   }

   public byte[] a(byte[] var1, String var2, long var3, long var5) {
      try {
      Object[] var18 = new Object[11];
      long[] var19 = new long[11];
      ByteArrayOutputStream var7 = new ByteArrayOutputStream();
      ZipOutputStream var8 = new ZipOutputStream(var7);
      CRC32 var9 = new CRC32();
      var9.update(var1);
      var8.putNextEntry(new ZipEntry("recording.tmcpr"));
      var8.write(var1);
      var8.closeEntry();
      var8.putNextEntry(new ZipEntry("metaData.json"));
      var18[5] = this.bE();
      String var10000 = h(var2);
      var18[1] = (String)var18[5];
      var19[4] = var5;
      var19[7] = var3;
      var18[0] = var10000;
      StringBuilder var22 = new StringBuilder();
      String var10001 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10001 = o0Oo000O0oO = "{\"singleplayer\":false,\"serverName\"" + ":\"";
      }

      StringBuilder var23 = var22.append(var10001).append((String)var18[0]).append("\",\"duration\":").append(var19[7]).append(",\"date\":").append(var19[4]);
      var10001 = _obf_10;
      if (_obf_10 == null) {
         var10001 = _obf_10 = ",\"mcversion\":\"1.8.9\",\"fileFormat\":\"MCPR\",\"fileFormatVersion\":14,\""
            + "protocol\":47,\"generator\":\"rise\",\"selfId\":-1,\"players\":";
      }

      var18[3] = var23.append(var10001).append((String)var18[1]).append((String)O0OoOO0OOOOO[(33 | 17301504 << 13) - 13]).toString();
      var8.write(((String)var18[3]).getBytes(StandardCharsets.UTF_8));
      var8.closeEntry();
      var8.putNextEntry(new ZipEntry("markers.json"));
      var8.write("[]".getBytes(StandardCharsets.UTF_8));
      var8.closeEntry();
      var8.putNextEntry(new ZipEntry("mods.json"));
      var10001 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10001 = Oo0o00000O00 = "{\"requiredMod" + "s\":[]}";
      }

      var8.write(var10001.getBytes(StandardCharsets.UTF_8));
      var8.closeEntry();
      String var10003 = oO00O0OO0ooO;
      if (oO00O0OO0ooO == null) {
         var10003 = oO00O0OO0ooO = "recording.tmcpr.crc" + "32";
      }

      ZipEntry var26 = new ZipEntry(var10003);
      var8.putNextEntry(var26);
      var8.write(Long.toString(var9.getValue()).getBytes(StandardCharsets.UTF_8));
      var8.closeEntry();
      var8.close();
      return var7.toByteArray();
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void a(Packet<?> var1, net.minecraft.network.a var2, byte[] var3) {
      Object[] var9 = new Object[5];
      this.b(var1, var2, var3);
      if (this.eF && var2 != null && !this.eJ) {
         if (this.eH) {
            if (var2 != net.minecraft.network.a.dbY || !(var1 instanceof net.minecraft.network.login.server.c)) {
               return;
            }

            this.eH = ((o0000000O000[12] << 15 | o0000000O000[12] >>> 17) + 1) != 0;
            this.eL = true;
            synchronized (this.ex) {
               if (this.fe != null && this.fe.size() == 0) {
                  this.fa = System.currentTimeMillis();
               }
            }
         }

         if (var2 == net.minecraft.network.a.dbY || var2 == net.minecraft.network.a.dbW) {
            if (var2 != net.minecraft.network.a.dbY || var1 instanceof net.minecraft.network.login.server.c) {
               if (var2 == net.minecraft.network.a.dbW && var1 instanceof net.minecraft.network.play.server.b) {
                  this.eM = false;
                  this.eY = false;
                  Arrays.fill(this.eU, null);
                  this.eV = null;
                  this.eW = false;
                  this.eX = 0;
               }

               if (var1 instanceof net.minecraft.network.play.server.n
                  && aHu.bki != null
                  && aHu.bki.IQ() != null
                  && ((net.minecraft.network.play.server.n)var1).ahi().equals(aHu.bki.IQ().getId())) {
                  this.eM = true;
               }

               List var11 = this.c(var1, var2);
               if (var3 != null && var3.length > 0) {
                  this.a(var3);
               } else {
                  this.a(var1, var2);
               }

               this.d(var1, var2);
               this.b(var11);
            }
         }
      }
   }

   public void bD() {
      long[] var29 = new long[27];
      if (aHu.bki != null) {
         if (!this.eY) {
            this.a(new z(aHu.bki), net.minecraft.network.a.dbW);
         } else {
            int var10000 = (int)Math.floor(aHu.bki.gW * 32.0);
            long var30 = -7039295228536648209L;
            var29[9] = var30;
            var30 = var29[9] ^ ((long)var10000 << 32 ^ var29[9]) & -4294967296L;
            var29[9] = var30;
            var10000 = (int)Math.floor(aHu.bki.gX * 32.0);
            var30 = 7700644084732637836L;
            var29[10] = var30;
            var30 = var29[10] ^ ((long)var10000 ^ var29[10]) & 4294967295L;
            var29[10] = var30;
            var10000 = (int)Math.floor(aHu.bki.gY * 32.0);
            var30 = -5072366469236818290L;
            var29[15] = var30;
            var30 = var29[15] ^ ((long)var10000 ^ var29[15]) & 4294967295L;
            var29[15] = var30;
            var30 = var29[10] ^ ((long)((byte)((int)(aHu.bki.cxY * 256.0F / 360.0F))) << 32 ^ var29[10]) & -4294967296L;
            var29[10] = var30;
            int var50 = (byte)((int)(aHu.bki.po * 256.0F / 360.0F));
            var30 = -4570329340454571667L;
            var29[19] = var30;
            var30 = var29[19] ^ ((long)var50 << 32 ^ var29[19]) & -4294967296L;
            var29[19] = var30;
            var30 = var29[9] ^ ((long)((byte)((int)(aHu.bki.UR() * 256.0F / 360.0F))) ^ var29[9]) & 4294967295L;
            var29[9] = var30;
            var30 = var29[19] ^ ((long)((int)(var29[9] >>> 32) - this.eN) ^ var29[19]) & 4294967295L;
            var29[19] = var30;
            var30 = var29[15] ^ ((long)((int)var29[10] - this.eO) << 32 ^ var29[15]) & -4294967296L;
            var29[15] = var30;
            var50 = (int)var29[15] - this.eP;
            var30 = 569610845900710660L;
            var29[12] = var30;
            var30 = var29[12] ^ ((long)var50 << 32 ^ var29[12]) & -4294967296L;
            var29[12] = var30;
            var50 = (int)var29[19] == 0 && (int)(var29[15] >>> 32) == 0 && (int)(var29[12] >>> 32) == 0 ? 0 : 1;
            var30 = 1718757331305323117L;
            var29[13] = var30;
            var30 = var29[13] ^ ((long)var50 ^ var29[13]) & 4294967295L;
            var29[13] = var30;
            var30 = var29[13]
               ^ ((long)((int)(var29[10] >>> 32) == this.eQ && (int)(var29[19] >>> 32) == this.eR ? 0 : 1) << (4194304 >>> 17 | 4194304 << 15) ^ var29[13])
                  & -4294967296L;
            var29[13] = var30;
            if ((int)var29[19] < -128
               || (int)var29[19] > 127
               || (int)(var29[15] >>> 32) < -128
               || (int)(var29[15] >>> 32) > 127
               || (int)(var29[12] >>> 32) < -128
               || (int)(var29[12] >>> 32) > 127) {
               this.a(new z(aHu.bki), net.minecraft.network.a.dbW);
            } else if ((int)var29[13] != 0 && (int)(var29[13] >>> 32) != 0) {
               this.a(
                  new net.minecraft.network.play.server.y(
                     aHu.bki.getEntityId(),
                     (byte)((int)var29[19]),
                     (byte)((int)(var29[15] >>> 32)),
                     (byte)((int)(var29[12] >>> 32)),
                     (byte)((int)(var29[10] >>> 32)),
                     (byte)((int)(var29[19] >>> 32)),
                     aHu.bki.aO
                  ),
                  net.minecraft.network.a.dbW
               );
            } else if ((int)var29[13] != 0) {
               this.a(
                  new w(aHu.bki.getEntityId(), (byte)((int)var29[19]), (byte)((int)(var29[15] >>> 32)), (byte)((int)(var29[12] >>> 32)), aHu.bki.aO),
                  net.minecraft.network.a.dbW
               );
            } else if ((int)(var29[13] >>> 32) != 0) {
               this.a(new x(aHu.bki.getEntityId(), (byte)((int)(var29[10] >>> 32)), (byte)((int)(var29[19] >>> 32)), aHu.bki.aO), net.minecraft.network.a.dbW);
            }

            if ((int)var29[9] != this.eS) {
               this.a(new aa(aHu.bki, (byte)((int)var29[9])), net.minecraft.network.a.dbW);
            }

            this.eN = (int)(var29[9] >>> 32);
            this.eO = (int)var29[10];
            this.eP = (int)var29[15];
            this.eQ = (byte)((int)(var29[10] >>> 32));
            this.eR = (byte)((int)(var29[19] >>> 32));
            this.eS = (byte)((int)var29[9]);
         }
      }
   }

   public void bC() {
      Object[] var13 = new Object[12];
      long[] var14 = new long[12];
      if (aHu.bki != null && this.eY) {
         byte var10000 = aHu.bki.Ub().el(0);
         long var15 = -1238190398857827747L;
         var14[8] = var15;
         var15 = var14[8] ^ ((long)var10000 ^ var14[8]) & 4294967295L;
         var14[8] = var15;
         if ((int)var14[8] != this.eT) {
            this.a(new ad(aHu.bki.getEntityId(), aHu.bki.Ub(), true), net.minecraft.network.a.dbW);
            this.eT = (byte)((int)var14[8]);
         }

         var15 = var14[8] ^ (0L ^ var14[8]) & -4294967296L;
         var14[8] = var15;

         while ((int)(var14[8] >>> 32) < this.eU.length) {
            var13[0] = aHu.bki.eG((int)(var14[8] >>> 32));
            if (!ItemStack.d((ItemStack)var13[0], this.eU[(int)(var14[8] >>> 32)])) {
               this.a(new net.minecraft.network.play.server.e(aHu.bki.getEntityId(), (int)(var14[8] >>> 32), (ItemStack)var13[0]), net.minecraft.network.a.dbW);
               this.eU[(int)(var14[8] >>> 32)] = ItemStack.aK((ItemStack)var13[0]);
            }

            var15 = var14[8] + 4294967296L;
            var14[8] = var15;
         }

         var13[6] = aHu.bki.cLn.adq();
         this.eV = ItemStack.aK((ItemStack)var13[6]);
         var15 = 5035844602135378974L;
         var14[10] = var15;
         var15 = var14[10] ^ ((long)aHu.bki.cxL << 32 ^ var14[10]) & -4294967296L;
         var14[10] = var15;
         if (aHu.bki.cxK && (!this.eW || (int)(var14[10] >>> 32) < this.eX)) {
            this.a(new net.minecraft.network.play.server.m(aHu.bki, 0), net.minecraft.network.a.dbW);
         }

         this.eW = aHu.bki.cxK;
         this.eX = (int)(var14[10] >>> 32);
      }
   }

   private static void _OOOoo00o0/* $VF was: 0OOOoo00o0*/() {
      o0000000O000 = new int[400];
      o0000000O000[300] = -91;
      o0000000O000[381] = -1;
      o0000000O000[387] = 30;
      o0000000O000[240] = 25;
      o0000000O000[39] = -29;
      o0000000O000[18] = 21;
      o0000000O000[132] = 15;
      o0000000O000[25] = -101;
      o0000000O000[38] = 116;
      o0000000O000[396] = -48;
      o0000000O000[178] = -89;
      o0000000O000[187] = 27;
      o0000000O000[327] = -699186819;
      o0000000O000[329] = 17;
      o0000000O000[323] = -3;
      o0000000O000[380] = -1249;
      o0000000O000[2] = 1041204193;
      o0000000O000[367] = 1;
      o0000000O000[213] = -25;
      o0000000O000[322] = -83;
      o0000000O000[398] = 1160838;
      o0000000O000[212] = 24;
      o0000000O000[37] = 3;
      o0000000O000[179] = 31;
      o0000000O000[291] = 19588;
      o0000000O000[53] = 75;
      o0000000O000[122] = 121;
      o0000000O000[31] = 21;
      o0000000O000[200] = 965382557;
      o0000000O000[278] = -81;
      o0000000O000[319] = -115;
      o0000000O000[231] = 67;
      o0000000O000[265] = 15;
      o0000000O000[389] = 87;
      o0000000O000[211] = -1090785345;
      o0000000O000[117] = 1227133513;
      o0000000O000[57] = -131073;
      o0000000O000[127] = 31;
      o0000000O000[388] = -89;
      o0000000O000[3] = 13;
      o0000000O000[374] = 97;
      o0000000O000[205] = -1;
      o0000000O000[197] = -1;
      o0000000O000[280] = 19;
      o0000000O000[101] = 1963413619;
      o0000000O000[177] = 11;
      o0000000O000[29] = 23;
      o0000000O000[147] = 95;
      o0000000O000[20] = -33;
      o0000000O000[52] = -67;
      o0000000O000[189] = -87;
      o0000000O000[165] = -1749801491;
      o0000000O000[156] = -2147483551;
      o0000000O000[268] = -1059613642;
      o0000000O000[102] = -35;
      o0000000O000[256] = 1413533536;
      o0000000O000[333] = -1108378657;
      o0000000O000[334] = 127;
      o0000000O000[129] = -7204865;
      o0000000O000[226] = -1;
      o0000000O000[350] = 9;
      o0000000O000[254] = 111;
      o0000000O000[8] = 123;
      o0000000O000[283] = -2014922929;
      o0000000O000[176] = -11;
      o0000000O000[208] = 59;
      o0000000O000[243] = 53;
      o0000000O000[17] = -97;
      o0000000O000[340] = 4096;
      o0000000O000[201] = 1;
      o0000000O000[353] = 19;
      o0000000O000[140] = -410432;
      o0000000O000[224] = 31;
      o0000000O000[239] = 13568;
      o0000000O000[371] = -37;
      o0000000O000[36] = 29;
      o0000000O000[113] = 11;
      o0000000O000[393] = 29;
      o0000000O000[246] = 13;
      o0000000O000[271] = 9;
      o0000000O000[202] = 31;
      o0000000O000[91] = -1;
      o0000000O000[47] = 1627389952;
      o0000000O000[83] = -1;
      o0000000O000[325] = -1;
      o0000000O000[282] = -1;
      o0000000O000[266] = 17;
      o0000000O000[12] = -1;
      o0000000O000[19] = 1301501952;
      o0000000O000[110] = 1214044089;
      o0000000O000[60] = -1;
      o0000000O000[359] = -40;
      o0000000O000[354] = -31745;
      o0000000O000[394] = 3;
      o0000000O000[336] = -77;
      o0000000O000[375] = -1137;
      o0000000O000[115] = 5;
      o0000000O000[210] = 652835029;
      o0000000O000[361] = 5;
      o0000000O000[116] = -75;
      o0000000O000[166] = 117;
      o0000000O000[98] = 91;
      o0000000O000[373] = 0;
      o0000000O000[175] = 128207979;
      o0000000O000[184] = 25;
      o0000000O000[11] = 47;
      o0000000O000[24] = 101;
      o0000000O000[34] = 1;
      o0000000O000[382] = 1762037865;
      o0000000O000[233] = 17;
      o0000000O000[352] = 13;
      o0000000O000[180] = 1;
      o0000000O000[369] = 13;
      o0000000O000[209] = -7875;
      o0000000O000[30] = -245761;
      o0000000O000[43] = -1;
      o0000000O000[196] = 109;
      o0000000O000[305] = -1762037865;
      o0000000O000[88] = 11;
      o0000000O000[217] = -724452315;
      o0000000O000[35] = 31;
      o0000000O000[86] = 5;
      o0000000O000[222] = -106;
      o0000000O000[228] = 1059797125;
      o0000000O000[74] = 31;
      o0000000O000[89] = 21;
      o0000000O000[338] = 25;
      o0000000O000[130] = 3;
      o0000000O000[264] = 17;
      o0000000O000[194] = 97;
      o0000000O000[90] = -1;
      o0000000O000[14] = 17;
      o0000000O000[250] = -27;
      o0000000O000[206] = -53;
      o0000000O000[79] = 109;
      o0000000O000[150] = 131072;
      o0000000O000[40] = -105;
      o0000000O000[347] = -2048;
      o0000000O000[23] = -53;
      o0000000O000[236] = 3;
      o0000000O000[125] = 113;
      o0000000O000[172] = -83;
      o0000000O000[13] = 15;
      o0000000O000[344] = 5;
      o0000000O000[183] = -1;
      o0000000O000[149] = -73;
      o0000000O000[131] = 29;
      o0000000O000[21] = 11;
      o0000000O000[269] = 19;
      o0000000O000[395] = 15;
      o0000000O000[191] = -33;
      o0000000O000[366] = 4194304;
      o0000000O000[295] = -65;
      o0000000O000[244] = -922746880;
      o0000000O000[87] = 27;
      o0000000O000[331] = -41;
      o0000000O000[82] = 85;
      o0000000O000[96] = -1746305003;
      o0000000O000[106] = 27;
      o0000000O000[123] = -43;
      o0000000O000[33] = 121;
      o0000000O000[133] = 17;
      o0000000O000[261] = -35;
      o0000000O000[378] = 5;
      o0000000O000[61] = 0;
      o0000000O000[215] = 29;
      o0000000O000[198] = 13;
      o0000000O000[203] = -1;
      o0000000O000[384] = -1;
      o0000000O000[155] = 27;
      o0000000O000[267] = 15;
      o0000000O000[316] = 1130260036;
      o0000000O000[142] = 27;
      o0000000O000[294] = 724452315;
      o0000000O000[63] = 10;
      o0000000O000[308] = 11;
      o0000000O000[67] = 9;
      o0000000O000[173] = -1;
      o0000000O000[229] = -1227133513;
      o0000000O000[289] = 3;
      o0000000O000[328] = 43;
      o0000000O000[304] = 7667712;
      o0000000O000[58] = 15;
      o0000000O000[118] = 49;
      o0000000O000[151] = 17;
      o0000000O000[27] = 29;
      o0000000O000[104] = 654471207;
      o0000000O000[158] = 31;
      o0000000O000[377] = 27;
      o0000000O000[62] = -1041204193;
      o0000000O000[372] = -1;
      o0000000O000[346] = 13;
      o0000000O000[100] = 17;
      o0000000O000[54] = 36;
      o0000000O000[385] = -1;
      o0000000O000[332] = 2945;
      o0000000O000[135] = -1376209;
      o0000000O000[65] = 65;
      o0000000O000[297] = -1227096064;
      o0000000O000[144] = -1;
      o0000000O000[80] = -1;
      o0000000O000[349] = 23;
      o0000000O000[193] = 65;
      o0000000O000[284] = 1775253149;
      o0000000O000[81] = 141;
      o0000000O000[292] = 31;
      o0000000O000[383] = -544;
      o0000000O000[171] = -97;
      o0000000O000[358] = 19;
      o0000000O000[357] = 13;
      o0000000O000[345] = 19;
      o0000000O000[152] = 15;
      o0000000O000[85] = 0;
      o0000000O000[78] = -110;
      o0000000O000[162] = 123;
      o0000000O000[238] = 107;
      o0000000O000[258] = -1171354717;
      o0000000O000[242] = -53;
      o0000000O000[185] = 7;
      o0000000O000[128] = -75;
      o0000000O000[274] = -87;
      o0000000O000[351] = -5;
      o0000000O000[285] = 75;
      o0000000O000[281] = 2591;
      o0000000O000[368] = 31;
      o0000000O000[320] = 19;
      o0000000O000[64] = -55;
      o0000000O000[306] = 3;
      o0000000O000[51] = -13;
      o0000000O000[46] = -111;
      o0000000O000[71] = 13;
      o0000000O000[392] = 652835029;
      o0000000O000[318] = 63;
      o0000000O000[66] = 23;
      o0000000O000[263] = -1;
      o0000000O000[120] = -33;
      o0000000O000[379] = -29;
      o0000000O000[335] = 8268;
      o0000000O000[307] = 29;
      o0000000O000[0] = 250;
      o0000000O000[111] = 21;
      o0000000O000[253] = 1934669953;
      o0000000O000[137] = -1022611261;
      o0000000O000[303] = 57;
      o0000000O000[216] = -1;
      o0000000O000[204] = 109;
      o0000000O000[339] = 97;
      o0000000O000[159] = 1;
      o0000000O000[103] = 71;
      o0000000O000[182] = -51;
      o0000000O000[370] = 19;
      o0000000O000[225] = 1;
      o0000000O000[99] = 15;
      o0000000O000[272] = 1857283155;
      o0000000O000[44] = 19;
      o0000000O000[286] = 7;
      o0000000O000[397] = 49;
      o0000000O000[317] = 630453915;
      o0000000O000[324] = -2128479369;
      o0000000O000[399] = 1;
      o0000000O000[248] = 1455319497;
      o0000000O000[293] = 1;
      o0000000O000[220] = 17;
      o0000000O000[9] = 3;
      o0000000O000[97] = 21;
      o0000000O000[94] = -1041204193;
      o0000000O000[114] = 21;
      o0000000O000[302] = 57;
      o0000000O000[312] = 31;
      o0000000O000[230] = 1153871811;
      o0000000O000[192] = 161;
      o0000000O000[70] = 19;
      o0000000O000[163] = 7;
      o0000000O000[262] = 1073741821;
      o0000000O000[362] = 27;
      o0000000O000[310] = -3407873;
      o0000000O000[141] = -1455319497;
      o0000000O000[356] = 23;
      o0000000O000[214] = 3;
      o0000000O000[343] = 27;
      o0000000O000[59] = 17;
      o0000000O000[309] = 21;
      o0000000O000[50] = 21;
      o0000000O000[391] = 113;
      o0000000O000[92] = 560;
      o0000000O000[154] = 5;
      o0000000O000[112] = 11;
      o0000000O000[288] = -1;
      o0000000O000[326] = 113;
      o0000000O000[134] = -1483715975;
      o0000000O000[270] = 23;
      o0000000O000[279] = 101;
      o0000000O000[15] = 1;
      o0000000O000[126] = 1;
      o0000000O000[73] = -63;
      o0000000O000[41] = -193537753;
      o0000000O000[190] = 53;
      o0000000O000[315] = -15;
      o0000000O000[386] = 252645135;
      o0000000O000[105] = 2109808484;
      o0000000O000[109] = -29;
      o0000000O000[153] = -1;
      o0000000O000[160] = -73;
      o0000000O000[199] = -27;
      o0000000O000[55] = -67;
      o0000000O000[138] = 21;
      o0000000O000[56] = 1108378657;
      o0000000O000[313] = 19;
      o0000000O000[260] = 61;
      o0000000O000[77] = 13;
      o0000000O000[188] = 5;
      o0000000O000[299] = 0;
      o0000000O000[75] = 1;
      o0000000O000[227] = 0;
      o0000000O000[22] = 21;
      o0000000O000[301] = 1030792151;
      o0000000O000[181] = -84215045;
      o0000000O000[314] = 13;
      o0000000O000[42] = -93;
      o0000000O000[169] = -37;
      o0000000O000[364] = 5;
      o0000000O000[26] = 3;
      o0000000O000[4] = 19;
      o0000000O000[251] = -1;
      o0000000O000[148] = -49;
      o0000000O000[121] = -132;
      o0000000O000[241] = 7;
      o0000000O000[355] = 9;
      o0000000O000[5] = 19;
      o0000000O000[255] = 49;
      o0000000O000[321] = 1397158036;
      o0000000O000[342] = 31;
      o0000000O000[275] = 1191041351;
      o0000000O000[234] = -609;
      o0000000O000[390] = 1610612974;
      o0000000O000[1] = 95;
      o0000000O000[72] = 0;
      o0000000O000[119] = -7;
      o0000000O000[223] = 105;
      o0000000O000[249] = 27;
      o0000000O000[167] = 117;
      o0000000O000[221] = 15;
      o0000000O000[252] = -1;
      o0000000O000[48] = -99;
      o0000000O000[76] = 19;
      o0000000O000[360] = 1;
      o0000000O000[170] = -1;
      o0000000O000[273] = -1396;
      o0000000O000[337] = 7;
      o0000000O000[296] = -21;
      o0000000O000[259] = 58;
      o0000000O000[287] = 25;
      o0000000O000[235] = 29;
      o0000000O000[219] = -1191041351;
      o0000000O000[276] = -43;
      o0000000O000[298] = -7;
      o0000000O000[6] = 13;
      o0000000O000[363] = 27;
      o0000000O000[207] = 7;
      o0000000O000[32] = 11;
      o0000000O000[157] = -61;
      o0000000O000[16] = -77;
      o0000000O000[93] = -1;
      o0000000O000[164] = 25;
      o0000000O000[146] = 71;
      o0000000O000[143] = 5;
      o0000000O000[28] = 9;
      o0000000O000[247] = 19;
      o0000000O000[69] = -119;
      o0000000O000[218] = -120881152;
      o0000000O000[10] = 29;
      o0000000O000[139] = 11;
      o0000000O000[257] = -79;
      o0000000O000[365] = 71;
      o0000000O000[232] = -9;
      o0000000O000[107] = 5;
      o0000000O000[124] = 1947051727;
      o0000000O000[145] = 107;
      o0000000O000[311] = 1;
      o0000000O000[341] = 1;
      o0000000O000[174] = -1;
      o0000000O000[245] = -1736263375;
      o0000000O000[161] = 0;
      o0000000O000[277] = -226051094;
      o0000000O000[68] = 8311;
      o0000000O000[195] = 122;
      o0000000O000[84] = 57;
      o0000000O000[95] = 17;
      o0000000O000[237] = -77;
      o0000000O000[376] = -17;
      o0000000O000[45] = 13;
      o0000000O000[49] = 11;
      o0000000O000[290] = 29;
      o0000000O000[330] = 15;
      o0000000O000[168] = 22;
      o0000000O000[348] = 3;
      o0000000O000[7] = -1662990386;
      o0000000O000[108] = -57;
      o0000000O000[136] = 47;
      o0000000O000[186] = -1342177278;
   }

   public void a(net.minecraft.client.multiplayer.j var1, EntityPlayer var2) {
      Object[] var15 = new Object[12];
      long[] var16 = new long[12];
      HashSet var3 = new HashSet();
      ArrayList var4 = new ArrayList();

      try {
         if (this.eA == null) {
            this.eA = var1.awr().getClass().getDeclaredField("chunkListing");
            this.eA.setAccessible(true);
         }

         var15[4] = (List)this.eA.get(var1.awr());
         if ((List)var15[4] != null) {
            var15[11] = ((List)var15[4]).iterator();

            while (((Iterator)var15[11]).hasNext()) {
               var15[6] = (net.minecraft.world.chunk.a)((Iterator)var15[11]).next();
               if ((net.minecraft.world.chunk.a)var15[6] != null
                  && var3.add((long)((net.minecraft.world.chunk.a)var15[6]).dMa << 32 ^ (long)((net.minecraft.world.chunk.a)var15[6]).dMb & 4294967295L)) {
                  var4.add((net.minecraft.world.chunk.a)var15[6]);
               }
            }
         }
      } catch (Exception var19) {
         var15[4] = var19;
      }

      int var10000 = Math.min(aHu.aLB.bRR + 1, 8);
      long var17 = -5588718121388810086L;
      var16[3] = var17;
      var17 = var16[3] ^ ((long)var10000 ^ var16[3]) & 4294967295L;
      var16[3] = var17;
      var17 = var16[3] ^ ((long)(var2.cwc - (int)var16[3]) << 32 ^ var16[3]) & -4294967296L;
      var16[3] = var17;

      while ((int)(var16[3] >>> 32) <= var2.cwc + (int)var16[3]) {
         var17 = (long)(var2.cwe - (int)var16[3]);
         var16[6] = var17;

         while ((int)var16[6] <= var2.cwe + (int)var16[3]) {
            var17 = (long)((int)(var16[3] >>> 32)) << -((-31745 << 9 | -31745 >>> 23) << 13 | (-31745 << 9 | -31745 >>> 23) >>> 19)
               ^ (long)((int)var16[6]) & 4294967295L;
            var16[10] = var17;
            if (var3.add(var16[10])) {
               var15[5] = var1.aN(
                  (int)(
                     var16[3]
                        >>> (
                              (o0000000O000[359] + 1 >>> 5 | o0000000O000[359] + 1 << 27) >>> 27
                                 | (o0000000O000[359] + 1 >>> 5 | o0000000O000[359] + 1 << 27) << o0000000O000[364]
                           )
                           + 71
                  ),
                  (int)var16[6]
               );
               if ((net.minecraft.world.chunk.a)var15[5] != null) {
                  var4.add((net.minecraft.world.chunk.a)var15[5]);
               }
            }

            var17 = (long)((int)var16[6] + 1);
            var16[6] = var17;
         }

         var17 = var16[3] + 4294967296L;
         var16[3] = var17;
      }

      if (!var4.isEmpty()) {
         var17 = var16[3] ^ (274877906944L ^ var16[3]) & -4294967296L;
         var16[3] = var17;
         var17 = 0L;
         var16[6] = var17;

         while ((int)var16[6] < var4.size()) {
            var10000 = Math.min((int)var16[6] + 64, var4.size());
            var17 = -1372567042468805759L;
            var16[7] = var17;
            var17 = var16[7] ^ ((long)var10000 << 32 ^ var16[7]) & -4294967296L;
            var16[7] = var17;
            this.a(new net.minecraft.network.play.server.aq(var4.subList((int)var16[6], (int)(var16[7] >>> 32))), net.minecraft.network.a.dbW);
            var17 = (long)((int)var16[6] + 64);
            var16[6] = var17;
         }
      }
   }

   public void a(Packet<?> var1, net.minecraft.network.a var2) {
      Object[] var5 = new Object[]{this.b(var1, var2), null};
      if ((byte[])var5[0] != null && ((byte[])var5[0]).length != 0) {
         this.a((byte[])var5[0]);
      }
   }

   public void a(Event_ff var1) {
      if (this.eG && this.bu() && this.eH && System.currentTimeMillis() - this.eI > 1500L) {
         this.eJ = true;
         this.bw();
         this.eJ = false;
         this.eH = false;
         this.eG = false;
         this.eK = false;
         this.eL = true;
      }

      if (this.eF && aHu.bki != null) {
         if ("unknown".equals(this.fc) && aHu.BQ() != null && aHu.BQ().bHf != null) {
            this.fc = aHu.BQ().bHf;
         }

         if (this.bu() && !this.eM) {
            this.bB();
         }

         this.bC();
         this.bD();
      }
   }

   public void bA() {
      Object[] var4 = new Object[3];
      synchronized (this.ey) {
         this.eB.clear();
         this.eE = 0;
      }
   }

   public void a(GameProfile var1, int var2, net.minecraft.world.ao var3, net.minecraft.util.ba var4) {
      if (this.a(var1)) {
         this.b(var1);
         this.eC.add(var1.getId());
         net.minecraft.network.play.server.bi var5 = new net.minecraft.network.play.server.bi(net.minecraft.network.play.server.bj.dhO, Collections.emptyList());
         List var10000 = var5.aiz();
         Objects.requireNonNull(var5);
         var10000.add(new net.minecraft.network.play.server.bk(var5, var1, var2, var3 != null ? var3 : net.minecraft.world.ao.dHN, var4));
         this.a(var5, net.minecraft.network.a.dbW);
      }
   }

   public void bv() {
      Object[] var13 = new Object[12];
      long[] var14 = new long[12];
      synchronized (this.ex) {
         if (!this.eF || this.fe == null) {
            return;
         }

         this.eF = false;
         long var15 = System.currentTimeMillis() - this.fa;
         var14[11] = var15;
         var13[6] = this.fe.toByteArray();
         var13[10] = this.eZ;
         var13[0] = this.fc;
         var15 = this.fa;
         var14[8] = var15;

         try {
            this.ff.close();
         } catch (IOException var17) {
            var13[2] = var17;
         }

         this.ff = null;
         this.fe = null;
         this.eZ = null;
         this.eG = false;
         this.eH = false;
         this.eI = 0L;
         this.eK = false;
         this.eL = false;
         this.bF();
         this.eM = false;
         this.eY = false;
         Arrays.fill(this.eU, null);
         this.eV = null;
         this.eW = false;
         this.eX = 0;
         this.eJ = false;
         this.fd = -1;
      }

      if (((byte[])var13[6]).length != 0) {
         Thread var19 = new Thread(() -> this.a((byte[])var13[6], (String)var13[0], var14[11], var14[8], (String)var13[10]), "ReplayUpload");
         var19.setDaemon(true);
         var19.start();
      }
   }

   public static String h(String var0) {
      return var0 == null ? "" : var0.replace("\\", "\\\\").replace("\"", "\\\"");
   }

   public void c(Entity var1) {
      if (var1 != null) {
         if (var1.uf != 0.0 || var1.ug != 0.0 || var1.uh != 0.0) {
            this.a(new t(var1), net.minecraft.network.a.dbW);
         }
      }
   }

   public void a(byte[] var1) {
      Object[] var9 = new Object[7];
      long[] var10 = new long[7];
      if (var1 != null && var1.length != 0) {
         int var10000 = this.fd >= 0 ? this.fd : (int)(System.currentTimeMillis() - this.fa);
         long var11 = -8334669689370200736L;
         var10[5] = var11;
         var11 = var10[5] ^ ((long)var10000 << 32 ^ var10[5]) & -1L << (1947051727 + o0000000O000[125] >>> 1 | 1947051727 + o0000000O000[125] << 31) * -75;
         var10[5] = var11;

         try {
            synchronized (this.ex) {
               if (!this.eF || this.ff == null || this.fe == null) {
                  return;
               }

               this.ff.writeInt((int)(var10[5] >>> 32));
               this.ff.writeInt(var1.length);
               this.ff.write(var1);
            }
         } catch (IOException var14) {
         }

         if ((int)(var10[5] >>> 32) > this.fb) {
            this.bv();
         }
      }
   }

   public boolean a(net.minecraft.scoreboard.i var1) {
      Object[] var10 = new Object[8];
      long[] var11 = new long[8];
      if (var1 == null) {
         return false;
      } else {
         long var12 = 6799101270480836023L;
         var11[4] = var12;
         var12 = var11[4] ^ ((long)0 ^ var11[4]) & 4294967295L;
         var11[4] = var12;
         HashSet var3 = new HashSet();
         var10[0] = var1.alm().iterator();

         while (((Iterator)var10[0]).hasNext()) {
            var10[2] = (net.minecraft.scoreboard.g)((Iterator)var10[0]).next();
            if ((net.minecraft.scoreboard.g)var10[2] != null
               && ((net.minecraft.scoreboard.g)var10[2]).getName() != null
               && var3.add(((net.minecraft.scoreboard.g)var10[2]).getName())) {
               this.a(new net.minecraft.network.play.server.bn((net.minecraft.scoreboard.g)var10[2], 0), net.minecraft.network.a.dbW);
               var12 = var11[4] ^ (1L ^ var11[4]) & 4294967295L;
               var11[4] = var12;
            }
         }

         var12 = var11[4] ^ (0L ^ var11[4]) & -4294967296L;
         var11[4] = var12;

         while ((int)(var11[4] >>> 32) < 19) {
            var10[2] = var1.gY((int)(var11[4] >>> 32));
            if ((net.minecraft.scoreboard.g)var10[2] != null) {
               this.a(new net.minecraft.network.play.server.bq((int)(var11[4] >>> 32), (net.minecraft.scoreboard.g)var10[2]), net.minecraft.network.a.dbW);
               var12 = var11[4] ^ (1L ^ var11[4]) & 4294967295L;
               var11[4] = var12;
            }

            var12 = var11[4] + 4294967296L;
            var11[4] = var12;
         }

         var10[0] = var1.alo().iterator();

         while (((Iterator)var10[0]).hasNext()) {
            var10[2] = (net.minecraft.scoreboard.d)((Iterator)var10[0]).next();
            if ((net.minecraft.scoreboard.d)var10[2] != null && ((net.minecraft.scoreboard.d)var10[2]).akZ() != null) {
               this.a(new net.minecraft.network.play.server.bo((net.minecraft.scoreboard.d)var10[2]), net.minecraft.network.a.dbW);
               var12 = var11[4] ^ (1L ^ var11[4]) & 4294967295L;
               var11[4] = var12;
            }
         }

         var10[0] = var1.alq().iterator();

         while (((Iterator)var10[0]).hasNext()) {
            var10[2] = (net.minecraft.scoreboard.h)((Iterator)var10[0]).next();
            if ((net.minecraft.scoreboard.h)var10[2] != null) {
               this.a(new net.minecraft.network.play.server.br((net.minecraft.scoreboard.h)var10[2], 0), net.minecraft.network.a.dbW);
               var12 = var11[4] ^ (1L ^ var11[4]) & 4294967295L;
               var11[4] = var12;
            }
         }

         return ((int)var11[4]) != 0;
      }
   }

   public net.minecraft.network.play.server.h by() {
      Object[] var4 = new Object[]{aHu.bkd, aHu.bki, null};
      return new net.minecraft.network.play.server.h(
         ((net.minecraft.client.entity.c)var4[1]).cwk,
         ((net.minecraft.client.multiplayer.j)var4[0]).agY(),
         ((net.minecraft.client.multiplayer.j)var4[0]).agZ(),
         this.a((net.minecraft.client.multiplayer.j)var4[0])
      );
   }

   public String b(UUID var1) {
      Object[] var4 = new Object[]{null, var1.toString().replace("-", "")};
      var4[0] = ((String)var4[1]).substring(0, Math.min(14, ((String)var4[1]).length()));
      return "p_" + (String)var4[0];
   }

   public boolean bu() {
      return aHu.bkd != null && aHu.bki != null && aHu.BG() != null && aHu.BG().bIo;
   }

   public void b(GameProfile var1) {
      if (this.a(var1)) {
         this.eD.put(var1.getId(), var1);
      }
   }

   public void a(net.minecraft.network.play.server.bi var1) {
      Object[] var9 = new Object[7];
      if (var1 != null) {
         var9[3] = var1.aiA();
         var9[4] = var1.aiz().iterator();

         while (((Iterator)var9[4]).hasNext()) {
            var9[5] = (net.minecraft.network.play.server.bk)((Iterator)var9[4]).next();
            if ((net.minecraft.network.play.server.bk)var9[5] != null
               && ((net.minecraft.network.play.server.bk)var9[5]).agw() != null
               && ((net.minecraft.network.play.server.bk)var9[5]).agw().getId() != null) {
               if ((net.minecraft.network.play.server.bj)var9[3] == net.minecraft.network.play.server.bj.dhO) {
                  this.b(((net.minecraft.network.play.server.bk)var9[5]).agw());
                  this.eC.add(((net.minecraft.network.play.server.bk)var9[5]).agw().getId());
               } else if (!this.eC.contains(((net.minecraft.network.play.server.bk)var9[5]).agw().getId())) {
                  var9[0] = this.a(
                     ((net.minecraft.network.play.server.bk)var9[5]).agw().getId(), ((net.minecraft.network.play.server.bk)var9[5]).agw().getName()
                  );
                  if ((GameProfile)var9[0] != null) {
                     this.a(
                        (GameProfile)var9[0],
                        0,
                        this.a(aHu.bkd),
                        (net.minecraft.network.play.server.bj)var9[3] == net.minecraft.network.play.server.bj.dhR
                           ? ((net.minecraft.network.play.server.bk)var9[5]).yJ()
                           : null
                     );
                  }
               }
            }
         }
      }
   }

   public void b(List<GameProfile> var1) {
      Object[] var7 = new Object[5];
      if (var1 != null && !var1.isEmpty()) {
         HashSet var2 = new HashSet();
         var7[3] = var1.iterator();

         while (((Iterator)var7[3]).hasNext()) {
            var7[4] = (GameProfile)((Iterator)var7[3]).next();
            if (this.a((GameProfile)var7[4]) && var2.add(((GameProfile)var7[4]).getId())) {
               this.eC.remove(((GameProfile)var7[4]).getId());
               net.minecraft.network.play.server.bi var5 = new net.minecraft.network.play.server.bi(
                  net.minecraft.network.play.server.bj.dhS, Collections.emptyList()
               );
               List var10000 = var5.aiz();
               Objects.requireNonNull(var5);
               var10000.add(new net.minecraft.network.play.server.bk(var5, (GameProfile)var7[4], 0, net.minecraft.world.ao.dHN, null));
               this.a(var5, net.minecraft.network.a.dbW);
            }
         }
      }
   }

   public net.minecraft.world.ao a(World var1) {
      if (aHu.bjS != null && aHu.bjS.Im() != null) {
         return aHu.bjS.Im();
      } else {
         return var1 != null && var1.awt() != null && var1.awt().IR() != null ? var1.awt().IR() : net.minecraft.world.ao.dHN;
      }
   }

   public void a(net.minecraft.client.multiplayer.j var1, EntityPlayer var2, Set<UUID> var3, List<GameProfile> var4) {
      Object[] var8 = new Object[3];
      HashSet var5 = new HashSet();
      var8[1] = var1.dGi.iterator();

      while (((Iterator)var8[1]).hasNext()) {
         var8[0] = (Entity)((Iterator)var8[1]).next();
         this.a((Entity)var8[0], var2, var5, var3, var4);
      }

      var8[1] = var1.dGo.iterator();

      while (((Iterator)var8[1]).hasNext()) {
         var8[0] = (EntityPlayer)((Iterator)var8[1]).next();
         this.a((EntityPlayer)var8[0], var2, var5, var3, var4);
      }
   }

   public void a(Entity var1, EntityPlayer var2, Set<Integer> var3, Set<UUID> var4, List<GameProfile> var5) {
      Object[] var20 = new Object[14];
      long[] var21 = new long[14];
      if (var1 != null && var1 != var2 && var1.UE() && var3.add(var1.getEntityId())) {
         if (var1 instanceof EntityPlayer) {
            var20[8] = (EntityPlayer)var1;
            if (this.a(((EntityPlayer)var20[8]).IQ()) && var4.add(((EntityPlayer)var20[8]).IQ().getId())) {
               this.a(((EntityPlayer)var20[8]).IQ(), 0, this.a(var1.bes), null);
               var5.add(((EntityPlayer)var20[8]).IQ());
            }
         }

         var20[8] = this.b(var1);
         if ((Packet)var20[8] != null) {
            this.a((Packet<?>)var20[8], net.minecraft.network.a.dbW);
            this.a(new ad(var1.getEntityId(), var1.Ub(), true), net.minecraft.network.a.dbW);
            this.c(var1);
            if (var1 instanceof EntityLivingBase) {
               var20[4] = (EntityLivingBase)var1;
               this.a(new aa((EntityLivingBase)var20[4], (byte)((int)(((EntityLivingBase)var20[4]).UR() * 256.0F / 360.0F))), net.minecraft.network.a.dbW);
               var20[5] = ((EntityLivingBase)var20[4]).WJ();
               if ((net.minecraft.entity.ai.attributes.c)var20[5] != null) {
                  this.a(new ah(var1.getEntityId(), ((net.minecraft.entity.ai.attributes.c)var20[5]).Yi()), net.minecraft.network.a.dbW);
               }

               long var22 = -286809086674769986L;
               var21[12] = var22;
               var22 = var21[12] ^ ((long)0 << 32 ^ var21[12]) & -4294967296L;
               var21[12] = var22;

               while ((int)(var21[12] >>> 32) < 5) {
                  if (((EntityLivingBase)var20[4]).eG((int)(var21[12] >>> 32)) != null) {
                     this.a(
                        new net.minecraft.network.play.server.e(
                           var1.getEntityId(), (int)(var21[12] >>> 32), ((EntityLivingBase)var20[4]).eG((int)(var21[12] >>> 32))
                        ),
                        net.minecraft.network.a.dbW
                     );
                  }

                  var22 = var21[12] + 4294967296L;
                  var21[12] = var22;
               }

               var20[10] = ((EntityLivingBase)var20[4]).Wx().iterator();

               while (((Iterator)var20[10]).hasNext()) {
                  var20[11] = (net.minecraft.potion.d)((Iterator)var20[10]).next();
                  this.a(new ae(var1.getEntityId(), (net.minecraft.potion.d)var20[11]), net.minecraft.network.a.dbW);
               }
            }
         }
      }
   }

   public boolean a(GameProfile var1) {
      return var1 != null && var1.getId() != null && var1.getName() != null;
   }

   public void a(net.minecraft.client.multiplayer.j var1, net.minecraft.client.network.h var2, Set<UUID> var3) {
      Object[] var9 = new Object[5];
      if (var2 != null) {
         net.minecraft.world.ao var4 = this.a(var1);
         var9[4] = var2.IP().iterator();

         while (((Iterator)var9[4]).hasNext()) {
            var9[2] = (net.minecraft.client.network.o)((Iterator)var9[4]).next();
            if ((net.minecraft.client.network.o)var9[2] != null
               && this.a(((net.minecraft.client.network.o)var9[2]).IQ())
               && var3.add(((net.minecraft.client.network.o)var9[2]).IQ().getId())) {
               this.a(
                  ((net.minecraft.client.network.o)var9[2]).IQ(),
                  ((net.minecraft.client.network.o)var9[2]).IS(),
                  ((net.minecraft.client.network.o)var9[2]).IR() != null ? ((net.minecraft.client.network.o)var9[2]).IR() : var4,
                  ((net.minecraft.client.network.o)var9[2]).yJ()
               );
            }
         }

         if (aHu.bki != null && this.a(aHu.bki.IQ()) && var3.add(aHu.bki.IQ().getId())) {
            this.a(aHu.bki.IQ(), 0, var4, null);
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void bw() {
      try {
      Object[] var7 = new Object[6];
      if (this.bu()) {
         var7[5] = aHu.bkd;
         var7[2] = aHu.BG();
         HashSet var3 = new HashSet();
         this.fd = Math.max(0, (int)(System.currentTimeMillis() - this.fa));

         try {
            this.a(new net.minecraft.network.login.server.c(new GameProfile(ev, "Player")), net.minecraft.network.a.dbY);
            this.a((net.minecraft.client.multiplayer.j)var7[5], (net.minecraft.client.network.h)var7[2], var3);
            this.a(this.bG(), net.minecraft.network.a.dbW);
            this.a(this.bx(), net.minecraft.network.a.dbW);
            this.a(this.by(), net.minecraft.network.a.dbW);
            this.a((net.minecraft.client.multiplayer.j)var7[5], aHu.bki, var3);
         } catch (Throwable var9) {
            var7[4] = var9;
            this.fd = -1;
            throw (Throwable)var7[4];
         }

         this.fd = -53 - o0000000O000[207] ^ 59;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public net.minecraft.network.play.server.cd bG() {
      Object[] var3 = new Object[2];
      net.minecraft.network.play.server.cd var1 = new net.minecraft.network.play.server.cd(new s(""));

      try {
         var3[0] = net.minecraft.network.play.server.cd.class.getDeclaredField("bup");
         ((Field)var3[0]).setAccessible(true);
         ((Field)var3[0]).set(var1, new s(""));
      } catch (Exception var4) {
         var3[0] = var4;
      }

      return var1;
   }

   public void b(fh var1) {
      this.bA();
      this.bF();
      if (this.eF) {
         this.eM = false;
         this.eY = false;
         Arrays.fill(this.eU, null);
         this.eV = null;
         this.eW = false;
         this.eX = 0;
      }
   }

   public void a(net.minecraft.client.multiplayer.j var1, EntityPlayer var2, Set<UUID> var3) {
      if (var1 != null && var2 != null) {
         ArrayList var4 = new ArrayList();
         this.bB();
         this.a(new net.minecraft.network.play.server.bu(var1.agY(), false), net.minecraft.network.a.dbW);
         this.a(new net.minecraft.network.play.server.f(var1.awq()), net.minecraft.network.a.dbW);
         this.a(new net.minecraft.network.play.server.by(var1.Th(), net.minecraft.network.play.server.bz.diO), net.minecraft.network.a.dbW);
         this.a(
            new net.minecraft.network.play.server.d(var1.getTotalWorldTime(), var1.getWorldTime(), var1.SU().gy("doDaylightCycle")),
            net.minecraft.network.a.dbW
         );
         this.a(
            new net.minecraft.network.play.server.g(var2.getHealth(), var2.acK().getFoodLevel(), var2.acK().getSaturationLevel()), net.minecraft.network.a.dbW
         );
         this.a(new net.minecraft.network.play.server.k(var2.cLn.cMU), net.minecraft.network.a.dbW);
         this.a(new net.minecraft.network.play.server.bl(var2.cLJ), net.minecraft.network.a.dbW);
         this.a(new ag(var2.cLM, var2.cLL, var2.cLK), net.minecraft.network.a.dbW);
         this.b(var2);
         if (!this.a(var1.Tp())) {
            this.bz();
         }

         this.a(var1, var2);
         this.a(var1, var2, var3, var4);
         this.b(var4);
         this.a(
            new net.minecraft.network.play.server.i(var2.gW, var2.gX, var2.gY, var2.pn, var2.po, EnumSet.noneOf(net.minecraft.network.play.server.j.class)),
            net.minecraft.network.a.dbW
         );
      }
   }

   public void d(Packet<?> var1, net.minecraft.network.a var2) {
      Object[] var11 = new Object[8];
      if (var2 == net.minecraft.network.a.dbW && var1 instanceof net.minecraft.network.play.server.bi) {
         var11[7] = (net.minecraft.network.play.server.bi)var1;
         var11[2] = ((net.minecraft.network.play.server.bi)var11[7]).aiA();
         var11[1] = ((net.minecraft.network.play.server.bi)var11[7]).aiz().iterator();

         while (((Iterator)var11[1]).hasNext()) {
            var11[0] = (net.minecraft.network.play.server.bk)((Iterator)var11[1]).next();
            if ((net.minecraft.network.play.server.bk)var11[0] != null
               && ((net.minecraft.network.play.server.bk)var11[0]).agw() != null
               && ((net.minecraft.network.play.server.bk)var11[0]).agw().getId() != null) {
               if ((net.minecraft.network.play.server.bj)var11[2] == net.minecraft.network.play.server.bj.dhS) {
                  this.eC.remove(((net.minecraft.network.play.server.bk)var11[0]).agw().getId());
               } else {
                  if ((net.minecraft.network.play.server.bj)var11[2] == net.minecraft.network.play.server.bj.dhO
                     && this.a(((net.minecraft.network.play.server.bk)var11[0]).agw())) {
                     this.b(((net.minecraft.network.play.server.bk)var11[0]).agw());
                  }

                  this.eC.add(((net.minecraft.network.play.server.bk)var11[0]).agw().getId());
               }
            }
         }
      }
   }

   public String bE() {
      Object[] var9 = new Object[8];
      long[] var10 = new long[8];
      if (aHu.BG() == null && aHu.bkd == null) {
         return "[]";
      } else {
         StringBuilder var1 = new StringBuilder("[");
         LinkedHashSet var2 = new LinkedHashSet();
         long var11 = 6884758925546457317L;
         var10[1] = var11;
         var11 = var10[1] ^ ((long)1 << 32 ^ var10[1]) & -4294967296L;
         var10[1] = var11;
         if (aHu.BG() != null) {
            var9[7] = aHu.BG().IP().iterator();

            while (((Iterator)var9[7]).hasNext()) {
               var9[4] = (net.minecraft.client.network.o)((Iterator)var9[7]).next();
               if ((net.minecraft.client.network.o)var9[4] != null
                  && ((net.minecraft.client.network.o)var9[4]).IQ() != null
                  && ((net.minecraft.client.network.o)var9[4]).IQ().getId() != null) {
                  var2.add(((net.minecraft.client.network.o)var9[4]).IQ().getId());
               }
            }
         }

         if (aHu.bkd != null) {
            var9[7] = aHu.bkd.dGo.iterator();

            while (((Iterator)var9[7]).hasNext()) {
               var9[4] = (EntityPlayer)((Iterator)var9[7]).next();
               if ((EntityPlayer)var9[4] != null && ((EntityPlayer)var9[4]).IQ() != null && ((EntityPlayer)var9[4]).IQ().getId() != null) {
                  var2.add(((EntityPlayer)var9[4]).IQ().getId());
               }
            }
         }

         var9[7] = var2.iterator();

         while (((Iterator)var9[7]).hasNext()) {
            var9[4] = (UUID)((Iterator)var9[7]).next();
            if ((int)(var10[1] >>> 32) == 0) {
               var1.append(',');
            }

            var1.append('"').append(((UUID)var9[4]).toString()).append('"');
            var11 = var10[1] ^ (0L ^ var10[1]) & -4294967296L;
            var10[1] = var11;
         }

         var1.append(']');
         return var1.toString();
      }
   }

   public GameProfile a(net.minecraft.network.play.server.n var1) {
      if (var1 != null && var1.ahi() != null && !this.eC.contains(var1.ahi())) {
         GameProfile var2 = this.a(var1.ahi(), null);
         if (var2 == null) {
            return null;
         } else {
            this.a(var2, 0, this.a(aHu.bkd), null);
            return aHu.BG() != null && aHu.BG().d(var2.getId()) != null ? null : var2;
         }
      } else {
         return null;
      }
   }

   public String i(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         return var1.length() > 16 ? var1.substring(0, 16) : var1;
      } else {
         return null;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b(Packet<?> var1, net.minecraft.network.a var2, byte[] var3) {
      Object[] var13 = new Object[9];
      if (var2 == net.minecraft.network.a.dbW && var1 != null) {
         if (var1 instanceof net.minecraft.network.play.server.b) {
            this.bA();
         } else if (var1 instanceof net.minecraft.network.play.server.bn
            || var1 instanceof net.minecraft.network.play.server.bo
            || var1 instanceof net.minecraft.network.play.server.bq
            || var1 instanceof net.minecraft.network.play.server.br) {
            var13[8] = var3 != null && var3.length > 0 ? var3 : this.b(var1, var2);
            if ((byte[])var13[8] != null && ((byte[])var13[8]).length != 0) {
               Object var5 = this.ey;
               synchronized (this.ey){} // $VF: monitorenter 

               Throwable var10000;
               label393: {
                  try {
                     this.eB.add((byte[])var13[8]);
                     this.eE = this.eE + ((byte[])var13[8]).length;
                  } catch (Throwable var53) {
                     var10000 = var53;
                     boolean var10001 = false;
                     break label393;
                  }

                  while (true) {
                     try {
                        if (this.eE <= 262144) {
                           break;
                        }
                     } catch (Throwable var55) {
                        var10000 = var55;
                        boolean var56 = false;
                        break label393;
                     }

                     try {
                        if (this.eB.isEmpty()) {
                           break;
                        }
                     } catch (Throwable var54) {
                        var10000 = var54;
                        boolean var57 = false;
                        break label393;
                     }

                     try {
                        var13[2] = this.eB.remove(0);
                        this.eE = this.eE - ((byte[])var13[2]).length;
                     } catch (Throwable var52) {
                        var10000 = var52;
                        boolean var58 = false;
                        break label393;
                     }
                  }

                  label360:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var51) {
                     var10000 = var51;
                     boolean var59 = false;
                     break label360;
                  }
               }

               while (true) {
                  var13[0] = var10000;
                  int var12 = -696454251;
                  switch (var12) {
                     case -696454251:
                     default:
                        try {
                           // $VF: monitorexit
                           throw (Throwable)var13[0];
                        } catch (Throwable var50) {
                           var10000 = var50;
                           boolean var60 = false;
                           continue;
                        }
                  }
               }
            }
         }
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var27 = new Object[25];
      long[] var28 = new long[25];
      Object[] var10000 = ooo00oo0Ooo0;
      if (ooo00oo0Ooo0 == null) {
         var10000 = ooo00oo0Ooo0 = new Object[1];
         var27[22] = new byte[16];
         ((byte[])var27[22])[13] = -48;
         ((byte[])var27[22])[14] = -49;
         ((byte[])var27[22])[0] = 95;
         ((byte[])var27[22])[9] = 24;
         ((byte[])var27[22])[8] = -94;
         ((byte[])var27[22])[5] = 11;
         ((byte[])var27[22])[12] = -32;
         ((byte[])var27[22])[4] = -67;
         ((byte[])var27[22])[15] = 51;
         ((byte[])var27[22])[1] = -32;
         ((byte[])var27[22])[3] = 22;
         ((byte[])var27[22])[2] = -36;
         ((byte[])var27[22])[11] = -40;
         ((byte[])var27[22])[10] = -74;
         ((byte[])var27[22])[6] = -42;
         ((byte[])var27[22])[7] = -90;
         var10000[0] = (byte[])var27[22];
      }

      var27[24] = (byte[])var10000[0];
      if (o0o000o0O0o0 == null) {
         var27[1] = new byte[32];
         ((byte[])var27[1])[11] = -92;
         ((byte[])var27[1])[25] = 94;
         ((byte[])var27[1])[9] = -123;
         ((byte[])var27[1])[31] = -63;
         ((byte[])var27[1])[23] = -18;
         ((byte[])var27[1])[14] = 75;
         ((byte[])var27[1])[0] = -16;
         ((byte[])var27[1])[20] = 18;
         ((byte[])var27[1])[1] = 97;
         ((byte[])var27[1])[3] = 1;
         ((byte[])var27[1])[30] = -7;
         ((byte[])var27[1])[22] = 104;
         ((byte[])var27[1])[10] = -73;
         ((byte[])var27[1])[12] = -47;
         ((byte[])var27[1])[18] = 104;
         ((byte[])var27[1])[15] = 83;
         ((byte[])var27[1])[2] = 118;
         ((byte[])var27[1])[26] = -25;
         ((byte[])var27[1])[5] = -17;
         ((byte[])var27[1])[21] = 21;
         ((byte[])var27[1])[17] = -1;
         ((byte[])var27[1])[6] = 45;
         ((byte[])var27[1])[16] = -74;
         ((byte[])var27[1])[24] = -16;
         ((byte[])var27[1])[4] = -67;
         ((byte[])var27[1])[28] = -46;
         ((byte[])var27[1])[8] = 98;
         ((byte[])var27[1])[29] = -105;
         ((byte[])var27[1])[13] = 105;
         ((byte[])var27[1])[19] = -30;
         ((byte[])var27[1])[27] = -97;
         ((byte[])var27[1])[7] = -105;
         var27[21] = new byte[((byte[])var27[24]).length + ((byte[])var27[1]).length];
         System.arraycopy((byte[])var27[24], 0, (byte[])var27[21], 0, ((byte[])var27[24]).length);
         System.arraycopy((byte[])var27[1], 0, (byte[])var27[21], ((byte[])var27[24]).length, ((byte[])var27[1]).length);
         String var36 = oo000o00Oo00[1];
         if (oo000o00Oo00[1] == null) {
            var27[11] = "죔앓잒엑왐셏쪎켍퇌컋웊퀉초춇즆웅씄섃".toCharArray();
            long var29 = 0L;
            var28[18] = var29;

            while ((int)var28[18] < ((char[])var27[11]).length) {
               ((char[])var27[11])[(int)var28[18]] = (char)(
                  (char)(
                     ~(
                        (char)(
                           (char)(
                                    (char)(
                                          ~(
                                             (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)((char)((char)(-((char[])var27[11])[(int)var28[18]]) - (int)var28[18]))
                                                                     - (int)var28[18]
                                                               )
                                                               - '萞'
                                                         )
                                                         + (int)var28[18]
                                                   )
                                                   + '\uf8d2'
                                             )
                                          )
                                       )
                                       ^ '뿠'
                                 )
                                 << '\n'
                              | (char)(
                                    (char)(
                                          ~(
                                             (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)((char)((char)(-((char[])var27[11])[(int)var28[18]]) - (int)var28[18]))
                                                                     - (int)var28[18]
                                                               )
                                                               - '萞'
                                                         )
                                                         + (int)var28[18]
                                                   )
                                                   + '\uf8d2'
                                             )
                                          )
                                       )
                                       ^ '뿠'
                                 )
                                 >>> 6
                        )
                     )
                  )
               );
               var29 = (long)((int)var28[18] + 1);
               var28[18] = var29;
            }

            var36 = oo000o00Oo00[1] = new String((char[])var27[11]);
         }

         var27[9] = SecretKeyFactory.getInstance(var36);
         var27[7] = new byte[16];
         ((byte[])var27[7])[8] = 74;
         ((byte[])var27[7])[1] = 112;
         ((byte[])var27[7])[10] = 77;
         ((byte[])var27[7])[15] = 101;
         ((byte[])var27[7])[0] = -110;
         ((byte[])var27[7])[6] = 66;
         ((byte[])var27[7])[3] = -25;
         ((byte[])var27[7])[7] = -53;
         ((byte[])var27[7])[4] = -19;
         ((byte[])var27[7])[9] = 7;
         ((byte[])var27[7])[13] = -91;
         ((byte[])var27[7])[11] = -52;
         ((byte[])var27[7])[5] = -2;
         ((byte[])var27[7])[14] = 47;
         ((byte[])var27[7])[2] = 98;
         ((byte[])var27[7])[12] = -51;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var27[21], StandardCharsets.UTF_8).toCharArray(), (byte[])var27[7], 10, 256);
         var27[0] = ((SecretKeyFactory)var27[9]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var27[0];
         String var10003 = oo000o00Oo00[2];
         if (oo000o00Oo00[2] == null) {
            var27[11] = "㟉\uf7b1롈".toCharArray();
            long var32 = 0L;
            var28[18] = var32;

            while ((int)var28[18] < ((char[])var27[11]).length) {
               ((char[])var27[11])[(int)var28[18]] = (char)(
                  (char)(
                     (char)(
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
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                              ((char[])var27[11])[(int)var28[18]]
                                                                                                                                 - '훮'
                                                                                                                           )
                                                                                                                           << '\f'
                                                                                                                        | (char)(
                                                                                                                              ((char[])var27[11])[(int)var28[18]]
                                                                                                                                 - '훮'
                                                                                                                           )
                                                                                                                           >>> 4
                                                                                                                  )
                                                                                                                  - (int)var28[18]
                                                                                                            )
                                                                                                            << 6
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                              ((char[])var27[11])[(int)var28[18]]
                                                                                                                                 - '훮'
                                                                                                                           )
                                                                                                                           << '\f'
                                                                                                                        | (char)(
                                                                                                                              ((char[])var27[11])[(int)var28[18]]
                                                                                                                                 - '훮'
                                                                                                                           )
                                                                                                                           >>> 4
                                                                                                                  )
                                                                                                                  - (int)var28[18]
                                                                                                            )
                                                                                                            >>> '\n'
                                                                                                   )
                                                                                                   - '鰣'
                                                                                             )
                                                                                             + (int)var28[18]
                                                                                       )
                                                                                       - 12277
                                                                                 )
                                                                                 + 5587
                                                                           )
                                                                           + '잸'
                                                                     )
                                                                  )
                                                               )
                                                               >>> 5
                                                            | (char)(
                                                                  ~(
                                                                     (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                              ((char[])var27[11])[(int)var28[18]]
                                                                                                                                 - '훮'
                                                                                                                           )
                                                                                                                           << '\f'
                                                                                                                        | (char)(
                                                                                                                              ((char[])var27[11])[(int)var28[18]]
                                                                                                                                 - '훮'
                                                                                                                           )
                                                                                                                           >>> 4
                                                                                                                  )
                                                                                                                  - (int)var28[18]
                                                                                                            )
                                                                                                            << 6
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                              ((char[])var27[11])[(int)var28[18]]
                                                                                                                                 - '훮'
                                                                                                                           )
                                                                                                                           << '\f'
                                                                                                                        | (char)(
                                                                                                                              ((char[])var27[11])[(int)var28[18]]
                                                                                                                                 - '훮'
                                                                                                                           )
                                                                                                                           >>> 4
                                                                                                                  )
                                                                                                                  - (int)var28[18]
                                                                                                            )
                                                                                                            >>> '\n'
                                                                                                   )
                                                                                                   - '鰣'
                                                                                             )
                                                                                             + (int)var28[18]
                                                                                       )
                                                                                       - 12277
                                                                                 )
                                                                                 + 5587
                                                                           )
                                                                           + '잸'
                                                                     )
                                                                  )
                                                               )
                                                               << 11
                                                      )
                                                      - '쫠'
                                                )
                                                ^ 16613
                                          )
                                          + (int)var28[18]
                                    )
                                 )
                              )
                              + '駶'
                        )
                        - 10519
                  )
               );
               var32 = (long)((int)var28[18] + 1);
               var28[18] = var32;
            }

            var10003 = oo000o00Oo00[2] = new String((char[])var27[11]);
         }

         SecretKeySpec var37 = new SecretKeySpec(var10002, var10003);
         o0o000o0O0o0 = var37;
      }

      var27[12] = Base64.getDecoder().decode(var1);
      var27[19] = Arrays.copyOfRange((byte[])var27[12], 0, 16);
      var27[16] = Arrays.copyOfRange((byte[])var27[12], 16, ((byte[])var27[12]).length);
      String var38 = oo000o00Oo00[3];
      if (oo000o00Oo00[3] == null) {
         var27[11] = "⟯⠼⢹⧆⡳⢘⠭⨺⣟⥴⢡⥮⤋⦐⠥⣪⤧⣬❱⤖".toCharArray();
         long var34 = 0L;
         var28[18] = var34;

         while ((int)var28[18] < ((char[])var27[11]).length) {
            ((char[])var27[11])[(int)var28[18]] = (char)(
               (char)(
                  (char)(
                        (char)(
                              (char)(
                                    -(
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
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               ~(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 >>> 1
                                                                                                                              | (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 << 15
                                                                                                                        )
                                                                                                                        ^ (int)var28[18]
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            >>> 1
                                                                                                         | (char)(
                                                                                                               ~(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 >>> 1
                                                                                                                              | (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 << 15
                                                                                                                        )
                                                                                                                        ^ (int)var28[18]
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            << 15
                                                                                                   )
                                                                                                   - (int)var28[18]
                                                                                             )
                                                                                             - 31101
                                                                                       )
                                                                                       - 15833
                                                                                 )
                                                                              )
                                                                           )
                                                                           - (int)var28[18]
                                                                     )
                                                                     >>> '\b'
                                                                  | (char)(
                                                                        (char)(
                                                                              -(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               ~(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 >>> 1
                                                                                                                              | (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 << 15
                                                                                                                        )
                                                                                                                        ^ (int)var28[18]
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            >>> 1
                                                                                                         | (char)(
                                                                                                               ~(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 >>> 1
                                                                                                                              | (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 << 15
                                                                                                                        )
                                                                                                                        ^ (int)var28[18]
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            << 15
                                                                                                   )
                                                                                                   - (int)var28[18]
                                                                                             )
                                                                                             - 31101
                                                                                       )
                                                                                       - 15833
                                                                                 )
                                                                              )
                                                                           )
                                                                           - (int)var28[18]
                                                                     )
                                                                     << '\b'
                                                            )
                                                            >>> '\t'
                                                         | (char)(
                                                               (char)(
                                                                        (char)(
                                                                              -(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               ~(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 >>> 1
                                                                                                                              | (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 << 15
                                                                                                                        )
                                                                                                                        ^ (int)var28[18]
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            >>> 1
                                                                                                         | (char)(
                                                                                                               ~(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 >>> 1
                                                                                                                              | (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 << 15
                                                                                                                        )
                                                                                                                        ^ (int)var28[18]
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            << 15
                                                                                                   )
                                                                                                   - (int)var28[18]
                                                                                             )
                                                                                             - 31101
                                                                                       )
                                                                                       - 15833
                                                                                 )
                                                                              )
                                                                           )
                                                                           - (int)var28[18]
                                                                     )
                                                                     >>> '\b'
                                                                  | (char)(
                                                                        (char)(
                                                                              -(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               ~(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 >>> 1
                                                                                                                              | (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 << 15
                                                                                                                        )
                                                                                                                        ^ (int)var28[18]
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            >>> 1
                                                                                                         | (char)(
                                                                                                               ~(
                                                                                                                  (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 >>> 1
                                                                                                                              | (char)(
                                                                                                                                    ((char[])var27[11])[(int)var28[18]]
                                                                                                                                       + (int)var28[18]
                                                                                                                                 )
                                                                                                                                 << 15
                                                                                                                        )
                                                                                                                        ^ (int)var28[18]
                                                                                                                  )
                                                                                                               )
                                                                                                            )
                                                                                                            << 15
                                                                                                   )
                                                                                                   - (int)var28[18]
                                                                                             )
                                                                                             - 31101
                                                                                       )
                                                                                       - 15833
                                                                                 )
                                                                              )
                                                                           )
                                                                           - (int)var28[18]
                                                                     )
                                                                     << '\b'
                                                            )
                                                            << 7
                                                   )
                                                   - (int)var28[18]
                                             )
                                             - (int)var28[18]
                                       )
                                    )
                                 )
                                 + (int)var28[18]
                           )
                           ^ '뼖'
                     )
                     - (int)var28[18]
               )
            );
            var34 = (long)((int)var28[18] + 1);
            var28[18] = var34;
         }

         var38 = oo000o00Oo00[3] = new String((char[])var27[11]);
      }

      var27[15] = Cipher.getInstance(var38);
      ((Cipher)var27[15]).init(2, (SecretKey)o0o000o0O0o0, new IvParameterSpec((byte[])var27[19]));
      var27[17] = ((Cipher)var27[15]).doFinal((byte[])var27[16]);
      return oOo00Oo0OOo0[var0] = new String((byte[])var27[17], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void c(String var1, int var2) {
      if (this.eF) {
         this.bv();
      }

      this.eZ = var1;
      this.fb = var2 * 1000;
      this.fc = aHu.BQ() != null ? aHu.BQ().bHf : "unknown";
      this.fe = new ByteArrayOutputStream();
      this.ff = new DataOutputStream(this.fe);
      this.fa = System.currentTimeMillis();
      this.eF = true;
      this.eG = !this.bu();
      this.eH = this.eG;
      this.eI = this.eH ? System.currentTimeMillis() : 0L;
      this.eK = false;
      this.eL = !this.eG;
      this.bF();
      this.eM = false;
      this.eY = false;
      Arrays.fill(this.eU, null);
      this.eV = null;
      this.eW = false;
      this.eX = 0;
      this.eJ = !this.eG;
      if (!this.eG) {
         this.bw();
         this.eJ = false;
      }
   }

   public void b(EntityPlayer var1) {
      if (var1 != null && var1.cLp != null) {
         this.a(new net.minecraft.network.play.server.ba(var1.cLp.cWb, var1.cLp.adN()), net.minecraft.network.a.dbW);
      }
   }

   public void bB() {
      Object[] var10 = new Object[9];
      long[] var11 = new long[9];
      if (aHu.bki != null) {
         this.eM = true;
         this.a(new net.minecraft.network.play.server.n(aHu.bki), net.minecraft.network.a.dbW);
         this.a(new ad(aHu.bki.getEntityId(), aHu.bki.Ub(), true), net.minecraft.network.a.dbW);
         this.a(new aa(aHu.bki, (byte)((int)(aHu.bki.UR() * 256.0F / 360.0F))), net.minecraft.network.a.dbW);
         this.a(
            new x(aHu.bki.getEntityId(), (byte)((int)(aHu.bki.cxY * 256.0F / 360.0F)), (byte)((int)(aHu.bki.po * 256.0F / 360.0F)), aHu.bki.aO),
            net.minecraft.network.a.dbW
         );
         var10[2] = aHu.bki.WJ();
         if ((net.minecraft.entity.ai.attributes.c)var10[2] != null) {
            this.a(new ah(aHu.bki.getEntityId(), ((net.minecraft.entity.ai.attributes.c)var10[2]).Yi()), net.minecraft.network.a.dbW);
         }

         this.c(aHu.bki);
         long var12 = -703244426937928784L;
         var11[6] = var12;
         var12 = var11[6] ^ ((long)0 << 32 ^ var11[6]) & -4294967296L;
         var11[6] = var12;

         while ((int)(var11[6] >>> 32) < 5) {
            var10[1] = aHu.bki.eG((int)(var11[6] >>> 32));
            if ((ItemStack)var10[1] != null) {
               this.a(new net.minecraft.network.play.server.e(aHu.bki.getEntityId(), (int)(var11[6] >>> 32), (ItemStack)var10[1]), net.minecraft.network.a.dbW);
            }

            this.eU[(int)(var11[6] >>> 32)] = ItemStack.aK((ItemStack)var10[1]);
            var12 = var11[6] + 4294967296L;
            var11[6] = var12;
         }

         var10[5] = aHu.bki.Wx().iterator();

         while (((Iterator)var10[5]).hasNext()) {
            var10[1] = (net.minecraft.potion.d)((Iterator)var10[5]).next();
            this.a(new ae(aHu.bki.getEntityId(), (net.minecraft.potion.d)var10[1]), net.minecraft.network.a.dbW);
         }

         this.eN = (int)Math.floor(aHu.bki.gW * 32.0);
         this.eO = (int)Math.floor(aHu.bki.gX * 32.0);
         this.eP = (int)Math.floor(aHu.bki.gY * 32.0);
         this.eQ = (byte)((int)(aHu.bki.cxY * 256.0F / 360.0F));
         this.eR = (byte)((int)(aHu.bki.po * 256.0F / 360.0F));
         this.eS = (byte)((int)(aHu.bki.UR() * 256.0F / 360.0F));
         this.eT = aHu.bki.Ub().el(0);
         this.eV = ItemStack.aK(aHu.bki.cLn.adq());
         this.eW = aHu.bki.cxK;
         this.eX = aHu.bki.cxL;
         this.eY = true;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] b(Packet<?> var1, net.minecraft.network.a var2) {
      try {
      Object[] var10 = new Object[7];
      if (var1 != null && var2 != null) {
         var10[2] = var2.a(EnumConnectionState.dch, var1);
         if ((Integer)var10[2] == null) {
            return null;
         } else {
            ak var4 = new ak(Unpooled.buffer());

            byte[] var15;
            label46: {
               try {
                  try {
                     var4.gr((Integer)var10[2]);
                     var1.b(var4);
                     var10[4] = new byte[var4.readableBytes()];
                     var4.readBytes((byte[])var10[4]);
                     var15 = (byte[])var10[4];
                     break label46;
                  } catch (Exception var13) {
                     var10[4] = var13;
                     var15 = null;
                  }
               } catch (Throwable var14) {
                  var10[6] = var14;
                  var4.release();
                  throw (Throwable)var10[6];
               }

               var4.release();
               return (byte[])var15;
            }

            var4.release();
            return (byte[])var15;
         }
      } else {
         return null;
      }
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public net.minecraft.network.play.server.b bx() {
      Object[] var5 = new Object[4];
      var5[3] = aHu.bkd;
      var5[0] = aHu.BG();
      var5[2] = aHu.bki;
      return new net.minecraft.network.play.server.b(
         ((net.minecraft.client.entity.c)var5[2]).getEntityId(),
         aHu.bjS != null ? aHu.bjS.Im() : ((net.minecraft.client.multiplayer.j)var5[3]).awt().IR(),
         ((net.minecraft.client.multiplayer.j)var5[3]).awt().aAh(),
         ((net.minecraft.client.entity.c)var5[2]).cwk,
         ((net.minecraft.client.multiplayer.j)var5[3]).agY(),
         ((net.minecraft.client.network.h)var5[0]).bIq,
         ((net.minecraft.client.multiplayer.j)var5[3]).agZ(),
         false
      );
   }

   public void bF() {
      this.eC.clear();
      this.eD.clear();
   }

   public void a(byte[] var1, String var2, long var3, long var5, String var7) {
      Object[] var9 = new Object[1];

      try {
         var9[0] = this.a(var1, var2, var3, var5);
         this.a(var7, (byte[])var9[0], var2);
      } catch (Exception var10) {
         var9[0] = var10;
      }
   }

   public void b(es var1) {
      Object[] var4 = new Object[2];
      if (var1.de() instanceof rip.vantage.commons.packet.impl.server.monitoring.a) {
         var4[0] = (rip.vantage.commons.packet.impl.server.monitoring.a)var1.de();
         this.c(((rip.vantage.commons.packet.impl.server.monitoring.a)var4[0]).akn(), ((rip.vantage.commons.packet.impl.server.monitoring.a)var4[0]).aKW());
      } else if (var1.de() instanceof rip.vantage.commons.packet.impl.server.monitoring.h) {
         var4[0] = (rip.vantage.commons.packet.impl.server.monitoring.h)var1.de();
         if (this.eF && ((rip.vantage.commons.packet.impl.server.monitoring.h)var4[0]).akn().equals(this.eZ)) {
            this.bv();
         }
      }
   }

   public void bz() {
      Object[] var5 = new Object[4];
      ArrayList var1;
      synchronized (this.ey) {
         if (this.eB.isEmpty()) {
            return;
         }

         var1 = new ArrayList<>(this.eB);
      }

      Iterator var7 = var1.iterator();

      while (var7.hasNext()) {
         var5[2] = (byte[])var7.next();
         this.a((byte[])var5[2]);
      }
   }

   public bo() {
      this.eB = new ArrayList<>();
      this.eC = new HashSet<>();
      this.eD = new HashMap<>();
      this.eU = new ItemStack[5];
      this.fd = -1;
      this.fg = this::b;
      this.fh = this::a;
      this.fi = this::b;
   }

   public List<GameProfile> c(Packet<?> var1, net.minecraft.network.a var2) {
      Object[] var6 = new Object[3];
      if (var2 != net.minecraft.network.a.dbW || var1 == null) {
         return Collections.emptyList();
      } else if (var1 instanceof net.minecraft.network.play.server.bi) {
         this.a((net.minecraft.network.play.server.bi)var1);
         return Collections.emptyList();
      } else {
         if (var1 instanceof net.minecraft.network.play.server.n) {
            var6[0] = this.a((net.minecraft.network.play.server.n)var1);
            if ((GameProfile)var6[0] != null) {
               return Collections.singletonList((GameProfile)var6[0]);
            }
         }

         return Collections.emptyList();
      }
   }

   static {
      Object[] var23 = new Object[23];
      long[] var24 = new long[23];
      _OOOoo00o0();
      long var25 = 6728821919569805733L;
      var24[21] = var25;
      var25 = var24[21] ^ ((long)0 ^ var24[21]) & 4294967295L;
      var24[21] = var25;
      String var10000 = oOo00Oo0OOo0[0];
      if (oOo00Oo0OOo0[0] == null) {
         String var10001 = oo000o00Oo00[0];
         if (oo000o00Oo00[0] == null) {
            var23[4] = "”簙ᠥဢ\u0c0d\uf009琕⠑⟽쯹㠅\ue800\u17edῩ㿵뿱쿝쯙㟥ﯡￎ쏉ￖ蟒鮽뎹珅⟁ᮮ➩⾵\uebb1Პ࢚䲦璡\udc8d墉袕㢒\udc7d聹粆沂졭塩灶塱ᑞ鱙ᑦ쁦юꑉ챕뱑\uf43d꠹ꑂあⰮ\uf429䰶\ue431팝\uf719\ueb25뜦鼊\udf09꜒\ue711ﻷ盺\udf02伂苮\udeee\udaf2䛳뻚廚㛦ዢ⋎\uaaceỖ\ue2d6犾㊻盆\ue6c6⊮\ue2ae⚯庲쮞쮚辦枢宎뾎\uf792排䍷쭻⍿箂坮荫\ue372쭲\uef5a\u175b꽢흦ꭊ썋䍏筓ᬷ霾흂㭃⬧\ue32e팲欳툚\uea1b\uf222혦먇蘋㘏ਔ\uedfa旻䷿\uda06\ue1ea㧬淯⇴㷗臛⇟㷣᷇䧌族㧔醴궻햿嗃궧趫涯ⶴ麗芛皟犤늇芋誐ઔ\u0a78扻奔ኄ⩨䉬鹯왳\uea57剜깟䙤版쉌뙏禎ꈸ먻Ꙁ\ue243阧\ue22b昰ሴ愘鴛ഡ\ue123ഉﴍ褐\ue113\u20f8䓼礀甄部壬룰㓴䃙峜რ賤壈\u20cd惐ꃔ\uecb8½ﳁⓅⲨ碬₰傴\uf598妜얠綥\uf188\ud98c禑䶕奸酼얀疄텨\u2d6d녰녵ᕙ赝륡㕥땈쵍煑祕㤹봼蕁굄\ud928꤬ﴲ\uf134\ue818퀝ﰠ‥选\uf80dဒ\uf814\ue3f9⯽␁䐅폩꯭\ueff1濵忙ᯝ쟡\udfe5築쿍㏒翕뮹\u07be㿁\ue7c5鎩뮭ꮱ꾵ﲙ\u209e傢䲦뢉㒎䂒㒖灺둽킁ᒆ⑪桮塲챵屚\udc5d恢푥顉쑎桒衖砺鐽求ꡅﰩ\ud82d\uec31ﰵ会ﻯ匢ᬦ伊묂닾化\ufaf9뼒\ueb01켆묦竮웲䋶⋚گ⻢ꪪ⛃狎銾뛖᪺㫏㛂囆\uf2e6۟ꋞ\ue6da瞚羞Ꭲ\ue36a힆箎箒厖㾓㾏瞂䮇彪\uefa2杲彶뼶輯묫ꌪ㝃䬿㜻ꌺ\ueb56ꍒ㍋歇⽣፟譛䝗凳緯\ue9ee䗧툃췿藻엷㸓\uee12昋툊혣ᘟ昛㈗㖴ᖯ㶫醧䇄㗀\uf1bbָꇓ⧏\ue1cbৈ懣\ue9dfꗛ⧗⩳ੰ陫\uda67窃᩿홻繸檔\uf28f溌劇횣抟際캘\u0a34눯똫㈨鉃뉀눼\uaa38๔詐艌ᙈ멤䙠⩜鹘ᣴ쳰\ue0eb೨씄\udcffࣽ賸봔줐礌锈崤픟䔜ㄘ䢵ᒰ첬벨裄쓀ҽ撸᳔\ue8d0료\ue4c8ქӡ僜郘䵵镰ᥬ㵩覄綁嵼浸궔嶑禍䆉\ud9a4醠䶝ꖘ촴ऱ씬㴩ꕅ煁\u193dह륕핐酌ꥈꥥ煡\ua95d啙鯵俱忭௪怅\ue401⯽Ϻꐕ␑琍㰉젥\ue021\ud81c㠙ꞵ䞲쮭㎩ᯅￂ讽箹珕㏒鏍ῊᏥ\ue7e1⏞ꏙ\uf075䱲쁭顩貆삁걽롹沖꒑\ue08d첊ウ炢ᒞ咚頵簲䀮䀪졅졂창债葖롖ᑎ籊㡦ၢꡚꑙ۶뫲틭嫪弆༂㫾\u2efa\udb12팑⌎윊ꬢᬢ圞뜞몶뚶ꚪ䚪틅ꛆ䚾ົ⫏ዓꛊ狊髢狣Ở囚ꍲ୳뭮콪\u0b7f\u0383獾佻枖掓澇\udb8e뾢探林厛㌯윲謧圫뭆㍃✷켺\u1f4f㽓ཇ⽋㍟正魚鍛ꗯᇳ\ue9eaᇫ뇿츃\uf5f7㗻쨏\uee16娇ꈋḟ\ue223㘗嘛ᆯ䆴閧㦫ᖿ\ue9c3䆸疻⇐㗔뇇\u19cb᧟ᗣ觗ꇛ副扳剧橫쩿ʄ\uf277䉼횏⺔暇芌"
               .toCharArray();
            var25 = 0L;
            var24[5] = var25;

            while ((int)var24[5] < ((char[])var23[4]).length) {
               ((char[])var23[4])[(int)var24[5]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                    (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)(
                                                                     (char)(-((char)(((char[])var23[4])[(int)var24[5]] + 854))) >>> 2
                                                                        | (char)(-((char)(((char[])var23[4])[(int)var24[5]] + 854))) << 14
                                                                  )
                                                               )
                                                               + 29951
                                                         )
                                                         ^ (int)var24[5]
                                                   )
                                                   ^ 3291
                                             )
                                             + 1502
                                       )
                                       - '郗'
                                 )
                                 >>> '\b'
                              | (char)(
                                    (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)(
                                                                     (char)(-((char)(((char[])var23[4])[(int)var24[5]] + 854))) >>> 2
                                                                        | (char)(-((char)(((char[])var23[4])[(int)var24[5]] + 854))) << 14
                                                                  )
                                                               )
                                                               + 29951
                                                         )
                                                         ^ (int)var24[5]
                                                   )
                                                   ^ 3291
                                             )
                                             + 1502
                                       )
                                       - '郗'
                                 )
                                 << '\b'
                        )
                        + (int)var24[5]
                  )
               );
               var25 = (long)((int)var24[5] + 1);
               var24[5] = var25;
            }

            var10001 = oo000o00Oo00[0] = new String((char[])var23[4]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var23[3] = var10000.toCharArray();
      var25 = -6454542252231772484L;
      var24[9] = var25;
      var25 = var24[9] ^ ((long)484 << 32 ^ var24[9]) & -4294967296L;
      var24[9] = var25;
      var25 = -8843352368406532261L;
      var24[11] = var25;
      var25 = var24[11] ^ ((long)0 ^ var24[11]) & 4294967295L;
      var24[11] = var25;

      while ((int)var24[11] < (int)(var24[9] >>> 32)) {
         char[] var44 = (char[])var23[3];
         int var48 = (int)var24[11];
         var25 = var24[11] ^ (var24[11] ^ var24[11] + 1L) & 4294967295L;
         var24[11] = var25;
         var25 = var24[9] ^ ((long)var44[var48] ^ var24[9]) & 4294967295L;
         var24[9] = var25;
         char[] var45 = (char[])var23[3];
         var48 = (int)var24[11];
         var25 = var24[11] ^ (var24[11] ^ var24[11] + 1L) & 4294967295L;
         var24[11] = var25;
         var25 = var24[21] ^ ((long)var45[var48] << 32 ^ var24[21]) & -4294967296L;
         var24[21] = var25;
         int var46 = (int)var24[9] << 16 | (int)(var24[21] >>> 32);
         var25 = -3039461647512860953L;
         var24[6] = var25;
         var25 = var24[6] ^ ((long)var46 << 32 ^ var24[6]) & -4294967296L;
         var24[6] = var25;
         var23[14] = new char[(int)(var24[6] >>> 32)];
         var25 = var24[11] ^ (0L ^ var24[11]) & -4294967296L;
         var24[11] = var25;

         while ((int)(var24[11] >>> 32) < (int)(var24[6] >>> 32)) {
            ((char[])var23[14])[(int)(var24[11] >>> 32)] = ((char[])var23[3])[(int)var24[11] + (int)(var24[11] >>> 32)];
            var25 = var24[11] + 4294967296L;
            var24[11] = var25;
         }

         var48 = (int)var24[21];
         var25 = var24[21] ^ (var24[21] ^ var24[21] + 1L) & 4294967295L;
         var24[21] = var25;
         O0OoOO0OOOOO[var48] = new String((char[])var23[14]);
         var25 = var24[11] ^ ((long)((int)var24[11] + (int)(var24[6] >>> 32)) ^ var24[11]) & 4294967295L;
         var24[11] = var25;
      }

      ew = 262144;
      var10000 = _obf_9;
      if (_obf_9 == null) {
         var10000 = _obf_9 = (String)O0OoOO0OOOOO[14] + (String)O0OoOO0OOOOO[2];
      }

      ev = UUID.fromString(var10000);
   }

   public void a(String var1, byte[] var2, String var3) {
      Object[] var10 = new Object[6];
      long[] var11 = new long[6];

      try {
         if (var1 == null || rip.vantage.network.core.a.aLC().aLL() == null) {
            return;
         }

         String var10000 = h(var1);
         int var10001 = var2.length;
         var10[2] = h(var3);
         long var12 = 6653941560453680340L;
         var11[1] = var12;
         var12 = var11[1] ^ ((long)var10001 << 32 ^ var11[1]) & -4294967296L;
         var11[1] = var12;
         var10[5] = var10000;
         var10[3] = "{\"id\":30,\"a\":\"" + (String)var10[5] + "\",\"b\":" + (int)(var11[1] >>> 32) + ",\"c\":\"" + (String)var10[2] + "\"}";
         rip.vantage.network.core.a.aLC().aLL().sendMessage((String)var10[3]);
         rip.vantage.network.core.a.aLC().aLL().o(var2);
      } catch (Exception var14) {
         var10[3] = var14;
      }
   }

   public GameProfile a(UUID var1, String var2) {
      Object[] var10 = new Object[7];
      if (var1 == null) {
         return null;
      } else {
         GameProfile var3 = this.eD.get(var1);
         if (this.a(var3)) {
            return var3;
         } else {
            if (aHu.BG() != null) {
               var10[3] = aHu.BG().d(var1);
               if ((net.minecraft.client.network.o)var10[3] != null && this.a(((net.minecraft.client.network.o)var10[3]).IQ())) {
                  var3 = ((net.minecraft.client.network.o)var10[3]).IQ();
                  this.b(var3);
                  return var3;
               }
            }

            if (aHu.bkd != null) {
               var10[3] = aHu.bkd.n(var1);
               if ((EntityPlayer)var10[3] != null && this.a(((EntityPlayer)var10[3]).IQ())) {
                  var3 = ((EntityPlayer)var10[3]).IQ();
                  this.b(var3);
                  return var3;
               }
            }

            var10[3] = this.i(var2 != null ? var2 : this.b(var1));
            if ((String)var10[3] == null) {
               return null;
            } else {
               var3 = new GameProfile(var1, (String)var10[3]);
               this.b(var3);
               return var3;
            }
         }
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
