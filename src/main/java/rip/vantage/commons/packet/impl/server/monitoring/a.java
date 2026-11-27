package rip.vantage.commons.packet.impl.server.monitoring;

import org.json.JSONObject;

public class a extends rip.vantage.commons.packet.api.abstracts.b {
   public a(JSONObject var1) {
      int var3 = -651579394;
      super((byte)((O0OoOO0OOOOO[2] ^ O0OoOO0OOOOO[3]) - O0OoOO0OOOOO[4]));
      this.eTW = var1.getString(
         (String)o0Oo000O0oO[(O0OoOO0OOOOO[5] * O0OoOO0OOOOO[6] << O0OoOO0OOOOO[7] | O0OoOO0OOOOO[5] * O0OoOO0OOOOO[6] >>> O0OoOO0OOOOO[8]) ^ O0OoOO0OOOOO[9]]
      );
      this.eTX = var1.optInt(
         (String)o0Oo000O0oO[(O0OoOO0OOOOO[10] + O0OoOO0OOOOO[11]) * O0OoOO0OOOOO[12] >>> O0OoOO0OOOOO[13]
            | (O0OoOO0OOOOO[10] + O0OoOO0OOOOO[11]) * O0OoOO0OOOOO[12] << O0OoOO0OOOOO[14]],
         -(O0OoOO0OOOOO[15] * O0OoOO0OOOOO[16] - O0OoOO0OOOOO[17])
      );
   }

   public a(String var1, int var2) {
      int var4 = 581477929;
      super((byte)(-(O0OoOO0OOOOO[0] ^ O0OoOO0OOOOO[1])));
      this.eTW = var1;
      this.eTX = var2;
   }

