package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.ad;
import net.minecraft.network.play.server.t;
import net.minecraft.network.play.server.v;
import net.minecraft.network.play.server.z;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;

public class Velocity_GrimReduceMode extends aks<VelocityModule> {
   public static Object O0OoOO0OOOOO;
   public NumberValue tB;
   public static String Oo0o00000O00;
   public static float jq;
   public static String[] o0o000o0O0o0 = new String[4];
   public boolean tx;
   public static String[] ooo00oo0Ooo0 = new String[1];
   public BooleanValue tF;
   public static boolean tv;
   public NumberValue tH;
   public BooleanValue tC;
   public static Object[] _obf_28;
   public BooleanValue tz;
   public BooleanValue tD;
   @EventLink
   public dk<ej> tL;
   public ArrayList<Packet<?>> tw = new ArrayList<>();
   public static Object[] oO00O0OO0ooO = new Object[13];
   @EventLink(
      cH = 0
   )
   public dk<Event_ek> tJ;
   @EventLink
   public dk<Event_ea> tM;
   @EventLink(
      cH = 2
   )
   public dk<Event_ek> tK;
   public BooleanValue tE;
   public static boolean dk;
   public BooleanValue ty;
   @EventLink
   public dk<Event_fi> tI;
   public static String _obf_29;
   public NumberValue tA;
   public boolean gD;
   public static String o0Oo000O0oO;
   public static boolean dj;
   public BooleanValue tG;
   public static float jp;
   private static int oo000o00Oo00;
   private static boolean o0000000O000;

