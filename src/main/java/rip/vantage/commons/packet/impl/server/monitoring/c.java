package rip.vantage.commons.packet.impl.server.monitoring;

import org.json.JSONObject;

public class c extends rip.vantage.commons.packet.api.abstracts.b {
   public c(JSONObject var1) {
      int var3 = 1297144055;
      super((byte)((O0OoOO0OOOOO[0] * O0OoOO0OOOOO[1] << O0OoOO0OOOOO[2] | O0OoOO0OOOOO[0] * O0OoOO0OOOOO[1] >>> O0OoOO0OOOOO[3]) ^ O0OoOO0OOOOO[4]));
      this.eTR = var1.getString(
         (String)o0Oo000O0oO[((O0OoOO0OOOOO[5] - O0OoOO0OOOOO[6] << O0OoOO0OOOOO[7] | O0OoOO0OOOOO[5] - O0OoOO0OOOOO[6] >>> O0OoOO0OOOOO[8]) ^ O0OoOO0OOOOO[9])
            * O0OoOO0OOOOO[10]]
      );
      this.eTS = var1.getString(
         (String)o0Oo000O0oO[(O0OoOO0OOOOO[11] << O0OoOO0OOOOO[12] | O0OoOO0OOOOO[11] >>> O0OoOO0OOOOO[13]) + O0OoOO0OOOOO[14] >>> O0OoOO0OOOOO[15]
            | (O0OoOO0OOOOO[11] << O0OoOO0OOOOO[12] | O0OoOO0OOOOO[11] >>> O0OoOO0OOOOO[13]) + O0OoOO0OOOOO[14] << O0OoOO0OOOOO[16]]
      );
   }

