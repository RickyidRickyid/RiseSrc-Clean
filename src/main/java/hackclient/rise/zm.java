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

public class zm extends zg {
   public static String[] _obf_64 = new String[4];
   public static Object[] _obf_65;
   public static Object[] o0Oo000O0oO = new Object[1];
   public static Object Oo0o00000O00;
   public static String[] oO00O0OO0ooO = new String[1];
   private static int ooo00oo0Ooo0;
   private static boolean o0o000o0O0o0;

   @Override
   public boolean or() {
      return rip.vantage.runtime.j.aMn();
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var31 = new Object[29];
      long[] var32 = new long[29];
      Object[] var10000 = _obf_65;
      if (_obf_65 == null) {
         var10000 = _obf_65 = new Object[1];
         var31[7] = new byte[16];
         ((byte[])var31[7])[13] = 12;
         ((byte[])var31[7])[9] = 40;
         ((byte[])var31[7])[14] = -45;
         ((byte[])var31[7])[6] = -122;
         ((byte[])var31[7])[12] = -121;
         ((byte[])var31[7])[7] = 21;
         ((byte[])var31[7])[3] = -11;
         ((byte[])var31[7])[5] = 68;
         ((byte[])var31[7])[2] = -33;
         ((byte[])var31[7])[8] = 18;
         ((byte[])var31[7])[11] = 11;
         ((byte[])var31[7])[15] = -30;
         ((byte[])var31[7])[1] = -24;
         ((byte[])var31[7])[4] = 78;
         ((byte[])var31[7])[10] = -118;
         ((byte[])var31[7])[0] = -52;
         var10000[0] = (byte[])var31[7];
      }

      var31[22] = (byte[])var10000[0];
      if (Oo0o00000O00 == null) {
         var31[28] = new byte[32];
         ((byte[])var31[28])[23] = 61;
         ((byte[])var31[28])[11] = -117;
         ((byte[])var31[28])[4] = -73;
         ((byte[])var31[28])[7] = -128;
         ((byte[])var31[28])[27] = -48;
         ((byte[])var31[28])[9] = 42;
         ((byte[])var31[28])[0] = -55;
         ((byte[])var31[28])[18] = -122;
         ((byte[])var31[28])[29] = 37;
         ((byte[])var31[28])[5] = 107;
         ((byte[])var31[28])[24] = 127;
         ((byte[])var31[28])[31] = 0;
         ((byte[])var31[28])[16] = -108;
         ((byte[])var31[28])[22] = -114;
         ((byte[])var31[28])[15] = 42;
         ((byte[])var31[28])[17] = -68;
         ((byte[])var31[28])[26] = 71;
         ((byte[])var31[28])[14] = 60;
         ((byte[])var31[28])[21] = 23;
         ((byte[])var31[28])[2] = 72;
         ((byte[])var31[28])[8] = 46;
         ((byte[])var31[28])[20] = -35;
         ((byte[])var31[28])[30] = 38;
         ((byte[])var31[28])[19] = 1;
         ((byte[])var31[28])[12] = -5;
         ((byte[])var31[28])[1] = -91;
         ((byte[])var31[28])[3] = 105;
         ((byte[])var31[28])[6] = -108;
         ((byte[])var31[28])[13] = -128;
         ((byte[])var31[28])[25] = -13;
         ((byte[])var31[28])[10] = -90;
         ((byte[])var31[28])[28] = -54;
         var31[20] = new byte[((byte[])var31[22]).length + ((byte[])var31[28]).length];
         System.arraycopy((byte[])var31[22], 0, (byte[])var31[20], 0, ((byte[])var31[22]).length);
         System.arraycopy((byte[])var31[28], 0, (byte[])var31[20], ((byte[])var31[22]).length, ((byte[])var31[28]).length);
         String var40 = _obf_64[1];
         if (_obf_64[1] == null) {
            var31[23] = "쀍쉑쓃윥즩죱켋촟폅혝택팗\uddef\udc13\udab3\ud95d\ue7af𢡊".toCharArray();
            long var33 = 0L;
            var32[17] = var33;

            while ((int)var32[17] < ((char[])var31[23]).length) {
               ((char[])var31[23])[(int)var32[17]] = (char)(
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
                                                                                                            (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  >>> 14
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  << 2
                                                                                                         )
                                                                                                         + '뾃'
                                                                                                   )
                                                                                                   - (int)var32[17]
                                                                                             )
                                                                                             - (int)var32[17]
                                                                                       )
                                                                                       + (int)var32[17]
                                                                                 )
                                                                                 ^ 3783
                                                                           )
                                                                           >>> 1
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
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  >>> 14
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  << 2
                                                                                                         )
                                                                                                         + '뾃'
                                                                                                   )
                                                                                                   - (int)var32[17]
                                                                                             )
                                                                                             - (int)var32[17]
                                                                                       )
                                                                                       + (int)var32[17]
                                                                                 )
                                                                                 ^ 3783
                                                                           )
                                                                           << 15
                                                                  )
                                                                  + '讧'
                                                            )
                                                            << '\n'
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
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  >>> 14
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  << 2
                                                                                                         )
                                                                                                         + '뾃'
                                                                                                   )
                                                                                                   - (int)var32[17]
                                                                                             )
                                                                                             - (int)var32[17]
                                                                                       )
                                                                                       + (int)var32[17]
                                                                                 )
                                                                                 ^ 3783
                                                                           )
                                                                           >>> 1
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
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  >>> 14
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  << 2
                                                                                                         )
                                                                                                         + '뾃'
                                                                                                   )
                                                                                                   - (int)var32[17]
                                                                                             )
                                                                                             - (int)var32[17]
                                                                                       )
                                                                                       + (int)var32[17]
                                                                                 )
                                                                                 ^ 3783
                                                                           )
                                                                           << 15
                                                                  )
                                                                  + '讧'
                                                            )
                                                            >>> 6
                                                   )
                                                )
                                             )
                                             ^ (int)var32[17]
                                       )
                                       ^ '륕'
                                 )
                                 ^ (int)var32[17]
                           )
                           >>> 3
                        | (char)(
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
                                                                                                            (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  >>> 14
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  << 2
                                                                                                         )
                                                                                                         + '뾃'
                                                                                                   )
                                                                                                   - (int)var32[17]
                                                                                             )
                                                                                             - (int)var32[17]
                                                                                       )
                                                                                       + (int)var32[17]
                                                                                 )
                                                                                 ^ 3783
                                                                           )
                                                                           >>> 1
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
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  >>> 14
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  << 2
                                                                                                         )
                                                                                                         + '뾃'
                                                                                                   )
                                                                                                   - (int)var32[17]
                                                                                             )
                                                                                             - (int)var32[17]
                                                                                       )
                                                                                       + (int)var32[17]
                                                                                 )
                                                                                 ^ 3783
                                                                           )
                                                                           << 15
                                                                  )
                                                                  + '讧'
                                                            )
                                                            << '\n'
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
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  >>> 14
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  << 2
                                                                                                         )
                                                                                                         + '뾃'
                                                                                                   )
                                                                                                   - (int)var32[17]
                                                                                             )
                                                                                             - (int)var32[17]
                                                                                       )
                                                                                       + (int)var32[17]
                                                                                 )
                                                                                 ^ 3783
                                                                           )
                                                                           >>> 1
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
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  >>> 14
                                                                                                               | (char)(
                                                                                                                     (char)(
                                                                                                                           (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 >>> '\t'
                                                                                                                              | (char)(
                                                                                                                                    (char)(
                                                                                                                                          (char)(
                                                                                                                                                ((char[])var31[23])[(int)var32[17]]
                                                                                                                                                   ^ 18453
                                                                                                                                             )
                                                                                                                                             + (int)var32[17]
                                                                                                                                       )
                                                                                                                                       - (int)var32[17]
                                                                                                                                 )
                                                                                                                                 << 7
                                                                                                                        )
                                                                                                                        ^ (int)var32[17]
                                                                                                                  )
                                                                                                                  << 2
                                                                                                         )
                                                                                                         + '뾃'
                                                                                                   )
                                                                                                   - (int)var32[17]
                                                                                             )
                                                                                             - (int)var32[17]
                                                                                       )
                                                                                       + (int)var32[17]
                                                                                 )
                                                                                 ^ 3783
                                                                           )
                                                                           << 15
                                                                  )
                                                                  + '讧'
                                                            )
                                                            >>> 6
                                                   )
                                                )
                                             )
                                             ^ (int)var32[17]
                                       )
                                       ^ '륕'
                                 )
                                 ^ (int)var32[17]
                           )
                           << '\r'
                  )
               );
               var33 = (long)((int)var32[17] + 1);
               var32[17] = var33;
            }

            var40 = _obf_64[1] = new String((char[])var31[23]);
         }

         var31[0] = SecretKeyFactory.getInstance(var40);
         var31[26] = new byte[16];
         ((byte[])var31[26])[13] = -5;
         ((byte[])var31[26])[14] = 4;
         ((byte[])var31[26])[6] = -50;
         ((byte[])var31[26])[8] = -21;
         ((byte[])var31[26])[4] = -114;
         ((byte[])var31[26])[15] = 102;
         ((byte[])var31[26])[2] = 93;
         ((byte[])var31[26])[1] = -71;
         ((byte[])var31[26])[7] = 71;
         ((byte[])var31[26])[5] = 113;
         ((byte[])var31[26])[3] = -43;
         ((byte[])var31[26])[12] = 9;
         ((byte[])var31[26])[11] = -55;
         ((byte[])var31[26])[10] = 57;
         ((byte[])var31[26])[0] = 71;
         ((byte[])var31[26])[9] = -104;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var31[20], StandardCharsets.UTF_8).toCharArray(), (byte[])var31[26], 1, 256);
         var31[9] = ((SecretKeyFactory)var31[0]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var31[9];
         String var10003 = _obf_64[2];
         if (_obf_64[2] == null) {
            var31[23] = "\uf3e2鏡\uf3e0".toCharArray();
            long var36 = 0L;
            var32[17] = var36;

            while ((int)var32[17] < ((char[])var31[23]).length) {
               ((char[])var31[23])[(int)var32[17]] = (char)(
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
                                                            (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    ~(
                                                                                       (char)(
                                                                                          (char)((char)((char[])var31[23])[(int)var32[17]] + 3449) >>> '\r'
                                                                                             | (char)((char)((char[])var31[23])[(int)var32[17]] + 3449) << 3
                                                                                       )
                                                                                    )
                                                                                 )
                                                                                 - (int)var32[17]
                                                                           )
                                                                           + 32055
                                                                     )
                                                                     - '\ue134'
                                                               )
                                                               - 'ꗞ'
                                                         )
                                                         + (int)var32[17]
                                                   )
                                                   + '针'
                                             )
                                             + (int)var32[17]
                                       )
                                    )
                                 )
                              )
                              + 32658
                        )
                     )
                  )
               );
               var36 = (long)((int)var32[17] + 1);
               var32[17] = var36;
            }

            var10003 = _obf_64[2] = new String((char[])var31[23]);
         }

         SecretKeySpec var41 = new SecretKeySpec(var10002, var10003);
         Oo0o00000O00 = var41;
      }

      var31[24] = Base64.getDecoder().decode(var1);
      var31[14] = Arrays.copyOfRange((byte[])var31[24], 0, 16);
      var31[10] = Arrays.copyOfRange((byte[])var31[24], 16, ((byte[])var31[24]).length);
      String var42 = _obf_64[3];
      if (_obf_64[3] == null) {
         var31[23] = "᜶✶弶켵ἶ\uf335ἶ꼵匶㼶\udf35ἶꜵ⬶朶嬶⌶㜶묶⼶".toCharArray();
         long var38 = 0L;
         var32[17] = var38;

         while ((int)var32[17] < ((char[])var31[23]).length) {
            ((char[])var31[23])[(int)var32[17]] = (char)(
               (char)(
                  (char)(
                        (char)(
                           ~(
                              (char)(
                                 ~(
                                    (char)(
                                       (char)(
                                             ~(
                                                (char)(
                                                   ~(
                                                      (char)(
                                                         (char)(
                                                               -(
                                                                  (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                       ~(
                                                                                          (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                                  ((char[])var31[23])[(int)var32[17]] << 5
                                                                                                                     | ((char[])var31[23])[(int)var32[17]]
                                                                                                                        >>> 11
                                                                                                               )
                                                                                                               >>> 15
                                                                                                            | (char)(
                                                                                                                  ((char[])var31[23])[(int)var32[17]] << 5
                                                                                                                     | ((char[])var31[23])[(int)var32[17]]
                                                                                                                        >>> 11
                                                                                                               )
                                                                                                               << 1
                                                                                                      )
                                                                                                      - (int)var32[17]
                                                                                                )
                                                                                                + '겔'
                                                                                          )
                                                                                       )
                                                                                    )
                                                                                    - (int)var32[17]
                                                                              )
                                                                              - (int)var32[17]
                                                                        )
                                                                        + '\ude60'
                                                                  )
                                                               )
                                                            )
                                                            - '魤'
                                                      )
                                                   )
                                                )
                                             )
                                          )
                                          ^ (int)var32[17]
                                    )
                                 )
                              )
                           )
                        )
                     )
                     - 21
               )
            );
            var38 = (long)((int)var32[17] + 1);
            var32[17] = var38;
         }

         var42 = _obf_64[3] = new String((char[])var31[23]);
      }

      var31[6] = Cipher.getInstance(var42);
      ((Cipher)var31[6]).init(2, (SecretKey)Oo0o00000O00, new IvParameterSpec((byte[])var31[14]));
      var31[12] = ((Cipher)var31[6]).doFinal((byte[])var31[10]);
      return oO00O0OO0ooO[var0] = new String((byte[])var31[12], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   static {
      Object[] var21 = new Object[21];
      long[] var22 = new long[21];
      long var23 = 2657121073303708096L;
      var22[13] = var23;
      var23 = var22[13] ^ ((long)0 ^ var22[13]) & 4294967295L;
      var22[13] = var23;
      String var10000 = oO00O0OO0ooO[0];
      if (oO00O0OO0ooO[0] == null) {
         String var10001 = _obf_64[0];
         if (_obf_64[0] == null) {
            var21[10] = "\ue951\ue956\ue789\ue930\ue947\ue934\ue951\ue950\ue794\ue950\ue7a6\ue92c\ue94d\ue944\ue943\ue92d\ue943\ue92b\ue92a\ue938\ue92a\ue92e\ue940\ue939\ue94d\ue961\ue8ec\ue7a2\ue7a0\ue960\ue94c\ue941\ue966\ue93a\ue939\ue93a\ue928\ue92b\ue8f4\ue8f3\ue8fe\ue8f5\ue947\ue8f6"
               .toCharArray();
            var23 = 0L;
            var22[11] = var23;

            while ((int)var22[11] < ((char[])var21[10]).length) {
               ((char[])var21[10])[(int)var22[11]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                             -(
                                                (char)(
                                                   (char)(
                                                         (char)((char)((char)(((char[])var21[10])[(int)var22[11]] - '홥') + (int)var22[11]) - (int)var22[11])
                                                            + '\udcfe'
                                                      )
                                                      - (int)var22[11]
                                                )
                                             )
                                          )
                                          - (int)var22[11]
                                    )
                                    ^ '싆'
                              )
                              + (int)var22[11]
                        )
                        - '튥'
                  )
               );
               var23 = (long)((int)var22[11] + 1);
               var22[11] = var23;
            }

            var10001 = _obf_64[0] = new String((char[])var21[10]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var21[19] = var10000.toCharArray();
      var23 = 4370432140669413096L;
      var22[14] = var23;
      var23 = var22[14] ^ ((long)12 << 32 ^ var22[14]) & -4294967296L;
      var22[14] = var23;
      var23 = 8787736365872089625L;
      var22[4] = var23;
      var23 = var22[4] ^ ((long)0 << 32 ^ var22[4]) & -4294967296L;
      var22[4] = var23;

      while ((int)(var22[4] >>> 32) < (int)(var22[14] >>> 32)) {
         char[] var42 = (char[])var21[19];
         int var45 = (int)(var22[4] >>> 32);
         var23 = var22[4] + 4294967296L;
         var22[4] = var23;
         var23 = var22[14] ^ ((long)var42[var45] ^ var22[14]) & 4294967295L;
         var22[14] = var23;
         char[] var43 = (char[])var21[19];
         var45 = (int)(var22[4] >>> 32);
         var23 = var22[4] + 4294967296L;
         var22[4] = var23;
         var23 = var22[4] ^ ((long)var43[var45] ^ var22[4]) & 4294967295L;
         var22[4] = var23;
         int var44 = (int)var22[14] << 16 | (int)var22[4];
         var23 = -311472442432121089L;
         var22[3] = var23;
         var23 = var22[3] ^ ((long)var44 << 32 ^ var22[3]) & -4294967296L;
         var22[3] = var23;
         var21[16] = new char[(int)(var22[3] >>> 32)];
         var23 = var22[13] ^ (0L ^ var22[13]) & -4294967296L;
         var22[13] = var23;

         while ((int)(var22[13] >>> 32) < (int)(var22[3] >>> 32)) {
            ((char[])var21[16])[(int)(var22[13] >>> 32)] = ((char[])var21[19])[(int)(var22[4] >>> 32) + (int)(var22[13] >>> 32)];
            var23 = var22[13] + 4294967296L;
            var22[13] = var23;
         }

         var45 = (int)var22[13];
         var23 = var22[13] ^ (var22[13] ^ var22[13] + 1L) & 4294967295L;
         var22[13] = var23;
         o0Oo000O0oO[var45] = new String((char[])var21[16]);
         var23 = var22[4] ^ ((long)((int)(var22[4] >>> 32) + (int)(var22[3] >>> 32)) << 32 ^ var22[4]) & -4294967296L;
         var22[4] = var23;
      }
   }

   @Override
   public String getReason() {
      return "stackprobe";
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
