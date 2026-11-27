package hackclient.rise;

import java.awt.Color;
import java.awt.Desktop;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.client.gui.ScaledResolution;

public class aap extends ado {
   public String aFO;
   public String aFP;
   public rip.vantage.commons.util.time.a bN;
   public static String O0OoOO0OOOOO;
   public boolean aFQ;
   public static Object oo000o00Oo00;
   public static String[] oO000O00OO00 = new String[4];
   public adw aFL;
   public static String[] o0000000O000 = new String[1];
   public adr[] menuButtons;
   public agm aFI = gc.ku.a(64, ge.kG);
   public static String o0Oo000O0oO;
   @EventLink
   public dk<es> aFS;
   public static String oO00O0OO0ooO;
   public static String _obf_1;
   public static String _obf_2;
   private static int[] ooO00oO0OoO0;
   public static Object[] o0o000o0O0o0 = new Object[30];
   public static Object[] oOo00Oo0OOo0;
   public afq animation = new afq(afr.aJK, 600L);
   public agw aFM;
   public static String Oo0o00000O00;
   public static String ooo00oo0Ooo0;
   public afq aFJ = new afq(afr.aJF, 3000L);
   public boolean aFN;
   public String jc;
   public adw aFK;
   public boolean aFR;
   private static int o0O000O0O0O0;
   private static boolean oOO00OO0OOO0;

   public void sb() {
      this.aW(this.aFM.getText());
   }

   public void aW(String var1) {
      Object[] var7 = new Object[5];
      long[] var8 = new long[5];
      if (!this.aFN) {
         try {
            var7[1] = akj.wX();
            if (this.aFP != null && this.aFP.equals((String)var7[1])) {
            }
         } catch (Exception var11) {
            var7[1] = var11;
            ((Exception)var7[1]).printStackTrace();
         }

         try {
            if (this.aFO == null) {
               this.sa();
            }

            var7[1] = "6.9.95".split("\\.");
            var7[3] = this.aFO.split("\\.");
            long var9 = 380559091601952951L;
            var8[4] = var9;
            var9 = var8[4] ^ ((long)0 << 32 ^ var8[4]) & -4294967296L;
            var8[4] = var9;

            while ((int)(var8[4] >>> 32) < 2) {
               if (Float.parseFloat(((String[])var7[1])[(int)(var8[4] >>> 32)]) < Float.parseFloat(((String[])var7[3])[(int)(var8[4] >>> 32)])) {
                  String var10001 = _obf_1;
                  if (_obf_1 == null) {
                     var10001 = _obf_1 = "A newer version is available please update your " + "client on https://Vantage.Rip";
                  }

                  System.out.println(var10001);
                  var10001 = Oo0o00000O00;
                  if (Oo0o00000O00 == null) {
                     var10001 = Oo0o00000O00 = "A newer version is available please update your client on https://Vantage." + "Rip";
                  }

                  this.aX(var10001);
                  return;
               }

               var9 = var8[4] + 4294967296L;
               var8[4] = var9;
            }
         } catch (Exception var12) {
            var7[1] = var12;
            ((Exception)var7[1]).printStackTrace();
         }

         rip.vantage.network.core.a.aLC().km(var1);
         rip.vantage.network.core.a.aLC().aLJ();
         this.aFN = true;
         this.bN.aX();
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      Object[] var14 = new Object[10];
      long[] var15 = new long[10];
      if (this.menuButtons != null) {
         if (var3 == 0) {
            var14[0] = this.menuButtons;
            int var10000 = ((adr[])var14[0]).length;
            long var16 = 8684061730856824315L;
            var15[4] = var16;
            var16 = var15[4] ^ ((long)var10000 ^ var15[4]) & 4294967295L;
            var15[4] = var16;
            var16 = var15[4] ^ (0L ^ var15[4]) & -4294967296L;
            var15[4] = var16;

            while ((int)(var15[4] >>> 32) < (int)var15[4]) {
               adr var7 = ((adr[])var14[0])[(int)(var15[4] >>> 32)];
               if (ael.a(var7.getX(), var7.getY(), var7.px(), var7.db(), var1, var2)) {
                  var7.rX();
                  break;
               }

               var16 = var15[4] + 4294967296L;
               var15[4] = var16;
            }

            this.aFM.d(var1, var2, var3);
         }
      }
   }

   @Override
   public void onGuiClosed() {
      a.a.e().c(this);
   }

   public void sa() {
      String var10001 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10001 = o0Oo000O0oO = "https://raw.githubusercontent.com/risellc/LatestRiseVe" + "rsion/main/Version";
      }

      this.aFO = aem.aY(var10001);
   }

