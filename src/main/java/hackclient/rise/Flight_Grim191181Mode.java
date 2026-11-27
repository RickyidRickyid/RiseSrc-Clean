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

public class Flight_Grim191181Mode extends aks<FlightModule> {
   public NumberValue Gf;
   public boolean Eq;
   @EventLink
   public dk<Event_ei> Gg;
   public BooleanValue Gd;
   public static Object oO00O0OO0ooO;
   @EventLink
   public dk<Event_fi> Gi;
   public static Object[] Oo0o00000O00;
   public static String o0Oo000O0oO;
   public static String[] _obf_38 = new String[1];
   public boolean Gc;
   @EventLink
   public dk<Event_fe> Gj;
   public static Object[] _obf_39 = new Object[4];
   private static int[] ooo00oo0Ooo0;
   public static String[] O0OoOO0OOOOO = new String[4];
   @EventLink
   public dk<ej> Gh;
   public NumberValue Ge;
   private static int o0o000o0O0o0;
   private static boolean oOo00Oo0OOo0;

   @Override
   public void onDisable() {
   }

   static {
      Object[] var25 = new Object[25];
      long[] var26 = new long[25];
      _OOOoo00o0();
      long var27 = -3561767800134570050L;
      var26[13] = var27;
      var27 = var26[13] ^ ((long)0 << 32 ^ var26[13]) & -4294967296L;
      var26[13] = var27;
      String var10000 = _obf_38[0];
      if (_obf_38[0] == null) {
         String var10001 = O0OoOO0OOOOO[0];
         if (O0OoOO0OOOOO[0] == null) {
            var25[4] = "삫먏끷꧓ꃣ顛鈃觻胓秳烷棿愯夛償䣛䂫㢧㈃⤇ₓᢋᅃ॔Ď露\uf0ba\ue954\ue12e\uda44텚줠섎릴뇾ꥴꅚ饌郢覌肢磨煮梘惚奄兺䦈䇂㦄ㅞ⨔ℾᨀᅮઅĽ﨑\uf105\uea1d\ue13d\ud919퉵줡싡몱뇱ꪑꈡ騱鋍諱苅穩犹橹拉嫡共䭥䇱㨩㍍⨡⋍᫅ቝ\u0a56"
               .toCharArray();
            var27 = 0L;
            var26[18] = var27;

            while ((int)var26[18] < ((char[])var25[4]).length) {
               ((char[])var25[4])[(int)var26[18]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                                (char)(
                                                      (char)(
                                                               (char)(
                                                                  (char)((char)(((char[])var25[4])[(int)var26[18]] + '\uf3c3') + (int)var26[18])
                                                                     ^ (int)var26[18]
                                                               )
                                                            )
                                                            >>> 11
                                                         | (char)(
                                                               (char)(
                                                                  (char)((char)(((char[])var25[4])[(int)var26[18]] + '\uf3c3') + (int)var26[18])
                                                                     ^ (int)var26[18]
                                                               )
                                                            )
                                                            << 5
                                                   )
                                                   + (int)var26[18]
                                             )
                                             >>> 7
                                          | (char)(
                                                (char)(
                                                      (char)(
                                                               (char)(
                                                                  (char)((char)(((char[])var25[4])[(int)var26[18]] + '\uf3c3') + (int)var26[18])
                                                                     ^ (int)var26[18]
                                                               )
                                                            )
                                                            >>> 11
                                                         | (char)(
                                                               (char)(
                                                                  (char)((char)(((char[])var25[4])[(int)var26[18]] + '\uf3c3') + (int)var26[18])
                                                                     ^ (int)var26[18]
                                                               )
                                                            )
                                                            << 5
                                                   )
                                                   + (int)var26[18]
                                             )
                                             << '\t'
                                    )
                                    - (int)var26[18]
                              )
                              ^ '굙'
                        )
                        ^ (int)var26[18]
                  )
               );
               var27 = (long)((int)var26[18] + 1);
               var26[18] = var27;
            }

            var10001 = O0OoOO0OOOOO[0] = new String((char[])var25[4]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var25[14] = var10000.toCharArray();
      var27 = -3122991272733886434L;
      var26[9] = var27;
      var27 = var26[9] ^ ((long)37 << 32 ^ var26[9]) & -4294967296L;
      var26[9] = var27;
      var27 = -5058019845439533690L;
      var26[10] = var27;
      var27 = var26[10] ^ ((long)0 ^ var26[10]) & 4294967295L;
      var26[10] = var27;

      while ((int)var26[10] < (int)(var26[9] >>> (ooo00oo0Ooo0[113] ^ -3) * 23 + -41)) {
         char[] var46 = (char[])var25[14];
         int var48 = (int)var26[10];
         var27 = var26[10] ^ (var26[10] ^ var26[10] + 1L) & 4294967295L;
         var26[10] = var27;
         var27 = var26[10] ^ ((long)var46[var48] << 32 ^ var26[10]) & -4294967296L;
         var26[10] = var27;
         char[] var47 = (char[])var25[14];
         var48 = (int)var26[10];
         var27 = var26[10] ^ (var26[10] ^ var26[10] + 1L) & 4294967295L;
         var26[10] = var27;
         var27 = var26[13] ^ ((long)var47[var48] ^ var26[13]) & 4294967295L;
         var26[13] = var27;
         var27 = var26[9] ^ ((long)((int)(var26[10] >>> 32) << 16 | (int)var26[13]) ^ var26[9]) & 4294967295L;
         var26[9] = var27;
         var25[19] = new char[(int)var26[9]];
         var27 = -5329971376942969400L;
         var26[24] = var27;
         var27 = var26[24] ^ ((long)0 << 32 ^ var26[24]) & -4294967296L;
         var26[24] = var27;

         while ((int)(var26[24] >>> 32) < (int)var26[9]) {
            ((char[])var25[19])[(int)(var26[24] >>> 32)] = ((char[])var25[14])[(int)var26[10] + (int)(var26[24] >>> 32)];
            var27 = var26[24] + 4294967296L;
            var26[24] = var27;
         }

         var48 = (int)(var26[13] >>> 32);
         var27 = var26[13] + 4294967296L;
         var26[13] = var27;
         _obf_39[var48] = new String((char[])var25[19]);
         var27 = var26[10] ^ ((long)((int)var26[10] + (int)var26[9]) ^ var26[10]) & 4294967295L;
         var26[10] = var27;
      }
   }

   @Override
   public void onEnable() {
      this.Eq = false;
   }

   private static void _OOOoo00o0/* $VF was: 0OOOoo00o0*/() {
      ooo00oo0Ooo0 = new int[400];
      ooo00oo0Ooo0[140] = 11;
      ooo00oo0Ooo0[319] = 11457;
      ooo00oo0Ooo0[18] = 7;
      ooo00oo0Ooo0[241] = 53204;
      ooo00oo0Ooo0[178] = -1736263375;
      ooo00oo0Ooo0[322] = 65332;
      ooo00oo0Ooo0[363] = 54098;
      ooo00oo0Ooo0[108] = 13;
      ooo00oo0Ooo0[186] = 11;
      ooo00oo0Ooo0[25] = 1857283155;
      ooo00oo0Ooo0[256] = 59591;
      ooo00oo0Ooo0[388] = 39899;
      ooo00oo0Ooo0[332] = 11375;
      ooo00oo0Ooo0[61] = 113;
      ooo00oo0Ooo0[152] = 1343489;
      ooo00oo0Ooo0[284] = 26879;
      ooo00oo0Ooo0[247] = 62457;
      ooo00oo0Ooo0[249] = 62715;
      ooo00oo0Ooo0[329] = 6095;
      ooo00oo0Ooo0[254] = 59591;
      ooo00oo0Ooo0[384] = 11732;
      ooo00oo0Ooo0[245] = 62437;
      ooo00oo0Ooo0[272] = 34779;
      ooo00oo0Ooo0[46] = -4194305;
      ooo00oo0Ooo0[291] = 61958;
      ooo00oo0Ooo0[34] = 3;
      ooo00oo0Ooo0[304] = 38702;
      ooo00oo0Ooo0[325] = 1076;
      ooo00oo0Ooo0[283] = 47553;
      ooo00oo0Ooo0[189] = 1560281078;
      ooo00oo0Ooo0[394] = -2602;
      ooo00oo0Ooo0[369] = 20601;
      ooo00oo0Ooo0[106] = 31;
      ooo00oo0Ooo0[233] = 45215;
      ooo00oo0Ooo0[351] = 15590;
      ooo00oo0Ooo0[56] = 25;
      ooo00oo0Ooo0[119] = 29;
      ooo00oo0Ooo0[217] = 46868;
      ooo00oo0Ooo0[208] = 20411;
      ooo00oo0Ooo0[261] = 59367;
      ooo00oo0Ooo0[143] = 1595273503;
      ooo00oo0Ooo0[89] = 11;
      ooo00oo0Ooo0[164] = -57;
      ooo00oo0Ooo0[91] = 7;
      ooo00oo0Ooo0[264] = 59370;
      ooo00oo0Ooo0[62] = -101;
      ooo00oo0Ooo0[309] = 16115;
      ooo00oo0Ooo0[214] = 41654;
      ooo00oo0Ooo0[13] = -1;
      ooo00oo0Ooo0[39] = 1;
      ooo00oo0Ooo0[20] = 17;
      ooo00oo0Ooo0[298] = -68590;
      ooo00oo0Ooo0[88] = 62403;
      ooo00oo0Ooo0[238] = 32073;
      ooo00oo0Ooo0[395] = 2569;
      ooo00oo0Ooo0[125] = -49;
      ooo00oo0Ooo0[389] = 39875;
      ooo00oo0Ooo0[122] = 610;
      ooo00oo0Ooo0[166] = 23;
      ooo00oo0Ooo0[312] = 61575;
      ooo00oo0Ooo0[278] = 56373;
      ooo00oo0Ooo0[126] = 3;
      ooo00oo0Ooo0[142] = -31;
      ooo00oo0Ooo0[0] = -1040601636;
      ooo00oo0Ooo0[360] = 54097;
      ooo00oo0Ooo0[128] = 180;
      ooo00oo0Ooo0[344] = 50704;
      ooo00oo0Ooo0[76] = 25;
      ooo00oo0Ooo0[9] = -266059921;
      ooo00oo0Ooo0[391] = 39875;
      ooo00oo0Ooo0[263] = 59344;
      ooo00oo0Ooo0[136] = -57;
      ooo00oo0Ooo0[185] = -65537;
      ooo00oo0Ooo0[187] = 21;
      ooo00oo0Ooo0[282] = -47490;
      ooo00oo0Ooo0[209] = 39838;
      ooo00oo0Ooo0[242] = 53213;
      ooo00oo0Ooo0[41] = 35;
      ooo00oo0Ooo0[97] = 373475417;
      ooo00oo0Ooo0[297] = 68509;
      ooo00oo0Ooo0[66] = -67;
      ooo00oo0Ooo0[258] = 18737;
      ooo00oo0Ooo0[286] = 26786;
      ooo00oo0Ooo0[299] = 68509;
      ooo00oo0Ooo0[181] = -879086880;
      ooo00oo0Ooo0[228] = 5870;
      ooo00oo0Ooo0[399] = 1;
      ooo00oo0Ooo0[30] = 17;
      ooo00oo0Ooo0[176] = 83;
      ooo00oo0Ooo0[348] = 15597;
      ooo00oo0Ooo0[60] = 97;
      ooo00oo0Ooo0[8] = 9718;
      ooo00oo0Ooo0[201] = 46432;
      ooo00oo0Ooo0[323] = 65308;
      ooo00oo0Ooo0[248] = 62446;
      ooo00oo0Ooo0[31] = 15;
      ooo00oo0Ooo0[150] = -1057222719;
      ooo00oo0Ooo0[32] = -1073741791;
      ooo00oo0Ooo0[335] = 11376;
      ooo00oo0Ooo0[200] = 398;
      ooo00oo0Ooo0[370] = 20514;
      ooo00oo0Ooo0[206] = 20411;
      ooo00oo0Ooo0[127] = 29;
      ooo00oo0Ooo0[378] = -9831;
      ooo00oo0Ooo0[313] = 61586;
      ooo00oo0Ooo0[219] = 46964;
      ooo00oo0Ooo0[321] = 65308;
      ooo00oo0Ooo0[35] = 29;
      ooo00oo0Ooo0[197] = 1;
      ooo00oo0Ooo0[132] = 53;
      ooo00oo0Ooo0[262] = 59370;
      ooo00oo0Ooo0[100] = 252645135;
      ooo00oo0Ooo0[124] = 31;
      ooo00oo0Ooo0[276] = 56344;
      ooo00oo0Ooo0[358] = -34457;
      ooo00oo0Ooo0[158] = 47;
      ooo00oo0Ooo0[24] = 53;
      ooo00oo0Ooo0[155] = 17;
      ooo00oo0Ooo0[146] = -402653441;
      ooo00oo0Ooo0[352] = 25307;
      ooo00oo0Ooo0[64] = 1;
      ooo00oo0Ooo0[226] = 5870;
      ooo00oo0Ooo0[182] = -57;
      ooo00oo0Ooo0[58] = 62;
      ooo00oo0Ooo0[162] = 25;
      ooo00oo0Ooo0[374] = 67593;
      ooo00oo0Ooo0[338] = -20000;
      ooo00oo0Ooo0[82] = 63;
      ooo00oo0Ooo0[314] = 61655;
      ooo00oo0Ooo0[255] = 59646;
      ooo00oo0Ooo0[172] = -1;
      ooo00oo0Ooo0[17] = 41;
      ooo00oo0Ooo0[359] = 34445;
      ooo00oo0Ooo0[356] = 34432;
      ooo00oo0Ooo0[246] = 62446;
      ooo00oo0Ooo0[74] = Integer.MIN_VALUE;
      ooo00oo0Ooo0[355] = 25309;
      ooo00oo0Ooo0[80] = 1568003940;
      ooo00oo0Ooo0[179] = 3;
      ooo00oo0Ooo0[354] = 25329;
      ooo00oo0Ooo0[398] = 0;
      ooo00oo0Ooo0[195] = 11;
      ooo00oo0Ooo0[285] = 26872;
      ooo00oo0Ooo0[145] = 35;
      ooo00oo0Ooo0[163] = 19;
      ooo00oo0Ooo0[333] = 11376;
      ooo00oo0Ooo0[45] = -33;
      ooo00oo0Ooo0[7] = -87;
      ooo00oo0Ooo0[86] = 0;
      ooo00oo0Ooo0[259] = 18718;
      ooo00oo0Ooo0[386] = 11773;
      ooo00oo0Ooo0[289] = 61958;
      ooo00oo0Ooo0[218] = 46867;
      ooo00oo0Ooo0[115] = 23;
      ooo00oo0Ooo0[239] = 32101;
      ooo00oo0Ooo0[118] = 15;
      ooo00oo0Ooo0[311] = 16115;
      ooo00oo0Ooo0[353] = 25309;
      ooo00oo0Ooo0[361] = 54098;
      ooo00oo0Ooo0[260] = 18737;
      ooo00oo0Ooo0[202] = 46446;
      ooo00oo0Ooo0[229] = 1929;
      ooo00oo0Ooo0[232] = 1930;
      ooo00oo0Ooo0[84] = 0;
      ooo00oo0Ooo0[111] = -11;
      ooo00oo0Ooo0[90] = 5;
      ooo00oo0Ooo0[98] = -99;
      ooo00oo0Ooo0[157] = -99;
      ooo00oo0Ooo0[220] = 46867;
      ooo00oo0Ooo0[337] = 20015;
      ooo00oo0Ooo0[38] = 31;
      ooo00oo0Ooo0[116] = -41;
      ooo00oo0Ooo0[269] = 56138;
      ooo00oo0Ooo0[290] = -61953;
      ooo00oo0Ooo0[296] = 68500;
      ooo00oo0Ooo0[117] = 1145324613;
      ooo00oo0Ooo0[79] = 19;
      ooo00oo0Ooo0[271] = 56138;
      ooo00oo0Ooo0[193] = -15;
      ooo00oo0Ooo0[251] = 62691;
      ooo00oo0Ooo0[156] = 15;
      ooo00oo0Ooo0[78] = 13;
      ooo00oo0Ooo0[154] = 3;
      ooo00oo0Ooo0[342] = 37591;
      ooo00oo0Ooo0[350] = -15577;
      ooo00oo0Ooo0[257] = 18739;
      ooo00oo0Ooo0[22] = 260047537;
      ooo00oo0Ooo0[27] = 23;
      ooo00oo0Ooo0[161] = 22;
      ooo00oo0Ooo0[69] = 245366785;
      ooo00oo0Ooo0[234] = 45203;
      ooo00oo0Ooo0[307] = 38706;
      ooo00oo0Ooo0[153] = 29;
      ooo00oo0Ooo0[72] = 117;
      ooo00oo0Ooo0[165] = 461373437;
      ooo00oo0Ooo0[365] = 5252;
      ooo00oo0Ooo0[102] = 125;
      ooo00oo0Ooo0[81] = -7;
      ooo00oo0Ooo0[275] = 34771;
      ooo00oo0Ooo0[373] = 67680;
      ooo00oo0Ooo0[385] = 11715;
      ooo00oo0Ooo0[29] = 39;
      ooo00oo0Ooo0[366] = -5329;
      ooo00oo0Ooo0[380] = 60148;
      ooo00oo0Ooo0[16] = -1;
      ooo00oo0Ooo0[129] = 127;
      ooo00oo0Ooo0[148] = 5;
      ooo00oo0Ooo0[196] = 21;
      ooo00oo0Ooo0[243] = -53169;
      ooo00oo0Ooo0[3] = 3;
      ooo00oo0Ooo0[267] = 11331;
      ooo00oo0Ooo0[191] = 9;
      ooo00oo0Ooo0[120] = 3;
      ooo00oo0Ooo0[175] = -1106540800;
      ooo00oo0Ooo0[316] = 11477;
      ooo00oo0Ooo0[87] = 0;
      ooo00oo0Ooo0[390] = -39934;
      ooo00oo0Ooo0[138] = 17;
      ooo00oo0Ooo0[188] = -1;
      ooo00oo0Ooo0[236] = 45203;
      ooo00oo0Ooo0[184] = -9;
      ooo00oo0Ooo0[331] = 6095;
      ooo00oo0Ooo0[346] = -50731;
      ooo00oo0Ooo0[392] = 2572;
      ooo00oo0Ooo0[104] = 0;
      ooo00oo0Ooo0[71] = 11;
      ooo00oo0Ooo0[280] = 47563;
      ooo00oo0Ooo0[306] = -38732;
      ooo00oo0Ooo0[287] = 26872;
      ooo00oo0Ooo0[305] = 38706;
      ooo00oo0Ooo0[183] = 654471207;
      ooo00oo0Ooo0[367] = 5252;
      ooo00oo0Ooo0[135] = -51;
      ooo00oo0Ooo0[26] = 9;
      ooo00oo0Ooo0[55] = 17;
      ooo00oo0Ooo0[131] = 20;
      ooo00oo0Ooo0[141] = 21;
      ooo00oo0Ooo0[327] = 1076;
      ooo00oo0Ooo0[212] = 39830;
      ooo00oo0Ooo0[190] = 23;
      ooo00oo0Ooo0[231] = -1975;
      ooo00oo0Ooo0[151] = 95;
      ooo00oo0Ooo0[265] = 0;
      ooo00oo0Ooo0[96] = -3;
      ooo00oo0Ooo0[315] = 61586;
      ooo00oo0Ooo0[42] = -993;
      ooo00oo0Ooo0[244] = 53213;
      ooo00oo0Ooo0[328] = 6091;
      ooo00oo0Ooo0[339] = 20015;
      ooo00oo0Ooo0[173] = 1;
      ooo00oo0Ooo0[377] = 9807;
      ooo00oo0Ooo0[11] = -76;
      ooo00oo0Ooo0[382] = 60131;
      ooo00oo0Ooo0[341] = 37624;
      ooo00oo0Ooo0[334] = -11379;
      ooo00oo0Ooo0[65] = -7;
      ooo00oo0Ooo0[216] = 41654;
      ooo00oo0Ooo0[364] = 5274;
      ooo00oo0Ooo0[301] = 43935;
      ooo00oo0Ooo0[204] = 46446;
      ooo00oo0Ooo0[300] = 43934;
      ooo00oo0Ooo0[253] = 59590;
      ooo00oo0Ooo0[192] = 654471207;
      ooo00oo0Ooo0[139] = 15;
      ooo00oo0Ooo0[343] = 37624;
      ooo00oo0Ooo0[318] = 11495;
      ooo00oo0Ooo0[15] = -57;
      ooo00oo0Ooo0[376] = 9821;
      ooo00oo0Ooo0[273] = 34771;
      ooo00oo0Ooo0[371] = 20601;
      ooo00oo0Ooo0[294] = 64829;
      ooo00oo0Ooo0[121] = 87;
      ooo00oo0Ooo0[59] = -75;
      ooo00oo0Ooo0[177] = -99;
      ooo00oo0Ooo0[252] = 62708;
      ooo00oo0Ooo0[33] = -33;
      ooo00oo0Ooo0[159] = 1;
      ooo00oo0Ooo0[211] = 39845;
      ooo00oo0Ooo0[397] = 0;
      ooo00oo0Ooo0[349] = 15590;
      ooo00oo0Ooo0[85] = 0;
      ooo00oo0Ooo0[222] = 13807;
      ooo00oo0Ooo0[336] = 20000;
      ooo00oo0Ooo0[123] = 1;
      ooo00oo0Ooo0[36] = -15;
      ooo00oo0Ooo0[105] = 1;
      ooo00oo0Ooo0[215] = 41724;
      ooo00oo0Ooo0[237] = 32077;
      ooo00oo0Ooo0[37] = -163;
      ooo00oo0Ooo0[1] = -9;
      ooo00oo0Ooo0[95] = 433835086;
      ooo00oo0Ooo0[103] = -1084587701;
      ooo00oo0Ooo0[240] = 32073;
      ooo00oo0Ooo0[340] = 37626;
      ooo00oo0Ooo0[393] = 2569;
      ooo00oo0Ooo0[279] = 56334;
      ooo00oo0Ooo0[93] = 44377;
      ooo00oo0Ooo0[5] = -91;
      ooo00oo0Ooo0[21] = -724452315;
      ooo00oo0Ooo0[268] = 56134;
      ooo00oo0Ooo0[68] = 45;
      ooo00oo0Ooo0[194] = -65011713;
      ooo00oo0Ooo0[107] = 19;
      ooo00oo0Ooo0[109] = 25;
      ooo00oo0Ooo0[198] = 0;
      ooo00oo0Ooo0[101] = 3293;
      ooo00oo0Ooo0[92] = 9;
      ooo00oo0Ooo0[225] = 5860;
      ooo00oo0Ooo0[250] = 62708;
      ooo00oo0Ooo0[160] = -49;
      ooo00oo0Ooo0[227] = 5793;
      ooo00oo0Ooo0[362] = 54112;
      ooo00oo0Ooo0[4] = 81;
      ooo00oo0Ooo0[23] = -991146299;
      ooo00oo0Ooo0[83] = -3;
      ooo00oo0Ooo0[372] = 67694;
      ooo00oo0Ooo0[207] = -20426;
      ooo00oo0Ooo0[14] = -904203642;
      ooo00oo0Ooo0[288] = 61958;
      ooo00oo0Ooo0[54] = -1;
      ooo00oo0Ooo0[274] = -34750;
      ooo00oo0Ooo0[221] = 13801;
      ooo00oo0Ooo0[133] = -1;
      ooo00oo0Ooo0[180] = 29;
      ooo00oo0Ooo0[270] = -56185;
      ooo00oo0Ooo0[174] = 31;
      ooo00oo0Ooo0[12] = -75;
      ooo00oo0Ooo0[170] = 1527099483;
      ooo00oo0Ooo0[171] = -65;
      ooo00oo0Ooo0[383] = 60133;
      ooo00oo0Ooo0[205] = 20414;
      ooo00oo0Ooo0[99] = 544;
      ooo00oo0Ooo0[223] = -13726;
      ooo00oo0Ooo0[70] = 21;
      ooo00oo0Ooo0[6] = -1;
      ooo00oo0Ooo0[210] = 39830;
      ooo00oo0Ooo0[292] = 64871;
      ooo00oo0Ooo0[396] = 0;
      ooo00oo0Ooo0[144] = 127;
      ooo00oo0Ooo0[63] = 4;
      ooo00oo0Ooo0[168] = 105;
      ooo00oo0Ooo0[230] = 1930;
      ooo00oo0Ooo0[137] = -3969;
      ooo00oo0Ooo0[94] = 0;
      ooo00oo0Ooo0[28] = -1211367424;
      ooo00oo0Ooo0[147] = 27;
      ooo00oo0Ooo0[235] = 45267;
      ooo00oo0Ooo0[295] = 64887;
      ooo00oo0Ooo0[73] = -1;
      ooo00oo0Ooo0[167] = 9;
      ooo00oo0Ooo0[224] = 13807;
      ooo00oo0Ooo0[203] = 46353;
      ooo00oo0Ooo0[303] = 43935;
      ooo00oo0Ooo0[326] = 1124;
      ooo00oo0Ooo0[19] = 75;
      ooo00oo0Ooo0[357] = 34445;
      ooo00oo0Ooo0[345] = 50699;
      ooo00oo0Ooo0[317] = 11457;
      ooo00oo0Ooo0[134] = 1205604804;
      ooo00oo0Ooo0[149] = -61;
      ooo00oo0Ooo0[77] = 7;
      ooo00oo0Ooo0[347] = 50699;
      ooo00oo0Ooo0[44] = 5;
      ooo00oo0Ooo0[310] = -16128;
      ooo00oo0Ooo0[53] = 1332920885;
      ooo00oo0Ooo0[113] = 1493901666;
      ooo00oo0Ooo0[387] = 11715;
      ooo00oo0Ooo0[112] = 3;
      ooo00oo0Ooo0[130] = -21;
      ooo00oo0Ooo0[302] = -43952;
      ooo00oo0Ooo0[379] = 9807;
      ooo00oo0Ooo0[43] = 27;
      ooo00oo0Ooo0[330] = 6134;
      ooo00oo0Ooo0[308] = 16106;
      ooo00oo0Ooo0[110] = -1;
      ooo00oo0Ooo0[277] = 56334;
      ooo00oo0Ooo0[50] = 9;
      ooo00oo0Ooo0[293] = 64887;
      ooo00oo0Ooo0[324] = 1065;
      ooo00oo0Ooo0[10] = 87;
      ooo00oo0Ooo0[47] = 1;
      ooo00oo0Ooo0[51] = -1;
      ooo00oo0Ooo0[67] = -19;
      ooo00oo0Ooo0[375] = 67680;
      ooo00oo0Ooo0[40] = 115;
      ooo00oo0Ooo0[52] = -4234;
      ooo00oo0Ooo0[281] = 47553;
      ooo00oo0Ooo0[199] = 414;
      ooo00oo0Ooo0[368] = 20586;
      ooo00oo0Ooo0[75] = 1191041351;
      ooo00oo0Ooo0[48] = 31;
      ooo00oo0Ooo0[169] = 1;
      ooo00oo0Ooo0[2] = 29;
      ooo00oo0Ooo0[266] = 11363;
      ooo00oo0Ooo0[213] = 41654;
      ooo00oo0Ooo0[114] = -3;
      ooo00oo0Ooo0[320] = 65286;
      ooo00oo0Ooo0[49] = 23;
      ooo00oo0Ooo0[57] = 7;
      ooo00oo0Ooo0[381] = 60133;
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var29 = new Object[27];
      long[] var30 = new long[27];
      Object[] var10000 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10000 = Oo0o00000O00 = new Object[1];
         var29[3] = new byte[16];
         ((byte[])var29[3])[14] = 127;
         ((byte[])var29[3])[5] = -115;
         ((byte[])var29[3])[8] = 51;
         ((byte[])var29[3])[0] = 74;
         ((byte[])var29[3])[7] = 103;
         ((byte[])var29[3])[6] = -115;
         ((byte[])var29[3])[10] = 79;
         ((byte[])var29[3])[3] = -61;
         ((byte[])var29[3])[12] = 64;
         ((byte[])var29[3])[4] = 44;
         ((byte[])var29[3])[9] = -110;
         ((byte[])var29[3])[11] = 23;
         ((byte[])var29[3])[15] = 23;
         ((byte[])var29[3])[1] = 57;
         ((byte[])var29[3])[2] = 47;
         ((byte[])var29[3])[13] = 58;
         var10000[0] = (byte[])var29[3];
      }

      var29[7] = (byte[])var10000[0];
      if (oO00O0OO0ooO == null) {
         var29[1] = new byte[32];
         ((byte[])var29[1])[12] = -51;
         ((byte[])var29[1])[8] = -111;
         ((byte[])var29[1])[22] = 59;
         ((byte[])var29[1])[10] = -65;
         ((byte[])var29[1])[7] = 90;
         ((byte[])var29[1])[0] = -7;
         ((byte[])var29[1])[16] = 74;
         ((byte[])var29[1])[9] = -113;
         ((byte[])var29[1])[1] = -49;
         ((byte[])var29[1])[28] = -122;
         ((byte[])var29[1])[25] = -13;
         ((byte[])var29[1])[21] = 69;
         ((byte[])var29[1])[20] = 38;
         ((byte[])var29[1])[26] = 40;
         ((byte[])var29[1])[29] = 80;
         ((byte[])var29[1])[4] = 57;
         ((byte[])var29[1])[31] = -3;
         ((byte[])var29[1])[15] = -49;
         ((byte[])var29[1])[2] = 47;
         ((byte[])var29[1])[27] = -34;
         ((byte[])var29[1])[11] = -63;
         ((byte[])var29[1])[6] = 44;
         ((byte[])var29[1])[13] = -22;
         ((byte[])var29[1])[3] = 50;
         ((byte[])var29[1])[30] = -85;
         ((byte[])var29[1])[19] = 91;
         ((byte[])var29[1])[14] = 105;
         ((byte[])var29[1])[18] = -42;
         ((byte[])var29[1])[17] = 6;
         ((byte[])var29[1])[23] = 62;
         ((byte[])var29[1])[24] = -63;
         ((byte[])var29[1])[5] = -33;
         var29[23] = new byte[((byte[])var29[7]).length + ((byte[])var29[1]).length];
         System.arraycopy((byte[])var29[7], 0, (byte[])var29[23], 0, ((byte[])var29[7]).length);
         System.arraycopy((byte[])var29[1], 0, (byte[])var29[23], ((byte[])var29[7]).length, ((byte[])var29[1]).length);
         String var38 = O0OoOO0OOOOO[1];
         if (O0OoOO0OOOOO[1] == null) {
            var29[20] = "뤤뤁뤈룿뤌륥뤴룝룤룭뤮룙뢺룳룔뤫뤖뤳".toCharArray();
            long var31 = 0L;
            var30[9] = var31;

            while ((int)var30[9] < ((char[])var29[20]).length) {
               ((char[])var29[20])[(int)var30[9]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                 (char)(
                                       ~(
                                          (char)(
                                             (char)(
                                                   (char)(
                                                         (char)(
                                                                  (char)((char)((char)(~((char[])var29[20])[(int)var30[9]]) + '袸') ^ (int)var30[9]) >>> '\b'
                                                                     | (char)((char)((char)(~((char[])var29[20])[(int)var30[9]]) + '袸') ^ (int)var30[9])
                                                                        << '\b'
                                                               )
                                                               >>> '\t'
                                                            | (char)(
                                                                  (char)((char)((char)(~((char[])var29[20])[(int)var30[9]]) + '袸') ^ (int)var30[9]) >>> '\b'
                                                                     | (char)((char)((char)(~((char[])var29[20])[(int)var30[9]]) + '袸') ^ (int)var30[9])
                                                                        << '\b'
                                                               )
                                                               << 7
                                                      )
                                                      ^ 6246
                                                )
                                                ^ (int)var30[9]
                                          )
                                       )
                                    )
                                    - (int)var30[9]
                              )
                              + (int)var30[9]
                        )
                        - (int)var30[9]
                  )
               );
               var31 = (long)((int)var30[9] + 1);
               var30[9] = var31;
            }

            var38 = O0OoOO0OOOOO[1] = new String((char[])var29[20]);
         }

         var29[11] = SecretKeyFactory.getInstance(var38);
         var29[17] = new byte[16];
         ((byte[])var29[17])[0] = -62;
         ((byte[])var29[17])[14] = -73;
         ((byte[])var29[17])[3] = 43;
         ((byte[])var29[17])[12] = 106;
         ((byte[])var29[17])[2] = 118;
         ((byte[])var29[17])[7] = -70;
         ((byte[])var29[17])[11] = 50;
         ((byte[])var29[17])[6] = 47;
         ((byte[])var29[17])[8] = -9;
         ((byte[])var29[17])[4] = 98;
         ((byte[])var29[17])[10] = 116;
         ((byte[])var29[17])[5] = 11;
         ((byte[])var29[17])[9] = -20;
         ((byte[])var29[17])[13] = -106;
         ((byte[])var29[17])[1] = 39;
         ((byte[])var29[17])[15] = -102;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var29[23], StandardCharsets.UTF_8).toCharArray(), (byte[])var29[17], 10, 256);
         var29[21] = ((SecretKeyFactory)var29[11]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var29[21];
         String var10003 = O0OoOO0OOOOO[2];
         if (O0OoOO0OOOOO[2] == null) {
            var29[20] = "΅ᗬϪ".toCharArray();
            long var34 = 0L;
            var30[9] = var34;

            while ((int)var30[9] < ((char[])var29[20]).length) {
               ((char[])var29[20])[(int)var30[9]] = (char)(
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
                                                                           (char)(
                                                                                    (char)(
                                                                                          -(
                                                                                             (char)(
                                                                                                (char)(~((char)(((char[])var29[20])[(int)var30[9]] ^ '鴑')))
                                                                                                   - (int)var30[9]
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       + (int)var30[9]
                                                                                 )
                                                                                 << '\b'
                                                                              | (char)(
                                                                                    (char)(
                                                                                          -(
                                                                                             (char)(
                                                                                                (char)(~((char)(((char[])var29[20])[(int)var30[9]] ^ '鴑')))
                                                                                                   - (int)var30[9]
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       + (int)var30[9]
                                                                                 )
                                                                                 >>> '\b'
                                                                        )
                                                                     )
                                                                  )
                                                                  + (int)var30[9]
                                                            )
                                                            ^ (int)var30[9]
                                                      )
                                                      << 4
                                                   | (char)(
                                                         (char)(
                                                               (char)(
                                                                     -(
                                                                        (char)(
                                                                           (char)(
                                                                                    (char)(
                                                                                          -(
                                                                                             (char)(
                                                                                                (char)(~((char)(((char[])var29[20])[(int)var30[9]] ^ '鴑')))
                                                                                                   - (int)var30[9]
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       + (int)var30[9]
                                                                                 )
                                                                                 << '\b'
                                                                              | (char)(
                                                                                    (char)(
                                                                                          -(
                                                                                             (char)(
                                                                                                (char)(~((char)(((char[])var29[20])[(int)var30[9]] ^ '鴑')))
                                                                                                   - (int)var30[9]
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       + (int)var30[9]
                                                                                 )
                                                                                 >>> '\b'
                                                                        )
                                                                     )
                                                                  )
                                                                  + (int)var30[9]
                                                            )
                                                            ^ (int)var30[9]
                                                      )
                                                      >>> '\f'
                                             )
                                             >>> 5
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
                                                                                                (char)(~((char)(((char[])var29[20])[(int)var30[9]] ^ '鴑')))
                                                                                                   - (int)var30[9]
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       + (int)var30[9]
                                                                                 )
                                                                                 << '\b'
                                                                              | (char)(
                                                                                    (char)(
                                                                                          -(
                                                                                             (char)(
                                                                                                (char)(~((char)(((char[])var29[20])[(int)var30[9]] ^ '鴑')))
                                                                                                   - (int)var30[9]
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       + (int)var30[9]
                                                                                 )
                                                                                 >>> '\b'
                                                                        )
                                                                     )
                                                                  )
                                                                  + (int)var30[9]
                                                            )
                                                            ^ (int)var30[9]
                                                      )
                                                      << 4
                                                   | (char)(
                                                         (char)(
                                                               (char)(
                                                                     -(
                                                                        (char)(
                                                                           (char)(
                                                                                    (char)(
                                                                                          -(
                                                                                             (char)(
                                                                                                (char)(~((char)(((char[])var29[20])[(int)var30[9]] ^ '鴑')))
                                                                                                   - (int)var30[9]
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       + (int)var30[9]
                                                                                 )
                                                                                 << '\b'
                                                                              | (char)(
                                                                                    (char)(
                                                                                          -(
                                                                                             (char)(
                                                                                                (char)(~((char)(((char[])var29[20])[(int)var30[9]] ^ '鴑')))
                                                                                                   - (int)var30[9]
                                                                                             )
                                                                                          )
                                                                                       )
                                                                                       + (int)var30[9]
                                                                                 )
                                                                                 >>> '\b'
                                                                        )
                                                                     )
                                                                  )
                                                                  + (int)var30[9]
                                                            )
                                                            ^ (int)var30[9]
                                                      )
                                                      >>> '\f'
                                             )
                                             << 11
                                    )
                                    - (int)var30[9]
                              )
                              ^ (int)var30[9]
                        )
                     )
                  )
               );
               var34 = (long)((int)var30[9] + 1);
               var30[9] = var34;
            }

            var10003 = O0OoOO0OOOOO[2] = new String((char[])var29[20]);
         }

         SecretKeySpec var39 = new SecretKeySpec(var10002, var10003);
         oO00O0OO0ooO = var39;
      }

      var29[18] = Base64.getDecoder().decode(var1);
      var29[12] = Arrays.copyOfRange((byte[])var29[18], 0, 16);
      var29[6] = Arrays.copyOfRange((byte[])var29[18], 16, ((byte[])var29[18]).length);
      String var40 = O0OoOO0OOOOO[3];
      if (O0OoOO0OOOOO[3] == null) {
         var29[20] = "늀㍃꾟㙜댂㌝겝㝚꣄⿇궃⥀늞⦙ꔙ☖\ua7e8\u206bꋧ\u2064".toCharArray();
         long var36 = 0L;
         var30[9] = var36;

         while ((int)var30[9] < ((char[])var29[20]).length) {
            ((char[])var29[20])[(int)var30[9]] = (char)(
               (char)(
                  (char)(
                        (char)(
                              (char)(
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
                                                                                       (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var29[20])[(int)var30[9]] ^ '\udb4e')
                                                                                                         - (int)var30[9]
                                                                                                   )
                                                                                                   ^ (int)var30[9]
                                                                                             )
                                                                                             << 1
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var29[20])[(int)var30[9]] ^ '\udb4e')
                                                                                                         - (int)var30[9]
                                                                                                   )
                                                                                                   ^ (int)var30[9]
                                                                                             )
                                                                                             >>> 15
                                                                                    )
                                                                                    + (int)var30[9]
                                                                              )
                                                                              >>> 7
                                                                           | (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var29[20])[(int)var30[9]] ^ '\udb4e')
                                                                                                         - (int)var30[9]
                                                                                                   )
                                                                                                   ^ (int)var30[9]
                                                                                             )
                                                                                             << 1
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var29[20])[(int)var30[9]] ^ '\udb4e')
                                                                                                         - (int)var30[9]
                                                                                                   )
                                                                                                   ^ (int)var30[9]
                                                                                             )
                                                                                             >>> 15
                                                                                    )
                                                                                    + (int)var30[9]
                                                                              )
                                                                              << '\t'
                                                                     )
                                                                     ^ 14750
                                                               )
                                                            )
                                                         )
                                                      )
                                                   )
                                                   ^ (int)var30[9]
                                             )
                                             ^ (int)var30[9]
                                       )
                                       - 28306
                                 )
                                 ^ 11136
                           )
                           - '맥'
                     )
                     - (int)var30[9]
               )
            );
            var36 = (long)((int)var30[9] + 1);
            var30[9] = var36;
         }

         var40 = O0OoOO0OOOOO[3] = new String((char[])var29[20]);
      }

      var29[0] = Cipher.getInstance(var40);
      ((Cipher)var29[0]).init(2, (SecretKey)oO00O0OO0ooO, new IvParameterSpec((byte[])var29[12]));
      var29[15] = ((Cipher)var29[0]).doFinal((byte[])var29[6]);
      return _obf_38[var0] = new String((byte[])var29[15], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public void f(ej var1) {
      if (this.Eq) {
         var1.cF();
      }
   }

   public void e(Event_ei var1) {
      aHu.bka.dDF = this.Gf.xq().floatValue();
      if (!this.Eq && aHu.bki.cvA > 0.0F) {
         ahu.m(new net.minecraft.network.play.client.e(true));
         aHu.bki.cvA = 0.0F;
         this.Eq = true;
      }

      if (this.Eq) {
         aHu.bki.uf = 0.0;
         aHu.bki.uh = 0.0;
         aHu.bki.ug = 0.0;
      }

      if (this.Gc) {
         ait.preventDiagonalSpeed();
         ait.moveFlying(this.Ge.xq().doubleValue());
         if (this.Gd.xq()) {
            aHu.bki.ug = -1.1E-4;
         } else {
            aHu.bki.ug = -2.0E-4;
         }

         ait.preventDiagonalSpeed();
         this.Gc = false;
      }

      ait.preventDiagonalSpeed();
   }

   public static void e(Event_fe var0) {
   }

   public void a(Event_fi var1) {
      Object[] var6 = new Object[4];
      var6[3] = var1.ds();
      if ((Packet)var6[3] instanceof t) {
         var6[1] = (t)((Packet)var6[3]);
         if (((t)var6[1]).getEntityID() == aHu.bki.getEntityId()) {
            this.Eq = false;
            var1.cF();
            this.Gc = true;
         }
      }
   }

   public Flight_Grim191181Mode(String var1, FlightModule var2) {
      super(var1, var2);
      String var10003 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10003 = o0Oo000O0oO = "Glide less/Fly mo" + "re";
      }

      BooleanValue var10001 = new BooleanValue(var10003, this, true);
      this.Gd = var10001;
      this.Ge = new NumberValue("Speed", this, 0.275, 0, 0.32, 0.001);
      this.Gf = new NumberValue("Timer", this, 1, 0.1, 10, 0.1);
      this.Gg = this::e;
      this.Gh = this::f;
      this.Gi = this::a;
      this.Gj = Flight_Grim191181Mode::e;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