   static {
      int var28 = 39657775;
      var28 = -1737960242;
      Object[] var23 = new Object[23];
      long[] var24 = new long[23];
      0OOOoo00o0();
      int var10000 = -(-O0OoOO0OOOOO[30]) * O0OoOO0OOOOO[31];
      long var25 = -6089580521013009612L;
      var24[4] = var25;
      var25 = var24[4]
         ^ (
               (long)var10000
                     << (
                        ((-O0OoOO0OOOOO[32] << O0OoOO0OOOOO[33] | -O0OoOO0OOOOO[32] >>> O0OoOO0OOOOO[34]) ^ O0OoOO0OOOOO[35]) >>> O0OoOO0OOOOO[36]
                           | ((-O0OoOO0OOOOO[32] << O0OoOO0OOOOO[33] | -O0OoOO0OOOOO[32] >>> O0OoOO0OOOOO[34]) ^ O0OoOO0OOOOO[35]) << O0OoOO0OOOOO[37]
                     )
                  ^ var24[4]
            )
            & -1L
               << (((O0OoOO0OOOOO[38] ^ O0OoOO0OOOOO[39]) >>> O0OoOO0OOOOO[40] | (O0OoOO0OOOOO[38] ^ O0OoOO0OOOOO[39]) << O0OoOO0OOOOO[41]) ^ O0OoOO0OOOOO[42]);
      var24[4] = var25;
      int var19 = -904970151;
      String var47 = oO00O0OO0ooO[O0OoOO0OOOOO[43]];
      if (oO00O0OO0ooO[O0OoOO0OOOOO[43]] == null) {
         var10000 = O0OoOO0OOOOO[44];
         String var10001 = 0oOOoOo0O00O[O0OoOO0OOOOO[45]];
         if (0oOOoOo0O00O[O0OoOO0OOOOO[45]] == null) {
            var23[0] = "왿䩾籽\uf47c칻\uf27a衹뙸䩷䁶艵艴偳䁲롱챰\uf26f鱮뉭ﱬ둫陪빩챨硧䱦\uf865ꁤ謹\uee62䩡\uf860꩟詞ꉝ뉜ﱛ䱚\uec59员蹗끖䙕푔꩓뙒꩑두䡏祈\ue04d蹌\uf84b\uf04a뱉큈ꁇ幆\uec45\uf444偃鉂\uec41虀"
               .toCharArray();
            var25 = (long)O0OoOO0OOOOO[46];
            var24[20] = var25;

            while ((int)var24[20] < ((char[])var23[0]).length) {
               ((char[])var23[0])[(int)var24[20]] = (char)(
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
                                                                                    (char)(((char[])var23[0])[(int)var24[20]] + (int)var24[20])
                                                                                       ^ O0OoOO0OOOOO[47]
                                                                                 )
                                                                                 << O0OoOO0OOOOO[48]
                                                                              | (char)(
                                                                                    (char)(((char[])var23[0])[(int)var24[20]] + (int)var24[20])
                                                                                       ^ O0OoOO0OOOOO[47]
                                                                                 )
                                                                                 >>> O0OoOO0OOOOO[49]
                                                                        )
                                                                        ^ O0OoOO0OOOOO[50]
                                                                  )
                                                                  - (int)var24[20]
                                                            )
                                                            ^ O0OoOO0OOOOO[51]
                                                      )
                                                   )
                                                )
                                                - (int)var24[20]
                                          )
                                          + (int)var24[20]
                                    )
                                    - (int)var24[20]
                              )
                              - (int)var24[20]
                        )
                        + (int)var24[20]
                  )
               );
               var25 = (long)((int)var24[20] + 1);
               var24[20] = var25;
            }

            var10001 = 0oOOoOo0O00O[O0OoOO0OOOOO[52]] = new String((char[])var23[0]);
         }

         var47 = o0Oo000O0oO(var10000, var10001);
      }

      var23[7] = var47.toCharArray();
      int var20 = -274692392;
      var10000 = (
            (O0OoOO0OOOOO[53] << O0OoOO0OOOOO[54] | O0OoOO0OOOOO[53] >>> O0OoOO0OOOOO[55]) >>> O0OoOO0OOOOO[56]
               | (O0OoOO0OOOOO[53] << O0OoOO0OOOOO[54] | O0OoOO0OOOOO[53] >>> O0OoOO0OOOOO[55]) << O0OoOO0OOOOO[57]
         )
         ^ O0OoOO0OOOOO[58];
      var25 = 4652285997687309350L;
      var24[12] = var25;
      var25 = var24[12]
         ^ ((long)var10000 ^ var24[12])
            & -1L >>> (O0OoOO0OOOOO[59] * O0OoOO0OOOOO[60] << O0OoOO0OOOOO[61] | O0OoOO0OOOOO[59] * O0OoOO0OOOOO[60] >>> O0OoOO0OOOOO[62]);
      var24[12] = var25;
      int var21 = 1064750297;
      var10000 = (O0OoOO0OOOOO[63] - O0OoOO0OOOOO[64] ^ O0OoOO0OOOOO[65]) + O0OoOO0OOOOO[66] + O0OoOO0OOOOO[67];
      var25 = 4014616514604249606L;
      var24[16] = var25;
      var25 = var24[16] ^ ((long)var10000 ^ var24[16]) & -1L >>> (O0OoOO0OOOOO[68] ^ O0OoOO0OOOOO[69]) - O0OoOO0OOOOO[70];
      var24[16] = var25;

      while ((int)var24[16] < (int)var24[12]) {
         char[] var51 = (char[])var23[7];
         int var54 = (int)var24[16];
         var25 = var24[16]
            ^ (
                  var24[16]
                     ^ var24[16]
                        + (long)(
                           (
                                 (O0OoOO0OOOOO[71] ^ O0OoOO0OOOOO[72]) * O0OoOO0OOOOO[73] << O0OoOO0OOOOO[74]
                                    | (O0OoOO0OOOOO[71] ^ O0OoOO0OOOOO[72]) * O0OoOO0OOOOO[73] >>> O0OoOO0OOOOO[75]
                              )
                              ^ O0OoOO0OOOOO[76]
                        )
               )
               & -1L >>> (O0OoOO0OOOOO[77] + O0OoOO0OOOOO[78] >>> O0OoOO0OOOOO[79] | O0OoOO0OOOOO[77] + O0OoOO0OOOOO[78] << O0OoOO0OOOOO[80]);
         var24[16] = var25;
         char var52 = var51[var54];
         var25 = -2247834205336859261L;
         var24[5] = var25;
         var25 = var24[5]
            ^ ((long)var52 << (O0OoOO0OOOOO[81] ^ O0OoOO0OOOOO[82]) * O0OoOO0OOOOO[83] ^ var24[5])
               & -1L
                  << (
                     (O0OoOO0OOOOO[84] << O0OoOO0OOOOO[85] | O0OoOO0OOOOO[84] >>> O0OoOO0OOOOO[86]) << O0OoOO0OOOOO[87]
                        | (O0OoOO0OOOOO[84] << O0OoOO0OOOOO[85] | O0OoOO0OOOOO[84] >>> O0OoOO0OOOOO[86]) >>> O0OoOO0OOOOO[88]
                  );
         var24[5] = var25;
         char[] var53 = (char[])var23[7];
         var54 = (int)var24[16];
         var25 = var24[16]
            ^ (var24[16] ^ var24[16] + (long)(O0OoOO0OOOOO[89] - O0OoOO0OOOOO[90] ^ O0OoOO0OOOOO[91]))
               & -1L >>> (-O0OoOO0OOOOO[92] << O0OoOO0OOOOO[93] | -O0OoOO0OOOOO[92] >>> O0OoOO0OOOOO[94]);
         var24[16] = var25;
         var25 = var24[5]
            ^ ((long)var53[var54] ^ var24[5])
               & -1L
                  >>> (-O0OoOO0OOOOO[95] + O0OoOO0OOOOO[96] >>> O0OoOO0OOOOO[97] | -O0OoOO0OOOOO[95] + O0OoOO0OOOOO[96] << O0OoOO0OOOOO[98]) + O0OoOO0OOOOO[99];
         var24[5] = var25;
         int var22 = 971677957;
         var25 = var24[16]
            ^ (
                  (long)(
                           (int)(var24[5] >>> (O0OoOO0OOOOO[100] + O0OoOO0OOOOO[101]) * O0OoOO0OOOOO[102] - O0OoOO0OOOOO[103])
                                 << (O0OoOO0OOOOO[104] >>> O0OoOO0OOOOO[105] | O0OoOO0OOOOO[104] << O0OoOO0OOOOO[106]) * O0OoOO0OOOOO[107]
                              | (int)var24[5]
                        )
                        << -(O0OoOO0OOOOO[108] << O0OoOO0OOOOO[109] | O0OoOO0OOOOO[108] >>> O0OoOO0OOOOO[110])
                     ^ var24[16]
               )
               & -1L << O0OoOO0OOOOO[111] * O0OoOO0OOOOO[112] + O0OoOO0OOOOO[113];
         var24[16] = var25;
         var23[17] = new char[(int)(var24[16] >>> ((O0OoOO0OOOOO[114] ^ O0OoOO0OOOOO[115]) + O0OoOO0OOOOO[116]) * O0OoOO0OOOOO[117] - O0OoOO0OOOOO[118])];
         var25 = var24[12]
            ^ (0L ^ var24[12])
               & -1L
                  << (
                     (
                              (O0OoOO0OOOOO[119] - O0OoOO0OOOOO[120] >>> O0OoOO0OOOOO[121] | O0OoOO0OOOOO[119] - O0OoOO0OOOOO[120] << O0OoOO0OOOOO[122])
                                    << O0OoOO0OOOOO[123]
                                 | (O0OoOO0OOOOO[119] - O0OoOO0OOOOO[120] >>> O0OoOO0OOOOO[121] | O0OoOO0OOOOO[119] - O0OoOO0OOOOO[120] << O0OoOO0OOOOO[122])
                                    >>> O0OoOO0OOOOO[124]
                           )
                           >>> O0OoOO0OOOOO[125]
                        | (
                              (O0OoOO0OOOOO[119] - O0OoOO0OOOOO[120] >>> O0OoOO0OOOOO[121] | O0OoOO0OOOOO[119] - O0OoOO0OOOOO[120] << O0OoOO0OOOOO[122])
                                    << O0OoOO0OOOOO[123]
                                 | (O0OoOO0OOOOO[119] - O0OoOO0OOOOO[120] >>> O0OoOO0OOOOO[121] | O0OoOO0OOOOO[119] - O0OoOO0OOOOO[120] << O0OoOO0OOOOO[122])
                                    >>> O0OoOO0OOOOO[124]
                           )
                           << O0OoOO0OOOOO[126]
                  );
         var24[12] = var25;

         while (
            (int)(
                  var24[12]
                     >>> (
                        (O0OoOO0OOOOO[127] >>> O0OoOO0OOOOO[128] | O0OoOO0OOOOO[127] << O0OoOO0OOOOO[129]) * O0OoOO0OOOOO[130]
                           ^ O0OoOO0OOOOO[131]
                           ^ O0OoOO0OOOOO[132]
                     )
               )
               < (int)(
                  var24[16]
                     >>> (
                           (O0OoOO0OOOOO[133] - O0OoOO0OOOOO[134] << O0OoOO0OOOOO[135] | O0OoOO0OOOOO[133] - O0OoOO0OOOOO[134] >>> O0OoOO0OOOOO[136])
                              ^ O0OoOO0OOOOO[137]
                        )
                        * O0OoOO0OOOOO[138]
               )
         ) {
            ((char[])var23[17])[(int)(
               var24[12]
                  >>> ((O0OoOO0OOOOO[139] << O0OoOO0OOOOO[140] | O0OoOO0OOOOO[139] >>> O0OoOO0OOOOO[141]) ^ O0OoOO0OOOOO[142])
                     + O0OoOO0OOOOO[143]
                     - O0OoOO0OOOOO[144]
            )] = ((char[])var23[7])[(int)var24[16] + (int)(var24[12] >>> (-O0OoOO0OOOOO[145] ^ O0OoOO0OOOOO[146]))];
            var25 = var24[12] + 4294967296L;
            var24[12] = var25;
         }

         var54 = (int)(
            var24[4]
               >>> (
                  (
                        (O0OoOO0OOOOO[147] >>> O0OoOO0OOOOO[148] | O0OoOO0OOOOO[147] << O0OoOO0OOOOO[149]) >>> O0OoOO0OOOOO[150]
                           | (O0OoOO0OOOOO[147] >>> O0OoOO0OOOOO[148] | O0OoOO0OOOOO[147] << O0OoOO0OOOOO[149]) << O0OoOO0OOOOO[151]
                     )
                     ^ O0OoOO0OOOOO[152]
               )
         );
         var25 = var24[4] + 4294967296L;
         var24[4] = var25;
         o0Oo000O0oO[var54] = new String((char[])var23[17]);
         var25 = var24[16]
            ^ ((long)((int)var24[16] + (int)(var24[16] >>> (O0OoOO0OOOOO[153] ^ O0OoOO0OOOOO[154]) * O0OoOO0OOOOO[155])) ^ var24[16])
               & -1L >>> -((O0OoOO0OOOOO[156] << O0OoOO0OOOOO[157] | O0OoOO0OOOOO[156] >>> O0OoOO0OOOOO[158]) * O0OoOO0OOOOO[159]);
         var24[16] = var25;
      }
   }
}
