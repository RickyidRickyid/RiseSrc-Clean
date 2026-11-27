package hackclient.rise;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

@gm(
   aliases = {"module.other.clientspoofer.name"},
   description = "module.other.clientspoofer.description",
   category = Category.PLAYER
)
public class ClientSpooferModule extends gj {
   public BooleanModeValue WI = new BooleanModeValue("Mode", this).add(new ClientSpoofer_LabyModMode("LabyMod", this)).cr("LabyMod");
   public static Object Oo0o00000O00;
   public static Object[] o0Oo000O0oO = new Object[3];
   public static String[] oO00O0OO0ooO = new String[1];
   public static Object[] _obf_50;
   public static String[] _obf_51 = new String[4];
   private static int ooo00oo0Ooo0;
   private static boolean o0o000o0O0o0;

   static {
      Object[] var22 = new Object[22];
      long[] var23 = new long[22];
      long var24 = -8745652761616298990L;
      var23[10] = var24;
      var24 = var23[10] ^ ((long)0 ^ var23[10]) & 4294967295L;
      var23[10] = var24;
      String var10000 = oO00O0OO0ooO[0];
      if (oO00O0OO0ooO[0] == null) {
         String var10001 = _obf_51[0];
         if (_obf_51[0] == null) {
            var22[17] = "㋍糉膵萱荽ᾙⷥ∁缭∩ṕ荑㋝糹箅蔡㎍↉虵緱肽㕙㊥蝁襭㛩⼕ᰑ㘝㒹糅胡㝍ⱉ㠵᮱᯽㒙㋥粁ḭㆩ處裑菝糹㔅⒡㖍⾉㋵ṱ粽⽙耥㉁蛭蛩―⾑ẝ茹\u20c5虡".toCharArray();
            var24 = 0L;
            var23[4] = var24;

            while ((int)var23[4] < ((char[])var22[17]).length) {
               ((char[])var22[17])[(int)var23[4]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                                -(
                                                   (char)(
                                                      -(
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
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var22[17])[(int)var23[4]]
                                                                                                                                             + (int)var23[4]
                                                                                                                                       )
                                                                                                                                       - (int)var23[4]
                                                                                                                                 )
                                                                                                                                 - 18780
                                                                                                                           )
                                                                                                                           - 18402
                                                                                                                     )
                                                                                                                     - '쨞'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   >>> 4
                                                                                                | (char)(
                                                                                                      ~(
                                                                                                         (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var22[17])[(int)var23[4]]
                                                                                                                                             + (int)var23[4]
                                                                                                                                       )
                                                                                                                                       - (int)var23[4]
                                                                                                                                 )
                                                                                                                                 - 18780
                                                                                                                           )
                                                                                                                           - 18402
                                                                                                                     )
                                                                                                                     - '쨞'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   << '\f'
                                                                                          )
                                                                                          ^ (int)var23[4]
                                                                                    )
                                                                                    ^ 21823
                                                                              )
                                                                              << 2
                                                                           | (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                      ~(
                                                                                                         (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var22[17])[(int)var23[4]]
                                                                                                                                             + (int)var23[4]
                                                                                                                                       )
                                                                                                                                       - (int)var23[4]
                                                                                                                                 )
                                                                                                                                 - 18780
                                                                                                                           )
                                                                                                                           - 18402
                                                                                                                     )
                                                                                                                     - '쨞'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   >>> 4
                                                                                                | (char)(
                                                                                                      ~(
                                                                                                         (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var22[17])[(int)var23[4]]
                                                                                                                                             + (int)var23[4]
                                                                                                                                       )
                                                                                                                                       - (int)var23[4]
                                                                                                                                 )
                                                                                                                                 - 18780
                                                                                                                           )
                                                                                                                           - 18402
                                                                                                                     )
                                                                                                                     - '쨞'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   << '\f'
                                                                                          )
                                                                                          ^ (int)var23[4]
                                                                                    )
                                                                                    ^ 21823
                                                                              )
                                                                              >>> 14
                                                                     )
                                                                  )
                                                               )
                                                               + (int)var23[4]
                                                         )
                                                      )
                                                   )
                                                )
                                             )
                                             << 11
                                          | (char)(
                                                -(
                                                   (char)(
                                                      -(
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
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var22[17])[(int)var23[4]]
                                                                                                                                             + (int)var23[4]
                                                                                                                                       )
                                                                                                                                       - (int)var23[4]
                                                                                                                                 )
                                                                                                                                 - 18780
                                                                                                                           )
                                                                                                                           - 18402
                                                                                                                     )
                                                                                                                     - '쨞'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   >>> 4
                                                                                                | (char)(
                                                                                                      ~(
                                                                                                         (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var22[17])[(int)var23[4]]
                                                                                                                                             + (int)var23[4]
                                                                                                                                       )
                                                                                                                                       - (int)var23[4]
                                                                                                                                 )
                                                                                                                                 - 18780
                                                                                                                           )
                                                                                                                           - 18402
                                                                                                                     )
                                                                                                                     - '쨞'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   << '\f'
                                                                                          )
                                                                                          ^ (int)var23[4]
                                                                                    )
                                                                                    ^ 21823
                                                                              )
                                                                              << 2
                                                                           | (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                      ~(
                                                                                                         (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var22[17])[(int)var23[4]]
                                                                                                                                             + (int)var23[4]
                                                                                                                                       )
                                                                                                                                       - (int)var23[4]
                                                                                                                                 )
                                                                                                                                 - 18780
                                                                                                                           )
                                                                                                                           - 18402
                                                                                                                     )
                                                                                                                     - '쨞'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   >>> 4
                                                                                                | (char)(
                                                                                                      ~(
                                                                                                         (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var22[17])[(int)var23[4]]
                                                                                                                                             + (int)var23[4]
                                                                                                                                       )
                                                                                                                                       - (int)var23[4]
                                                                                                                                 )
                                                                                                                                 - 18780
                                                                                                                           )
                                                                                                                           - 18402
                                                                                                                     )
                                                                                                                     - '쨞'
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   << '\f'
                                                                                          )
                                                                                          ^ (int)var23[4]
                                                                                    )
                                                                                    ^ 21823
                                                                              )
                                                                              >>> 14
                                                                     )
                                                                  )
                                                               )
                                                               + (int)var23[4]
                                                         )
                                                      )
                                                   )
                                                )
                                             )
                                             >>> 5
                                    )
                                    + '蜻'
                              )
                              - 29017
                        )
                        - 3207
                  )
               );
               var24 = (long)((int)var23[4] + 1);
               var23[4] = var24;
            }

            var10001 = _obf_51[0] = new String((char[])var22[17]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var22[0] = var10000.toCharArray();
      var24 = -3629901897623936919L;
      var23[11] = var24;
      var24 = var23[11] ^ ((long)24 ^ var23[11]) & 4294967295L;
      var23[11] = var24;
      var24 = -8545995286292628111L;
      var23[16] = var24;
      var24 = var23[16] ^ ((long)0 << 32 ^ var23[16]) & -4294967296L;
      var23[16] = var24;

      while ((int)(var23[16] >>> 32) < (int)var23[11]) {
         char[] var43 = (char[])var22[0];
         int var46 = (int)(var23[16] >>> 32);
         var24 = var23[16] + 4294967296L;
         var23[16] = var24;
         var24 = var23[11] ^ ((long)var43[var46] << 32 ^ var23[11]) & -4294967296L;
         var23[11] = var24;
         char[] var44 = (char[])var22[0];
         var46 = (int)(var23[16] >>> 32);
         var24 = var23[16] + 4294967296L;
         var23[16] = var24;
         var24 = var23[10] ^ ((long)var44[var46] << 32 ^ var23[10]) & -4294967296L;
         var23[10] = var24;
         int var45 = (int)(var23[11] >>> 32) << 16 | (int)(var23[10] >>> 32);
         var24 = 2522607490346484490L;
         var23[13] = var24;
         var24 = var23[13] ^ ((long)var45 ^ var23[13]) & 4294967295L;
         var23[13] = var24;
         var22[7] = new char[(int)var23[13]];
         var24 = var23[13] ^ (0L ^ var23[13]) & -4294967296L;
         var23[13] = var24;

         while ((int)(var23[13] >>> 32) < (int)var23[13]) {
            ((char[])var22[7])[(int)(var23[13] >>> 32)] = ((char[])var22[0])[(int)(var23[16] >>> 32) + (int)(var23[13] >>> 32)];
            var24 = var23[13] + 4294967296L;
            var23[13] = var24;
         }

         var46 = (int)var23[10];
         var24 = var23[10] ^ (var23[10] ^ var23[10] + 1L) & 4294967295L;
         var23[10] = var24;
         o0Oo000O0oO[var46] = new String((char[])var22[7]);
         var24 = var23[16] ^ ((long)((int)(var23[16] >>> 32) + (int)var23[13]) << 32 ^ var23[16]) & -4294967296L;
         var23[16] = var24;
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var27 = new Object[25];
      long[] var28 = new long[25];
      Object[] var10000 = _obf_50;
      if (_obf_50 == null) {
         var10000 = _obf_50 = new Object[1];
         var27[7] = new byte[16];
         ((byte[])var27[7])[13] = -119;
         ((byte[])var27[7])[4] = -29;
         ((byte[])var27[7])[2] = 118;
         ((byte[])var27[7])[15] = 56;
         ((byte[])var27[7])[14] = 108;
         ((byte[])var27[7])[7] = -49;
         ((byte[])var27[7])[1] = 3;
         ((byte[])var27[7])[5] = -16;
         ((byte[])var27[7])[9] = -117;
         ((byte[])var27[7])[3] = -14;
         ((byte[])var27[7])[11] = -100;
         ((byte[])var27[7])[8] = -84;
         ((byte[])var27[7])[6] = -15;
         ((byte[])var27[7])[12] = 77;
         ((byte[])var27[7])[10] = -80;
         ((byte[])var27[7])[0] = 1;
         var10000[0] = (byte[])var27[7];
      }

      var27[4] = (byte[])var10000[0];
      if (Oo0o00000O00 == null) {
         var27[15] = new byte[32];
         ((byte[])var27[15])[26] = 19;
         ((byte[])var27[15])[28] = 120;
         ((byte[])var27[15])[5] = -105;
         ((byte[])var27[15])[27] = -35;
         ((byte[])var27[15])[0] = -117;
         ((byte[])var27[15])[22] = -40;
         ((byte[])var27[15])[13] = -88;
         ((byte[])var27[15])[21] = -24;
         ((byte[])var27[15])[11] = 86;
         ((byte[])var27[15])[15] = -67;
         ((byte[])var27[15])[23] = 111;
         ((byte[])var27[15])[19] = -38;
         ((byte[])var27[15])[10] = 44;
         ((byte[])var27[15])[14] = -102;
         ((byte[])var27[15])[25] = -25;
         ((byte[])var27[15])[24] = 56;
         ((byte[])var27[15])[7] = 124;
         ((byte[])var27[15])[1] = -122;
         ((byte[])var27[15])[2] = (byte)(-39289 ^ 39168);
         ((byte[])var27[15])[20] = 101;
         ((byte[])var27[15])[18] = 94;
         ((byte[])var27[15])[17] = -26;
         ((byte[])var27[15])[3] = -56;
         ((byte[])var27[15])[9] = 62;
         ((byte[])var27[15])[30] = 33;
         ((byte[])var27[15])[8] = -116;
         ((byte[])var27[15])[4] = -56;
         ((byte[])var27[15])[29] = 78;
         ((byte[])var27[15])[12] = -5;
         ((byte[])var27[15])[16] = 123;
         ((byte[])var27[15])[31] = -60;
         ((byte[])var27[15])[6] = -4;
         var27[1] = new byte[((byte[])var27[4]).length + ((byte[])var27[15]).length];
         System.arraycopy((byte[])var27[4], 0, (byte[])var27[1], 0, ((byte[])var27[4]).length);
         System.arraycopy((byte[])var27[15], 0, (byte[])var27[1], ((byte[])var27[4]).length, ((byte[])var27[15]).length);
         String var36 = _obf_51[1];
         if (_obf_51[1] == null) {
            var27[19] = "\uf63a\uf54a\uf52a\uf54a\uf55a\uf08a\uf6aaךּ쑺ﮪ\uf59aךּ쑪ﯺ\uf76a\uf5ca\uf6aa\uf19a".toCharArray();
            long var29 = 0L;
            var28[14] = var29;

            while ((int)var28[14] < ((char[])var27[19]).length) {
               ((char[])var27[19])[(int)var28[14]] = (char)(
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
                                                                                             ((char[])var27[19])[(int)var28[14]] >>> 4
                                                                                                | ((char[])var27[19])[(int)var28[14]] << '\f'
                                                                                          )
                                                                                          + '췽'
                                                                                    )
                                                                                    ^ 29595
                                                                              )
                                                                              ^ 'ꈧ'
                                                                        )
                                                                        + (int)var28[14]
                                                                  )
                                                                  << '\b'
                                                               | (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             ((char[])var27[19])[(int)var28[14]] >>> 4
                                                                                                | ((char[])var27[19])[(int)var28[14]] << '\f'
                                                                                          )
                                                                                          + '췽'
                                                                                    )
                                                                                    ^ 29595
                                                                              )
                                                                              ^ 'ꈧ'
                                                                        )
                                                                        + (int)var28[14]
                                                                  )
                                                                  >>> '\b'
                                                         )
                                                         - 6903
                                                   )
                                                   ^ 15621
                                             )
                                             ^ '결'
                                       )
                                       ^ (int)var28[14]
                                 )
                                 ^ (int)var28[14]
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
                                                                                 (char)(
                                                                                       (char)(
                                                                                             ((char[])var27[19])[(int)var28[14]] >>> 4
                                                                                                | ((char[])var27[19])[(int)var28[14]] << '\f'
                                                                                          )
                                                                                          + '췽'
                                                                                    )
                                                                                    ^ 29595
                                                                              )
                                                                              ^ 'ꈧ'
                                                                        )
                                                                        + (int)var28[14]
                                                                  )
                                                                  << '\b'
                                                               | (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             ((char[])var27[19])[(int)var28[14]] >>> 4
                                                                                                | ((char[])var27[19])[(int)var28[14]] << '\f'
                                                                                          )
                                                                                          + '췽'
                                                                                    )
                                                                                    ^ 29595
                                                                              )
                                                                              ^ 'ꈧ'
                                                                        )
                                                                        + (int)var28[14]
                                                                  )
                                                                  >>> '\b'
                                                         )
                                                         - 6903
                                                   )
                                                   ^ 15621
                                             )
                                             ^ '결'
                                       )
                                       ^ (int)var28[14]
                                 )
                                 ^ (int)var28[14]
                           )
                           << '\b'
                  )
               );
               var29 = (long)((int)var28[14] + 1);
               var28[14] = var29;
            }

            var36 = _obf_51[1] = new String((char[])var27[19]);
         }

         var27[5] = SecretKeyFactory.getInstance(var36);
         var27[6] = new byte[16];
         ((byte[])var27[6])[2] = 82;
         ((byte[])var27[6])[0] = -21;
         ((byte[])var27[6])[11] = -98;
         ((byte[])var27[6])[1] = 97;
         ((byte[])var27[6])[9] = -41;
         ((byte[])var27[6])[14] = -77;
         ((byte[])var27[6])[7] = -91;
         ((byte[])var27[6])[13] = 2;
         ((byte[])var27[6])[12] = 73;
         ((byte[])var27[6])[10] = 57;
         ((byte[])var27[6])[5] = -68;
         ((byte[])var27[6])[3] = -24;
         ((byte[])var27[6])[15] = -15;
         ((byte[])var27[6])[8] = -80;
         ((byte[])var27[6])[4] = 109;
         ((byte[])var27[6])[6] = 112;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var27[1], StandardCharsets.UTF_8).toCharArray(), (byte[])var27[6], 9, 256);
         var27[13] = ((SecretKeyFactory)var27[5]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var27[13];
         String var10003 = _obf_51[2];
         if (_obf_51[2] == null) {
            var27[19] = "擆撍攨".toCharArray();
            long var32 = 0L;
            var28[14] = var32;

            while ((int)var28[14] < ((char[])var27[19]).length) {
               ((char[])var27[19])[(int)var28[14]] = (char)(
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
                                                                        (char)(
                                                                              (char)(
                                                                                    -(
                                                                                       (char)(
                                                                                          ~(
                                                                                             (char)(
                                                                                                ~((char)(((char[])var27[19])[(int)var28[14]] - (int)var28[14]))
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                    )
                                                                                 )
                                                                                 + (int)var28[14]
                                                                           )
                                                                           - 2364
                                                                     )
                                                                     - (int)var28[14]
                                                               )
                                                               - (int)var28[14]
                                                         )
                                                      )
                                                   )
                                                   + '\ue438'
                                             )
                                             ^ 20529
                                       )
                                       - (int)var28[14]
                                 )
                                 >>> 3
                              | (char)(
                                    (char)(
                                          (char)(
                                                (char)(
                                                      ~(
                                                         (char)(
                                                            (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    -(
                                                                                       (char)(
                                                                                          ~(
                                                                                             (char)(
                                                                                                ~((char)(((char[])var27[19])[(int)var28[14]] - (int)var28[14]))
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                    )
                                                                                 )
                                                                                 + (int)var28[14]
                                                                           )
                                                                           - 2364
                                                                     )
                                                                     - (int)var28[14]
                                                               )
                                                               - (int)var28[14]
                                                         )
                                                      )
                                                   )
                                                   + '\ue438'
                                             )
                                             ^ 20529
                                       )
                                       - (int)var28[14]
                                 )
                                 << '\r'
                        )
                        - (int)var28[14]
                  )
               );
               var32 = (long)((int)var28[14] + 1);
               var28[14] = var32;
            }

            var10003 = _obf_51[2] = new String((char[])var27[19]);
         }

         SecretKeySpec var37 = new SecretKeySpec(var10002, var10003);
         Oo0o00000O00 = var37;
      }

      var27[2] = Base64.getDecoder().decode(var1);
      var27[22] = Arrays.copyOfRange((byte[])var27[2], 0, 16);
      var27[0] = Arrays.copyOfRange((byte[])var27[2], 16, ((byte[])var27[2]).length);
      String var38 = _obf_51[3];
      if (_obf_51[3] == null) {
         var27[19] = "ꐿ\uf43f鑀у둀ﱀᑁ쑃ⱂ⑁ᑂ\ue442䑅汃⑄豃豃鑃ﱃ䑄".toCharArray();
         long var34 = 0L;
         var28[14] = var34;

         while ((int)var28[14] < ((char[])var27[19]).length) {
            ((char[])var27[19])[(int)var28[14]] = (char)(
               (char)(
                  (char)(
                        (char)(
                              (char)(
                                    (char)(
                                          ~(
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
                                                                                             ((char[])var27[19])[(int)var28[14]] >>> 14
                                                                                                | ((char[])var27[19])[(int)var28[14]] << 2
                                                                                          )
                                                                                          + '躠'
                                                                                    )
                                                                                 )
                                                                              )
                                                                              - '곊'
                                                                        )
                                                                        + (int)var28[14]
                                                                  )
                                                               )
                                                            )
                                                            >>> '\r'
                                                         | (char)(
                                                               -(
                                                                  (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 ~(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             ((char[])var27[19])[(int)var28[14]] >>> 14
                                                                                                | ((char[])var27[19])[(int)var28[14]] << 2
                                                                                          )
                                                                                          + '躠'
                                                                                    )
                                                                                 )
                                                                              )
                                                                              - '곊'
                                                                        )
                                                                        + (int)var28[14]
                                                                  )
                                                               )
                                                            )
                                                            << 3
                                                   )
                                                   ^ (int)var28[14]
                                             )
                                          )
                                       )
                                       + '꺺'
                                 )
                                 - (int)var28[14]
                           )
                           + 'ꒈ'
                     )
                     ^ '\uefb2'
               )
            );
            var34 = (long)((int)var28[14] + 1);
            var28[14] = var34;
         }

         var38 = _obf_51[3] = new String((char[])var27[19]);
      }

      var27[17] = Cipher.getInstance(var38);
      ((Cipher)var27[17]).init(2, (SecretKey)Oo0o00000O00, new IvParameterSpec((byte[])var27[22]));
      var27[9] = ((Cipher)var27[17]).doFinal((byte[])var27[0]);
      return oO00O0OO0ooO[var0] = new String((byte[])var27[9], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
