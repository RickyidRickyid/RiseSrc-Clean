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

public class zl extends zg {
   public volatile Object ayR;
   public static Object[] O0OoOO0OOOOO = new Object[10];
   public static String[] oOo00Oo0OOo0 = new String[1];
   public volatile int ayV;
   public static String[] oo000o00Oo00 = new String[4];
   public static String ayN;
   public static String o0Oo000O0oO;
   public static Object o0o000o0O0o0;
   public static String ayO;
   public volatile int ayW = Integer.MIN_VALUE;
   public static Object[] ooo00oo0Ooo0;
   public static int ayQ;
   public volatile boolean ayM;
   public static String _obf_62;
   public volatile boolean ayT;
   public volatile Object ayS;
   public static int ayP;
   @EventLink
   public dk<Event_fi> ayX = this::c;
   @EventLink
   public dk<fh> ayY = var1 -> {
      if (this.ayT) {
         this.ayS = aHu != null ? aHu.bkd : null;
         this.ayT = false;
         this.oC();
      } else {
         this.ayS = null;
         this.ayT = false;
         this.oC();
      }
   };
   public static String _obf_63;
   public static String Oo0o00000O00;
   public static String oO00O0OO0ooO;
   public volatile Object ayU;
   private static int oO000O00OO00;
   private static boolean ooO00oO0OoO0;

