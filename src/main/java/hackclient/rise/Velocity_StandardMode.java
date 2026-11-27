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
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.t;

public class Velocity_StandardMode extends aks<VelocityModule> {
   public NumberValue uW;
   public Boolean uS = false;
   public NumberValue uV;
   public SpeedModule uU;
   @EventLink
   public dk<Event_fe> va;
   public String fH;
   public Integer uT = 0;
   public static String o0Oo000O0oO;
   public static String[] O0OoOO0OOOOO = new String[4];
   public static Object[] _obf_31 = new Object[4];
   public static Object oO00O0OO0ooO;
   public int sI;
   @EventLink(
      cH = 0
   )
   public dk<Event_fi> uY;
   public static String[] _obf_32 = new String[1];
   public BooleanValue uX;
   @EventLink
   public dk<ej> uZ;
   public static Object[] Oo0o00000O00;
   private static int o0o000o0O0o0;
   private static boolean oOo00Oo0OOo0;

   public void f(ej var1) {
      if (this.uU == null) {
         this.uU = this.e(SpeedModule.class);
      }
   }

   static {
      Object[] var23 = new Object[23];
      long[] var24 = new long[23];
      long var25 = 1390832097615093593L;
      var24[0] = var25;
      var25 = var24[0] ^ ((long)0 ^ var24[0]) & 4294967295L;
      var24[0] = var25;
      String var10000 = _obf_32[0];
      if (_obf_32[0] == null) {
         String var10001 = O0OoOO0OOOOO[0];
         if (O0OoOO0OOOOO[0] == null) {
            var23[1] = "⪆銘钛↝Ⱊ▛⪐\udaae⸞芠蠣銪蔭⎣⌨⚶\uf329⪷莫\uf7a2鶥貤耧鷞郑蹐道✚ⴒ舜蠟＆\ue5b9谸\ue4bb\udab2\uf135蔴萷袎蔁\ud880蔃騊莍而麏\ue796\ue189\ud888䐋ろ鲅\ue204鶇\ue97e㼎\uef70\uedf3\uefba\ue3bd➼︿⚦띙葘둛멒뛕쩛뙗걮컞쳟냣썥ꩭ꽬끯嵶ꕩ컷쭬뙢맥駤롧螞"
               .toCharArray();
            var25 = 0L;
            var24[13] = var25;

            while ((int)var24[13] < ((char[])var23[1]).length) {
               ((char[])var23[1])[(int)var24[13]] = (char)(
                  (char)(
                     (char)(
                           -(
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
                                                                                                                  ~(
                                                                                                                     (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    ((char[])var23[1])[(int)var24[13]]
                                                                                                                                       ^ (int)var24[13]
                                                                                                                                 )
                                                                                                                                 ^ 'ꘉ'
                                                                                                                           )
                                                                                                                           - '鱪'
                                                                                                                     )
                                                                                                                  )
                                                                                                               )
                                                                                                               + (int)var24[13]
                                                                                                         )
                                                                                                         ^ 488
                                                                                                   )
                                                                                                   ^ 'ꄋ'
                                                                                             )
                                                                                             + 17631
                                                                                       )
                                                                                       + (int)var24[13]
                                                                                 )
                                                                                 >>> 7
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
                                                                                                                                    ((char[])var23[1])[(int)var24[13]]
                                                                                                                                       ^ (int)var24[13]
                                                                                                                                 )
                                                                                                                                 ^ 'ꘉ'
                                                                                                                           )
                                                                                                                           - '鱪'
                                                                                                                     )
                                                                                                                  )
                                                                                                               )
                                                                                                               + (int)var24[13]
                                                                                                         )
                                                                                                         ^ 488
                                                                                                   )
                                                                                                   ^ 'ꄋ'
                                                                                             )
                                                                                             + 17631
                                                                                       )
                                                                                       + (int)var24[13]
                                                                                 )
                                                                                 << '\t'
                                                                        )
                                                                        ^ (int)var24[13]
                                                                  )
                                                                  - (int)var24[13]
                                                            )
                                                            + 'ﴶ'
                                                      )
                                                      - (int)var24[13]
                                                )
                                                + '턖'
                                          )
                                       )
                                    )
                                    ^ (int)var24[13]
                              )
                           )
                        )
                        + (int)var24[13]
                  )
               );
               var25 = (long)((int)var24[13] + 1);
               var24[13] = var25;
            }

            var10001 = O0OoOO0OOOOO[0] = new String((char[])var23[1]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var23[12] = var10000.toCharArray();
      var25 = -1738877648875368777L;
      var24[3] = var25;
      var25 = var24[3] ^ ((long)42 << 32 ^ var24[3]) & -4294967296L;
      var24[3] = var25;
      var25 = 824661959647200163L;
      var24[14] = var25;
      var25 = var24[14] ^ ((long)0 << 32 ^ var24[14]) & -4294967296L;
      var24[14] = var25;

      while ((int)(var24[14] >>> 32) < (int)(var24[3] >>> 32)) {
         char[] var44 = (char[])var23[12];
         int var47 = (int)(var24[14] >>> 32);
         var25 = var24[14] + 4294967296L;
         var24[14] = var25;
         var25 = var24[0] ^ ((long)var44[var47] << 32 ^ var24[0]) & -4294967296L;
         var24[0] = var25;
         char[] var45 = (char[])var23[12];
         var47 = (int)(var24[14] >>> 32);
         var25 = var24[14] + 4294967296L;
         var24[14] = var25;
         char var46 = var45[var47];
         var25 = -3454178321948292704L;
         var24[17] = var25;
         var25 = var24[17] ^ ((long)var46 << 32 ^ var24[17]) & -4294967296L;
         var24[17] = var25;
         var25 = var24[14] ^ ((long)((int)(var24[0] >>> 32) << 16 | (int)(var24[17] >>> 32)) ^ var24[14]) & 4294967295L;
         var24[14] = var25;
         var23[6] = new char[(int)var24[14]];
         var25 = var24[3] ^ (0L ^ var24[3]) & 4294967295L;
         var24[3] = var25;

         while ((int)var24[3] < (int)var24[14]) {
            ((char[])var23[6])[(int)var24[3]] = ((char[])var23[12])[(int)(var24[14] >>> 32) + (int)var24[3]];
            var25 = var24[3] ^ (var24[3] ^ var24[3] + 1L) & 4294967295L;
            var24[3] = var25;
         }

         var47 = (int)var24[0];
         var25 = var24[0] ^ (var24[0] ^ var24[0] + 1L) & 4294967295L;
         var24[0] = var25;
         _obf_31[var47] = new String((char[])var23[6]);
         var25 = var24[14] ^ ((long)((int)(var24[14] >>> 32) + (int)var24[14]) << 32 ^ var24[14]) & -4294967296L;
         var24[14] = var25;
      }
   }

   public static void a(Event_fe var0) {
      if (var0.getPosY() < aHu.bki.gX - 2.0) {
      }
   }

   @Override
   public void onEnable() {
      this.uT = 0;
      this.a(false);
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var27 = new Object[25];
      long[] var28 = new long[25];
      Object[] var10000 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10000 = Oo0o00000O00 = new Object[1];
         var27[13] = new byte[16];
         ((byte[])var27[13])[9] = 25;
         ((byte[])var27[13])[2] = 108;
         ((byte[])var27[13])[15] = 118;
         ((byte[])var27[13])[7] = 22;
         ((byte[])var27[13])[10] = 117;
         ((byte[])var27[13])[4] = 30;
         ((byte[])var27[13])[0] = -111;
         ((byte[])var27[13])[8] = 58;
         ((byte[])var27[13])[11] = 23;
         ((byte[])var27[13])[13] = -118;
         ((byte[])var27[13])[14] = -113;
         ((byte[])var27[13])[5] = -37;
         ((byte[])var27[13])[6] = -78;
         ((byte[])var27[13])[1] = 123;
         ((byte[])var27[13])[12] = 23;
         ((byte[])var27[13])[3] = 90;
         var10000[0] = (byte[])var27[13];
      }

      var27[1] = (byte[])var10000[0];
      if (oO00O0OO0ooO == null) {
         var27[10] = new byte[32];
         ((byte[])var27[10])[30] = 37;
         ((byte[])var27[10])[9] = 39;
         ((byte[])var27[10])[29] = 82;
         ((byte[])var27[10])[28] = 121;
         ((byte[])var27[10])[11] = -30;
         ((byte[])var27[10])[1] = -58;
         ((byte[])var27[10])[12] = -108;
         ((byte[])var27[10])[22] = 26;
         ((byte[])var27[10])[17] = -120;
         ((byte[])var27[10])[26] = 54;
         ((byte[])var27[10])[23] = -124;
         ((byte[])var27[10])[8] = -127;
         ((byte[])var27[10])[7] = 6;
         ((byte[])var27[10])[0] = 111;
         ((byte[])var27[10])[16] = 31;
         ((byte[])var27[10])[27] = 114;
         ((byte[])var27[10])[6] = 28;
         ((byte[])var27[10])[20] = 84;
         ((byte[])var27[10])[14] = -31;
         ((byte[])var27[10])[10] = -68;
         ((byte[])var27[10])[18] = -34;
         ((byte[])var27[10])[21] = -2;
         ((byte[])var27[10])[13] = 22;
         ((byte[])var27[10])[3] = 72;
         ((byte[])var27[10])[4] = 45;
         ((byte[])var27[10])[25] = -112;
         ((byte[])var27[10])[2] = 103;
         ((byte[])var27[10])[15] = 76;
         ((byte[])var27[10])[5] = -18;
         ((byte[])var27[10])[31] = 114;
         ((byte[])var27[10])[19] = 23;
         ((byte[])var27[10])[24] = 26;
         var27[3] = new byte[((byte[])var27[1]).length + ((byte[])var27[10]).length];
         System.arraycopy((byte[])var27[1], 0, (byte[])var27[3], 0, ((byte[])var27[1]).length);
         System.arraycopy((byte[])var27[10], 0, (byte[])var27[3], ((byte[])var27[1]).length, ((byte[])var27[10]).length);
         String var36 = O0OoOO0OOOOO[1];
         if (O0OoOO0OOOOO[1] == null) {
            var27[5] = "硵槕楕棕氵橕楕璵狵瘕榵疵珕玵曕柕桕恵".toCharArray();
            long var29 = 0L;
            var28[17] = var29;

            while ((int)var28[17] < ((char[])var27[5]).length) {
               ((char[])var27[5])[(int)var28[17]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                             (char)(
                                                   (char)(
                                                         (char)(
                                                               (char)(
                                                                     (char)(((char[])var27[5])[(int)var28[17]] << 11 | ((char[])var27[5])[(int)var28[17]] >>> 5)
                                                                        - 8330
                                                                  )
                                                                  - '鶂'
                                                            )
                                                            + (int)var28[17]
                                                      )
                                                      + (int)var28[17]
                                                )
                                                ^ '蠷'
                                          )
                                          ^ (int)var28[17]
                                    )
                                    + '髐'
                              )
                              + (int)var28[17]
                        )
                        ^ (int)var28[17]
                  )
               );
               var29 = (long)((int)var28[17] + 1);
               var28[17] = var29;
            }

            var36 = O0OoOO0OOOOO[1] = new String((char[])var27[5]);
         }

         var27[21] = SecretKeyFactory.getInstance(var36);
         var27[16] = new byte[16];
         ((byte[])var27[16])[10] = 70;
         ((byte[])var27[16])[8] = -125;
         ((byte[])var27[16])[5] = 76;
         ((byte[])var27[16])[11] = -23;
         ((byte[])var27[16])[6] = 121;
         ((byte[])var27[16])[13] = 79;
         ((byte[])var27[16])[4] = 124;
         ((byte[])var27[16])[12] = -58;
         ((byte[])var27[16])[9] = 65;
         ((byte[])var27[16])[7] = -106;
         ((byte[])var27[16])[0] = 5;
         ((byte[])var27[16])[14] = 15;
         ((byte[])var27[16])[15] = 77;
         ((byte[])var27[16])[3] = -44;
         ((byte[])var27[16])[2] = -85;
         ((byte[])var27[16])[1] = 57;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var27[3], StandardCharsets.UTF_8).toCharArray(), (byte[])var27[16], 27, 256);
         var27[8] = ((SecretKeyFactory)var27[21]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var27[8];
         String var10003 = O0OoOO0OOOOO[2];
         if (O0OoOO0OOOOO[2] == null) {
            var27[5] = "牢ﵓŬ".toCharArray();
            long var32 = 0L;
            var28[17] = var32;

            while ((int)var28[17] < ((char[])var27[5]).length) {
               ((char[])var27[5])[(int)var28[17]] = (char)(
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
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 >>> 14
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 << 2
                                                                        )
                                                                        >>> '\t'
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
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 >>> 14
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 << 2
                                                                        )
                                                                        << 7
                                                               )
                                                               + 17999
                                                         )
                                                         << 15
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
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 >>> 14
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 << 2
                                                                        )
                                                                        >>> '\t'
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
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 >>> 14
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 << 2
                                                                        )
                                                                        << 7
                                                               )
                                                               + 17999
                                                         )
                                                         >>> 1
                                                )
                                             )
                                             + '耒'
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
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 >>> 14
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 << 2
                                                                        )
                                                                        >>> '\t'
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
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 >>> 14
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 << 2
                                                                        )
                                                                        << 7
                                                               )
                                                               + 17999
                                                         )
                                                         << 15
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
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 >>> 14
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 << 2
                                                                        )
                                                                        >>> '\t'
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
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 >>> 14
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                >>> 3
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         >>> 7
                                                                                                      | (char)(
                                                                                                            (char)(
                                                                                                                  (char)(
                                                                                                                        (char)(
                                                                                                                              (char)(
                                                                                                                                    (char)(
                                                                                                                                          ((char[])var27[5])[(int)var28[17]]
                                                                                                                                             + (int)var28[17]
                                                                                                                                       )
                                                                                                                                       + 23152
                                                                                                                                 )
                                                                                                                                 ^ (int)var28[17]
                                                                                                                           )
                                                                                                                           ^ (int)var28[17]
                                                                                                                     )
                                                                                                                     - (int)var28[17]
                                                                                                               )
                                                                                                               + (int)var28[17]
                                                                                                         )
                                                                                                         << '\t'
                                                                                                )
                                                                                                << '\r'
                                                                                       )
                                                                                       - (int)var28[17]
                                                                                 )
                                                                                 << 2
                                                                        )
                                                                        << 7
                                                               )
                                                               + 17999
                                                         )
                                                         >>> 1
                                                )
                                             )
                                             + '耒'
                                       )
                                       << 1
                              )
                              - (int)var28[17]
                        )
                        - 28686
                  )
               );
               var32 = (long)((int)var28[17] + 1);
               var28[17] = var32;
            }

            var10003 = O0OoOO0OOOOO[2] = new String((char[])var27[5]);
         }

         SecretKeySpec var37 = new SecretKeySpec(var10002, var10003);
         oO00O0OO0ooO = var37;
      }

      var27[22] = Base64.getDecoder().decode(var1);
      var27[18] = Arrays.copyOfRange((byte[])var27[22], 0, 16);
      var27[24] = Arrays.copyOfRange((byte[])var27[22], 16, ((byte[])var27[22]).length);
      String var38 = O0OoOO0OOOOO[3];
      if (O0OoOO0OOOOO[3] == null) {
         var27[5] = "蕐蕎詬鰮蓨葾蕬龮蔰訮葬蕮蒈蓞薌譞蕠蕮耜薎".toCharArray();
         long var34 = 0L;
         var28[17] = var34;

         while ((int)var28[17] < ((char[])var27[5]).length) {
            ((char[])var27[5])[(int)var28[17]] = (char)(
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
                                                                                    (char)(
                                                                                             (char)(((char[])var27[5])[(int)var28[17]] ^ (int)var28[17])
                                                                                                + (int)var28[17]
                                                                                          )
                                                                                          << '\f'
                                                                                       | (char)(
                                                                                             (char)(((char[])var27[5])[(int)var28[17]] ^ (int)var28[17])
                                                                                                + (int)var28[17]
                                                                                          )
                                                                                          >>> 4
                                                                                 )
                                                                                 ^ 28893
                                                                           )
                                                                           - (int)var28[17]
                                                                     )
                                                                     - '뙌'
                                                               )
                                                               - (int)var28[17]
                                                         )
                                                         - (int)var28[17]
                                                   )
                                                   + (int)var28[17]
                                             )
                                             ^ (int)var28[17]
                                       )
                                       ^ '읂'
                                 )
                                 + (int)var28[17]
                           )
                           - 1472
                     )
                  )
               )
            );
            var34 = (long)((int)var28[17] + 1);
            var28[17] = var34;
         }

         var38 = O0OoOO0OOOOO[3] = new String((char[])var27[5]);
      }

      var27[23] = Cipher.getInstance(var38);
      ((Cipher)var27[23]).init(2, (SecretKey)oO00O0OO0ooO, new IvParameterSpec((byte[])var27[18]));
      var27[0] = ((Cipher)var27[23]).doFinal((byte[])var27[24]);
      return _obf_32[var0] = new String((byte[])var27[0], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void a(Boolean var1) {
      this.uS = var1;
   }

   public Boolean gD() {
      return this.uS;
   }

   public void c(Event_fi var1) {
      Object[] var16 = new Object[14];
      long[] var17 = new long[14];
      if ((!this.xk().qS.xq() || aHu.bki.cxK) && !var1.isCancelled()) {
         var16[7] = var1.ds();
         long var18 = Double.doubleToRawLongBits(this.uV.xq().doubleValue());
         var17[10] = var18;
         var18 = Double.doubleToRawLongBits(this.uW.xq().doubleValue());
         var17[11] = var18;
         byte var10000 = (byte)(this.uX.xq() ? 1 : 0);
         var18 = 6333599448242198937L;
         var17[13] = var18;
         var18 = var17[13] ^ ((long)var10000 << 32 ^ var17[13]) & -4294967296L;
         var17[13] = var18;
         if ((Packet)var16[7] instanceof t) {
            var16[2] = (t)((Packet)var16[7]);
            if (((t)var16[2]).getEntityID() == aHu.bki.getEntityId()) {
               if (Double.longBitsToDouble(var17[10]) == 0.0) {
                  if (Double.longBitsToDouble(var17[11]) != 0.0 && !var1.isCancelled()) {
                     aHu.bki.ug = (double)((t)var16[2]).ahA() / 8000.0;
                  }

                  var1.cF();
                  return;
               }

               ((t)var16[2]).dgh = (int)((double)((t)var16[2]).dgh * (Double.longBitsToDouble(var17[10]) / 100.0));
               ((t)var16[2]).dgi = (int)((double)((t)var16[2]).dgi * (Double.longBitsToDouble(var17[11]) / 100.0));
               ((t)var16[2]).dgj = (int)((double)((t)var16[2]).dgj * (Double.longBitsToDouble(var17[10]) / 100.0));
               var1.e((t)var16[2]);
            }
         } else if ((Packet)var16[7] instanceof net.minecraft.network.play.server.ar) {
            var16[2] = (net.minecraft.network.play.server.ar)((Packet)var16[7]);
            if ((int)(var17[13] >>> 32) != 0) {
               var1.cF();
               return;
            }

            ((net.minecraft.network.play.server.ar)var16[2]).gW = ((net.minecraft.network.play.server.ar)var16[2]).gW
               * (Double.longBitsToDouble(var17[10]) / 100.0);
            ((net.minecraft.network.play.server.ar)var16[2]).gX = ((net.minecraft.network.play.server.ar)var16[2]).gX
               * (Double.longBitsToDouble(var17[11]) / 100.0);
            ((net.minecraft.network.play.server.ar)var16[2]).gY = ((net.minecraft.network.play.server.ar)var16[2]).gY
               * (Double.longBitsToDouble(var17[10]) / 100.0);
            var1.e((net.minecraft.network.play.server.ar)var16[2]);
         }
      }
   }

   public Velocity_StandardMode(String var1, VelocityModule var2) {
      super(var1, var2);
      this.uU = null;
      this.fH = null;
      this.uV = new NumberValue("Horizontal", this, 0, 0, 100, 1);
      this.uW = new NumberValue("Vertical", this, 0, 0, 100, 1);
      String var10003 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10003 = o0Oo000O0oO = "Explosion" + " Ignore";
      }

      BooleanValue var10001 = new BooleanValue(var10003, this, false);
      this.uX = var10001;
      this.uY = this::c;
      this.uZ = this::f;
      this.va = Velocity_StandardMode::a;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
