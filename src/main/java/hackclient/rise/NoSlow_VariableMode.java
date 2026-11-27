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
import net.minecraft.item.ai;

public class NoSlow_VariableMode extends aks<NoSlowModule> {
   public static Object[] o0Oo000O0oO = new Object[1];
   public static Object Oo0o00000O00;
   public NumberValue Qd = new NumberValue("Multiplier", this, 0.8, 0.2, 1, 0.05);
   @EventLink
   public dk<Event_en> Qe = this::e;
   public static String[] _obf_48 = new String[4];
   public static Object[] _obf_49;
   public static String[] oO00O0OO0ooO = new String[1];
   private static int ooo00oo0Ooo0;
   private static boolean o0o000o0O0o0;

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var30 = new Object[28];
      long[] var31 = new long[28];
      Object[] var10000 = _obf_49;
      if (_obf_49 == null) {
         var10000 = _obf_49 = new Object[1];
         var30[4] = new byte[16];
         ((byte[])var30[4])[5] = -29;
         ((byte[])var30[4])[6] = -45;
         ((byte[])var30[4])[10] = 18;
         ((byte[])var30[4])[12] = -30;
         ((byte[])var30[4])[14] = -41;
         ((byte[])var30[4])[2] = 36;
         ((byte[])var30[4])[9] = 73;
         ((byte[])var30[4])[0] = -28;
         ((byte[])var30[4])[13] = -117;
         ((byte[])var30[4])[15] = -70;
         ((byte[])var30[4])[8] = -47;
         ((byte[])var30[4])[1] = -108;
         ((byte[])var30[4])[4] = 102;
         ((byte[])var30[4])[11] = -13;
         ((byte[])var30[4])[7] = -60;
         ((byte[])var30[4])[3] = 84;
         var10000[0] = (byte[])var30[4];
      }

