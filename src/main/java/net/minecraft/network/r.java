package net.minecraft.network;

import com.google.common.collect.Queues;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.util.AttributeKey;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.MarkerManager;

public class r extends SimpleChannelInboundHandler<Packet> {
   public r(EnumConnectionState var1) {
      int var3 = 851337208;
      super();
      this.dcX = Queues.newConcurrentLinkedQueue();
      this.dcY = new ReentrantReadWriteLock();
      this.dcW = var1;
   }

   static {
      int var27 = -1296323164;
      var27 = 1291412959;
      Object[] var22 = new Object[22];
      long[] var23 = new long[22];
      0OOOoo00o0();
      int var10000 = (o0O000O0O0O0[247] << o0O000O0O0O0[248] | o0O000O0O0O0[247] >>> o0O000O0O0O0[249]) * o0O000O0O0O0[250] * o0O000O0O0O0[251];
      long var24 = -5291527254041639333L;
      var23[17] = var24;
      var24 = var23[17]
         ^ ((long)var10000 << ((o0O000O0O0O0[252] - o0O000O0O0O0[253]) * o0O000O0O0O0[254] ^ o0O000O0O0O0[255]) ^ var23[17])
            & -1L << ((o0O000O0O0O0[256] << o0O000O0O0O0[257] | o0O000O0O0O0[256] >>> o0O000O0O0O0[258]) ^ o0O000O0O0O0[259] ^ o0O000O0O0O0[260]);
      var23[17] = var24;
      int var19 = 1620829559;
      String var49 = oO000O00OO00[o0O000O0O0O0[261]];
      if (oO000O00OO00[o0O000O0O0O0[261]] == null) {
         var10000 = o0O000O0O0O0[262];
         String var10001 = ooO00oO0OoO0[o0O000O0O0O0[263]];
         if (ooO00oO0OoO0[o0O000O0O0O0[263]] == null) {
            var22[8] = "맥\uda90璘\ud9e2맭婿竘姹뫖\uda63行\ud9ed멪姿竜姽릻\uda0e﨡\udad8몛姣穈娝먾\ud9f7䀹\udab5릂婷稠姹릕\uda10獵\uda3e릥妷禤媭먂\uda4f煮\ud9cd릚娓秴好릃\uda2a轢\uda6c릫婯祼妙륺\uda53濾\ud9a9릲娻稠媭링\uda8c紐\ud9e2몍姗禸娕몊\ud9c3令\ud9cd먊娃禌姅몳\uda22\uf8e1\uda04룛壛秌妱릒\ud99f裡\ud8ed룶姻秄娍릙\ud9bc\uf8d3\ud982뢹壯磈姹먂\ud977磻\uda31먮妏禸奥룳\ud9aa卑\ud948룓妫礌奭룂\ud95b戀\ud969룲夣禠奁먑\ud9e0溜\ud8b2먵女稀塭먒\uda0b琉\ud839릆塷稨塁맻\ud83a嗀\ud850롃墷秤夝맪\ud83f\uf85c\ud9c1롊塛秀娭맡\ud9ec\uf857\uda26뤍夯碈娅렾\ud9f3\uf874\ud8a9뤞塛秔娙룿\ud87e洛\ud8a4맗墧礨姁롒\ud92f\uf8a0\ud885렾壻碠墕뢹\ud920\uf873\ud8b2뢥夋磔壅뢺\ud923\uf8c8\ud9c1롂夯础娅맿\ud886\uf851\ud88c뤃塏硤塡띦흧\uf84c\ud891띢夫磘墱뤁\ud83c\uf76b\ud8ce뤙墯硔壱롺흣\uf89c힉띖墣睸堽룏\ud92e\uf74d\ud8dc뢷壳瞈塭뢺\ud8cf\uf73c\ud8f1랚壳碌変뤝희\uf8fb\ud902럅型睸堅띊ퟷ\uf7a8힁띶埛睠壝띣흚\uf7d5\ud8a8뤏坣睄垕띪\ud913\uf754흡띪墧磰壕뢑힘\uf8e3\ud8fa룩垏磤坹뤢\ud897\uf778\ud931띆坛碘失뢇\ud88a\uf851\ud8c8랏夷碠失뤶\ud8b3蘿\ud8d9뢺夛礜天뤝\ud8b8\uf8e3\ud8a6뢱塣磄墥뢎\ud893\uf89c\ud89d뤪墛磔塍뢣\ud89a\uf5e5ힰ롣塷磌墝랶\ud8a3\uf78c힁룞墣磄夡뢱\ud898珞힞뤵嗫礐塵룢\ud85f\uf5c0\ud855뢎填礜嗕롃\ud85a\uf5c1\ud934뢓夯磌天뢂혇\uf8e0혍똆嗫硸壡떕\ud91c蘭\ud886뤑啛硌啍땲\ud883奈\ud90d땶喧畬喵롳\ud862\uf8d9핤똣啛磤喱룚혧\uf878픽땶啋疬喥룵햌\uf617핾땭壟磀唹땾\ud91f\uf8ec햭떢嗿痼啹떧햶\uf591\ud8e4똷嘧硴喝딾혗\uf5a0\ud915룆喃磌嗅떩헤\uf633\ud8c2룅嗣瘘嗡룂\ud917豈혵땖喛痀喹똯\ud932\uf5c9한똃啋礴啙떞햧\uf634헩룺啧礄嗹뗙홌\uf593햆똉嘇疄啵룺홓\uf670핡똦喻痸噡뙃핂\uf5bd헨뚃嗣瘘啹땺헳\uf5e8\ud931뙆嗗疜嗱둽퓌\uf427퓢돱咗瓴呭뒾퓃\uf448폩됢呻琘吱듓풆\uf415폰둟咛琔唍돾폷\uf468풕둆咃珐呕둭폘\uf43f퐂뎭咧琀命뒲푫\uf4ec푥됢叇玨咵덿풚\uf485퍔돋卓珠呅됚푇\uf40c펁뎾南玈句됅퐌\uf49b풒됍县琔叽덂푓\uf33c푉둦叿獄厩둃폒\uf3a9퍠됯叛瑐卉돦폋\uf3e0푕돢囃玠厝덽푼\uf3fb펺덭吣璈卑뛖퐯\uf3dc폹"
               .toCharArray();
            var24 = (long)o0O000O0O0O0[264];
            var23[2] = var24;

            while ((int)var23[2] < ((char[])var22[8]).length) {
               ((char[])var22[8])[(int)var23[2]] = (char)(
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
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var22[8])[(int)var23[2]]
                                                                                                                        - o0O000O0O0O0[265]
                                                                                                                  )
                                                                                                                  ^ (int)var23[2]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      - (int)var23[2]
                                                                                                )
                                                                                                - (int)var23[2]
                                                                                          )
                                                                                          >>> o0O000O0O0O0[266]
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var22[8])[(int)var23[2]]
                                                                                                                        - o0O000O0O0O0[265]
                                                                                                                  )
                                                                                                                  ^ (int)var23[2]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      - (int)var23[2]
                                                                                                )
                                                                                                - (int)var23[2]
                                                                                          )
                                                                                          << o0O000O0O0O0[267]
                                                                                 )
                                                                                 ^ (int)var23[2]
                                                                           )
                                                                           + o0O000O0O0O0[268]
                                                                     )
                                                                     + (int)var23[2]
                                                               )
                                                               ^ o0O000O0O0O0[269]
                                                         )
                                                         ^ o0O000O0O0O0[270]
                                                   )
                                                   ^ o0O000O0O0O0[271]
                                             )
                                             << o0O000O0O0O0[272]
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
                                                                                                               (char)(
                                                                                                                     ((char[])var22[8])[(int)var23[2]]
                                                                                                                        - o0O000O0O0O0[265]
                                                                                                                  )
                                                                                                                  ^ (int)var23[2]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      - (int)var23[2]
                                                                                                )
                                                                                                - (int)var23[2]
                                                                                          )
                                                                                          >>> o0O000O0O0O0[266]
                                                                                       | (char)(
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         -(
                                                                                                            (char)(
                                                                                                               (char)(
                                                                                                                     ((char[])var22[8])[(int)var23[2]]
                                                                                                                        - o0O000O0O0O0[265]
                                                                                                                  )
                                                                                                                  ^ (int)var23[2]
                                                                                                            )
                                                                                                         )
                                                                                                      )
                                                                                                      - (int)var23[2]
                                                                                                )
                                                                                                - (int)var23[2]
                                                                                          )
                                                                                          << o0O000O0O0O0[267]
                                                                                 )
                                                                                 ^ (int)var23[2]
                                                                           )
                                                                           + o0O000O0O0O0[268]
                                                                     )
                                                                     + (int)var23[2]
                                                               )
                                                               ^ o0O000O0O0O0[269]
                                                         )
                                                         ^ o0O000O0O0O0[270]
                                                   )
                                                   ^ o0O000O0O0O0[271]
                                             )
                                             >>> o0O000O0O0O0[273]
                                    )
                                    ^ (int)var23[2]
                              )
                              ^ (int)var23[2]
                        )
                     )
                  )
               );
               var24 = (long)((int)var23[2] + 1);
               var23[2] = var24;
            }

            var10001 = ooO00oO0OoO0[o0O000O0O0O0[274]] = new String((char[])var22[8]);
         }

         var49 = o0Oo000O0oO(var10000, var10001);
      }

      var22[3] = var49.toCharArray();
      var10000 = -((o0O000O0O0O0[275] >>> o0O000O0O0O0[276] | o0O000O0O0O0[275] << o0O000O0O0O0[277]) + o0O000O0O0O0[278]);
      var24 = -6139085341200059704L;
      var23[19] = var24;
      var24 = var23[19] ^ ((long)var10000 ^ var23[19]) & -1L >>> -(-(o0O000O0O0O0[279] << o0O000O0O0O0[280] | o0O000O0O0O0[279] >>> o0O000O0O0O0[281]));
      var23[19] = var24;
      var24 = var23[17] ^ (0L ^ var23[17]) & -1L >>> (o0O000O0O0O0[282] << o0O000O0O0O0[283] | o0O000O0O0O0[282] >>> o0O000O0O0O0[284]) + o0O000O0O0O0[285];
      var23[17] = var24;

      while ((int)var23[17] < (int)var23[19]) {
         char[] var52 = (char[])var22[3];
         int var56 = (int)var23[17];
         var24 = var23[17]
            ^ (var23[17] ^ var23[17] + (long)((o0O000O0O0O0[286] ^ o0O000O0O0O0[287]) - o0O000O0O0O0[288]))
               & -1L >>> (o0O000O0O0O0[289] << o0O000O0O0O0[290] | o0O000O0O0O0[289] >>> o0O000O0O0O0[291]) * o0O000O0O0O0[292];
         var23[17] = var24;
         char var53 = var52[var56];
         var24 = 8930237776978638628L;
         var23[12] = var24;
         var24 = var23[12]
            ^ (
                  (long)var53
                        << (
                              (o0O000O0O0O0[293] - o0O000O0O0O0[294]) * o0O000O0O0O0[295] >>> o0O000O0O0O0[296]
                                 | (o0O000O0O0O0[293] - o0O000O0O0O0[294]) * o0O000O0O0O0[295] << o0O000O0O0O0[297]
                           )
                           * o0O000O0O0O0[298]
                     ^ var23[12]
               )
               & -1L << o0O000O0O0O0[299] * o0O000O0O0O0[300] - o0O000O0O0O0[301];
         var23[12] = var24;
         char[] var54 = (char[])var22[3];
         var56 = (int)var23[17];
         var24 = var23[17]
            ^ (var23[17] ^ var23[17] + (long)(o0O000O0O0O0[302] - o0O000O0O0O0[303] ^ o0O000O0O0O0[304]))
               & -1L >>> (o0O000O0O0O0[305] << o0O000O0O0O0[306] | o0O000O0O0O0[305] >>> o0O000O0O0O0[307]) * o0O000O0O0O0[308];
         var23[17] = var24;
         var53 = var54[var56];
         var24 = 1981826908609346081L;
         var23[1] = var24;
         var24 = var23[1] ^ ((long)var53 ^ var23[1]) & -1L >>> (-o0O000O0O0O0[309] ^ o0O000O0O0O0[310]) + o0O000O0O0O0[311] + o0O000O0O0O0[312];
         var23[1] = var24;
         var24 = var23[19]
            ^ (
                  (long)(
                           (int)(var23[12] >>> -o0O000O0O0O0[313] * o0O000O0O0O0[314] + o0O000O0O0O0[315] - o0O000O0O0O0[316])
                                 << o0O000O0O0O0[317] - o0O000O0O0O0[318] - o0O000O0O0O0[319]
                              | (int)var23[1]
                        )
                        << (o0O000O0O0O0[320] * o0O000O0O0O0[321] >>> o0O000O0O0O0[322] | o0O000O0O0O0[320] * o0O000O0O0O0[321] << o0O000O0O0O0[323])
                     ^ var23[19]
               )
               & -1L << (o0O000O0O0O0[324] ^ o0O000O0O0O0[325] ^ o0O000O0O0O0[326] ^ o0O000O0O0O0[327] ^ o0O000O0O0O0[328]);
         var23[19] = var24;
         var22[20] = new char[(int)(
            var23[19] >>> (o0O000O0O0O0[329] << o0O000O0O0O0[330] | o0O000O0O0O0[329] >>> o0O000O0O0O0[331]) * o0O000O0O0O0[332] * o0O000O0O0O0[333]
         )];
         var24 = var23[1]
            ^ (0L ^ var23[1])
               & -1L
                  << (
                     (
                           o0O000O0O0O0[334] * o0O000O0O0O0[335] + o0O000O0O0O0[336] >>> o0O000O0O0O0[337]
                              | o0O000O0O0O0[334] * o0O000O0O0O0[335] + o0O000O0O0O0[336] << o0O000O0O0O0[338]
                        )
                        ^ o0O000O0O0O0[339]
                  );
         var23[1] = var24;

         while (
            (int)(var23[1] >>> (o0O000O0O0O0[340] - o0O000O0O0O0[341]) * o0O000O0O0O0[342])
               < (int)(var23[19] >>> (o0O000O0O0O0[343] - o0O000O0O0O0[344] >>> o0O000O0O0O0[345] | o0O000O0O0O0[343] - o0O000O0O0O0[344] << o0O000O0O0O0[346]))
         ) {
            ((char[])var22[20])[(int)(var23[1] >>> o0O000O0O0O0[347] * o0O000O0O0O0[348] + o0O000O0O0O0[349])] = ((char[])var22[3])[(int)var23[17]
               + (int)(
                  var23[1]
                     >>> (o0O000O0O0O0[350] - o0O000O0O0O0[351] << o0O000O0O0O0[352] | o0O000O0O0O0[350] - o0O000O0O0O0[351] >>> o0O000O0O0O0[353])
                        - o0O000O0O0O0[354]
               )];
            var24 = var23[1] + 4294967296L;
            var23[1] = var24;
            int var21 = -1096190316;
         }

         var56 = (int)(var23[17] >>> (-o0O000O0O0O0[355] * o0O000O0O0O0[356] ^ o0O000O0O0O0[357]));
         var24 = var23[17] + 4294967296L;
         var23[17] = var24;
         oOo00Oo0OOo0[var56] = new String((char[])var22[20]);
         var24 = var23[17]
            ^ ((long)((int)var23[17] + (int)(var23[19] >>> (-o0O000O0O0O0[358] - o0O000O0O0O0[359]) * o0O000O0O0O0[360])) ^ var23[17])
               & -1L
                  >>> ((o0O000O0O0O0[361] ^ o0O000O0O0O0[362]) >>> o0O000O0O0O0[363] | (o0O000O0O0O0[361] ^ o0O000O0O0O0[362]) << o0O000O0O0O0[364])
                     * o0O000O0O0O0[365];
         var23[17] = var24;
         int var30 = 1913761210;
      }

      dcP = LogManager.getLogger();
      dcQ = MarkerManager.getMarker(
         (String)oOo00Oo0OOo0[-(
            (
                     (o0O000O0O0O0[366] << o0O000O0O0O0[367] | o0O000O0O0O0[366] >>> o0O000O0O0O0[368]) << o0O000O0O0O0[369]
                        | (o0O000O0O0O0[366] << o0O000O0O0O0[367] | o0O000O0O0O0[366] >>> o0O000O0O0O0[368]) >>> o0O000O0O0O0[370]
                  )
                  >>> o0O000O0O0O0[371]
               | (
                     (o0O000O0O0O0[366] << o0O000O0O0O0[367] | o0O000O0O0O0[366] >>> o0O000O0O0O0[368]) << o0O000O0O0O0[369]
                        | (o0O000O0O0O0[366] << o0O000O0O0O0[367] | o0O000O0O0O0[366] >>> o0O000O0O0O0[368]) >>> o0O000O0O0O0[370]
                  )
                  << o0O000O0O0O0[372]
         )]
      );
      dcR = MarkerManager.getMarker(
         (String)oOo00Oo0OOo0[(o0O000O0O0O0[373] >>> o0O000O0O0O0[374] | o0O000O0O0O0[373] << o0O000O0O0O0[375]) * o0O000O0O0O0[376]], dcQ
      );
      int var20 = -143172832;
      dcS = AttributeKey.valueOf((String)oOo00Oo0OOo0[-(o0O000O0O0O0[377] ^ o0O000O0O0O0[378])]);
      dcT = new s();
      var20 = -1111875089;
      dcU = new t();
      var20 = -433766782;
      dcV = new u();
   }
}