   static {
      int var28 = 1707197675;
      var28 = 1879707346;
      Object[] var23 = new Object[23];
      long[] var24 = new long[23];
      0OOOoo00o0();
      int var19 = 227750819;
      int var10000 = (O0OoOO0OOOOO[39] ^ O0OoOO0OOOOO[40]) * O0OoOO0OOOOO[41];
      long var25 = -2645885847635676357L;
      var24[15] = var25;
      var25 = var24[15]
         ^ ((long)var10000 << (O0OoOO0OOOOO[42] + O0OoOO0OOOOO[43] ^ O0OoOO0OOOOO[44] ^ O0OoOO0OOOOO[45]) ^ var24[15])
            & -1L << (O0OoOO0OOOOO[46] + O0OoOO0OOOOO[47]) * O0OoOO0OOOOO[48] * O0OoOO0OOOOO[49];
      var24[15] = var25;
      String var47 = oO00O0OO0ooO[O0OoOO0OOOOO[50]];
      if (oO00O0OO0ooO[O0OoOO0OOOOO[50]] == null) {
         var10000 = O0OoOO0OOOOO[51];
         String var10001 = 0oOOoOo0O00O[O0OoOO0OOOOO[52]];
         if (0oOOoOo0O00O[O0OoOO0OOOOO[52]] == null) {
            var23[8] = "薒虁蜀鬟藾萝萼蝫蜪莉舘葧蜦蟅葴顓馢顡虠蕏蘞蛭蔬蕻葚葹蜈萗蔆薕蜴蝣蔂虱虰蝟蛞虭蟌蛫馚葙髨鮷駆饅蝔蘣蕂菑飰蚿蘞饍薼韫頊蓩飈蘧馦螕韤蝣".toCharArray();
            var25 = (long)O0OoOO0OOOOO[53];
            var24[20] = var25;

            while ((int)var24[20] < ((char[])var23[8]).length) {
               ((char[])var23[8])[(int)var24[20]] = (char)(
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
                                                               (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    -(
                                                                                       (char)(
                                                                                          (char)(((char[])var23[8])[(int)var24[20]] + (int)var24[20])
                                                                                             ^ O0OoOO0OOOOO[54]
                                                                                       )
                                                                                    )
                                                                                 )
                                                                                 ^ O0OoOO0OOOOO[55]
                                                                           )
                                                                           + O0OoOO0OOOOO[56]
                                                                     )
                                                                     << O0OoOO0OOOOO[57]
                                                                  | (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    -(
                                                                                       (char)(
                                                                                          (char)(((char[])var23[8])[(int)var24[20]] + (int)var24[20])
                                                                                             ^ O0OoOO0OOOOO[54]
                                                                                       )
                                                                                    )
                                                                                 )
                                                                                 ^ O0OoOO0OOOOO[55]
                                                                           )
                                                                           + O0OoOO0OOOOO[56]
                                                                     )
                                                                     >>> O0OoOO0OOOOO[58]
                                                            )
                                                            - (int)var24[20]
                                                      )
                                                   )
                                                )
                                                ^ O0OoOO0OOOOO[59]
                                          )
                                          ^ O0OoOO0OOOOO[60]
                                    )
                                 )
                              )
                              - (int)var24[20]
                        )
                        - O0OoOO0OOOOO[61]
                  )
               );
               var25 = (long)((int)var24[20] + 1);
               var24[20] = var25;
            }

            var10001 = 0oOOoOo0O00O[O0OoOO0OOOOO[62]] = new String((char[])var23[8]);
         }

         var47 = o0Oo000O0oO(var10000, var10001);
      }

      var23[19] = var47.toCharArray();
      var10000 = -((O0OoOO0OOOOO[63] >>> O0OoOO0OOOOO[64] | O0OoOO0OOOOO[63] << O0OoOO0OOOOO[65]) ^ O0OoOO0OOOOO[66]) * O0OoOO0OOOOO[67];
      var25 = -3192720004914993732L;
      var24[9] = var25;
      var25 = var24[9]
         ^ (
               (long)var10000
                     << (
                        (O0OoOO0OOOOO[68] >>> O0OoOO0OOOOO[69] | O0OoOO0OOOOO[68] << O0OoOO0OOOOO[70]) + O0OoOO0OOOOO[71] >>> O0OoOO0OOOOO[72]
                           | (O0OoOO0OOOOO[68] >>> O0OoOO0OOOOO[69] | O0OoOO0OOOOO[68] << O0OoOO0OOOOO[70]) + O0OoOO0OOOOO[71] << O0OoOO0OOOOO[73]
                     )
                  ^ var24[9]
            )
            & -1L
               << (
                  O0OoOO0OOOOO[74] * O0OoOO0OOOOO[75] + O0OoOO0OOOOO[76] << O0OoOO0OOOOO[77]
                     | O0OoOO0OOOOO[74] * O0OoOO0OOOOO[75] + O0OoOO0OOOOO[76] >>> O0OoOO0OOOOO[78]
               );
      var24[9] = var25;
      var10000 = O0OoOO0OOOOO[79] + O0OoOO0OOOOO[80] + O0OoOO0OOOOO[81] + O0OoOO0OOOOO[82] << O0OoOO0OOOOO[83]
         | O0OoOO0OOOOO[79] + O0OoOO0OOOOO[80] + O0OoOO0OOOOO[81] + O0OoOO0OOOOO[82] >>> O0OoOO0OOOOO[84];
      var25 = 8726028294877931470L;
      var24[18] = var25;
      var25 = var24[18]
         ^ ((long)var10000 << (O0OoOO0OOOOO[85] ^ O0OoOO0OOOOO[86]) * O0OoOO0OOOOO[87] ^ var24[18])
            & -1L << (O0OoOO0OOOOO[88] << O0OoOO0OOOOO[89] | O0OoOO0OOOOO[88] >>> O0OoOO0OOOOO[90]);
      var24[18] = var25;

      while (true) {
         int var20 = -2030201177;
         if ((int)(
               var24[18]
                  >>> (
                     ((O0OoOO0OOOOO[91] ^ O0OoOO0OOOOO[92]) * O0OoOO0OOOOO[93] ^ O0OoOO0OOOOO[94]) << O0OoOO0OOOOO[95]
                        | ((O0OoOO0OOOOO[91] ^ O0OoOO0OOOOO[92]) * O0OoOO0OOOOO[93] ^ O0OoOO0OOOOO[94]) >>> O0OoOO0OOOOO[96]
                  )
            )
            >= (int)(
               var24[9]
                  >>> (
                     (
                              O0OoOO0OOOOO[97] * O0OoOO0OOOOO[98] + O0OoOO0OOOOO[99] << O0OoOO0OOOOO[100]
                                 | O0OoOO0OOOOO[97] * O0OoOO0OOOOO[98] + O0OoOO0OOOOO[99] >>> O0OoOO0OOOOO[101]
                           )
                           << O0OoOO0OOOOO[102]
                        | (
                              O0OoOO0OOOOO[97] * O0OoOO0OOOOO[98] + O0OoOO0OOOOO[99] << O0OoOO0OOOOO[100]
                                 | O0OoOO0OOOOO[97] * O0OoOO0OOOOO[98] + O0OoOO0OOOOO[99] >>> O0OoOO0OOOOO[101]
                           )
                           >>> O0OoOO0OOOOO[103]
                  )
            )) {
            return;
         }

         char[] var51 = (char[])var23[19];
         int var54 = (int)(
            var24[18]
               >>> (
                  (O0OoOO0OOOOO[104] * O0OoOO0OOOOO[105] >>> O0OoOO0OOOOO[106] | O0OoOO0OOOOO[104] * O0OoOO0OOOOO[105] << O0OoOO0OOOOO[107])
                     ^ O0OoOO0OOOOO[108]
                     ^ O0OoOO0OOOOO[109]
               )
         );
         var25 = var24[18] + 4294967296L;
         var24[18] = var25;
         var25 = var24[9] ^ ((long)var51[var54] ^ var24[9]) & -1L >>> (O0OoOO0OOOOO[110] * O0OoOO0OOOOO[111] ^ O0OoOO0OOOOO[112]) + O0OoOO0OOOOO[113];
         var24[9] = var25;
         char[] var52 = (char[])var23[19];
         var54 = (int)(var24[18] >>> -(O0OoOO0OOOOO[114] ^ O0OoOO0OOOOO[115]) * O0OoOO0OOOOO[116] + O0OoOO0OOOOO[117]);
         var25 = var24[18] + 4294967296L;
         var24[18] = var25;
         char var53 = var52[var54];
         var25 = -3571804135976245669L;
         var24[1] = var25;
         var25 = var24[1]
            ^ ((long)var53 << -(O0OoOO0OOOOO[118] ^ O0OoOO0OOOOO[119] ^ O0OoOO0OOOOO[120]) ^ var24[1])
               & -1L << ((O0OoOO0OOOOO[121] ^ O0OoOO0OOOOO[122]) << O0OoOO0OOOOO[123] | (O0OoOO0OOOOO[121] ^ O0OoOO0OOOOO[122]) >>> O0OoOO0OOOOO[124]);
         var24[1] = var25;
         int var21 = 604443711;
         var25 = var24[18]
            ^ (
                  (long)(
                        (int)var24[9] << (O0OoOO0OOOOO[125] * O0OoOO0OOOOO[126] ^ O0OoOO0OOOOO[127]) * O0OoOO0OOOOO[128]
                           | (int)(
                              var24[1]
                                 >>> (-(O0OoOO0OOOOO[129] << O0OoOO0OOOOO[130] | O0OoOO0OOOOO[129] >>> O0OoOO0OOOOO[131]) + O0OoOO0OOOOO[132])
                                    * O0OoOO0OOOOO[133]
                           )
                     )
                     ^ var24[18]
               )
               & -1L
                  >>> (O0OoOO0OOOOO[134] * O0OoOO0OOOOO[135] << O0OoOO0OOOOO[136] | O0OoOO0OOOOO[134] * O0OoOO0OOOOO[135] >>> O0OoOO0OOOOO[137])
                     - O0OoOO0OOOOO[138];
         var24[18] = var25;
         var23[6] = new char[(int)var24[18]];
         var25 = var24[1] ^ (0L ^ var24[1]) & -1L >>> O0OoOO0OOOOO[139] * O0OoOO0OOOOO[140] + O0OoOO0OOOOO[141];
         var24[1] = var25;

         while ((int)var24[1] < (int)var24[18]) {
            ((char[])var23[6])[(int)var24[1]] = ((char[])var23[19])[(int)(
                  var24[18]
                     >>> (
                        ((O0OoOO0OOOOO[142] ^ O0OoOO0OOOOO[143]) << O0OoOO0OOOOO[144] | (O0OoOO0OOOOO[142] ^ O0OoOO0OOOOO[143]) >>> O0OoOO0OOOOO[145])
                              << O0OoOO0OOOOO[146]
                           | ((O0OoOO0OOOOO[142] ^ O0OoOO0OOOOO[143]) << O0OoOO0OOOOO[144] | (O0OoOO0OOOOO[142] ^ O0OoOO0OOOOO[143]) >>> O0OoOO0OOOOO[145])
                              >>> O0OoOO0OOOOO[147]
                     )
               )
               + (int)var24[1]];
            var25 = var24[1]
               ^ (
                     var24[1]
                        ^ var24[1]
                           + (long)(
                              -((O0OoOO0OOOOO[148] << O0OoOO0OOOOO[149] | O0OoOO0OOOOO[148] >>> O0OoOO0OOOOO[150]) * O0OoOO0OOOOO[151]) ^ O0OoOO0OOOOO[152]
                           )
                  )
                  & -1L
                     >>> (
                        (O0OoOO0OOOOO[153] << O0OoOO0OOOOO[154] | O0OoOO0OOOOO[153] >>> O0OoOO0OOOOO[155]) << O0OoOO0OOOOO[156]
                           | (O0OoOO0OOOOO[153] << O0OoOO0OOOOO[154] | O0OoOO0OOOOO[153] >>> O0OoOO0OOOOO[155]) >>> O0OoOO0OOOOO[157]
                     );
            var24[1] = var25;
         }

         int var22 = 1811618268;
         var54 = (int)(
            var24[15]
               >>> (
                  (O0OoOO0OOOOO[158] - O0OoOO0OOOOO[159]) * O0OoOO0OOOOO[160] >>> O0OoOO0OOOOO[161]
                     | (O0OoOO0OOOOO[158] - O0OoOO0OOOOO[159]) * O0OoOO0OOOOO[160] << O0OoOO0OOOOO[162]
               )
         );
         var25 = var24[15] + 4294967296L;
         var24[15] = var25;
         o0Oo000O0oO[var54] = new String((char[])var23[6]);
         var25 = var24[18]
            ^ (
                  (long)((int)(var24[18] >>> -(O0OoOO0OOOOO[163] >>> O0OoOO0OOOOO[164] | O0OoOO0OOOOO[163] << O0OoOO0OOOOO[165])) + (int)var24[18])
                        << (O0OoOO0OOOOO[166] + O0OoOO0OOOOO[167] + O0OoOO0OOOOO[168] ^ O0OoOO0OOOOO[169])
                     ^ var24[18]
               )
               & -1L << O0OoOO0OOOOO[170] * O0OoOO0OOOOO[171] * O0OoOO0OOOOO[172];
         var24[18] = var25;
      }
   }
}
