package hackclient.rise;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class zp extends zg implements zh {
   public static String O0OoOO0OOOOO;
   public static String _obf_68;
   public static String oO00O0OO0ooO;
   public static String[] o0000000O000 = new String[1];
   public static String[] oO000O00OO00 = new String[4];
   public static Object oo000o00Oo00;
   public static Pattern[] azd;
   public static String ooo00oo0Ooo0;
   public volatile boolean ayM;
   public static Object[] oOo00Oo0OOo0;
   public static String _obf_69;
   public static Object[] o0o000o0O0o0 = new Object[19];
   public static String o0Oo000O0oO;
   public static String Oo0o00000O00;
   private static int o0O000O0O0O0;
   private static boolean oOO00OO0OOO0;

   @Override
   public void ar(String var1) {
      Object[] var13 = new Object[11];
      long[] var14 = new long[11];
      if (var1 != null && !this.ayM) {
         var13[4] = var1.trim().toLowerCase(Locale.ENGLISH);
         if (!((String)var13[4]).isEmpty() && !((String)var13[4]).startsWith("/") && !((String)var13[4]).startsWith(".")) {
            var13[9] = azd;
            int var10000 = ((Pattern[])var13[9]).length;
            long var15 = -2039388997432538219L;
            var14[2] = var15;
            var15 = var14[2] ^ ((long)var10000 << 32 ^ var14[2]) & -4294967296L;
            var14[2] = var15;
            var15 = var14[2] ^ (0L ^ var14[2]) & 4294967295L;
            var14[2] = var15;

            while ((int)var14[2] < (int)(var14[2] >>> 32)) {
               Pattern var6 = ((Pattern[])var13[9])[(int)var14[2]];
               if (var6.matcher((String)var13[4]).find()) {
                  this.ayM = true;
                  return;
               }

               var15 = var14[2] ^ (var14[2] ^ var14[2] + 1L) & 4294967295L;
               var14[2] = var15;
            }
         }
      }
   }

   @Override
   public boolean or() {
      return this.ayM;
   }

   @Override
   public String getReason() {
      return "suschat";
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var29 = new Object[27];
      long[] var30 = new long[27];
      Object[] var10000 = oOo00Oo0OOo0;
      if (oOo00Oo0OOo0 == null) {
         var10000 = oOo00Oo0OOo0 = new Object[1];
         var29[22] = new byte[16];
         ((byte[])var29[22])[1] = -125;
         ((byte[])var29[22])[9] = 105;
         ((byte[])var29[22])[8] = 17;
         ((byte[])var29[22])[7] = 27;
         ((byte[])var29[22])[15] = -105;
         ((byte[])var29[22])[5] = -126;
         ((byte[])var29[22])[4] = 99;
         ((byte[])var29[22])[6] = 105;
         ((byte[])var29[22])[13] = -67;
         ((byte[])var29[22])[0] = 87;
         ((byte[])var29[22])[3] = 43;
         ((byte[])var29[22])[10] = -18;
         ((byte[])var29[22])[11] = -42;
         ((byte[])var29[22])[12] = -110;
         ((byte[])var29[22])[14] = 67;
         ((byte[])var29[22])[2] = 57;
         var10000[0] = (byte[])var29[22];
      }

      var29[8] = (byte[])var10000[0];
      if (oo000o00Oo00 == null) {
         var29[1] = new byte[32];
         ((byte[])var29[1])[23] = 80;
         ((byte[])var29[1])[19] = -99;
         ((byte[])var29[1])[22] = 51;
         ((byte[])var29[1])[7] = -85;
         ((byte[])var29[1])[30] = 114;
         ((byte[])var29[1])[26] = -14;
         ((byte[])var29[1])[18] = 46;
         ((byte[])var29[1])[25] = -21;
         ((byte[])var29[1])[10] = -103;
         ((byte[])var29[1])[11] = -77;
         ((byte[])var29[1])[8] = -50;
         ((byte[])var29[1])[1] = -19;
         ((byte[])var29[1])[15] = -45;
         ((byte[])var29[1])[31] = -61;
         ((byte[])var29[1])[28] = 2;
         ((byte[])var29[1])[17] = 46;
         ((byte[])var29[1])[16] = 11;
         ((byte[])var29[1])[29] = 16;
         ((byte[])var29[1])[13] = 31;
         ((byte[])var29[1])[20] = -88;
         ((byte[])var29[1])[9] = -2;
         ((byte[])var29[1])[0] = -116;
         ((byte[])var29[1])[2] = -84;
         ((byte[])var29[1])[5] = -16;
         ((byte[])var29[1])[21] = -27;
         ((byte[])var29[1])[4] = 16;
         ((byte[])var29[1])[3] = 58;
         ((byte[])var29[1])[27] = 46;
         ((byte[])var29[1])[12] = 20;
         ((byte[])var29[1])[6] = 91;
         ((byte[])var29[1])[24] = 72;
         ((byte[])var29[1])[14] = 108;
         var29[3] = new byte[((byte[])var29[8]).length + ((byte[])var29[1]).length];
         System.arraycopy((byte[])var29[8], 0, (byte[])var29[3], 0, ((byte[])var29[8]).length);
         System.arraycopy((byte[])var29[1], 0, (byte[])var29[3], ((byte[])var29[8]).length, ((byte[])var29[1]).length);
         String var38 = oO000O00OO00[1];
         if (oO000O00OO00[1] == null) {
            var29[9] = "㻆仏\ueec7仏\udec7່\ueec6\udec5ﻅ⻄Ệ廄\ueec6黆껇仆⻈㻏".toCharArray();
            long var31 = 0L;
            var30[24] = var31;

            while ((int)var30[24] < ((char[])var29[9]).length) {
               ((char[])var29[9])[(int)var30[24]] = (char)(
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
                                                                           (char)(-((char)(((char[])var29[9])[(int)var30[24]] ^ '\uf67c'))) >>> 2
                                                                              | (char)(-((char)(((char[])var29[9])[(int)var30[24]] ^ '\uf67c'))) << 14
                                                                        )
                                                                        << 1
                                                                     | (char)(
                                                                           (char)(-((char)(((char[])var29[9])[(int)var30[24]] ^ '\uf67c'))) >>> 2
                                                                              | (char)(-((char)(((char[])var29[9])[(int)var30[24]] ^ '\uf67c'))) << 14
                                                                        )
                                                                        >>> 15
                                                               )
                                                               << 5
                                                            | (char)(
                                                                  (char)(
                                                                           (char)(-((char)(((char[])var29[9])[(int)var30[24]] ^ '\uf67c'))) >>> 2
                                                                              | (char)(-((char)(((char[])var29[9])[(int)var30[24]] ^ '\uf67c'))) << 14
                                                                        )
                                                                        << 1
                                                                     | (char)(
                                                                           (char)(-((char)(((char[])var29[9])[(int)var30[24]] ^ '\uf67c'))) >>> 2
                                                                              | (char)(-((char)(((char[])var29[9])[(int)var30[24]] ^ '\uf67c'))) << 14
                                                                        )
                                                                        >>> 15
                                                               )
                                                               >>> 11
                                                      )
                                                   )
                                                )
                                                + '뾘'
                                          )
                                          ^ (int)var30[24]
                                    )
                                    ^ 8579
                              )
                              ^ 'ꦽ'
                        )
                        + 15686
                  )
               );
               var31 = (long)((int)var30[24] + 1);
               var30[24] = var31;
            }

            var38 = oO000O00OO00[1] = new String((char[])var29[9]);
         }

         var29[25] = SecretKeyFactory.getInstance(var38);
         var29[19] = new byte[16];
         ((byte[])var29[19])[14] = -59;
         ((byte[])var29[19])[4] = 122;
         ((byte[])var29[19])[8] = 94;
         ((byte[])var29[19])[5] = 8;
         ((byte[])var29[19])[3] = -35;
         ((byte[])var29[19])[10] = -102;
         ((byte[])var29[19])[11] = -61;
         ((byte[])var29[19])[1] = -60;
         ((byte[])var29[19])[15] = 0;
         ((byte[])var29[19])[9] = -75;
         ((byte[])var29[19])[13] = -97;
         ((byte[])var29[19])[7] = 107;
         ((byte[])var29[19])[6] = 14;
         ((byte[])var29[19])[12] = 102;
         ((byte[])var29[19])[2] = 13;
         ((byte[])var29[19])[0] = -106;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var29[3], StandardCharsets.UTF_8).toCharArray(), (byte[])var29[19], 9, 256);
         var29[13] = ((SecretKeyFactory)var29[25]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var29[13];
         String var10003 = oO000O00OO00[2];
         if (oO000O00OO00[2] == null) {
            var29[9] = "䁱䁶䂟".toCharArray();
            long var34 = 0L;
            var30[24] = var34;

            while ((int)var30[24] < ((char[])var29[9]).length) {
               ((char[])var29[9])[(int)var30[24]] = (char)(
                  (char)(
                     (char)(
                              -(
                                 (char)(
                                    (char)(
                                          ~(
                                             (char)(
                                                (char)(
                                                         -(
                                                            (char)(
                                                               (char)(
                                                                     ~(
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
                                                                                                                              ~(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var29[9])[(int)var30[24]]
                                                                                                                                       - (int)var30[24]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           + 30365
                                                                                                                     )
                                                                                                                     - (int)var30[24]
                                                                                                               )
                                                                                                               ^ (int)var30[24]
                                                                                                         )
                                                                                                         + 29207
                                                                                                   )
                                                                                                   >>> 2
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              ~(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var29[9])[(int)var30[24]]
                                                                                                                                       - (int)var30[24]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           + 30365
                                                                                                                     )
                                                                                                                     - (int)var30[24]
                                                                                                               )
                                                                                                               ^ (int)var30[24]
                                                                                                         )
                                                                                                         + 29207
                                                                                                   )
                                                                                                   << 14
                                                                                          )
                                                                                          ^ (int)var30[24]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              ^ 22784
                                                                        )
                                                                     )
                                                                  )
                                                                  + '잂'
                                                            )
                                                         )
                                                      )
                                                      << '\b'
                                                   | (char)(
                                                         -(
                                                            (char)(
                                                               (char)(
                                                                     ~(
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
                                                                                                                              ~(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var29[9])[(int)var30[24]]
                                                                                                                                       - (int)var30[24]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           + 30365
                                                                                                                     )
                                                                                                                     - (int)var30[24]
                                                                                                               )
                                                                                                               ^ (int)var30[24]
                                                                                                         )
                                                                                                         + 29207
                                                                                                   )
                                                                                                   >>> 2
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              ~(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var29[9])[(int)var30[24]]
                                                                                                                                       - (int)var30[24]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           + 30365
                                                                                                                     )
                                                                                                                     - (int)var30[24]
                                                                                                               )
                                                                                                               ^ (int)var30[24]
                                                                                                         )
                                                                                                         + 29207
                                                                                                   )
                                                                                                   << 14
                                                                                          )
                                                                                          ^ (int)var30[24]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              ^ 22784
                                                                        )
                                                                     )
                                                                  )
                                                                  + '잂'
                                                            )
                                                         )
                                                      )
                                                      >>> '\b'
                                             )
                                          )
                                       )
                                       + 19910
                                 )
                              )
                           )
                           << '\t'
                        | (char)(
                              -(
                                 (char)(
                                    (char)(
                                          ~(
                                             (char)(
                                                (char)(
                                                         -(
                                                            (char)(
                                                               (char)(
                                                                     ~(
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
                                                                                                                              ~(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var29[9])[(int)var30[24]]
                                                                                                                                       - (int)var30[24]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           + 30365
                                                                                                                     )
                                                                                                                     - (int)var30[24]
                                                                                                               )
                                                                                                               ^ (int)var30[24]
                                                                                                         )
                                                                                                         + 29207
                                                                                                   )
                                                                                                   >>> 2
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              ~(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var29[9])[(int)var30[24]]
                                                                                                                                       - (int)var30[24]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           + 30365
                                                                                                                     )
                                                                                                                     - (int)var30[24]
                                                                                                               )
                                                                                                               ^ (int)var30[24]
                                                                                                         )
                                                                                                         + 29207
                                                                                                   )
                                                                                                   << 14
                                                                                          )
                                                                                          ^ (int)var30[24]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              ^ 22784
                                                                        )
                                                                     )
                                                                  )
                                                                  + '잂'
                                                            )
                                                         )
                                                      )
                                                      << '\b'
                                                   | (char)(
                                                         -(
                                                            (char)(
                                                               (char)(
                                                                     ~(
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
                                                                                                                              ~(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var29[9])[(int)var30[24]]
                                                                                                                                       - (int)var30[24]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           + 30365
                                                                                                                     )
                                                                                                                     - (int)var30[24]
                                                                                                               )
                                                                                                               ^ (int)var30[24]
                                                                                                         )
                                                                                                         + 29207
                                                                                                   )
                                                                                                   >>> 2
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              ~(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var29[9])[(int)var30[24]]
                                                                                                                                       - (int)var30[24]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           + 30365
                                                                                                                     )
                                                                                                                     - (int)var30[24]
                                                                                                               )
                                                                                                               ^ (int)var30[24]
                                                                                                         )
                                                                                                         + 29207
                                                                                                   )
                                                                                                   << 14
                                                                                          )
                                                                                          ^ (int)var30[24]
                                                                                    )
                                                                                 )
                                                                              )
                                                                              ^ 22784
                                                                        )
                                                                     )
                                                                  )
                                                                  + '잂'
                                                            )
                                                         )
                                                      )
                                                      >>> '\b'
                                             )
                                          )
                                       )
                                       + 19910
                                 )
                              )
                           )
                           >>> 7
                  )
               );
               var34 = (long)((int)var30[24] + 1);
               var30[24] = var34;
            }

            var10003 = oO000O00OO00[2] = new String((char[])var29[9]);
         }

         SecretKeySpec var39 = new SecretKeySpec(var10002, var10003);
         oo000o00Oo00 = var39;
      }

      var29[23] = Base64.getDecoder().decode(var1);
      var29[2] = Arrays.copyOfRange((byte[])var29[23], 0, 16);
      var29[16] = Arrays.copyOfRange((byte[])var29[23], 16, ((byte[])var29[23]).length);
      String var40 = oO000O00OO00[3];
      if (oO000O00OO00[3] == null) {
         var29[9] = "뎠꾠鞠\uf3a0\udfa0춠잠Ꭱ\uf5a0쎠힠\ueba0ﮡơ\ueba0\ue9a0ⶡ➡↡쎠".toCharArray();
         long var36 = 0L;
         var30[24] = var36;

         while ((int)var30[24] < ((char[])var29[9]).length) {
            ((char[])var29[9])[(int)var30[24]] = (char)(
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
                                                                        -(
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
                                                                                                                                 ((char[])var29[9])[(int)var30[24]]
                                                                                                                                    - (int)var30[24]
                                                                                                                              )
                                                                                                                              + (int)var30[24]
                                                                                                                        )
                                                                                                                        - '\uf606'
                                                                                                                  )
                                                                                                                  >>> '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                 ((char[])var29[9])[(int)var30[24]]
                                                                                                                                    - (int)var30[24]
                                                                                                                              )
                                                                                                                              + (int)var30[24]
                                                                                                                        )
                                                                                                                        - '\uf606'
                                                                                                                  )
                                                                                                                  << 7
                                                                                                         )
                                                                                                         ^ (int)var30[24]
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             + (int)var30[24]
                                                                                       )
                                                                                       ^ (int)var30[24]
                                                                                 )
                                                                                 ^ (int)var30[24]
                                                                           )
                                                                        )
                                                                     )
                                                                     ^ (int)var30[24]
                                                               )
                                                               + 18012
                                                         )
                                                         - (int)var30[24]
                                                   )
                                                   - 29658
                                             )
                                             - (int)var30[24]
                                       )
                                       + 26396
                                 )
                                 - 1854
                           )
                        )
                     )
                     + (int)var30[24]
               )
            );
            var36 = (long)((int)var30[24] + 1);
            var30[24] = var36;
         }

         var40 = oO000O00OO00[3] = new String((char[])var29[9]);
      }

      var29[14] = Cipher.getInstance(var40);
      ((Cipher)var29[14]).init(2, (SecretKey)oo000o00Oo00, new IvParameterSpec((byte[])var29[2]));
      var29[6] = ((Cipher)var29[14]).doFinal((byte[])var29[16]);
      return o0000000O000[var0] = new String((byte[])var29[6], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   static {
      Object[] var24 = new Object[24];
      long[] var25 = new long[24];
      long var26 = -3833441254851026677L;
      var25[22] = var26;
      var26 = var25[22] ^ ((long)0 ^ var25[22]) & 4294967295L;
      var25[22] = var26;
      String var10000 = o0000000O000[0];
      if (o0000000O000[0] == null) {
         String var10001 = oO000O00OO00[0];
         if (oO000O00OO00[0] == null) {
            var24[16] = "\ue36f\ue5fe\ue6dd\ue84c\ue70b\ue86a\uea49\ue738\ue7d7\ue6c6\uebd5\ueb74\uec73\uec42\uedf1\uebd0\uecaf\uecde\ueecd\ueb8c\uec0b\ueffa\uf1d9\uf168\uf3f7\uf4f6\uf2c5\uf594\uf633\uf6f2\uf6f1\uf620\uf37f\uf71e\uf5cd\uf61cﵻﯪ\uf789ﶨ\uf837\uf8b6﹥ﾄﳃ免嬨ﯰﻟﶾВ﹜ﻛUﾹԷ࠘ĉࣺϫ৬੭\u0b4e\u0c4fௐڑނڃ\u0d84ࡵࢆႧจྙபᆻዜቝ྾ාᗀ\u0fe1ྂዣᜄᆕᢶ៷፨ᑹᎪᗋᗜ\u192dᲮᴟ᧰ᰁ᱒ḓᶴ᱅ἆ⊇≘⁉⏊Ἣ∜≽⇎⑯\u2430▁⏂␃☔▥⣆✗⨘⠹⩚⠻Ⱜⷝ⯮ⰿ♀║┢⢓❤⛥⠦☧⢘➉⫺⬋⪬⮝⭮Ⰿ⿀ⷱ⼒⾓\u2fe4⽵ㅖㆷ㈘⾉ㅚ㋻ぬ㒝㗾㪏㎀㟱㫂㗃㬴㛥㜖㢷㨸㻉㸪㪫㩬㩽䄎䋿㺀䅁㶒䒃㼔䕕䂶䟗䛸䈉䝚䧋䍬䡽䫎䯯䙀䯡䬂䘳乴䣵䥶亇䥨䮙勪䮫刜叽䷾启勠僡噂咃嘔儵妦叧咨厩嫺咛岌国峾土埰嶁媂廳庄嬥廦嶇徨掉捺惛彬恭扞拏搀擁捲摳曔暕框楧栈栙殪楋欌沽櫾沏茠蘁薒褣蛤蚥觶觗诸蟙讚蠋輜趽訮貟躀鄱鄢输輤酅錦鄧銨鈹錺鑫逼閭鞎饯鯀陁髒餳馴钥鬦鞇鳨饉驺黛鶼騭ꁞ髏ꀠꋡ龢齃ꓔꐵꝶꂧꂈꏩꡚꕻꔌ\ua8ddꯎꮯ궠꜡귒ꞣ꿴ꥥ깦뇇꣸ꬹ냊뀋굌끽귾늿꺰뉱긂띃띴낵댖늧뜈믩믺륋맼롍뭾뷟뿠렡뚲뷣먴뵵뵆뽇뻘쉙싺뻋샼쑽쀎싟쟰영앢쥃완쒅짖왇쭸쯹쫚쪋쯼쬽쪮첏윰쒡쓒엣쥄징잶쯗온좹첊젫쾼쳭촮콿첐톁펂콓츄텅팖팇폈큙퓺픋턌푭헾푯틠흡\udb02ힳ퓤\ud8e5힆\udc47\udc28\ud9e9\ud96a\udbeb\ue1cc\ue0ed\udd5e\uddbf\udce0\ue581\udf12\ue593\ue544\ue435\ude26\ue357\ue008\ue099\ue6ba\ue5cb\uebdc\ue50d\ue7de\uebaf\ueb60\ue711\ue622\uedc3\uecd4\ue875\uec66\ue887\uf188\uf169\uf06a\uf1db\ued7c\uec2d\uf01e\uf26f\uf110\uee41\uf7a2\uf1f3\uf0b4\uf435\uf3c6\uf8a7露\uf8f9\uf87a\uf40b\uf7bc\uf73d羽ﯿ\uf8d0\uf851ﵒƒŵﰵﯶￗ﹨ØＺת﹜μʟ\u001eŁ˰ϣ۲ʵߤ֧ݶ\u0bc9ைػ\u0a7aෝਬ૿\u0a7e⓱♐⛃╒❥⬤⨷⠦⬹⫨⮻⧪⦝⹌⥏⻮⢱ⴐⶓⴲⷅⶄぇ\u2cf6㎉㋘ㆻり㛍㙌㔯㙎㣑㕐㚣㥲㽅㻔㖗㠖㿉㤨㷫䋺"
               .toCharArray();
            var26 = 0L;
            var25[4] = var26;

            while ((int)var25[4] < ((char[])var24[16]).length) {
               ((char[])var24[16])[(int)var25[4]] = (char)(
                  (char)(
                     -(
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
                                                                                          -(
                                                                                             (char)(
                                                                                                ~(
                                                                                                   (char)(
                                                                                                      (char)(((char[])var24[16])[(int)var25[4]] ^ (int)var25[4])
                                                                                                            >>> 7
                                                                                                         | (char)(
                                                                                                               ((char[])var24[16])[(int)var25[4]]
                                                                                                                  ^ (int)var25[4]
                                                                                                            )
                                                                                                            << '\t'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       - 'ꕐ'
                                                                                 )
                                                                                 - (int)var25[4]
                                                                           )
                                                                        )
                                                                     )
                                                                  )
                                                               )
                                                               << 3
                                                            | (char)(
                                                                  ~(
                                                                     (char)(
                                                                        -(
                                                                           (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          -(
                                                                                             (char)(
                                                                                                ~(
                                                                                                   (char)(
                                                                                                      (char)(((char[])var24[16])[(int)var25[4]] ^ (int)var25[4])
                                                                                                            >>> 7
                                                                                                         | (char)(
                                                                                                               ((char[])var24[16])[(int)var25[4]]
                                                                                                                  ^ (int)var25[4]
                                                                                                            )
                                                                                                            << '\t'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       - 'ꕐ'
                                                                                 )
                                                                                 - (int)var25[4]
                                                                           )
                                                                        )
                                                                     )
                                                                  )
                                                               )
                                                               >>> '\r'
                                                      )
                                                      - (int)var25[4]
                                                )
                                                - 26381
                                          )
                                          ^ (int)var25[4]
                                    )
                                    - '꦳'
                              )
                              + 15522
                        )
                     )
                  )
               );
               var26 = (long)((int)var25[4] + 1);
               var25[4] = var26;
            }

            var10001 = oO000O00OO00[0] = new String((char[])var24[16]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var24[13] = var10000.toCharArray();
      var26 = 6618387085828169585L;
      var25[6] = var26;
      var26 = var25[6] ^ ((long)387 << 32 ^ var25[6]) & -4294967296L;
      var25[6] = var26;
      var26 = -7723331531840957557L;
      var25[9] = var26;
      var26 = var25[9] ^ ((long)0 << 32 ^ var25[9]) & -4294967296L;
      var25[9] = var26;

      while ((int)(var25[9] >>> 32) < (int)(var25[6] >>> 32)) {
         char[] var45 = (char[])var24[13];
         int var49 = (int)(var25[9] >>> 32);
         var26 = var25[9] + 4294967296L;
         var25[9] = var26;
         char var46 = var45[var49];
         var26 = -8745283226372788331L;
         var25[21] = var26;
         var26 = var25[21] ^ ((long)var46 ^ var25[21]) & 4294967295L;
         var25[21] = var26;
         char[] var47 = (char[])var24[13];
         var49 = (int)(var25[9] >>> 32);
         var26 = var25[9] + 4294967296L;
         var25[9] = var26;
         var26 = var25[6] ^ ((long)var47[var49] ^ var25[6]) & 4294967295L;
         var25[6] = var26;
         var26 = var25[21] ^ ((long)((int)var25[21] << 16 | (int)var25[6]) << 32 ^ var25[21]) & -4294967296L;
         var25[21] = var26;
         var24[5] = new char[(int)(var25[21] >>> 32)];
         var26 = var25[22] ^ (0L ^ var25[22]) & -4294967296L;
         var25[22] = var26;

         while ((int)(var25[22] >>> 32) < (int)(var25[21] >>> 32)) {
            ((char[])var24[5])[(int)(var25[22] >>> 32)] = ((char[])var24[13])[(int)(var25[9] >>> 32) + (int)(var25[22] >>> 32)];
            var26 = var25[22] + 4294967296L;
            var25[22] = var26;
         }

         var49 = (int)var25[22];
         var26 = var25[22] ^ (var25[22] ^ var25[22] + 1L) & 4294967295L;
         var25[22] = var26;
         o0o000o0O0o0[var49] = new String((char[])var24[5]);
         var26 = var25[9] ^ ((long)((int)(var25[9] >>> 32) + (int)(var25[21] >>> 32)) << 32 ^ var25[9]) & -4294967296L;
         var25[9] = var26;
      }

      Pattern[] var48 = new Pattern[9];
      String var10003 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10003 = o0Oo000O0oO = (String)o0o000o0O0o0[8] + (String)o0o000o0O0o0[0];
      }

      var48[0] = Pattern.compile(var10003, 2);
      var10003 = _obf_68;
      if (_obf_68 == null) {
         var10003 = _obf_68 = (String)o0o000o0O0o0[18] + (String)o0o000o0O0o0[4];
      }

      var48[1] = Pattern.compile(var10003, 2);
      var10003 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10003 = Oo0o00000O00 = (String)o0o000o0O0o0[13] + (String)o0o000o0O0o0[17];
      }

      var48[2] = Pattern.compile(var10003, 2);
      var48[3] = Pattern.compile((String)o0o000o0O0o0[1], 2);
      var48[4] = Pattern.compile((String)o0o000o0O0o0[10], 2);
      var10003 = oO00O0OO0ooO;
      if (oO00O0OO0ooO == null) {
         var10003 = oO00O0OO0ooO = (String)o0o000o0O0o0[12] + (String)o0o000o0O0o0[6];
      }

      var48[5] = Pattern.compile(var10003, 2);
      var10003 = _obf_69;
      if (_obf_69 == null) {
         var10003 = _obf_69 = (String)o0o000o0O0o0[14] + (String)o0o000o0O0o0[16];
      }

      var48[6] = Pattern.compile(var10003, 2);
      var10003 = O0OoOO0OOOOO;
      if (O0OoOO0OOOOO == null) {
         var10003 = O0OoOO0OOOOO = (String)o0o000o0O0o0[5] + (String)o0o000o0O0o0[15];
      }

      var48[7] = Pattern.compile(var10003, 2);
      var10003 = ooo00oo0Ooo0;
      if (ooo00oo0Ooo0 == null) {
         var10003 = ooo00oo0Ooo0 = (String)o0o000o0O0o0[11] + (String)o0o000o0O0o0[3];
      }

      var48[8] = Pattern.compile(var10003, 2);
      azd = var48;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
