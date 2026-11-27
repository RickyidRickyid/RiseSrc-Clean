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
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;

public class LongJump_BloxdMode extends aks<LongJumpModule> {
   public static String[] ooo00oo0Ooo0 = new String[4];
   public double jz;
   public Vec3 LA = new Vec3(0.0, 0.0, 0.0);
   public static Object[] oO00O0OO0ooO;
   @EventLink
   public dk<Event_ep> NZ;
   public static Object[] Oo0o00000O00 = new Object[4];
   @EventLink
   public dk<ej> Oa;
   public static String o0Oo000O0oO;
   public static String _obf_46;
   public int NY = 0;
   private static int[] o0o000o0O0o0;
   public double Lt;
   public int Lr = -1;
   public static String[] O0OoOO0OOOOO = new String[1];
   public int hV;
   public static Object _obf_47;
   public int dE;
   private static int oOo00Oo0OOo0;
   private static boolean oo000o00Oo00;

   public void c(Event_ep var1) {
      if (aHu.bki.ae > 0 && aHu.bki.ae < 42) {
         ci.a((float)((double)aHu.bki.ae / 41.0));
      }

      if (aHu.bki.ae < 37 && aHu.bki.ae > 1) {
         this.e(LongJumpModule.class).setEnabled(true);
      }

      this.NY++;
      if (this.NY == 20) {
         this.e(TerrainSpeedModule.class).setEnabled(true);
      }

      if (!aHu.bki.aO && !(bd.cY > 1.0F)) {
      }
   }

