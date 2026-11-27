package rip.vantage.commons.packet.impl.server.protection;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.json.JSONObject;

public class b extends rip.vantage.commons.packet.api.abstracts.b {
   public b(JSONObject var1) {
      int var33 = -961581939;
      var33 = -261280060;
      var33 = -603619556;
      var33 = 1428355312;
      var33 = -810973142;
      Object[] var28 = new Object[26];
      long[] var29 = new long[26];
      super((byte)(oo000o00Oo00[3] * oo000o00Oo00[4] >>> oo000o00Oo00[5] | oo000o00Oo00[3] * oo000o00Oo00[4] << oo000o00Oo00[6]));

      label169: {
         try {
            int var11 = -1099008593;
            var28[9] = Class.forName(aKY());
            int var12 = 390353535;
            Method var3 = null;
            int var13 = -332987061;
            Method[] var4 = ((Class)var28[9]).getDeclaredMethods();
            int var14 = 1648211110;
            long var30 = (long)var4.length;
            var29[16] = var30;
            var30 = (long)(
               (oo000o00Oo00[7] ^ oo000o00Oo00[8]) * oo000o00Oo00[9] + oo000o00Oo00[10] << oo000o00Oo00[11]
                  | (oo000o00Oo00[7] ^ oo000o00Oo00[8]) * oo000o00Oo00[9] + oo000o00Oo00[10] >>> oo000o00Oo00[12]
            );
            var29[11] = var30;

            while ((int)var29[11] < (int)var29[16]) {
               int var15 = 163169816;
               Method var7 = var4[(int)var29[11]];
               int var16 = 455079892;
               if (Modifier.isPublic(var7.getModifiers())) {
                  var16 = -292189634;
                  if (Modifier.isStatic(var7.getModifiers()) && var7.getReturnType() == void.class) {
                     var16 = -1932370055;
                     if (var7.getParameterCount()
                           == (
                                 (oo000o00Oo00[13] * oo000o00Oo00[14] >>> oo000o00Oo00[15] | oo000o00Oo00[13] * oo000o00Oo00[14] << oo000o00Oo00[16])
                                    ^ oo000o00Oo00[17]
                              )
                              + oo000o00Oo00[18]
                        && var7.getParameterTypes()[(oo000o00Oo00[19] << oo000o00Oo00[20] | oo000o00Oo00[19] >>> oo000o00Oo00[21]) ^ oo000o00Oo00[22]]
                           == int.class) {
                        var3 = var7;
                        break;
                     }
                  }
               }

               var16 = 1166553053;
               var30 = (long)((int)var29[11] + 1);
               var29[11] = var30;
            }

            int var17 = -1601856373;
            if (var3 != null) {
               Object[] var10002 = new Object[oo000o00Oo00[23] * oo000o00Oo00[24] >>> oo000o00Oo00[25]
                  | oo000o00Oo00[23] * oo000o00Oo00[24] << oo000o00Oo00[26]];
               var10002[-(oo000o00Oo00[27] ^ oo000o00Oo00[28] ^ oo000o00Oo00[29]) + oo000o00Oo00[30]] = (oo000o00Oo00[31] ^ oo000o00Oo00[32])
                  * oo000o00Oo00[33];
               var3.invoke(null, var10002);
            }
         } catch (Exception var35) {
            var28[9] = var35;
            break label169;
         }

         int var45 = 1901901612;
      }

      int var18 = 107573238;
      this.aLa();
      int var10000 = var1.getBoolean((String)0oOOoOo0O00O[(oo000o00Oo00[34] ^ oo000o00Oo00[35]) * oo000o00Oo00[36]]);
      long var54 = -8019614406716391132L;
      var29[12] = var54;
      var54 = var29[12]
         ^ ((long)var10000 ^ var29[12])
            & -1L >>> (oo000o00Oo00[37] * oo000o00Oo00[38] << oo000o00Oo00[39] | oo000o00Oo00[37] * oo000o00Oo00[38] >>> oo000o00Oo00[40]) + oo000o00Oo00[41];
      var29[12] = var54;

      try {
         Class var36 = Class.forName(aKY());
         Method var38 = null;
         var28[16] = var36.getDeclaredMethods();
         int var20 = -1678580338;
         var54 = (long)((Method[])var28[16]).length;
         var29[11] = var54;
         int var21 = 123469439;
         int var40 = oo000o00Oo00[42] * oo000o00Oo00[43] ^ oo000o00Oo00[44];

         while (var40 < (int)var29[11]) {
            int var22 = -799759100;
            Method var8 = ((Method[])var28[16])[var40];
            if (Modifier.isPublic(var8.getModifiers())) {
               int var23 = -249499607;
               if (Modifier.isStatic(var8.getModifiers())) {
                  var23 = 35649903;
                  var23 = 641428680;
                  if (var8.getReturnType() == void.class
                     && var8.getParameterCount()
                        == (oo000o00Oo00[45] << oo000o00Oo00[46] | oo000o00Oo00[45] >>> oo000o00Oo00[47]) * oo000o00Oo00[48] * oo000o00Oo00[49]
                     && var8.getParameterTypes()[oo000o00Oo00[50] - oo000o00Oo00[51] >>> oo000o00Oo00[52]
                           | oo000o00Oo00[50] - oo000o00Oo00[51] << oo000o00Oo00[53]]
                        == boolean.class) {
                     var23 = 1874212840;
                     var23 = 1442843910;
                     var38 = var8;
                     break;
                  }
               }
            }

            var40++;
            int var48 = 1611683491;
         }

         if (var38 != null) {
            int var24 = 1096188216;
            Object[] var65 = new Object[(oo000o00Oo00[54] >>> oo000o00Oo00[55] | oo000o00Oo00[54] << oo000o00Oo00[56]) * oo000o00Oo00[57]];
            var65[(oo000o00Oo00[58] ^ oo000o00Oo00[59]) * oo000o00Oo00[60] << oo000o00Oo00[61]
               | (oo000o00Oo00[58] ^ oo000o00Oo00[59]) * oo000o00Oo00[60] >>> oo000o00Oo00[62]] = Boolean.valueOf((boolean)((int)var29[12]));
            var38.invoke(null, var65);
         }
      } catch (Exception var34) {
      }

      String var37;
      boolean var41;
      label130: {
         int var25 = 1848753418;
         var37 = var1.getString(
            (String)0oOOoOo0O00O[(oo000o00Oo00[63] ^ oo000o00Oo00[64]) - oo000o00Oo00[65] << oo000o00Oo00[66]
               | (oo000o00Oo00[63] ^ oo000o00Oo00[64]) - oo000o00Oo00[65] >>> oo000o00Oo00[67]]
         );
         String var39 = var1.optString((String)0oOOoOo0O00O[-(-(oo000o00Oo00[68] * oo000o00Oo00[69]))], "");
         this.eUl = var39;
         var54 = (long)this.aE(var37, var39);
         var29[16] = var54;
         var54 = (long)this.m((boolean)((int)var29[12]), (boolean)((int)var29[16]));
         var29[11] = var54;
         int var26 = -1610213705;
         var41 = this.n((boolean)((int)var29[12]), (boolean)((int)var29[16]));
         if ((int)var29[16] != 0 && (int)var29[11] != 0) {
            int var27 = -1449590229;
            if (var41) {
               var10000 = -oo000o00Oo00[73] + oo000o00Oo00[74];
               break label130;
            }
         }

         var10000 = (oo000o00Oo00[70] ^ oo000o00Oo00[71]) * oo000o00Oo00[72];
      }

      var54 = var29[12]
         ^ (
               (long)var10000 << (-(oo000o00Oo00[75] * oo000o00Oo00[76]) >>> oo000o00Oo00[77] | -(oo000o00Oo00[75] * oo000o00Oo00[76]) << oo000o00Oo00[78])
                  ^ var29[12]
            )
            & -1L << oo000o00Oo00[79] - oo000o00Oo00[80] + oo000o00Oo00[81];
      var29[12] = var54;
      int var51 = -1380846925;
      this.eUh = (boolean)((int)var29[12] != 0 && (int)(var29[12] >>> oo000o00Oo00[82] * oo000o00Oo00[83] + oo000o00Oo00[84]) == 0
         ? oo000o00Oo00[85] * oo000o00Oo00[86] + oo000o00Oo00[87]
         : (oo000o00Oo00[88] - oo000o00Oo00[89]) * oo000o00Oo00[90] >>> oo000o00Oo00[91]
            | (oo000o00Oo00[88] - oo000o00Oo00[89]) * oo000o00Oo00[90] << oo000o00Oo00[92]);
      this.c(this.eUh, (boolean)((int)var29[12]), (boolean)((int)var29[16]), (boolean)((int)var29[11]), var41);
      this.eUi = var1.getDouble((String)0oOOoOo0O00O[-oo000o00Oo00[93] - oo000o00Oo00[94] - oo000o00Oo00[95] ^ oo000o00Oo00[96]]);
      this.eUj = var1.getFloat(
         (String)0oOOoOo0O00O[(
                  oo000o00Oo00[97] + oo000o00Oo00[98] - oo000o00Oo00[99] >>> oo000o00Oo00[100]
                     | oo000o00Oo00[97] + oo000o00Oo00[98] - oo000o00Oo00[99] << oo000o00Oo00[101]
               )
               >>> oo000o00Oo00[102]
            | (
                  oo000o00Oo00[97] + oo000o00Oo00[98] - oo000o00Oo00[99] >>> oo000o00Oo00[100]
                     | oo000o00Oo00[97] + oo000o00Oo00[98] - oo000o00Oo00[99] << oo000o00Oo00[101]
               )
               << oo000o00Oo00[103]]
      );
      this.eUk = var1.getLong(
         (String)0oOOoOo0O00O[(oo000o00Oo00[104] - oo000o00Oo00[105] ^ oo000o00Oo00[106]) >>> oo000o00Oo00[107]
            | (oo000o00Oo00[104] - oo000o00Oo00[105] ^ oo000o00Oo00[106]) << oo000o00Oo00[108]]
      );
      this.eSO = var37;
   }