      var30[7] = (byte[])var10000[0];
      if (Oo0o00000O00 == null) {
         var30[8] = new byte[32];
         ((byte[])var30[8])[28] = -76;
         ((byte[])var30[8])[25] = 126;
         ((byte[])var30[8])[14] = 76;
         ((byte[])var30[8])[18] = 10;
         ((byte[])var30[8])[15] = 82;
         ((byte[])var30[8])[2] = 105;
         ((byte[])var30[8])[7] = -120;
         ((byte[])var30[8])[20] = -60;
         ((byte[])var30[8])[13] = -88;
         ((byte[])var30[8])[29] = 12;
         ((byte[])var30[8])[24] = -74;
         ((byte[])var30[8])[9] = 67;
         ((byte[])var30[8])[22] = -31;
         ((byte[])var30[8])[10] = 22;
         ((byte[])var30[8])[12] = -62;
         ((byte[])var30[8])[26] = 60;
         ((byte[])var30[8])[1] = -101;
         ((byte[])var30[8])[11] = -72;
         ((byte[])var30[8])[8] = -49;
         ((byte[])var30[8])[30] = 71;
         ((byte[])var30[8])[17] = -1;
         ((byte[])var30[8])[3] = -34;
         ((byte[])var30[8])[21] = -2;
         ((byte[])var30[8])[31] = -102;
         ((byte[])var30[8])[0] = 17;
         ((byte[])var30[8])[16] = 0;
         ((byte[])var30[8])[27] = -100;
         ((byte[])var30[8])[23] = -12;
         ((byte[])var30[8])[19] = 50;
         ((byte[])var30[8])[5] = 99;
         ((byte[])var30[8])[4] = 23;
         ((byte[])var30[8])[6] = -5;
         var30[21] = new byte[((byte[])var30[7]).length + ((byte[])var30[8]).length];
         System.arraycopy((byte[])var30[7], 0, (byte[])var30[21], 0, ((byte[])var30[7]).length);
         System.arraycopy((byte[])var30[8], 0, (byte[])var30[21], ((byte[])var30[7]).length, ((byte[])var30[8]).length);
         String var39 = _obf_48[1];
         if (_obf_48[1] == null) {
            var30[9] = "䬿䭊䭆䭊䭅䮞䬾䭡䭋䭬䭉䭡䭪䭩䬲䬺䬞䮯".toCharArray();
            long var32 = 0L;
            var31[18] = var32;

            while ((int)var31[18] < ((char[])var30[9]).length) {
               ((char[])var30[9])[(int)var31[18]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                             (char)(
                                                   (char)(~((char)((char)((char)(((char[])var30[9])[(int)var31[18]] - 31745) + (int)var31[18]) + 26366))) + 'ꬱ'
                                                )
                                                - (int)var31[18]
                                          )
                                          ^ (int)var31[18]
                                    )
                                    + (int)var31[18]
                              )
                              ^ (int)var31[18]
                        )
                        ^ 29860
                  )
               );
               var32 = (long)((int)var31[18] + 1);
               var31[18] = var32;
            }

            var39 = _obf_48[1] = new String((char[])var30[9]);
         }

         var30[12] = SecretKeyFactory.getInstance(var39);
         var30[25] = new byte[16];
         ((byte[])var30[25])[0] = 9;
         ((byte[])var30[25])[11] = 30;
         ((byte[])var30[25])[14] = 52;
         ((byte[])var30[25])[8] = -103;
         ((byte[])var30[25])[3] = -37;
         ((byte[])var30[25])[6] = -29;
         ((byte[])var30[25])[13] = 58;
         ((byte[])var30[25])[2] = -3;
         ((byte[])var30[25])[4] = -125;
         ((byte[])var30[25])[7] = 37;
         ((byte[])var30[25])[1] = -20;
         ((byte[])var30[25])[12] = 11;
         ((byte[])var30[25])[15] = -97;
         ((byte[])var30[25])[10] = 55;
         ((byte[])var30[25])[9] = -128;
         ((byte[])var30[25])[5] = -9;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var30[21], StandardCharsets.UTF_8).toCharArray(), (byte[])var30[25], 19, 256);
         var30[3] = ((SecretKeyFactory)var30[12]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var30[3];
         String var10003 = _obf_48[2];
         if (_obf_48[2] == null) {
            var30[9] = "㏩Ϫ㏪".toCharArray();
            long var35 = 0L;
            var31[18] = var35;

            while ((int)var31[18] < ((char[])var30[9]).length) {
               ((char[])var30[9])[(int)var31[18]] = (char)(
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
                                                                                                                                    ((char[])var30[9])[(int)var31[18]]
                                                                                                                                       + '목'
                                                                                                                                 )
                                                                                                                                 + 19037
                                                                                                                           )
                                                                                                                           + (int)var31[18]
                                                                                                                     )
                                                                                                                     - (int)var31[18]
                                                                                                               )
                                                                                                               - (int)var31[18]
                                                                                                         )
                                                                                                         << 4
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    ((char[])var30[9])[(int)var31[18]]
                                                                                                                                       + '목'
                                                                                                                                 )
                                                                                                                                 + 19037
                                                                                                                           )
                                                                                                                           + (int)var31[18]
                                                                                                                     )
                                                                                                                     - (int)var31[18]
                                                                                                               )
                                                                                                               - (int)var31[18]
                                                                                                         )
                                                                                                         >>> '\f'
                                                                                                )
                                                                                                - 2604
                                                                                          )
                                                                                          - (int)var31[18]
                                                                                    )
                                                                                    - 'ﱐ'
                                                                              )
                                                                              + (int)var31[18]
                                                                        )
                                                                     )
                                                                  )
                                                                  + '鎛'
                                                            )
                                                         )
                                                      )
                                                      - 998
                                                )
                                                - '\uf139'
                                          )
                                       )
                                    )
                                    - (int)var31[18]
                              )
                              + (int)var31[18]
                        )
                        + (int)var31[18]
                  )
               );
               var35 = (long)((int)var31[18] + 1);
               var31[18] = var35;
            }

            var10003 = _obf_48[2] = new String((char[])var30[9]);
         }

         SecretKeySpec var40 = new SecretKeySpec(var10002, var10003);
         Oo0o00000O00 = var40;
      }

      var30[14] = Base64.getDecoder().decode(var1);
      var30[1] = Arrays.copyOfRange((byte[])var30[14], 0, 16);
      var30[2] = Arrays.copyOfRange((byte[])var30[14], 16, ((byte[])var30[14]).length);
      String var41 = _obf_48[3];
      if (_obf_48[3] == null) {
         var30[9] = "矑漱䕑ㆱ圑休⛑ᄱ듰군虐琰韐葐成妐\uf170\ue8b0쿰뢰".toCharArray();
         long var37 = 0L;
         var31[18] = var37;

         while ((int)var31[18] < ((char[])var30[9]).length) {
            ((char[])var30[9])[(int)var31[18]] = (char)(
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
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       >>> '\f'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       << 4
                                                                              )
                                                                              << 3
                                                                           | (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       >>> '\f'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       << 4
                                                                              )
                                                                              >>> '\r'
                                                                     )
                                                                     + (int)var31[18]
                                                               )
                                                               >>> 15
                                                            | (char)(
                                                                  (char)(
                                                                        (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       >>> '\f'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       << 4
                                                                              )
                                                                              << 3
                                                                           | (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       >>> '\f'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       << 4
                                                                              )
                                                                              >>> '\r'
                                                                     )
                                                                     + (int)var31[18]
                                                               )
                                                               << 1
                                                      )
                                                   )
                                                )
                                                - 14081
                                          )
                                          ^ (int)var31[18]
                                    )
                                    << 6
                                 | (char)(
                                       (char)(
                                             (char)(
                                                   -(
                                                      (char)(
                                                         (char)(
                                                                  (char)(
                                                                        (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       >>> '\f'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       << 4
                                                                              )
                                                                              << 3
                                                                           | (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       >>> '\f'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       << 4
                                                                              )
                                                                              >>> '\r'
                                                                     )
                                                                     + (int)var31[18]
                                                               )
                                                               >>> 15
                                                            | (char)(
                                                                  (char)(
                                                                        (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       >>> '\f'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       << 4
                                                                              )
                                                                              << 3
                                                                           | (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       >>> '\f'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            << '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var30[9])[(int)var31[18]]
                                                                                                                           >>> '\f'
                                                                                                                        | ((char[])var30[9])[(int)var31[18]]
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - '앲'
                                                                                                            )
                                                                                                            >>> 7
                                                                                                   )
                                                                                                   - (int)var31[18]
                                                                                             )
                                                                                             + (int)var31[18]
                                                                                       )
                                                                                       << 4
                                                                              )
                                                                              >>> '\r'
                                                                     )
                                                                     + (int)var31[18]
                                                               )
                                                               << 1
                                                      )
                                                   )
                                                )
                                                - 14081
                                          )
                                          ^ (int)var31[18]
                                    )
                                    >>> '\n'
                           )
                           + '錫'
                     )
                     - (int)var31[18]
               )
            );
            var37 = (long)((int)var31[18] + 1);
            var31[18] = var37;
         }

         var41 = _obf_48[3] = new String((char[])var30[9]);
      }

      var30[27] = Cipher.getInstance(var41);
      ((Cipher)var30[27]).init(2, (SecretKey)Oo0o00000O00, new IvParameterSpec((byte[])var30[1]));
      var30[0] = ((Cipher)var30[27]).doFinal((byte[])var30[2]);
      return oO00O0OO0ooO[var0] = new String((byte[])var30[0], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   static {
      Object[] var23 = new Object[23];
      long[] var24 = new long[23];
      long var25 = -1572795413813995208L;
      var24[2] = var25;
      var25 = var24[2] ^ ((long)0 << ((536870875 | -289 << 29) ^ -5) ^ var24[2]) & -4294967296L;
      var24[2] = var25;
      String var10000 = oO00O0OO0ooO[0];
      if (oO00O0OO0ooO[0] == null) {
         String var10001 = _obf_48[0];
         if (_obf_48[0] == null) {
            var23[0] = "圮坵堀埇姒噉夬圛娖啭喸吗嬂孩各宛属匕吀岇劊就崬剻彞儕忠冏幺弱偬倻准傥彨兏债僑凤幓取刍午升".toCharArray();
            var25 = 0L;
            var24[1] = var25;

            while ((int)var24[1] < ((char[])var23[0]).length) {
               ((char[])var23[0])[(int)var24[1]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                    (char)(
                                          ~(
                                             (char)(
                                                (char)(
                                                      -(
                                                         (char)(
                                                            -(
                                                               (char)(
                                                                  -(
                                                                     (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                             (char)((char)(-((char[])var23[0])[(int)var24[1]]) ^ (int)var24[1])
                                                                                                   << '\n'
                                                                                                | (char)(
                                                                                                      (char)(-((char[])var23[0])[(int)var24[1]])
                                                                                                         ^ (int)var24[1]
                                                                                                   )
                                                                                                   >>> 6
                                                                                          )
                                                                                       )
                                                                                       + (int)var24[1]
                                                                                 )
                                                                                 - (int)var24[1]
                                                                           )
                                                                           ^ (int)var24[1]
                                                                     )
                                                                  )
                                                               )
                                                            )
                                                         )
                                                      )
                                                   )
                                                   - 'ꛌ'
                                             )
                                          )
                                       )
                                       + 20126
                                 )
                                 << 3
                              | (char)(
                                    (char)(
                                          ~(
                                             (char)(
                                                (char)(
                                                      -(
                                                         (char)(
                                                            -(
                                                               (char)(
                                                                  -(
                                                                     (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                             (char)((char)(-((char[])var23[0])[(int)var24[1]]) ^ (int)var24[1])
                                                                                                   << '\n'
                                                                                                | (char)(
                                                                                                      (char)(-((char[])var23[0])[(int)var24[1]])
                                                                                                         ^ (int)var24[1]
                                                                                                   )
                                                                                                   >>> 6
                                                                                          )
                                                                                       )
                                                                                       + (int)var24[1]
                                                                                 )
                                                                                 - (int)var24[1]
                                                                           )
                                                                           ^ (int)var24[1]
                                                                     )
                                                                  )
                                                               )
                                                            )
                                                         )
                                                      )
                                                   )
                                                   - 'ꛌ'
                                             )
                                          )
                                       )
                                       + 20126
                                 )
                                 >>> '\r'
                        )
                        + (int)var24[1]
                  )
               );
               var25 = (long)((int)var24[1] + 1);
               var24[1] = var25;
            }

            var10001 = _obf_48[0] = new String((char[])var23[0]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var23[7] = var10000.toCharArray();
      var25 = 5940882515635363384L;
      var24[14] = var25;
      var25 = var24[14] ^ ((long)12 ^ var24[14]) & 4294967295L;
      var24[14] = var25;
      var25 = var24[2] ^ (0L ^ var24[2]) & 4294967295L;
      var24[2] = var25;

      while ((int)var24[2] < (int)var24[14]) {
         char[] var44 = (char[])var23[7];
         int var48 = (int)var24[2];
         var25 = var24[2] ^ (var24[2] ^ var24[2] + 1L) & 4294967295L;
         var24[2] = var25;
         var25 = var24[14] ^ ((long)var44[var48] << 32 ^ var24[14]) & -4294967296L;
         var24[14] = var25;
         char[] var45 = (char[])var23[7];
         var48 = (int)var24[2];
         var25 = var24[2] ^ (var24[2] ^ var24[2] + 1L) & 4294967295L;
         var24[2] = var25;
         char var46 = var45[var48];
         var25 = -100221092153778043L;
         var24[15] = var25;
         var25 = var24[15] ^ ((long)var46 << 32 ^ var24[15]) & -4294967296L;
         var24[15] = var25;
         int var47 = (int)(var24[14] >>> 32) << 16 | (int)(var24[15] >>> 32);
         var25 = -3468498611025944390L;
         var24[18] = var25;
         var25 = var24[18] ^ ((long)var47 ^ var24[18]) & 4294967295L;
         var24[18] = var25;
         var23[10] = new char[(int)var24[18]];
         var25 = var24[18] ^ (0L ^ var24[18]) & -4294967296L;
         var24[18] = var25;

         while ((int)(var24[18] >>> 32) < (int)var24[18]) {
            ((char[])var23[10])[(int)(var24[18] >>> 32)] = ((char[])var23[7])[(int)var24[2] + (int)(var24[18] >>> 32)];
            var25 = var24[18] + 4294967296L;
            var24[18] = var25;
         }

         var48 = (int)(var24[2] >>> 32);
         var25 = var24[2] + 4294967296L;
         var24[2] = var25;
         o0Oo000O0oO[var48] = new String((char[])var23[10]);
         var25 = var24[2] ^ ((long)((int)var24[2] + (int)var24[18]) ^ var24[2]) & 4294967295L;
         var24[2] = var25;
      }
   }

   public NoSlow_VariableMode(String var1, NoSlowModule var2) {
      super(var1, var2);
   }

   public void e(Event_en var1) {
      if (this.xk().DQ.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.bg) {
         var1.setForwardMultiplier(this.Qd.xq().floatValue());
         var1.setStrafeMultiplier(this.Qd.xq().floatValue());
      }

      if (this.xk().DR.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.by) {
         var1.setForwardMultiplier(this.Qd.xq().floatValue());
         var1.setStrafeMultiplier(this.Qd.xq().floatValue());
      }

      if (this.xk().DS.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof net.minecraft.item.cp) {
         var1.setForwardMultiplier(this.Qd.xq().floatValue());
         var1.setStrafeMultiplier(this.Qd.xq().floatValue());
      }

      if (this.xk().DT.xq() && aHu.bki.isUsingItem() && aHu.bki.VW().bP() instanceof ai) {
         var1.setForwardMultiplier(this.Qd.xq().floatValue());
         var1.setStrafeMultiplier(this.Qd.xq().floatValue());
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
