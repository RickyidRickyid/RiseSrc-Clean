package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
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

public class Speed_Grim2Mode extends aks<SpeedModule> {
   public static String Oo0o00000O00;
   public boolean Eq;
   public int Hq;
   @EventLink
   public dk<Event_ee> RQ;
   public static Object[] _obf_44;
   @EventLink
   public dk<Event_ep> RR;
   public static Object O0OoOO0OOOOO;
   public static String o0Oo000O0oO;
   @EventLink
   public dk<Event_ea> RV;
   @EventLink
   public dk<Event_fi> RW;
   public boolean gD;
   public BooleanValue RO;
   public int RN;
   @EventLink
   public dk<Event_fe> RX;
   @EventLink
   public dk<Event_ei> RS;
   public static String _obf_45;
   private static int[] oOo00Oo0OOo0;
   public boolean Gc;
   public static String[] o0o000o0O0o0 = new String[4];
   public static String[] ooo00oo0Ooo0 = new String[1];
   public static Object[] oO00O0OO0ooO = new Object[7];
   @EventLink
   public dk<ej> RT;
   public NumberValue RP;
   @EventLink
   public dk<Event_eh> RU;
   private static int oo000o00Oo00;
   private static boolean o0000000O000;

   public void b(Event_ep var1) {
      long[] var7 = new long[4];
      if (aHu.bki.aO) {
         this.RN++;
      } else {
         this.RN = 0;
      }

      if (this.RN >= -(oOo00Oo0OOo0[145] * 349184333 * -119) && aHu.bki.aO) {
      }

      if (this.Hq > -1) {
         long var8 = Double.doubleToRawLongBits(0.03);
         var7[2] = var8;
         if (this.Hq % 2 == 0) {
            var8 = Double.doubleToRawLongBits(aHu.bki.aO ? 0.085 : 0.03);
            var7[2] = var8;
         }

         ait.moveFlying(Double.longBitsToDouble(var7[2]) * this.RP.xq().doubleValue());
      }

      this.Hq++;
   }

   @Override
   public void onEnable() {
      if (!this.RO.xq()) {
         ahu.m(new net.minecraft.network.play.client.e(true));
         ahu.m(new net.minecraft.network.play.client.e(false));
      } else {
         ahu.m(new net.minecraft.network.play.client.e(false));
         ahu.m(new net.minecraft.network.play.client.e(false));
      }

      if (!ViaLoadingBase.getInstance().getTargetVersion().equalTo(ProtocolVersion.v1_8)
         && !ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_18_2)) {
         String var1 = Oo0o00000O00;
         if (Oo0o00000O00 == null) {
            var1 = Oo0o00000O00 = "ping needs to be below 150ms for this to " + "work consistantly";
         }

         ChatUtil.b(var1);
      } else {
         String var10000 = _obf_45;
         if (_obf_45 == null) {
            var10000 = _obf_45 = "this will only work " + "1.9-1.18.1";
         }

         ChatUtil.b(var10000);
      }

