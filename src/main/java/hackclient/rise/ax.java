package hackclient.rise;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.network.Packet;

public class ax extends am {
   public static Object oO00O0OO0ooO;
   public static Object[] _obf_7 = new Object[2];
   public static boolean cr;
   public static Object[] Oo0o00000O00;
   public static String cs;
   public static String[] _obf_8 = new String[1];
   @EventLink
   public dk<ej> ct;
   @EventLink
   public dk<ChatInputEvent> cv;
   public Pattern cq;
   public static String o0Oo000O0oO;
   public static String[] O0OoOO0OOOOO = new String[4];
   @EventLink
   public dk<Event_fi> cu;
   private static int o0o000o0O0o0;
   private static boolean oOo00Oo0OOo0;

   public void b(Event_fi var1) {
      Object[] var8 = new Object[6];
      var8[5] = var1.ds();
      if ((Packet)var8[5] instanceof net.minecraft.network.play.server.c) {
         if (!ahm.wh()) {
            return;
         }

         var8[1] = (net.minecraft.network.play.server.c)((Packet)var8[5]);
         var8[0] = ((net.minecraft.network.play.server.c)var8[1]).Ey().asc();
         var8[3] = this.cq.matcher((String)var8[0]);
         if (!((net.minecraft.network.play.server.c)var8[1]).isChat() && ((Matcher)var8[3]).find()) {
            cs = ((Matcher)var8[3]).group(1);
            if (!cr) {
               var1.cF();
            }

            cr = true;
         }
      }
   }