   static {
      Object[] var22 = new Object[22];
      long[] var23 = new long[22];
      long var24 = 6337485220992077919L;
      var23[13] = var24;
      var24 = var23[13] ^ ((long)0 ^ var23[13]) & 4294967295L;
      var23[13] = var24;
      String var10000 = oOo00Oo0OOo0[0];
      if (oOo00Oo0OOo0[0] == null) {
         String var10001 = oo000o00Oo00[0];
         if (oo000o00Oo00[0] == null) {
            var22[1] = "\ude44\udef4\udea0텼턞턌퇿퇀퇁퀱큭탲탿팫펚퍣퍍팳틭튎퉣퉸헍헳픩픒풙풟퓦퓱푐푩혝훚횡횝흖흵휯ퟷ⠃⠌⡧⣼⤂⤾⥟⦿⤇⤜⫭⪍⩥⨹⯁⮏⯆⬙⭝Ⲱⳃ\u2cf7ⱇⱶ⸁⸵⻔ⵚ\u2d6aⴟⴰⶉⷂⱴⱐⲬⳓ⌠⌭⍤⌿⌖⋈⊰∋∐⇍Ↄ⇜ⅺⅧ\u209d ⁞⁆\u2069☟⛽⚣❴❴✤✯⟰␃⑮⒞⒏⓽┹┥◟╔㫱㫬㩺㩫㨑㨢㯩㬦㭫㭜㢐㣥㣵㠢㦍㹜㸘㻀㥷㥄㤓㧊㦱㠩㡲㡫㣳㣏㣱㬩㮞㬝㫼㪧㪏㨞㨞㗿㖲㗅㕠㒴㒌㓿㐽㑿㞒㘹㛠㛆㚸㝜㜑㟆㟬〣〸ぢザワㅀㅡ㆙ㄡ㋿㋅㉝㉈㈗㏧㏭㌯㍠㍧ಮఁోద\u0d97่ญ໎ຘൈഔ\u0dc8ඓ\u0dcc౺ౠಟଃଲ\u0b53\u0b84ୁ\u0ada૦\u0a7e\u0a46\u0a11৹়\u09c9ठࢱࣱࣨ࠱࠰ࡴ\u0604ؙۍݼݽܤߌߪߍѝѓұӥՙ֝׀ԚԒ˞ɽȚȮΠΎϋ̵\u009e®úô.ƒ๐\u0ef9໙ຮᅙᅵᆙၚဩၾၯႚჳፋ፡ᎍፉዝዐኟቃሑᖕᖥ"
               .toCharArray();
            var24 = 0L;
            var23[20] = var24;

            while ((int)var23[20] < ((char[])var22[1]).length) {
               ((char[])var22[1])[(int)var23[20]] = (char)(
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
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          >>> 6
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          << '\n'
                                                                                 )
                                                                                 >>> '\n'
                                                                              | (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          >>> 6
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          << '\n'
                                                                                 )
                                                                                 << 6
                                                                        )
                                                                        ^ 17708
                                                                  )
                                                                  - (int)var23[20]
                                                            )
                                                            << 14
                                                         | (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          >>> 6
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          << '\n'
                                                                                 )
                                                                                 >>> '\n'
                                                                              | (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          >>> 6
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          << '\n'
                                                                                 )
                                                                                 << 6
                                                                        )
                                                                        ^ 17708
                                                                  )
                                                                  - (int)var23[20]
                                                            )
                                                            >>> 2
                                                   )
                                                   - 10791
                                             )
                                             - 15900
                                       )
                                       + (int)var23[20]
                                 )
                                 + (int)var23[20]
                           )
                           >>> 11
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
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          >>> 6
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          << '\n'
                                                                                 )
                                                                                 >>> '\n'
                                                                              | (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          >>> 6
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          << '\n'
                                                                                 )
                                                                                 << 6
                                                                        )
                                                                        ^ 17708
                                                                  )
                                                                  - (int)var23[20]
                                                            )
                                                            << 14
                                                         | (char)(
                                                               (char)(
                                                                     (char)(
                                                                           (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          >>> 6
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          << '\n'
                                                                                 )
                                                                                 >>> '\n'
                                                                              | (char)(
                                                                                    (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          >>> 6
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(-((char[])var22[1])[(int)var23[20]]) >>> 3
                                                                                                      | (char)(-((char[])var22[1])[(int)var23[20]]) << '\r'
                                                                                                )
                                                                                                ^ (int)var23[20]
                                                                                          )
                                                                                          << '\n'
                                                                                 )
                                                                                 << 6
                                                                        )
                                                                        ^ 17708
                                                                  )
                                                                  - (int)var23[20]
                                                            )
                                                            >>> 2
                                                   )
                                                   - 10791
                                             )
                                             - 15900
                                       )
                                       + (int)var23[20]
                                 )
                                 + (int)var23[20]
                           )
                           << 5
                  )
               );
               var24 = (long)((int)var23[20] + 1);
               var23[20] = var24;
            }

            var10001 = oo000o00Oo00[0] = new String((char[])var22[1]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var22[7] = var10000.toCharArray();
      var24 = -5495800264173860645L;
      var23[12] = var24;
      var24 = var23[12] ^ ((long)181 << 32 ^ var23[12]) & -4294967296L;
      var23[12] = var24;
      var24 = -2414914824049824456L;
      var23[5] = var24;
      var24 = var23[5] ^ ((long)0 << 32 ^ var23[5]) & -4294967296L;
      var23[5] = var24;

      while ((int)(var23[5] >>> 32) < (int)(var23[12] >>> 32)) {
         char[] var43 = (char[])var22[7];
         int var48 = (int)(var23[5] >>> 32);
         var24 = var23[5] + 4294967296L;
         var23[5] = var24;
         char var44 = var43[var48];
         var24 = -916470491579865006L;
         var23[11] = var24;
         var24 = var23[11] ^ ((long)var44 << 32 ^ var23[11]) & -4294967296L;
         var23[11] = var24;
         char[] var45 = (char[])var22[7];
         var48 = (int)(var23[5] >>> 32);
         var24 = var23[5] + 4294967296L;
         var23[5] = var24;
         var24 = var23[5] ^ ((long)var45[var48] ^ var23[5]) & 4294967295L;
         var23[5] = var24;
         var24 = var23[11] ^ ((long)((int)(var23[11] >>> 32) << 16 | (int)var23[5]) ^ var23[11]) & 4294967295L;
         var23[11] = var24;
         var22[8] = new char[(int)var23[11]];
         var24 = var23[13] ^ (0L ^ var23[13]) & -4294967296L;
         var23[13] = var24;

         while ((int)(var23[13] >>> 32) < (int)var23[11]) {
            ((char[])var22[8])[(int)(var23[13] >>> 32)] = ((char[])var22[7])[(int)(var23[5] >>> 32) + (int)(var23[13] >>> 32)];
            var24 = var23[13] + 4294967296L;
            var23[13] = var24;
         }

         var48 = (int)var23[13];
         var24 = var23[13] ^ (var23[13] ^ var23[13] + 1L) & 4294967295L;
         var23[13] = var24;
         O0OoOO0OOOOO[var48] = new String((char[])var22[8]);
         var24 = var23[5] ^ ((long)((int)(var23[5] >>> 32) + (int)var23[11]) << 32 ^ var23[5]) & -4294967296L;
         var23[5] = var24;
      }

      ayQ = 100;
      ayP = 5;
      var10000 = oO00O0OO0ooO;
      if (oO00O0OO0ooO == null) {
         var10000 = oO00O0OO0ooO = (String)O0OoOO0OOOOO[4] + (String)O0OoOO0OOOOO[5];
      }

      ayO = var10000;
      var10000 = _obf_62;
      if (_obf_62 == null) {
         var10000 = _obf_62 = (String)O0OoOO0OOOOO[1] + (String)O0OoOO0OOOOO[9];
      }

      ayN = var10000;
   }

   public void oC() {
      this.ayM = false;
      this.ayR = null;
      this.ayU = null;
      this.ayV = 0;
      this.ayW = Integer.MIN_VALUE;
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var28 = new Object[26];
      long[] var29 = new long[26];
      Object[] var10000 = ooo00oo0Ooo0;
      if (ooo00oo0Ooo0 == null) {
         var10000 = ooo00oo0Ooo0 = new Object[1];
         var28[22] = new byte[16];
         ((byte[])var28[22])[9] = -2;
         ((byte[])var28[22])[0] = -94;
         ((byte[])var28[22])[4] = 17;
         ((byte[])var28[22])[5] = -76;
         ((byte[])var28[22])[13] = 106;
         ((byte[])var28[22])[12] = 28;
         ((byte[])var28[22])[11] = -18;
         ((byte[])var28[22])[6] = 58;
         ((byte[])var28[22])[2] = -13;
         ((byte[])var28[22])[8] = -67;
         ((byte[])var28[22])[7] = -69;
         ((byte[])var28[22])[15] = -46;
         ((byte[])var28[22])[10] = 103;
         ((byte[])var28[22])[14] = 29;
         ((byte[])var28[22])[3] = 26;
         ((byte[])var28[22])[1] = -106;
         var10000[0] = (byte[])var28[22];
      }

      var28[9] = (byte[])var10000[0];
      if (o0o000o0O0o0 == null) {
         var28[17] = new byte[32];
         ((byte[])var28[17])[28] = -68;
         ((byte[])var28[17])[3] = 61;
         ((byte[])var28[17])[5] = -19;
         ((byte[])var28[17])[10] = 96;
         ((byte[])var28[17])[11] = 57;
         ((byte[])var28[17])[1] = -128;
         ((byte[])var28[17])[24] = -68;
         ((byte[])var28[17])[12] = 64;
         ((byte[])var28[17])[30] = 7;
         ((byte[])var28[17])[22] = 77;
         ((byte[])var28[17])[27] = 64;
         ((byte[])var28[17])[6] = 42;
         ((byte[])var28[17])[13] = -10;
         ((byte[])var28[17])[4] = 90;
         ((byte[])var28[17])[14] = -36;
         ((byte[])var28[17])[19] = 61;
         ((byte[])var28[17])[21] = -58;
         ((byte[])var28[17])[29] = -21;
         ((byte[])var28[17])[18] = -25;
         ((byte[])var28[17])[25] = -123;
         ((byte[])var28[17])[8] = -56;
         ((byte[])var28[17])[0] = 42;
         ((byte[])var28[17])[26] = -8;
         ((byte[])var28[17])[15] = 14;
         ((byte[])var28[17])[20] = 59;
         ((byte[])var28[17])[16] = 112;
         ((byte[])var28[17])[9] = -60;
         ((byte[])var28[17])[17] = -116;
         ((byte[])var28[17])[2] = 11;
         ((byte[])var28[17])[7] = -62;
         ((byte[])var28[17])[31] = -89;
         ((byte[])var28[17])[23] = 127;
         var28[0] = new byte[((byte[])var28[9]).length + ((byte[])var28[17]).length];
         System.arraycopy((byte[])var28[9], 0, (byte[])var28[0], 0, ((byte[])var28[9]).length);
         System.arraycopy((byte[])var28[17], 0, (byte[])var28[0], ((byte[])var28[9]).length, ((byte[])var28[17]).length);
         String var37 = oo000o00Oo00[1];
         if (oo000o00Oo00[1] == null) {
            var28[2] = "曅웄뛅ꛇ蛄섥\uf6c0囀⛃曃\ue6c1ᛂ囌뛌㛂曂囌턣".toCharArray();
            long var30 = 0L;
            var29[24] = var30;

            while ((int)var29[24] < ((char[])var28[2]).length) {
               ((char[])var28[2])[(int)var29[24]] = (char)(
                  (char)(
                     -(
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
                                                                           -(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(~((char[])var28[2])[(int)var29[24]]) << 1
                                                                                          | (char)(~((char[])var28[2])[(int)var29[24]]) >>> 15
                                                                                    )
                                                                                    ^ 23114
                                                                              )
                                                                           )
                                                                        )
                                                                        - (int)var29[24]
                                                                  )
                                                                  ^ '꣢'
                                                            )
                                                         )
                                                      )
                                                      + '芗'
                                                )
                                                + 25514
                                          )
                                       )
                                       >>> '\r'
                                    | (char)(
                                          (char)(
                                             (char)(
                                                   (char)(
                                                         -(
                                                            (char)(
                                                               (char)(
                                                                     (char)(
                                                                           -(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(~((char[])var28[2])[(int)var29[24]]) << 1
                                                                                          | (char)(~((char[])var28[2])[(int)var29[24]]) >>> 15
                                                                                    )
                                                                                    ^ 23114
                                                                              )
                                                                           )
                                                                        )
                                                                        - (int)var29[24]
                                                                  )
                                                                  ^ '꣢'
                                                            )
                                                         )
                                                      )
                                                      + '芗'
                                                )
                                                + 25514
                                          )
                                       )
                                       << 3
                              )
                              - 14661
                        )
                     )
                  )
               );
               var30 = (long)((int)var29[24] + 1);
               var29[24] = var30;
            }

            var37 = oo000o00Oo00[1] = new String((char[])var28[2]);
         }

         var28[16] = SecretKeyFactory.getInstance(var37);
         var28[7] = new byte[16];
         ((byte[])var28[7])[0] = -39;
         ((byte[])var28[7])[1] = -115;
         ((byte[])var28[7])[5] = -1;
         ((byte[])var28[7])[14] = 2;
         ((byte[])var28[7])[11] = -32;
         ((byte[])var28[7])[13] = -41;
         ((byte[])var28[7])[7] = 91;
         ((byte[])var28[7])[3] = 106;
         ((byte[])var28[7])[12] = -102;
         ((byte[])var28[7])[9] = 15;
         ((byte[])var28[7])[6] = -15;
         ((byte[])var28[7])[4] = -120;
         ((byte[])var28[7])[8] = -43;
         ((byte[])var28[7])[10] = -117;
         ((byte[])var28[7])[2] = 102;
         ((byte[])var28[7])[15] = 100;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var28[0], StandardCharsets.UTF_8).toCharArray(), (byte[])var28[7], 20, 256);
         var28[11] = ((SecretKeyFactory)var28[16]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var28[11];
         String var10003 = oo000o00Oo00[2];
         if (oo000o00Oo00[2] == null) {
            var28[2] = "銖犏ʐ".toCharArray();
            long var33 = 0L;
            var29[24] = var33;

            while ((int)var29[24] < ((char[])var28[2]).length) {
               ((char[])var28[2])[(int)var29[24]] = (char)(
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
                                                                                                            ((char[])var28[2])[(int)var29[24]] + (int)var29[24]
                                                                                                         )
                                                                                                         ^ 3243
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 7822
                                                                                       )
                                                                                       ^ '訣'
                                                                                 )
                                                                              )
                                                                              + '︠'
                                                                        )
                                                                        >>> 1
                                                                     | (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            ((char[])var28[2])[(int)var29[24]] + (int)var29[24]
                                                                                                         )
                                                                                                         ^ 3243
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 7822
                                                                                       )
                                                                                       ^ '訣'
                                                                                 )
                                                                              )
                                                                              + '︠'
                                                                        )
                                                                        << 15
                                                               )
                                                               - 30866
                                                         )
                                                         ^ (int)var29[24]
                                                   )
                                                   ^ '쐥'
                                             )
                                             + 24987
                                       )
                                       + '캑'
                                 )
                                 - 23383
                           )
                           >>> '\n'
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
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            ((char[])var28[2])[(int)var29[24]] + (int)var29[24]
                                                                                                         )
                                                                                                         ^ 3243
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 7822
                                                                                       )
                                                                                       ^ '訣'
                                                                                 )
                                                                              )
                                                                              + '︠'
                                                                        )
                                                                        >>> 1
                                                                     | (char)(
                                                                           (char)(
                                                                                 (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                -(
                                                                                                   (char)(
                                                                                                      (char)(
                                                                                                            ((char[])var28[2])[(int)var29[24]] + (int)var29[24]
                                                                                                         )
                                                                                                         ^ 3243
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                             - 7822
                                                                                       )
                                                                                       ^ '訣'
                                                                                 )
                                                                              )
                                                                              + '︠'
                                                                        )
                                                                        << 15
                                                               )
                                                               - 30866
                                                         )
                                                         ^ (int)var29[24]
                                                   )
                                                   ^ '쐥'
                                             )
                                             + 24987
                                       )
                                       + '캑'
                                 )
                                 - 23383
                           )
                           << 6
                  )
               );
               var33 = (long)((int)var29[24] + 1);
               var29[24] = var33;
            }

            var10003 = oo000o00Oo00[2] = new String((char[])var28[2]);
         }

         SecretKeySpec var38 = new SecretKeySpec(var10002, var10003);
         o0o000o0O0o0 = var38;
      }

      var28[14] = Base64.getDecoder().decode(var1);
      var28[15] = Arrays.copyOfRange((byte[])var28[14], 0, 16);
      var28[3] = Arrays.copyOfRange((byte[])var28[14], 16, ((byte[])var28[14]).length);
      String var39 = oo000o00Oo00[3];
      if (oo000o00Oo00[3] == null) {
         var28[2] = "\ued4d\ued38\ued25\ued10\ued53\ued3b\ued41\ued14\ued44\ued3e\ued3d\ued2c\ued0d\ued41\ued33\ued37\ued20\ued7c\ued80\ued28".toCharArray();
         long var35 = 0L;
         var29[24] = var35;

         while ((int)var29[24] < ((char[])var28[2]).length) {
            ((char[])var28[2])[(int)var29[24]] = (char)(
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
                                                                                          ~(
                                                                                             (char)(
                                                                                                (char)(
                                                                                                      (char)(
                                                                                                            (char)(
                                                                                                                  ((char[])var28[2])[(int)var29[24]]
                                                                                                                     - (int)var29[24]
                                                                                                               )
                                                                                                               ^ (int)var29[24]
                                                                                                         )
                                                                                                         ^ '꤯'
                                                                                                   )
                                                                                                   ^ 6307
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       ^ (int)var29[24]
                                                                                 )
                                                                                 - (int)var29[24]
                                                                           )
                                                                           ^ (int)var29[24]
                                                                     )
                                                                  )
                                                               )
                                                               - 20755
                                                         )
                                                         - 27441
                                                   )
                                                   - (int)var29[24]
                                             )
                                             ^ '\uef14'
                                       )
                                       - '軆'
                                 )
                                 - 26800
                           )
                           + 'ꡍ'
                     )
                     + (int)var29[24]
               )
            );
            var35 = (long)((int)var29[24] + 1);
            var29[24] = var35;
         }

         var39 = oo000o00Oo00[3] = new String((char[])var28[2]);
      }

      var28[23] = Cipher.getInstance(var39);
      ((Cipher)var28[23]).init(2, (SecretKey)o0o000o0O0o0, new IvParameterSpec((byte[])var28[15]));
      var28[10] = ((Cipher)var28[23]).doFinal((byte[])var28[3]);
      return oOo00Oo0OOo0[var0] = new String((byte[])var28[10], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @Override
   public String getReason() {
      String var10000 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10000 = o0Oo000O0oO = "hypixelipno" + "scoreboard";
      }

      return var10000;
   }

   @Override
   public boolean or() {
      long[] var7 = new long[5];
      if (aHu == null || aHu.bki == null || aHu.bkd == null || aHu.BR()) {
         this.ayS = null;
         this.ayT = false;
         this.oC();
         return false;
      } else if (this.ayS == aHu.bkd) {
         return false;
      } else if (this.ayM && this.ayR == aHu.bkd) {
         return true;
      } else if (aHu.bki.aUE < 150) {
         return false;
      } else if (!ahm.wl()) {
         return false;
      } else {
         if (this.ayU != aHu.bkd) {
            this.ayU = aHu.bkd;
            this.ayV = 0;
            this.ayW = Integer.MIN_VALUE;
         }

         if (ahm.wg()) {
            this.ayV = 0;
            this.ayW = Integer.MIN_VALUE;
            return false;
         } else {
            long var8 = -1798935791897446272L;
            var7[0] = var8;
            var8 = var7[0] ^ ((long)aHu.bki.aUE << 32 ^ var7[0]) & -4294967296L;
            var7[0] = var8;
            if (this.ayW == Integer.MIN_VALUE || (int)(var7[0] >>> 32) - this.ayW >= 100) {
               this.ayV++;
               this.ayW = (int)(var7[0] >>> 32);
            }

            if (this.ayV >= 5) {
               this.ayM = true;
               this.ayR = aHu.bkd;
            }

            return this.ayM;
         }
      }
   }

   public void c(Event_fi var1) {
      Object[] var7 = new Object[5];
      if (var1.ds() instanceof net.minecraft.network.play.server.c && aHu != null && aHu.bkd != null) {
         var7[2] = var1.ds();
         var7[3] = ((net.minecraft.network.play.server.c)var7[2]).Ey() != null ? ((net.minecraft.network.play.server.c)var7[2]).Ey().asc() : "";
         if ((String)var7[3] != null) {
            String var10000 = (String)var7[3];
            String var10001 = _obf_63;
            if (_obf_63 == null) {
               var10001 = _obf_63 = "You were spawned in" + " Limbo.";
            }

            if (!var10000.contains(var10001)) {
               var10000 = (String)var7[3];
               var10001 = Oo0o00000O00;
               if (Oo0o00000O00 == null) {
                  var10001 = Oo0o00000O00 = "You are AFK, Move around" + " to return from AFK.";
               }

               if (!var10000.contains(var10001)) {
                  return;
               }
            }

            this.ayS = aHu.bkd;
            this.ayT = true;
            this.oC();
         }
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
