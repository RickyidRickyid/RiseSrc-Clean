package hackclient.rise;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class zj extends zg {
   public static Object Oo0o00000O00;
   public static Object[] _obf_58;
   public static Object[] o0Oo000O0oO = new Object[12];
   public static String[] _obf_59 = new String[4];
   public static String[] oO00O0OO0ooO = new String[1];
   private static int ooo00oo0Ooo0;
   private static boolean o0o000o0O0o0;

   @Override
   public boolean or() {
      Object[] var12 = new Object[11];
      if (bi.dx != null && System.getProperty("os.name").toLowerCase().contains("win")) {
         var12[0] = File.separator;
         String var10002 = System.getenv("windir");
         String var10003 = (String)var12[0];
         var12[4] = var12[8] = (String)var12[0];
         var12[10] = (String)var12[0];
         var12[9] = var10003;
         var12[6] = var10002;
         File var2 = new File(
            (String)var12[6]
               + (String)var12[9]
               + (String)o0Oo000O0oO[3 | 393216 << 15]
               + (String)var12[10]
               + (String)o0Oo000O0oO[5]
               + (String)var12[4]
               + (String)o0Oo000O0oO[9]
               + (String)var12[8]
               + "hosts"
         );
         if (var2.exists() && !var2.isDirectory()) {
            try {
               BufferedReader var3 = new BufferedReader(new FileReader(var2));

               while ((var12[1] = var3.readLine()) != null) {
                  if (((String)var12[1]).toLowerCase().contains(bi.dx.toLowerCase())
                        && !bi.dx.toLowerCase().contains("localhost")
                        && !bi.dx.toLowerCase().contains("127.0.0.1")
                     || ((String)var12[1]).toLowerCase().contains("rise")) {
                     var12[2] = (String)var12[1];
                     System.out.println("HFC " + (String)var12[2]);
                     return true;
                  }
               }
            } catch (IOException var13) {
            }
         }
      }

      return false;
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var32 = new Object[30];
      long[] var33 = new long[30];
      Object[] var10000 = _obf_58;
      if (_obf_58 == null) {
         var10000 = _obf_58 = new Object[1];
         var32[9] = new byte[16];
         ((byte[])var32[9])[13] = 70;
         ((byte[])var32[9])[5] = 79;
         ((byte[])var32[9])[7] = 18;
         ((byte[])var32[9])[6] = -83;
         ((byte[])var32[9])[14] = 47;
         ((byte[])var32[9])[9] = 79;
         ((byte[])var32[9])[10] = -15;
         ((byte[])var32[9])[15] = -110;
         ((byte[])var32[9])[4] = -98;
         ((byte[])var32[9])[0] = -123;
         ((byte[])var32[9])[1] = -26;
         ((byte[])var32[9])[12] = 23;
         ((byte[])var32[9])[8] = -114;
         ((byte[])var32[9])[3] = 15;
         ((byte[])var32[9])[2] = 29;
         ((byte[])var32[9])[11] = 58;
         var10000[0] = (byte[])var32[9];
      }

      var32[24] = (byte[])var10000[0];
      if (Oo0o00000O00 == null) {
         var32[5] = new byte[32];
         ((byte[])var32[5])[17] = 93;
         ((byte[])var32[5])[12] = 8;
         ((byte[])var32[5])[9] = -125;
         ((byte[])var32[5])[2] = 0;
         ((byte[])var32[5])[18] = 42;
         ((byte[])var32[5])[27] = 71;
         ((byte[])var32[5])[8] = 0;
         ((byte[])var32[5])[6] = -117;
         ((byte[])var32[5])[20] = -85;
         ((byte[])var32[5])[28] = -35;
         ((byte[])var32[5])[0] = -103;
         ((byte[])var32[5])[7] = 111;
         ((byte[])var32[5])[31] = 99;
         ((byte[])var32[5])[26] = -105;
         ((byte[])var32[5])[30] = 67;
         ((byte[])var32[5])[29] = 102;
         ((byte[])var32[5])[25] = -45;
         ((byte[])var32[5])[19] = 38;
         ((byte[])var32[5])[16] = -2;
         ((byte[])var32[5])[24] = 15;
         ((byte[])var32[5])[13] = 87;
         ((byte[])var32[5])[10] = 64;
         ((byte[])var32[5])[5] = -61;
         ((byte[])var32[5])[22] = 51;
         ((byte[])var32[5])[3] = 5;
         ((byte[])var32[5])[11] = 63;
         ((byte[])var32[5])[4] = -77;
         ((byte[])var32[5])[14] = -125;
         ((byte[])var32[5])[21] = 119;
         ((byte[])var32[5])[23] = 103;
         ((byte[])var32[5])[1] = -112;
         ((byte[])var32[5])[15] = 41;
         var32[8] = new byte[((byte[])var32[24]).length + ((byte[])var32[5]).length];
         System.arraycopy((byte[])var32[24], 0, (byte[])var32[8], 0, ((byte[])var32[24]).length);
         System.arraycopy((byte[])var32[5], 0, (byte[])var32[8], ((byte[])var32[24]).length, ((byte[])var32[5]).length);
         String var41 = _obf_59[1];
         if (_obf_59[1] == null) {
            var32[28] = "蜇虧蘷螇蝧衧蟷蕗蝇蟇萇蘗蜗蝷薷蕇託蕗".toCharArray();
            long var34 = 0L;
            var33[4] = var34;

            while ((int)var33[4] < ((char[])var32[28]).length) {
               ((char[])var32[28])[(int)var33[4]] = (char)(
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
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          ((char[])var32[28])[(int)var33[4]] << 7
                                                                                             | ((char[])var32[28])[(int)var33[4]] >>> '\t'
                                                                                       )
                                                                                       - '삎'
                                                                                 )
                                                                              )
                                                                           )
                                                                           ^ 27447
                                                                     )
                                                                     >>> '\r'
                                                                  | (char)(
                                                                        (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          ((char[])var32[28])[(int)var33[4]] << 7
                                                                                             | ((char[])var32[28])[(int)var33[4]] >>> '\t'
                                                                                       )
                                                                                       - '삎'
                                                                                 )
                                                                              )
                                                                           )
                                                                           ^ 27447
                                                                     )
                                                                     << 3
                                                            )
                                                            ^ (int)var33[4]
                                                      )
                                                      << 7
                                                   | (char)(
                                                         (char)(
                                                               (char)(
                                                                        (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          ((char[])var32[28])[(int)var33[4]] << 7
                                                                                             | ((char[])var32[28])[(int)var33[4]] >>> '\t'
                                                                                       )
                                                                                       - '삎'
                                                                                 )
                                                                              )
                                                                           )
                                                                           ^ 27447
                                                                     )
                                                                     >>> '\r'
                                                                  | (char)(
                                                                        (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          ((char[])var32[28])[(int)var33[4]] << 7
                                                                                             | ((char[])var32[28])[(int)var33[4]] >>> '\t'
                                                                                       )
                                                                                       - '삎'
                                                                                 )
                                                                              )
                                                                           )
                                                                           ^ 27447
                                                                     )
                                                                     << 3
                                                            )
                                                            ^ (int)var33[4]
                                                      )
                                                      >>> '\t'
                                             )
                                          )
                                       )
                                    )
                                 )
                                 ^ '｟'
                           )
                           >>> 5
                        | (char)(
                              (char)(
                                    ~(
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
                                                                                          ((char[])var32[28])[(int)var33[4]] << 7
                                                                                             | ((char[])var32[28])[(int)var33[4]] >>> '\t'
                                                                                       )
                                                                                       - '삎'
                                                                                 )
                                                                              )
                                                                           )
                                                                           ^ 27447
                                                                     )
                                                                     >>> '\r'
                                                                  | (char)(
                                                                        (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          ((char[])var32[28])[(int)var33[4]] << 7
                                                                                             | ((char[])var32[28])[(int)var33[4]] >>> '\t'
                                                                                       )
                                                                                       - '삎'
                                                                                 )
                                                                              )
                                                                           )
                                                                           ^ 27447
                                                                     )
                                                                     << 3
                                                            )
                                                            ^ (int)var33[4]
                                                      )
                                                      << 7
                                                   | (char)(
                                                         (char)(
                                                               (char)(
                                                                        (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          ((char[])var32[28])[(int)var33[4]] << 7
                                                                                             | ((char[])var32[28])[(int)var33[4]] >>> '\t'
                                                                                       )
                                                                                       - '삎'
                                                                                 )
                                                                              )
                                                                           )
                                                                           ^ 27447
                                                                     )
                                                                     >>> '\r'
                                                                  | (char)(
                                                                        (char)(
                                                                              ~(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          ((char[])var32[28])[(int)var33[4]] << 7
                                                                                             | ((char[])var32[28])[(int)var33[4]] >>> '\t'
                                                                                       )
                                                                                       - '삎'
                                                                                 )
                                                                              )
                                                                           )
                                                                           ^ 27447
                                                                     )
                                                                     << 3
                                                            )
                                                            ^ (int)var33[4]
                                                      )
                                                      >>> '\t'
                                             )
                                          )
                                       )
                                    )
                                 )
                                 ^ '｟'
                           )
                           << 11
                  )
               );
               var34 = (long)((int)var33[4] + 1);
               var33[4] = var34;
            }

            var41 = _obf_59[1] = new String((char[])var32[28]);
         }

         var32[16] = SecretKeyFactory.getInstance(var41);
         var32[7] = new byte[16];
         ((byte[])var32[7])[2] = -82;
         ((byte[])var32[7])[4] = -15;
         ((byte[])var32[7])[1] = -7;
         ((byte[])var32[7])[15] = -51;
         ((byte[])var32[7])[6] = -17;
         ((byte[])var32[7])[12] = 8;
         ((byte[])var32[7])[10] = 17;
         ((byte[])var32[7])[8] = -102;
         ((byte[])var32[7])[14] = -10;
         ((byte[])var32[7])[7] = -49;
         ((byte[])var32[7])[13] = 48;
         ((byte[])var32[7])[5] = -68;
         ((byte[])var32[7])[9] = -92;
         ((byte[])var32[7])[0] = 27;
         ((byte[])var32[7])[3] = 22;
         ((byte[])var32[7])[11] = 119;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var32[8], StandardCharsets.UTF_8).toCharArray(), (byte[])var32[7], 2, 256);
         var32[26] = ((SecretKeyFactory)var32[16]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var32[26];
         String var10003 = _obf_59[2];
         if (_obf_59[2] == null) {
            var32[28] = "ꈙ鱙ꐙ".toCharArray();
            long var37 = 0L;
            var33[4] = var37;

            while ((int)var33[4] < ((char[])var32[28]).length) {
               ((char[])var32[28])[(int)var33[4]] = (char)(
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
                                                                           -(
                                                                              (char)(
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
                                                                                                                                    ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          << 6
                                                                                                                                       | ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          >>> '\n'
                                                                                                                                 )
                                                                                                                                 + (int)var33[4]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ^ (int)var33[4]
                                                                                                               )
                                                                                                               >>> 7
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              (char)(
                                                                                                                                    ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          << 6
                                                                                                                                       | ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          >>> '\n'
                                                                                                                                 )
                                                                                                                                 + (int)var33[4]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ^ (int)var33[4]
                                                                                                               )
                                                                                                               << '\t'
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + 9939
                                                                                          )
                                                                                          - (int)var33[4]
                                                                                    )
                                                                                    + (int)var33[4]
                                                                              )
                                                                           )
                                                                        )
                                                                        << 7
                                                                     | (char)(
                                                                           -(
                                                                              (char)(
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
                                                                                                                                    ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          << 6
                                                                                                                                       | ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          >>> '\n'
                                                                                                                                 )
                                                                                                                                 + (int)var33[4]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ^ (int)var33[4]
                                                                                                               )
                                                                                                               >>> 7
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              (char)(
                                                                                                                                    ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          << 6
                                                                                                                                       | ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          >>> '\n'
                                                                                                                                 )
                                                                                                                                 + (int)var33[4]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ^ (int)var33[4]
                                                                                                               )
                                                                                                               << '\t'
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + 9939
                                                                                          )
                                                                                          - (int)var33[4]
                                                                                    )
                                                                                    + (int)var33[4]
                                                                              )
                                                                           )
                                                                        )
                                                                        >>> '\t'
                                                               )
                                                               + (int)var33[4]
                                                         )
                                                      )
                                                   )
                                                   >>> '\f'
                                                | (char)(
                                                      ~(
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
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              (char)(
                                                                                                                                    ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          << 6
                                                                                                                                       | ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          >>> '\n'
                                                                                                                                 )
                                                                                                                                 + (int)var33[4]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ^ (int)var33[4]
                                                                                                               )
                                                                                                               >>> 7
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              (char)(
                                                                                                                                    ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          << 6
                                                                                                                                       | ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          >>> '\n'
                                                                                                                                 )
                                                                                                                                 + (int)var33[4]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ^ (int)var33[4]
                                                                                                               )
                                                                                                               << '\t'
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + 9939
                                                                                          )
                                                                                          - (int)var33[4]
                                                                                    )
                                                                                    + (int)var33[4]
                                                                              )
                                                                           )
                                                                        )
                                                                        << 7
                                                                     | (char)(
                                                                           -(
                                                                              (char)(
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
                                                                                                                                    ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          << 6
                                                                                                                                       | ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          >>> '\n'
                                                                                                                                 )
                                                                                                                                 + (int)var33[4]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ^ (int)var33[4]
                                                                                                               )
                                                                                                               >>> 7
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              (char)(
                                                                                                                                    ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          << 6
                                                                                                                                       | ((char[])var32[28])[(int)var33[4]]
                                                                                                                                          >>> '\n'
                                                                                                                                 )
                                                                                                                                 + (int)var33[4]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     ^ (int)var33[4]
                                                                                                               )
                                                                                                               << '\t'
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                + 9939
                                                                                          )
                                                                                          - (int)var33[4]
                                                                                    )
                                                                                    + (int)var33[4]
                                                                              )
                                                                           )
                                                                        )
                                                                        >>> '\t'
                                                               )
                                                               + (int)var33[4]
                                                         )
                                                      )
                                                   )
                                                   << 4
                                          )
                                          + (int)var33[4]
                                    )
                                    + (int)var33[4]
                              )
                              + (int)var33[4]
                        )
                     )
                  )
               );
               var37 = (long)((int)var33[4] + 1);
               var33[4] = var37;
            }

            var10003 = _obf_59[2] = new String((char[])var32[28]);
         }

         SecretKeySpec var42 = new SecretKeySpec(var10002, var10003);
         Oo0o00000O00 = var42;
      }

      var32[15] = Base64.getDecoder().decode(var1);
      var32[21] = Arrays.copyOfRange((byte[])var32[15], 0, 16);
      var32[25] = Arrays.copyOfRange((byte[])var32[15], 16, ((byte[])var32[15]).length);
      String var43 = _obf_59[3];
      if (_obf_59[3] == null) {
         var32[28] = "\uf600\uf5f7\uf590\uf583\uf59a\uf594\uf594\uf587\uf5e9\uf5e1\uf5a8\uf5ef\uf598\uf5e6\uf5f2\uf5fc\uf5e5\uf5fb\uf5fd\uf5fb".toCharArray();
         long var39 = 0L;
         var33[4] = var39;

         while ((int)var33[4] < ((char[])var32[28]).length) {
            ((char[])var32[28])[(int)var33[4]] = (char)(
               (char)(
                  (char)(
                        (char)(
                                 (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)((char)(-((char)((char)(-((char[])var32[28])[(int)var33[4]]) ^ 'Ｘ'))) ^ (int)var33[4])
                                                               - 28069
                                                         )
                                                         - (int)var33[4]
                                                   )
                                                   - '텑'
                                             )
                                             ^ '쮓'
                                       )
                                       << 11
                                    | (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)((char)(-((char)((char)(-((char[])var32[28])[(int)var33[4]]) ^ 'Ｘ'))) ^ (int)var33[4])
                                                               - 28069
                                                         )
                                                         - (int)var33[4]
                                                   )
                                                   - '텑'
                                             )
                                             ^ '쮓'
                                       )
                                       >>> 5
                              )
                              << 5
                           | (char)(
                                 (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)((char)(-((char)((char)(-((char[])var32[28])[(int)var33[4]]) ^ 'Ｘ'))) ^ (int)var33[4])
                                                               - 28069
                                                         )
                                                         - (int)var33[4]
                                                   )
                                                   - '텑'
                                             )
                                             ^ '쮓'
                                       )
                                       << 11
                                    | (char)(
                                          (char)(
                                                (char)(
                                                      (char)(
                                                            (char)((char)(-((char)((char)(-((char[])var32[28])[(int)var33[4]]) ^ 'Ｘ'))) ^ (int)var33[4])
                                                               - 28069
                                                         )
                                                         - (int)var33[4]
                                                   )
                                                   - '텑'
                                             )
                                             ^ '쮓'
                                       )
                                       >>> 5
                              )
                              >>> 11
                     )
                     + (int)var33[4]
               )
            );
            var39 = (long)((int)var33[4] + 1);
            var33[4] = var39;
         }

         var43 = _obf_59[3] = new String((char[])var32[28]);
      }

      var32[0] = Cipher.getInstance(var43);
      ((Cipher)var32[0]).init(2, (SecretKey)Oo0o00000O00, new IvParameterSpec((byte[])var32[21]));
      var32[22] = ((Cipher)var32[0]).doFinal((byte[])var32[25]);
      return oO00O0OO0ooO[var0] = new String((byte[])var32[22], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @Override
   public String getReason() {
      return "hostsfile";
   }

   static {
      Object[] var22 = new Object[22];
      long[] var23 = new long[22];
      long var24 = -6216453613150586862L;
      var23[2] = var24;
      var24 = var23[2] ^ ((long)0 ^ var23[2]) & 4294967295L;
      var23[2] = var24;
      String var10000 = oO00O0OO0ooO[0];
      if (oO00O0OO0ooO[0] == null) {
         String var10001 = _obf_59[0];
         if (_obf_59[0] == null) {
            var22[17] = "Ӈ䒷쒅첇쑶푤呑\udc56쐷搔\ue41d氘\ue7ed\uf7ca\uf7e8ﾸ螼ގ螂输蝺靡\u1758ὔܬ✀✜꼍ꛭ㛊㛓뻜蚃욆䚻칄왇噒噇幮옋\ue63c昧測\ue5da\uf5dc痪緢藰ֹ֕චՓ镠镲ᵤպꔚ┧괸Ⓛ듘䂇샷\u0081죐僒탃\ue035堓怏\ue007聼桜灘灄ΰ箤莙莀莑诀Ꮛ鏐⏑ᬌ⌳⌗썻⭍덈㍟䍙㪻䊌슐˄䫅勮刜戍\uda2d戠打ȩ橤牿熕ƒ禹膷臑臞觐ᇓᇱꄗ餀ℨ⅁셅\ua95cㅣ녳䂘㢊㲺䓏ﰤ밪찁㓲峫곞\udcd3ⓗ粿鲭\uec83\u1771粉轹ｐ\u074cｓ（輙矯ῧ\ueffb\u1ff1柕㾭\udf8d⾉噱빼칈㹘왑縜븊츴똯廋⻑廇⚖ﺝẛ溿ᕀ"
               .toCharArray();
            var24 = 0L;
            var23[1] = var24;

            while ((int)var23[1] < ((char[])var22[17]).length) {
               ((char[])var22[17])[(int)var23[1]] = (char)(
                  (char)(
                     ~(
                        (char)(
                           (char)(
                                    (char)(
                                          (char)(
                                                ~(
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
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  << '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  >>> 7
                                                                                                         )
                                                                                                         - '쩟'
                                                                                                   )
                                                                                                   ^ (int)var23[1]
                                                                                             )
                                                                                             >>> '\n'
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  << '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  >>> 7
                                                                                                         )
                                                                                                         - '쩟'
                                                                                                   )
                                                                                                   ^ (int)var23[1]
                                                                                             )
                                                                                             << 6
                                                                                    )
                                                                                    - (int)var23[1]
                                                                              )
                                                                           )
                                                                        )
                                                                        - 20051
                                                                  )
                                                                  >>> 5
                                                               | (char)(
                                                                     (char)(
                                                                           ~(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  << '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  >>> 7
                                                                                                         )
                                                                                                         - '쩟'
                                                                                                   )
                                                                                                   ^ (int)var23[1]
                                                                                             )
                                                                                             >>> '\n'
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  << '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  >>> 7
                                                                                                         )
                                                                                                         - '쩟'
                                                                                                   )
                                                                                                   ^ (int)var23[1]
                                                                                             )
                                                                                             << 6
                                                                                    )
                                                                                    - (int)var23[1]
                                                                              )
                                                                           )
                                                                        )
                                                                        - 20051
                                                                  )
                                                                  << 11
                                                         )
                                                         ^ 16399
                                                   )
                                                )
                                             )
                                             ^ (int)var23[1]
                                       )
                                       - (int)var23[1]
                                 )
                                 << '\n'
                              | (char)(
                                    (char)(
                                          (char)(
                                                ~(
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
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  << '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  >>> 7
                                                                                                         )
                                                                                                         - '쩟'
                                                                                                   )
                                                                                                   ^ (int)var23[1]
                                                                                             )
                                                                                             >>> '\n'
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  << '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  >>> 7
                                                                                                         )
                                                                                                         - '쩟'
                                                                                                   )
                                                                                                   ^ (int)var23[1]
                                                                                             )
                                                                                             << 6
                                                                                    )
                                                                                    - (int)var23[1]
                                                                              )
                                                                           )
                                                                        )
                                                                        - 20051
                                                                  )
                                                                  >>> 5
                                                               | (char)(
                                                                     (char)(
                                                                           ~(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  << '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  >>> 7
                                                                                                         )
                                                                                                         - '쩟'
                                                                                                   )
                                                                                                   ^ (int)var23[1]
                                                                                             )
                                                                                             >>> '\n'
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  << '\t'
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           >>> 3
                                                                                                                        | (char)(
                                                                                                                              -(
                                                                                                                                 (char)(
                                                                                                                                    ((char[])var22[17])[(int)var23[1]]
                                                                                                                                       ^ (int)var23[1]
                                                                                                                                 )
                                                                                                                              )
                                                                                                                           )
                                                                                                                           << '\r'
                                                                                                                  )
                                                                                                                  >>> 7
                                                                                                         )
                                                                                                         - '쩟'
                                                                                                   )
                                                                                                   ^ (int)var23[1]
                                                                                             )
                                                                                             << 6
                                                                                    )
                                                                                    - (int)var23[1]
                                                                              )
                                                                           )
                                                                        )
                                                                        - 20051
                                                                  )
                                                                  << 11
                                                         )
                                                         ^ 16399
                                                   )
                                                )
                                             )
                                             ^ (int)var23[1]
                                       )
                                       - (int)var23[1]
                                 )
                                 >>> 6
                        )
                     )
                  )
               );
               var24 = (long)((int)var23[1] + 1);
               var23[1] = var24;
            }

            var10001 = _obf_59[0] = new String((char[])var22[17]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var22[11] = var10000.toCharArray();
      var24 = 2255021961719531651L;
      var23[20] = var24;
      var24 = var23[20] ^ ((long)98 << 32 ^ var23[20]) & -4294967296L;
      var23[20] = var24;
      var24 = var23[2] ^ (0L ^ var23[2]) & -4294967296L;
      var23[2] = var24;

      while ((int)(var23[2] >>> 32) < (int)(var23[20] >>> 32)) {
         char[] var43 = (char[])var22[11];
         int var47 = (int)(var23[2] >>> 32);
         var24 = var23[2] + 4294967296L;
         var23[2] = var24;
         char var44 = var43[var47];
         var24 = -7924332156160314386L;
         var23[13] = var24;
         var24 = var23[13] ^ ((long)var44 ^ var23[13]) & 4294967295L;
         var23[13] = var24;
         char[] var45 = (char[])var22[11];
         var47 = (int)(var23[2] >>> 32);
         var24 = var23[2] + 4294967296L;
         var23[2] = var24;
         char var46 = var45[var47];
         var24 = -925975651562913059L;
         var23[12] = var24;
         var24 = var23[12] ^ ((long)var46 ^ var23[12]) & 4294967295L;
         var23[12] = var24;
         var24 = var23[13] ^ ((long)((int)var23[13] << 16 | (int)var23[12]) << 32 ^ var23[13]) & -4294967296L;
         var23[13] = var24;
         var22[10] = new char[(int)(var23[13] >>> 32)];
         var24 = var23[12] ^ (0L ^ var23[12]) & -4294967296L;
         var23[12] = var24;

         while ((int)(var23[12] >>> ~-33) < (int)(var23[13] >>> 32)) {
            ((char[])var22[10])[(int)(var23[12] >>> 32)] = ((char[])var22[11])[(int)(var23[2] >>> 32) + (int)(var23[12] >>> 32)];
            var24 = var23[12] + 4294967296L;
            var23[12] = var24;
         }

         var47 = (int)var23[2];
         var24 = var23[2] ^ (var23[2] ^ var23[2] + 1L) & 4294967295L;
         var23[2] = var24;
         o0Oo000O0oO[var47] = new String((char[])var22[10]);
         var24 = var23[2] ^ ((long)((int)(var23[2] >>> 32) + (int)(var23[13] >>> 32)) << 32 ^ var23[2]) & -4294967296L;
         var23[2] = var24;
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