   public void e(es var1) {
      Object[] var15 = new Object[13];
      long[] var16 = new long[13];
      if (var1.de() instanceof rip.vantage.commons.packet.impl.server.protection.b) {
         var15[5] = (rip.vantage.commons.packet.impl.server.protection.b)var1.de();
         System.out.println("Auth");
         rip.vantage.network.handler.c.eVF.aX();
         byte var10000 = (byte)(((rip.vantage.commons.packet.impl.server.protection.b)var15[5]).aLj() ? 1 : 0);
         long var17 = -2736277561426247888L;
         var16[2] = var17;
         var17 = var16[2] ^ ((long)var10000 << 32 ^ var16[2]) & -4294967296L;
         var16[2] = var17;
         this.aFQ = false;
         if ((int)(var16[2] >>> 32) != 0) {
            try {
               String var4 = ((rip.vantage.commons.packet.impl.server.protection.b)var15[5]).aLi();
               if (var4 != null && !var4.isEmpty()) {
                  String var30 = akj.wX();
                  if (!rip.vantage.security.l.aL(var30, var4)) {
                     System.out.println("EC61");
                     var17 = var16[2] ^ (0L ^ var16[2]) & -4294967296L;
                     var16[2] = var17;
                     this.aFQ = true;

                     try {
                        StringSelection var33 = new StringSelection(var30);
                        var15[10] = Toolkit.getDefaultToolkit().getSystemClipboard();
                        ((Clipboard)var15[10]).setContents(var33, new StringSelection("Rise"));
                     } catch (Exception var25) {
                     }
                  }
               }
            } catch (NoSuchMethodError var26) {
               try {
                  String var29 = akj.wX();
                  StringSelection var32 = new StringSelection(var29);
                  var15[10] = Toolkit.getDefaultToolkit().getSystemClipboard();
                  ((Clipboard)var15[10]).setContents(var32, new StringSelection("Rise"));
               } catch (Exception var24) {
               }
            } catch (Exception var27) {
               try {
                  String var5 = akj.wX();
                  StringSelection var6 = new StringSelection(var5);
                  var15[10] = Toolkit.getDefaultToolkit().getSystemClipboard();
                  ((Clipboard)var15[10]).setContents(var6, new StringSelection("Rise"));
               } catch (Exception var23) {
               }
            }
         }

         if ((int)(var16[2] >>> 32) != 0 && !rip.vantage.security.l.cW(((int)(var16[2] >>> 101 + ooO00oO0OoO0[357])) != 0)) {
            System.out.println((String)o0o000o0O0o0[ooO00oO0OoO0[358] * -117 * -2083697005 << 29 | ooO00oO0OoO0[358] * -117 * -2083697005 >>> 3]);

            try {
               System.exit(1);
            } catch (Throwable var20) {
            }

            try {
               Runtime.getRuntime().halt(1);
            } catch (Throwable var19) {
            }

            throw new SecurityException(
               (String)o0o000o0O0o0[(
                        ((27262976 >>> 5 | 27262976 << 27) << 5 | (27262976 >>> 5 | 27262976 << 27) >>> 27) >>> 15
                           | ((27262976 >>> 5 | 27262976 << 27) << 5 | (27262976 >>> 5 | 27262976 << 27) >>> 27) << 17
                     )
                     << 27
                  | (
                        ((27262976 >>> 5 | 27262976 << 27) << 5 | (27262976 >>> 5 | 27262976 << 27) >>> 27) >>> 15
                           | ((27262976 >>> 5 | 27262976 << 27) << 5 | (27262976 >>> 5 | 27262976 << 27) >>> 27) << 17
                     )
                     >>> 5]
            );
         }

         if ((int)(var16[2] >>> 32) != 0) {
            rip.vantage.security.l.aNz();
            this.aFP = null;
            this.aFR = false;
            rip.vantage.security.l.aNx();
            aHu.f(() -> aHu.a(new aeb()));
            a.a.p().tW();
         } else {
            rip.vantage.security.l.aNx();
            this.aX(((rip.vantage.commons.packet.impl.server.protection.b)var15[5]).aLo());
            String var28 = null;

            try {
               var28 = akj.wX();
               StringSelection var31 = new StringSelection(var28);
               Clipboard var34 = Toolkit.getDefaultToolkit().getSystemClipboard();
               var34.setContents(var31, new StringSelection("Rise"));
            } catch (Exception var22) {
               var22.printStackTrace();
            }

            var17 = var16[2]
               ^ (
                     (long)(
                           !this.aFQ
                                 && (
                                    ((rip.vantage.commons.packet.impl.server.protection.b)var15[5]).aLo() == null
                                       || !((rip.vantage.commons.packet.impl.server.protection.b)var15[5]).aLo().equalsIgnoreCase("HWID_MISMATCH")
                                 )
                              ? 0
                              : 1
                        )
                        ^ var16[2]
                  )
                  & 4294967295L;
            var16[2] = var17;
            if ((int)var16[2] != 0 && !this.aFR) {
               this.aFR = true;
               this.aFP = var28;

               try {
                  Desktop var38 = Desktop.getDesktop();
                  String var10003 = oO00O0OO0ooO;
                  if (oO00O0OO0ooO == null) {
                     var10003 = oO00O0OO0ooO = "https://youtu.be/jeYD" + "ms69hBo";
                  }

                  URI var10001 = new URI(var10003);
                  var38.browse(var10001);
               } catch (URISyntaxException | IOException var21) {
                  var21.printStackTrace();
               }
            }
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      Object[] var6 = new Object[2];
      if (this.aFJ.tp() < 255.0) {
         ajk.aTW.a(ajo.aUd, var3, null);
      }

      var6[1] = aHu.ka;
      this.b(gh.kW).c(() -> b((ScaledResolution)var6[1]));
      this.aFK.c(var1, var2, var3);
      this.aFL.c(var1, var2, var3);
      this.b(gh.kX).c(() -> this.a((ScaledResolution)var6[1]));
   }

   public aap() {
      this.bN = new rip.vantage.commons.util.time.a();
      this.aFP = null;
      this.aFS = this::e;
      a.a.e().b(this);
   }

   private static void _OOOoo00o0/* $VF was: 0OOOoo00o0*/() {
      ooO00oO0OoO0 = new int[400];
      ooO00oO0OoO0[30] = 11;
      ooO00oO0OoO0[162] = 71400;
      ooO00oO0OoO0[144] = 89;
      ooO00oO0OoO0[70] = 11;
      ooO00oO0OoO0[135] = 121;
      ooO00oO0OoO0[195] = 64032;
      ooO00oO0OoO0[269] = 31;
      ooO00oO0OoO0[52] = 29;
      ooO00oO0OoO0[117] = 87;
      ooO00oO0OoO0[353] = 4455;
      ooO00oO0OoO0[262] = 1;
      ooO00oO0OoO0[16] = 25;
      ooO00oO0OoO0[1] = 25;
      ooO00oO0OoO0[37] = 119;
      ooO00oO0OoO0[281] = -4998;
      ooO00oO0OoO0[29] = 123;
      ooO00oO0OoO0[119] = 531757897;
      ooO00oO0OoO0[200] = 11;
      ooO00oO0OoO0[127] = 613566734;
      ooO00oO0OoO0[87] = 103;
      ooO00oO0OoO0[107] = 1857283155;
      ooO00oO0OoO0[116] = 33;
      ooO00oO0OoO0[161] = 91;
      ooO00oO0OoO0[392] = 123;
      ooO00oO0OoO0[131] = 3424;
      ooO00oO0OoO0[379] = -9317;
      ooO00oO0OoO0[95] = 1;
      ooO00oO0OoO0[325] = -252645002;
      ooO00oO0OoO0[102] = 41;
      ooO00oO0OoO0[257] = 15;
      ooO00oO0OoO0[268] = 1;
      ooO00oO0OoO0[223] = 7;
      ooO00oO0OoO0[20] = 11;
      ooO00oO0OoO0[220] = 1073741919;
      ooO00oO0OoO0[169] = 57;
      ooO00oO0OoO0[33] = -101;
      ooO00oO0OoO0[69] = 15;
      ooO00oO0OoO0[22] = 17;
      ooO00oO0OoO0[145] = 5;
      ooO00oO0OoO0[63] = 17;
      ooO00oO0OoO0[374] = 27;
      ooO00oO0OoO0[238] = 67;
      ooO00oO0OoO0[160] = -81;
      ooO00oO0OoO0[114] = 115;
      ooO00oO0OoO0[202] = 1556152320;
      ooO00oO0OoO0[337] = 95;
      ooO00oO0OoO0[298] = -84215045;
      ooO00oO0OoO0[32] = -54;
      ooO00oO0OoO0[318] = 0;
      ooO00oO0OoO0[289] = 9;
      ooO00oO0OoO0[171] = 5;
      ooO00oO0OoO0[328] = -105;
      ooO00oO0OoO0[31] = 21;
      ooO00oO0OoO0[205] = 17;
      ooO00oO0OoO0[347] = 1056139499;
      ooO00oO0OoO0[133] = -6;
      ooO00oO0OoO0[235] = -1;
      ooO00oO0OoO0[126] = 3;
      ooO00oO0OoO0[176] = 1207959631;
      ooO00oO0OoO0[267] = -147457;
      ooO00oO0OoO0[163] = 1775253149;
      ooO00oO0OoO0[23] = 8388481;
      ooO00oO0OoO0[246] = -1;
      ooO00oO0OoO0[310] = -3631;
      ooO00oO0OoO0[141] = 31;
      ooO00oO0OoO0[184] = 15;
      ooO00oO0OoO0[75] = -29;
      ooO00oO0OoO0[241] = 25;
      ooO00oO0OoO0[65] = -41;
      ooO00oO0OoO0[341] = 19;
      ooO00oO0OoO0[363] = -1840700270;
      ooO00oO0OoO0[57] = -105;
      ooO00oO0OoO0[182] = -1233125376;
      ooO00oO0OoO0[297] = 0;
      ooO00oO0OoO0[369] = -117;
      ooO00oO0OoO0[275] = 19;
      ooO00oO0OoO0[312] = 266059921;
      ooO00oO0OoO0[274] = 125;
      ooO00oO0OoO0[290] = 27;
      ooO00oO0OoO0[349] = 685936476;
      ooO00oO0OoO0[360] = -2083697005;
      ooO00oO0OoO0[356] = -101;
      ooO00oO0OoO0[106] = -1;
      ooO00oO0OoO0[9] = 113;
      ooO00oO0OoO0[71] = 21;
      ooO00oO0OoO0[375] = 15;
      ooO00oO0OoO0[201] = 21;
      ooO00oO0OoO0[115] = -153;
      ooO00oO0OoO0[260] = 25;
      ooO00oO0OoO0[3] = 11;
      ooO00oO0OoO0[39] = 0;
      ooO00oO0OoO0[293] = -45;
      ooO00oO0OoO0[306] = -31;
      ooO00oO0OoO0[272] = -1;
      ooO00oO0OoO0[99] = 95;
      ooO00oO0OoO0[179] = 27;
      ooO00oO0OoO0[165] = -53;
      ooO00oO0OoO0[79] = 1610612734;
      ooO00oO0OoO0[368] = -99;
      ooO00oO0OoO0[350] = 21;
      ooO00oO0OoO0[261] = Integer.MAX_VALUE;
      ooO00oO0OoO0[5] = 13;
      ooO00oO0OoO0[273] = 485562913;
      ooO00oO0OoO0[17] = -33;
      ooO00oO0OoO0[243] = 1;
      ooO00oO0OoO0[137] = 17;
      ooO00oO0OoO0[302] = 13;
      ooO00oO0OoO0[140] = 258;
      ooO00oO0OoO0[19] = 21;
      ooO00oO0OoO0[158] = 27;
      ooO00oO0OoO0[301] = -51;
      ooO00oO0OoO0[12] = 64;
      ooO00oO0OoO0[388] = 55;
      ooO00oO0OoO0[109] = 3;
      ooO00oO0OoO0[255] = -536870912;
      ooO00oO0OoO0[322] = 81;
      ooO00oO0OoO0[198] = 373475417;
      ooO00oO0OoO0[222] = 25;
      ooO00oO0OoO0[381] = -109;
      ooO00oO0OoO0[394] = -73;
      ooO00oO0OoO0[208] = -1191041351;
      ooO00oO0OoO0[399] = -1;
      ooO00oO0OoO0[292] = -1;
      ooO00oO0OoO0[42] = 107;
      ooO00oO0OoO0[295] = 1;
      ooO00oO0OoO0[74] = 724452315;
      ooO00oO0OoO0[240] = 7;
      ooO00oO0OoO0[90] = 17;
      ooO00oO0OoO0[382] = -6127617;
      ooO00oO0OoO0[253] = 21;
      ooO00oO0OoO0[121] = 105;
      ooO00oO0OoO0[355] = -77;
      ooO00oO0OoO0[278] = 14336;
      ooO00oO0OoO0[225] = 9;
      ooO00oO0OoO0[357] = -69;
      ooO00oO0OoO0[82] = -41;
      ooO00oO0OoO0[390] = -244429040;
      ooO00oO0OoO0[187] = 51;
      ooO00oO0OoO0[177] = -79;
      ooO00oO0OoO0[49] = 93;
      ooO00oO0OoO0[329] = 101058053;
      ooO00oO0OoO0[284] = 1035;
      ooO00oO0OoO0[230] = -28137;
      ooO00oO0OoO0[300] = -51;
      ooO00oO0OoO0[125] = 15;
      ooO00oO0OoO0[248] = 17;
      ooO00oO0OoO0[386] = -105;
      ooO00oO0OoO0[285] = -954437177;
      ooO00oO0OoO0[380] = 1455319497;
      ooO00oO0OoO0[111] = 3;
      ooO00oO0OoO0[371] = 5;
      ooO00oO0OoO0[389] = -53;
      ooO00oO0OoO0[265] = 5;
      ooO00oO0OoO0[231] = 3;
      ooO00oO0OoO0[58] = -1;
      ooO00oO0OoO0[157] = 5;
      ooO00oO0OoO0[345] = 15;
      ooO00oO0OoO0[76] = 838042399;
      ooO00oO0OoO0[211] = 1122;
      ooO00oO0OoO0[224] = -34177;
      ooO00oO0OoO0[134] = 29;
      ooO00oO0OoO0[2] = 7;
      ooO00oO0OoO0[130] = -1;
      ooO00oO0OoO0[254] = -27;
      ooO00oO0OoO0[199] = -1875962727;
      ooO00oO0OoO0[216] = 238;
      ooO00oO0OoO0[54] = 15;
      ooO00oO0OoO0[210] = -91;
      ooO00oO0OoO0[258] = 17;
      ooO00oO0OoO0[227] = 67;
      ooO00oO0OoO0[124] = 17;
      ooO00oO0OoO0[395] = 25;
      ooO00oO0OoO0[51] = 3;
      ooO00oO0OoO0[91] = 127;
      ooO00oO0OoO0[170] = 27;
      ooO00oO0OoO0[188] = 520;
      ooO00oO0OoO0[152] = -637534198;
      ooO00oO0OoO0[28] = -558694400;
      ooO00oO0OoO0[397] = -8;
      ooO00oO0OoO0[159] = 1604712975;
      ooO00oO0OoO0[174] = -587345955;
      ooO00oO0OoO0[288] = 23;
      ooO00oO0OoO0[219] = 1;
      ooO00oO0OoO0[383] = 17;
      ooO00oO0OoO0[151] = 1926714301;
      ooO00oO0OoO0[308] = 15;
      ooO00oO0OoO0[67] = -2147483602;
      ooO00oO0OoO0[304] = 2621587;
      ooO00oO0OoO0[279] = 21;
      ooO00oO0OoO0[364] = -7;
      ooO00oO0OoO0[236] = -603425157;
      ooO00oO0OoO0[78] = -5;
      ooO00oO0OoO0[43] = 3;
      ooO00oO0OoO0[10] = -89;
      ooO00oO0OoO0[56] = 104;
      ooO00oO0OoO0[206] = 15;
      ooO00oO0OoO0[335] = -83;
      ooO00oO0OoO0[46] = 29;
      ooO00oO0OoO0[249] = 11;
      ooO00oO0OoO0[393] = 55;
      ooO00oO0OoO0[352] = -25;
      ooO00oO0OoO0[377] = 27;
      ooO00oO0OoO0[11] = -33;
      ooO00oO0OoO0[168] = -527452096;
      ooO00oO0OoO0[291] = 2147483589;
      ooO00oO0OoO0[233] = 119;
      ooO00oO0OoO0[14] = -1;
      ooO00oO0OoO0[372] = 27;
      ooO00oO0OoO0[327] = -17;
      ooO00oO0OoO0[319] = -65;
      ooO00oO0OoO0[280] = 11;
      ooO00oO0OoO0[242] = 31;
      ooO00oO0OoO0[47] = 3;
      ooO00oO0OoO0[105] = 887;
      ooO00oO0OoO0[55] = 17;
      ooO00oO0OoO0[303] = 19;
      ooO00oO0OoO0[326] = -127;
      ooO00oO0OoO0[286] = -113;
      ooO00oO0OoO0[41] = 1;
      ooO00oO0OoO0[203] = -858993459;
      ooO00oO0OoO0[62] = 505290278;
      ooO00oO0OoO0[45] = -1114151466;
      ooO00oO0OoO0[21] = 15;
      ooO00oO0OoO0[192] = 31;
      ooO00oO0OoO0[175] = 91;
      ooO00oO0OoO0[8] = -39;
      ooO00oO0OoO0[338] = 7340032;
      ooO00oO0OoO0[190] = 3;
      ooO00oO0OoO0[83] = -79;
      ooO00oO0OoO0[324] = 23;
      ooO00oO0OoO0[197] = 21;
      ooO00oO0OoO0[339] = 1;
      ooO00oO0OoO0[181] = 32;
      ooO00oO0OoO0[361] = 29;
      ooO00oO0OoO0[218] = -1;
      ooO00oO0OoO0[180] = 23;
      ooO00oO0OoO0[271] = 17;
      ooO00oO0OoO0[313] = 3145728;
      ooO00oO0OoO0[88] = 91;
      ooO00oO0OoO0[48] = -23;
      ooO00oO0OoO0[154] = 29;
      ooO00oO0OoO0[129] = 77;
      ooO00oO0OoO0[72] = 1062196213;
      ooO00oO0OoO0[317] = 29;
      ooO00oO0OoO0[189] = 29;
      ooO00oO0OoO0[250] = 21;
      ooO00oO0OoO0[85] = 333589835;
      ooO00oO0OoO0[89] = -78;
      ooO00oO0OoO0[256] = 105;
      ooO00oO0OoO0[348] = 61;
      ooO00oO0OoO0[214] = 27;
      ooO00oO0OoO0[93] = 115;
      ooO00oO0OoO0[84] = -13;
      ooO00oO0OoO0[35] = -95;
      ooO00oO0OoO0[307] = 17;
      ooO00oO0OoO0[294] = -23;
      ooO00oO0OoO0[373] = 5;
      ooO00oO0OoO0[217] = -1227133513;
      ooO00oO0OoO0[259] = 7;
      ooO00oO0OoO0[296] = 31;
      ooO00oO0OoO0[194] = 1057222719;
      ooO00oO0OoO0[247] = 15;
      ooO00oO0OoO0[320] = -3;
      ooO00oO0OoO0[193] = -1;
      ooO00oO0OoO0[212] = 99;
      ooO00oO0OoO0[149] = 7;
      ooO00oO0OoO0[226] = 23;
      ooO00oO0OoO0[94] = -93;
      ooO00oO0OoO0[228] = 25;
      ooO00oO0OoO0[323] = 9;
      ooO00oO0OoO0[384] = 15;
      ooO00oO0OoO0[385] = -83;
      ooO00oO0OoO0[387] = -81037174;
      ooO00oO0OoO0[376] = 17;
      ooO00oO0OoO0[196] = 11;
      ooO00oO0OoO0[26] = 21;
      ooO00oO0OoO0[132] = 1926714301;
      ooO00oO0OoO0[113] = 81;
      ooO00oO0OoO0[155] = -1;
      ooO00oO0OoO0[139] = 13;
      ooO00oO0OoO0[237] = -121;
      ooO00oO0OoO0[6] = 19;
      ooO00oO0OoO0[358] = 403800496;
      ooO00oO0OoO0[147] = 1078904042;
      ooO00oO0OoO0[209] = -1;
      ooO00oO0OoO0[34] = -1;
      ooO00oO0OoO0[150] = -13;
      ooO00oO0OoO0[138] = 19;
      ooO00oO0OoO0[156] = 87;
      ooO00oO0OoO0[186] = 23;
      ooO00oO0OoO0[398] = 7;
      ooO00oO0OoO0[146] = 27;
      ooO00oO0OoO0[61] = -113;
      ooO00oO0OoO0[38] = -51;
      ooO00oO0OoO0[120] = 41;
      ooO00oO0OoO0[245] = 87;
      ooO00oO0OoO0[276] = 13;
      ooO00oO0OoO0[100] = -1;
      ooO00oO0OoO0[191] = 1;
      ooO00oO0OoO0[378] = 5;
      ooO00oO0OoO0[24] = 25;
      ooO00oO0OoO0[213] = -1;
      ooO00oO0OoO0[173] = 14391;
      ooO00oO0OoO0[396] = 7;
      ooO00oO0OoO0[351] = 11;
      ooO00oO0OoO0[18] = -2080374785;
      ooO00oO0OoO0[148] = 25;
      ooO00oO0OoO0[164] = -125;
      ooO00oO0OoO0[172] = 1030792151;
      ooO00oO0OoO0[244] = -2136;
      ooO00oO0OoO0[309] = -87;
      ooO00oO0OoO0[362] = 3;
      ooO00oO0OoO0[50] = 1311640;
      ooO00oO0OoO0[122] = 131101;
      ooO00oO0OoO0[73] = -5063;
      ooO00oO0OoO0[86] = -1191041351;
      ooO00oO0OoO0[283] = 97;
      ooO00oO0OoO0[342] = 13;
      ooO00oO0OoO0[98] = -1;
      ooO00oO0OoO0[136] = 15;
      ooO00oO0OoO0[370] = 27262976;
      ooO00oO0OoO0[118] = -1;
      ooO00oO0OoO0[183] = -121;
      ooO00oO0OoO0[366] = 1;
      ooO00oO0OoO0[305] = -117;
      ooO00oO0OoO0[108] = 29;
      ooO00oO0OoO0[354] = -1084587701;
      ooO00oO0OoO0[59] = -1609618326;
      ooO00oO0OoO0[252] = 11;
      ooO00oO0OoO0[315] = 17;
      ooO00oO0OoO0[365] = 31;
      ooO00oO0OoO0[232] = 29;
      ooO00oO0OoO0[97] = -349184276;
      ooO00oO0OoO0[264] = -1;
      ooO00oO0OoO0[221] = 95;
      ooO00oO0OoO0[7] = -247;
      ooO00oO0OoO0[346] = 17;
      ooO00oO0OoO0[123] = 29;
      ooO00oO0OoO0[215] = 5;
      ooO00oO0OoO0[92] = -24;
      ooO00oO0OoO0[53] = -115;
      ooO00oO0OoO0[142] = 1;
      ooO00oO0OoO0[333] = -27;
      ooO00oO0OoO0[311] = -15;
      ooO00oO0OoO0[332] = 7;
      ooO00oO0OoO0[282] = -438261969;
      ooO00oO0OoO0[0] = -3014657;
      ooO00oO0OoO0[80] = 27;
      ooO00oO0OoO0[270] = 15;
      ooO00oO0OoO0[359] = -117;
      ooO00oO0OoO0[110] = -4;
      ooO00oO0OoO0[81] = 5;
      ooO00oO0OoO0[343] = 101941213;
      ooO00oO0OoO0[239] = 2112;
      ooO00oO0OoO0[391] = -7;
      ooO00oO0OoO0[44] = 29;
      ooO00oO0OoO0[101] = 123;
      ooO00oO0OoO0[77] = -123;
      ooO00oO0OoO0[330] = -1;
      ooO00oO0OoO0[340] = 31;
      ooO00oO0OoO0[27] = 11;
      ooO00oO0OoO0[331] = 85;
      ooO00oO0OoO0[13] = -1;
      ooO00oO0OoO0[277] = 91;
      ooO00oO0OoO0[167] = 27;
      ooO00oO0OoO0[66] = -93;
      ooO00oO0OoO0[104] = -93;
      ooO00oO0OoO0[204] = 69;
      ooO00oO0OoO0[316] = -27;
      ooO00oO0OoO0[229] = 7;
      ooO00oO0OoO0[207] = 14756;
      ooO00oO0OoO0[60] = 43;
      ooO00oO0OoO0[68] = 17;
      ooO00oO0OoO0[185] = 9;
      ooO00oO0OoO0[321] = -268435375;
      ooO00oO0OoO0[143] = -39;
      ooO00oO0OoO0[103] = 113;
      ooO00oO0OoO0[153] = 3;
      ooO00oO0OoO0[25] = 7;
      ooO00oO0OoO0[36] = -169;
      ooO00oO0OoO0[367] = -867670162;
      ooO00oO0OoO0[128] = -43;
      ooO00oO0OoO0[263] = 31;
      ooO00oO0OoO0[15] = 24;
      ooO00oO0OoO0[266] = 27;
      ooO00oO0OoO0[287] = 13824;
      ooO00oO0OoO0[334] = -96;
      ooO00oO0OoO0[344] = -35;
      ooO00oO0OoO0[96] = 31;
      ooO00oO0OoO0[314] = 15;
      ooO00oO0OoO0[4] = 21;
      ooO00oO0OoO0[234] = -1926714301;
      ooO00oO0OoO0[64] = -1;
      ooO00oO0OoO0[178] = 5;
      ooO00oO0OoO0[166] = 5;
      ooO00oO0OoO0[299] = 723362913;
      ooO00oO0OoO0[336] = 81;
      ooO00oO0OoO0[112] = 198;
      ooO00oO0OoO0[40] = 31;
      ooO00oO0OoO0[251] = -77825;
   }

   @Override
   public void initGui() {
      long[] var19 = new long[17];
      int var10000 = this.width / 2;
      long var20 = 2654469581395915470L;
      var19[4] = var20;
      var20 = var19[4] ^ ((long)var10000 << 32 ^ var19[4]) & -4294967296L;
      var19[4] = var20;
      var10000 = this.height / 2;
      var20 = 3335704576738338410L;
      var19[2] = var20;
      var20 = var19[2] ^ ((long)var10000 ^ var19[2]) & 4294967295L;
      var19[2] = var20;
      var20 = var19[4] ^ (180L ^ var19[4]) & 4294967295L;
      var19[4] = var20;
      var20 = 5274317112246530926L;
      var19[5] = var20;
      var20 = var19[5] ^ ((long)24 << 32 ^ var19[5]) & -4294967296L;
      var19[5] = var20;
      var20 = 7292966470258848608L;
      var19[16] = var20;
      var20 = var19[16] ^ ((long)6 ^ var19[16]) & 4294967295L;
      var19[16] = var20;
      var20 = var19[2] ^ ((long)((int)(var19[4] >>> 32) - (int)var19[4] / 2) << 32 ^ var19[2]) & -4294967296L;
      var19[2] = var20;
      var20 = var19[16]
         ^ ((long)((int)var19[2] - (int)(var19[5] >>> 32) / 2 - (int)var19[16] / 2 - (int)(var19[5] >>> 32) / 2) << 32 ^ var19[16]) & -4294967296L;
      var19[16] = var20;
      this.aFK = new adw(
         (double)((int)(var19[2] >>> 32)), (double)((int)(var19[16] >>> 32)), (double)((int)var19[4]), (double)((int)(var19[5] >>> 32)), aap::sc, ""
      );
      this.aFL = new adw(
         (double)((int)(var19[2] >>> 32)),
         (double)((int)(var19[16] >>> 32) + (int)(var19[5] >>> 32) + (int)var19[16]),
         (double)((int)var19[4]),
         (double)((int)(var19[5] >>> 32)),
         this::sb,
         "Login"
      );
      this.aFM = new agw(
         new Vector2d((double)((int)(var19[4] >>> 32)), (double)((int)(var19[16] >>> 32) + 9)),
         gc.ku.a(24, ge.kJ),
         Color.WHITE,
         agv.aMw,
         "Username",
         (float)((int)var19[4] * 5)
      );
      this.animation = new afq(afr.aJK, 600L);
      this.menuButtons = new adr[]{this.aFK, this.aFL};
      this.aFJ.V(255.0);
      this.aFJ.aX();
      this.aFN = false;
   }

   static {
      Object[] var24 = new Object[24];
      long[] var25 = new long[24];
      _OOOoo00o0();
      long var26 = -4581134600337176474L;
      var25[8] = var26;
      var26 = var25[8] ^ ((long)0 ^ var25[8]) & 4294967295L;
      var25[8] = var26;
      String var10000 = o0000000O000[0];
      if (o0000000O000[0] == null) {
         String var10001 = oO000O00OO00[0];
         if (oO000O00OO00[0] == null) {
            var24[23] = "듣똡뗧딍똃똹뗧뙍뒻롉롗롕떻똙딯땅몳뒹듯몝똻뗱떟땵묣뗁뗏똅똛떱뗧뙝뭛떹떿뫕뫃뭑뭏똅뫫땩땗땽뮓뭁떗똵몳뮹똯뗍똓몉멧뗕뫣뮡똏뮽뗫뗡뮧뮽뱃묡믿믽밳똡묟뭕뢃뫙뭗뮽묛롉묗몥롛뢹뭷밍렻믉뫯뫕뢃룑뮟뤭륛룑묇롥뤻륡뢷룭롛릉묯뮭릃롙륿뮕륻렱렟룅먃릑뮧뤝롛렡뮧뢥롛릹긿먅뤋뮩륟깅먃룱릏롍믣맑맿롵륛뤙긯뤝긳꺑뤟꺕뢛릙륿깝깣뤙꺇껍룫꺹긗귽륻맡긧꺭껋껹릿맥껫꾉꽟긽꾃긹껿꼽꽋꼩껷꼽꾻깑릿꽽맋껉꽗꼅꾃꽉깧꾕꾛갡껏꾝긣꼡꺟걕갫긩꽧껭꿃걩깇갥꺳깑걧깽꾓각깗껭곃곡꼷ꯍ곋겉걏걍것ꯁ걿겵껋겉굗곕꽋꾉ꯧ궕겛굙갯뇍걫괱걇겥겛굁놯걵괋곙갯곭뇃ꮱ뇷곍걃뇑눯뉭눛뇑뇟걽괳괡곯걭겫굩눗굝굛굁놗뉽늃늩뇯녽놣늡놷뉍댛굉눟닭곻뇩놷닭눓눡댗눭늳뉁댟늝녫댱눇늝꿓닙늏뇅놫눡꽿꾝놛꿉늿댥뉻닉늷뀅닫뉁덇댕뉻뀩댏끅끳꽑뉯꽕끳뉹뉏댥꾣꾹뀷꾅늫뀁뉗꼽낻꽡냧늵끻댱뀇넝뀛넁냗낽ꕣ꿉꿯꿽댣낡뀧뀝끫ꕹ꾏뀥뀓ꗑꕯ낝ꕓꕩꗗ뀝냓끱ꕟꕕ냛ꗉꕇ낕ꔳ꿙낟ꗍꙋꗑ냷끵끓ꗡꙷ냭ꖃꖩꔏꖥꙋꚑꔯꖅꙛꗹꚗꗍꛣꌡ낏ꚵꛃ꘩ꛗꛝꗃꍙꌏꔥꗓꗁꘟꕝꙋꖑꗟꖽꗫꙩꍿꌕꋣꍙꙏꙅꗋꏑꍟꚍꐓꐁ꘏ꏕꎫꑁꎟꚭꑋꐹꙇꚕꋓ\ua631ꍏꐝꑓꏱꙿꑅ꒫ꑁꋇꐭ꒫ꚑꋟꑝꑛꎩ꒟ꏅꍃꏑ꒟ꏅ꣓ꑑꋗꎵꍻꎙꏇꏵꢳꤑꥏꤽꎋꌹ꣧ꤽꎓꏁꐷꏍꥃꏱꤟꥅ꥓ꢡꦇꑵꢛꏹꨏꎕꤻ꣹ꧏꦭ\ua9dbꧩꤟꦽ꧃ꤑ\uaa4fꐍꑓꨡ꤇ꩥ꤃ꤩꚇꩍꤓꚉꦧꢝꤓ꧉ꥏ\ua87dꧣꚁ꥟ꜭ꧋꛱꤯꙽ꨓ꧙꛷ꧽ꧋꧑\ua6ffꞕꤳ꜁ꦇꝥꜛꚡꚗ꧵ꥻꞡꚇꜥꜣꝑꩇꝥꨛꚁꟿꚭ꜓ꝱꡏꙥꞓꞙꛟꚵꠃꚁꛏꞝꨓꠙꜧꙵꜛꚹꠟꜽꙣꚩꞧꝥꝓꞙꟷꟵ鲫ꟑ\ua7cf鲭ꜣ鱑ꜧ鴍ꞓꞩꜧ鴕ꠃꠁ鱟鲵ꠣꟁ鱧Ɥꠣ鰩鱯鰭鵳鰹鰯鵽\ua7db鵩鲿鷅鲻鱩鴯鶵鸓鴉鲷鳵鵛鶑鳿驅鳛騡鰗鴵驫鳱鱧鳵騫鳑骷鴭鶛鲡骷驍鵋鷩驟驝鵋鳁髟騝鬃髙鶿骍鴛鴡鵏騕魛鵁鷧驅鴣驁髷騥鵋魡魗驽鬓魑鷇騵鶋鶱驇魍騳髡鶗鮕骣骉髧ꁅ鬓鮩騷ꀅ鮃騩鬏魵騣ꀁ魿髽驋ꁉ鬷ꁽ骣驙鮷骝鬋髩ꁇ鬽龻ꁙ魯鿥ꀛ鿱骿鿭鬣ꀡ鿿鿕鬻鿩ꃿꃥꄫꄙꅗꁥꂛꀁꃇ龭"
               .toCharArray();
            var26 = 0L;
            var25[0] = var26;

            while ((int)var25[0] < ((char[])var24[23]).length) {
               ((char[])var24[23])[(int)var25[0]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                                (char)(
                                                         (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)((char)(((char[])var24[23])[(int)var25[0]] + (int)var25[0]) - '\udc8c')
                                                                              ^ '\uda27'
                                                                        )
                                                                        - (int)var25[0]
                                                                  )
                                                                  - (int)var25[0]
                                                            )
                                                            + (int)var25[0]
                                                      )
                                                      >>> 1
                                                   | (char)(
                                                         (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)((char)(((char[])var24[23])[(int)var25[0]] + (int)var25[0]) - '\udc8c')
                                                                              ^ '\uda27'
                                                                        )
                                                                        - (int)var25[0]
                                                                  )
                                                                  - (int)var25[0]
                                                            )
                                                            + (int)var25[0]
                                                      )
                                                      << 15
                                             )
                                             >>> 2
                                          | (char)(
                                                (char)(
                                                         (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)((char)(((char[])var24[23])[(int)var25[0]] + (int)var25[0]) - '\udc8c')
                                                                              ^ '\uda27'
                                                                        )
                                                                        - (int)var25[0]
                                                                  )
                                                                  - (int)var25[0]
                                                            )
                                                            + (int)var25[0]
                                                      )
                                                      >>> 1
                                                   | (char)(
                                                         (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)((char)(((char[])var24[23])[(int)var25[0]] + (int)var25[0]) - '\udc8c')
                                                                              ^ '\uda27'
                                                                        )
                                                                        - (int)var25[0]
                                                                  )
                                                                  - (int)var25[0]
                                                            )
                                                            + (int)var25[0]
                                                      )
                                                      << 15
                                             )
                                             << 14
                                    )
                                    - (int)var25[0]
                              )
                              + (int)var25[0]
                        )
                        - (int)var25[0]
                  )
               );
               var26 = (long)((int)var25[0] + 1);
               var25[0] = var26;
            }

            var10001 = oO000O00OO00[0] = new String((char[])var24[23]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var24[11] = var10000.toCharArray();
      var26 = -373612607838710188L;
      var25[21] = var26;
      var26 = var25[21] ^ ((long)535 ^ var25[21]) & 4294967295L;
      var25[21] = var26;
      var26 = var25[8] ^ (0L ^ var25[8]) & -4294967296L;
      var25[8] = var26;

      while ((int)(var25[8] >>> 32) < (int)var25[21]) {
         char[] var45 = (char[])var24[11];
         int var48 = (int)(var25[8] >>> 32);
         var26 = var25[8] + 4294967296L;
         var25[8] = var26;
         char var46 = var45[var48];
         var26 = -1082005030662386448L;
         var25[1] = var26;
         var26 = var25[1] ^ ((long)var46 << 32 ^ var25[1]) & -4294967296L;
         var25[1] = var26;
         char[] var47 = (char[])var24[11];
         var48 = (int)(var25[8] >>> 32);
         var26 = var25[8] + 4294967296L;
         var25[8] = var26;
         var26 = var25[21] ^ ((long)var47[var48] << 32 ^ var25[21]) & -4294967296L;
         var25[21] = var26;
         var26 = var25[1] ^ ((long)((int)(var25[1] >>> 32) << 16 | (int)(var25[21] >>> 32)) ^ var25[1]) & 4294967295L;
         var25[1] = var26;
         var24[6] = new char[(int)var25[1]];
         var26 = -3176971340586471157L;
         var25[10] = var26;
         var26 = var25[10] ^ ((long)0 << 32 ^ var25[10]) & -4294967296L;
         var25[10] = var26;

         while ((int)(var25[10] >>> 32) < (int)var25[1]) {
            ((char[])var24[6])[(int)(var25[10] >>> 32)] = ((char[])var24[11])[(int)(var25[8] >>> 32) + (int)(var25[10] >>> 32)];
            var26 = var25[10] + 4294967296L;
            var25[10] = var26;
         }

         var48 = (int)var25[8];
         var26 = var25[8] ^ (var25[8] ^ var25[8] + 1L) & 4294967295L;
         var25[8] = var26;
         o0o000o0O0o0[var48] = new String((char[])var24[6]);
         var26 = var25[8] ^ ((long)((int)(var25[8] >>> 32) + (int)var25[1]) << 32 ^ var25[8]) & -4294967296L;
         var25[8] = var26;
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var30 = new Object[28];
      long[] var31 = new long[28];
      Object[] var10000 = oOo00Oo0OOo0;
      if (oOo00Oo0OOo0 == null) {
         var10000 = oOo00Oo0OOo0 = new Object[1];
         var30[3] = new byte[16];
         ((byte[])var30[3])[6] = -99;
         ((byte[])var30[3])[1] = 121;
         ((byte[])var30[3])[9] = 110;
         ((byte[])var30[3])[7] = -120;
         ((byte[])var30[3])[0] = -61;
         ((byte[])var30[3])[14] = -73;
         ((byte[])var30[3])[13] = 85;
         ((byte[])var30[3])[10] = -43;
         ((byte[])var30[3])[2] = -121;
         ((byte[])var30[3])[3] = -84;
         ((byte[])var30[3])[11] = 81;
         ((byte[])var30[3])[4] = 107;
         ((byte[])var30[3])[15] = 44;
         ((byte[])var30[3])[8] = 20;
         ((byte[])var30[3])[12] = -102;
         ((byte[])var30[3])[5] = 38;
         var10000[0] = (byte[])var30[3];
      }

      var30[11] = (byte[])var10000[0];
      if (oo000o00Oo00 == null) {
         var30[4] = new byte[32];
         ((byte[])var30[4])[14] = 2;
         ((byte[])var30[4])[18] = 82;
         ((byte[])var30[4])[29] = -20;
         ((byte[])var30[4])[23] = 91;
         ((byte[])var30[4])[5] = 106;
         ((byte[])var30[4])[24] = 44;
         ((byte[])var30[4])[7] = 40;
         ((byte[])var30[4])[12] = 72;
         ((byte[])var30[4])[10] = -9;
         ((byte[])var30[4])[25] = -48;
         ((byte[])var30[4])[6] = -102;
         ((byte[])var30[4])[17] = 115;
         ((byte[])var30[4])[3] = 115;
         ((byte[])var30[4])[27] = -88;
         ((byte[])var30[4])[13] = -113;
         ((byte[])var30[4])[1] = -70;
         ((byte[])var30[4])[28] = 69;
         ((byte[])var30[4])[11] = 40;
         ((byte[])var30[4])[20] = -55;
         ((byte[])var30[4])[26] = 73;
         ((byte[])var30[4])[19] = 4;
         ((byte[])var30[4])[4] = 66;
         ((byte[])var30[4])[16] = -81;
         ((byte[])var30[4])[21] = -63;
         ((byte[])var30[4])[2] = -82;
         ((byte[])var30[4])[31] = 12;
         ((byte[])var30[4])[30] = 41;
         ((byte[])var30[4])[15] = 45;
         ((byte[])var30[4])[9] = 100;
         ((byte[])var30[4])[8] = -11;
         ((byte[])var30[4])[0] = 100;
         ((byte[])var30[4])[22] = 42;
         var30[21] = new byte[((byte[])var30[11]).length + ((byte[])var30[4]).length];
         System.arraycopy((byte[])var30[11], 0, (byte[])var30[21], 0, ((byte[])var30[11]).length);
         System.arraycopy((byte[])var30[4], 0, (byte[])var30[21], ((byte[])var30[11]).length, ((byte[])var30[4]).length);
         String var39 = oO000O00OO00[1];
         if (oO000O00OO00[1] == null) {
            var30[20] = "잂홣훴훅횞핟잰중짊줋휌쥝좖졷인휉좂펃".toCharArray();
            long var32 = 0L;
            var31[18] = var32;

            while ((int)var31[18] < ((char[])var30[20]).length) {
               ((char[])var30[20])[(int)var31[18]] = (char)(
                  (char)(
                     ~(
                        (char)(
                           (char)(
                                 -(
                                    (char)(
                                       ~(
                                          (char)(
                                             (char)(
                                                   (char)(
                                                         (char)(
                                                               (char)(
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
                                                                                                                        -(
                                                                                                                           (char)(
                                                                                                                              -((char[])var30[20])[(int)var31[18]]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     + 15868
                                                                                                               )
                                                                                                               - 13658
                                                                                                         )
                                                                                                         ^ (int)var31[18]
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             << '\f'
                                                                                          | (char)(
                                                                                                ~(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        -(
                                                                                                                           (char)(
                                                                                                                              -((char[])var30[20])[(int)var31[18]]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     + 15868
                                                                                                               )
                                                                                                               - 13658
                                                                                                         )
                                                                                                         ^ (int)var31[18]
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             >>> 4
                                                                                    )
                                                                                    ^ '\uf07d'
                                                                              )
                                                                           )
                                                                        )
                                                                        - 'Ꞟ'
                                                                  )
                                                                  + 1657
                                                            )
                                                            + '\uf625'
                                                      )
                                                      ^ (int)var31[18]
                                                )
                                                - 4817
                                          )
                                       )
                                    )
                                 )
                              )
                              ^ (int)var31[18]
                        )
                     )
                  )
               );
               var32 = (long)((int)var31[18] + 1);
               var31[18] = var32;
            }

            var39 = oO000O00OO00[1] = new String((char[])var30[20]);
         }

         var30[16] = SecretKeyFactory.getInstance(var39);
         var30[10] = new byte[16];
         ((byte[])var30[10])[8] = -99;
         ((byte[])var30[10])[11] = 30;
         ((byte[])var30[10])[14] = -96;
         ((byte[])var30[10])[12] = 118;
         ((byte[])var30[10])[6] = 41;
         ((byte[])var30[10])[9] = 26;
         ((byte[])var30[10])[10] = -122;
         ((byte[])var30[10])[4] = -112;
         ((byte[])var30[10])[7] = -50;
         ((byte[])var30[10])[1] = -74;
         ((byte[])var30[10])[15] = 99;
         ((byte[])var30[10])[5] = 61;
         ((byte[])var30[10])[13] = -50;
         ((byte[])var30[10])[0] = -122;
         ((byte[])var30[10])[3] = 110;
         ((byte[])var30[10])[2] = 123;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var30[21], StandardCharsets.UTF_8).toCharArray(), (byte[])var30[10], 18, 256);
         var30[9] = ((SecretKeyFactory)var30[16]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var30[9];
         String var10003 = oO000O00OO00[2];
         if (oO000O00OO00[2] == null) {
            var30[20] = "냣냡ㄍ".toCharArray();
            long var35 = 0L;
            var31[18] = var35;

            while ((int)var31[18] < ((char[])var30[20]).length) {
               ((char[])var30[20])[(int)var31[18]] = (char)(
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
                                                                        (char)(
                                                                              (char)(
                                                                                    ~(
                                                                                       (char)(
                                                                                          (char)(((char[])var30[20])[(int)var31[18]] + (int)var31[18]) + 24838
                                                                                       )
                                                                                    )
                                                                                 )
                                                                                 ^ (int)var31[18]
                                                                           )
                                                                           + (int)var31[18]
                                                                     )
                                                                  )
                                                               )
                                                               + (int)var31[18]
                                                         )
                                                         - 12160
                                                   )
                                                   - (int)var31[18]
                                             )
                                             << 2
                                          | (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  ~(
                                                                     (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    ~(
                                                                                       (char)(
                                                                                          (char)(((char[])var30[20])[(int)var31[18]] + (int)var31[18]) + 24838
                                                                                       )
                                                                                    )
                                                                                 )
                                                                                 ^ (int)var31[18]
                                                                           )
                                                                           + (int)var31[18]
                                                                     )
                                                                  )
                                                               )
                                                               + (int)var31[18]
                                                         )
                                                         - 12160
                                                   )
                                                   - (int)var31[18]
                                             )
                                             >>> 14
                                    )
                                    ^ 25509
                              )
                              - '\ueecf'
                        )
                        ^ 'ﭲ'
                  )
               );
               var35 = (long)((int)var31[18] + 1);
               var31[18] = var35;
            }

            var10003 = oO000O00OO00[2] = new String((char[])var30[20]);
         }

         SecretKeySpec var40 = new SecretKeySpec(var10002, var10003);
         oo000o00Oo00 = var40;
      }

      var30[19] = Base64.getDecoder().decode(var1);
      var30[25] = Arrays.copyOfRange((byte[])var30[19], 0, 16);
      var30[7] = Arrays.copyOfRange((byte[])var30[19], 16, ((byte[])var30[19]).length);
      String var41 = oO000O00OO00[3];
      if (oO000O00OO00[3] == null) {
         var30[20] = "비\ude43㹄幀繀縿빁\ude3c帾鸽㸻\ude3c븶㸹﹊繊\ude4a幉幇幇".toCharArray();
         long var37 = 0L;
         var31[18] = var37;

         while ((int)var31[18] < ((char[])var30[20]).length) {
            ((char[])var30[20])[(int)var31[18]] = (char)(
               (char)(
                  -(
                     (char)(
                        -(
                           (char)(
                              (char)(
                                    (char)(
                                          -(
                                             (char)(
                                                (char)(
                                                         (char)(
                                                               ~(
                                                                  (char)(
                                                                     (char)(
                                                                           -(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            ((char[])var30[20])[(int)var31[18]]
                                                                                                               + (int)var31[18]
                                                                                                         )
                                                                                                         ^ '膩'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             << 2
                                                                                          | (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            ((char[])var30[20])[(int)var31[18]]
                                                                                                               + (int)var31[18]
                                                                                                         )
                                                                                                         ^ '膩'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             >>> 14
                                                                                    )
                                                                                    - 'ꢢ'
                                                                              )
                                                                           )
                                                                        )
                                                                        - '\udc4e'
                                                                  )
                                                               )
                                                            )
                                                            - '뎞'
                                                      )
                                                      >>> 15
                                                   | (char)(
                                                         (char)(
                                                               ~(
                                                                  (char)(
                                                                     (char)(
                                                                           -(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            ((char[])var30[20])[(int)var31[18]]
                                                                                                               + (int)var31[18]
                                                                                                         )
                                                                                                         ^ '膩'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             << 2
                                                                                          | (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            ((char[])var30[20])[(int)var31[18]]
                                                                                                               + (int)var31[18]
                                                                                                         )
                                                                                                         ^ '膩'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             >>> 14
                                                                                    )
                                                                                    - 'ꢢ'
                                                                              )
                                                                           )
                                                                        )
                                                                        - '\udc4e'
                                                                  )
                                                               )
                                                            )
                                                            - '뎞'
                                                      )
                                                      << 1
                                             )
                                          )
                                       )
                                       ^ (int)var31[18]
                                 )
                                 - '＆'
                           )
                        )
                     )
                  )
               )
            );
            var37 = (long)((int)var31[18] + 1);
            var31[18] = var37;
         }

         var41 = oO000O00OO00[3] = new String((char[])var30[20]);
      }

      var30[17] = Cipher.getInstance(var41);
      ((Cipher)var30[17]).init(2, (SecretKey)oo000o00Oo00, new IvParameterSpec((byte[])var30[25]));
      var30[15] = ((Cipher)var30[17]).doFinal((byte[])var30[7]);
      return o0000000O000[var0] = new String((byte[])var30[15], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public static void b(ScaledResolution var0) {
      RenderUtil.d(0.0, 0.0, (double)var0.getScaledWidth(), (double)var0.getScaledHeight(), Color.BLACK);
   }

   public void a(ScaledResolution var1) {
      Object[] var14 = new Object[12];
      long[] var15 = new long[12];
      this.aFM.qu();
      long var16 = Double.doubleToRawLongBits(this.aFK.getY() - (double)this.aFI.tZ());
      var15[7] = var16;
      this.animation.S(Double.longBitsToDouble(var15[7]));
      var16 = Double.doubleToRawLongBits(this.animation.tp());
      var15[6] = var16;
      var14[9] = ajd.d(Color.WHITE, (int)(Double.longBitsToDouble(var15[6]) / Double.longBitsToDouble(var15[7]) * 200.0));
      this.aFI.c("Welcome", (double)((float)this.width / 2.0F), Double.longBitsToDouble(var15[6]) - 10.0, ((Color)var14[9]).getRGB());
      if (this.bN.T(3000L)) {
         if (this.aFN) {
            try {
               var14[5] = akj.wX();
               StringSelection var8 = new StringSelection((String)var14[5]);
               var14[8] = Toolkit.getDefaultToolkit().getSystemClipboard();
               ((Clipboard)var14[8]).setContents(var8, new StringSelection("Rise"));
            } catch (Exception var18) {
               var14[5] = var18;
               ((Exception)var14[5]).printStackTrace();
            }

            String var10001 = _obf_2;
            if (_obf_2 == null) {
               var10001 = _obf_2 = "Login is taking longer than expecte" + (String)o0o000o0O0o0[19];
            }

            this.aX(var10001);
         }

         this.aFN = false;
      } else if (this.jc != null) {
         gc.ku.a(18, ge.kG).c(this.jc, (double)((float)this.width / 2.0F), Double.longBitsToDouble(var15[6]) + 26.0, Color.RED.getRGB());
      }

      agm var10000 = gc.ku.a(18, ge.kI);
      String var21 = O0OoOO0OOOOO;
      if (O0OoOO0OOOOO == null) {
         var21 = O0OoOO0OOOOO = "Made with <3 by Alan and The_B" + "i11iona1re";
      }

      var10000.d(var21, (double)(var1.getScaledWidth() - 5), (double)(var1.getScaledHeight() - 20), ajd.d(aFg, 100).getRGB());
      var10000 = gc.ku.a(-37 + 49, ge.kI);
      var21 = ooo00oo0Ooo0;
      if (ooo00oo0Ooo0 == null) {
         var21 = ooo00oo0Ooo0 = "© Rise Client 2026. All Righ" + "ts Reserved";
      }

      var10000.d(var21, (double)(var1.getScaledWidth() - 5), (double)(var1.getScaledHeight() - 10), ajd.d(aFg, 100).getRGB());
      this.aFJ.S(0.0);
      RenderUtil.d(
         0.0, 0.0, (double)aHu.bjX, (double)aHu.bjY, new Color((((1001 | 2048) ^ 105) >>> 7 | ((1001 | 2048) ^ 105) << 25) ^ 23, 0, 0, (int)this.aFJ.tp())
      );
   }

   public static void sc() {
   }

   public void aX(String var1) {
      this.jc = var1;
      this.bN.aX();
      this.aFN = false;
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.aFM.b(var1, var2);
      if (var2 == (~81 ^ -95)) {
         this.aFM.J(!this.aFM.ux());
      } else if (var2 == 28 && !this.aFM.getText().isEmpty()) {
         this.aFL.rX();
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