   public static double w(EntityLivingBase var0) {
      return (double)aHu.bki.T((Entity)var0);
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var27 = new Object[25];
      long[] var28 = new long[25];
      Object[] var10000 = _obf_28;
      if (_obf_28 == null) {
         var10000 = _obf_28 = new Object[1];
         var27[3] = new byte[16];
         ((byte[])var27[3])[10] = -4;
         ((byte[])var27[3])[3] = -124;
         ((byte[])var27[3])[6] = -69;
         ((byte[])var27[3])[8] = -127;
         ((byte[])var27[3])[9] = -12;
         ((byte[])var27[3])[13] = 54;
         ((byte[])var27[3])[12] = -52;
         ((byte[])var27[3])[14] = 1;
         ((byte[])var27[3])[5] = 64;
         ((byte[])var27[3])[4] = -7;
         ((byte[])var27[3])[11] = 103;
         ((byte[])var27[3])[0] = 7;
         ((byte[])var27[3])[15] = -52;
         ((byte[])var27[3])[7] = 107;
         ((byte[])var27[3])[2] = -125;
         ((byte[])var27[3])[1] = -93;
         var10000[0] = (byte[])var27[3];
      }

      var27[12] = (byte[])var10000[0];
      if (O0OoOO0OOOOO == null) {
         var27[1] = new byte[32];
         ((byte[])var27[1])[5] = -31;
         ((byte[])var27[1])[28] = -33;
         ((byte[])var27[1])[3] = -27;
         ((byte[])var27[1])[31] = 65;
         ((byte[])var27[1])[4] = -43;
         ((byte[])var27[1])[8] = -69;
         ((byte[])var27[1])[26] = 6;
         ((byte[])var27[1])[11] = -22;
         ((byte[])var27[1])[7] = 40;
         ((byte[])var27[1])[6] = -2;
         ((byte[])var27[1])[15] = 26;
         ((byte[])var27[1])[25] = -33;
         ((byte[])var27[1])[18] = 124;
         ((byte[])var27[1])[30] = 19;
         ((byte[])var27[1])[1] = -113;
         ((byte[])var27[1])[12] = 6;
         ((byte[])var27[1])[19] = 46;
         ((byte[])var27[1])[9] = 66;
         ((byte[])var27[1])[22] = -97;
         ((byte[])var27[1])[0] = 107;
         ((byte[])var27[1])[23] = -15;
         ((byte[])var27[1])[29] = -99;
         ((byte[])var27[1])[2] = -80;
         ((byte[])var27[1])[17] = 28;
         ((byte[])var27[1])[10] = -35;
         ((byte[])var27[1])[14] = -71;
         ((byte[])var27[1])[27] = -93;
         ((byte[])var27[1])[16] = 63;
         ((byte[])var27[1])[24] = 6;
         ((byte[])var27[1])[21] = -83;
         ((byte[])var27[1])[20] = 107;
         ((byte[])var27[1])[13] = -1;
         var27[18] = new byte[((byte[])var27[12]).length + ((byte[])var27[1]).length];
         System.arraycopy((byte[])var27[12], 0, (byte[])var27[18], 0, ((byte[])var27[12]).length);
         System.arraycopy((byte[])var27[1], 0, (byte[])var27[18], ((byte[])var27[12]).length, ((byte[])var27[1]).length);
         String var36 = o0o000o0O0o0[1];
         if (o0o000o0O0o0[1] == null) {
            var27[16] = "ጲ̱茱̱㌱䌻̲㌿匿挲猼㌿쌳\uf333쌲茼̼ጻ".toCharArray();
            long var29 = 0L;
            var28[0] = var29;

            while ((int)var28[0] < ((char[])var27[16]).length) {
               ((char[])var27[16])[(int)var28[0]] = (char)(
                  (char)(
                     (char)(
                           (char)(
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
                                                                                             ((char[])var27[16])[(int)var28[0]] << '\n'
                                                                                                | ((char[])var27[16])[(int)var28[0]] >>> 6
                                                                                          )
                                                                                          ^ (int)var28[0]
                                                                                    )
                                                                                    ^ (int)var28[0]
                                                                              )
                                                                              ^ 'ꎌ'
                                                                        )
                                                                        - 28000
                                                                  )
                                                                  + 16519
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                ^ 10984
                                          )
                                          << 2
                                       | (char)(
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
                                                                                             ((char[])var27[16])[(int)var28[0]] << '\n'
                                                                                                | ((char[])var27[16])[(int)var28[0]] >>> 6
                                                                                          )
                                                                                          ^ (int)var28[0]
                                                                                    )
                                                                                    ^ (int)var28[0]
                                                                              )
                                                                              ^ 'ꎌ'
                                                                        )
                                                                        - 28000
                                                                  )
                                                                  + 16519
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                ^ 10984
                                          )
                                          >>> 14
                                 )
                                 >>> '\b'
                              | (char)(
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
                                                                                             ((char[])var27[16])[(int)var28[0]] << '\n'
                                                                                                | ((char[])var27[16])[(int)var28[0]] >>> 6
                                                                                          )
                                                                                          ^ (int)var28[0]
                                                                                    )
                                                                                    ^ (int)var28[0]
                                                                              )
                                                                              ^ 'ꎌ'
                                                                        )
                                                                        - 28000
                                                                  )
                                                                  + 16519
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                ^ 10984
                                          )
                                          << 2
                                       | (char)(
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
                                                                                             ((char[])var27[16])[(int)var28[0]] << '\n'
                                                                                                | ((char[])var27[16])[(int)var28[0]] >>> 6
                                                                                          )
                                                                                          ^ (int)var28[0]
                                                                                    )
                                                                                    ^ (int)var28[0]
                                                                              )
                                                                              ^ 'ꎌ'
                                                                        )
                                                                        - 28000
                                                                  )
                                                                  + 16519
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                ^ 10984
                                          )
                                          >>> 14
                                 )
                                 << '\b'
                        )
                        + (int)var28[0]
                  )
               );
               var29 = (long)((int)var28[0] + 1);
               var28[0] = var29;
            }

            var36 = o0o000o0O0o0[1] = new String((char[])var27[16]);
         }

         var27[10] = SecretKeyFactory.getInstance(var36);
         var27[4] = new byte[16];
         ((byte[])var27[4])[8] = 57;
         ((byte[])var27[4])[3] = 107;
         ((byte[])var27[4])[4] = 33;
         ((byte[])var27[4])[9] = 95;
         ((byte[])var27[4])[13] = -22;
         ((byte[])var27[4])[14] = -47;
         ((byte[])var27[4])[15] = 68;
         ((byte[])var27[4])[5] = -75;
         ((byte[])var27[4])[6] = 5;
         ((byte[])var27[4])[1] = -33;
         ((byte[])var27[4])[12] = 45;
         ((byte[])var27[4])[2] = -57;
         ((byte[])var27[4])[0] = 123;
         ((byte[])var27[4])[10] = -78;
         ((byte[])var27[4])[7] = 36;
         ((byte[])var27[4])[11] = 2;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var27[18], StandardCharsets.UTF_8).toCharArray(), (byte[])var27[4], 17, 256);
         var27[2] = ((SecretKeyFactory)var27[10]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var27[2];
         String var10003 = o0o000o0O0o0[2];
         if (o0o000o0O0o0[2] == null) {
            var27[16] = "䎕Β⎒".toCharArray();
            long var32 = 0L;
            var28[0] = var32;

            while ((int)var28[0] < ((char[])var27[16]).length) {
               ((char[])var27[16])[(int)var28[0]] = (char)(
                  (char)(
                     ~(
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
                                                                                                         (char)(
                                                                                                               (char)(
                                                                                                                        (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              << 3
                                                                                                                           | (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              >>> '\r'
                                                                                                                     )
                                                                                                                     >>> '\r'
                                                                                                                  | (char)(
                                                                                                                        (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              << 3
                                                                                                                           | (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              >>> '\r'
                                                                                                                     )
                                                                                                                     << 3
                                                                                                            )
                                                                                                            ^ 'ꎚ'
                                                                                                      )
                                                                                                      + 19492
                                                                                                )
                                                                                                >>> 6
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(
                                                                                                                        (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              << 3
                                                                                                                           | (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              >>> '\r'
                                                                                                                     )
                                                                                                                     >>> '\r'
                                                                                                                  | (char)(
                                                                                                                        (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              << 3
                                                                                                                           | (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              >>> '\r'
                                                                                                                     )
                                                                                                                     << 3
                                                                                                            )
                                                                                                            ^ 'ꎚ'
                                                                                                      )
                                                                                                      + 19492
                                                                                                )
                                                                                                << '\n'
                                                                                       )
                                                                                       ^ 6183
                                                                                 )
                                                                                 + (int)var28[0]
                                                                           )
                                                                           ^ 5417
                                                                     )
                                                                     ^ 27506
                                                               )
                                                               >>> '\f'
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
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              << 3
                                                                                                                           | (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              >>> '\r'
                                                                                                                     )
                                                                                                                     >>> '\r'
                                                                                                                  | (char)(
                                                                                                                        (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              << 3
                                                                                                                           | (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              >>> '\r'
                                                                                                                     )
                                                                                                                     << 3
                                                                                                            )
                                                                                                            ^ 'ꎚ'
                                                                                                      )
                                                                                                      + 19492
                                                                                                )
                                                                                                >>> 6
                                                                                             | (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                               (char)(
                                                                                                                        (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              << 3
                                                                                                                           | (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              >>> '\r'
                                                                                                                     )
                                                                                                                     >>> '\r'
                                                                                                                  | (char)(
                                                                                                                        (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              << 3
                                                                                                                           | (char)(
                                                                                                                                 (char)(
                                                                                                                                       ((char[])var27[16])[(int)var28[0]]
                                                                                                                                          + (int)var28[0]
                                                                                                                                    )
                                                                                                                                    - (int)var28[0]
                                                                                                                              )
                                                                                                                              >>> '\r'
                                                                                                                     )
                                                                                                                     << 3
                                                                                                            )
                                                                                                            ^ 'ꎚ'
                                                                                                      )
                                                                                                      + 19492
                                                                                                )
                                                                                                << '\n'
                                                                                       )
                                                                                       ^ 6183
                                                                                 )
                                                                                 + (int)var28[0]
                                                                           )
                                                                           ^ 5417
                                                                     )
                                                                     ^ 27506
                                                               )
                                                               << 4
                                                      )
                                                      - 9534
                                                )
                                                ^ 6911
                                          )
                                          ^ 5507
                                    )
                                    ^ '鄂'
                              )
                           )
                        )
                     )
                  )
               );
               var32 = (long)((int)var28[0] + 1);
               var28[0] = var32;
            }

            var10003 = o0o000o0O0o0[2] = new String((char[])var27[16]);
         }

         SecretKeySpec var37 = new SecretKeySpec(var10002, var10003);
         O0OoOO0OOOOO = var37;
      }

      var27[9] = Base64.getDecoder().decode(var1);
      var27[19] = Arrays.copyOfRange((byte[])var27[9], 0, 16);
      var27[6] = Arrays.copyOfRange((byte[])var27[9], 16, ((byte[])var27[9]).length);
      String var38 = o0o000o0O0o0[3];
      if (o0o000o0O0o0[3] == null) {
         var27[16] = "ꟺ믹\uf7f8毵뿶럵䟴寱쏲\uf3f1韰\udbef䟬꿭\uefec\ue7eb\uf3ea쯩⏧쯧".toCharArray();
         long var34 = 0L;
         var28[0] = var34;

         while ((int)var28[0] < ((char[])var27[16]).length) {
            ((char[])var27[16])[(int)var28[0]] = (char)(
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
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var27[16])[(int)var28[0]]
                                                                                                                        + (int)var28[0]
                                                                                                                  )
                                                                                                                  ^ '\ue4bd'
                                                                                                            )
                                                                                                            >>> '\n'
                                                                                                         | (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var27[16])[(int)var28[0]]
                                                                                                                        + (int)var28[0]
                                                                                                                  )
                                                                                                                  ^ '\ue4bd'
                                                                                                            )
                                                                                                            << 6
                                                                                                   )
                                                                                                   ^ 16049
                                                                                             )
                                                                                             ^ (int)var28[0]
                                                                                       )
                                                                                       + (int)var28[0]
                                                                                 )
                                                                                 + (int)var28[0]
                                                                           )
                                                                           ^ (int)var28[0]
                                                                     )
                                                                  )
                                                               )
                                                               + (int)var28[0]
                                                         )
                                                         - '뻽'
                                                   )
                                                   ^ (int)var28[0]
                                             )
                                             + (int)var28[0]
                                       )
                                       + '跆'
                                 )
                                 - 29290
                           )
                           ^ 9049
                     )
                     ^ 20454
               )
            );
            var34 = (long)((int)var28[0] + 1);
            var28[0] = var34;
         }

         var38 = o0o000o0O0o0[3] = new String((char[])var27[16]);
      }

      var27[24] = Cipher.getInstance(var38);
      ((Cipher)var27[24]).init(2, (SecretKey)O0OoOO0OOOOO, new IvParameterSpec((byte[])var27[19]));
      var27[13] = ((Cipher)var27[24]).doFinal((byte[])var27[6]);
      return ooo00oo0Ooo0[var0] = new String((byte[])var27[13], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void l(Entity var1) {
      Object[] var4 = new Object[2];
      if (var1 != null) {
         var4[0] = ajj.z(var1);
         bs.d(false);
         bs.a(new Vector2f(((Vector2f)var4[0]).x, aHu.bki.po), 10.0, cb.gH);
      }
   }

   public Velocity_GrimReduceMode(String var1, VelocityModule var2) {
      super(var1, var2);
      String var10003 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10003 = o0Oo000O0oO = "Delay till Gro" + "und";
      }

      BooleanValue var10001 = new BooleanValue(var10003, this, true);
      this.ty = var10001;
      this.tz = new BooleanValue("Jump Reset", this, true);
      this.tA = new NumberValue("Reduce Ticks", this, 14, 1, 20, 1);
      var10003 = _obf_29;
      if (_obf_29 == null) {
         var10003 = _obf_29 = "Teleport Di" + "sable Ticks";
      }

      NumberValue var3 = new NumberValue(var10003, this, 2, 1, 7, 1);
      this.tB = var3;
      var10003 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10003 = Oo0o00000O00 = "On Swing Disa" + "ble on Aura";
      }

      var10001 = new BooleanValue(var10003, this, true);
      this.tC = var10001;
      this.tD = new BooleanValue("Rotate", this, false);
      this.tE = new BooleanValue("Delay Plus", this, false);
      this.tF = new BooleanValue("Extra Hit", this, true);
      this.tG = new BooleanValue("Stop Sprint", this, true);
      this.tH = new NumberValue("Range", this, 8, 1, 100, 1);
      this.tI = this::c;
      this.tJ = this::c;
      this.tK = this::a;
      this.tL = this::e;
      this.tM = this::d;
   }

   public void a(Event_ek var1) {
      if (aHu.bki.aO && dj && !this.tE.xq()
         || aHu.bki.abP < 3 && dj
         || this.tE.xq()
            && (aHu.bki.aO || !this.ty.xq())
            && dj
            && (this.e(KillAuraModule.class).jF == null || aiv.v(this.e(KillAuraModule.class).jF) < 2.7 || aHu.bki.aY == 1)) {
         dj = false;
         tv = true;
         bm.dispatch();
         this.tw.forEach(ahu::q);
         this.tw.clear();
         tv = false;
      }

      if (aHu.bki.tT > 25 && dj) {
         dj = false;
         tv = true;
         bm.dispatch();
         this.tw.forEach(ahu::q);
         this.tw.clear();
         tv = false;
      }
   }

   public void c(Event_fi var1) {
      Object[] var15 = new Object[13];
      long[] var16 = new long[13];
      var15[2] = this.e(SpeedModule.class);
      int var10000 = ((SpeedModule)var15[2]).isEnabled()
            && ((SpeedModule)var15[2]).hn().xq() instanceof Speed_GrimMode
            && ((Speed_GrimMode)((SpeedModule)var15[2]).hn().xq()).Sb.xq()
         ? 1
         : 0;
      long var17 = -8855808840672783229L;
      var16[1] = var17;
      var17 = var16[1] ^ ((long)var10000 << 32 ^ var16[1]) & -4294967296L;
      var16[1] = var17;
      if (!tv && aHu.bki.abP >= 3 && !aHu.bki.cvu && (this.ty.xq() || this.tE.xq()) && (int)(var16[1] >>> 32) == 0) {
         var15[0] = var1.ds();
         if ((Packet)var15[0] instanceof t) {
            var15[10] = (t)((Packet)var15[0]);
            if (((t)var15[10]).getEntityID() == aHu.bki.getEntityId()) {
               this.gD = true;
               this.tw.add((t)var15[10]);
               dj = true;
               var1.cF();
               if (!aHu.bki.aO) {
               }
            }
         }

         var15[0] = var1.ds();
         if ((Packet)var15[0] instanceof net.minecraft.network.play.server.bc) {
            var15[10] = (net.minecraft.network.play.server.bc)((Packet)var15[0]);
            if (dj) {
               this.tw.add((net.minecraft.network.play.server.bc)var15[10]);
               var1.cF();
            }
         }

         var15[0] = var1.ds();
         if ((Packet)var15[0] instanceof v) {
            var15[10] = (v)((Packet)var15[0]);
            if (dj) {
               this.tw.add((v)var15[10]);
               var1.cF();
            }
         }

         var15[0] = var1.ds();
         if ((Packet)var15[0] instanceof ad) {
            var15[10] = (ad)((Packet)var15[0]);
            if (dj) {
               this.tw.add((ad)var15[10]);
               var1.cF();
            }
         }

         var15[0] = var1.ds();
         if ((Packet)var15[0] instanceof z) {
            var15[10] = (z)((Packet)var15[0]);
            if (dj) {
               this.tw.add((z)var15[10]);
               var1.cF();
            }
         }
      }
   }

   public EntityLivingBase e(List<EntityLivingBase> var1) {
      return var1 != null && !var1.isEmpty() ? var1.stream().min(Comparator.comparingDouble(Velocity_GrimReduceMode::w)).orElse(null) : null;
   }

   public void c(Event_ek var1) {
      Object[] var32 = new Object[30];
      long[] var33 = new long[30];
      this.tx = false;
      var32[20] = this.e(KillAuraModule.class);
      var32[4] = bv.f((double)this.tH.xq().intValue());
      var32[25] = bv.bR();
      var32[26] = ((KillAuraModule)var32[20]).isEnabled() && ((KillAuraModule)var32[20]).jF != null
         ? ((KillAuraModule)var32[20]).jF
         : this.e((List<EntityLivingBase>)var32[25]);
      if ((EntityLivingBase)var32[26] != null) {
         if (aHu.bki.ae < 7 && this.tD.xq() && !this.e(ScaffoldModule.class).isEnabled()) {
            this.l((EntityLivingBase)var32[26]);
         }

         if (!this.xk().qS.xq() || aHu.bki.cxK || this.e(KillAuraModule.class).jF != null && this.tC.xq()) {
            var32[12] = this.e(SpeedModule.class);
            int var10000 = ((SpeedModule)var32[12]).isEnabled()
                  && ((SpeedModule)var32[12]).hn().xq() instanceof Speed_GrimMode
                  && ((Speed_GrimMode)((SpeedModule)var32[12]).hn().xq()).Sb.xq()
               ? 1
               : 0;
            long var34 = 4148357976022264229L;
            var33[6] = var34;
            var34 = var33[6] ^ ((long)var10000 << 32 ^ var33[6]) & -4294967296L;
            var33[6] = var34;
            if (aHu.bki.aUE > 20 && (int)(var33[6] >>> 32) == 0) {
               var32[23] = ((KillAuraModule)var32[20]).isEnabled() && ((KillAuraModule)var32[20]).jF != null
                  ? ((KillAuraModule)var32[20]).jF
                  : this.e((List<EntityLivingBase>)var32[4]);
               if (aHu.bki.ae <= this.tA.xq().intValue()
                  && !bb.a(false, false, false, true, false)
                  && !this.e(ScaffoldModule.class).isEnabled()
                  && aHu.bki.abP > this.tB.xq().intValue()) {
                  this.tx = true;
               }

               var34 = Double.doubleToRawLongBits(3.0);
               var33[24] = var34;
               var32[11] = bv.f((double)this.tH.xq().intValue());
               if ((List)var32[11] != null && !((List)var32[11]).isEmpty() || (KillAuraModule)var32[20] != null && ((KillAuraModule)var32[20]).jF != null) {
                  if (((KillAuraModule)var32[20]).isEnabled() && ((KillAuraModule)var32[20]).jF != null) {
                     var32[29] = ((KillAuraModule)var32[20]).jF;
                     var32[1] = aHu.bkA;
                     if (!((double)aHu.bki.T((Entity)((EntityLivingBase)var32[29])) <= 3.0)
                        && ((net.minecraft.util.ce)var32[1] == null || ((net.minecraft.util.ce)var32[1]).dCM != (EntityLivingBase)var32[29])
                        && this.tH.xq().intValue() > 3) {
                        bs.d(false);
                        bs.a(new Vector2f(aHu.bki.pn, (float)(90.0 - Math.random() * 0.1)), 10.0, cb.gH);
                     }
                  } else {
                     var32[29] = (EntityLivingBase)((List)var32[11]).get(0);
                     var32[1] = aHu.bki.aQ(1.0F);
                     var32[21] = ((EntityLivingBase)var32[29]).Ve().af(0.1, 0.1, 0.1);
                     Vec3 var15 = new Vec3(
                        (((AxisAlignedBB)var32[21]).dwX + ((AxisAlignedBB)var32[21]).dxa) * 0.5,
                        (((AxisAlignedBB)var32[21]).dwY + ((AxisAlignedBB)var32[21]).dxb) * 0.5,
                        (((AxisAlignedBB)var32[21]).dwZ + ((AxisAlignedBB)var32[21]).dxc) * 0.5
                     );
                     var32[8] = var15.v((Vec3)var32[1]).auD();
                     var32[0] = ((Vec3)var32[1]).an(((Vec3)var32[8]).dDW * 3.0, ((Vec3)var32[8]).dDX * 3.0, ((Vec3)var32[8]).dDY * 3.0);
                     var32[28] = ((AxisAlignedBB)var32[21]).c((Vec3)var32[1], (Vec3)var32[0]);
                     var34 = Double.doubleToRawLongBits(
                        (net.minecraft.util.ce)var32[28] != null
                           ? ((Vec3)var32[1]).x(((net.minecraft.util.ce)var32[28]).dei)
                           : ((Vec3)var32[1]).x(a((Vec3)var32[1], (AxisAlignedBB)var32[21]))
                     );
                     var33[7] = var34;
                     if (!(Double.longBitsToDouble(var33[7]) <= 3.0) && aHu.bki.ae <= this.tA.xq().intValue() && !bb.a(false, false, false, true, false)) {
                        bs.d(false);
                        bs.a(new Vector2f(aHu.bki.pn, (float)(90.0 - Math.random() * 0.2)), 10.0, cb.gH);
                     }
                  }

                  if ((EntityLivingBase)var32[23] != null
                     && aHu.bki.ae <= this.tA.xq().intValue() + 1
                     && !bb.a(false, false, false, true, false)
                     && !this.e(ScaffoldModule.class).isEnabled()
                     && aHu.bki.abP > this.tB.xq().intValue()) {
                     if (ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_8)) {
                        if (this.tF.xq()) {
                           aHu.bjS.a(aHu.bki, (EntityLivingBase)var32[23]);
                           ahu.m(new net.minecraft.network.play.client.m());
                        }
                     } else if (this.tF.xq()) {
                        ahu.m(new net.minecraft.network.play.client.m());
                        aHu.bjS.a(aHu.bki, (EntityLivingBase)var32[23]);
                     }
                  }
               }
            }
         }
      }
   }

   public void d(Event_ea var1) {
      if (this.gD && this.tz.xq()) {
         var1.setJump(true);
      }

      if (aHu.bki.ae < 7 && this.tD.xq() && !this.e(ScaffoldModule.class).isEnabled()) {
         var1.setForward(1.0F);
         var1.setStrafe(0.0F);
      }
   }

   public static Vec3 a(Vec3 var0, AxisAlignedBB var1) {
      long[] var11 = new long[8];
      long var12 = Double.doubleToRawLongBits(c(var0.dDW, var1.dwX, var1.dxa));
      var11[2] = var12;
      var12 = Double.doubleToRawLongBits(c(var0.dDX, var1.dwY, var1.dxb));
      var11[4] = var12;
      var12 = Double.doubleToRawLongBits(c(var0.dDY, var1.dwZ, var1.dxc));
      var11[1] = var12;
      return new Vec3(Double.longBitsToDouble(var11[2]), Double.longBitsToDouble(var11[4]), Double.longBitsToDouble(var11[1]));
   }

   public void e(ej var1) {
      this.gD = false;
   }

   static {
      Object[] var22 = new Object[22];
      long[] var23 = new long[22];
      long var24 = 3405667340672703798L;
      var23[7] = var24;
      var24 = var23[7] ^ ((long)0 ^ var23[7]) & 4294967295L;
      var23[7] = var24;
      String var10000 = ooo00oo0Ooo0[0];
      if (ooo00oo0Ooo0[0] == null) {
         String var10001 = o0o000o0O0o0[0];
         if (o0o000o0O0o0[0] == null) {
            var22[13] = "洏洒ⴈ괏ⴅ洑\ued02\ued18괈곾洒\u2cf7곹\uecfa곲洉泱泺\uecf5곲ⳬ\uecee곱곰泩\uecfa\uecf1곸\u2cf5\ueced\uecf2\u2cf8\ued1a\ued07괊洇洎洅괙ⴌ곽⳺洆\ued0f괎洇洊洈괊\ued0dⳲ洉ⴈ곭괆泸⳾\uecf2곳⳹⳪\u2cf5ⳳ곸ⴍ洕\ued13洉ⴅ洃ⴌ곹광ⴓ괃곺\uecf6洊Ⳳ泷괇ⴋ괋洋곺ⴊ\ueced⳩\uecfe⳰\uecfd泯泲\ueced\u2cf4곷ⴎ괋\ued0b洏洐괇\ued09ⴉⴉ⳾괈ⴎ洑洋⳹\u2cf4⳱곰ⴊ泳\ued0a곽\ued06곸泳⳯泶\uecfa⳨\uecfa泲\uecf3괎ⴍ\ued11\ued0f괒\ued1a洖괇洊괓\ued08\uecf6괐괊\ued0d괆곱洋곹Ⳳ\uecf0괃泮\uecf6공泯泳\uecee곭ⳬ\ueceaⳲ괈\ued10ⴍ괋洏괃洉괗ⴑ\uecf8괆ⴎ괍괊ⴌ곳泹곳ⳮ\u2cf6\uecf0洃Ⳬ\u2cf7\uece8⳽泯\uecfa泲\uecea注곷ⴖ\ued16\ued10ⴓ괍洏광\ued01洖ⴓⴑ\ued0eⴑ\ued0d곲\ued0b\uecfa泶泸洋괈Ⳮ\ued08\ueceb\u2cf6泶泽\uecef곰\u2cf6泭곦ⴔⴔ洏\ued07洉곽\ued05洗\ued15泺\uecf8\u2cf5"
               .toCharArray();
            var24 = 0L;
            var23[14] = var24;

            while ((int)var23[14] < ((char[])var22[13]).length) {
               ((char[])var22[13])[(int)var23[14]] = (char)(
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
                                                                                    (char)(((char[])var22[13])[(int)var23[14]] + (int)var23[14])
                                                                                       ^ (int)var23[14]
                                                                                 )
                                                                                 - 19024
                                                                           )
                                                                           - (int)var23[14]
                                                                     )
                                                                     + (int)var23[14]
                                                               )
                                                               << '\f'
                                                            | (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(((char[])var22[13])[(int)var23[14]] + (int)var23[14])
                                                                                       ^ (int)var23[14]
                                                                                 )
                                                                                 - 19024
                                                                           )
                                                                           - (int)var23[14]
                                                                     )
                                                                     + (int)var23[14]
                                                               )
                                                               >>> 4
                                                      )
                                                      >>> 11
                                                   | (char)(
                                                         (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(((char[])var22[13])[(int)var23[14]] + (int)var23[14])
                                                                                       ^ (int)var23[14]
                                                                                 )
                                                                                 - 19024
                                                                           )
                                                                           - (int)var23[14]
                                                                     )
                                                                     + (int)var23[14]
                                                               )
                                                               << '\f'
                                                            | (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(((char[])var22[13])[(int)var23[14]] + (int)var23[14])
                                                                                       ^ (int)var23[14]
                                                                                 )
                                                                                 - 19024
                                                                           )
                                                                           - (int)var23[14]
                                                                     )
                                                                     + (int)var23[14]
                                                               )
                                                               >>> 4
                                                      )
                                                      << 5
                                             )
                                             + '몧'
                                       )
                                       - (int)var23[14]
                                 )
                                 + (int)var23[14]
                           )
                           << 1
                        | (char)(
                              (char)(
                                    (char)(
                                          (char)(
                                                (char)(
                                                         (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(((char[])var22[13])[(int)var23[14]] + (int)var23[14])
                                                                                       ^ (int)var23[14]
                                                                                 )
                                                                                 - 19024
                                                                           )
                                                                           - (int)var23[14]
                                                                     )
                                                                     + (int)var23[14]
                                                               )
                                                               << '\f'
                                                            | (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(((char[])var22[13])[(int)var23[14]] + (int)var23[14])
                                                                                       ^ (int)var23[14]
                                                                                 )
                                                                                 - 19024
                                                                           )
                                                                           - (int)var23[14]
                                                                     )
                                                                     + (int)var23[14]
                                                               )
                                                               >>> 4
                                                      )
                                                      >>> 11
                                                   | (char)(
                                                         (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(((char[])var22[13])[(int)var23[14]] + (int)var23[14])
                                                                                       ^ (int)var23[14]
                                                                                 )
                                                                                 - 19024
                                                                           )
                                                                           - (int)var23[14]
                                                                     )
                                                                     + (int)var23[14]
                                                               )
                                                               << '\f'
                                                            | (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(((char[])var22[13])[(int)var23[14]] + (int)var23[14])
                                                                                       ^ (int)var23[14]
                                                                                 )
                                                                                 - 19024
                                                                           )
                                                                           - (int)var23[14]
                                                                     )
                                                                     + (int)var23[14]
                                                               )
                                                               >>> 4
                                                      )
                                                      << 5
                                             )
                                             + '몧'
                                       )
                                       - (int)var23[14]
                                 )
                                 + (int)var23[14]
                           )
                           >>> 15
                  )
               );
               var24 = (long)((int)var23[14] + 1);
               var23[14] = var24;
            }

            var10001 = o0o000o0O0o0[0] = new String((char[])var22[13]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var22[21] = var10000.toCharArray();
      var24 = -397854074164552735L;
      var23[12] = var24;
      var24 = var23[12] ^ ((long)152 << 32 ^ var23[12]) & -4294967296L;
      var23[12] = var24;
      var24 = 6383253406728313543L;
      var23[8] = var24;
      var24 = var23[8] ^ ((long)0 ^ var23[8]) & 4294967295L;
      var23[8] = var24;

      while ((int)var23[8] < (int)(var23[12] >>> 32)) {
         char[] var43 = (char[])var22[21];
         int var46 = (int)var23[8];
         var24 = var23[8] ^ (var23[8] ^ var23[8] + 1L) & 4294967295L;
         var23[8] = var24;
         var24 = var23[8] ^ ((long)var43[var46] << 32 ^ var23[8]) & -4294967296L;
         var23[8] = var24;
         char[] var44 = (char[])var22[21];
         var46 = (int)var23[8];
         var24 = var23[8] ^ (var23[8] ^ var23[8] + 1L) & 4294967295L;
         var23[8] = var24;
         char var45 = var44[var46];
         var24 = -1907235699942744870L;
         var23[6] = var24;
         var24 = var23[6] ^ ((long)var45 ^ var23[6]) & 4294967295L;
         var23[6] = var24;
         var24 = var23[6] ^ ((long)((int)(var23[8] >>> 32) << 16 | (int)var23[6]) << 32 ^ var23[6]) & -4294967296L;
         var23[6] = var24;
         var22[1] = new char[(int)(var23[6] >>> 32)];
         var24 = var23[7] ^ (0L ^ var23[7]) & -4294967296L;
         var23[7] = var24;

         while ((int)(var23[7] >>> 32) < (int)(var23[6] >>> 32)) {
            ((char[])var22[1])[(int)(var23[7] >>> 32)] = ((char[])var22[21])[(int)var23[8] + (int)(var23[7] >>> 32)];
            var24 = var23[7] + 4294967296L;
            var23[7] = var24;
         }

         var46 = (int)var23[7];
         var24 = var23[7] ^ (var23[7] ^ var23[7] + 1L) & 4294967295L;
         var23[7] = var24;
         oO00O0OO0ooO[var46] = new String((char[])var22[1]);
         var24 = var23[8] ^ ((long)((int)var23[8] + (int)(var23[6] >>> 32)) ^ var23[8]) & 4294967295L;
         var23[8] = var24;
      }

      dj = false;
   }

   public static double c(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : Math.min(var0, var4);
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