   private static void _OOOoo00o0/* $VF was: 0OOOoo00o0*/() {
      o0o000o0O0o0 = new int[400];
      o0o000o0O0o0[251] = 1048591;
      o0o000o0O0o0[238] = 55867;
      o0o000o0O0o0[100] = 11;
      o0o000o0O0o0[368] = 51361;
      o0o000o0O0o0[335] = -115;
      o0o000o0O0o0[357] = 8428;
      o0o000o0O0o0[49] = 111;
      o0o000o0O0o0[169] = -1;
      o0o000o0O0o0[187] = -799063683;
      o0o000o0O0o0[380] = 50038;
      o0o000o0O0o0[135] = 270549121;
      o0o000o0O0o0[337] = 744461053;
      o0o000o0O0o0[227] = 17;
      o0o000o0O0o0[245] = 1073742748;
      o0o000o0O0o0[253] = 15;
      o0o000o0O0o0[46] = 255;
      o0o000o0O0o0[278] = -1;
      o0o000o0O0o0[376] = 62394;
      o0o000o0O0o0[170] = -84215045;
      o0o000o0O0o0[310] = 13;
      o0o000o0O0o0[132] = 2147481616;
      o0o000o0O0o0[139] = 15;
      o0o000o0O0o0[327] = -25;
      o0o000o0O0o0[295] = 55;
      o0o000o0O0o0[225] = 4194379;
      o0o000o0O0o0[95] = 1108378765;
      o0o000o0O0o0[297] = -613566753;
      o0o000o0O0o0[221] = 13;
      o0o000o0O0o0[343] = 31;
      o0o000o0O0o0[384] = 30285;
      o0o000o0O0o0[36] = 27;
      o0o000o0O0o0[355] = 1;
      o0o000o0O0o0[348] = 13;
      o0o000o0O0o0[113] = 69;
      o0o000o0O0o0[33] = -500;
      o0o000o0O0o0[261] = 536870915;
      o0o000o0O0o0[1] = -15;
      o0o000o0O0o0[114] = 3;
      o0o000o0O0o0[269] = 274146903;
      o0o000o0O0o0[120] = 17;
      o0o000o0O0o0[211] = -1610612704;
      o0o000o0O0o0[112] = -349184333;
      o0o000o0O0o0[263] = 19;
      o0o000o0O0o0[329] = 11;
      o0o000o0O0o0[301] = 25;
      o0o000o0O0o0[240] = 8;
      o0o000o0O0o0[53] = 3;
      o0o000o0O0o0[54] = 25;
      o0o000o0O0o0[259] = 23;
      o0o000o0O0o0[142] = -23;
      o0o000o0O0o0[25] = 17;
      o0o000o0O0o0[50] = 805306455;
      o0o000o0O0o0[399] = 22202;
      o0o000o0O0o0[29] = -55;
      o0o000o0O0o0[150] = 5;
      o0o000o0O0o0[93] = -43;
      o0o000o0O0o0[173] = 13;
      o0o000o0O0o0[185] = 11;
      o0o000o0O0o0[370] = 51361;
      o0o000o0O0o0[258] = 9;
      o0o000o0O0o0[390] = 16061;
      o0o000o0O0o0[393] = -46244;
      o0o000o0O0o0[158] = 27;
      o0o000o0O0o0[208] = -1090785345;
      o0o000o0O0o0[283] = 1;
      o0o000o0O0o0[105] = -95;
      o0o000o0O0o0[383] = 30272;
      o0o000o0O0o0[204] = 25;
      o0o000o0O0o0[266] = 25;
      o0o000o0O0o0[210] = 1;
      o0o000o0O0o0[16] = -172;
      o0o000o0O0o0[215] = -41;
      o0o000o0O0o0[146] = 11;
      o0o000o0O0o0[133] = 31;
      o0o000o0O0o0[72] = 29;
      o0o000o0O0o0[92] = -1;
      o0o000o0O0o0[224] = 1062196213;
      o0o000o0O0o0[264] = 9;
      o0o000o0O0o0[305] = -1;
      o0o000o0O0o0[330] = -1;
      o0o000o0O0o0[138] = 17;
      o0o000o0O0o0[362] = 43902;
      o0o000o0O0o0[110] = -1;
      o0o000o0O0o0[302] = 7;
      o0o000o0O0o0[306] = 51;
      o0o000o0O0o0[0] = -2576;
      o0o000o0O0o0[385] = -30258;
      o0o000o0O0o0[62] = 21;
      o0o000o0O0o0[372] = 29212;
      o0o000o0O0o0[123] = -113;
      o0o000o0O0o0[37] = 5;
      o0o000o0O0o0[94] = 652835029;
      o0o000o0O0o0[206] = -11;
      o0o000o0O0o0[15] = -67;
      o0o000o0O0o0[11] = -2162756;
      o0o000o0O0o0[109] = 1;
      o0o000o0O0o0[341] = 134;
      o0o000o0O0o0[86] = -59;
      o0o000o0O0o0[303] = -954437177;
      o0o000o0O0o0[398] = 19720;
      o0o000o0O0o0[30] = -60;
      o0o000o0O0o0[186] = -55;
      o0o000o0O0o0[149] = 27;
      o0o000o0O0o0[78] = 56;
      o0o000o0O0o0[137] = -1;
      o0o000o0O0o0[280] = 27;
      o0o000o0O0o0[181] = -1639896575;
      o0o000o0O0o0[167] = 1632;
      o0o000o0O0o0[141] = 1963413621;
      o0o000o0O0o0[179] = 5082;
      o0o000o0O0o0[160] = 101;
      o0o000o0O0o0[96] = 109;
      o0o000o0O0o0[59] = 41;
      o0o000o0O0o0[26] = 15;
      o0o000o0O0o0[102] = 2021161022;
      o0o000o0O0o0[144] = 57;
      o0o000o0O0o0[377] = 62413;
      o0o000o0O0o0[117] = -1;
      o0o000o0O0o0[82] = -1171354717;
      o0o000o0O0o0[28] = -55;
      o0o000o0O0o0[236] = 57116;
      o0o000o0O0o0[223] = 89;
      o0o000o0O0o0[14] = 17;
      o0o000o0O0o0[38] = 19;
      o0o000o0O0o0[234] = 11;
      o0o000o0O0o0[290] = 31;
      o0o000o0O0o0[298] = -1;
      o0o000o0O0o0[127] = 3;
      o0o000o0O0o0[364] = 34991;
      o0o000o0O0o0[22] = 7;
      o0o000o0O0o0[284] = 31;
      o0o000o0O0o0[198] = 11;
      o0o000o0O0o0[6] = 605973093;
      o0o000o0O0o0[24] = -262145;
      o0o000o0O0o0[299] = -7;
      o0o000o0O0o0[126] = -27;
      o0o000o0O0o0[73] = 3;
      o0o000o0O0o0[391] = 46296;
      o0o000o0O0o0[326] = -131048;
      o0o000o0O0o0[325] = -1084587701;
      o0o000o0O0o0[178] = -1;
      o0o000o0O0o0[199] = 1557515587;
      o0o000o0O0o0[124] = 57;
      o0o000o0O0o0[250] = -1;
      o0o000o0O0o0[349] = 19;
      o0o000o0O0o0[71] = 21;
      o0o000o0O0o0[85] = 85;
      o0o000o0O0o0[129] = -1369409863;
      o0o000o0O0o0[218] = 127;
      o0o000o0O0o0[157] = 3456;
      o0o000o0O0o0[194] = -2097194;
      o0o000o0O0o0[81] = -671;
      o0o000o0O0o0[275] = 97;
      o0o000o0O0o0[315] = 11;
      o0o000o0O0o0[176] = -2;
      o0o000o0O0o0[392] = 46302;
      o0o000o0O0o0[111] = 1330506175;
      o0o000o0O0o0[197] = 21;
      o0o000o0O0o0[159] = 5;
      o0o000o0O0o0[76] = -1;
      o0o000o0O0o0[246] = -119;
      o0o000o0O0o0[304] = 1600085857;
      o0o000o0O0o0[39] = -45;
      o0o000o0O0o0[107] = -1;
      o0o000o0O0o0[67] = -121;
      o0o000o0O0o0[230] = 0;
      o0o000o0O0o0[44] = -43;
      o0o000o0O0o0[148] = -5;
      o0o000o0O0o0[99] = -111;
      o0o000o0O0o0[244] = 0;
      o0o000o0O0o0[52] = 29;
      o0o000o0O0o0[164] = -1;
      o0o000o0O0o0[13] = 15;
      o0o000o0O0o0[147] = -4;
      o0o000o0O0o0[353] = 57;
      o0o000o0O0o0[308] = -1944890851;
      o0o000o0O0o0[191] = -1;
      o0o000o0O0o0[42] = 21;
      o0o000o0O0o0[155] = -79;
      o0o000o0O0o0[180] = -1455319497;
      o0o000o0O0o0[354] = -39;
      o0o000o0O0o0[196] = 109;
      o0o000o0O0o0[213] = 29;
      o0o000o0O0o0[233] = 5;
      o0o000o0O0o0[265] = 23;
      o0o000o0O0o0[184] = 21;
      o0o000o0O0o0[381] = 49991;
      o0o000o0O0o0[10] = -101;
      o0o000o0O0o0[140] = -1680639328;
      o0o000o0O0o0[79] = -117;
      o0o000o0O0o0[252] = -15;
      o0o000o0O0o0[55] = 7;
      o0o000o0O0o0[232] = 0;
      o0o000o0O0o0[374] = 29212;
      o0o000o0O0o0[60] = 211812352;
      o0o000o0O0o0[340] = -1;
      o0o000o0O0o0[331] = 31;
      o0o000o0O0o0[375] = 62386;
      o0o000o0O0o0[145] = 21;
      o0o000o0O0o0[183] = 11;
      o0o000o0O0o0[312] = 15;
      o0o000o0O0o0[333] = -1431655706;
      o0o000o0O0o0[286] = 19;
      o0o000o0O0o0[5] = -1;
      o0o000o0O0o0[316] = 43;
      o0o000o0O0o0[68] = -5;
      o0o000o0O0o0[328] = 21;
      o0o000o0O0o0[156] = 349184333;
      o0o000o0O0o0[64] = 15;
      o0o000o0O0o0[18] = -1;
      o0o000o0O0o0[352] = -1594008481;
      o0o000o0O0o0[288] = 230;
      o0o000o0O0o0[270] = 47;
      o0o000o0O0o0[7] = -1030792151;
      o0o000o0O0o0[386] = 30285;
      o0o000o0O0o0[69] = 0;
      o0o000o0O0o0[177] = -1;
      o0o000o0O0o0[3] = 23;
      o0o000o0O0o0[289] = 1;
      o0o000o0O0o0[45] = -63;
      o0o000o0O0o0[338] = 59;
      o0o000o0O0o0[203] = 2013265919;
      o0o000o0O0o0[277] = -1025;
      o0o000o0O0o0[75] = -1;
      o0o000o0O0o0[382] = 50038;
      o0o000o0O0o0[282] = 31;
      o0o000o0O0o0[313] = 17;
      o0o000o0O0o0[237] = -1;
      o0o000o0O0o0[89] = -57;
      o0o000o0O0o0[359] = 43892;
      o0o000o0O0o0[255] = -1084587950;
      o0o000o0O0o0[229] = 0;
      o0o000o0O0o0[216] = -95;
      o0o000o0O0o0[267] = 7;
      o0o000o0O0o0[200] = -1;
      o0o000o0O0o0[319] = 15;
      o0o000o0O0o0[378] = 62394;
      o0o000o0O0o0[48] = -89;
      o0o000o0O0o0[2] = 9;
      o0o000o0O0o0[209] = 4;
      o0o000o0O0o0[17] = 91;
      o0o000o0O0o0[118] = -1;
      o0o000o0O0o0[356] = 0;
      o0o000o0O0o0[366] = 34991;
      o0o000o0O0o0[168] = -1;
      o0o000o0O0o0[21] = 25;
      o0o000o0O0o0[347] = 1;
      o0o000o0O0o0[260] = -99;
      o0o000o0O0o0[47] = -41;
      o0o000o0O0o0[8] = 3;
      o0o000o0O0o0[163] = 11;
      o0o000o0O0o0[192] = 29;
      o0o000o0O0o0[291] = 83;
      o0o000o0O0o0[272] = 5;
      o0o000o0O0o0[294] = 21;
      o0o000o0O0o0[65] = 17;
      o0o000o0O0o0[307] = 444596224;
      o0o000o0O0o0[34] = -1;
      o0o000o0O0o0[41] = -44572803;
      o0o000o0O0o0[57] = 113;
      o0o000o0O0o0[19] = -81;
      o0o000o0O0o0[121] = 29;
      o0o000o0O0o0[98] = -65425;
      o0o000o0O0o0[321] = -103;
      o0o000o0O0o0[342] = 1;
      o0o000o0O0o0[104] = 17;
      o0o000o0O0o0[108] = 31;
      o0o000o0O0o0[320] = -1;
      o0o000o0O0o0[182] = 21;
      o0o000o0O0o0[369] = -51368;
      o0o000o0O0o0[241] = 8;
      o0o000o0O0o0[212] = 3;
      o0o000o0O0o0[32] = 105;
      o0o000o0O0o0[151] = -2147482801;
      o0o000o0O0o0[51] = -87;
      o0o000o0O0o0[248] = 29;
      o0o000o0O0o0[188] = -15;
      o0o000o0O0o0[249] = 2014922929;
      o0o000o0O0o0[243] = 9;
      o0o000o0O0o0[365] = -35038;
      o0o000o0O0o0[314] = 21;
      o0o000o0O0o0[322] = -490761760;
      o0o000o0O0o0[43] = 11;
      o0o000o0O0o0[274] = -79;
      o0o000o0O0o0[166] = 5;
      o0o000o0O0o0[63] = -101;
      o0o000o0O0o0[27] = -1;
      o0o000o0O0o0[332] = 1;
      o0o000o0O0o0[396] = 19720;
      o0o000o0O0o0[397] = -19759;
      o0o000o0O0o0[217] = 777828723;
      o0o000o0O0o0[293] = -21;
      o0o000o0O0o0[83] = 29;
      o0o000o0O0o0[360] = 43902;
      o0o000o0O0o0[256] = 19;
      o0o000o0O0o0[309] = 19;
      o0o000o0O0o0[175] = -1;
      o0o000o0O0o0[91] = 1762037865;
      o0o000o0O0o0[58] = 1963413621;
      o0o000o0O0o0[292] = -1561806292;
      o0o000o0O0o0[346] = 31;
      o0o000o0O0o0[207] = 121;
      o0o000o0O0o0[287] = 13;
      o0o000o0O0o0[40] = -77;
      o0o000o0O0o0[61] = 11;
      o0o000o0O0o0[324] = -117;
      o0o000o0O0o0[134] = 1;
      o0o000o0O0o0[351] = 27;
      o0o000o0O0o0[242] = 7;
      o0o000o0O0o0[226] = 75;
      o0o000o0O0o0[336] = 3;
      o0o000o0O0o0[189] = -286331153;
      o0o000o0O0o0[235] = -1;
      o0o000o0O0o0[371] = 29211;
      o0o000o0O0o0[84] = -291184309;
      o0o000o0O0o0[87] = 118;
      o0o000o0O0o0[80] = -61;
      o0o000o0O0o0[373] = 29194;
      o0o000o0O0o0[350] = -3077;
      o0o000o0O0o0[247] = 3;
      o0o000o0O0o0[88] = -93;
      o0o000o0O0o0[389] = 16100;
      o0o000o0O0o0[334] = 7;
      o0o000o0O0o0[77] = 13;
      o0o000o0O0o0[122] = 3;
      o0o000o0O0o0[220] = -1;
      o0o000o0O0o0[276] = 83;
      o0o000o0O0o0[222] = -530838688;
      o0o000o0O0o0[311] = 1610612735;
      o0o000o0O0o0[231] = 0;
      o0o000o0O0o0[56] = -1583;
      o0o000o0O0o0[136] = -294913;
      o0o000o0O0o0[201] = -266059921;
      o0o000o0O0o0[31] = -13;
      o0o000o0O0o0[273] = 724452139;
      o0o000o0O0o0[296] = 29;
      o0o000o0O0o0[257] = 13;
      o0o000o0O0o0[268] = -7;
      o0o000o0O0o0[128] = 29;
      o0o000o0O0o0[394] = 46302;
      o0o000o0O0o0[161] = 4194304;
      o0o000o0O0o0[239] = 61931;
      o0o000o0O0o0[12] = 67;
      o0o000o0O0o0[9] = 29;
      o0o000o0O0o0[214] = -121;
      o0o000o0O0o0[23] = 59;
      o0o000o0O0o0[379] = 50040;
      o0o000o0O0o0[171] = 41;
      o0o000o0O0o0[202] = 91;
      o0o000o0O0o0[345] = 524288;
      o0o000o0O0o0[190] = 536870913;
      o0o000o0O0o0[339] = -75;
      o0o000o0O0o0[74] = 10;
      o0o000o0O0o0[130] = -69;
      o0o000o0O0o0[344] = 35;
      o0o000o0O0o0[125] = -87;
      o0o000o0O0o0[97] = -31;
      o0o000o0O0o0[131] = -3;
      o0o000o0O0o0[195] = -69;
      o0o000o0O0o0[154] = 27;
      o0o000o0O0o0[116] = -8388608;
      o0o000o0O0o0[153] = 5;
      o0o000o0O0o0[162] = 21;
      o0o000o0O0o0[285] = 1;
      o0o000o0O0o0[70] = 11;
      o0o000o0O0o0[388] = 16061;
      o0o000o0O0o0[262] = 13;
      o0o000o0O0o0[152] = 1227133513;
      o0o000o0O0o0[193] = 3;
      o0o000o0O0o0[172] = -41;
      o0o000o0O0o0[279] = 5;
      o0o000o0O0o0[271] = 1556147571;
      o0o000o0O0o0[66] = 124;
      o0o000o0O0o0[106] = -18;
      o0o000o0O0o0[254] = 17;
      o0o000o0O0o0[165] = 27;
      o0o000o0O0o0[367] = 51370;
      o0o000o0O0o0[281] = 67108864;
      o0o000o0O0o0[20] = 0;
      o0o000o0O0o0[317] = -86;
      o0o000o0O0o0[90] = 42237;
      o0o000o0O0o0[174] = 19;
      o0o000o0O0o0[300] = 36864;
      o0o000o0O0o0[4] = -5;
      o0o000o0O0o0[358] = 8444;
      o0o000o0O0o0[323] = 103;
      o0o000o0O0o0[219] = -1;
      o0o000o0O0o0[119] = 15;
      o0o000o0O0o0[35] = 83;
      o0o000o0O0o0[115] = 29;
      o0o000o0O0o0[103] = -51;
      o0o000o0O0o0[387] = 16052;
      o0o000o0O0o0[363] = 34979;
      o0o000o0O0o0[205] = 7;
      o0o000o0O0o0[143] = 67108921;
      o0o000o0O0o0[228] = 15;
      o0o000o0O0o0[101] = 21;
      o0o000o0O0o0[361] = 43819;
      o0o000o0O0o0[318] = -1;
      o0o000o0O0o0[395] = 19724;
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var31 = new Object[29];
      long[] var32 = new long[29];
      Object[] var10000 = oO00O0OO0ooO;
      if (oO00O0OO0ooO == null) {
         var10000 = oO00O0OO0ooO = new Object[1];
         var31[24] = new byte[16];
         ((byte[])var31[24])[10] = 85;
         ((byte[])var31[24])[12] = -115;
         ((byte[])var31[24])[11] = -7;
         ((byte[])var31[24])[7] = 22;
         ((byte[])var31[24])[8] = 119;
         ((byte[])var31[24])[14] = 49;
         ((byte[])var31[24])[13] = -125;
         ((byte[])var31[24])[9] = 89;
         ((byte[])var31[24])[6] = -126;
         ((byte[])var31[24])[4] = -39;
         ((byte[])var31[24])[1] = 77;
         ((byte[])var31[24])[2] = 121;
         ((byte[])var31[24])[0] = -10;
         ((byte[])var31[24])[3] = 63;
         ((byte[])var31[24])[5] = 1;
         ((byte[])var31[24])[15] = -13;
         var10000[0] = (byte[])var31[24];
      }

      var31[27] = (byte[])var10000[0];
      if (_obf_47 == null) {
         var31[3] = new byte[32];
         ((byte[])var31[3])[28] = 77;
         ((byte[])var31[3])[11] = -62;
         ((byte[])var31[3])[4] = 14;
         ((byte[])var31[3])[0] = -81;
         ((byte[])var31[3])[26] = 113;
         ((byte[])var31[3])[10] = 2;
         ((byte[])var31[3])[2] = -84;
         ((byte[])var31[3])[16] = -75;
         ((byte[])var31[3])[14] = -15;
         ((byte[])var31[3])[27] = -56;
         ((byte[])var31[3])[3] = -66;
         ((byte[])var31[3])[19] = 122;
         ((byte[])var31[3])[7] = 86;
         ((byte[])var31[3])[17] = 12;
         ((byte[])var31[3])[9] = -3;
         ((byte[])var31[3])[8] = -43;
         ((byte[])var31[3])[22] = 30;
         ((byte[])var31[3])[23] = 77;
         ((byte[])var31[3])[13] = 13;
         ((byte[])var31[3])[29] = 74;
         ((byte[])var31[3])[6] = -29;
         ((byte[])var31[3])[12] = -6;
         ((byte[])var31[3])[18] = -49;
         ((byte[])var31[3])[21] = -20;
         ((byte[])var31[3])[5] = -2;
         ((byte[])var31[3])[20] = -125;
         ((byte[])var31[3])[24] = -101;
         ((byte[])var31[3])[1] = -7;
         ((byte[])var31[3])[15] = -20;
         ((byte[])var31[3])[30] = 29;
         ((byte[])var31[3])[31] = 42;
         ((byte[])var31[3])[25] = 32;
         var31[1] = new byte[((byte[])var31[27]).length + ((byte[])var31[3]).length];
         System.arraycopy((byte[])var31[27], 0, (byte[])var31[1], 0, ((byte[])var31[27]).length);
         System.arraycopy((byte[])var31[3], 0, (byte[])var31[1], ((byte[])var31[27]).length, ((byte[])var31[3]).length);
         String var40 = ooo00oo0Ooo0[1];
         if (ooo00oo0Ooo0[1] == null) {
            var31[14] = "螞螒螙螘螜螂螭螻蟂螸螚蟏螿蟁螱螜螏螟".toCharArray();
            long var33 = 0L;
            var32[7] = var33;

            while ((int)var32[7] < ((char[])var31[14]).length) {
               ((char[])var31[14])[(int)var32[7]] = (char)(
                  (char)(
                     ~(
                        (char)(
                           (char)(
                                 (char)(
                                       (char)(
                                             ~(
                                                (char)(
                                                   (char)(
                                                         (char)((char)((char)(((char[])var31[14])[(int)var32[7]] + '\ueb1b') - (int)var32[7]) - '\uedca') + '쳵'
                                                      )
                                                      ^ (int)var32[7]
                                                )
                                             )
                                          )
                                          + (int)var32[7]
                                    )
                                    - (int)var32[7]
                              )
                              - '깬'
                        )
                     )
                  )
               );
               var33 = (long)((int)var32[7] + 1);
               var32[7] = var33;
            }

            var40 = ooo00oo0Ooo0[1] = new String((char[])var31[14]);
         }

         var31[23] = SecretKeyFactory.getInstance(var40);
         var31[10] = new byte[16];
         ((byte[])var31[10])[2] = -41;
         ((byte[])var31[10])[14] = -99;
         ((byte[])var31[10])[13] = -122;
         ((byte[])var31[10])[10] = 106;
         ((byte[])var31[10])[12] = 106;
         ((byte[])var31[10])[6] = 97;
         ((byte[])var31[10])[5] = -117;
         ((byte[])var31[10])[9] = 35;
         ((byte[])var31[10])[4] = 13;
         ((byte[])var31[10])[3] = -64;
         ((byte[])var31[10])[11] = -49;
         ((byte[])var31[10])[7] = -38;
         ((byte[])var31[10])[1] = 113;
         ((byte[])var31[10])[15] = 47;
         ((byte[])var31[10])[0] = -38;
         ((byte[])var31[10])[8] = 44;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var31[1], StandardCharsets.UTF_8).toCharArray(), (byte[])var31[10], 26, 256);
         var31[13] = ((SecretKeyFactory)var31[23]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var31[13];
         String var10003 = ooo00oo0Ooo0[2];
         if (ooo00oo0Ooo0[2] == null) {
            var31[14] = "\ue06e汮ѩ".toCharArray();
            long var36 = 0L;
            var32[7] = var36;

            while ((int)var32[7] < ((char[])var31[14]).length) {
               ((char[])var31[14])[(int)var32[7]] = (char)(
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
                                                                                                (char)(
                                                                                                      (char)(((char[])var31[14])[(int)var32[7]] + '얃')
                                                                                                         ^ (int)var32[7]
                                                                                                   )
                                                                                                   - 8305
                                                                                             )
                                                                                             << 15
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var31[14])[(int)var32[7]] + '얃')
                                                                                                         ^ (int)var32[7]
                                                                                                   )
                                                                                                   - 8305
                                                                                             )
                                                                                             >>> 1
                                                                                    )
                                                                                    + (int)var32[7]
                                                                              )
                                                                              >>> 14
                                                                           | (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var31[14])[(int)var32[7]] + '얃')
                                                                                                         ^ (int)var32[7]
                                                                                                   )
                                                                                                   - 8305
                                                                                             )
                                                                                             << 15
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var31[14])[(int)var32[7]] + '얃')
                                                                                                         ^ (int)var32[7]
                                                                                                   )
                                                                                                   - 8305
                                                                                             )
                                                                                             >>> 1
                                                                                    )
                                                                                    + (int)var32[7]
                                                                              )
                                                                              << 2
                                                                     )
                                                                  )
                                                               )
                                                               + (int)var32[7]
                                                         )
                                                         >>> '\n'
                                                      | (char)(
                                                            (char)(
                                                                  ~(
                                                                     (char)(
                                                                        (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var31[14])[(int)var32[7]] + '얃')
                                                                                                         ^ (int)var32[7]
                                                                                                   )
                                                                                                   - 8305
                                                                                             )
                                                                                             << 15
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var31[14])[(int)var32[7]] + '얃')
                                                                                                         ^ (int)var32[7]
                                                                                                   )
                                                                                                   - 8305
                                                                                             )
                                                                                             >>> 1
                                                                                    )
                                                                                    + (int)var32[7]
                                                                              )
                                                                              >>> 14
                                                                           | (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var31[14])[(int)var32[7]] + '얃')
                                                                                                         ^ (int)var32[7]
                                                                                                   )
                                                                                                   - 8305
                                                                                             )
                                                                                             << 15
                                                                                          | (char)(
                                                                                                (char)(
                                                                                                      (char)(((char[])var31[14])[(int)var32[7]] + '얃')
                                                                                                         ^ (int)var32[7]
                                                                                                   )
                                                                                                   - 8305
                                                                                             )
                                                                                             >>> 1
                                                                                    )
                                                                                    + (int)var32[7]
                                                                              )
                                                                              << 2
                                                                     )
                                                                  )
                                                               )
                                                               + (int)var32[7]
                                                         )
                                                         << 6
                                                )
                                                + (int)var32[7]
                                          )
                                          + (int)var32[7]
                                    )
                                    + (int)var32[7]
                              )
                              - (int)var32[7]
                        )
                        ^ 16380
                  )
               );
               var36 = (long)((int)var32[7] + 1);
               var32[7] = var36;
            }

            var10003 = ooo00oo0Ooo0[2] = new String((char[])var31[14]);
         }

         SecretKeySpec var41 = new SecretKeySpec(var10002, var10003);
         _obf_47 = var41;
      }

      var31[8] = Base64.getDecoder().decode(var1);
      var31[0] = Arrays.copyOfRange((byte[])var31[8], 0, 16);
      var31[25] = Arrays.copyOfRange((byte[])var31[8], 16, ((byte[])var31[8]).length);
      String var42 = ooo00oo0Ooo0[3];
      if (ooo00oo0Ooo0[3] == null) {
         var31[14] = "㭠⽢㵤\ue966ᵨᑪ\u2d6c८ੰﵲ൴\uf576䝸\ue27a\u0b7cﹾ隁鮃ꂅꆇ".toCharArray();
         long var38 = 0L;
         var32[7] = var38;

         while ((int)var32[7] < ((char[])var31[14]).length) {
            ((char[])var31[14])[(int)var32[7]] = (char)(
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
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    >>> '\t'
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    << 7
                                                                           )
                                                                           >>> '\t'
                                                                        | (char)(
                                                                              (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    >>> '\t'
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    << 7
                                                                           )
                                                                           << 7
                                                                  )
                                                               )
                                                               - (int)var32[7]
                                                         )
                                                         - '鷱'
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
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    >>> '\t'
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    << 7
                                                                           )
                                                                           >>> '\t'
                                                                        | (char)(
                                                                              (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    >>> '\t'
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    << 7
                                                                           )
                                                                           << 7
                                                                  )
                                                               )
                                                               - (int)var32[7]
                                                         )
                                                         - '鷱'
                                                   )
                                                   << 7
                                          )
                                          ^ (int)var32[7]
                                    )
                                    ^ 17636
                              )
                              ^ '슡'
                        )
                        >>> '\r'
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
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    >>> '\t'
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    << 7
                                                                           )
                                                                           >>> '\t'
                                                                        | (char)(
                                                                              (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    >>> '\t'
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    << 7
                                                                           )
                                                                           << 7
                                                                  )
                                                               )
                                                               - (int)var32[7]
                                                         )
                                                         - '鷱'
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
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    >>> '\t'
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    << 7
                                                                           )
                                                                           >>> '\t'
                                                                        | (char)(
                                                                              (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    >>> '\t'
                                                                                 | (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     (char)(-((char[])var31[14])[(int)var32[7]])
                                                                                                                        - (int)var32[7]
                                                                                                                  )
                                                                                                                  - '컩'
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      + 27896
                                                                                                )
                                                                                                + (int)var32[7]
                                                                                          )
                                                                                          + 28083
                                                                                    )
                                                                                    << 7
                                                                           )
                                                                           << 7
                                                                  )
                                                               )
                                                               - (int)var32[7]
                                                         )
                                                         - '鷱'
                                                   )
                                                   << 7
                                          )
                                          ^ (int)var32[7]
                                    )
                                    ^ 17636
                              )
                              ^ '슡'
                        )
                        << 3
               )
            );
            var38 = (long)((int)var32[7] + 1);
            var32[7] = var38;
         }

         var42 = ooo00oo0Ooo0[3] = new String((char[])var31[14]);
      }

      var31[28] = Cipher.getInstance(var42);
      ((Cipher)var31[28]).init(2, (SecretKey)_obf_47, new IvParameterSpec((byte[])var31[0]));
      var31[22] = ((Cipher)var31[28]).doFinal((byte[])var31[25]);
      return O0OoOO0OOOOO[var0] = new String((byte[])var31[22], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public LongJump_BloxdMode(String var1, LongJumpModule var2) {
      super(var1, var2);
      this.Lt = -1.0;
      this.NZ = this::c;
      this.Oa = LongJump_BloxdMode::f;
   }

   static {
      Object[] var24 = new Object[24];
      long[] var25 = new long[24];
      _OOOoo00o0();
      long var26 = 1065896059902776813L;
      var25[11] = var26;
      var26 = var25[11] ^ ((long)0 << 32 ^ var25[11]) & -4294967296L;
      var25[11] = var26;
      String var10000 = O0OoOO0OOOOO[0];
      if (O0OoOO0OOOOO[0] == null) {
         String var10001 = ooo00oo0Ooo0[0];
         if (ooo00oo0Ooo0[0] == null) {
            var24[6] = "잞ꠞ裞珞䢞⠞\u0fde\ue81d핝뤝锝猝喝⧝ዝ\uea1c활띜錜紜夜㈜\u19dc\uf41b퇛ﮡ•礛军㆛ꋢ\uf45a팚ԣ\u1ae3羚攣蠣\ua7e3﹙\ue663Ƥ饙给巙禤ᔙ쎤\ue264뗘⌥䚥擥㋘ꐥ킥\ude97٦ꇗ㬦樦籦鮦W\ue266쓖㗧壧座讧⡖ॖ\uf727ᕨ⋨妨沨骨龨୕\ue4a8ͩ∩嫩秩駩넩썩﹩ᱪ⭪勪碪遪뭪\udcaa︪ᝫ㽫嵫緫餫눫\ue02bﺫᘬㄬ呬窬葬뾬ퟬ溺ይ㌭嶭脭鲭됭\udbed玲ᔮ䁮嬮鈮ꇮ쉮\ud8aeଯ➯䞯噯軯闯릯\ue7afৰᤰ勰槰籰곰텰\uec30ᕱᰱ䪱嵱迱뉱몱ힱ隣㊲勲Ⅎ脲떲퍲鰲ጳỳ坳᭳鍳낳셳\udf73ᡴḴ䑴玴"
               .toCharArray();
            var26 = 0L;
            var25[7] = var26;

            while ((int)var25[7] < ((char[])var24[6]).length) {
               ((char[])var24[6])[(int)var25[7]] = (char)(
                  (char)(
                     (char)(
                           (char)(
                                    -(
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
                                                                                             -(
                                                                                                (char)(
                                                                                                   ~(
                                                                                                      (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var24[6])[(int)var25[7]] >>> 5
                                                                                                                        | ((char[])var24[6])[(int)var25[7]]
                                                                                                                           << 11
                                                                                                                  )
                                                                                                                  - (int)var25[7]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          + '\udf1c'
                                                                                    )
                                                                                    ^ (int)var25[7]
                                                                              )
                                                                           )
                                                                        )
                                                                     )
                                                                  )
                                                                  - '\uda3b'
                                                            )
                                                            + '\uf1eb'
                                                      )
                                                      << '\b'
                                                   | (char)(
                                                         (char)(
                                                               (char)(
                                                                     ~(
                                                                        (char)(
                                                                           -(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             -(
                                                                                                (char)(
                                                                                                   ~(
                                                                                                      (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var24[6])[(int)var25[7]] >>> 5
                                                                                                                        | ((char[])var24[6])[(int)var25[7]]
                                                                                                                           << 11
                                                                                                                  )
                                                                                                                  - (int)var25[7]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          + '\udf1c'
                                                                                    )
                                                                                    ^ (int)var25[7]
                                                                              )
                                                                           )
                                                                        )
                                                                     )
                                                                  )
                                                                  - '\uda3b'
                                                            )
                                                            + '\uf1eb'
                                                      )
                                                      >>> '\b'
                                             )
                                             ^ (int)var25[7]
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
                                                               (char)(
                                                                     ~(
                                                                        (char)(
                                                                           -(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             -(
                                                                                                (char)(
                                                                                                   ~(
                                                                                                      (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var24[6])[(int)var25[7]] >>> 5
                                                                                                                        | ((char[])var24[6])[(int)var25[7]]
                                                                                                                           << 11
                                                                                                                  )
                                                                                                                  - (int)var25[7]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          + '\udf1c'
                                                                                    )
                                                                                    ^ (int)var25[7]
                                                                              )
                                                                           )
                                                                        )
                                                                     )
                                                                  )
                                                                  - '\uda3b'
                                                            )
                                                            + '\uf1eb'
                                                      )
                                                      << '\b'
                                                   | (char)(
                                                         (char)(
                                                               (char)(
                                                                     ~(
                                                                        (char)(
                                                                           -(
                                                                              (char)(
                                                                                 (char)(
                                                                                       (char)(
                                                                                             -(
                                                                                                (char)(
                                                                                                   ~(
                                                                                                      (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var24[6])[(int)var25[7]] >>> 5
                                                                                                                        | ((char[])var24[6])[(int)var25[7]]
                                                                                                                           << 11
                                                                                                                  )
                                                                                                                  - (int)var25[7]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                )
                                                                                             )
                                                                                          )
                                                                                          + '\udf1c'
                                                                                    )
                                                                                    ^ (int)var25[7]
                                                                              )
                                                                           )
                                                                        )
                                                                     )
                                                                  )
                                                                  - '\uda3b'
                                                            )
                                                            + '\uf1eb'
                                                      )
                                                      >>> '\b'
                                             )
                                             ^ (int)var25[7]
                                       )
                                    )
                                 )
                                 >>> '\t'
                        )
                        - (int)var25[7]
                  )
               );
               var26 = (long)((int)var25[7] + 1);
               var25[7] = var26;
            }

            var10001 = ooo00oo0Ooo0[0] = new String((char[])var24[6]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var24[5] = var10000.toCharArray();
      var26 = -5554027625467798609L;
      var25[17] = var26;
      var26 = var25[17] ^ ((long)98 << 32 ^ var25[17]) & -4294967296L;
      var25[17] = var26;
      var26 = var25[11] ^ (0L ^ var25[11]) & 4294967295L;
      var25[11] = var26;

      while ((int)var25[11] < (int)(var25[17] >>> 32)) {
         char[] var45 = (char[])var24[5];
         int var49 = (int)var25[11];
         var26 = var25[11] ^ (var25[11] ^ var25[11] + 1L) & 4294967295L;
         var25[11] = var26;
         char var46 = var45[var49];
         var26 = -4630440753661615167L;
         var25[2] = var26;
         var26 = var25[2] ^ ((long)var46 << 32 ^ var25[2]) & -4294967296L;
         var25[2] = var26;
         char[] var47 = (char[])var24[5];
         var49 = (int)var25[11];
         var26 = var25[11] ^ (var25[11] ^ var25[11] + 1L) & 4294967295L;
         var25[11] = var26;
         var26 = var25[17] ^ ((long)var47[var49] ^ var25[17]) & 4294967295L;
         var25[17] = var26;
         int var48 = (int)(var25[2] >>> 32) << 16 | (int)var25[17];
         var26 = 1826020054822386837L;
         var25[9] = var26;
         var26 = var25[9] ^ ((long)var48 << 32 ^ var25[9]) & -4294967296L;
         var25[9] = var26;
         var24[14] = new char[(int)(var25[9] >>> 32)];
         var26 = var25[2] ^ (0L ^ var25[2]) & 4294967295L;
         var25[2] = var26;

         while ((int)var25[2] < (int)(var25[9] >>> 32)) {
            ((char[])var24[14])[(int)var25[2]] = ((char[])var24[5])[(int)var25[11] + (int)var25[2]];
            var26 = var25[2] ^ (var25[2] ^ var25[2] + 1L) & 4294967295L;
            var25[2] = var26;
         }

         var49 = (int)(var25[11] >>> 32);
         var26 = var25[11] + 4294967296L;
         var25[11] = var26;
         Oo0o00000O00[var49] = new String((char[])var24[14]);
         var26 = var25[11] ^ ((long)((int)var25[11] + (int)(var25[9] >>> 32)) ^ var25[11]) & 4294967295L;
         var25[11] = var26;
      }
   }

   @Override
   public void onDisable() {
      this.e(TerrainSpeedModule.class).setEnabled(true);
   }

   public static void f(ej var0) {
      if (aHu.bki.aO) {
         bc.cR = false;
      }

      aHu.bki.aTt = 0.1F;
      if (!aHu.bki.aO && !(bd.cY > 1.0F)) {
      }
   }

   @Override
   public void onEnable() {
      long[] var7 = new long[5];
      this.e(TerrainSpeedModule.class).setEnabled((((-2162689 >>> o0o000o0O0o0[13] | -2162689 << 17) ^ -67) & 1) != 0);
      ait.stop();
      this.Lr = aHu.bki.cLn.cMU;
      if (this.hM() == -1) {
         String var13 = o0Oo000O0oO;
         if (o0Oo000O0oO == null) {
            var13 = o0Oo000O0oO = "you need a projectile in you" + "r hotbar for this";
         }

         ChatUtil.b(var13);
      } else {
         int var10000 = this.hM();
         long var8 = 6380474780177448300L;
         var7[3] = var8;
         var8 = var7[3] ^ ((long)var10000 << 32 ^ var7[3]) & -4294967296L;
         var7[3] = var8;
         if ((int)(var7[3] >>> 32) != -1) {
            bu var11 = this.d(bu.class);
            bu.setSlot((int)(var7[3] >>> 32));
         } else {
            String var12 = _obf_46;
            if (_obf_46 == null) {
               var12 = _obf_46 = "you need a projectile in your h" + "otbar for this";
            }

            ChatUtil.b(var12);
         }

         bg.damage(false);
         this.NY = 0;
      }
   }

   public int hM() {
      Object[] var8 = new Object[7];
      long[] var9 = new long[7];
      long var10 = -7978848969863439462L;
      var9[1] = var10;
      var10 = var9[1] ^ ((long)0 << 32 ^ var9[1]) & -4294967296L;
      var9[1] = var10;

      while ((int)(var9[1] >>> 32) < 9) {
         var8[4] = aHu.bki.cLn.fi((int)(var9[1] >>> 32));
         if ((ItemStack)var8[4] != null && ((ItemStack)var8[4]).bP() == Items.cSz) {
            return (int)(var9[1] >>> 32);
         }

         var10 = var9[1] + 4294967296L;
         var9[1] = var10;
      }

      var10 = var9[1] ^ (0L ^ var9[1]) & -4294967296L;
      var9[1] = var10;

      while ((int)(var9[1] >>> 32) < 9) {
         var8[4] = aHu.bki.cLn.fi((int)(var9[1] >>> 32));
         if ((ItemStack)var8[4] != null && ((ItemStack)var8[4]).bP() == Items.cUl) {
            return (int)(var9[1] >>> 32);
         }

         var10 = var9[1] + 4294967296L;
         var9[1] = var10;
      }

      var10 = var9[1] ^ (0L ^ var9[1]) & -4294967296L;
      var9[1] = var10;

      while ((int)(var9[1] >>> 32) < 9) {
         var8[4] = aHu.bki.cLn.fi((int)(var9[1] >>> 32));
         if ((ItemStack)var8[4] != null && ((ItemStack)var8[4]).bP() == Items.cUj || (ItemStack)var8[4] != null && ((ItemStack)var8[4]).bP() == Items.cTX) {
            return (int)(var9[1] >>> 32);
         }

         var10 = var9[1] + 4294967296L;
         var9[1] = var10;
      }

      var10 = var9[1] ^ (0L ^ var9[1]) & -4294967296L;
      var9[1] = var10;

      while ((int)(var9[1] >>> 32) < 9) {
         var8[4] = aHu.bki.cLn.fi((int)(var9[1] >>> 32));
         if ((ItemStack)var8[4] != null && ((ItemStack)var8[4]).bP() == Items.cUc || (ItemStack)var8[4] != null && ((ItemStack)var8[4]).bP() == Items.cTX) {
            return (int)(var9[1] >>> 32);
         }

         var10 = var9[1] + 4294967296L;
         var9[1] = var10;
      }

      return -1;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