      this.Hq = 0;
      this.RN = 0;
      aHu.bka.dDF = 1.0F;
   }

   static {
      Object[] var22 = new Object[22];
      long[] var23 = new long[22];
      _OOOoo00o0();
      long var24 = -2985386975590566533L;
      var23[13] = var24;
      var24 = var23[13] ^ ((long)0 ^ var23[13]) & 4294967295L;
      var23[13] = var24;
      String var10000 = ooo00oo0Ooo0[0];
      if (ooo00oo0Ooo0[0] == null) {
         String var10001 = o0o000o0O0o0[0];
         if (o0o000o0O0o0[0] == null) {
            var22[9] = "⬁ⵁ⭽䊽䷹䌹ཽಽ\u0df1ေ䁽侽\u0cf9ഹ㝽咽᳡⼡㹽Ჽ㿹㌹䍽䎽㓱ᘱ䥽Ⴝ᳹☹ᅽᒽ㷁堁䝽㾽䓹娹≽㚽ᯱ⠱⑽↽䳹⨹幽嶽埡䐡恽㺽⿹ᨹ\u197d⦽䓱帱䉽ⲽΌ儹㭽䎽䢁䍁❽丽᷹⎹ᵽ伽ᯱ㶱䭽䠽⛹㾹㍽伽䣡亡捽愽⿹亹ぽ㐽棱⦱䑽愽䳹妹䉽唽棁䦁㝽夽⫹➹好㤽曱⺱潽㬽曹㪹⽽儽ⳡⶡ㕽漽⛹嶹好⼽ⷱ䢱㉽崽䧹⪹卽㸽弁十兽咽䯹ⰹ孽⮽仱吱孽㞽峹㐹兽疽䗡搡㭽玽㯹㘹絽禽盱㬱穽䦽㫹搹煽㮽嫁䨁聽㞽㋹戹噽䂽毱䤱㙽碽䫹眹彽㞽囡挡筽殽泹搹籽庽拱稱㵽㶽惹缹䍽䪽䲁桁㥽瀽䏹冹聽戽䗱抱潽漽䳹膹佽落員涡楽䜽痹䆹筽笽"
               .toCharArray();
            var24 = 0L;
            var23[6] = var24;

            while ((int)var23[6] < ((char[])var22[9]).length) {
               ((char[])var22[9])[(int)var23[6]] = (char)(
                  (char)(
                     (char)(
                              (char)(
                                    (char)(
                                          ~(
                                             (char)(
                                                (char)(
                                                      (char)((char)((char)(~((char)(~((char[])var22[9])[(int)var23[6]]))) ^ (int)var23[6]) + (int)var23[6])
                                                            << '\n'
                                                         | (char)((char)((char)(~((char)(~((char[])var22[9])[(int)var23[6]]))) ^ (int)var23[6]) + (int)var23[6])
                                                            >>> 6
                                                   )
                                                   - '釞'
                                             )
                                          )
                                       )
                                       + 29747
                                 )
                                 + (int)var23[6]
                           )
                           >>> 2
                        | (char)(
                              (char)(
                                    (char)(
                                          ~(
                                             (char)(
                                                (char)(
                                                      (char)((char)((char)(~((char)(~((char[])var22[9])[(int)var23[6]]))) ^ (int)var23[6]) + (int)var23[6])
                                                            << '\n'
                                                         | (char)((char)((char)(~((char)(~((char[])var22[9])[(int)var23[6]]))) ^ (int)var23[6]) + (int)var23[6])
                                                            >>> 6
                                                   )
                                                   - '釞'
                                             )
                                          )
                                       )
                                       + 29747
                                 )
                                 + (int)var23[6]
                           )
                           << 14
                  )
               );
               var24 = (long)((int)var23[6] + 1);
               var23[6] = var24;
            }

            var10001 = o0o000o0O0o0[0] = new String((char[])var22[9]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var22[8] = var10000.toCharArray();
      var24 = var23[13] ^ (588410519552L ^ var23[13]) & -4294967296L;
      var23[13] = var24;
      var24 = -1628170272729183629L;
      var23[5] = var24;
      var24 = var23[5] ^ ((long)0 ^ var23[5]) & 4294967295L;
      var23[5] = var24;

      while ((int)var23[5] < (int)(var23[13] >>> 32)) {
         char[] var43 = (char[])var22[8];
         int var47 = (int)var23[5];
         var24 = var23[5] ^ (var23[5] ^ var23[5] + 1L) & 4294967295L;
         var23[5] = var24;
         char var44 = var43[var47];
         var24 = 2720006838327080536L;
         var23[12] = var24;
         var24 = var23[12] ^ ((long)var44 << 32 ^ var23[12]) & -4294967296L;
         var23[12] = var24;
         char[] var45 = (char[])var22[8];
         var47 = (int)var23[5];
         var24 = var23[5] ^ (var23[5] ^ var23[5] + 1L) & 4294967295L;
         var23[5] = var24;
         var24 = var23[5] ^ ((long)var45[var47] << 32 ^ var23[5]) & -4294967296L;
         var23[5] = var24;
         int var46 = (int)(var23[12] >>> 32) << 16 | (int)(var23[5] >>> 32);
         var24 = 7324649844982435879L;
         var23[4] = var24;
         var24 = var23[4] ^ ((long)var46 << 32 ^ var23[4]) & -4294967296L;
         var23[4] = var24;
         var22[10] = new char[(int)(var23[4] >>> 32)];
         var24 = var23[12] ^ (0L ^ var23[12]) & 4294967295L;
         var23[12] = var24;

         while ((int)var23[12] < (int)(var23[4] >>> 32)) {
            ((char[])var22[10])[(int)var23[12]] = ((char[])var22[8])[(int)var23[5] + (int)var23[12]];
            var24 = var23[12] ^ (var23[12] ^ var23[12] + 1L) & 4294967295L;
            var23[12] = var24;
         }

         var47 = (int)var23[13];
         var24 = var23[13] ^ (var23[13] ^ var23[13] + 1L) & 4294967295L;
         var23[13] = var24;
         oO00O0OO0ooO[var47] = new String((char[])var22[10]);
         var24 = var23[5] ^ ((long)((int)var23[5] + (int)(var23[4] >>> 32)) ^ var23[5]) & 4294967295L;
         var23[5] = var24;
      }
   }

   public void g(Event_fi var1) {
      Object[] var6 = new Object[4];
      var6[1] = var1.ds();
      if ((Packet)var6[1] instanceof net.minecraft.network.play.server.i) {
         if (this.Hq % 2 == 1) {
            this.Hq++;
         }

         aHu.bka.dDF = 1.0F;
      }

      if ((Packet)var6[1] instanceof t) {
         var6[2] = (t)((Packet)var6[1]);
         this.Eq = false;
         if (((t)var6[2]).getEntityID() == aHu.bki.getEntityId()) {
            this.gD = true;
         }
      }
   }

   private static void _OOOoo00o0/* $VF was: 0OOOoo00o0*/() {
      oOo00Oo0OOo0 = new int[400];
      oOo00Oo0OOo0[395] = 9520;
      oOo00Oo0OOo0[90] = 23;
      oOo00Oo0OOo0[231] = 77;
      oOo00Oo0OOo0[139] = -1047552999;
      oOo00Oo0OOo0[351] = 59569;
      oOo00Oo0OOo0[85] = -1;
      oOo00Oo0OOo0[293] = 99;
      oOo00Oo0OOo0[232] = 1;
      oOo00Oo0OOo0[277] = -71;
      oOo00Oo0OOo0[131] = 17;
      oOo00Oo0OOo0[335] = 10762;
      oOo00Oo0OOo0[126] = -1030792151;
      oOo00Oo0OOo0[246] = 21;
      oOo00Oo0OOo0[81] = 7;
      oOo00Oo0OOo0[114] = -128;
      oOo00Oo0OOo0[318] = -43342;
      oOo00Oo0OOo0[109] = -6;
      oOo00Oo0OOo0[319] = 43329;
      oOo00Oo0OOo0[137] = 56;
      oOo00Oo0OOo0[46] = 47;
      oOo00Oo0OOo0[344] = 51488;
      oOo00Oo0OOo0[312] = 1;
      oOo00Oo0OOo0[378] = -68608;
      oOo00Oo0OOo0[206] = 96516119;
      oOo00Oo0OOo0[117] = -13;
      oOo00Oo0OOo0[247] = 97;
      oOo00Oo0OOo0[64] = 7;
      oOo00Oo0OOo0[252] = 192311976;
      oOo00Oo0OOo0[358] = 36296;
      oOo00Oo0OOo0[27] = 1;
      oOo00Oo0OOo0[170] = -1332920885;
      oOo00Oo0OOo0[86] = 31;
      oOo00Oo0OOo0[175] = 13;
      oOo00Oo0OOo0[263] = -21;
      oOo00Oo0OOo0[35] = -5;
      oOo00Oo0OOo0[42] = 19;
      oOo00Oo0OOo0[75] = -87;
      oOo00Oo0OOo0[143] = 1;
      oOo00Oo0OOo0[317] = 43329;
      oOo00Oo0OOo0[12] = 5;
      oOo00Oo0OOo0[306] = 254604313;
      oOo00Oo0OOo0[369] = 34724;
      oOo00Oo0OOo0[288] = -37;
      oOo00Oo0OOo0[251] = 25;
      oOo00Oo0OOo0[63] = 25;
      oOo00Oo0OOo0[18] = 95;
      oOo00Oo0OOo0[98] = 17;
      oOo00Oo0OOo0[364] = 46862;
      oOo00Oo0OOo0[26] = 31;
      oOo00Oo0OOo0[276] = 69;
      oOo00Oo0OOo0[158] = 27;
      oOo00Oo0OOo0[258] = -61;
      oOo00Oo0OOo0[28] = -524383;
      oOo00Oo0OOo0[264] = -27;
      oOo00Oo0OOo0[192] = 0;
      oOo00Oo0OOo0[193] = 1786999996;
      oOo00Oo0OOo0[233] = 31;
      oOo00Oo0OOo0[254] = 1;
      oOo00Oo0OOo0[21] = 1;
      oOo00Oo0OOo0[106] = 25;
      oOo00Oo0OOo0[66] = -1540096;
      oOo00Oo0OOo0[229] = 3;
      oOo00Oo0OOo0[239] = 21;
      oOo00Oo0OOo0[155] = -99;
      oOo00Oo0OOo0[59] = -954437177;
      oOo00Oo0OOo0[370] = -34742;
      oOo00Oo0OOo0[377] = 68521;
      oOo00Oo0OOo0[256] = -67;
      oOo00Oo0OOo0[198] = 125;
      oOo00Oo0OOo0[316] = 43343;
      oOo00Oo0OOo0[285] = 5;
      oOo00Oo0OOo0[211] = -1601513229;
      oOo00Oo0OOo0[125] = -1;
      oOo00Oo0OOo0[68] = 15;
      oOo00Oo0OOo0[5] = 23;
      oOo00Oo0OOo0[321] = 19136;
      oOo00Oo0OOo0[30] = -37;
      oOo00Oo0OOo0[314] = 17183;
      oOo00Oo0OOo0[7] = -1;
      oOo00Oo0OOo0[196] = 3;
      oOo00Oo0OOo0[105] = 7;
      oOo00Oo0OOo0[308] = 5;
      oOo00Oo0OOo0[34] = 6;
      oOo00Oo0OOo0[208] = 1;
      oOo00Oo0OOo0[15] = 9;
      oOo00Oo0OOo0[375] = 28307;
      oOo00Oo0OOo0[355] = 25832;
      oOo00Oo0OOo0[180] = 0;
      oOo00Oo0OOo0[160] = -49;
      oOo00Oo0OOo0[52] = -1;
      oOo00Oo0OOo0[260] = 109;
      oOo00Oo0OOo0[67] = -1736263375;
      oOo00Oo0OOo0[284] = 27;
      oOo00Oo0OOo0[62] = -1;
      oOo00Oo0OOo0[237] = 380565815;
      oOo00Oo0OOo0[119] = -31;
      oOo00Oo0OOo0[167] = 15;
      oOo00Oo0OOo0[391] = 3956;
      oOo00Oo0OOo0[76] = 55;
      oOo00Oo0OOo0[201] = 19;
      oOo00Oo0OOo0[313] = 0;
      oOo00Oo0OOo0[54] = 7;
      oOo00Oo0OOo0[329] = 8633;
      oOo00Oo0OOo0[93] = 13;
      oOo00Oo0OOo0[100] = -1;
      oOo00Oo0OOo0[243] = 107;
      oOo00Oo0OOo0[300] = -252645135;
      oOo00Oo0OOo0[20] = 27;
      oOo00Oo0OOo0[61] = -1006632960;
      oOo00Oo0OOo0[195] = 15;
      oOo00Oo0OOo0[144] = 31;
      oOo00Oo0OOo0[39] = -113;
      oOo00Oo0OOo0[267] = 13;
      oOo00Oo0OOo0[83] = -2;
      oOo00Oo0OOo0[77] = 67;
      oOo00Oo0OOo0[324] = 34275;
      oOo00Oo0OOo0[333] = 10762;
      oOo00Oo0OOo0[187] = 37342;
      oOo00Oo0OOo0[185] = 10;
      oOo00Oo0OOo0[184] = -1;
      oOo00Oo0OOo0[95] = 7;
      oOo00Oo0OOo0[240] = -1;
      oOo00Oo0OOo0[174] = 50529027;
      oOo00Oo0OOo0[334] = 10839;
      oOo00Oo0OOo0[337] = 66581;
      oOo00Oo0OOo0[332] = 10752;
      oOo00Oo0OOo0[270] = 7;
      oOo00Oo0OOo0[118] = -13;
      oOo00Oo0OOo0[372] = 28316;
      oOo00Oo0OOo0[380] = 0;
      oOo00Oo0OOo0[379] = 68521;
      oOo00Oo0OOo0[10] = -1;
      oOo00Oo0OOo0[331] = 8633;
      oOo00Oo0OOo0[390] = 49847;
      oOo00Oo0OOo0[3] = -8388492;
      oOo00Oo0OOo0[292] = -1048477;
      oOo00Oo0OOo0[73] = 31;
      oOo00Oo0OOo0[38] = 619094385;
      oOo00Oo0OOo0[373] = 28307;
      oOo00Oo0OOo0[121] = -954437177;
      oOo00Oo0OOo0[176] = 5;
      oOo00Oo0OOo0[310] = -33;
      oOo00Oo0OOo0[265] = -120891;
      oOo00Oo0OOo0[88] = -39936;
      oOo00Oo0OOo0[249] = -71;
      oOo00Oo0OOo0[357] = 36310;
      oOo00Oo0OOo0[345] = 51499;
      oOo00Oo0OOo0[112] = 47;
      oOo00Oo0OOo0[230] = -75;
      oOo00Oo0OOo0[350] = 59591;
      oOo00Oo0OOo0[128] = -1059797125;
      oOo00Oo0OOo0[381] = 31046;
      oOo00Oo0OOo0[162] = 1;
      oOo00Oo0OOo0[295] = 15;
      oOo00Oo0OOo0[31] = 77;
      oOo00Oo0OOo0[56] = 23;
      oOo00Oo0OOo0[367] = 46862;
      oOo00Oo0OOo0[392] = 3944;
      oOo00Oo0OOo0[49] = -2475;
      oOo00Oo0OOo0[297] = -1;
      oOo00Oo0OOo0[339] = 66581;
      oOo00Oo0OOo0[241] = -79;
      oOo00Oo0OOo0[0] = -23196749;
      oOo00Oo0OOo0[74] = -32;
      oOo00Oo0OOo0[283] = -1882725345;
      oOo00Oo0OOo0[107] = -69;
      oOo00Oo0OOo0[261] = 204522358;
      oOo00Oo0OOo0[177] = 27;
      oOo00Oo0OOo0[53] = -33554408;
      oOo00Oo0OOo0[275] = 31;
      oOo00Oo0OOo0[142] = 63;
      oOo00Oo0OOo0[191] = 14;
      oOo00Oo0OOo0[397] = -9574;
      oOo00Oo0OOo0[210] = -141541;
      oOo00Oo0OOo0[326] = -34294;
      oOo00Oo0OOo0[80] = 25;
      oOo00Oo0OOo0[78] = 67;
      oOo00Oo0OOo0[274] = 1;
      oOo00Oo0OOo0[394] = 3944;
      oOo00Oo0OOo0[217] = -1;
      oOo00Oo0OOo0[82] = -1;
      oOo00Oo0OOo0[8] = -1;
      oOo00Oo0OOo0[151] = 125;
      oOo00Oo0OOo0[127] = Integer.MIN_VALUE;
      oOo00Oo0OOo0[165] = 25;
      oOo00Oo0OOo0[152] = -193;
      oOo00Oo0OOo0[304] = -858993459;
      oOo00Oo0OOo0[6] = 9;
      oOo00Oo0OOo0[362] = 49761;
      oOo00Oo0OOo0[343] = 17233;
      oOo00Oo0OOo0[110] = -1;
      oOo00Oo0OOo0[325] = 34286;
      oOo00Oo0OOo0[287] = -3604517;
      oOo00Oo0OOo0[278] = 166;
      oOo00Oo0OOo0[305] = -125;
      oOo00Oo0OOo0[43] = 13;
      oOo00Oo0OOo0[294] = 17;
      oOo00Oo0OOo0[347] = 51499;
      oOo00Oo0OOo0[115] = 7;
      oOo00Oo0OOo0[245] = 11;
      oOo00Oo0OOo0[386] = 15863;
      oOo00Oo0OOo0[220] = 3;
      oOo00Oo0OOo0[147] = -119;
      oOo00Oo0OOo0[4] = -117;
      oOo00Oo0OOo0[205] = 580400832;
      oOo00Oo0OOo0[148] = -515396790;
      oOo00Oo0OOo0[133] = 3;
      oOo00Oo0OOo0[138] = 15;
      oOo00Oo0OOo0[268] = 19;
      oOo00Oo0OOo0[262] = 103;
      oOo00Oo0OOo0[382] = 31078;
      oOo00Oo0OOo0[199] = 87040;
      oOo00Oo0OOo0[354] = 25769;
      oOo00Oo0OOo0[96] = 25;
      oOo00Oo0OOo0[159] = -1057222719;
      oOo00Oo0OOo0[19] = 5;
      oOo00Oo0OOo0[145] = -469198109;
      oOo00Oo0OOo0[92] = 19;
      oOo00Oo0OOo0[91] = 9;
      oOo00Oo0OOo0[366] = 46857;
      oOo00Oo0OOo0[22] = 31;
      oOo00Oo0OOo0[307] = 27;
      oOo00Oo0OOo0[393] = 3846;
      oOo00Oo0OOo0[79] = -67108865;
      oOo00Oo0OOo0[222] = 75;
      oOo00Oo0OOo0[327] = 34286;
      oOo00Oo0OOo0[323] = 19136;
      oOo00Oo0OOo0[280] = 87;
      oOo00Oo0OOo0[273] = -59;
      oOo00Oo0OOo0[336] = 66579;
      oOo00Oo0OOo0[348] = 59581;
      oOo00Oo0OOo0[24] = -19;
      oOo00Oo0OOo0[129] = 21;
      oOo00Oo0OOo0[186] = 6;
      oOo00Oo0OOo0[221] = 1963413621;
      oOo00Oo0OOo0[376] = 68525;
      oOo00Oo0OOo0[328] = 8635;
      oOo00Oo0OOo0[48] = -1926714301;
      oOo00Oo0OOo0[388] = 49847;
      oOo00Oo0OOo0[301] = 119;
      oOo00Oo0OOo0[330] = 8702;
      oOo00Oo0OOo0[45] = 46;
      oOo00Oo0OOo0[44] = 19;
      oOo00Oo0OOo0[178] = -105;
      oOo00Oo0OOo0[250] = 7;
      oOo00Oo0OOo0[385] = -15771;
      oOo00Oo0OOo0[387] = 49851;
      oOo00Oo0OOo0[302] = 1374389565;
      oOo00Oo0OOo0[399] = 17778;
      oOo00Oo0OOo0[168] = 17;
      oOo00Oo0OOo0[172] = -71;
      oOo00Oo0OOo0[340] = 17236;
      oOo00Oo0OOo0[124] = -1;
      oOo00Oo0OOo0[352] = 25839;
      oOo00Oo0OOo0[363] = 49723;
      oOo00Oo0OOo0[146] = 349184333;
      oOo00Oo0OOo0[248] = 1073741824;
      oOo00Oo0OOo0[150] = 11;
      oOo00Oo0OOo0[209] = 37;
      oOo00Oo0OOo0[269] = -1;
      oOo00Oo0OOo0[36] = 29;
      oOo00Oo0OOo0[111] = -1;
      oOo00Oo0OOo0[16] = 23;
      oOo00Oo0OOo0[279] = -119;
      oOo00Oo0OOo0[194] = 17;
      oOo00Oo0OOo0[173] = -1022611707;
      oOo00Oo0OOo0[2] = -83;
      oOo00Oo0OOo0[281] = -1;
      oOo00Oo0OOo0[291] = 111;
      oOo00Oo0OOo0[204] = -85;
      oOo00Oo0OOo0[181] = 0;
      oOo00Oo0OOo0[365] = 46862;
      oOo00Oo0OOo0[141] = -15;
      oOo00Oo0OOo0[374] = 28342;
      oOo00Oo0OOo0[266] = -1601513229;
      oOo00Oo0OOo0[29] = -119;
      oOo00Oo0OOo0[132] = 15;
      oOo00Oo0OOo0[70] = 0;
      oOo00Oo0OOo0[360] = 49714;
      oOo00Oo0OOo0[349] = 59569;
      oOo00Oo0OOo0[238] = 11;
      oOo00Oo0OOo0[113] = -45;
      oOo00Oo0OOo0[94] = 0;
      oOo00Oo0OOo0[356] = 36318;
      oOo00Oo0OOo0[202] = 23;
      oOo00Oo0OOo0[97] = 15;
      oOo00Oo0OOo0[389] = -49873;
      oOo00Oo0OOo0[290] = 17;
      oOo00Oo0OOo0[163] = 27183360;
      oOo00Oo0OOo0[164] = 7;
      oOo00Oo0OOo0[33] = 19;
      oOo00Oo0OOo0[219] = 29;
      oOo00Oo0OOo0[101] = 115;
      oOo00Oo0OOo0[203] = 9;
      oOo00Oo0OOo0[207] = 31;
      oOo00Oo0OOo0[108] = -1;
      oOo00Oo0OOo0[65] = 99;
      oOo00Oo0OOo0[298] = 1590;
      oOo00Oo0OOo0[179] = 0;
      oOo00Oo0OOo0[149] = -1057222719;
      oOo00Oo0OOo0[214] = -513;
      oOo00Oo0OOo0[282] = 89;
      oOo00Oo0OOo0[134] = 29;
      oOo00Oo0OOo0[236] = -1527099483;
      oOo00Oo0OOo0[215] = 9;
      oOo00Oo0OOo0[228] = 29;
      oOo00Oo0OOo0[361] = 49723;
      oOo00Oo0OOo0[47] = -1;
      oOo00Oo0OOo0[99] = 52;
      oOo00Oo0OOo0[51] = 27;
      oOo00Oo0OOo0[398] = 9535;
      oOo00Oo0OOo0[286] = 73;
      oOo00Oo0OOo0[244] = -109;
      oOo00Oo0OOo0[255] = 31;
      oOo00Oo0OOo0[242] = -264194;
      oOo00Oo0OOo0[182] = 0;
      oOo00Oo0OOo0[166] = 79;
      oOo00Oo0OOo0[123] = 1594008481;
      oOo00Oo0OOo0[257] = 184729716;
      oOo00Oo0OOo0[296] = 2;
      oOo00Oo0OOo0[200] = 13;
      oOo00Oo0OOo0[156] = -1879048091;
      oOo00Oo0OOo0[130] = 11;
      oOo00Oo0OOo0[396] = 9535;
      oOo00Oo0OOo0[371] = 34724;
      oOo00Oo0OOo0[11] = 27;
      oOo00Oo0OOo0[353] = 25832;
      oOo00Oo0OOo0[37] = -29;
      oOo00Oo0OOo0[116] = 25;
      oOo00Oo0OOo0[102] = -61;
      oOo00Oo0OOo0[212] = 65;
      oOo00Oo0OOo0[183] = -1;
      oOo00Oo0OOo0[40] = -113;
      oOo00Oo0OOo0[58] = -927;
      oOo00Oo0OOo0[171] = 61;
      oOo00Oo0OOo0[259] = 93;
      oOo00Oo0OOo0[322] = 19154;
      oOo00Oo0OOo0[213] = -1059797125;
      oOo00Oo0OOo0[311] = 115;
      oOo00Oo0OOo0[122] = -83;
      oOo00Oo0OOo0[341] = 17233;
      oOo00Oo0OOo0[225] = -1775253149;
      oOo00Oo0OOo0[161] = 4;
      oOo00Oo0OOo0[342] = 17232;
      oOo00Oo0OOo0[383] = 15868;
      oOo00Oo0OOo0[223] = 27;
      oOo00Oo0OOo0[13] = -704643072;
      oOo00Oo0OOo0[234] = -1425;
      oOo00Oo0OOo0[309] = -119;
      oOo00Oo0OOo0[189] = 29747;
      oOo00Oo0OOo0[338] = -66639;
      oOo00Oo0OOo0[9] = -1;
      oOo00Oo0OOo0[50] = -1084587701;
      oOo00Oo0OOo0[190] = 2;
      oOo00Oo0OOo0[384] = 15863;
      oOo00Oo0OOo0[153] = 31;
      oOo00Oo0OOo0[72] = 1;
      oOo00Oo0OOo0[17] = 352103745;
      oOo00Oo0OOo0[120] = 747;
      oOo00Oo0OOo0[346] = 51548;
      oOo00Oo0OOo0[188] = -1;
      oOo00Oo0OOo0[218] = 8960;
      oOo00Oo0OOo0[14] = 67;
      oOo00Oo0OOo0[289] = 15;
      oOo00Oo0OOo0[197] = 29;
      oOo00Oo0OOo0[1] = -29;
      oOo00Oo0OOo0[25] = 19;
      oOo00Oo0OOo0[140] = 858993455;
      oOo00Oo0OOo0[315] = 17167;
      oOo00Oo0OOo0[303] = -35;
      oOo00Oo0OOo0[57] = 9;
      oOo00Oo0OOo0[253] = 7;
      oOo00Oo0OOo0[41] = 13;
      oOo00Oo0OOo0[104] = -63;
      oOo00Oo0OOo0[32] = 13;
      oOo00Oo0OOo0[136] = 1084587701;
      oOo00Oo0OOo0[84] = -1;
      oOo00Oo0OOo0[272] = 364;
      oOo00Oo0OOo0[55] = 25;
      oOo00Oo0OOo0[103] = 8639;
      oOo00Oo0OOo0[359] = 36310;
      oOo00Oo0OOo0[271] = 25;
      oOo00Oo0OOo0[224] = 5;
      oOo00Oo0OOo0[227] = -654471207;
      oOo00Oo0OOo0[89] = 1762037865;
      oOo00Oo0OOo0[71] = 266059921;
      oOo00Oo0OOo0[320] = 19139;
      oOo00Oo0OOo0[299] = 111;
      oOo00Oo0OOo0[23] = 77;
      oOo00Oo0OOo0[69] = 17;
      oOo00Oo0OOo0[135] = 0;
      oOo00Oo0OOo0[169] = 290;
      oOo00Oo0OOo0[235] = 49;
      oOo00Oo0OOo0[154] = 1;
      oOo00Oo0OOo0[226] = 420;
      oOo00Oo0OOo0[157] = 5;
      oOo00Oo0OOo0[368] = 34725;
      oOo00Oo0OOo0[60] = 103;
      oOo00Oo0OOo0[87] = 1;
      oOo00Oo0OOo0[216] = 23;
   }

   public void e(ej var1) {
      this.gD = false;
   }

   public void h(Event_ea var1) {
      if (this.gD) {
         var1.setJump(true);
      }
   }

   public static void h(Event_fe var0) {
      aHu.bka.dDF = 1.0F;
   }

   public Speed_Grim2Mode(String var1, SpeedModule var2) {
      super(var1, var2);
      String var10003 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10003 = o0Oo000O0oO = "High Ping Mode (May" + " be slower)";
      }

      BooleanValue var10001 = new BooleanValue(var10003, this, false);
      this.RO = var10001;
      this.RP = new NumberValue("Speed", this, 1, 0, 1, 0.001);
      this.RQ = Speed_Grim2Mode::h;
      this.RR = this::b;
      this.RS = this::d;
      this.RT = this::e;
      this.RU = this::f;
      this.RV = this::h;
      this.RW = this::g;
      this.RX = Speed_Grim2Mode::h;
   }

   public void f(Event_eh var1) {
      if (this.Hq % 2 == 0) {
         if (!this.RO.xq()) {
            ahu.m(new net.minecraft.network.play.client.e(true));
            ahu.m(new net.minecraft.network.play.client.e(false));
         } else {
            ahu.m(new net.minecraft.network.play.client.e(false));
            ahu.m(new net.minecraft.network.play.client.e(false));
         }

         this.Eq = true;
      }

      if (this.Eq) {
      }
   }

   @Override
   public void onDisable() {
      aHu.bka.dDF = 1.0F;
   }

   public static void h(Event_ee var0) {
      if (!aHu.bki.cyn) {
         var0.cF();
      }
   }

   public void d(Event_ei var1) {
      this.Eq = this.Eq;
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var29 = new Object[27];
      long[] var30 = new long[27];
      Object[] var10000 = _obf_44;
      if (_obf_44 == null) {
         var10000 = _obf_44 = new Object[1];
         var29[5] = new byte[16];
         ((byte[])var29[5])[14] = -13;
         ((byte[])var29[5])[3] = 18;
         ((byte[])var29[5])[13] = -28;
         ((byte[])var29[5])[2] = 71;
         ((byte[])var29[5])[10] = 93;
         ((byte[])var29[5])[6] = -92;
         ((byte[])var29[5])[5] = 1;
         ((byte[])var29[5])[11] = 119;
         ((byte[])var29[5])[12] = 118;
         ((byte[])var29[5])[7] = 65;
         ((byte[])var29[5])[8] = 30;
         ((byte[])var29[5])[9] = 90;
         ((byte[])var29[5])[0] = 7;
         ((byte[])var29[5])[1] = -18;
         ((byte[])var29[5])[15] = 37;
         ((byte[])var29[5])[4] = -87;
         var10000[0] = (byte[])var29[5];
      }

      var29[23] = (byte[])var10000[0];
      if (O0OoOO0OOOOO == null) {
         var29[8] = new byte[32];
         ((byte[])var29[8])[11] = -110;
         ((byte[])var29[8])[12] = -104;
         ((byte[])var29[8])[28] = 110;
         ((byte[])var29[8])[15] = -91;
         ((byte[])var29[8])[24] = -89;
         ((byte[])var29[8])[8] = 125;
         ((byte[])var29[8])[7] = -72;
         ((byte[])var29[8])[30] = -20;
         ((byte[])var29[8])[5] = -76;
         ((byte[])var29[8])[16] = -54;
         ((byte[])var29[8])[18] = 43;
         ((byte[])var29[8])[20] = -93;
         ((byte[])var29[8])[23] = 31;
         ((byte[])var29[8])[27] = -100;
         ((byte[])var29[8])[29] = -110;
         ((byte[])var29[8])[6] = 62;
         ((byte[])var29[8])[10] = -77;
         ((byte[])var29[8])[4] = 67;
         ((byte[])var29[8])[22] = 114;
         ((byte[])var29[8])[1] = 12;
         ((byte[])var29[8])[21] = 86;
         ((byte[])var29[8])[9] = 10;
         ((byte[])var29[8])[0] = 85;
         ((byte[])var29[8])[19] = 100;
         ((byte[])var29[8])[26] = 127;
         ((byte[])var29[8])[3] = -4;
         ((byte[])var29[8])[25] = -73;
         ((byte[])var29[8])[17] = -15;
         ((byte[])var29[8])[31] = 9;
         ((byte[])var29[8])[14] = -96;
         ((byte[])var29[8])[2] = 114;
         ((byte[])var29[8])[13] = -128;
         var29[25] = new byte[((byte[])var29[23]).length + ((byte[])var29[8]).length];
         System.arraycopy((byte[])var29[23], 0, (byte[])var29[25], 0, ((byte[])var29[23]).length);
         System.arraycopy((byte[])var29[8], 0, (byte[])var29[25], ((byte[])var29[23]).length, ((byte[])var29[8]).length);
         String var38 = o0o000o0O0o0[1];
         if (o0o000o0O0o0[1] == null) {
            var29[18] = "莐ϊ쌋荐\u008eÂ쀐䁵膿臻脈䅺䚈웾영虅䞜䟑".toCharArray();
            long var31 = 0L;
            var30[26] = var31;

            while ((int)var30[26] < ((char[])var29[18]).length) {
               ((char[])var29[18])[(int)var30[26]] = (char)(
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
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         (char)(-((char[])var29[18])[(int)var30[26]])
                                                                                                            ^ (int)var30[26]
                                                                                                      )
                                                                                                      ^ (int)var30[26]
                                                                                                )
                                                                                                ^ 2732
                                                                                          )
                                                                                          - '헀'
                                                                                    )
                                                                                 )
                                                                              )
                                                                              ^ (int)var30[26]
                                                                        )
                                                                        << '\n'
                                                                     | (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         (char)(-((char[])var29[18])[(int)var30[26]])
                                                                                                            ^ (int)var30[26]
                                                                                                      )
                                                                                                      ^ (int)var30[26]
                                                                                                )
                                                                                                ^ 2732
                                                                                          )
                                                                                          - '헀'
                                                                                    )
                                                                                 )
                                                                              )
                                                                              ^ (int)var30[26]
                                                                        )
                                                                        >>> 6
                                                               )
                                                               - (int)var30[26]
                                                         )
                                                         - '쵵'
                                                   )
                                                   + '\uebf9'
                                             )
                                             << '\b'
                                          | (char)(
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
                                                                                                         (char)(-((char[])var29[18])[(int)var30[26]])
                                                                                                            ^ (int)var30[26]
                                                                                                      )
                                                                                                      ^ (int)var30[26]
                                                                                                )
                                                                                                ^ 2732
                                                                                          )
                                                                                          - '헀'
                                                                                    )
                                                                                 )
                                                                              )
                                                                              ^ (int)var30[26]
                                                                        )
                                                                        << '\n'
                                                                     | (char)(
                                                                           (char)(
                                                                                 -(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         (char)(-((char[])var29[18])[(int)var30[26]])
                                                                                                            ^ (int)var30[26]
                                                                                                      )
                                                                                                      ^ (int)var30[26]
                                                                                                )
                                                                                                ^ 2732
                                                                                          )
                                                                                          - '헀'
                                                                                    )
                                                                                 )
                                                                              )
                                                                              ^ (int)var30[26]
                                                                        )
                                                                        >>> 6
                                                               )
                                                               - (int)var30[26]
                                                         )
                                                         - '쵵'
                                                   )
                                                   + '\uebf9'
                                             )
                                             >>> '\b'
                                    )
                                    - (int)var30[26]
                              )
                              + (int)var30[26]
                        )
                     )
                  )
               );
               var31 = (long)((int)var30[26] + 1);
               var30[26] = var31;
            }

            var38 = o0o000o0O0o0[1] = new String((char[])var29[18]);
         }

         var29[3] = SecretKeyFactory.getInstance(var38);
         var29[2] = new byte[16];
         ((byte[])var29[2])[6] = 15;
         ((byte[])var29[2])[10] = 10;
         ((byte[])var29[2])[4] = 111;
         ((byte[])var29[2])[11] = 7;
         ((byte[])var29[2])[12] = -53;
         ((byte[])var29[2])[0] = 33;
         ((byte[])var29[2])[7] = 103;
         ((byte[])var29[2])[9] = 89;
         ((byte[])var29[2])[1] = 108;
         ((byte[])var29[2])[14] = -82;
         ((byte[])var29[2])[15] = -76;
         ((byte[])var29[2])[3] = 69;
         ((byte[])var29[2])[8] = 65;
         ((byte[])var29[2])[2] = -104;
         ((byte[])var29[2])[5] = -80;
         ((byte[])var29[2])[13] = -95;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var29[25], StandardCharsets.UTF_8).toCharArray(), (byte[])var29[2], 25, 256);
         var29[9] = ((SecretKeyFactory)var29[3]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var29[9];
         String var10003 = o0o000o0O0o0[2];
         if (o0o000o0O0o0[2] == null) {
            var29[18] = "\u2e60噜ɘ".toCharArray();
            long var34 = 0L;
            var30[26] = var34;

            while ((int)var30[26] < ((char[])var29[18]).length) {
               ((char[])var29[18])[(int)var30[26]] = (char)(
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
                                                                                                               ((char[])var29[18])[(int)var30[26]]
                                                                                                                  + (int)var30[26]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      - (int)var30[26]
                                                                                                )
                                                                                                ^ '\uea66'
                                                                                          )
                                                                                          + (int)var30[26]
                                                                                    )
                                                                                    + '늂'
                                                                              )
                                                                              - (int)var30[26]
                                                                        )
                                                                        - '\uecff'
                                                                  )
                                                                  + (int)var30[26]
                                                            )
                                                            + 29309
                                                      )
                                                      + (int)var30[26]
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
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               ((char[])var29[18])[(int)var30[26]]
                                                                                                                  + (int)var30[26]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      - (int)var30[26]
                                                                                                )
                                                                                                ^ '\uea66'
                                                                                          )
                                                                                          + (int)var30[26]
                                                                                    )
                                                                                    + '늂'
                                                                              )
                                                                              - (int)var30[26]
                                                                        )
                                                                        - '\uecff'
                                                                  )
                                                                  + (int)var30[26]
                                                            )
                                                            + 29309
                                                      )
                                                      + (int)var30[26]
                                                )
                                                << 11
                                       )
                                       << '\f'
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
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               ((char[])var29[18])[(int)var30[26]]
                                                                                                                  + (int)var30[26]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      - (int)var30[26]
                                                                                                )
                                                                                                ^ '\uea66'
                                                                                          )
                                                                                          + (int)var30[26]
                                                                                    )
                                                                                    + '늂'
                                                                              )
                                                                              - (int)var30[26]
                                                                        )
                                                                        - '\uecff'
                                                                  )
                                                                  + (int)var30[26]
                                                            )
                                                            + 29309
                                                      )
                                                      + (int)var30[26]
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
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               ((char[])var29[18])[(int)var30[26]]
                                                                                                                  + (int)var30[26]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      - (int)var30[26]
                                                                                                )
                                                                                                ^ '\uea66'
                                                                                          )
                                                                                          + (int)var30[26]
                                                                                    )
                                                                                    + '늂'
                                                                              )
                                                                              - (int)var30[26]
                                                                        )
                                                                        - '\uecff'
                                                                  )
                                                                  + (int)var30[26]
                                                            )
                                                            + 29309
                                                      )
                                                      + (int)var30[26]
                                                )
                                                << 11
                                       )
                                       >>> 4
                              )
                              - '\uf406'
                        )
                        ^ '\uef72'
                  )
               );
               var34 = (long)((int)var30[26] + 1);
               var30[26] = var34;
            }

            var10003 = o0o000o0O0o0[2] = new String((char[])var29[18]);
         }

         SecretKeySpec var39 = new SecretKeySpec(var10002, var10003);
         O0OoOO0OOOOO = var39;
      }

      var29[24] = Base64.getDecoder().decode(var1);
      var29[17] = Arrays.copyOfRange((byte[])var29[24], 0, 16);
      var29[14] = Arrays.copyOfRange((byte[])var29[24], 16, ((byte[])var29[24]).length);
      String var40 = o0o000o0O0o0[3];
      if (o0o000o0O0o0[3] == null) {
         var29[18] = "똳\ua632\uee31縰긯ꨮ긭縬\uf22b踪긩\uee28昧\uf226㘨∧∦ᘥ稤ḣ".toCharArray();
         long var36 = 0L;
         var30[26] = var36;

         while ((int)var30[26] < ((char[])var29[18]).length) {
            ((char[])var29[18])[(int)var30[26]] = (char)(
               (char)(
                  (char)(
                        (char)(
                              (char)(
                                    (char)(
                                             (char)(
                                                   ~(
                                                      (char)(
                                                         ~(
                                                            (char)(
                                                               (char)(
                                                                     (char)((char)((char)(-((char[])var29[18])[(int)var30[26]]) - (int)var30[26]) ^ 17337)
                                                                           >>> '\t'
                                                                        | (char)((char)((char)(-((char[])var29[18])[(int)var30[26]]) - (int)var30[26]) ^ 17337)
                                                                           << 7
                                                                  )
                                                                  + (int)var30[26]
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                - (int)var30[26]
                                          )
                                          >>> 1
                                       | (char)(
                                             (char)(
                                                   ~(
                                                      (char)(
                                                         ~(
                                                            (char)(
                                                               (char)(
                                                                     (char)((char)((char)(-((char[])var29[18])[(int)var30[26]]) - (int)var30[26]) ^ 17337)
                                                                           >>> '\t'
                                                                        | (char)((char)((char)(-((char[])var29[18])[(int)var30[26]]) - (int)var30[26]) ^ 17337)
                                                                           << 7
                                                                  )
                                                                  + (int)var30[26]
                                                            )
                                                         )
                                                      )
                                                   )
                                                )
                                                - (int)var30[26]
                                          )
                                          << 15
                                 )
                                 - 3044
                           )
                           - 13694
                     )
                     ^ 23521
               )
            );
            var36 = (long)((int)var30[26] + 1);
            var30[26] = var36;
         }

         var40 = o0o000o0O0o0[3] = new String((char[])var29[18]);
      }

      var29[6] = Cipher.getInstance(var40);
      ((Cipher)var29[6]).init(2, (SecretKey)O0OoOO0OOOOO, new IvParameterSpec((byte[])var29[17]));
      var29[7] = ((Cipher)var29[6]).doFinal((byte[])var29[14]);
      return ooo00oo0Ooo0[var0] = new String((byte[])var29[7], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
