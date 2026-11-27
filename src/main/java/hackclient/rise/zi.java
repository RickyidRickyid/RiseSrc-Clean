package hackclient.rise;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class zi extends zg implements zh {
   public static String o0Oo000O0oO;
   public static String[] O0OoOO0OOOOO = new String[4];
   public static Object[] _obf_56 = new Object[6];
   public static Object oO00O0OO0ooO;
   public volatile boolean ayM;
   public static Object[] Oo0o00000O00;
   public static String[] _obf_57 = new String[1];
   private static int o0o000o0O0o0;
   private static boolean oOo00Oo0OOo0;

   @Override
   public void ar(String var1) {
      Object[] var4 = new Object[2];
      if (var1 != null && !this.ayM) {
         var4[1] = var1.trim().toLowerCase(Locale.ENGLISH);
         if (((String)var4[1]).startsWith("/") || ((String)var4[1]).startsWith(".")) {
            if (((String)var4[1]).contains("debug") || ((String)var4[1]).contains("packet")) {
               this.ayM = true;
            }
         }
      }
   }

   static {
      Object[] var22 = new Object[22];
      long[] var23 = new long[22];
      long var24 = -227188047718514940L;
      var23[15] = var24;
      var24 = var23[15] ^ ((long)0 << 32 ^ var23[15]) & -4294967296L;
      var23[15] = var24;
      String var10000 = _obf_57[0];
      if (_obf_57[0] == null) {
         String var10001 = O0OoOO0OOOOO[0];
         if (O0OoOO0OOOOO[0] == null) {
            var22[5] = "\ue419\ue41b\ue415掏撯\ue402\ue4b2撹擏\ue41c擐擕\ue52b撼搡搤攱搩擕搔\ue4c6攷攲收\ue53a搛改\ue41d擥\ue434擏擎\ue4d1\ue4e8\ue4db擡\ue4ec\ue4d7擭擮摂\ue4e3\ue549搿\ue4f2擦擶\ue4df\ue44a擴擶\ue4fb攆敐擨攄擤\ue4e6\ue521\ue558擳擫攆\ue528攍攊\ue4ef擼擲敢\ue513\ue52c敥敫\ue567\ue4a1\ue48d\ue532攄\ue535攃攢\ue571\ue520攡撒\ue504攐"
               .toCharArray();
            var24 = 0L;
            var23[0] = var24;

            while ((int)var23[0] < ((char[])var22[5]).length) {
               ((char[])var22[5])[(int)var23[0]] = (char)(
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
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          >>> 7
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          << '\t'
                                                                                 )
                                                                                 << 11
                                                                              | (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          >>> 7
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          << '\t'
                                                                                 )
                                                                                 >>> 5
                                                                        )
                                                                        ^ 10686
                                                                  )
                                                                  >>> 2
                                                               | (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          >>> 7
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          << '\t'
                                                                                 )
                                                                                 << 11
                                                                              | (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          >>> 7
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          << '\t'
                                                                                 )
                                                                                 >>> 5
                                                                        )
                                                                        ^ 10686
                                                                  )
                                                                  << 14
                                                         )
                                                         + 10047
                                                   )
                                                )
                                             )
                                             ^ '苋'
                                       )
                                       + '삀'
                                 )
                                 << 15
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
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          >>> 7
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          << '\t'
                                                                                 )
                                                                                 << 11
                                                                              | (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          >>> 7
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          << '\t'
                                                                                 )
                                                                                 >>> 5
                                                                        )
                                                                        ^ 10686
                                                                  )
                                                                  >>> 2
                                                               | (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          >>> 7
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          << '\t'
                                                                                 )
                                                                                 << 11
                                                                              | (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          >>> 7
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                           ((char[])var22[5])[(int)var23[0]]
                                                                                                                              - 12842
                                                                                                                        )
                                                                                                                        - '뿁'
                                                                                                                  )
                                                                                                                  - (int)var23[0]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      ^ '舴'
                                                                                                )
                                                                                                - 26617
                                                                                          )
                                                                                          << '\t'
                                                                                 )
                                                                                 >>> 5
                                                                        )
                                                                        ^ 10686
                                                                  )
                                                                  << 14
                                                         )
                                                         + 10047
                                                   )
                                                )
                                             )
                                             ^ '苋'
                                       )
                                       + '삀'
                                 )
                                 >>> 1
                        )
                        - (int)var23[0]
                  )
               );
               var24 = (long)((int)var23[0] + 1);
               var23[0] = var24;
            }

            var10001 = O0OoOO0OOOOO[0] = new String((char[])var22[5]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var22[8] = var10000.toCharArray();
      var24 = 1422576608459483612L;
      var23[20] = var24;
      var24 = var23[20] ^ ((long)45 ^ var23[20]) & 4294967295L;
      var23[20] = var24;
      var24 = 520568775630597715L;
      var23[11] = var24;
      var24 = var23[11] ^ ((long)0 ^ var23[11]) & 4294967295L;
      var23[11] = var24;

      while ((int)var23[11] < (int)var23[20]) {
         char[] var43 = (char[])var22[8];
         int var46 = (int)var23[11];
         var24 = var23[11] ^ (var23[11] ^ var23[11] + 1L) & 4294967295L;
         var23[11] = var24;
         char var44 = var43[var46];
         var24 = 4880260314053815763L;
         var23[4] = var24;
         var24 = var23[4] ^ ((long)var44 ^ var23[4]) & 4294967295L;
         var23[4] = var24;
         char[] var45 = (char[])var22[8];
         var46 = (int)var23[11];
         var24 = var23[11] ^ (var23[11] ^ var23[11] + 1L) & 4294967295L;
         var23[11] = var24;
         var24 = var23[4] ^ ((long)var45[var46] << 32 ^ var23[4]) & -4294967296L;
         var23[4] = var24;
         var24 = var23[20] ^ ((long)((int)var23[4] << 16 | (int)(var23[4] >>> 32)) << 32 ^ var23[20]) & -4294967296L;
         var23[20] = var24;
         var22[10] = new char[(int)(var23[20] >>> 32)];
         var24 = var23[11] ^ (0L ^ var23[11]) & -4294967296L;
         var23[11] = var24;

         while ((int)(var23[11] >>> 32) < (int)(var23[20] >>> (1911321629 * 75 ^ 31) * -117)) {
            ((char[])var22[10])[(int)(var23[11] >>> 32)] = ((char[])var22[8])[(int)var23[11] + (int)(var23[11] >>> 32)];
            var24 = var23[11] + 4294967296L;
            var23[11] = var24;
         }

         var46 = (int)(var23[15] >>> 32);
         var24 = var23[15] + 4294967296L;
         var23[15] = var24;
         _obf_56[var46] = new String((char[])var22[10]);
         var24 = var23[11] ^ ((long)((int)var23[11] + (int)(var23[20] >>> 32)) ^ var23[11]) & 4294967295L;
         var23[11] = var24;
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var28 = new Object[26];
      long[] var29 = new long[26];
      Object[] var10000 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10000 = Oo0o00000O00 = new Object[1];
         var28[22] = new byte[16];
         ((byte[])var28[22])[8] = 27;
         ((byte[])var28[22])[7] = 37;
         ((byte[])var28[22])[13] = 36;
         ((byte[])var28[22])[0] = -83;
         ((byte[])var28[22])[10] = 125;
         ((byte[])var28[22])[2] = 31;
         ((byte[])var28[22])[5] = 122;
         ((byte[])var28[22])[1] = 21;
         ((byte[])var28[22])[15] = 57;
         ((byte[])var28[22])[11] = -44;
         ((byte[])var28[22])[12] = 71;
         ((byte[])var28[22])[3] = 97;
         ((byte[])var28[22])[4] = -16;
         ((byte[])var28[22])[9] = -49;
         ((byte[])var28[22])[6] = 92;
         ((byte[])var28[22])[14] = -47;
         var10000[0] = (byte[])var28[22];
      }

      var28[21] = (byte[])var10000[0];
      if (oO00O0OO0ooO == null) {
         var28[4] = new byte[32];
         ((byte[])var28[4])[6] = 100;
         ((byte[])var28[4])[24] = -103;
         ((byte[])var28[4])[21] = 43;
         ((byte[])var28[4])[12] = 27;
         ((byte[])var28[4])[20] = 99;
         ((byte[])var28[4])[26] = -38;
         ((byte[])var28[4])[10] = -82;
         ((byte[])var28[4])[16] = 93;
         ((byte[])var28[4])[27] = -23;
         ((byte[])var28[4])[5] = -39;
         ((byte[])var28[4])[23] = 42;
         ((byte[])var28[4])[25] = 103;
         ((byte[])var28[4])[31] = 106;
         ((byte[])var28[4])[28] = -30;
         ((byte[])var28[4])[3] = 67;
         ((byte[])var28[4])[4] = -44;
         ((byte[])var28[4])[2] = -101;
         ((byte[])var28[4])[7] = 95;
         ((byte[])var28[4])[22] = -42;
         ((byte[])var28[4])[14] = 17;
         ((byte[])var28[4])[19] = 121;
         ((byte[])var28[4])[1] = -71;
         ((byte[])var28[4])[11] = 60;
         ((byte[])var28[4])[0] = -112;
         ((byte[])var28[4])[8] = 117;
         ((byte[])var28[4])[9] = 70;
         ((byte[])var28[4])[17] = 81;
         ((byte[])var28[4])[29] = 76;
         ((byte[])var28[4])[18] = -106;
         ((byte[])var28[4])[30] = -12;
         ((byte[])var28[4])[13] = 19;
         ((byte[])var28[4])[15] = -4;
         var28[16] = new byte[((byte[])var28[21]).length + ((byte[])var28[4]).length];
         System.arraycopy((byte[])var28[21], 0, (byte[])var28[16], 0, ((byte[])var28[21]).length);
         System.arraycopy((byte[])var28[4], 0, (byte[])var28[16], ((byte[])var28[21]).length, ((byte[])var28[4]).length);
         String var37 = O0OoOO0OOOOO[1];
         if (O0OoOO0OOOOO[1] == null) {
            var28[8] = "閪鲪頪鮪骊ꒊ鈊褊莪親馪蜪賊诊鏊饊鲪꒪".toCharArray();
            long var30 = 0L;
            var29[0] = var30;

            while ((int)var29[0] < ((char[])var28[8]).length) {
               ((char[])var28[8])[(int)var29[0]] = (char)(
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
                                                                           (char)(~((char[])var28[8])[(int)var29[0]]) >>> 2
                                                                              | (char)(~((char[])var28[8])[(int)var29[0]]) << 14
                                                                        )
                                                                        + '辿'
                                                                  )
                                                                  ^ (int)var29[0]
                                                            )
                                                         )
                                                      )
                                                      + (int)var29[0]
                                                )
                                                + '\ue054'
                                          )
                                          >>> 7
                                       | (char)(
                                             (char)(
                                                   (char)(
                                                         ~(
                                                            (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(~((char[])var28[8])[(int)var29[0]]) >>> 2
                                                                              | (char)(~((char[])var28[8])[(int)var29[0]]) << 14
                                                                        )
                                                                        + '辿'
                                                                  )
                                                                  ^ (int)var29[0]
                                                            )
                                                         )
                                                      )
                                                      + (int)var29[0]
                                                )
                                                + '\ue054'
                                          )
                                          << '\t'
                                 )
                                 >>> 14
                              | (char)(
                                    (char)(
                                             (char)(
                                                   (char)(
                                                         ~(
                                                            (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(~((char[])var28[8])[(int)var29[0]]) >>> 2
                                                                              | (char)(~((char[])var28[8])[(int)var29[0]]) << 14
                                                                        )
                                                                        + '辿'
                                                                  )
                                                                  ^ (int)var29[0]
                                                            )
                                                         )
                                                      )
                                                      + (int)var29[0]
                                                )
                                                + '\ue054'
                                          )
                                          >>> 7
                                       | (char)(
                                             (char)(
                                                   (char)(
                                                         ~(
                                                            (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(~((char[])var28[8])[(int)var29[0]]) >>> 2
                                                                              | (char)(~((char[])var28[8])[(int)var29[0]]) << 14
                                                                        )
                                                                        + '辿'
                                                                  )
                                                                  ^ (int)var29[0]
                                                            )
                                                         )
                                                      )
                                                      + (int)var29[0]
                                                )
                                                + '\ue054'
                                          )
                                          << '\t'
                                 )
                                 << 2
                        )
                     )
                  )
               );
               var30 = (long)((int)var29[0] + 1);
               var29[0] = var30;
            }

            var37 = O0OoOO0OOOOO[1] = new String((char[])var28[8]);
         }

         var28[1] = SecretKeyFactory.getInstance(var37);
         var28[17] = new byte[16];
         ((byte[])var28[17])[1] = 37;
         ((byte[])var28[17])[10] = 117;
         ((byte[])var28[17])[4] = -12;
         ((byte[])var28[17])[11] = -94;
         ((byte[])var28[17])[14] = 91;
         ((byte[])var28[17])[13] = -62;
         ((byte[])var28[17])[0] = -114;
         ((byte[])var28[17])[2] = 74;
         ((byte[])var28[17])[12] = -10;
         ((byte[])var28[17])[3] = 108;
         ((byte[])var28[17])[6] = 59;
         ((byte[])var28[17])[9] = 62;
         ((byte[])var28[17])[15] = -124;
         ((byte[])var28[17])[7] = 8;
         ((byte[])var28[17])[8] = 79;
         ((byte[])var28[17])[5] = 116;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var28[16], StandardCharsets.UTF_8).toCharArray(), (byte[])var28[17], 23, 256);
         var28[20] = ((SecretKeyFactory)var28[1]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var28[20];
         String var10003 = O0OoOO0OOOOO[2];
         if (O0OoOO0OOOOO[2] == null) {
            var28[8] = "\ueb3cļ଼".toCharArray();
            long var33 = 0L;
            var29[0] = var33;

            while ((int)var29[0] < ((char[])var28[8]).length) {
               ((char[])var28[8])[(int)var29[0]] = (char)(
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
                                                                     (char)(((char[])var28[8])[(int)var29[0]] + 7166) << 1
                                                                        | (char)(((char[])var28[8])[(int)var29[0]] + 7166) >>> 15
                                                                  )
                                                               )
                                                            )
                                                            >>> '\n'
                                                         | (char)(
                                                               ~(
                                                                  (char)(
                                                                     (char)(((char[])var28[8])[(int)var29[0]] + 7166) << 1
                                                                        | (char)(((char[])var28[8])[(int)var29[0]] + 7166) >>> 15
                                                                  )
                                                               )
                                                            )
                                                            << 6
                                                   )
                                                )
                                                ^ (int)var29[0]
                                          )
                                          ^ 28217
                                    )
                                    - (int)var29[0]
                              )
                              + (int)var29[0]
                        )
                        + '\uf37c'
                  )
               );
               var33 = (long)((int)var29[0] + 1);
               var29[0] = var33;
            }

            var10003 = O0OoOO0OOOOO[2] = new String((char[])var28[8]);
         }

         SecretKeySpec var38 = new SecretKeySpec(var10002, var10003);
         oO00O0OO0ooO = var38;
      }

      var28[25] = Base64.getDecoder().decode(var1);
      var28[12] = Arrays.copyOfRange((byte[])var28[25], 0, 16);
      var28[13] = Arrays.copyOfRange((byte[])var28[25], 16, ((byte[])var28[25]).length);
      String var39 = O0OoOO0OOOOO[3];
      if (O0OoOO0OOOOO[3] == null) {
         var28[8] = "\ue33d\uddbd\udb35\ue1b5퐵퐵\udd3d\ue7bd쾽\ue2bd휵쾵\udf35줵젽옽얽㾽㦵억".toCharArray();
         long var35 = 0L;
         var29[0] = var35;

         while ((int)var29[0] < ((char[])var28[8]).length) {
            ((char[])var28[8])[(int)var29[0]] = (char)(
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
                                                                                    (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(((char[])var28[8])[(int)var29[0]] - (int)var29[0])
                                                                                                         ^ '뵤'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 21188
                                                                                       )
                                                                                       - (int)var29[0]
                                                                                 )
                                                                                 ^ '蓏'
                                                                           )
                                                                           >>> 2
                                                                        | (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(((char[])var28[8])[(int)var29[0]] - (int)var29[0])
                                                                                                         ^ '뵤'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 21188
                                                                                       )
                                                                                       - (int)var29[0]
                                                                                 )
                                                                                 ^ '蓏'
                                                                           )
                                                                           << 14
                                                                  )
                                                                  - 7067
                                                            )
                                                            << 11
                                                         | (char)(
                                                               (char)(
                                                                     (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(((char[])var28[8])[(int)var29[0]] - (int)var29[0])
                                                                                                         ^ '뵤'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 21188
                                                                                       )
                                                                                       - (int)var29[0]
                                                                                 )
                                                                                 ^ '蓏'
                                                                           )
                                                                           >>> 2
                                                                        | (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(((char[])var28[8])[(int)var29[0]] - (int)var29[0])
                                                                                                         ^ '뵤'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 21188
                                                                                       )
                                                                                       - (int)var29[0]
                                                                                 )
                                                                                 ^ '蓏'
                                                                           )
                                                                           << 14
                                                                  )
                                                                  - 7067
                                                            )
                                                            >>> 5
                                                   )
                                                   + 20452
                                             )
                                             + (int)var29[0]
                                       )
                                       - '택'
                                 )
                                 - (int)var29[0]
                           )
                        )
                     )
                     ^ (int)var29[0]
               )
            );
            var35 = (long)((int)var29[0] + 1);
            var29[0] = var35;
         }

         var39 = O0OoOO0OOOOO[3] = new String((char[])var28[8]);
      }

      var28[19] = Cipher.getInstance(var39);
      ((Cipher)var28[19]).init(2, (SecretKey)oO00O0OO0ooO, new IvParameterSpec((byte[])var28[12]));
      var28[18] = ((Cipher)var28[19]).doFinal((byte[])var28[13]);
      return _obf_57[var0] = new String((byte[])var28[18], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @Override
   public String getReason() {
      String var10000 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10000 = o0Oo000O0oO = "debugorpac" + "ketcommand";
      }

      return var10000;
   }

   @Override
   public boolean or() {
      return this.ayM;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