   static {
      int var29 = 203537759;
      var29 = 733132965;
      Object[] var24 = new Object[24];
      long[] var25 = new long[24];
      0OOOoo00o0();
      int var19 = 2024077309;
      long var26 = 520187720638093195L;
      var25[3] = var26;
      var26 = var25[3] ^ ((long)0 ^ var25[3]) & 4294967295L;
      var25[3] = var26;
      int var20 = -1877312134;
      String var10000 = o0o000o0O0o0[0];
      if (o0o000o0O0o0[0] == null) {
         String var10001 = oOo00Oo0OOo0[0];
         if (oOo00Oo0OOo0[0] == null) {
            var24[12] = "鞪鞱힡垥ឨឳ垥垴鞕\ud7afឪ垜垒鞨ឤ힒垔鞐히鞌坽垔흹垏鞄흸\u1778ᝲ型坯흰ᝳ垁흿鞀靬坵面靠靣흤坰坞靧青ᝑ坎흕흝靃ᝏ靋\u1755靗址靃坂靀靍霼圼霷ᝅᜫ靂ᜦ霡휦圡土圥圴圙圡圯᜔霛霘ᜍ휒圅圜\u171eᜀ霉휓霒훻ᜃ\u16feᜍ困ᛴᜃ훴园囫雪需囻훶雷ᛧᛢᛢ雠ᛟ훖훘雩囗雇雝훛후囃囖ᛈ囗囏隶嚹ᚼ횰ᚼ隸훂隶ᚨ嚨ᚰᚺ嚻嚳횜ᚦ嚙횓횝횛隥嚣嚐\u169f嚑ᚎ\u169d嚌陽홻ᙹᙺ홹ᚋ噵隌隊嚇隇噮ᙰᙪ器홬ᙺ홞홧噦홛ᙚᙠᙧᙩ器ᙢ噎陓홊陝陎嘽ᙗ阿阼혻홀ᙍ阼嘻嘯ᙁ嘶혽陁ᘾ혮ᘡᘦᘤ혴阣ᘢᘗ嘓혓嘧혢阓혡嘏혁ᘊ혁阚ᘑᗻ嘄阂ᘌᗻ闱嗰问嗭헬헰헡ᗷ헵嗡闷闳嗭闘헔嗝闬嗏ᗡ헋闝嗑ᗐᗆ嗊ᗂ헇嗓햵ᖺ햷嗍嗊ᖮᗅ閫ᖾ閰閾햻喻햦햠喛ᖙ햚햩햏ᖑ閙ᖍ閣ᖒ햃閂햗閖ᖁ핽핾ᕶ핷핶啽햅閇啮ᕫᕾ핣ᕽ啤합镟镦하镴镓ᕘᕫ啍ᕚ啘핊ᕡ할ᕚᕂᔾ镊锿锾ᕀᔺᔸᔻᕉ啈ᕂ唧锬啀唦唥唞唡ᔨ唴픤唢锪锫锫锗픎ᔋ唊锡ᔆ锌픁锊锈锃哵플퓶ᔈ铲ᓬᔄᓬ铽唁铿哻铹哛铧哥铳铗ᓑ铮铦퓤퓗哣铢ᓊ铍퓋ᓁᓓᓔᒽ品铑钷哌钳ᒬ풮钬ᒾ咯钦풷咺咠咷咵咤풢풕钫咛풏钢钕钋钜ᒁᒘ咚품呺ᒔ呹풌呸푳呴鑱针ᑪᒁᑧᑼ鑥ᑨ鑺푧鑰푡鑗员푫ᑓ푨푡鑌呌ᑐ呞ᑎᑘ푈ᑆ鑃ᑂᐶ퐷鐯鑌퐸吩鑅ᐪᐱᐡ퐤吻吴ᐜ퐰퐲鐙鐒퐓鐓퐧吗吇鐒ᐜ퐌吅鏾퐁퐀폼鐃폶폷Ᏽᏺ吉\u13f7폲ᐁ鏱鏮ᏸᏠ폪鏸鏜폤포폞Ꮸ发口Ꮠ폤口叠Ꮬ폄叛去鏘폓叄펿펽펽폅Ꮗ鎪厬鏃펯厢厠厬鎧펨鎝厜鎱厖鎜鎙厐厢펒펢厒厝\u137f᎕鎔厕鎄厂鎂鎀鎌历퍺펁፫鍪鎁鍹鍾퍬鍜퍥鍤퍕ፓ퍝鍧ፍፏ鍘卟퍋卄鍂鍀鍛卉퍒ጽ区匿팸鍋팭ጱ鍁ጫጰ匱匯팸ጪ匡ጧ錜ጮ錰팕匞匔ጎጊ錖錉팆팅ጌጌ틿錇錄錓鋿匉ዾጉ팃ዯ勴勪鋧ዬዼ틨鋪鋸틥勢勚勮鋏ዥ勩틘鋣鋡勉ዏ勛틁勈鋅튼틃銷銾틋ኮ励ኸ劳"
               .toCharArray();
            var26 = 0L;
            var25[13] = var26;

            while ((int)var25[13] < ((char[])var24[12]).length) {
               ((char[])var24[12])[(int)var25[13]] = (char)(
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
                                                                                       (char)(
                                                                                             (char)(-((char)(((char[])var24[12])[(int)var25[13]] - 15556)))
                                                                                                - (int)var25[13]
                                                                                          )
                                                                                          - (int)var25[13]
                                                                                    )
                                                                                 )
                                                                                 - (int)var25[13]
                                                                           )
                                                                           + (int)var25[13]
                                                                     )
                                                                     ^ 4328
                                                               )
                                                               >>> 14
                                                            | (char)(
                                                                  (char)(
                                                                        (char)(
                                                                              (char)(
                                                                                    (char)(
                                                                                       (char)(
                                                                                             (char)(-((char)(((char[])var24[12])[(int)var25[13]] - 15556)))
                                                                                                - (int)var25[13]
                                                                                          )
                                                                                          - (int)var25[13]
                                                                                    )
                                                                                 )
                                                                                 - (int)var25[13]
                                                                           )
                                                                           + (int)var25[13]
                                                                     )
                                                                     ^ 4328
                                                               )
                                                               << 2
                                                      )
                                                   )
                                                )
                                             )
                                          )
                                          - (int)var25[13]
                                    )
                                    + (int)var25[13]
                              )
                              + '촔'
                        )
                        - 'ꒊ'
                  )
               );
               var26 = (long)((int)var25[13] + 1);
               var25[13] = var26;
            }

            var10001 = oOo00Oo0OOo0[0] = new String((char[])var24[12]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var24[16] = var10000.toCharArray();
      var26 = 1808893276150902650L;
      var25[17] = var26;
      var26 = var25[17] ^ ((long)461 << 32 ^ var25[17]) & -4294967296L;
      var25[17] = var26;
      var26 = var25[17] ^ (0L ^ var25[17]) & 4294967295L;
      var25[17] = var26;

      while ((int)var25[17] < (int)(var25[17] >>> 32)) {
         char[] var48 = (char[])var24[16];
         int var52 = (int)var25[17];
         var26 = var25[17] ^ (var25[17] ^ var25[17] + 1L) & 4294967295L;
         var25[17] = var26;
         char var49 = var48[var52];
         var26 = -2961537978479963743L;
         var25[0] = var26;
         var26 = var25[0] ^ ((long)var49 << 32 ^ var25[0]) & -4294967296L;
         var25[0] = var26;
         int var21 = -656275902;
         char[] var50 = (char[])var24[16];
         var52 = (int)var25[17];
         var26 = var25[17] ^ (var25[17] ^ var25[17] + 1L) & 4294967295L;
         var25[17] = var26;
         char var51 = var50[var52];
         var26 = -3421223358326711037L;
         var25[7] = var26;
         var26 = var25[7] ^ ((long)var51 ^ var25[7]) & 4294967295L;
         var25[7] = var26;
         var26 = var25[7] ^ ((long)((int)(var25[0] >>> 32) << 16 | (int)var25[7]) << 32 ^ var25[7]) & -4294967296L;
         var25[7] = var26;
         var24[11] = new char[(int)(var25[7] >>> 32)];
         var26 = var25[3] ^ (0L ^ var25[3]) & -4294967296L;
         var25[3] = var26;

         while ((int)(var25[3] >>> 32) < (int)(var25[7] >>> 32)) {
            ((char[])var24[11])[(int)(var25[3] >>> 32)] = ((char[])var24[16])[(int)var25[17] + (int)(var25[3] >>> 32)];
            int var22 = -1452730687;
            var26 = var25[3] + 4294967296L;
            var25[3] = var26;
         }

         var52 = (int)var25[3];
         var26 = var25[3] ^ (var25[3] ^ var25[3] + 1L) & 4294967295L;
         var25[3] = var26;
         0oOOoOo0O00O[var52] = new String((char[])var24[11]);
         var26 = var25[17] ^ ((long)((int)var25[17] + (int)(var25[7] >>> (16384 >>> 9 | 16384 << 23))) ^ var25[17]) & -1L >>> -((1 | -25 << 1) + 17);
         var25[17] = var26;
      }

      eUm = false;
      eUn = 0L;
      eUo = 1;
      eUp = 0L;
      int var23 = -2019441151;
      eUq = 0;
      eUr = 0L;
      eUs = 0;
      eUt = 0;
   }

   public b(boolean var1) {
      int var3 = -965435498;
      super((byte)(-oo000o00Oo00[0] << oo000o00Oo00[1] | -oo000o00Oo00[0] >>> oo000o00Oo00[2]));
      this.eUh = var1;
      this.eUl = "";
   }
}
