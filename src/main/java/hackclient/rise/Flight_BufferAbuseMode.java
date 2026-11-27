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

public class Flight_BufferAbuseMode extends aks<FlightModule> {
   @EventLink
   public dk<Event_ep> FI;
   public static Object[] o0Oo000O0oO = new Object[2];
   public NumberValue FG = new NumberValue("Speed", this, 1, 0.1, 9.5, 0.1);
   @EventLink
   public dk<Event_fj> FL;
   public static Object Oo0o00000O00;
   @EventLink
   public dk<ej> FJ;
   public static Object[] _obf_40;
   public static String[] _obf_41 = new String[4];
   public BooleanValue FH = new BooleanValue("Send Flying", this, false);
   public static String[] oO00O0OO0ooO = new String[1];
   @EventLink
   public dk<Event_ea> FK;
   private static int ooo00oo0Ooo0;
   private static boolean o0o000o0O0o0;

   public void c(Event_ep var1) {
      long[] var6 = new long[3];
      long var7 = (long)Float.floatToRawIntBits(this.FG.xq().floatValue());
      var6[0] = var7;
      var1.setSpeed((double)Float.intBitsToFloat((int)var6[0]));
   }

   public Flight_BufferAbuseMode(String var1, FlightModule var2) {
      super(var1, var2);
      this.FI = this::c;
      this.FJ = this::f;
      this.FK = Flight_BufferAbuseMode::c;
      this.FL = this::h;
   }