   static {
      Object[] var23 = new Object[23];
      long[] var24 = new long[23];
      long var25 = 2611332647733185974L;
      var24[0] = var25;
      var25 = var24[0] ^ ((long)0 << 32 ^ var24[0]) & -4294967296L;
      var24[0] = var25;
      String var10000 = _obf_8[0];
      if (_obf_8[0] == null) {
         String var10001 = O0OoOO0OOOOO[0];
         if (O0OoOO0OOOOO[0] == null) {
            var23[2] = "諬ꅬ饴늠ꤼ쇘맘톘쪤\ue2e4\ud924\uf140\ue9ecŸ兩ᆐ\u0af8⅐᧐㆘⧰䊤㦐典䥄懸委煋楛臯秓酯諃ꋳ髳녣ꥯ섧뫟톛짓\ue28f\udaf3\uf1df\ue913ķ樂ዳ৷⅛᥋㆓⧏䋯㪧功䪏憏妏焒楎臮秂醒".toCharArray();
            var25 = 0L;
            var24[15] = var25;

            while ((int)var24[15] < ((char[])var23[2]).length) {
               ((char[])var23[2])[(int)var24[15]] = (char)(
                  (char)(
                     (char)(
                              (char)(
                                    (char)(
                                          (char)(
                                                   ~(
                                                      (char)(
                                                         ~(
                                                            (char)(
                                                               (char)((char)((char)((char)(-((char)(-((char[])var23[2])[(int)var24[15]]))) + '\ue3ae')) - '좭')
                                                                  ^ 30036
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                >>> 11
                                             | (char)(
                                                   ~(
                                                      (char)(
                                                         ~(
                                                            (char)(
                                                               (char)((char)((char)((char)(-((char)(-((char[])var23[2])[(int)var24[15]]))) + '\ue3ae')) - '좭')
                                                                  ^ 30036
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                << 5
                                       )
                                       - 'ﲺ'
                                 )
                                 + (int)var24[15]
                           )
                           << '\t'
                        | (char)(
                              (char)(
                                    (char)(
                                          (char)(
                                                   ~(
                                                      (char)(
                                                         ~(
                                                            (char)(
                                                               (char)((char)((char)((char)(-((char)(-((char[])var23[2])[(int)var24[15]]))) + '\ue3ae')) - '좭')
                                                                  ^ 30036
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                >>> 11
                                             | (char)(
                                                   ~(
                                                      (char)(
                                                         ~(
                                                            (char)(
                                                               (char)((char)((char)((char)(-((char)(-((char[])var23[2])[(int)var24[15]]))) + '\ue3ae')) - '좭')
                                                                  ^ 30036
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                << 5
                                       )
                                       - 'ﲺ'
                                 )
                                 + (int)var24[15]
                           )
                           >>> 7
                  )
               );
               var25 = (long)((int)var24[15] + 1);
               var24[15] = var25;
            }

            var10001 = O0OoOO0OOOOO[0] = new String((char[])var23[2]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var23[8] = var10000.toCharArray();
      var25 = 777968023857070380L;
      var24[5] = var25;
      var25 = var24[5] ^ ((long)28 ^ var24[5]) & 4294967295L;
      var24[5] = var25;
      var25 = 4475623213900524583L;
      var24[17] = var25;
      var25 = var24[17] ^ ((long)0 ^ var24[17]) & 4294967295L;
      var24[17] = var25;

      while ((int)var24[17] < (int)var24[5]) {
         char[] var44 = (char[])var23[8];
         int var47 = (int)var24[17];
         var25 = var24[17] ^ (var24[17] ^ var24[17] + 1L) & 4294967295L;
         var24[17] = var25;
         var25 = var24[5] ^ ((long)var44[var47] << 32 ^ var24[5]) & -4294967296L;
         var24[5] = var25;
         char[] var45 = (char[])var23[8];
         var47 = (int)var24[17];
         var25 = var24[17] ^ (var24[17] ^ var24[17] + 1L) & 4294967295L;
         var24[17] = var25;
         var25 = var24[0] ^ ((long)var45[var47] ^ var24[0]) & 4294967295L;
         var24[0] = var25;
         int var46 = (int)(var24[5] >>> 32) << 16 | (int)var24[0];
         var25 = 311854155585685557L;
         var24[9] = var25;
         var25 = var24[9] ^ ((long)var46 << 32 ^ var24[9]) & -4294967296L;
         var24[9] = var25;
         var23[14] = new char[(int)(var24[9] >>> 32)];
         var25 = var24[17] ^ (0L ^ var24[17]) & -4294967296L;
         var24[17] = var25;

         while ((int)(var24[17] >>> 32) < (int)(var24[9] >>> 32)) {
            ((char[])var23[14])[(int)(var24[17] >>> 32)] = ((char[])var23[8])[(int)var24[17] + (int)(var24[17] >>> 32)];
            var25 = var24[17] + 4294967296L;
            var24[17] = var25;
         }

         var47 = (int)(var24[0] >>> 32);
         var25 = var24[0] + 4294967296L;
         var24[0] = var25;
         _obf_7[var47] = new String((char[])var23[14]);
         var25 = var24[17] ^ ((long)((int)var24[17] + (int)(var24[9] >>> 32)) ^ var24[17]) & 4294967295L;
         var24[17] = var25;
      }
   }

   public static void a(ej var0) {
      if (!cr && aHu.bki.aUE == 2 && ahm.wh()) {
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var28 = new Object[26];
      long[] var29 = new long[26];
      Object[] var10000 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10000 = Oo0o00000O00 = new Object[1];
         var28[11] = new byte[16];
         ((byte[])var28[11])[10] = -53;
         ((byte[])var28[11])[4] = -127;
         ((byte[])var28[11])[8] = 59;
         ((byte[])var28[11])[3] = -127;
         ((byte[])var28[11])[11] = 67;
         ((byte[])var28[11])[0] = -61;
         ((byte[])var28[11])[1] = -22;
         ((byte[])var28[11])[5] = -89;
         ((byte[])var28[11])[13] = -99;
         ((byte[])var28[11])[7] = 75;
         ((byte[])var28[11])[15] = -80;
         ((byte[])var28[11])[9] = 20;
         ((byte[])var28[11])[12] = 44;
         ((byte[])var28[11])[2] = -66;
         ((byte[])var28[11])[14] = 112;
         ((byte[])var28[11])[6] = -1;
         var10000[0] = (byte[])var28[11];
      }

      var28[25] = (byte[])var10000[0];
      if (oO00O0OO0ooO == null) {
         var28[2] = new byte[32];
         ((byte[])var28[2])[5] = -5;
         ((byte[])var28[2])[19] = 69;
         ((byte[])var28[2])[16] = -126;
         ((byte[])var28[2])[10] = -19;
         ((byte[])var28[2])[31] = 110;
         ((byte[])var28[2])[30] = 35;
         ((byte[])var28[2])[3] = 27;
         ((byte[])var28[2])[2] = -116;
         ((byte[])var28[2])[22] = 79;
         ((byte[])var28[2])[29] = -25;
         ((byte[])var28[2])[13] = -1;
         ((byte[])var28[2])[7] = -72;
         ((byte[])var28[2])[11] = 41;
         ((byte[])var28[2])[18] = -10;
         ((byte[])var28[2])[12] = -79;
         ((byte[])var28[2])[15] = 4;
         ((byte[])var28[2])[26] = 47;
         ((byte[])var28[2])[27] = -121;
         ((byte[])var28[2])[17] = 103;
         ((byte[])var28[2])[24] = 77;
         ((byte[])var28[2])[9] = -110;
         ((byte[])var28[2])[4] = -96;
         ((byte[])var28[2])[6] = -26;
         ((byte[])var28[2])[1] = -84;
         ((byte[])var28[2])[0] = -39;
         ((byte[])var28[2])[28] = 125;
         ((byte[])var28[2])[25] = 27;
         ((byte[])var28[2])[23] = 30;
         ((byte[])var28[2])[21] = 94;
         ((byte[])var28[2])[8] = 32;
         ((byte[])var28[2])[20] = -34;
         ((byte[])var28[2])[14] = -28;
         var28[22] = new byte[((byte[])var28[25]).length + ((byte[])var28[2]).length];
         System.arraycopy((byte[])var28[25], 0, (byte[])var28[22], 0, ((byte[])var28[25]).length);
         System.arraycopy((byte[])var28[2], 0, (byte[])var28[22], ((byte[])var28[25]).length, ((byte[])var28[2]).length);
         String var37 = O0OoOO0OOOOO[1];
         if (O0OoOO0OOOOO[1] == null) {
            var28[23] = "軋孊軱嬸字密軍蹜趣踒嬡跸躷躦嬥富尳宲".toCharArray();
            long var30 = 0L;
            var29[8] = var30;

            while ((int)var29[8] < ((char[])var28[23]).length) {
               ((char[])var28[23])[(int)var29[8]] = (char)(
                  (char)(
                     (char)(
                           -(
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
                                                                                          ~(
                                                                                             (char)(
                                                                                                ~((char)(((char[])var28[23])[(int)var29[8]] + (int)var29[8]))
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       - 23979
                                                                                 )
                                                                                 + 2182
                                                                           )
                                                                           ^ 6655
                                                                     )
                                                                     - '뒴'
                                                               )
                                                               - '范'
                                                         )
                                                         << '\r'
                                                      | (char)(
                                                            (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          ~(
                                                                                             (char)(
                                                                                                ~((char)(((char[])var28[23])[(int)var29[8]] + (int)var29[8]))
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       - 23979
                                                                                 )
                                                                                 + 2182
                                                                           )
                                                                           ^ 6655
                                                                     )
                                                                     - '뒴'
                                                               )
                                                               - '范'
                                                         )
                                                         >>> 3
                                                )
                                             )
                                          )
                                          ^ (int)var29[8]
                                    )
                                    - (int)var29[8]
                              )
                           )
                        )
                        - 23749
                  )
               );
               var30 = (long)((int)var29[8] + 1);
               var29[8] = var30;
            }

            var37 = O0OoOO0OOOOO[1] = new String((char[])var28[23]);
         }

         var28[13] = SecretKeyFactory.getInstance(var37);
         var28[17] = new byte[16];
         ((byte[])var28[17])[1] = -42;
         ((byte[])var28[17])[12] = 22;
         ((byte[])var28[17])[2] = -79;
         ((byte[])var28[17])[15] = 82;
         ((byte[])var28[17])[5] = 23;
         ((byte[])var28[17])[3] = -87;
         ((byte[])var28[17])[7] = 76;
         ((byte[])var28[17])[11] = 8;
         ((byte[])var28[17])[9] = 106;
         ((byte[])var28[17])[0] = 18;
         ((byte[])var28[17])[6] = 20;
         ((byte[])var28[17])[8] = -88;
         ((byte[])var28[17])[14] = 120;
         ((byte[])var28[17])[10] = 83;
         ((byte[])var28[17])[4] = 11;
         ((byte[])var28[17])[13] = 41;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var28[22], StandardCharsets.UTF_8).toCharArray(), (byte[])var28[17], 4, 256);
         var28[16] = ((SecretKeyFactory)var28[13]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var28[16];
         String var10003 = O0OoOO0OOOOO[2];
         if (O0OoOO0OOOOO[2] == null) {
            var28[23] = "ⰠⰠ갢".toCharArray();
            long var33 = 0L;
            var29[8] = var33;

            while ((int)var29[8] < ((char[])var28[23]).length) {
               ((char[])var28[23])[(int)var29[8]] = (char)(
                  (char)(
                     (char)(
                              (char)(
                                    -(
                                       (char)(
                                          -(
                                             (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  ~((char)((char)((char)(-((char)(((char[])var28[23])[(int)var29[8]] + 8967))) ^ '鼰') + 15664))
                                                               )
                                                               + '뾇'
                                                         )
                                                         ^ 21833
                                                   )
                                                   + 14572
                                             )
                                          )
                                       )
                                    )
                                 )
                                 + (int)var29[8]
                           )
                           >>> 14
                        | (char)(
                              (char)(
                                    -(
                                       (char)(
                                          -(
                                             (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  ~((char)((char)((char)(-((char)(((char[])var28[23])[(int)var29[8]] + 8967))) ^ '鼰') + 15664))
                                                               )
                                                               + '뾇'
                                                         )
                                                         ^ 21833
                                                   )
                                                   + 14572
                                             )
                                          )
                                       )
                                    )
                                 )
                                 + (int)var29[8]
                           )
                           << 2
                  )
               );
               var33 = (long)((int)var29[8] + 1);
               var29[8] = var33;
            }

            var10003 = O0OoOO0OOOOO[2] = new String((char[])var28[23]);
         }

         SecretKeySpec var38 = new SecretKeySpec(var10002, var10003);
         oO00O0OO0ooO = var38;
      }

      var28[18] = Base64.getDecoder().decode(var1);
      var28[15] = Arrays.copyOfRange((byte[])var28[18], 0, 16);
      var28[1] = Arrays.copyOfRange((byte[])var28[18], 16, ((byte[])var28[18]).length);
      String var39 = O0OoOO0OOOOO[3];
      if (O0OoOO0OOOOO[3] == null) {
         var28[23] = "戏戯意是摏族斏梯振敯栏斯椏栏晏晏撯撯撯椯".toCharArray();
         long var35 = 0L;
         var29[8] = var35;

         while ((int)var29[8] < ((char[])var28[23]).length) {
            ((char[])var28[23])[(int)var29[8]] = (char)(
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
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       << '\n'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       >>> 6
                                                                              )
                                                                              >>> 7
                                                                           | (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       << '\n'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       >>> 6
                                                                              )
                                                                              << '\t'
                                                                     )
                                                                  )
                                                               )
                                                               ^ (int)var29[8]
                                                         )
                                                         + (int)var29[8]
                                                   )
                                                   + (int)var29[8]
                                             )
                                             - 21152
                                       )
                                       << 15
                                    | (char)(
                                          (char)(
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
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       << '\n'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       >>> 6
                                                                              )
                                                                              >>> 7
                                                                           | (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       << '\n'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       >>> 6
                                                                              )
                                                                              << '\t'
                                                                     )
                                                                  )
                                                               )
                                                               ^ (int)var29[8]
                                                         )
                                                         + (int)var29[8]
                                                   )
                                                   + (int)var29[8]
                                             )
                                             - 21152
                                       )
                                       >>> 1
                              )
                              + (int)var29[8]
                        )
                        >>> 15
                     | (char)(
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
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       << '\n'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       >>> 6
                                                                              )
                                                                              >>> 7
                                                                           | (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       << '\n'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       >>> 6
                                                                              )
                                                                              << '\t'
                                                                     )
                                                                  )
                                                               )
                                                               ^ (int)var29[8]
                                                         )
                                                         + (int)var29[8]
                                                   )
                                                   + (int)var29[8]
                                             )
                                             - 21152
                                       )
                                       << 15
                                    | (char)(
                                          (char)(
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
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       << '\n'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       >>> 6
                                                                              )
                                                                              >>> 7
                                                                           | (char)(
                                                                                 (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       << '\n'
                                                                                    | (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(-((char[])var28[23])[(int)var29[8]]) >>> '\b'
                                                                                                         | (char)(-((char[])var28[23])[(int)var29[8]]) << '\b'
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 14528
                                                                                       )
                                                                                       >>> 6
                                                                              )
                                                                              << '\t'
                                                                     )
                                                                  )
                                                               )
                                                               ^ (int)var29[8]
                                                         )
                                                         + (int)var29[8]
                                                   )
                                                   + (int)var29[8]
                                             )
                                             - 21152
                                       )
                                       >>> 1
                              )
                              + (int)var29[8]
                        )
                        << 1
               )
            );
            var35 = (long)((int)var29[8] + 1);
            var29[8] = var35;
         }

         var39 = O0OoOO0OOOOO[3] = new String((char[])var28[23]);
      }

      var28[6] = Cipher.getInstance(var39);
      ((Cipher)var28[6]).init(2, (SecretKey)oO00O0OO0ooO, new IvParameterSpec((byte[])var28[15]));
      var28[21] = ((Cipher)var28[6]).doFinal((byte[])var28[1]);
      return _obf_8[var0] = new String((byte[])var28[21], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public ax() {
      String var10001 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10001 = o0Oo000O0oO = "Your new API key i" + "s (.*)";
      }

      this.cq = Pattern.compile(var10001);
      this.ct = ax::a;
      this.cu = this::b;
      this.cv = ax::a;
   }

   public static void a(ChatInputEvent var0) {
      cr = false;
      cs = null;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
