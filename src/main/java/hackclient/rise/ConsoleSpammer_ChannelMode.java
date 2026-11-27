package hackclient.rise;

import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.network.ak;
import net.minecraft.network.play.client.ab;
import org.apache.commons.lang3.RandomStringUtils;

public class ConsoleSpammer_ChannelMode extends aks<ConsoleSpammerModule> {
   public static String[] oO00O0OO0ooO = new String[1];
   public static Object[] o0Oo000O0oO = new Object[3];
   public NumberValue xj = new NumberValue("Channels/tick", this, 1, 1, 100, 1);
   public static Object[] _obf_33;
   public static Object Oo0o00000O00;
   public static String[] _obf_34 = new String[4];
   @EventLink
   public dk<Event_ff> xk = var1x -> {
      Object[] var8 = new Object[6];
      long[] var9 = new long[6];
      long var10 = 5323517664328649866L;
      var9[1] = var10;
      var10 = var9[1] ^ ((long)0 << 32 ^ var9[1]) & -4294967296L;
      var9[1] = var10;

      while ((int)(var9[1] >>> 32) < this.xj.xq().intValue()) {
         ak var3 = new ak(Unpooled.buffer());
         var8[5] = RandomStringUtils.randomAlphabetic(8, 16);
         var3.eV("MC|" + (String)var8[5]);
         ahu.m(new ab("REGISTER", var3));
         var10 = var9[1] + 4294967296L;
         var9[1] = var10;
      }
   };
   private static int ooo00oo0Ooo0;
   private static boolean o0o000o0O0o0;