   public void h(Event_fj var1) {
      Object[] var5 = new Object[3];
      if (!this.FH.xq()) {
         var5[1] = var1.ds();
         if ((Packet)var5[1] instanceof net.minecraft.network.play.client.e) {
            var5[2] = (net.minecraft.network.play.client.e)((Packet)var5[1]);
            if (!((net.minecraft.network.play.client.e)var5[2]).isMoving() && !bb.aW()) {
               var1.cF();
            }
         }
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var30 = new Object[28];
      long[] var31 = new long[28];
      Object[] var10000 = _obf_40;
      if (_obf_40 == null) {
         var10000 = _obf_40 = new Object[1];
         var30[7] = new byte[16];
         ((byte[])var30[7])[7] = 82;
         ((byte[])var30[7])[13] = -7;
         ((byte[])var30[7])[11] = 27;
         ((byte[])var30[7])[2] = 127;
         ((byte[])var30[7])[3] = -86;
         ((byte[])var30[7])[14] = -27;
         ((byte[])var30[7])[4] = 92;
         ((byte[])var30[7])[10] = 91;
         ((byte[])var30[7])[12] = -40;
         ((byte[])var30[7])[9] = 123;
         ((byte[])var30[7])[8] = -28;
         ((byte[])var30[7])[15] = 93;
         ((byte[])var30[7])[0] = 43;
         ((byte[])var30[7])[6] = -84;
         ((byte[])var30[7])[5] = 26;
         ((byte[])var30[7])[1] = 44;
         var10000[0] = (byte[])var30[7];
      }

      var30[4] = (byte[])var10000[0];
      if (Oo0o00000O00 == null) {
         var30[14] = new byte[32];
         ((byte[])var30[14])[2] = -39;
         ((byte[])var30[14])[11] = -123;
         ((byte[])var30[14])[26] = -11;
         ((byte[])var30[14])[21] = 3;
         ((byte[])var30[14])[13] = 43;
         ((byte[])var30[14])[8] = -107;
         ((byte[])var30[14])[10] = -40;
         ((byte[])var30[14])[1] = -123;
         ((byte[])var30[14])[14] = -66;
         ((byte[])var30[14])[30] = -12;
         ((byte[])var30[14])[3] = -60;
         ((byte[])var30[14])[12] = 103;
         ((byte[])var30[14])[23] = 91;
         ((byte[])var30[14])[24] = 121;
         ((byte[])var30[14])[0] = -22;
         ((byte[])var30[14])[6] = -122;
         ((byte[])var30[14])[29] = -44;
         ((byte[])var30[14])[31] = -59;
         ((byte[])var30[14])[18] = -120;
         ((byte[])var30[14])[16] = 78;
         ((byte[])var30[14])[22] = 102;
         ((byte[])var30[14])[27] = -94;
         ((byte[])var30[14])[17] = 43;
         ((byte[])var30[14])[5] = -6;
         ((byte[])var30[14])[7] = 91;
         ((byte[])var30[14])[25] = 87;
         ((byte[])var30[14])[15] = 110;
         ((byte[])var30[14])[19] = -114;
         ((byte[])var30[14])[28] = 21;
         ((byte[])var30[14])[4] = -79;
         ((byte[])var30[14])[20] = 4;
         ((byte[])var30[14])[9] = 110;
         var30[17] = new byte[((byte[])var30[4]).length + ((byte[])var30[14]).length];
         System.arraycopy((byte[])var30[4], 0, (byte[])var30[17], 0, ((byte[])var30[4]).length);
         System.arraycopy((byte[])var30[14], 0, (byte[])var30[17], ((byte[])var30[4]).length, ((byte[])var30[14]).length);
         String var39 = _obf_41[1];
         if (_obf_41[1] == null) {
            var30[15] = "췎춖춺춞춦쵖췪츲칞츮춮칂츒츚췚춮춒쵒".toCharArray();
            long var32 = 0L;
            var31[3] = var32;

            while ((int)var31[3] < ((char[])var30[15]).length) {
               ((char[])var30[15])[(int)var31[3]] = (char)(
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
                                                            (char)((char)((char)(((char[])var30[15])[(int)var31[3]] - (int)var31[3]) + 7937) + (int)var31[3])
                                                                  >>> 11
                                                               | (char)(
                                                                     (char)((char)(((char[])var30[15])[(int)var31[3]] - (int)var31[3]) + 7937) + (int)var31[3]
                                                                  )
                                                                  << 5
                                                         )
                                                      )
                                                   )
                                                )
                                             )
                                             + '踃'
                                       )
                                    )
                                 )
                              )
                           )
                           >>> 7
                        | (char)(
                              ~(
                                 (char)(
                                    ~(
                                       (char)(
                                          (char)(
                                                ~(
                                                   (char)(
                                                      ~(
                                                         (char)(
                                                            (char)((char)((char)(((char[])var30[15])[(int)var31[3]] - (int)var31[3]) + 7937) + (int)var31[3])
                                                                  >>> 11
                                                               | (char)(
                                                                     (char)((char)(((char[])var30[15])[(int)var31[3]] - (int)var31[3]) + 7937) + (int)var31[3]
                                                                  )
                                                                  << 5
                                                         )
                                                      )
                                                   )
                                                )
                                             )
                                             + '踃'
                                       )
                                    )
                                 )
                              )
                           )
                           << '\t'
                  )
               );
               var32 = (long)((int)var31[3] + 1);
               var31[3] = var32;
            }

            var39 = _obf_41[1] = new String((char[])var30[15]);
         }

         var30[22] = SecretKeyFactory.getInstance(var39);
         var30[5] = new byte[16];
         ((byte[])var30[5])[14] = -3;
         ((byte[])var30[5])[3] = 84;
         ((byte[])var30[5])[8] = -5;
         ((byte[])var30[5])[9] = -118;
         ((byte[])var30[5])[7] = -51;
         ((byte[])var30[5])[0] = -121;
         ((byte[])var30[5])[12] = -126;
         ((byte[])var30[5])[10] = -51;
         ((byte[])var30[5])[15] = 72;
         ((byte[])var30[5])[5] = 101;
         ((byte[])var30[5])[13] = -4;
         ((byte[])var30[5])[6] = -92;
         ((byte[])var30[5])[1] = 9;
         ((byte[])var30[5])[2] = -1;
         ((byte[])var30[5])[4] = 110;
         ((byte[])var30[5])[11] = 36;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var30[17], StandardCharsets.UTF_8).toCharArray(), (byte[])var30[5], 6, 256);
         var30[2] = ((SecretKeyFactory)var30[22]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var30[2];
         String var10003 = _obf_41[2];
         if (_obf_41[2] == null) {
            var30[15] = "틄퇃퐂".toCharArray();
            long var35 = 0L;
            var31[3] = var35;

            while ((int)var31[3] < ((char[])var30[15]).length) {
               ((char[])var30[15])[(int)var31[3]] = (char)(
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
                                                                           ~(
                                                                              (char)(
                                                                                 (char)((char)(((char[])var30[15])[(int)var31[3]] + '퓗') - '\ude0c')
                                                                                    + (int)var31[3]
                                                                              )
                                                                           )
                                                                        )
                                                                        ^ '\ud8c8'
                                                                  )
                                                               )
                                                            )
                                                            ^ 23927
                                                      )
                                                      << '\n'
                                                   | (char)(
                                                         (char)(
                                                               ~(
                                                                  (char)(
                                                                     (char)(
                                                                           ~(
                                                                              (char)(
                                                                                 (char)((char)(((char[])var30[15])[(int)var31[3]] + '퓗') - '\ude0c')
                                                                                    + (int)var31[3]
                                                                              )
                                                                           )
                                                                        )
                                                                        ^ '\ud8c8'
                                                                  )
                                                               )
                                                            )
                                                            ^ 23927
                                                      )
                                                      >>> 6
                                             )
                                             - (int)var31[3]
                                       )
                                       ^ 16656
                                 )
                                 ^ (int)var31[3]
                           )
                           >>> 15
                        | (char)(
                              (char)(
                                    (char)(
                                          (char)(
                                                (char)(
                                                         (char)(
                                                               ~(
                                                                  (char)(
                                                                     (char)(
                                                                           ~(
                                                                              (char)(
                                                                                 (char)((char)(((char[])var30[15])[(int)var31[3]] + '퓗') - '\ude0c')
                                                                                    + (int)var31[3]
                                                                              )
                                                                           )
                                                                        )
                                                                        ^ '\ud8c8'
                                                                  )
                                                               )
                                                            )
                                                            ^ 23927
                                                      )
                                                      << '\n'
                                                   | (char)(
                                                         (char)(
                                                               ~(
                                                                  (char)(
                                                                     (char)(
                                                                           ~(
                                                                              (char)(
                                                                                 (char)((char)(((char[])var30[15])[(int)var31[3]] + '퓗') - '\ude0c')
                                                                                    + (int)var31[3]
                                                                              )
                                                                           )
                                                                        )
                                                                        ^ '\ud8c8'
                                                                  )
                                                               )
                                                            )
                                                            ^ 23927
                                                      )
                                                      >>> 6
                                             )
                                             - (int)var31[3]
                                       )
                                       ^ 16656
                                 )
                                 ^ (int)var31[3]
                           )
                           << 1
                  )
               );
               var35 = (long)((int)var31[3] + 1);
               var31[3] = var35;
            }

            var10003 = _obf_41[2] = new String((char[])var30[15]);
         }

         SecretKeySpec var40 = new SecretKeySpec(var10002, var10003);
         Oo0o00000O00 = var40;
      }

      var30[12] = Base64.getDecoder().decode(var1);
      var30[27] = Arrays.copyOfRange((byte[])var30[12], 0, 16);
      var30[9] = Arrays.copyOfRange((byte[])var30[12], 16, ((byte[])var30[12]).length);
      String var41 = _obf_41[3];
      if (_obf_41[3] == null) {
         var30[15] = "᩷᩷쩷\u0a78詸뉸쩸詹ꉸ\uea78䩸\uea78啕䉸\uda78\ue278ɸ喝\uf278䩸".toCharArray();
         long var37 = 0L;
         var31[3] = var37;

         while ((int)var31[3] < ((char[])var30[15]).length) {
            ((char[])var30[15])[(int)var31[3]] = (char)(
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
                                                                              ~(
                                                                                 (char)(
                                                                                    -(
                                                                                       (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              -((char[])var30[15])[(int)var31[3]]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     - (int)var31[3]
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                         - (int)var31[3]
                                                                                                   )
                                                                                                   - '褾'
                                                                                             )
                                                                                             - 3238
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
                                                                                                      (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              -((char[])var30[15])[(int)var31[3]]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     - (int)var31[3]
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                         - (int)var31[3]
                                                                                                   )
                                                                                                   - '褾'
                                                                                             )
                                                                                             - 3238
                                                                                       )
                                                                                    )
                                                                                 )
                                                                              )
                                                                           )
                                                                           >>> '\r'
                                                                  )
                                                                  - 25470
                                                            )
                                                         )
                                                      )
                                                      + 9534
                                                )
                                                - 1035
                                          )
                                          + '론'
                                    )
                                    - (int)var31[3]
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
                                                                              ~(
                                                                                 (char)(
                                                                                    -(
                                                                                       (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              -((char[])var30[15])[(int)var31[3]]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     - (int)var31[3]
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                         - (int)var31[3]
                                                                                                   )
                                                                                                   - '褾'
                                                                                             )
                                                                                             - 3238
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
                                                                                                      (char)(
                                                                                                            ~(
                                                                                                               (char)(
                                                                                                                  (char)(
                                                                                                                        ~(
                                                                                                                           (char)(
                                                                                                                              -((char[])var30[15])[(int)var31[3]]
                                                                                                                           )
                                                                                                                        )
                                                                                                                     )
                                                                                                                     - (int)var31[3]
                                                                                                               )
                                                                                                            )
                                                                                                         )
                                                                                                         - (int)var31[3]
                                                                                                   )
                                                                                                   - '褾'
                                                                                             )
                                                                                             - 3238
                                                                                       )
                                                                                    )
                                                                                 )
                                                                              )
                                                                           )
                                                                           >>> '\r'
                                                                  )
                                                                  - 25470
                                                            )
                                                         )
                                                      )
                                                      + 9534
                                                )
                                                - 1035
                                          )
                                          + '론'
                                    )
                                    - (int)var31[3]
                              )
                           )
                        )
                        << 2
               )
            );
            var37 = (long)((int)var31[3] + 1);
            var31[3] = var37;
         }

         var41 = _obf_41[3] = new String((char[])var30[15]);
      }

      var30[10] = Cipher.getInstance(var41);
      ((Cipher)var30[10]).init(2, (SecretKey)Oo0o00000O00, new IvParameterSpec((byte[])var30[27]));
      var30[25] = ((Cipher)var30[10]).doFinal((byte[])var30[9]);
      return oO00O0OO0ooO[var0] = new String((byte[])var30[25], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public static void c(Event_ea var0) {
      var0.setSneak(false);
   }

   public void f(ej var1) {
      long[] var5 = new long[2];
      long var6 = (long)Float.floatToRawIntBits(this.FG.xq().floatValue());
      var5[1] = var6;
      aHu.bki.ug = Double.longBitsToDouble(-4766078479767192133L)
         + (aHu.aLB.ckO.RQ() ? (double)Float.intBitsToFloat((int)var5[1]) : 0.0)
         - (aHu.aLB.ckP.RQ() ? (double)Float.intBitsToFloat((int)var5[1]) : 0.0);
      if (aHu.bki.getDistance(aHu.bki.bnE, aHu.bki.bnF, aHu.bki.bnG) <= (double)(10.0F - Float.intBitsToFloat((int)var5[1])) - 0.15) {
         var1.cF();
      }
   }

   static {
      Object[] var22 = new Object[22];
      long[] var23 = new long[22];
      long var24 = 8124072209237335924L;
      var23[19] = var24;
      var24 = var23[19] ^ ((long)0 << 32 ^ var23[19]) & -4294967296L;
      var23[19] = var24;
      String var10000 = oO00O0OO0ooO[0];
      if (oO00O0OO0ooO[0] == null) {
         String var10001 = _obf_41[0];
         if (_obf_41[0] == null) {
            var22[6] = "뚭Ⴌ粢⪡풩효쪧ꪦ튥撛첣隙貘ᢗ鲟皕ꚝ⊓芒躑Ⲑ좘貎庍隌事傊袉⺈傇咆劅쪍䒃㪂⺁욉\uea7f쒇艽蹼䁻発\ue879癸遷䑶\ue075\uec74ᡳ\ue272ੱ\uf270\uec6fᩮ䙭扬♫\uf26a呩㱨\uf467ᩦ䩥".toCharArray();
            var24 = 0L;
            var23[21] = var24;

            while ((int)var23[21] < ((char[])var22[6]).length) {
               ((char[])var22[6])[(int)var23[21]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                    ~(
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
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                        ((char[])var22[6])[(int)var23[21]]
                                                                                                                           + 26479
                                                                                                                     )
                                                                                                                     + (int)var23[21]
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                        ((char[])var22[6])[(int)var23[21]]
                                                                                                                           + 26479
                                                                                                                     )
                                                                                                                     + (int)var23[21]
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                ^ 'ꨖ'
                                                                                          )
                                                                                          - '\ud9d1'
                                                                                    )
                                                                                    << 15
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   ~(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                        ((char[])var22[6])[(int)var23[21]]
                                                                                                                           + 26479
                                                                                                                     )
                                                                                                                     + (int)var23[21]
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                        ((char[])var22[6])[(int)var23[21]]
                                                                                                                           + 26479
                                                                                                                     )
                                                                                                                     + (int)var23[21]
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                ^ 'ꨖ'
                                                                                          )
                                                                                          - '\ud9d1'
                                                                                    )
                                                                                    >>> 1
                                                                           )
                                                                           + '釯'
                                                                     )
                                                                     ^ (int)var23[21]
                                                               )
                                                               ^ (int)var23[21]
                                                         )
                                                      )
                                                   )
                                                   - 1283
                                             )
                                             - 10276
                                       )
                                    )
                                 )
                                 << 1
                              | (char)(
                                    ~(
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
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                        ((char[])var22[6])[(int)var23[21]]
                                                                                                                           + 26479
                                                                                                                     )
                                                                                                                     + (int)var23[21]
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                        ((char[])var22[6])[(int)var23[21]]
                                                                                                                           + 26479
                                                                                                                     )
                                                                                                                     + (int)var23[21]
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                ^ 'ꨖ'
                                                                                          )
                                                                                          - '\ud9d1'
                                                                                    )
                                                                                    << 15
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   ~(
                                                                                                      (char)(
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                        ((char[])var22[6])[(int)var23[21]]
                                                                                                                           + 26479
                                                                                                                     )
                                                                                                                     + (int)var23[21]
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                        ((char[])var22[6])[(int)var23[21]]
                                                                                                                           + 26479
                                                                                                                     )
                                                                                                                     + (int)var23[21]
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                                ^ 'ꨖ'
                                                                                          )
                                                                                          - '\ud9d1'
                                                                                    )
                                                                                    >>> 1
                                                                           )
                                                                           + '釯'
                                                                     )
                                                                     ^ (int)var23[21]
                                                               )
                                                               ^ (int)var23[21]
                                                         )
                                                      )
                                                   )
                                                   - 1283
                                             )
                                             - 10276
                                       )
                                    )
                                 )
                                 >>> 15
                        )
                        - (int)var23[21]
                  )
               );
               var24 = (long)((int)var23[21] + 1);
               var23[21] = var24;
            }

            var10001 = _obf_41[0] = new String((char[])var22[6]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var22[15] = var10000.toCharArray();
      var24 = 7210440403563769081L;
      var23[1] = var24;
      var24 = var23[1] ^ ((long)20 ^ var23[1]) & 4294967295L;
      var23[1] = var24;
      var24 = var23[1] ^ (0L ^ var23[1]) & -4294967296L;
      var23[1] = var24;

      while ((int)(var23[1] >>> 32) < (int)var23[1]) {
         char[] var43 = (char[])var22[15];
         int var47 = (int)(var23[1] >>> 32);
         var24 = var23[1] + 4294967296L;
         var23[1] = var24;
         char var44 = var43[var47];
         var24 = -4397240706506414763L;
         var23[20] = var24;
         var24 = var23[20] ^ ((long)var44 << 32 ^ var23[20]) & -4294967296L;
         var23[20] = var24;
         char[] var45 = (char[])var22[15];
         var47 = (int)(var23[1] >>> 32);
         var24 = var23[1] + 4294967296L;
         var23[1] = var24;
         var24 = var23[19] ^ ((long)var45[var47] ^ var23[19]) & 4294967295L;
         var23[19] = var24;
         int var46 = (int)(var23[20] >>> 32) << 16 | (int)var23[19];
         var24 = 3506951373831029296L;
         var23[16] = var24;
         var24 = var23[16] ^ ((long)var46 << 32 ^ var23[16]) & -4294967296L;
         var23[16] = var24;
         var22[18] = new char[(int)(var23[16] >>> 32)];
         var24 = var23[20] ^ (0L ^ var23[20]) & 4294967295L;
         var23[20] = var24;

         while ((int)var23[20] < (int)(var23[16] >>> 32)) {
            ((char[])var22[18])[(int)var23[20]] = ((char[])var22[15])[(int)(var23[1] >>> 32) + (int)var23[20]];
            var24 = var23[20] ^ (var23[20] ^ var23[20] + 1L) & 4294967295L;
            var23[20] = var24;
         }

         var47 = (int)(var23[19] >>> 32);
         var24 = var23[19] + 4294967296L;
         var23[19] = var24;
         o0Oo000O0oO[var47] = new String((char[])var22[18]);
         var24 = var23[1] ^ ((long)((int)(var23[1] >>> 32) + (int)(var23[16] >>> 32)) << 32 ^ var23[1]) & -4294967296L;
         var23[1] = var24;
      }
   }

   @Override
   public void onDisable() {
      ait.stop();
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