   static {
      Object[] var24 = new Object[24];
      long[] var25 = new long[24];
      long var26 = -3659114602454527198L;
      var25[2] = var26;
      var26 = var25[2] ^ ((long)0 << 32 ^ var25[2]) & -4294967296L;
      var25[2] = var26;
      String var10000 = oO00O0OO0ooO[0];
      if (oO00O0OO0ooO[0] == null) {
         String var10001 = _obf_34[0];
         if (_obf_34[0] == null) {
            var24[0] = "槆榈楨椩棪梱桪柽柽枬朓曫暠晳昇斸斁敜擞攐搽摢揰掻揙捬捜抩扵戛應憇慩慎悼悊悤恡怬徚弄弡幷幋帍巊巫嶢崅崢峌岦尛尤孉宪嬺嬞婉娕婬姨姳奠".toCharArray();
            var26 = 0L;
            var25[8] = var26;

            while ((int)var25[8] < ((char[])var24[0]).length) {
               ((char[])var24[0])[(int)var25[8]] = (char)(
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
                                                                     (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                             (char)(
                                                                                                   (char)(((char[])var24[0])[(int)var25[8]] - '鮉')
                                                                                                      - (int)var25[8]
                                                                                                )
                                                                                                ^ (int)var25[8]
                                                                                          )
                                                                                       )
                                                                                       - 1170
                                                                                 )
                                                                                 + '\ue0aa'
                                                                           )
                                                                           << '\n'
                                                                        | (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                             (char)(
                                                                                                   (char)(((char[])var24[0])[(int)var25[8]] - '鮉')
                                                                                                      - (int)var25[8]
                                                                                                )
                                                                                                ^ (int)var25[8]
                                                                                          )
                                                                                       )
                                                                                       - 1170
                                                                                 )
                                                                                 + '\ue0aa'
                                                                           )
                                                                           >>> 6
                                                                  )
                                                               )
                                                            )
                                                            + 'ꚧ'
                                                      )
                                                      - (int)var25[8]
                                                )
                                                << 4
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
                                                                                                   (char)(((char[])var24[0])[(int)var25[8]] - '鮉')
                                                                                                      - (int)var25[8]
                                                                                                )
                                                                                                ^ (int)var25[8]
                                                                                          )
                                                                                       )
                                                                                       - 1170
                                                                                 )
                                                                                 + '\ue0aa'
                                                                           )
                                                                           << '\n'
                                                                        | (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                             (char)(
                                                                                                   (char)(((char[])var24[0])[(int)var25[8]] - '鮉')
                                                                                                      - (int)var25[8]
                                                                                                )
                                                                                                ^ (int)var25[8]
                                                                                          )
                                                                                       )
                                                                                       - 1170
                                                                                 )
                                                                                 + '\ue0aa'
                                                                           )
                                                                           >>> 6
                                                                  )
                                                               )
                                                            )
                                                            + 'ꚧ'
                                                      )
                                                      - (int)var25[8]
                                                )
                                                >>> '\f'
                                       )
                                       - (int)var25[8]
                                 )
                              )
                           )
                           >>> 14
                        | (char)(
                              ~(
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
                                                                                                   (char)(((char[])var24[0])[(int)var25[8]] - '鮉')
                                                                                                      - (int)var25[8]
                                                                                                )
                                                                                                ^ (int)var25[8]
                                                                                          )
                                                                                       )
                                                                                       - 1170
                                                                                 )
                                                                                 + '\ue0aa'
                                                                           )
                                                                           << '\n'
                                                                        | (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                             (char)(
                                                                                                   (char)(((char[])var24[0])[(int)var25[8]] - '鮉')
                                                                                                      - (int)var25[8]
                                                                                                )
                                                                                                ^ (int)var25[8]
                                                                                          )
                                                                                       )
                                                                                       - 1170
                                                                                 )
                                                                                 + '\ue0aa'
                                                                           )
                                                                           >>> 6
                                                                  )
                                                               )
                                                            )
                                                            + 'ꚧ'
                                                      )
                                                      - (int)var25[8]
                                                )
                                                << 4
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
                                                                                                   (char)(((char[])var24[0])[(int)var25[8]] - '鮉')
                                                                                                      - (int)var25[8]
                                                                                                )
                                                                                                ^ (int)var25[8]
                                                                                          )
                                                                                       )
                                                                                       - 1170
                                                                                 )
                                                                                 + '\ue0aa'
                                                                           )
                                                                           << '\n'
                                                                        | (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                             (char)(
                                                                                                   (char)(((char[])var24[0])[(int)var25[8]] - '鮉')
                                                                                                      - (int)var25[8]
                                                                                                )
                                                                                                ^ (int)var25[8]
                                                                                          )
                                                                                       )
                                                                                       - 1170
                                                                                 )
                                                                                 + '\ue0aa'
                                                                           )
                                                                           >>> 6
                                                                  )
                                                               )
                                                            )
                                                            + 'ꚧ'
                                                      )
                                                      - (int)var25[8]
                                                )
                                                >>> '\f'
                                       )
                                       - (int)var25[8]
                                 )
                              )
                           )
                           << 2
                  )
               );
               var26 = (long)((int)var25[8] + 1);
               var25[8] = var26;
            }

            var10001 = _obf_34[0] = new String((char[])var24[0]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var24[1] = var10000.toCharArray();
      var26 = -2289896031612450932L;
      var25[15] = var26;
      var26 = var25[15] ^ ((long)30 << 32 ^ var25[15]) & -4294967296L;
      var25[15] = var26;
      var26 = -9213158947898951245L;
      var25[12] = var26;
      var26 = var25[12] ^ ((long)0 << 32 ^ var25[12]) & -4294967296L;
      var25[12] = var26;

      while ((int)(var25[12] >>> 32) < (int)(var25[15] >>> 32)) {
         char[] var45 = (char[])var24[1];
         int var48 = (int)(var25[12] >>> 32);
         var26 = var25[12] + 4294967296L;
         var25[12] = var26;
         char var46 = var45[var48];
         var26 = -3646892991079892656L;
         var25[5] = var26;
         var26 = var25[5] ^ ((long)var46 ^ var25[5]) & 4294967295L;
         var25[5] = var26;
         char[] var47 = (char[])var24[1];
         var48 = (int)(var25[12] >>> 32);
         var26 = var25[12] + 4294967296L;
         var25[12] = var26;
         var26 = var25[5] ^ ((long)var47[var48] << 32 ^ var25[5]) & -4294967296L;
         var25[5] = var26;
         var26 = var25[15] ^ ((long)((int)var25[5] << 16 | (int)(var25[5] >>> 32)) ^ var25[15]) & 4294967295L;
         var25[15] = var26;
         var24[4] = new char[(int)var25[15]];
         var26 = var25[2] ^ (0L ^ var25[2]) & 4294967295L;
         var25[2] = var26;

         while ((int)var25[2] < (int)var25[15]) {
            ((char[])var24[4])[(int)var25[2]] = ((char[])var24[1])[(int)(var25[12] >>> 32) + (int)var25[2]];
            var26 = var25[2] ^ (var25[2] ^ var25[2] + 1L) & 4294967295L;
            var25[2] = var26;
         }

         var48 = (int)(var25[2] >>> 32);
         var26 = var25[2] + 4294967296L;
         var25[2] = var26;
         o0Oo000O0oO[var48] = new String((char[])var24[4]);
         var26 = var25[12] ^ ((long)((int)(var25[12] >>> 32) + (int)var25[15]) << 32 ^ var25[12]) & -4294967296L;
         var25[12] = var26;
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var31 = new Object[29];
      long[] var32 = new long[29];
      Object[] var10000 = _obf_33;
      if (_obf_33 == null) {
         var10000 = _obf_33 = new Object[1];
         var31[10] = new byte[16];
         ((byte[])var31[10])[2] = -94;
         ((byte[])var31[10])[13] = 96;
         ((byte[])var31[10])[8] = -39;
         ((byte[])var31[10])[1] = 90;
         ((byte[])var31[10])[10] = 31;
         ((byte[])var31[10])[6] = -41;
         ((byte[])var31[10])[4] = -6;
         ((byte[])var31[10])[3] = -41;
         ((byte[])var31[10])[5] = -121;
         ((byte[])var31[10])[0] = 20;
         ((byte[])var31[10])[9] = -114;
         ((byte[])var31[10])[7] = 67;
         ((byte[])var31[10])[14] = 96;
         ((byte[])var31[10])[12] = 43;
         ((byte[])var31[10])[15] = -43;
         ((byte[])var31[10])[11] = -95;
         var10000[0] = (byte[])var31[10];
      }

      var31[0] = (byte[])var10000[0];
      if (Oo0o00000O00 == null) {
         var31[25] = new byte[32];
         ((byte[])var31[25])[25] = 66;
         ((byte[])var31[25])[7] = 65;
         ((byte[])var31[25])[24] = 97;
         ((byte[])var31[25])[12] = -5;
         ((byte[])var31[25])[13] = 38;
         ((byte[])var31[25])[22] = 21;
         ((byte[])var31[25])[31] = 73;
         ((byte[])var31[25])[27] = 89;
         ((byte[])var31[25])[20] = 17;
         ((byte[])var31[25])[1] = 11;
         ((byte[])var31[25])[0] = -91;
         ((byte[])var31[25])[3] = -29;
         ((byte[])var31[25])[11] = -114;
         ((byte[])var31[25])[29] = -78;
         ((byte[])var31[25])[18] = 80;
         ((byte[])var31[25])[23] = 55;
         ((byte[])var31[25])[8] = -21;
         ((byte[])var31[25])[28] = 126;
         ((byte[])var31[25])[5] = -70;
         ((byte[])var31[25])[17] = 109;
         ((byte[])var31[25])[19] = 60;
         ((byte[])var31[25])[6] = 23;
         ((byte[])var31[25])[21] = -113;
         ((byte[])var31[25])[30] = -1;
         ((byte[])var31[25])[15] = 51;
         ((byte[])var31[25])[4] = -38;
         ((byte[])var31[25])[9] = -72;
         ((byte[])var31[25])[2] = -112;
         ((byte[])var31[25])[16] = -80;
         ((byte[])var31[25])[26] = 92;
         ((byte[])var31[25])[14] = -83;
         ((byte[])var31[25])[10] = 100;
         var31[24] = new byte[((byte[])var31[0]).length + ((byte[])var31[25]).length];
         System.arraycopy((byte[])var31[0], 0, (byte[])var31[24], 0, ((byte[])var31[0]).length);
         System.arraycopy((byte[])var31[25], 0, (byte[])var31[24], ((byte[])var31[0]).length, ((byte[])var31[25]).length);
         String var40 = _obf_34[1];
         if (_obf_34[1] == null) {
            var31[5] = "\ue3baָ\ue266ր\ue302ﳀ\udfe6❘Պ☈\ue2a6р☂⦀\ue0c6\ue1e8ﴚ\uffd8".toCharArray();
            long var33 = 0L;
            var32[22] = var33;

            while ((int)var32[22] < ((char[])var31[5]).length) {
               ((char[])var31[5])[(int)var32[22]] = (char)(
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
                                                                                          (char)(
                                                                                                (char)(((char[])var31[5])[(int)var32[22]] ^ (int)var32[22])
                                                                                                   - '돟'
                                                                                             )
                                                                                             ^ '邻'
                                                                                       )
                                                                                       - '\uf208'
                                                                                 )
                                                                                 ^ '\ueef1'
                                                                           )
                                                                           + '鯎'
                                                                     )
                                                                     + (int)var32[22]
                                                               )
                                                               - (int)var32[22]
                                                         )
                                                         + (int)var32[22]
                                                   )
                                                   >>> 5
                                                | (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                (char)(((char[])var31[5])[(int)var32[22]] ^ (int)var32[22])
                                                                                                   - '돟'
                                                                                             )
                                                                                             ^ '邻'
                                                                                       )
                                                                                       - '\uf208'
                                                                                 )
                                                                                 ^ '\ueef1'
                                                                           )
                                                                           + '鯎'
                                                                     )
                                                                     + (int)var32[22]
                                                               )
                                                               - (int)var32[22]
                                                         )
                                                         + (int)var32[22]
                                                   )
                                                   << 11
                                          )
                                          - (int)var32[22]
                                    )
                                    ^ 15205
                              )
                              - '虎'
                        )
                        + (int)var32[22]
                  )
               );
               var33 = (long)((int)var32[22] + 1);
               var32[22] = var33;
            }

            var40 = _obf_34[1] = new String((char[])var31[5]);
         }

         var31[15] = SecretKeyFactory.getInstance(var40);
         var31[13] = new byte[16];
         ((byte[])var31[13])[12] = -57;
         ((byte[])var31[13])[5] = 79;
         ((byte[])var31[13])[7] = 118;
         ((byte[])var31[13])[11] = -103;
         ((byte[])var31[13])[6] = -42;
         ((byte[])var31[13])[4] = 79;
         ((byte[])var31[13])[8] = 49;
         ((byte[])var31[13])[0] = -119;
         ((byte[])var31[13])[10] = -76;
         ((byte[])var31[13])[9] = 27;
         ((byte[])var31[13])[2] = 56;
         ((byte[])var31[13])[15] = 120;
         ((byte[])var31[13])[3] = -92;
         ((byte[])var31[13])[1] = -14;
         ((byte[])var31[13])[14] = -122;
         ((byte[])var31[13])[13] = -66;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var31[24], StandardCharsets.UTF_8).toCharArray(), (byte[])var31[13], 11, 256);
         var31[19] = ((SecretKeyFactory)var31[15]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var31[19];
         String var10003 = _obf_34[2];
         if (_obf_34[2] == null) {
            var31[5] = "ӹ\uf4fc\ue4d7".toCharArray();
            long var36 = 0L;
            var32[22] = var36;

            while ((int)var32[22] < ((char[])var31[5]).length) {
               ((char[])var31[5])[(int)var32[22]] = (char)(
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
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                              (char)(
                                                                                                                                    -(
                                                                                                                                       (char)(
                                                                                                                                          ((char[])var31[5])[(int)var32[22]]
                                                                                                                                             + (int)var32[22]
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                                 - 21753
                                                                                                                           )
                                                                                                                           >>> '\f'
                                                                                                                        | (char)(
                                                                                                                              (char)(
                                                                                                                                    -(
                                                                                                                                       (char)(
                                                                                                                                          ((char[])var31[5])[(int)var32[22]]
                                                                                                                                             + (int)var32[22]
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                                 - 21753
                                                                                                                           )
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - (int)var32[22]
                                                                                                            )
                                                                                                            >>> '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                              (char)(
                                                                                                                                    -(
                                                                                                                                       (char)(
                                                                                                                                          ((char[])var31[5])[(int)var32[22]]
                                                                                                                                             + (int)var32[22]
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                                 - 21753
                                                                                                                           )
                                                                                                                           >>> '\f'
                                                                                                                        | (char)(
                                                                                                                              (char)(
                                                                                                                                    -(
                                                                                                                                       (char)(
                                                                                                                                          ((char[])var31[5])[(int)var32[22]]
                                                                                                                                             + (int)var32[22]
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                                 - 21753
                                                                                                                           )
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - (int)var32[22]
                                                                                                            )
                                                                                                            << 7
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             + 399
                                                                                       )
                                                                                       + '鹄'
                                                                                 )
                                                                                 >>> '\r'
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                              (char)(
                                                                                                                                    -(
                                                                                                                                       (char)(
                                                                                                                                          ((char[])var31[5])[(int)var32[22]]
                                                                                                                                             + (int)var32[22]
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                                 - 21753
                                                                                                                           )
                                                                                                                           >>> '\f'
                                                                                                                        | (char)(
                                                                                                                              (char)(
                                                                                                                                    -(
                                                                                                                                       (char)(
                                                                                                                                          ((char[])var31[5])[(int)var32[22]]
                                                                                                                                             + (int)var32[22]
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                                 - 21753
                                                                                                                           )
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - (int)var32[22]
                                                                                                            )
                                                                                                            >>> '\t'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     (char)(
                                                                                                                              (char)(
                                                                                                                                    -(
                                                                                                                                       (char)(
                                                                                                                                          ((char[])var31[5])[(int)var32[22]]
                                                                                                                                             + (int)var32[22]
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                                 - 21753
                                                                                                                           )
                                                                                                                           >>> '\f'
                                                                                                                        | (char)(
                                                                                                                              (char)(
                                                                                                                                    -(
                                                                                                                                       (char)(
                                                                                                                                          ((char[])var31[5])[(int)var32[22]]
                                                                                                                                             + (int)var32[22]
                                                                                                                                       )
                                                                                                                                    )
                                                                                                                                 )
                                                                                                                                 - 21753
                                                                                                                           )
                                                                                                                           << 4
                                                                                                                  )
                                                                                                                  - (int)var32[22]
                                                                                                            )
                                                                                                            << 7
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             + 399
                                                                                       )
                                                                                       + '鹄'
                                                                                 )
                                                                                 << 3
                                                                        )
                                                                        + (int)var32[22]
                                                                  )
                                                                  ^ 18989
                                                            )
                                                            + (int)var32[22]
                                                      )
                                                      ^ (int)var32[22]
                                                )
                                                - 'ꁼ'
                                          )
                                          - '觓'
                                    )
                                    - '\uf4a4'
                              )
                              + (int)var32[22]
                        )
                        + (int)var32[22]
                  )
               );
               var36 = (long)((int)var32[22] + 1);
               var32[22] = var36;
            }

            var10003 = _obf_34[2] = new String((char[])var31[5]);
         }

         SecretKeySpec var41 = new SecretKeySpec(var10002, var10003);
         Oo0o00000O00 = var41;
      }

      var31[20] = Base64.getDecoder().decode(var1);
      var31[17] = Arrays.copyOfRange((byte[])var31[20], 0, 16);
      var31[18] = Arrays.copyOfRange((byte[])var31[20], 16, ((byte[])var31[20]).length);
      String var42 = _obf_34[3];
      if (_obf_34[3] == null) {
         var31[5] = "\ue7bd搽\uefbc瀼\ue2bf抿\ue5be爾\uea39朹\ue3b8樸﮻榻\udeba傺\udc35娵\ud834尴".toCharArray();
         long var38 = 0L;
         var32[22] = var38;

         while ((int)var32[22] < ((char[])var31[5]).length) {
            ((char[])var31[5])[(int)var32[22]] = (char)(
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
                                                                              (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                             (char)(
                                                                                                      (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var31[5])[(int)var32[22]] >>> 14
                                                                                                                        | ((char[])var31[5])[(int)var32[22]]
                                                                                                                           << 2
                                                                                                                  )
                                                                                                                  ^ 18907
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   << 15
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var31[5])[(int)var32[22]] >>> 14
                                                                                                                        | ((char[])var31[5])[(int)var32[22]]
                                                                                                                           << 2
                                                                                                                  )
                                                                                                                  ^ 18907
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   >>> 1
                                                                                          )
                                                                                       )
                                                                                       ^ '\uf6ef'
                                                                                 )
                                                                                 ^ (int)var32[22]
                                                                           )
                                                                        )
                                                                     )
                                                                     >>> 15
                                                                  | (char)(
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
                                                                                                                     ((char[])var31[5])[(int)var32[22]] >>> 14
                                                                                                                        | ((char[])var31[5])[(int)var32[22]]
                                                                                                                           << 2
                                                                                                                  )
                                                                                                                  ^ 18907
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   << 15
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var31[5])[(int)var32[22]] >>> 14
                                                                                                                        | ((char[])var31[5])[(int)var32[22]]
                                                                                                                           << 2
                                                                                                                  )
                                                                                                                  ^ 18907
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   >>> 1
                                                                                          )
                                                                                       )
                                                                                       ^ '\uf6ef'
                                                                                 )
                                                                                 ^ (int)var32[22]
                                                                           )
                                                                        )
                                                                     )
                                                                     << 1
                                                            )
                                                            - 'ﲁ'
                                                      )
                                                      - '鲜'
                                                )
                                                >>> '\t'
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
                                                                                                      (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var31[5])[(int)var32[22]] >>> 14
                                                                                                                        | ((char[])var31[5])[(int)var32[22]]
                                                                                                                           << 2
                                                                                                                  )
                                                                                                                  ^ 18907
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   << 15
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var31[5])[(int)var32[22]] >>> 14
                                                                                                                        | ((char[])var31[5])[(int)var32[22]]
                                                                                                                           << 2
                                                                                                                  )
                                                                                                                  ^ 18907
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   >>> 1
                                                                                          )
                                                                                       )
                                                                                       ^ '\uf6ef'
                                                                                 )
                                                                                 ^ (int)var32[22]
                                                                           )
                                                                        )
                                                                     )
                                                                     >>> 15
                                                                  | (char)(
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
                                                                                                                     ((char[])var31[5])[(int)var32[22]] >>> 14
                                                                                                                        | ((char[])var31[5])[(int)var32[22]]
                                                                                                                           << 2
                                                                                                                  )
                                                                                                                  ^ 18907
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   << 15
                                                                                                | (char)(
                                                                                                      (char)(
                                                                                                         ~(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var31[5])[(int)var32[22]] >>> 14
                                                                                                                        | ((char[])var31[5])[(int)var32[22]]
                                                                                                                           << 2
                                                                                                                  )
                                                                                                                  ^ 18907
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   >>> 1
                                                                                          )
                                                                                       )
                                                                                       ^ '\uf6ef'
                                                                                 )
                                                                                 ^ (int)var32[22]
                                                                           )
                                                                        )
                                                                     )
                                                                     << 1
                                                            )
                                                            - 'ﲁ'
                                                      )
                                                      - '鲜'
                                                )
                                                << 7
                                       )
                                       + 4189
                                 )
                                 - 'ﯯ'
                           )
                        )
                     )
                     ^ (int)var32[22]
               )
            );
            var38 = (long)((int)var32[22] + 1);
            var32[22] = var38;
         }

         var42 = _obf_34[3] = new String((char[])var31[5]);
      }

      var31[1] = Cipher.getInstance(var42);
      ((Cipher)var31[1]).init(2, (SecretKey)Oo0o00000O00, new IvParameterSpec((byte[])var31[17]));
      var31[2] = ((Cipher)var31[1]).doFinal((byte[])var31[18]);
      return oO00O0OO0ooO[var0] = new String((byte[])var31[2], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public ConsoleSpammer_ChannelMode(String var1, ConsoleSpammerModule var2) {
      super(var1, var2);
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
