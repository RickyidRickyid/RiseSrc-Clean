package hackclient.rise;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import lombok.Generated;
import net.minecraft.block.BlockAir;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;

@gm(
   aliases = {"module.player.scaffold.name"},
   description = "module.player.scaffold.description",
   category = Category.PLAYER
)
public class ScaffoldModule extends gj {
   public static String o0o000o0O0o0;
   public NumberValue aiT;
   public int ajM;
   public float ajS;
   public BooleanValue aju;
   public BooleanValue ajt;
   public int ajD;
   @EventLink
   public dk<ej> ajV;
   public static String ooo00oo0Ooo0;
   public static String o0OO00OOO0OO;
   public static String oOoO0OoOOOoO;
   public BoundsNumberValue aiQ;
   public int afv;
   @EventLink
   public dk<Event_eo> ake;
   public int ajE;
   public BoundsNumberValue ajg;
   public static String oOOO0OOOOOOO;
   public BooleanValue aja;
   public float aft;
   public static String ooOO0oOOOoOO;
   public double OC;
   public int ajB;
   public float ajA;
   public BooleanModeValue aiN;
   public net.minecraft.util.b abb;
   public static String _obf_52;
   public static String O0OoOO0OOOOO;
   public BooleanValue ajd;
   public BooleanModeValue aiP;
   public BooleanModeValue aiK;
   public static String oo000o00Oo00;
   public BoundsNumberValue ajn;
   public BooleanValue aiU;
   @EventLink(
      cH = 2
   )
   public dk<Event_ek> ajZ;
   public static String oOo00Oo0OOo0;
   @EventLink
   public dk<Event_eh> ajW;
   public BooleanValue ajk;
   public boolean ajH;
   public BoundsNumberValue aji;
   public BoundsNumberValue aiR;
   public int ajJ;
   public static String o0O000O0O0O0;
   public static String o0Oo000O0oO;
   public static String o0000000O000;
   @EventLink
   public dk<Event_ea> akb;
   public BooleanValue aiY;
   public BoundsNumberValue aje;
   public static String o00O000OO00O;
   public static String oooO0ooOOooO;
   public int ajK;
   public float ajQ;
   public static String oOO00OO0OOO0;
   public BooleanModeValue aiO;
   public BoundsNumberValue ajl;
   public int ajI;
   public static String oO00O0OO0ooO;
   public float afu;
   public BooleanValue ajj;
   public float ajR;
   public static String _obf_53;
   public aip afs;
   public BooleanValue aiV;
   public BooleanValue aiZ;
   public static Object _obf_54;
   public BooleanModeValue aiL;
   public boolean ajx;
   public BooleanModeValue aiM;
   public static String oO000O00OO00;
   public BoundsNumberValue ajm;
   public NumberValue ajo;
   public static String Oo0o00000O00;
   public BooleanValue aiW;
   public static String o0oO00oOO0oO;
   public int ajL;
   public float jp;
   @EventLink
   public dk<Event_ea> aka;
   public static String oO0O0O0OOO0O;
   public BooleanValue ajr;
   public static Object[] oooo00ooo0 = new Object[170];
   public static String ooO00oO0OoO0;
   public BooleanValue ajv;
   public float ajz;
   public float ajT;
   public boolean ajN;
   @EventLink
   public dk<Event_eb> ajY;
   public int ajG;
   public aip ajw;
   @EventLink
   public dk<Event_fj> akd;
   public static String[] oOoo00Ooo0 = new String[1];
   public BooleanValue ajf;
   public BooleanValue ajb;
   public BooleanValue aiX;
   public NumberValue aiS;
   public boolean ajP;
   @EventLink
   public dk<Event_ep> akc;
   public int ajF;
   @EventLink
   public dk<Event_fe> ajX;
   public Vec3 aba;
   public BooleanValue ajp;
   public static String[] OOoo0oo0o0 = new String[4];
   public int ajC;
   public BooleanValue ajq;
   public BooleanModeValue ajs;
   @EventLink
   public dk<Event_fi> ajU;
   public static Object[] Oooo0o0oo0;
   public BooleanValue ajc;
   public BooleanValue ajh;
   public static boolean akf;
   public float jq;
   public int ajO;
   public BooleanModeValue aiJ = new BooleanModeValue("Mode", this)
      .add(new SubMode("Normal"))
      .add(new SubMode("Godbridge"))
      .add(new SubMode("Breesily"))
      .add(new SubMode("Snap"))
      .add(new SubMode("Telly"))
      .add(new SubMode("Eagle"))
      .cr("Normal");
   public Vector3d ajy;
   public static String oo0O0o0OOo0O;
   private static int o00o0000o0;
   private static boolean O00o0oO0o0;

   public boolean a(net.minecraft.util.ao var1) {
      Object[] var8 = new Object[6];
      long[] var9 = new long[6];
      Vec3 var2 = new Vec3(aHu.bki.uf, 0.0, aHu.bki.uh);
      if (var2.auE() < 1.0E-4) {
         return false;
      } else {
         var2 = var2.auD();
         var8[5] = var1.aty();
         var8[4] = new Vec3((double)((Vec3i)var8[5]).xf(), 0.0, (double)((Vec3i)var8[5]).xj()).auD();
         long var10 = Double.doubleToRawLongBits(var2.t((Vec3)var8[4]));
         var9[0] = var10;
         return Double.longBitsToDouble(var9[0]) < 0.0;
      }
   }

   public void kX() {
      long[] var6 = new long[4];
      if (aHu.aLB.ckO.RQ()) {
         long var7 = Double.doubleToRawLongBits(this.kY());
         var6[1] = var7;
         if (!Double.isNaN(Double.longBitsToDouble(var6[1]))) {
            this.OC = Double.longBitsToDouble(var6[1]);
         }
      }

      if ((aHu.bki.gX < this.OC || aHu.bki.aO) && !ait.isMoving()) {
         this.OC = Math.floor(aHu.bki.gX);
      }

      if (aHu.bki.cuV > 2 && Math.floor(aHu.bki.gX) != this.OC && !(aiv.q(0.0, -1.0, 0.0) instanceof BlockAir)) {
         this.OC = Math.floor(aHu.bki.gX);
      }
   }

   public boolean kN() {
      return this.aiZ.xq() && this.aje.xC().intValue() > 0;
   }

   public boolean ga() {
      return !this.aiZ.xq() || !this.ajh.xq();
   }

   public Vector2f a(net.minecraft.util.b var1, net.minecraft.util.ao var2, float var3, boolean var4) {
      return this.a(var1, var2, var3, var4, 82.0F);
   }

   public float c(float var1, float var2, float var3) {
      long[] var17 = new long[12];
      long var18 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(var2 - var1));
      var17[4] = var18;
      var18 = Double.doubleToRawLongBits(net.minecraft.util.bt.aM((double)var2));
      var17[10] = var18;
      var18 = Double.doubleToRawLongBits(net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0));
      var17[9] = var18;
      var18 = (long)Float.floatToRawIntBits(aHu.bki.pn);
      var17[5] = var18;
      var18 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var17[5])));
      var17[11] = var18;
      int var10000 = !(Math.abs(Float.intBitsToFloat((int)var17[11]) % 90.0F) <= 15.0F) && !(Math.abs(Float.intBitsToFloat((int)var17[11]) % 90.0F) >= 75.0F)
         ? 0
         : 1;
      var18 = -4235850138556931680L;
      var17[7] = var18;
      var18 = var17[7] ^ ((long)var10000 << 32 ^ var17[7]) & -4294967296L;
      var17[7] = var18;
      var18 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(Float.intBitsToFloat((int)var17[4]), -var3, var3));
      var17[4] = var18;
      return var1 + Float.intBitsToFloat((int)var17[4]);
   }

   public boolean fX() {
      return !this.ajk.xq();
   }

   public void l(Event_ea var1) {
      long[] var11 = new long[8];
      if (!this.ajk.xq() && !this.aiM.xq().getName().equals("Matrix")) {
         var1.setSneak(false);
      }

      if (this.kT().equals("Telly")) {
         long var12 = (long)Float.floatToRawIntBits(aHu.bki.pn);
         var11[4] = var12;
         var12 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var11[4])));
         var11[1] = var12;
         int var10000 = !(Math.abs(Float.intBitsToFloat((int)var11[1]) % 90.0F) <= 10.0F) && !(Math.abs(Float.intBitsToFloat((int)var11[1]) % 90.0F) >= 80.0F)
            ? 0
            : 1;
         var12 = 2836648672907890965L;
         var11[7] = var12;
         var12 = var11[7] ^ ((long)var10000 << 32 ^ var11[7]) & -4294967296L;
         var11[7] = var12;
         if (aHu.bki.aO && ait.enoughMovementForSprinting()) {
            if (this.aiZ.xq()) {
               if (aHu.bki.cuV >= this.ajO) {
                  var1.setJump(true);
               }
            } else {
               var1.setJump(true);
            }
         }

         if ((aHu.bki.tT == 2 || aHu.bki.tT == 3 || aHu.bki.tT == 4 || aHu.bki.tT == 5) && aHu.aLB.ckO.RQ()) {
         }
      }
   }

   public boolean fW() {
      return !this.ajk.xq();
   }

   static {
      Object[] var23 = new Object[23];
      long[] var24 = new long[23];
      long var25 = 6732903101927859563L;
      var24[3] = var25;
      var25 = var24[3] ^ ((long)0 << 32 ^ var24[3]) & -4294967296L;
      var24[3] = var25;
      String var10000 = oOoo00Ooo0[0];
      if (oOoo00Ooo0[0] == null) {
         String var10001 = OOoo0oo0o0[0];
         if (OOoo0oo0o0[0] == null) {
            var23[0] = "疃疟疀疂疊畺疉\uf595疒疑\uf57d\uf572\uf58b畻\uf57d略\uf584\uf576\uf580略畤畱畗畗\uf553\uf571\uf555\uf570畛畋畑畅\uf55d\uf553畝畔\uf555\uf54d\uf548畈\uf539\uf54b\uf540由\uf535\uf539\uf531\uf52f甥畀產\uf521甴甛甼\uf51c甤甛\uf515甔\uf50b甝甑\uf50d甌甚甡甖甒甍瓼瓻甕\uf512\uf4f2\uf4ec甍\uf4f8\uf4fc\uf4e3瓱瓹瓷瓤\uf4db\uf4f3瓧瓞瓔瓧瓞瓏瓬瓊瓧\uf4e5\uf4d5\uf4c2瓝\uf4e0瓅\uf4ce瓊\uf4c8\uf4c9\uf4c6璮\uf4cc璵\uf4c0\uf4af瓇璡璹\uf4b7\uf4a1璹璮璶\uf4ad\uf494璱璎\uf48c\uf49c\uf492璑璊\uf48b\uf495璄璜璎\uf477璌瑿璄\uf472瑳璄瑳瑧瑽\uf47c\uf471瑩瑠瑝\uf469瑲瑩\uf459瑬瑩瑢\uf46d瑥\uf460\uf448瑖\uf458瑈\uf441瑓\uf44a琽瑐\uf43b琸\uf42f琴琭琩\uf42c\uf448瑇琪瑄琣\uf431\uf42f\uf43c\uf42c\uf41b琒\uf422\uf412\uf425琏\uf42c\uf41e琕\uf41b\uf420琖\uf406\uf3fa琘\uf400珴\uf3f4\uf411\uf40e珮\uf3f0珹\uf3ea珬球珫珞\uf3f6\uf3e0珜珗\uf3d5珒珤\uf3e6珥\uf3d4珞珉珞珌珘珂\uf3c7\uf3d4\uf3bd\uf3d9\uf3c6\uf3c4\uf3bb\uf3c5珇现玳\uf3b0\uf3b6\uf3b6环\uf3a5玥\uf3ab玘\uf3b8\uf397玳玤\uf3a8\uf397玚\uf39b玘玦\uf39c\uf396\uf39f\uf391\uf39e\uf382玗獾玓獷玈\uf385\uf369\uf372率\uf37e\uf379獰獡\uf36d獼獺獺\uf378\uf36c獩獐\uf350\uf36a\uf34c獥\uf34f\uf35b\uf355獈\uf347獋獑獆猸\uf353猰猭\uf33e獊猧\uf341\uf32d\uf32b\uf329\uf322猶猜猻猼\uf317猗\uf314\uf321猔猛献猨猞\uf307\uf303猝猞猎\uf30f猁猆\uf30c狿狰狮猂\uf2f1狷\uf306猂\uf2ea狢狮\uf2f2狹\uf2f6狳狪\uf2e5狧狓狠\uf2dc狆\uf2d7\uf2c4狤\uf2d5\uf2bd\uf2c1\uf2c3犸\uf2cd狈\uf2c2\uf2bf\uf2c0狁犺狌犺犢犡\uf2b5\uf2ae犝\uf29c犥\uf297\uf291犚犭\uf2a5\uf28e\uf2ab犊\uf28e\uf281犋犂\uf27d\uf28c犋犙犄\uf296\uf288牲\uf27c犐牪牿\uf284特\uf269\uf25f\uf27d\uf260\uf25b\uf257牙\uf275牒牯牫\uf24e牜牗\uf25f牔牂\uf23e\uf242\uf251爷\uf24e\uf254爼爺\uf24f爻\uf24e\uf242\uf249\uf224\uf23c牁\uf232爳爰\uf227\uf229\uf237爤\uf212\uf22e\uf224\uf21b爗\uf20c爨爋爘爈爂\uf213爂燸\uf203\uf1f8\uf1f8燭爒燫\uf1f8燯燤\uf1f7\uf1ef燞\uf1e6\uf1ef燚燞\uf1e3燔燫\uf1f1燋燚\uf1ea\uf1ea燧燕\uf1e3\uf1c5\uf1d4燀\uf1c0\uf1b8熹熽\uf1c3熶熽熪燊熺\uf1b9\uf1a5熦\uf1a4\uf1a0\uf1a2\uf19f\uf196\uf1a7\uf195熴熧\uf1a4\uf18f熍\uf1a9熍\uf18a\uf187\uf184\uf19d熒\uf18f\uf17d煹煺煿\uf188煫煪\uf16c煰煮\uf185煤煮煳\uf15b煙\uf170\uf178煖\uf15f\uf154\uf15e煬煗煦煨煃\uf141\uf162煃\uf14d\uf147\uf140焾煈\uf140焿\uf144\uf14b\uf127\uf130\uf127\uf139焿\uf122\uf131焰\uf120\uf115焳\uf122焴\uf10d焣\uf12a焈焝\uf125\uf109\uf107\uf113焝烽烷焏烵焈烷烮\uf0fd焎\uf102\uf0e6烺烳烴烸烯烽\uf0f3烵\uf0de\uf0d5烦\uf0ee烧\uf0de烙\uf0d8烊烉\uf0c8\uf0d6\uf0cc\uf0c3\uf0ce\uf0cb炸烄\uf0d1\uf0af\uf0b7\uf0bb\uf0bf\uf0af炿炱\uf0a2炯炰炴炪\uf0a8炤\uf094炐炖炕炭\uf09b炟炟炡\uf088\uf08f\uf0a0\uf08d\uf077\uf078\uf083炁\uf083炃\uf090\uf06b火\uf079\uf07d\uf078灩灾灟灞灙\uf06c\uf063\uf058灣灔灑\uf053\uf052\uf048灎\uf064灔\uf04e\uf04e\uf045灏灐瀸\uf03d\uf048\uf052瀬瀹灁\uf025瀣\uf02b瀷\uf024瀯瀠\uf022瀥\uf02f瀛\uf012瀑瀧\uf025\uf007瀊瀆瀊瀄瀐瀒\ueff9\uf019濹瀈濸瀑\ueff8\uefeb\uf00a\uf002濰\ueff4\uefe7瀀濶\uf000濝濣濶濝濣濴\uefd0\uefcb濩\uefe0\uefe7\uefe6濚\uefdb濓濅\uefd4\uefbb\uefc0\uefc5濄濉\uefb9\uefc6澫澪澽澩\uefaa\uefb6\uef9e澵\uefaf澬\uef95\uef9f\uefa6\uef92\uefa6\uefa4\uefa5\uef9a\uef89\uefa4\uefa4澦\uef9e澅\uef79\uef80潼潸\uef7c\uef79\uef7f\uef7f澐潷\uef6b潮潶\uef72\uef5e\uef64\uef7b\uef5b\uef7a\uef56潖潤\uef64\uef5e潤潊\uef61\uef55\uef52\uef57\uef54\uef52\uef4f潓漵潋潖\uef2f\uef42\uef3d\uef2b漧\uef28\uef28漧\uef24\uef25\uef21\uef3d\uef3c漵\uef2e\uef26\uef1b漲\uef16漜漣\uef27\uef09漛\uef01\ueefd滼\uef14滽\uef0b\uef05滷\uef13\uef12\ueefb漌\ueeed\ueef8\ueef9\uef04\ueee8滧滯滩滷滰滙滨\ueed0滙\ueece\ueee5滍滋\ueede滄\ueecb\ueec1滗滃\ueeba\ueed0\ueed7溺溶\ueeb2\ueeb5溫溬溺溮\ueeb4\ueea8溠\ueeb4溛\ueeb3\ueeb0\ueeaf\ueea4\ueeab溭準\uee99\uee90源溦溗溠\uee7d溜\uee8b\uee79溅溕\uee8c湺\uee84溇\uee75\uee6f湪\uee85湺湤\uee75\uee6d湮\uee61湶\uee53湜湳湲湏\uee5a湏湖湦\uee53\uee61\uee48\uee4d湂湐湈湕\uee4c渰\uee2f湋湐渫渨測渨湆渝\uee37\uee33\uee18\uee21渶渡\uee0f渰渥渕\uee11渪渤\uee16\uee21渄渟渝\uedff渉渎渆渐\uee04淿渁\uedff\uedf5\uede6淥渄渄淢\ueddf\uede3淹\uede5淖淣\uedce\uedcb\uedd9淇\ueddf\uedc6\uede5淑淆\uedd1淔淓涼\uedb8\uedb8\uedc5淂\uedb4\uedbb涾涾\uedad\uedb2\uedc3\uedb8\uedaf\uedba涰润\ued99\ued95液\ueda8涗\ued8c\ued91涛涆\ued84涓涂\ued96涕\ued8f\ued89浶涒消涉\ued75浼浰涆浼浥浦浩浤浟浾\ued57\ued59\ued51\ued6b\ued62\ued5f\ued6e浞浅浦\ued52\ued49\ued41浆浔浑浐浈浆洲浉\ued3f济\ued30洦\ued36\ued44洤\ued2d\ued35洠\ued18\ued38\ued2c\ued13\ued16洰洍\ued11\ued11\ued2a洙洘洤洖\ued1d\ued09洛\ued00\ued06\uecfd\ued03\ued11\ued01\ued05\uecf7泵\uecf5\uece1\uece5\uecf4\uece3\uecfa泹泯\uece7泬泘\uecd2\uecd3泏泬泐\uecda泄\uecd0\uecbd泍泙\uecb7\ueccf泌\uecc5泂\uecc4沶\uecbf泈沼泃沶\uecba沽\uec9c\uec9b沱沯沞沓\ueca9沕沍\ueca1沣沬沙沤\uec84\uec92沜沄沀\uec7f\uec77沋沁汽汬\uec7b汰汫汿汫\uec73\uec76汣汵決\uec65\uec6f汙\uec51江\uec62汬\uec5a汜汧\uec5d汀汑\uec52\uec3e永汐汍氶汔氲\uec44氲\uec49氨\uec3f\uec3c\uec24\uec2f\uec1e氱氨氖氪\uec1d氠氏氫氣氚\uec15\uec0c氚氁\uec05毿\uec02毸氕毺氕\uebf1\uebf2氀氂毾\uec0a毿\uec03\uebf1氄毬\uebe9毨\uebdc\uebf5\uebd9\uebe2毦母毋\uebde毘毆毅毄比每\uebdc殹毖殺\uebd6毅毁殲段\uebca殸殴\uebb8毃殦\uebae\uebaf殟殗\uebae\ueb98殓殠殰殥\ueb9c\ueb8e\ueb93\ueba4殏\ueb9e\ueb92\ueb7d\ueb77\ueb98\ueb8e\ueb76殓歭殌歳歼\ueb6e\ueb76歼\ueb78歸\ueb73止歪\ueb5c歯歬\ueb69歓歲歡歊歏歙歍\ueb58歃歞歐歊歋歌\ueb44欺欰欶\ueb4c\ueb49欰欶歅\ueb30\ueb32欝欭欧欺欛\ueb27\ueb1a\ueb0e\ueb1c欋欏\ueb0f欜欉\ueb17欅\ueb07\ueb1e欃櫹欌\ueb04欉\ueb10\ueaf0櫰\ueae9\ueaef\ueafb\ueae2\ueae4櫶櫣\ueae3櫹\ueaf0\ueaf5櫢櫒櫣櫜櫬\ueac9\ueacd\ueae4櫚櫃\uead2\ueabe\ueac9檽櫌檸檵\ueaaf\ueac2\ueab2檪\ueaa7\ueab1\ueab7\ueab1\ueac0檣檶\ueab2\ueaa3檯\ueab6\ueaac\ueab0檑檡\uea9d檓檎\ueaa8檉\uea96\uea8d\uea87\uea93\uea8a橷檉橺檒\uea83橶\uea8a橹橮\uea6b\uea75\uea71\uea80橵\uea5a橨橖\uea5e橱機\uea63橝\uea65橮橖\uea4e\uea66橢機\uea44\uea40橂橐橉橍\uea34橈\uea3e\uea44橀\uea40樷樭樦\uea3e\uea1c\uea1d樘樟\uea36\uea25樥\uea30樗樏\uea1a樟\uea14\uea0b樁\uea0f樋樕樓\ue9fa樇\uea07槯樐\uea01\ue9fa\uea08\ue9ec槦\ue9f1槶槱\ue9eb\ue9dd様\ue9e6槴槩槣\ue9e1槕槊槟\ue9cc槍槚槒\ue9c0槆槅榿\ue9d1\ue9c7槊\ue9d3\ue9af榼\ue9b2\ue9bc\ue9c8\ue9be\ue9bc榥榴榠榵\ue99f榼\ue9b7\ue9ad\ue990\ue998榭\ue993\ue989\ue9aa\ue998榣\ue9a4\ue989\ue99d\ue98f\ue97b\ue999\ue977\ue992\ue993\ue982楮榎\ue96d\ue969楸\ue964楷\ue95d\ue96e\ue970楾\ue96a\ue958\ue96d楒楡楫\ue951\ue96a\ue949\ue95c\ue966楕楀楏楉椺\ue935\ue955\ue931\ue930\ue943\ue936椰楊椨椾\ue92b\ue926\ue936\ue920\ue930椪椖椨椩椢\ue911椦椡\ue91c\ue917\ue913椆棿椤椠椂\ue913\ue900椋\ue914椖\ue8f2棻\ue901棾棩棨棡\ue8f2棸\ue8e5棽棻棺棴棥棏\ue8ce棥\ue8ec棐棪棋棃棖\ue8c5\ue8cc棚\ue8c7\ue8b6棍\ue8c2梺梶\ue8be\ue8ad梷棉梻梱\ue8b0梶\ue8be\ue8b2\ue89c條\ue8a6\ue8b6梢梏梠梕梙梅梛梂\ue897梉梂\ue881\ue88e梀\ue885梖桯\ue873梌\ue87f\ue873\ue86c\ue873\ue864\ue868桮桢\ue869桷\ue857桪桜\ue85f档桗桰\ue84f\ue855\ue855\ue84a桟\ue84f\ue846桌桊\ue84d桇桌桉\ue83d\ue84f株桉\ue847栦样\ue831栳样栬株\ue816\ue81f\ue825栧栘\ue820\ue81c\ue80e栬\ue81b\ue825\ue811柽\ue7fe\ue803柷\ue7f5\ue7f8\ue7fc栃标柰\ue800柳\ue7e5柿柫\ue7ef\ue7ee柦柺柺柜\ue7ec\ue7ea\ue7f4柨\ue7dd柠柬\ue7e9柟\ue7e2\ue7e1\ue7c7\ue7d4\ue7cd柂枾柆柂\ue7ca\ue7c2\ue7b1枳枳枼\ue7ab枹\ue7a1枹\ue7ab枯\ue79f枟枷\ue7b2枡\ue7a1\ue7a0\ue792枬枦\ue7a7\ue788\ue784枍\ue79c\ue78d\ue787枇\ue77b杼枇\ue78e\ue77e\ue77c\ue77c\ue766\ue76e枂\ue765板杣杤杷杗\ue75e杨束\ue771\ue767杢\ue747杨\ue75d杍杆\ue751\ue74c村杋杕杗\ue741\ue741\ue739\ue72f杄朸杆朼\ue746未\ue72e朤\ue72b\ue729\ue738朖\ue72c\ue716\ue70f朐朠\ue713服朣朇\ue71a朔朇\ue713朏曺朌朘\ue70b\ue6fd曭朎曺\ue6f9\ue6ec\ue6fc曨曯\ue6dc曝\ue6e1\ue6d6更曭曚曎\ue6ec曌\ue6c8\ue6dd\ue6c7\ue6d5曠\ue6e0\ue6bf曙\ue6cc\ue6cb\ue6bc\ue6d6\ue6c1曆曂暲\ue6c3暪暻暻暱暷\ue6a3\ue6b2暷暼\ue69c暕暠\ue6a3\ue6b0暬\ue6a0暎\ue69d暒\ue686\ue691\ue692暝\ue69a\ue687晼\ue67c暂暆晱暀\ue670晭晽\ue67b晰\ue65d晷晛\ue672晧\ue669\ue652\ue660晖\ue64e晩晈\ue65a\ue667\ue645晐晔\ue63d\ue651晘\ue64d\ue64f\ue631\ue638\ue638\ue64f昩\ue638\ue62e昶\ue62a\ue632昡春昮昳\ue62b\ue626\ue61a\ue634\ue628昰昋昈昉昘昌\ue60f旾\ue5fc\ue609昉旿\ue614\ue603旸\ue5f1\ue606\ue5f4\ue5ea\ue5f7昇昁\ue5f0旦\ue5e3\ue5df\ue5dd旬\ue5da\ue5f4旒\ue5d5既\ue5d3旬\ue5de\ue5d6\ue5d3旂旇斿\ue5bb旛旖斿斱斸\ue5bd\ue5bf\ue5be\ue5be斺方\ue5a5旃旁\ue5a5旀斸\ue5ae\ue5b7斪斶\ue5af斎斒\ue5aa\ue59b\ue58e\ue5a6斊敽敿\ue58b\ue599敷\ue57c敹\ue56f\ue575斄敵斉斀敭\ue563敱敞敯\ue56c\ue55b\ue555\ue566敚敧敓敛敉敪\ue550\ue54b散教\ue557\ue545敛\ue53e敍\ue549敉\ue54b敇故\ue535攩\ue52a攣\ue546\ue53b攰攝攡攫攘\ue518\ue512攩\ue512攞攒\ue522攍\ue50a攍\ue514\ue515攖攃攊\ue4f8\ue4f7\ue504\ue4ef\ue4f6\ue503擽擰攈\ue4f6\ue4ec\ue4f8擷\ue4dc\ue4e3擫擮擘\ue4d2\ue4d4擧擖\ue4ce\ue4e1擏擇\ue4c4\ue4c7擟\ue4cc\ue4d0擃撼擈擃撱\ue4c1\ue4ae擐\ue4b7擅撤撻撩撵撛撹撝撝\ue49c撩撨\ue4a3\ue494\ue4a2\ue4ac\ue49a撇撜\ue492撒撅撁撊撎撖摹\ue487摷摵摮摩摷\ue46c撃摪\ue45d摽摝\ue467摹\ue478\ue463摚摘\ue45b\ue465摣\ue450摟摢摇摟\ue440\ue451摏摀\ue436\ue43d\ue449摅\ue443\ue42f搪\ue42d\ue43e搭搠摀\ue43e搮\ue42f搯\ue413搤搪\ue431搯\ue413搠\ue41f搞\ue424搈\ue40f\ue3fb搕\ue3fe搚搖揶\ue3f2\ue3ed揿\ue3fc揯\ue3f1\ue3fd揣\ue3fb揽揞揯\ue3fb揫揭\ue3e1\ue3d6揎揋換\ue3e9\ue3c9\ue3cd\ue3c2\ue3ca揠\ue3c7\ue3c4揎\ue3c5\ue3b4\ue3b8掲\ue3c7\ue3ae掺\ue3b2\ue3ad掦掣\ue3b6揀掳掩掲\ue3aa\ue3a5掘\ue390\ue39f掬\ue38e\ue3a8\ue385\ue389\ue386掑\ue395排掓\ue38f\ue37f\ue395\ue37d\ue383\ue36d捯\ue375\ue36b捵\ue386\ue36c捵\ue375捲捜\ue368捨捸\ue368\ue36b\ue371据\ue36c\ue34a\ue351\ue34c捦捡\ue350捑捠挺捇挺挲\ue339捃挳挱捂\ue33f捃\ue325挴\ue325\ue31c挰挣挠\ue334\ue32a挓挔\ue312挭\ue31a\ue30c挃挒挓挈\ue311\ue303挑挐\ue314挋\ue313\ue310拵\ue2ef拿\ue2f0\ue306挃挆拥\ue2fd\ue2dd\ue2e2拝拷\ue2dc\ue2e2\ue2e0\ue2e1拭\ue2c9括担拂\ue2e4\ue2d9抽拎抷拇担拃拂拉拉"
               .toCharArray();
            var25 = 0L;
            var24[12] = var25;

            while ((int)var24[12] < ((char[])var23[0]).length) {
               ((char[])var23[0])[(int)var24[12]] = (char)(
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
                                                                        (char)((char)(((char[])var23[0])[(int)var24[12]] - 30837) - (int)var24[12])
                                                                           + (int)var24[12]
                                                                     )
                                                                     + (int)var24[12]
                                                               )
                                                               - (int)var24[12]
                                                         )
                                                         + (int)var24[12]
                                                   )
                                                   + (int)var24[12]
                                             )
                                             >>> 15
                                          | (char)(
                                                (char)(
                                                      (char)(
                                                            (char)(
                                                                  (char)(
                                                                        (char)((char)(((char[])var23[0])[(int)var24[12]] - 30837) - (int)var24[12])
                                                                           + (int)var24[12]
                                                                     )
                                                                     + (int)var24[12]
                                                               )
                                                               - (int)var24[12]
                                                         )
                                                         + (int)var24[12]
                                                   )
                                                   + (int)var24[12]
                                             )
                                             << 1
                                    )
                                 )
                              )
                              - 3814
                        )
                        - '\uf687'
                  )
               );
               var25 = (long)((int)var24[12] + 1);
               var24[12] = var25;
            }

            var10001 = OOoo0oo0o0[0] = new String((char[])var23[0]);
         }

         var10000 = o0Oo000O0oO(0, var10001);
      }

      var23[4] = var10000.toCharArray();
      var25 = 8968800852506971326L;
      var24[21] = var25;
      var25 = var24[21] ^ ((long)1781 << 32 ^ var24[21]) & -4294967296L;
      var24[21] = var25;
      var25 = -3198555648839734989L;
      var24[2] = var25;
      var25 = var24[2] ^ ((long)0 << 32 ^ var24[2]) & -4294967296L;
      var24[2] = var25;

      while ((int)(var24[2] >>> 32) < (int)(var24[21] >>> 32)) {
         char[] var44 = (char[])var23[4];
         int var47 = (int)(var24[2] >>> 32);
         var25 = var24[2] + 4294967296L;
         var24[2] = var25;
         var25 = var24[2] ^ ((long)var44[var47] ^ var24[2]) & 4294967295L;
         var24[2] = var25;
         char[] var45 = (char[])var23[4];
         var47 = (int)(var24[2] >>> 32);
         var25 = var24[2] + 4294967296L;
         var24[2] = var25;
         char var46 = var45[var47];
         var25 = 5730418329062404136L;
         var24[9] = var25;
         var25 = var24[9] ^ ((long)var46 << 32 ^ var24[9]) & -4294967296L;
         var24[9] = var25;
         var25 = var24[21] ^ ((long)((int)var24[2] << 16 | (int)(var24[9] >>> 32)) ^ var24[21]) & 4294967295L;
         var24[21] = var25;
         var23[17] = new char[(int)var24[21]];
         var25 = var24[9] ^ (0L ^ var24[9]) & 4294967295L;
         var24[9] = var25;

         while ((int)var24[9] < (int)var24[21]) {
            ((char[])var23[17])[(int)var24[9]] = ((char[])var23[4])[(int)(var24[2] >>> 32) + (int)var24[9]];
            var25 = var24[9] ^ (var24[9] ^ var24[9] + 1L) & 4294967295L;
            var24[9] = var25;
         }

         var47 = (int)(var24[3] >>> 32);
         var25 = var24[3] + 4294967296L;
         var24[3] = var25;
         oooo00ooo0[var47] = new String((char[])var23[17]);
         var25 = var24[2] ^ ((long)((int)(var24[2] >>> 32) + (int)var24[21]) << 32 ^ var24[2]) & -4294967296L;
         var24[2] = var25;
      }

      akf = !ScaffoldModule.class.desiredAssertionStatus();
   }

   public boolean fY() {
      return !this.ajk.xq();
   }

   public void l(Event_fj var1) {
      Object[] var6 = new Object[4];
      var6[1] = var1.ds();
      if ((Packet)var6[1] instanceof net.minecraft.network.play.client.k) {
         var6[3] = (net.minecraft.network.play.client.k)((Packet)var6[1]);
         if (!((net.minecraft.network.play.client.k)var6[3]).yY().h(new Vector3d(-1.0, -1.0, -1.0))) {
            this.ajC--;
         }

         if (this.kV() && this.a((net.minecraft.network.play.client.k)var6[3])) {
            this.ajL--;
         }
      }
   }

   public boolean gh() {
      return !this.aiZ.xq();
   }

   public boolean gg() {
      return !this.aiZ.xq();
   }

   public void c(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      if (var1) {
         aHu.aLB.ckP.az(Keyboard.isKeyDown(aHu.aLB.ckP.cO()));
      }

      if (var2) {
         aHu.aLB.ckO.az(Keyboard.isKeyDown(aHu.aLB.ckO.cO()));
      }

      if (var3) {
         aHu.aLB.ckN.az(Keyboard.isKeyDown(aHu.aLB.ckN.cO()));
      }

      if (var4) {
         aHu.aLB.ckL.az(Keyboard.isKeyDown(aHu.aLB.ckL.cO()));
      }

      if (var5) {
         aHu.aLB.ckK.az(Keyboard.isKeyDown(aHu.aLB.ckK.cO()));
      }

      if (var6) {
         aHu.aLB.ckM.az(Keyboard.isKeyDown(aHu.aLB.ckM.cO()));
      }
   }

   public double kY() {
      Object[] var20 = new Object[19];
      long[] var21 = new long[19];
      var20[0] = aHu.bki.Ve();
      int var10000 = net.minecraft.util.bt.aI(aHu.bki.gX);
      long var22 = 9168214167854057766L;
      var21[2] = var22;
      var22 = var21[2] ^ ((long)var10000 ^ var21[2]) & 4294967295L;
      var21[2] = var22;
      var10000 = net.minecraft.util.bt.aI(((AxisAlignedBB)var20[0]).dwX + 0.001);
      var22 = 6118965776567462028L;
      var21[4] = var22;
      var22 = var21[4] ^ ((long)var10000 << 32 ^ var21[4]) & -4294967296L;
      var21[4] = var22;
      var10000 = net.minecraft.util.bt.aI(((AxisAlignedBB)var20[0]).dxa - 0.001);
      var22 = 5777951215280566217L;
      var21[11] = var22;
      var22 = var21[11] ^ ((long)var10000 ^ var21[11]) & 4294967295L;
      var21[11] = var22;
      var10000 = net.minecraft.util.bt.aI(((AxisAlignedBB)var20[0]).dwZ + 0.001);
      var22 = 4559732268610786943L;
      var21[16] = var22;
      var22 = var21[16] ^ ((long)var10000 ^ var21[16]) & 4294967295L;
      var21[16] = var22;
      var22 = var21[11] ^ ((long)net.minecraft.util.bt.aI(((AxisAlignedBB)var20[0]).dxc - 0.001) << 32 ^ var21[11]) & -4294967296L;
      var21[11] = var22;
      var22 = var21[16] ^ ((long)((int)var21[2] - 1) << 32 ^ var21[16]) & -4294967296L;
      var21[16] = var22;

      while ((int)(var21[16] >>> 32) >= (int)var21[2] - 2) {
         var22 = var21[2] ^ ((long)((int)(var21[4] >>> 32)) << 32 ^ var21[2]) & -4294967296L;
         var21[2] = var22;

         while ((int)(var21[2] >>> 32) <= (int)var21[11]) {
            var22 = var21[4] ^ ((long)((int)var21[16]) ^ var21[4]) & 4294967295L;
            var21[4] = var22;

            while ((int)var21[4] <= (int)(var21[11] >>> 32)) {
               net.minecraft.util.b var10 = new net.minecraft.util.b((int)(var21[2] >>> 32), (int)(var21[16] >>> 32), (int)var21[4]);
               if (!aHu.bkd.L(var10).dg().a((World)aHu.bkd, var10)) {
                  return (double)((int)(var21[16] >>> 32) + 1);
               }

               var22 = var21[4] ^ (var21[4] ^ var21[4] + 1L) & 4294967295L;
               var21[4] = var22;
            }

            var22 = var21[2] + 4294967296L;
            var21[2] = var22;
         }

         var22 = var21[16] + -4294967296L;
         var21[16] = var22;
      }

      return Double.NaN;
   }

   public Boolean r(net.minecraft.util.b var1) {
      return var1.equals(this.abb);
   }

   @Generated
   public int lc() {
      return this.afv;
   }

   public Vector2f a(net.minecraft.util.b var1, aip var2, float var3, float var4, float var5, int var6) {
      long[] var11 = new long[3];
      long var12 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(aHu.bki.pn));
      var11[2] = var12;
      var12 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I((float)(85.0 + Math.random() * 0.1), var4, var5));
      var11[1] = var12;
      return hackclient.rise.ajj.m(new Vector2f(Float.intBitsToFloat((int)var11[2]), Float.intBitsToFloat((int)var11[1])));
   }

   public boolean kP() {
      Object[] var5 = new Object[4];
      if (this.isEnabled()) {
         Object var2 = this.aiN.xq();
         if (var2 instanceof Scaffold_RewoundTowerMode) {
            var5[0] = (Scaffold_RewoundTowerMode)var2;
            if (((Scaffold_RewoundTowerMode)var5[0]).gO()) {
               return true;
            }
         }
      }

      return false;
   }

   public void D(int var1) {
      Object[] var36 = new Object[34];
      long[] var37 = new long[34];
      var36[23] = this.afs != null ? this.afs : this.ajw;
      if ((aip)var36[23] != null) {
         if (this.aiY.xq()) {
            ArrayList var40 = new ArrayList();
            var36[26] = aHu.bki;
            long var62 = Double.doubleToRawLongBits(
               ((net.minecraft.client.entity.c)var36[26]).gX
                  + (double)((net.minecraft.client.entity.c)var36[26]).getEyeHeight()
                  - this.aba.dDX
                  - 0.5
                  - (Math.random() - 0.5) * 0.1
            );
            var37[30] = var62;
            int var75 = -180 + var1;
            var62 = 8192550204148900243L;
            var37[8] = var62;
            var62 = var37[8] ^ ((long)var75 << 32 ^ var37[8]) & -4294967296L;
            var37[8] = var62;

            while ((int)(var37[8] >>> 32) <= 180) {
               ((net.minecraft.client.entity.c)var36[26])
                  .setPosition(
                     ((net.minecraft.client.entity.c)var36[26]).gW,
                     ((net.minecraft.client.entity.c)var36[26]).gX - Double.longBitsToDouble(var37[30]),
                     ((net.minecraft.client.entity.c)var36[26]).gY
                  );
               var36[10] = aep.c(new Vector2f(((net.minecraft.client.entity.c)var36[26]).pn + (float)((int)(var37[8] >>> 32) * 3), 0.0F), 6.0);
               ((net.minecraft.client.entity.c)var36[26])
                  .setPosition(
                     ((net.minecraft.client.entity.c)var36[26]).gW,
                     ((net.minecraft.client.entity.c)var36[26]).gX + Double.longBitsToDouble(var37[30]),
                     ((net.minecraft.client.entity.c)var36[26]).gY
                  );
               if ((net.minecraft.util.ce)var36[10] != null && ((net.minecraft.util.ce)var36[10]).dei != null) {
                  var36[21] = hackclient.rise.ajj.h(((net.minecraft.util.ce)var36[10]).dei);
                  if (aep.a((Vector2f)var36[21], this.abb, ((aip)var36[23]).vU())) {
                     var40.add((Vector2f)var36[21]);
                  }
               }

               var62 = var37[8] + 193273528320L;
               var37[8] = var62;
            }

            if (!var40.isEmpty()) {
               var62 = (long)Float.floatToRawIntBits(bs.fk != null ? bs.fk.x : aHu.bki.pn);
               var37[11] = var62;
               var62 = (long)Float.floatToRawIntBits(bs.fk != null ? bs.fk.y : aHu.bki.po);
               var37[10] = var62;
               var36[21] = (Vector2f)var40.get(0);
               var62 = (long)Float.floatToRawIntBits(Math.abs(net.minecraft.util.bt.bN(((Vector2f)var36[21]).x - Float.intBitsToFloat((int)var37[11]))));
               var37[2] = var62;
               var62 = (long)Float.floatToRawIntBits(Math.abs(((Vector2f)var36[21]).y - Float.intBitsToFloat((int)var37[10])));
               var37[6] = var62;
               var62 = (long)Float.floatToRawIntBits(
                  Float.intBitsToFloat((int)var37[2]) * Float.intBitsToFloat((int)var37[2])
                     + Float.intBitsToFloat((int)var37[6]) * Float.intBitsToFloat((int)var37[6])
               );
               var37[0] = var62;
               var36[2] = var40.iterator();

               while (((Iterator)var36[2]).hasNext()) {
                  var36[6] = (Vector2f)((Iterator)var36[2]).next();
                  var62 = (long)Float.floatToRawIntBits(Math.abs(net.minecraft.util.bt.bN(((Vector2f)var36[6]).x - Float.intBitsToFloat((int)var37[11]))));
                  var37[25] = var62;
                  float var42 = Math.abs(((Vector2f)var36[6]).y - Float.intBitsToFloat((int)var37[10]));
                  var62 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var37[25]) * Float.intBitsToFloat((int)var37[25]) + var42 * var42);
                  var37[27] = var62;
                  if (Float.intBitsToFloat((int)var37[27]) < Float.intBitsToFloat((int)var37[0])) {
                     var62 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var37[27]));
                     var37[0] = var62;
                     var36[21] = (Vector2f)var36[6];
                  }
               }

               this.aft = ((Vector2f)var36[21]).x;
               this.afu = ((Vector2f)var36[21]).y;
            } else {
               var36[11] = hackclient.rise.ajj.a(new Vector3d((double)this.abb.xf(), (double)this.abb.xg(), (double)this.abb.xj()), ((aip)var36[23]).vU());
               this.aft = ((Vector2f)var36[11]).x;
               this.afu = ((Vector2f)var36[11]).y;
            }
         } else {
            net.minecraft.client.entity.c var3 = aHu.bki;
            long var38 = Double.doubleToRawLongBits(var3.gX + (double)var3.getEyeHeight() - this.aba.dDX - 0.5 - (Math.random() - 0.5) * 0.1);
            var37[26] = var38;
            Object var6 = null;
            var38 = (long)Float.floatToRawIntBits(aHu.bki.pn);
            var37[11] = var38;
            var38 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var37[11])));
            var37[10] = var38;
            var38 = Double.doubleToRawLongBits(net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0));
            var37[21] = var38;
            if (Math.abs(Float.intBitsToFloat((int)var37[10]) - this.aft) < 100.0F) {
            }

            int var10000 = !(Math.abs(Float.intBitsToFloat((int)var37[10]) % 90.0F) <= 10.0F)
                  && !(Math.abs(Float.intBitsToFloat((int)var37[10]) % 90.0F) >= 80.0F)
               ? 0
               : 1;
            var38 = 6425418036197284228L;
            var37[18] = var38;
            var38 = var37[18] ^ ((long)var10000 ^ var37[18]) & 4294967295L;
            var37[18] = var38;
            var38 = var37[18] ^ ((long)((int)var37[18] != 0 ? -135 + var1 : -180 + var1) << 32 ^ var37[18]) & -4294967296L;
            var37[18] = var38;
            var10000 = (int)var37[18] != 0 ? 135 : 180;
            var38 = 7500415239037158244L;
            var37[9] = var38;
            var38 = var37[9] ^ ((long)var10000 ^ var37[9]) & 4294967295L;
            var37[9] = var38;
            ArrayList var14 = new ArrayList();
            var38 = var37[9] ^ ((long)((int)(var37[18] >>> 32)) << 32 ^ var37[9]) & -4294967296L;
            var37[9] = var38;

            while ((int)(var37[9] >>> 32) <= (int)var37[9]) {
               var3.setPosition(var3.gW, var3.gX - Double.longBitsToDouble(var37[26]), var3.gY);
               var6 = aep.c(new Vector2f(var3.pn + (float)((int)(var37[9] >>> 32) * 3), 0.0F), this.ajd.xq() ? 4.5 : 5.5);
               var3.setPosition(var3.gW, var3.gX + Double.longBitsToDouble(var37[26]), var3.gY);
               if (var6 != null && ((net.minecraft.util.ce)var6).dei != null) {
                  var36[3] = hackclient.rise.ajj.h(((net.minecraft.util.ce)var6).dei);
                  if (aep.a((Vector2f)var36[3], this.abb, ((aip)var36[23]).vU())) {
                     var14.add((Vector2f)var36[3]);
                  }
               }

               var38 = var37[9] + 193273528320L;
               var37[9] = var38;
            }

            if (!var14.isEmpty()) {
               var38 = (long)Float.floatToRawIntBits(bs.fk != null ? bs.fk.x : aHu.bki.pn);
               var37[27] = var38;
               var38 = (long)Float.floatToRawIntBits(bs.fk != null ? bs.fk.y : aHu.bki.po);
               var37[3] = var38;
               var36[24] = (Vector2f)var14.get(0);
               var38 = (long)Float.floatToRawIntBits(Math.abs(net.minecraft.util.bt.bN(((Vector2f)var36[24]).x - Float.intBitsToFloat((int)var37[27]))));
               var37[4] = var38;
               var38 = (long)Float.floatToRawIntBits(Math.abs(((Vector2f)var36[24]).y - Float.intBitsToFloat((int)var37[3])));
               var37[32] = var38;
               var38 = (long)Float.floatToRawIntBits(
                  Float.intBitsToFloat((int)var37[4]) * Float.intBitsToFloat((int)var37[4])
                     + Float.intBitsToFloat((int)var37[32]) * Float.intBitsToFloat((int)var37[32])
               );
               var37[14] = var38;
               var36[4] = var14.iterator();

               while (((Iterator)var36[4]).hasNext()) {
                  var36[32] = (Vector2f)((Iterator)var36[4]).next();
                  var38 = (long)Float.floatToRawIntBits(Math.abs(net.minecraft.util.bt.bN(((Vector2f)var36[32]).x - Float.intBitsToFloat((int)var37[27]))));
                  var37[33] = var38;
                  var38 = (long)Float.floatToRawIntBits(Math.abs(((Vector2f)var36[32]).y - Float.intBitsToFloat((int)var37[3])));
                  var37[15] = var38;
                  var38 = (long)Float.floatToRawIntBits(
                     Float.intBitsToFloat((int)var37[33]) * Float.intBitsToFloat((int)var37[33])
                        + Float.intBitsToFloat((int)var37[15]) * Float.intBitsToFloat((int)var37[15])
                  );
                  var37[20] = var38;
                  if (Float.intBitsToFloat((int)var37[20]) < Float.intBitsToFloat((int)var37[14])) {
                     var38 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var37[20]));
                     var37[14] = var38;
                     var36[24] = (Vector2f)var36[32];
                  }
               }

               this.aft = ((Vector2f)var36[24]).x;
               this.afu = ((Vector2f)var36[24]).y;
            } else {
               var36[27] = hackclient.rise.ajj.a(new Vector3d((double)this.abb.xf(), (double)this.abb.xg(), (double)this.abb.xj()), ((aip)var36[23]).vU());
               if (!aep.a(new Vector2f(this.aft, this.afu), this.abb, ((aip)var36[23]).vU())) {
                  this.aft = ((Vector2f)var36[27]).x;
                  this.afu = ((Vector2f)var36[27]).y;
               }
            }
         }
      }
   }

   public String kT() {
      Object[] var3 = new Object[2];
      this.kU();
      var3[0] = this.aiJ.xq().getName();
      if (((String)var3[0]).equals("Telly")) {
         if (this.kV()) {
            return "Normal";
         }

         if (this.ajp.xq()) {
            return aHu.aLB.ckS.RQ() ? "Telly" : "Normal";
         }
      }

      return (String)var3[0];
   }

   public ScaffoldModule() {
      this.aiK = new BooleanModeValue("Rotation Mode", this).add(new SubMode("Normal")).add(new SubMode("Grim")).cr("Normal");
      this.aiL = new BooleanModeValue("Ray Cast", this).add(new SubMode("Off")).add(new SubMode("Normal")).add(new SubMode("Strict")).cr("Strict");
      BooleanModeValue var10001 = new BooleanModeValue("Sprint", this)
         .add(new SubMode("Normal"))
         .add(new Scaffold_DisabledMode("Disabled", this))
         .add(new Scaffold_LegitMode("Legit", this))
         .add(new Scaffold_BypassMode("Bypass", this))
         .add(new Scaffold_VulcanMode("Vulcan", this))
         .add(new Scaffold_VerusMode_2("Verus", this))
         .add(new Scaffold_MatrixMode("Matrix", this));
      aks[] var10002 = new aks[1];
      String var10007 = o0Oo000O0oO;
      if (o0Oo000O0oO == null) {
         var10007 = o0Oo000O0oO = "Watchdog " + "Predictio" + "n";
      }

      Scaffold_NMode var10005 = new Scaffold_NMode(var10007, this);
      var10002[0] = var10005;
      this.aiM = var10001.add(var10002)
         .add(new Scaffold_WatchdogJumpMode("Watchdog Jump", this))
         .add(new Scaffold_WatchdogMode_2("Watchdog", this))
         .cr("Normal");
      var10001 = new BooleanModeValue("Tower", this)
         .add(new SubMode("Disabled"))
         .add(new Scaffold_VulcanMode_2("Vulcan", this))
         .add(new Scaffold_VanillaMode("Vanilla", this))
         .add(new Scaffold_NormalMode_2("Normal", this))
         .add(new Scaffold_AirJumpMode("Air Jump", this))
         .add(new Scaffold_WatchdogMode_3("Watchdog", this))
         .add(new Scaffold_MMCMode("MMC", this))
         .add(new Scaffold_NCPMode("NCP", this))
         .add(new Scaffold_RewoundTowerMode("Rewound Tower", this))
         .add(new Scaffold_MatrixMode_2("Matrix", this))
         .add(new Scaffold_LegitMode_2("Legit", this))
         .add(new Scaffold_VerusMode_3("Verus", this));
      var10002 = new aks[1];
      var10007 = _obf_53;
      if (_obf_53 == null) {
         var10007 = _obf_53 = "Watchdog Prediction" + " 1.8";
      }

      Scaffold__18Mode var36 = new Scaffold__18Mode(var10007, this);
      var10002[0] = var36;
      this.aiN = var10001.add(var10002).cr("Disabled");
      this.aiO = new BooleanModeValue("Same Y", this).add(new SubMode("Off")).add(new SubMode("On")).add(new SubMode("Auto Jump")).cr("Off");
      String var10003 = Oo0o00000O00;
      if (Oo0o00000O00 == null) {
         var10003 = Oo0o00000O00 = "Downwards (Pr" + "ess Sneak)";
      }

      var10001 = new BooleanModeValue(var10003, this);
      this.aiP = var10001.add(new SubMode("Off"))
         .add(new Scaffold_NormalMode("Normal", this))
         .add(new Scaffold_WatchdogMode("Watchdog", this))
         .add(new Scaffold_VerusMode("Verus", this))
         .cr("Off");
      this.aiQ = new BoundsNumberValue("Rotation Speed", this, 5, 10, 0, 10, 1);
      this.aiR = new BoundsNumberValue("Place Delay", this, 0, 0, 0, 5, 1);
      this.aiS = new NumberValue("Timer", this, 1, 0.1, 10, 0.1);
      this.aiT = new NumberValue("Expand", this, 0, 0, 4, 1);
      var10003 = oO00O0OO0ooO;
      if (oO00O0OO0ooO == null) {
         var10003 = oO00O0OO0ooO = "Movement Correct" + "ion";
      }

      BooleanValue var3 = new BooleanValue(var10003, this, false);
      this.aiU = var3;
      this.aiV = new BooleanValue("Safe Walk", this, true);
      var10003 = _obf_52;
      if (_obf_52 == null) {
         var10003 = _obf_52 = "New Watc" + "hdog Rot" + "s";
      }

      BooleanValue var4 = new BooleanValue(var10003, this, false);
      this.aiW = var4;
      this.aiX = new BooleanValue("Keep-Y bypass", this, true);
      var10003 = O0OoOO0OOOOO;
      if (O0OoOO0OOOOO == null) {
         var10003 = O0OoOO0OOOOO = "Watchdog Pr" + "ediction";
      }

      BooleanValue var5 = new BooleanValue(var10003, this, false);
      this.aiY = var5;
      this.aiZ = new BooleanValue("Watchdog Telly", this, false);
      var10003 = ooo00oo0Ooo0;
      if (ooo00oo0Ooo0 == null) {
         var10003 = ooo00oo0Ooo0 = "Visual Back" + " Rotations";
      }

      BooleanValue var6 = new BooleanValue(var10003, this, true, this::ej);
      this.aja = var6;
      var10003 = o0o000o0O0o0;
      if (o0o000o0O0o0 == null) {
         var10003 = o0o000o0O0o0 = "Block Diagona" + "l Ascend";
      }

      BooleanValue var7 = new BooleanValue(var10003, this, true, this::gi);
      this.ajb = var7;
      var10003 = oOo00Oo0OOo0;
      if (oOo00Oo0OOo0 == null) {
         var10003 = oOo00Oo0OOo0 = "Don't force raycast on Watchdog Tel" + "ly";
      }

      BooleanValue var8 = new BooleanValue(var10003, this, false, this::gh);
      this.ajc = var8;
      var10003 = oo000o00Oo00;
      if (oo000o00Oo00 == null) {
         var10003 = oo000o00Oo00 = "Extend Block Reach on W" + "atchdog Telly";
      }

      BooleanValue var9 = new BooleanValue(var10003, this, true, this::gg);
      this.ajd = var9;
      var10003 = o0000000O000;
      if (o0000000O000 == null) {
         var10003 = o0000000O000 = "Watchdog Telly Jum" + "p Delay";
      }

      BoundsNumberValue var10 = new BoundsNumberValue(var10003, this, 0, 0, 0, 5, 1, this::gf);
      this.aje = var10;
      this.ajf = new BooleanValue((String)oooo00ooo0[~(-15956 + -91) * -483939977 - 75], this, true, this::ge);
      var10003 = oO000O00OO00;
      if (oO000O00OO00 == null) {
         var10003 = oO000O00OO00 = "Watchdog Telly Rotat" + "ion Speed";
      }

      BoundsNumberValue var11 = new BoundsNumberValue(var10003, this, 35, 38, 0, 180, 1, this::gd);
      this.ajg = var11;
      var10003 = ooO00oO0OoO0;
      if (ooO00oO0OoO0 == null) {
         var10003 = ooO00oO0OoO0 = "Rotation B" + "lock Boost";
      }

      BooleanValue var12 = new BooleanValue(var10003, this, false, this::gc);
      this.ajh = var12;
      var10003 = o0O000O0O0O0;
      if (o0O000O0O0O0 == null) {
         var10003 = o0O000O0O0O0 = "Rotation Block Ro" + "tation Speed";
      }

      BoundsNumberValue var13 = new BoundsNumberValue(var10003, this, 122, 128, 0, 180, 1, this::gb);
      this.aji = var13;
      var10003 = oOO00OO0OOO0;
      if (oOO00OO0OOO0 == null) {
         var10003 = oOO00OO0OOO0 = "Boost Only While H" + "olding Jump";
      }

      BooleanValue var14 = new BooleanValue(var10003, this, false, this::ga);
      this.ajj = var14;
      this.ajk = new BooleanValue("Sneak", this, false);
      this.ajl = new BoundsNumberValue("Start Sneaking", this, 0, 0, 0, 5, 1, this::fZ);
      this.ajm = new BoundsNumberValue("Stop Sneaking", this, 0, 0, 0, 5, 1, this::fY);
      var10003 = oooO0ooOOooO;
      if (oooO0ooOOooO == null) {
         var10003 = oooO0ooOOooO = "Sneak every x " + "blocks";
      }

      BoundsNumberValue var15 = new BoundsNumberValue(var10003, this, 1, 1, 1, 10, 1, this::fX);
      this.ajn = var15;
      this.ajo = new NumberValue("Sneaking Speed", this, 0.2, 0.2, 1, 0.05, this::fW);
      var10003 = o0oO00oOO0oO;
      if (o0oO00oOO0oO == null) {
         var10003 = o0oO00oOO0oO = "Telly Only on Right C" + "lick";
      }

      BooleanValue var16 = new BooleanValue(var10003, this, false, this::fV);
      this.ajp = var16;
      this.ajq = new BooleanValue("Render", this, true);
      this.ajr = new BooleanValue("Advanced", this, false);
      this.ajs = new BooleanModeValue("Yaw Offset", this, this::fU).add(new SubMode("0")).add(new SubMode("45")).add(new SubMode("-45")).cr("0");
      var10003 = oOoO0OoOOOoO;
      if (oOoO0OoOOOoO == null) {
         var10003 = oOoO0OoOOOoO = "Ignore Speed Effe" + "ct";
      }

      BooleanValue var17 = new BooleanValue(var10003, this, false, this::fT);
      this.ajt = var17;
      this.aju = new BooleanValue("Up Side Down", this, false, this::fS);
      var10003 = oo0O0o0OOo0O;
      if (oo0O0o0OOo0O == null) {
         var10003 = oo0O0o0OOo0O = "Bypass Raycas" + "t When Fallin" + "g";
      }

      BooleanValue var18 = new BooleanValue(var10003, this, false, this::fR);
      this.ajv = var18;
      this.ajy = new Vector3d(0.0, 0.0, 0.0);
      this.ajU = ahu::j;
      this.ajV = this::k;
      this.ajW = this::i;
      this.ajX = ScaffoldModule::k;
      this.ajY = this::f;
      this.ajZ = this::m;
      this.aka = this::l;
      this.akb = this::k;
      this.akc = this::j;
      this.akd = this::l;
      this.ake = this::f;
   }

   public boolean gb() {
      return !this.aiZ.xq() || !this.ajh.xq();
   }

   public void kR() {
      long[] var12 = new long[10];
      if (!this.aiP.xq().getName().equals("Watchdog") && this.afv == 0) {
         aHu.aLB.ckP.az(false);
      }

      this.ajB--;
      if (this.ajk.xq() || this.ajE > 0) {
         int var10000 = this.ajl.xx().intValue();
         long var13 = 1506504368737562046L;
         var12[7] = var13;
         var13 = var12[7] ^ ((long)var10000 << 32 ^ var12[7]) & -4294967296L;
         var12[7] = var13;
         var13 = var12[7] ^ ((long)this.aiR.xx().intValue() ^ var12[7]) & 4294967295L;
         var12[7] = var13;
         var10000 = this.ajm.xx().intValue();
         var13 = -1761407429809339851L;
         var12[5] = var13;
         var13 = var12[5] ^ ((long)var10000 << 32 ^ var12[5]) & -4294967296L;
         var12[5] = var13;
         if (this.ajE > 0) {
            this.ajE--;
            this.ajB = 0;
            this.ajC = 0;
         }

         if (this.ajB >= 0) {
            aHu.aLB.ckP.az(true);
         } else {
            if (this.afv > 0) {
               this.ajB = (int)((double)((int)(var12[5] >>> 32)));
            }

            if ((
                  this.afv > 0
                     || aiv.q(aHu.bki.uf * (double)((int)(var12[7] >>> 32)), -0.0784000015258789, aHu.bki.uh * (double)((int)(var12[7] >>> 32))) instanceof BlockAir
               )
               && this.ajC <= 0) {
               this.ajB = (int)((double)((int)(var12[7] >>> 32) + (int)var12[7] + (int)(var12[5] >>> 32)));
               this.ajC = this.ajn.xx().intValue();
            }
         }
      }
   }

   public void k(Event_ea var1) {
      long[] var7 = new long[4];
      this.jp = var1.getForward();
      this.jq = var1.getStrafe();
      if (this.ajD-- > 0) {
         var1.setForward(0.0F);
         var1.setStrafe(0.0F);
      }

      if (this.ajk.xq()) {
         long var8 = Double.doubleToRawLongBits(this.ajo.xq().doubleValue());
         var7[2] = var8;
         if (!(Double.longBitsToDouble(var7[2]) <= 0.2)) {
            var1.setSneakSlowDownMultiplier(Double.longBitsToDouble(var7[2]));
         }
      }
   }

   @Generated
   public boolean ld() {
      return this.ajH;
   }

   public boolean kV() {
      return this.aiZ.xq() && this.ajf.xq() && this.ajL > 0;
   }

   public boolean gc() {
      return !this.aiZ.xq();
   }

   public float l(float var1) {
      long[] var5 = new long[2];
      long var6 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(var1));
      var5[1] = var6;
      return (float)Math.round(Float.intBitsToFloat((int)var5[1]) / 45.0F) * 45.0F;
   }

   public void f(Event_eb var1) {
      if (this.ajp.xq() && !this.aiL.xq().getName().equals("Strict")) {
         var1.cF();
      }
   }

   public void i(Event_eh var1) {
      Object[] var16 = new Object[14];
      long[] var17 = new long[14];
      var16[11] = this.afs != null ? this.afs : this.ajw;
      Vector2f var3 = bs.fn != null ? new Vector2f(bs.fn) : (bs.fk != null ? new Vector2f(bs.fk) : new Vector2f(aHu.bki.pn, aHu.bki.po));
      if (this.aiZ.xq() && this.aja.xq() && this.kT().equals((String)oooo00ooo0[33 - -9])) {
         if (this.abb != null && (aip)var16[11] != null) {
            int var10000 = !ait.enoughMovementForSprinting()
                  || !aHu.bki.aO
                  || !aHu.aLB.ckO.RQ() && aHu.bki.cuV > 1 && this.ajK > 3 && (this.ajO <= 0 || aHu.bki.cuV != this.ajO)
               ? 0
               : 1;
            long var18 = -6042584324437662966L;
            var17[3] = var18;
            var18 = var17[3] ^ ((long)var10000 ^ var17[3]) & 4294967295L;
            var17[3] = var18;
            Vector2f var5 = this.a(
               this.abb,
               (aip)var16[11],
               !aep.a(var3, ((aip)var16[11]).vU(), this.abb, this.kS()) && this.kS(),
               this.ajP ? this.ajQ : net.minecraft.util.bt.bN(var3.x - 135.0F),
               this.ajP ? this.ajR : 84.0F,
               45.0F
            );
            if (var5 == null) {
               var5 = hackclient.rise.ajj.a(new Vector3d((double)this.abb.xf(), (double)this.abb.xg(), (double)this.abb.xj()), ((aip)var16[11]).vU());
            }

            var5 = new Vector2f(var5.x, net.minecraft.util.bt.I(var5.y, 80.0F, 89.9F));
            var10000 = !(Math.abs(net.minecraft.util.bt.bN(var3.x - var5.x)) > 22.5F) && (int)var17[3] == 0 ? 0 : 1;
            var18 = -8681608422155737781L;
            var17[13] = var18;
            var18 = var17[13] ^ ((long)var10000 << 32 ^ var17[13]) & -4294967296L;
            var17[13] = var18;
            Vector2f var7 = (int)(var17[13] >>> 32) != 0 ? var5 : var3;
            if ((int)(var17[13] >>> 32) == 0 && !this.ajP) {
               this.h(var3);
            } else {
               if (!this.ajP) {
                  this.h(var3);
               }

               var18 = var17[3] ^ ((long)(this.ajN && this.ajh.xq() && !aHu.bki.aO ? 1 : 0) << 32 ^ var17[3]) & -4294967296L;
               var17[3] = var18;
               if (this.ajj.xq()) {
                  var18 = var17[3] ^ ((long)((int)(var17[3] >>> 32) != 0 && aHu.aLB.ckO.RQ() ? 1 : 0) << 32 ^ var17[3]) & -4294967296L;
                  var17[3] = var18;
               }

               var18 = (long)Float.floatToRawIntBits(
                  ((int)(var17[3] >>> 32) != 0 ? this.aji.xx().floatValue() : this.ajg.xx().floatValue()) * ((int)(var17[3] >>> 32) != 0 ? 0.42F : 0.3F)
               );
               var17[0] = var18;
               this.ajS = this.ajQ;
               this.ajT = this.ajR;
               this.ajP = true;
               this.ajQ = this.b(this.ajQ, var7.x, Math.max(1.5F, Float.intBitsToFloat((int)var17[0])));
               this.ajR = this.b(this.ajR, var7.y, Math.max(1.0F, Float.intBitsToFloat((int)var17[0]) * 0.65F));
               if ((int)(var17[13] >>> 32) == 0 && Math.abs(net.minecraft.util.bt.bN(this.ajQ - var3.x)) <= 2.0F && Math.abs(this.ajR - var3.y) <= 2.0F) {
                  this.h(var3);
               }
            }
         } else {
            this.h(var3);
         }

         if (this.ajP && aHu.aLB.cln != 0) {
            aHu.bki.cya = this.ajS;
            aHu.bki.pp = this.ajQ;
            aHu.bki.cxZ = this.ajS;
            aHu.bki.cxY = this.ajQ;
            aHu.bki.bnU = this.ajT;
            aHu.bki.pq = this.ajR;
         }
      } else {
         this.h(var3);
      }
   }

   public boolean kZ() {
      return aiv.p(aHu.bki.gW, this.OC - 1.0, aHu.bki.gY).a(aHu.bki.bes, new net.minecraft.util.b(aHu.bki.gW, this.OC - 1.0, aHu.bki.gY));
   }

   public boolean kO() {
      return aHu.bki != null && this.isEnabled() && this.aiZ.xq() && "Telly".equals(this.kT()) && ait.enoughMovementForSprinting();
   }

   @Generated
   public void M(int var1) {
      this.afv = var1;
   }

   public void a(net.minecraft.util.b var1, float var2) {
      Object[] var35 = new Object[32];
      long[] var36 = new long[32];
      var35[2] = this.a(aHu.bki, aHu.bka.caw);
      Vector3d var4 = new Vector3d((double)var1.xf() + 0.5, (double)var1.xg() + 0.5, (double)var1.xj() + 0.5);
      long var37 = (long)Float.floatToRawIntBits(aHu.bki.pn);
      var36[17] = var37;
      var37 = Double.doubleToRawLongBits(Math.toRadians((double)Float.intBitsToFloat((int)var36[17])));
      var36[7] = var37;
      Vector3d var8 = new Vector3d(-Math.sin(Double.longBitsToDouble(var36[7])), 0.0, Math.cos(Double.longBitsToDouble(var36[7])));
      var37 = Double.doubleToRawLongBits(var8.xh());
      var36[10] = var37;
      if (Double.longBitsToDouble(var36[10]) != 0.0) {
         var8 = new Vector3d(var8.x / Double.longBitsToDouble(var36[10]), 0.0, var8.z / Double.longBitsToDouble(var36[10]));
      }

      var37 = Double.doubleToRawLongBits(Math.toRadians((double)Float.intBitsToFloat((int)var36[17])));
      var36[8] = var37;
      var37 = Double.doubleToRawLongBits(Math.cos(Double.longBitsToDouble(var36[8])));
      var36[30] = var37;
      var37 = Double.doubleToRawLongBits(Double.longBitsToDouble(var36[30]) * 1.0);
      var36[22] = var37;
      int var10000 = Double.longBitsToDouble(var36[22]) < 0.0 ? 1 : 0;
      var37 = -8330392498241128853L;
      var36[19] = var37;
      var37 = var36[19] ^ ((long)var10000 ^ var36[19]) & 4294967295L;
      var36[19] = var37;
      Vector3d var18 = new Vector3d(var8.z, 0.0, -var8.x);
      var37 = Double.doubleToRawLongBits(var18.xh());
      var36[5] = var37;
      if (Double.longBitsToDouble(var36[5]) != 0.0) {
         var18 = new Vector3d(var18.x / Double.longBitsToDouble(var36[5]), 0.0, var18.z / Double.longBitsToDouble(var36[5]));
      }

      var37 = Double.doubleToRawLongBits(-0.49999999);
      var36[23] = var37;
      var35[20] = var4.e(var18.aj(-Double.longBitsToDouble(var36[23])));
      var35[20] = ((Vector3d)var35[20]).x(0.0, (Math.random() - 0.5) * 0.05, 0.0);
      var35[27] = this.a((Vector3d)var35[2], (Vector3d)var35[20]);
      var37 = (long)Float.floatToRawIntBits(this.aft);
      var36[21] = var37;
      var37 = (long)Float.floatToRawIntBits(this.afu);
      var36[14] = var37;
      var37 = (long)Float.floatToRawIntBits(this.c(Float.intBitsToFloat((int)var36[21]), ((float[])var35[27])[0], var2));
      var36[6] = var37;
      var37 = (long)Float.floatToRawIntBits(this.c(Float.intBitsToFloat((int)var36[14]), ((float[])var35[27])[1], var2));
      var36[12] = var37;
      this.aft = Float.intBitsToFloat((int)var36[6]);
      this.afu = Float.intBitsToFloat((int)var36[12]);
      bs.d(false);
      var37 = (long)Float.floatToRawIntBits(aHu.bki.pn);
      var36[25] = var37;
      var37 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var36[25])));
      var36[16] = var37;
      var37 = var36[19]
         ^ (
               (long)(
                        !(Math.abs(Float.intBitsToFloat((int)var36[16]) % 90.0F) <= 10.0F)
                              && !(Math.abs(Float.intBitsToFloat((int)var36[16]) % 90.0F) >= 80.0F)
                           ? 0
                           : 1
                     )
                     << 32
                  ^ var36[19]
            )
            & -4294967296L;
      var36[19] = var37;
      if (!aHu.aLB.ckL.RQ() && !aHu.aLB.ckN.RQ() && (!ait.enoughMovementForSprinting() || ait.speed() < 0.09 || (int)(var36[19] >>> 32) != 0)) {
         if ((ait.speed() < 0.21 || !aHu.bki.aO) && !aHu.aLB.ckO.RQ()) {
            bs.a(new Vector2f(this.aft - 30.0F, this.afu), 10.0, this.aiU.xq() ? cb.gH : cb.gG);
         } else if (ait.speed() < 0.3 && !aHu.aLB.ckO.RQ()) {
            bs.a(new Vector2f(this.aft - 45.0F, this.afu), 10.0, this.aiU.xq() ? cb.gH : cb.gG);
         }

         if (aHu.aLB.ckO.RQ() && this.e(SpeedModule.class).isEnabled()) {
            bs.a(new Vector2f(this.aft - 10.0F, this.afu), 10.0, this.aiU.xq() ? cb.gH : cb.gG);
         } else if (aHu.aLB.ckO.RQ()) {
            bs.a(new Vector2f(this.aft - 10.0F, this.afu), 10.0, this.aiU.xq() ? cb.gH : cb.gG);
         }
      }
   }

   public boolean fZ() {
      return !this.ajk.xq();
   }

   public float b(float var1, float var2, float var3) {
      long[] var8 = new long[3];
      long var9 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(var2 - var1));
      var8[1] = var9;
      if (Float.intBitsToFloat((int)var8[1]) > var3) {
         var9 = (long)Float.floatToRawIntBits(var3);
         var8[1] = var9;
      }

      if (Float.intBitsToFloat((int)var8[1]) < -var3) {
         var9 = (long)Float.floatToRawIntBits(-var3);
         var8[1] = var9;
      }

      return var1 + Float.intBitsToFloat((int)var8[1]);
   }

   public boolean ge() {
      return !this.aiZ.xq();
   }

   public boolean fU() {
      return !this.ajr.xq();
   }

   public boolean L(int var1) {
      return aiv.q(this.ajy.getX(), (double)(-var1) + this.ajy.getY(), this.ajy.getZ()).a((World)aHu.bkd, new net.minecraft.util.b(aHu.bki).hr(var1));
   }

   public boolean gd() {
      return !this.aiZ.xq();
   }

   @Override
   public void onEnable() {
      Object[] var6 = new Object[5];
      this.aft = aHu.bki.pn - 180.0F + (float)Integer.parseInt(this.ajs.xq().getName());
      this.afu = 90.0F;
      this.ajA = (float)((Math.random() - 0.5) * (Math.random() - 0.5) * 10.0);
      this.ajz = (float)((Math.random() - 0.5) * (Math.random() - 0.5) * 10.0);
      this.ajK = 0;
      this.OC = Math.floor(aHu.bki.gX);
      this.aba = null;
      this.ajw = null;
      if (this.ajh.xq()) {
         this.ajN = true;
      } else {
         this.ajN = false;
      }

      this.ajO = this.aje.xx().intValue();
      this.h(new Vector2f(this.aft, this.afu));
      this.ajB = -1;
      this.ajF = 0;
      this.ajC = 0;
      aHu.bki.cvk = false;
      Object var2 = this.aiM.xq();
      if (var2 instanceof Scaffold_WatchdogJumpMode) {
         var6[2] = (Scaffold_WatchdogJumpMode)var2;
         ((Scaffold_WatchdogJumpMode)var6[2]).ll().onEnable();
      }
   }

   public static float m(float var0) {
      if (var0 > 89.9F) {
         return 89.9F;
      } else {
         return var0 < -89.9F ? -89.9F : var0;
      }
   }

   public boolean fV() {
      return !this.aiJ.xq().getName().equals("Telly");
   }

   public boolean ej() {
      return !this.aiZ.xq();
   }

   public static void k(Event_fe var0) {
      if (var0.getPosY() < aHu.bki.gX - 2.0) {
      }
   }

   public float[] a(Vector3d var1, Vector3d var2) {
      long[] var15 = new long[11];
      long var16 = Double.doubleToRawLongBits(var2.x - var1.x);
      var15[3] = var16;
      var16 = Double.doubleToRawLongBits(var2.y - var1.y);
      var15[5] = var16;
      var16 = Double.doubleToRawLongBits(var2.z - var1.z);
      var15[10] = var16;
      var16 = Double.doubleToRawLongBits(
         Math.sqrt(
            Double.longBitsToDouble(var15[3]) * Double.longBitsToDouble(var15[3]) + Double.longBitsToDouble(var15[10]) * Double.longBitsToDouble(var15[10])
         )
      );
      var15[9] = var16;
      var16 = (long)Float.floatToRawIntBits((float)Math.toDegrees(Math.atan2(Double.longBitsToDouble(var15[10]), Double.longBitsToDouble(var15[3]))) - 90.0F);
      var15[2] = var16;
      var16 = (long)Float.floatToRawIntBits((float)(-Math.toDegrees(Math.atan2(Double.longBitsToDouble(var15[5]), Double.longBitsToDouble(var15[9])))));
      var15[1] = var16;
      var16 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var15[2])));
      var15[2] = var16;
      var16 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.I(Float.intBitsToFloat((int)var15[1]), -90.0F, 90.0F));
      var15[1] = var16;
      return new float[]{Float.intBitsToFloat((int)var15[2]), Float.intBitsToFloat((int)var15[1])};
   }

   public Vector3d a(net.minecraft.client.entity.c var1, float var2) {
      long[] var10 = new long[6];
      long var11 = Double.doubleToRawLongBits(var1.aTq + (var1.gW - var1.aTq) * (double)var2);
      var10[2] = var11;
      var11 = Double.doubleToRawLongBits(var1.aTr + (var1.gX - var1.aTr) * (double)var2 + (double)var1.getEyeHeight());
      var10[4] = var11;
      var11 = Double.doubleToRawLongBits(var1.aTs + (var1.gY - var1.aTs) * (double)var2);
      var10[1] = var11;
      return new Vector3d(Double.longBitsToDouble(var10[2]), Double.longBitsToDouble(var10[4]), Double.longBitsToDouble(var10[1]));
   }

   public void kQ() {
      this.c(true, true, true, true, true, true);
   }

   public void kW() {
      long[] var9 = new long[7];
      if (this.kT().equals("Telly")) {
         long var10 = (long)Float.floatToRawIntBits(aHu.bki.pn);
         var9[0] = var10;
         var10 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var9[0])));
         var9[5] = var10;
         int var10000 = !(Math.abs(Float.intBitsToFloat((int)var9[5]) % 90.0F) <= 10.0F) && !(Math.abs(Float.intBitsToFloat((int)var9[5]) % 90.0F) >= 80.0F)
            ? 0
            : 1;
         var10 = -4189133829687309045L;
         var9[2] = var10;
         var10 = var9[2] ^ ((long)var10000 << 32 ^ var9[2]) & -4294967296L;
         var9[2] = var10;
         if (aHu.bki.aO && ait.enoughMovementForSprinting()) {
         }
      }
   }

   public static String o0Oo000O0oO(int var0, String var1) {
      try {
      Object[] var30 = new Object[28];
      long[] var31 = new long[28];
      Object[] var10000 = Oooo0o0oo0;
      if (Oooo0o0oo0 == null) {
         var10000 = Oooo0o0oo0 = new Object[1];
         var30[26] = new byte[16];
         ((byte[])var30[26])[5] = 11;
         ((byte[])var30[26])[13] = -59;
         ((byte[])var30[26])[11] = 104;
         ((byte[])var30[26])[1] = -124;
         ((byte[])var30[26])[14] = 31;
         ((byte[])var30[26])[9] = -85;
         ((byte[])var30[26])[6] = -116;
         ((byte[])var30[26])[10] = 12;
         ((byte[])var30[26])[12] = -91;
         ((byte[])var30[26])[2] = 26;
         ((byte[])var30[26])[8] = 17;
         ((byte[])var30[26])[0] = -92;
         ((byte[])var30[26])[7] = 122;
         ((byte[])var30[26])[15] = 112;
         ((byte[])var30[26])[4] = -64;
         ((byte[])var30[26])[3] = 68;
         var10000[0] = (byte[])var30[26];
      }

      var30[24] = (byte[])var10000[0];
      if (_obf_54 == null) {
         var30[10] = new byte[32];
         ((byte[])var30[10])[19] = -112;
         ((byte[])var30[10])[23] = -70;
         ((byte[])var30[10])[6] = -15;
         ((byte[])var30[10])[24] = -83;
         ((byte[])var30[10])[10] = -51;
         ((byte[])var30[10])[22] = -2;
         ((byte[])var30[10])[16] = 62;
         ((byte[])var30[10])[15] = -25;
         ((byte[])var30[10])[31] = 8;
         ((byte[])var30[10])[12] = 11;
         ((byte[])var30[10])[26] = 57;
         ((byte[])var30[10])[20] = -89;
         ((byte[])var30[10])[4] = 6;
         ((byte[])var30[10])[25] = -29;
         ((byte[])var30[10])[28] = 43;
         ((byte[])var30[10])[0] = 42;
         ((byte[])var30[10])[29] = 84;
         ((byte[])var30[10])[7] = 31;
         ((byte[])var30[10])[5] = 50;
         ((byte[])var30[10])[30] = -23;
         ((byte[])var30[10])[18] = 34;
         ((byte[])var30[10])[21] = -56;
         ((byte[])var30[10])[3] = 122;
         ((byte[])var30[10])[11] = 23;
         ((byte[])var30[10])[9] = 53;
         ((byte[])var30[10])[1] = -76;
         ((byte[])var30[10])[14] = -42;
         ((byte[])var30[10])[8] = 41;
         ((byte[])var30[10])[2] = 5;
         ((byte[])var30[10])[17] = -67;
         ((byte[])var30[10])[27] = -97;
         ((byte[])var30[10])[13] = -33;
         var30[3] = new byte[((byte[])var30[24]).length + ((byte[])var30[10]).length];
         System.arraycopy((byte[])var30[24], 0, (byte[])var30[3], 0, ((byte[])var30[24]).length);
         System.arraycopy((byte[])var30[10], 0, (byte[])var30[3], ((byte[])var30[24]).length, ((byte[])var30[10]).length);
         String var39 = OOoo0oo0o0[1];
         if (OOoo0oo0o0[1] == null) {
            var30[6] = "鍭ꍭ据\ue36f㍰\ue378捲\uf376퍷荷獶\uf37a捺\uf37c⍽\ue382ꎃ鎃".toCharArray();
            long var32 = 0L;
            var31[25] = var32;

            while ((int)var31[25] < ((char[])var30[6]).length) {
               ((char[])var30[6])[(int)var31[25]] = (char)(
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
                                                                     ~(
                                                                        (char)(
                                                                           (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      ~(
                                                                                                         (char)(
                                                                                                            (char)(
                                                                                                                  ((char[])var30[6])[(int)var31[25]]
                                                                                                                     - (int)var31[25]
                                                                                                               )
                                                                                                               - 'לּ'
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   ^ 562
                                                                                             )
                                                                                             ^ (int)var31[25]
                                                                                       )
                                                                                       ^ (int)var31[25]
                                                                                 )
                                                                                 << 4
                                                                              | (char)(
                                                                                    (char)(
                                                                                          (char)(
                                                                                                (char)(
                                                                                                      ~(
                                                                                                         (char)(
                                                                                                            (char)(
                                                                                                                  ((char[])var30[6])[(int)var31[25]]
                                                                                                                     - (int)var31[25]
                                                                                                               )
                                                                                                               - 'לּ'
                                                                                                         )
                                                                                                      )
                                                                                                   )
                                                                                                   ^ 562
                                                                                             )
                                                                                             ^ (int)var31[25]
                                                                                       )
                                                                                       ^ (int)var31[25]
                                                                                 )
                                                                                 >>> '\f'
                                                                        )
                                                                     )
                                                                  )
                                                                  + 21789
                                                            )
                                                            ^ 1427
                                                      )
                                                      - 11978
                                                )
                                                ^ (int)var31[25]
                                          )
                                          - (int)var31[25]
                                    )
                                    + 15797
                              )
                              ^ (int)var31[25]
                        )
                     )
                  )
               );
               var32 = (long)((int)var31[25] + 1);
               var31[25] = var32;
            }

            var39 = OOoo0oo0o0[1] = new String((char[])var30[6]);
         }

         var30[5] = SecretKeyFactory.getInstance(var39);
         var30[7] = new byte[16];
         ((byte[])var30[7])[0] = -106;
         ((byte[])var30[7])[14] = -6;
         ((byte[])var30[7])[7] = 83;
         ((byte[])var30[7])[5] = -60;
         ((byte[])var30[7])[13] = 59;
         ((byte[])var30[7])[1] = 67;
         ((byte[])var30[7])[4] = 81;
         ((byte[])var30[7])[8] = 108;
         ((byte[])var30[7])[11] = -121;
         ((byte[])var30[7])[2] = -50;
         ((byte[])var30[7])[15] = 13;
         ((byte[])var30[7])[3] = -94;
         ((byte[])var30[7])[9] = -66;
         ((byte[])var30[7])[10] = 12;
         ((byte[])var30[7])[6] = 37;
         ((byte[])var30[7])[12] = -6;
         PBEKeySpec var7 = new PBEKeySpec(new String((byte[])var30[3], StandardCharsets.UTF_8).toCharArray(), (byte[])var30[7], 1, 256);
         var30[16] = ((SecretKeyFactory)var30[5]).generateSecret(var7).getEncoded();
         byte[] var10002 = (byte[])var30[16];
         String var10003 = OOoo0oo0o0[2];
         if (OOoo0oo0o0[2] == null) {
            var30[6] = "ꈕ體쎓".toCharArray();
            long var35 = 0L;
            var31[25] = var35;

            while ((int)var31[25] < ((char[])var30[6]).length) {
               ((char[])var30[6])[(int)var31[25]] = (char)(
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
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    << '\r'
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
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    >>> 3
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     ^ 2419
                                                               )
                                                            )
                                                         )
                                                         + (int)var31[25]
                                                   )
                                                   ^ (int)var31[25]
                                             )
                                             >>> '\b'
                                          | (char)(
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
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    << '\r'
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
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    >>> 3
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     ^ 2419
                                                               )
                                                            )
                                                         )
                                                         + (int)var31[25]
                                                   )
                                                   ^ (int)var31[25]
                                             )
                                             << '\b'
                                    )
                                    >>> 3
                                 | (char)(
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
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    << '\r'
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
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    >>> 3
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     ^ 2419
                                                               )
                                                            )
                                                         )
                                                         + (int)var31[25]
                                                   )
                                                   ^ (int)var31[25]
                                             )
                                             >>> '\b'
                                          | (char)(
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
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    << '\r'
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
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    >>> 3
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     ^ 2419
                                                               )
                                                            )
                                                         )
                                                         + (int)var31[25]
                                                   )
                                                   ^ (int)var31[25]
                                             )
                                             << '\b'
                                    )
                                    << '\r'
                           )
                           << '\n'
                        | (char)(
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
                                                                                             (char)(
                                                                                                   (char)(
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    << '\r'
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
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    >>> 3
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     ^ 2419
                                                               )
                                                            )
                                                         )
                                                         + (int)var31[25]
                                                   )
                                                   ^ (int)var31[25]
                                             )
                                             >>> '\b'
                                          | (char)(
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
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    << '\r'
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
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    >>> 3
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     ^ 2419
                                                               )
                                                            )
                                                         )
                                                         + (int)var31[25]
                                                   )
                                                   ^ (int)var31[25]
                                             )
                                             << '\b'
                                    )
                                    >>> 3
                                 | (char)(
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
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    << '\r'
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
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    >>> 3
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     ^ 2419
                                                               )
                                                            )
                                                         )
                                                         + (int)var31[25]
                                                   )
                                                   ^ (int)var31[25]
                                             )
                                             >>> '\b'
                                          | (char)(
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
                                                                                                         (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    << '\r'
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
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               >>> '\t'
                                                                                                            | (char)(
                                                                                                                  (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        >>> '\t'
                                                                                                                     | (char)(
                                                                                                                           (char)(
                                                                                                                                 (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       >>> 3
                                                                                                                                    | (char)(
                                                                                                                                          (char)(
                                                                                                                                                (char)(
                                                                                                                                                      ((char[])var30[6])[(int)var31[25]]
                                                                                                                                                         - 12722
                                                                                                                                                   )
                                                                                                                                                   ^ (int)var31[25]
                                                                                                                                             )
                                                                                                                                             - 10467
                                                                                                                                       )
                                                                                                                                       << '\r'
                                                                                                                              )
                                                                                                                              - '跳'
                                                                                                                        )
                                                                                                                        << 7
                                                                                                               )
                                                                                                               << 7
                                                                                                      )
                                                                                                      + (int)var31[25]
                                                                                                )
                                                                                                + 20920
                                                                                          )
                                                                                          ^ (int)var31[25]
                                                                                    )
                                                                                    >>> 3
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     ^ 2419
                                                               )
                                                            )
                                                         )
                                                         + (int)var31[25]
                                                   )
                                                   ^ (int)var31[25]
                                             )
                                             << '\b'
                                    )
                                    << '\r'
                           )
                           >>> 6
                  )
               );
               var35 = (long)((int)var31[25] + 1);
               var31[25] = var35;
            }

            var10003 = OOoo0oo0o0[2] = new String((char[])var30[6]);
         }

         SecretKeySpec var40 = new SecretKeySpec(var10002, var10003);
         _obf_54 = var40;
      }

      var30[13] = Base64.getDecoder().decode(var1);
      var30[15] = Arrays.copyOfRange((byte[])var30[13], 0, 16);
      var30[18] = Arrays.copyOfRange((byte[])var30[13], 16, ((byte[])var30[13]).length);
      String var41 = OOoo0oo0o0[3];
      if (OOoo0oo0o0[3] == null) {
         var30[6] = "䋏䋐䋟䌨䌽䌻䌻䌴䋔䋎䌷䋔䌧䋑䋡䋣䋠䋤䋘䋠".toCharArray();
         long var37 = 0L;
         var31[25] = var37;

         while ((int)var31[25] < ((char[])var30[6]).length) {
            ((char[])var30[6])[(int)var31[25]] = (char)(
               (char)(
                  -(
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
                                                                              (char)((char)((char)(~((char[])var30[6])[(int)var31[25]]) - '\uf0da') - '賟')
                                                                                 ^ (int)var31[25]
                                                                           )
                                                                           - (int)var31[25]
                                                                     )
                                                                     + (int)var31[25]
                                                               )
                                                               ^ '뙰'
                                                         )
                                                         ^ (int)var31[25]
                                                   )
                                                   - (int)var31[25]
                                             )
                                          )
                                       )
                                       - (int)var31[25]
                                 )
                                 ^ '襆'
                           )
                           - (int)var31[25]
                     )
                  )
               )
            );
            var37 = (long)((int)var31[25] + 1);
            var31[25] = var37;
         }

         var41 = OOoo0oo0o0[3] = new String((char[])var30[6]);
      }

      var30[9] = Cipher.getInstance(var41);
      ((Cipher)var30[9]).init(2, (SecretKey)_obf_54, new IvParameterSpec((byte[])var30[15]));
      var30[8] = ((Cipher)var30[9]).doFinal((byte[])var30[18]);
      return oOoo00Ooo0[var0] = new String((byte[])var30[8], StandardCharsets.UTF_8);
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   public boolean kS() {
      return this.aiL.xq().getName().equals("Strict");
   }

   public Vector3d b(net.minecraft.client.entity.c var1) {
      return new Vector3d(var1.gW, var1.gX + (double)var1.getEyeHeight(), var1.gY);
   }

   public Vector2f a(net.minecraft.util.b var1, net.minecraft.util.ao var2, float var3, boolean var4, float var5) {
      Object[] var20 = new Object[14];
      long[] var21 = new long[14];
      var20[3] = new float[]{0.0F, 1.5F, -1.5F, 3.0F, -3.0F, 4.5F, -4.5F};
      var20[7] = (float[])var20[3];
      int var10000 = ((float[])var20[7]).length;
      long var22 = 1732895541386995341L;
      var21[5] = var22;
      var22 = var21[5] ^ ((long)var10000 ^ var21[5]) & 4294967295L;
      var21[5] = var22;
      var22 = var21[5] ^ (0L ^ var21[5]) & -4294967296L;
      var21[5] = var22;

      while ((int)(var21[5] >>> 32) < (int)var21[5]) {
         var22 = (long)Float.floatToRawIntBits(((float[])var20[7])[(int)(var21[5] >>> 32)]);
         var21[12] = var22;
         var22 = (long)Float.floatToRawIntBits(m(var5 + Float.intBitsToFloat((int)var21[12])));
         var21[10] = var22;
         Vector2f var12 = new Vector2f(var3, Float.intBitsToFloat((int)var21[10]));
         byte var32 = (byte)(aep.a(var12, var2, var1, var4) ? 1 : 0);
         var22 = -6055277144955415518L;
         var21[0] = var22;
         var22 = var21[0] ^ ((long)var32 << 32 ^ var21[0]) & -4294967296L;
         var21[0] = var22;
         if ((int)(var21[0] >>> 32) == 0) {
            var20[4] = aep.c(var12, this.ajd.xq() ? 4.5 : 5.5);
            var22 = var21[0]
               ^ (
                     (long)(
                              (net.minecraft.util.ce)var20[4] != null
                                    && var1.equals(((net.minecraft.util.ce)var20[4]).dh())
                                    && ((net.minecraft.util.ce)var20[4]).dCL == var2
                                 ? 1
                                 : 0
                           )
                           << 32
                        ^ var21[0]
                  )
                  & -4294967296L;
            var21[0] = var22;
         }

         if ((int)(var21[0] >>> 32) != 0) {
            return var12;
         }

         var22 = var21[5] + 4294967296L;
         var21[5] = var22;
      }

      return null;
   }

   public boolean a(net.minecraft.network.play.client.k var1) {
      return !var1.yY().h(new Vector3d(-1.0, -1.0, -1.0)) && var1.lN() != null && var1.lN().bP() instanceof af;
   }

   public Vec3 la() {
      Object[] var3 = new Object[2];
      Vec3 var1 = new Vec3((double)this.abb.xf() + Math.random(), (double)this.abb.xg() + Math.random(), (double)this.abb.xj() + Math.random());
      var3[0] = aep.c(bs.fk, (double)aHu.bjS.Id());
      if (this.afs == null) {
         return var1;
      } else {
         switch (uj.akg[this.afs.vU().ordinal()]) {
            case 1:
               var1.dDY = (double)this.abb.xj();
               break;
            case 2:
               var1.dDW = (double)(this.abb.xf() + 1);
               break;
            case 3:
               var1.dDY = (double)(this.abb.xj() + 1);
               break;
            case 4:
               var1.dDW = (double)this.abb.xf();
               break;
            case 5:
               var1.dDX = (double)this.abb.xg();
               break;
            case 6:
               var1.dDX = (double)(this.abb.xg() + 1);
         }

         if ((net.minecraft.util.ce)var3[0] != null
            && ((net.minecraft.util.ce)var3[0]).dh() != null
            && ((net.minecraft.util.ce)var3[0]).dei != null
            && ((net.minecraft.util.ce)var3[0]).dh().equals(this.abb)
            && ((net.minecraft.util.ce)var3[0]).dCL == this.afs.vU()) {
            var1 = ((net.minecraft.util.ce)var3[0]).dei;
         }

         return var1;
      }
   }

   public void j(Event_ep var1) {
      this.kW();
      if (!Objects.equals(this.ajs.xq().getName(), "0") && !this.aiU.xq() && !this.aiM.xq().getName().equals("Watchdog Jump")) {
         ait.useDiagonalSpeed();
      }

      if (this.aiO.xq().getName().equals("Auto Jump") && aHu.bki.aO && ait.isMoving() && aHu.bki.gX == this.OC) {
         aHu.bki.jump();
      }
   }

   public boolean fS() {
      return !this.ajr.xq();
   }

   public boolean gi() {
      return !this.aiZ.xq();
   }

   @Override
   public void onDisable() {
      if (aHu.bki.aUE % 2 == 0) {
         this.ajx = false;
      }

      this.h(new Vector2f(aHu.bki.pn, aHu.bki.po));
      this.kQ();
      aHu.bki.cvk = false;
   }

   public void f(Event_eo var1) {
      long[] var11 = new long[8];
      if (!aHu.bki.aO) {
         long var12 = (long)Float.floatToRawIntBits(aHu.bki.pn);
         var11[4] = var12;
         var12 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var11[4])));
         var11[5] = var12;
         int var10000 = !(Math.abs(Float.intBitsToFloat((int)var11[5]) % 90.0F) <= 10.0F) && !(Math.abs(Float.intBitsToFloat((int)var11[5]) % 90.0F) >= 80.0F)
            ? 0
            : 1;
         var12 = -3670035791546323318L;
         var11[1] = var12;
         var12 = var11[1] ^ ((long)var10000 << 32 ^ var11[1]) & -4294967296L;
         var11[1] = var12;
         if ((int)(var11[1] >>> 32) != 0 && aHu.aLB.ckO.RQ() && this.aiZ.xq() && !aHu.bki.aO) {
            aHu.bki.setSprinting(false);
         }
      }
   }

   public void kU() {
      if (aHu.bki != null && this.aiZ.xq() && this.ajf.xq()) {
         if (aHu.bki.abP == 1 && this.ajM != aHu.bki.aUE) {
            this.ajL = 10;
            this.ajM = aHu.bki.aUE;
         }
      } else {
         this.ajL = 0;
         this.ajM = -1;
      }
   }

   public void m(Event_ek var1) {
      Object[] var54 = new Object[52];
      long[] var55 = new long[52];
      if (this.aiK.xq().getName().equals("Grim") && aHu.bki.aUE % 20 == 0) {
         int var10000 = ViaLoadingBase.getInstance().getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17)
               && !ViaLoadingBase.getInstance().getTargetVersion().newerThan(ProtocolVersion.v1_20_5)
            ? 1
            : 0;
         long var56 = -4402660224028932134L;
         var55[18] = var56;
         var56 = var55[18] ^ ((long)var10000 << 32 ^ var55[18]) & -4294967296L;
         var55[18] = var56;
         if ((int)(var55[18] >>> 32) == 0) {
            String var98 = ooOO0oOOOoOO;
            if (ooOO0oOOOoOO == null) {
               var98 = ooOO0oOOOoOO = "OnTick rotation only works correctly on versions 1.17-1.20.6. Please switch to a ve" + "rsion in that range.";
            }

            ChatUtil.b(var98);
         }
      }

      this.ajG = 0;

      while (this.ajG <= this.ajF) {
         Scaffold_RewoundTowerMode var99;
         label465: {
            Object var4 = this.aiN.xq();
            if (var4 instanceof Scaffold_RewoundTowerMode) {
               var54[51] = (Scaffold_RewoundTowerMode)var4;
               if (((Scaffold_RewoundTowerMode)var54[51]).gO()) {
                  var99 = (Scaffold_RewoundTowerMode)var54[51];
                  break label465;
               }
            }

            var99 = null;
         }

         Scaffold_RewoundTowerMode var2 = var99;
         int var100 = aHu.bki.ug < -0.1 && aHu.bki.tT > 3 ? 1 : 0;
         long var62 = -227891938085452990L;
         var55[28] = var62;
         var62 = var55[28] ^ ((long)var100 ^ var55[28]) & 4294967295L;
         var55[28] = var62;
         if (this.L(2)
            && this.L(3)
            && !this.e(SpeedModule.class).isEnabled()
            && !aHu.aLB.ckP.RQ()
            && !Objects.equals(rip.vantage.network.core.a.aLC().bX(), "")) {
            aHu.bki.cvk = this.aiV.xq();
         }

         this.c(false, false, true, true, false, false);
         if (this.aju.xq()) {
            this.ajy.setY(3.0);
         }

         if (var2 == null && this.aiT.xq().intValue() != 0 && ait.isMoving()) {
            double var58 = ait.direction(
               aHu.bki.pn, aHu.aLB.ckK.RQ() ? 1.0 : (aHu.aLB.ckM.RQ() ? -1.0 : 0.0), aHu.aLB.ckN.RQ() ? -1.0 : (aHu.aLB.ckL.RQ() ? 1.0 : 0.0)
            );
            var62 = Double.doubleToRawLongBits(0.0);
            var55[36] = var62;

            while (Double.longBitsToDouble(var55[36]) <= (double)this.aiT.xq().intValue()) {
               if (aiv.p(Double.longBitsToDouble(var55[36]), this.ajy.getY() - 0.5) instanceof BlockAir) {
                  this.ajy = this.ajy
                     .e(
                        new Vector3d(
                           (double)((int)(-Math.sin(var58) * (Double.longBitsToDouble(var55[36]) + 1.0))),
                           this.ajy.getY(),
                           (double)((int)(Math.cos(var58) * (Double.longBitsToDouble(var55[36]) + 1.0)))
                        )
                     );
                  break;
               }

               var62 = Double.doubleToRawLongBits(Double.longBitsToDouble(var55[36]) + 1.0);
               var55[36] = var62;
            }
         }

         float var59 = aHu.bki.pn;
         var62 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(var59));
         var55[9] = var62;
         var62 = Double.doubleToRawLongBits(net.minecraft.util.bt.aM(Math.toDegrees(Math.atan2(aHu.bki.uh, aHu.bki.uf)) - 90.0));
         var55[36] = var62;
         if (Math.abs(Float.intBitsToFloat((int)var55[9]) - this.aft) < 100.0F) {
         }

         int var101 = !(Math.abs(Float.intBitsToFloat((int)var55[9]) % 90.0F) <= 10.0F) && !(Math.abs(Float.intBitsToFloat((int)var55[9]) % 90.0F) >= 80.0F)
            ? 0
            : 1;
         var62 = 3898224126044502859L;
         var55[44] = var62;
         var62 = var55[44] ^ ((long)var101 << 32 ^ var55[44]) & -4294967296L;
         var55[44] = var62;
         var62 = Double.doubleToRawLongBits(net.minecraft.util.bt.aM(Math.toDegrees(ait.direction())));
         var55[7] = var62;
         if (this.aiM.xq().getName().equals("Watchdog Jump") && (Math.abs(Double.longBitsToDouble(var55[36]) - (double)this.aft) > 85.0 || aHu.bki.cuV < 2)) {
            var62 = (long)Float.floatToRawIntBits(aHu.bki.pn);
            var55[6] = var62;
            float var12 = net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var55[6]));
            var62 = (long)(!(Math.abs(var12 % 90.0F) <= 10.0F) && !(Math.abs(var12 % 90.0F) >= 80.0F) ? 0 : 1);
            var55[26] = var62;
            if ((
                  !this.e(ScaffoldModule.class).aiO.xq().getName().equals("On")
                     || !aHu.bki.a(net.minecraft.potion.a.djM)
                     || aHu.bki.cuV <= 4
                     || (int)var55[26] == 0
               )
               && this.e(SpeedModule.class).isEnabled()) {
            }

            if (aHu.bki.cuV > 1) {
               if (aHu.bki.abP < 43 && !aHu.aLB.ckO.RQ() && !aHu.aLB.ckO.RS()) {
                  ait.stop();
               }

               bs.d(false);
               if (aHu.bki.cuV <= 10) {
                  bs.a(
                     new Vector2f((float)((double)aHu.bki.pn - 99.99999999999999 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)),
                     10.0,
                     cb.gG
                  );
               } else {
                  var62 = (long)Float.floatToRawIntBits(aHu.bki.pn);
                  var55[17] = var62;
                  var62 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var55[17])));
                  var55[49] = var62;
                  var62 = (long)(
                     !(Math.abs(Float.intBitsToFloat((int)var55[49]) % 90.0F) <= 10.0F) && !(Math.abs(Float.intBitsToFloat((int)var55[49]) % 90.0F) >= 80.0F)
                        ? 0
                        : 1
                  );
                  var55[37] = var62;
                  if ((int)var55[37] == 0) {
                     aHu.bki.uf *= 0.9895;
                     aHu.bki.uh *= 0.9895;
                  }

                  var62 = (long)Float.floatToRawIntBits((int)var55[37] != 0 ? 100.0F : 140.0F);
                  var55[45] = var62;
                  if (aHu.aLB.ckN.RQ() && aHu.aLB.ckK.RQ() && (int)var55[37] != 0) {
                     bs.d(false);
                     bs.a(
                        new Vector2f(
                           (float)((double)Float.intBitsToFloat((int)var55[17]) - 99.99999999999999 + (Math.random() - 0.5) * 3.0),
                           85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  } else if (aHu.aLB.ckN.RQ() && aHu.aLB.ckK.RQ()) {
                     bs.d(false);
                     bs.a(
                        new Vector2f(
                           (float)((double)Float.intBitsToFloat((int)var55[17]) - 69.99999999999999 + (Math.random() - 0.5) * 3.0),
                           85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  }

                  if (aHu.aLB.ckL.RQ() && aHu.aLB.ckK.RQ() && (int)var55[37] == 0) {
                     bs.d(false);
                     bs.a(
                        new Vector2f(
                           (float)((double)Float.intBitsToFloat((int)var55[17]) - 150.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  } else if (aHu.aLB.ckL.RQ() && aHu.aLB.ckK.RQ() && (int)var55[37] != 0) {
                     bs.d(false);
                     bs.a(
                        new Vector2f(
                           (float)((double)Float.intBitsToFloat((int)var55[17]) - 160.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  }

                  if (!aHu.aLB.ckN.RQ() || !aHu.aLB.ckL.RQ()) {
                     bs.a(
                        new Vector2f(
                           (float)(
                              (double)Float.intBitsToFloat((int)var55[17])
                                 - ((double)Float.intBitsToFloat((int)var55[45]) - 1.0E-14)
                                 + (Math.random() - 0.5) * 3.0
                           ),
                           85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  }

                  if (aHu.aLB.ckN.RQ() && !aHu.aLB.ckK.RQ()) {
                     bs.d(false);
                     bs.a(
                        new Vector2f(
                           (float)((double)Float.intBitsToFloat((int)var55[17]) - 140.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  }

                  if (aHu.aLB.ckL.RQ() && !aHu.aLB.ckK.RQ()) {
                     bs.d(false);
                     bs.a(
                        new Vector2f(
                           (float)((double)Float.intBitsToFloat((int)var55[17]) + 9.99999999999999 + (Math.random() - 0.5) * 3.0),
                           85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  }

                  if (aHu.aLB.ckL.RQ() && aHu.aLB.ckM.RQ()) {
                     if (this.e(SpeedModule.class).isEnabled()) {
                        aHu.bki.uf *= 0.9895;
                        aHu.bki.uh *= 0.9895;
                     }

                     bs.d(false);
                     bs.a(
                        new Vector2f(
                           (float)((double)Float.intBitsToFloat((int)var55[17]) + 190.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  }

                  if (aHu.aLB.ckN.RQ() && aHu.aLB.ckK.RQ() && (int)var55[37] == 0) {
                     bs.d(false);
                     bs.a(
                        new Vector2f(
                           (float)((double)Float.intBitsToFloat((int)var55[17]) + 140.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                        ),
                        2.0,
                        cb.gG
                     );
                  }
               }
            } else if (ait.isMoving() || ait.speed() > 0.0) {
               var62 = (long)Float.floatToRawIntBits(aHu.bki.pn);
               var55[17] = var62;
               var62 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var55[17])));
               var55[49] = var62;
               bs.d(false);
               var62 = (long)(
                  !(Math.abs(Float.intBitsToFloat((int)var55[49]) % 90.0F) <= 10.0F) && !(Math.abs(Float.intBitsToFloat((int)var55[49]) % 90.0F) >= 80.0F)
                     ? 0
                     : 1
               );
               var55[37] = var62;
               if ((int)var55[37] != 0) {
                  var62 = (long)Float.floatToRawIntBits(100.0F);
                  var55[45] = var62;
               } else if (aHu.bki.aUE % 2 == 0 && this.e(SpeedModule.class).isEnabled() && this.aiX.xq()) {
                  var62 = (long)Float.floatToRawIntBits(147.0F);
                  var55[45] = var62;
               } else if (this.e(SpeedModule.class).isEnabled() && this.aiX.xq()) {
                  var62 = (long)Float.floatToRawIntBits(117.0F);
                  var55[45] = var62;
               } else {
                  var62 = (long)Float.floatToRawIntBits(140.0F);
                  var55[45] = var62;
               }

               if (aHu.aLB.ckN.RQ() && aHu.aLB.ckK.RQ() && (int)var55[37] != 0) {
                  bs.d(false);
                  bs.a(
                     new Vector2f(
                        (float)((double)Float.intBitsToFloat((int)var55[17]) - 99.99999999999999 + (Math.random() - 0.5) * 3.0),
                        85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               } else if (aHu.aLB.ckN.RQ() && aHu.aLB.ckK.RQ()) {
                  bs.d(false);
                  bs.a(
                     new Vector2f(
                        (float)((double)Float.intBitsToFloat((int)var55[17]) - 69.99999999999999 + (Math.random() - 0.5) * 3.0),
                        85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               }

               if (aHu.aLB.ckL.RQ() && aHu.aLB.ckK.RQ() && (int)var55[37] == 0) {
                  bs.d(false);
                  bs.a(
                     new Vector2f(
                        (float)((double)Float.intBitsToFloat((int)var55[17]) - 150.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               } else if (aHu.aLB.ckL.RQ() && aHu.aLB.ckK.RQ()) {
                  bs.d(false);
                  bs.a(
                     new Vector2f(
                        (float)((double)Float.intBitsToFloat((int)var55[17]) - 160.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               }

               if (!aHu.aLB.ckN.RQ() || !aHu.aLB.ckL.RQ()) {
                  bs.a(
                     new Vector2f(
                        (float)(
                           (double)Float.intBitsToFloat((int)var55[17])
                              - ((double)Float.intBitsToFloat((int)var55[45]) - 1.0E-14)
                              + (Math.random() - 0.5) * 3.0
                        ),
                        85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               }

               if (aHu.aLB.ckN.RQ() && !aHu.aLB.ckK.RQ()) {
                  bs.d(false);
                  bs.a(
                     new Vector2f(
                        (float)((double)Float.intBitsToFloat((int)var55[17]) - 140.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               }

               if (aHu.aLB.ckL.RQ() && !aHu.aLB.ckK.RQ()) {
                  bs.d(false);
                  bs.a(
                     new Vector2f(
                        (float)((double)Float.intBitsToFloat((int)var55[17]) + 9.99999999999999 + (Math.random() - 0.5) * 3.0),
                        85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               }

               if (aHu.aLB.ckL.RQ() && aHu.aLB.ckM.RQ()) {
                  bs.d(false);
                  bs.a(
                     new Vector2f(
                        (float)((double)Float.intBitsToFloat((int)var55[17]) + 190.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               }

               if (aHu.aLB.ckN.RQ() && aHu.aLB.ckK.RQ() && (int)var55[37] == 0) {
                  bs.d(false);
                  bs.a(
                     new Vector2f(
                        (float)((double)Float.intBitsToFloat((int)var55[17]) + 140.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)
                     ),
                     2.0,
                     cb.gG
                  );
               }
            }
         }

         if (this.aiM.xq().getName().equals("Watchdog Jump") && !ait.isMoving() && aHu.aLB.ckO.RQ()) {
            bs.d(false);
            bs.a(new Vector2f((float)((double)aHu.bki.pn - 150.0 + (Math.random() - 0.5) * 3.0), 85.0F + (float)(Math.random() * 1.0)), 10.0, cb.gG);
         }

         if (this.aiM.xq().getName().equals("Watchdog Jump") && aHu.bki.a(net.minecraft.potion.a.djM) && aHu.aLB.ckP.RQ()) {
            aHu.bki.uf *= 0.75;
            aHu.bki.uh *= 0.75;
         }

         int var102 = (!this.aiO.xq().getName().equals("Off") || this.e(SpeedModule.class).isEnabled()) && !aHu.aLB.ckO.RQ() && ait.isMoving() ? 1 : 0;
         var62 = 3851721306971956212L;
         var55[14] = var62;
         var62 = var55[14] ^ ((long)var102 << 32 ^ var55[14]) & -4294967296L;
         var55[14] = var62;
         String var103 = this.aiM.xq().getName();
         String var10001 = o0OO00OOO0OO;
         if (o0OO00OOO0OO == null) {
            var10001 = o0OO00OOO0OO = "Watchdog " + "Predictio" + "n";
         }

         if (!var103.equals(var10001) || SprintModule.Eq || !aHu.bki.aO || aHu.bki.cuV < 3 || SprintModule.Em == 12) {
            bu var104 = this.d(bu.class);
            bu.b(aiy.wr(), this.ajq.xq());
         }

         Vec3 var60 = var2 == null ? null : var2.ln();
         if (var2 != null) {
            this.afv = var60 == null ? 0 : this.afv + 1;
         } else if (aHu.aLB.ckO.RQ() && !ait.isMoving() && !this.e(SpeedModule.class).isEnabled()) {
            if (!this.L(1) || (int)(var55[14] >>> 32) != 0 && (!this.L(2) || !this.L(3))) {
               this.afv = 0;
            } else {
               this.afv++;
            }
         } else {
            if ((int)(var55[14] >>> 32) != 0) {
               var62 = this.kZ() ? 1L : 0L;
               var55[26] = var62;
            } else {
               var62 = (long)(!this.K(1) || (int)(var55[14] >>> 32) != 0 && !this.kZ() ? 0 : 1);
               var55[26] = var62;
            }

            if ((int)var55[26] != 0) {
               this.afv++;
            } else {
               this.afv = 0;
            }
         }

         this.ajJ = aHu.bki.tT >= 2 && !(Math.random() > 0.3) ? 1 : 0;
         if (!this.aiY.xq()) {
            var62 = (long)((int)var55[28] != 0 ? 0 : (int)ahr.l((double)this.aiR.xq().intValue(), (double)this.aiR.xC().intValue()));
            var55[26] = var62;
            this.ajH = !bb.a(false, true, false, false, true) && this.afv > (int)var55[26];
         } else {
            this.ajH = !bb.a(false, true, false, false, true) && this.afv > this.ajJ;
         }

         if (bb.a(false, true, false, false, true)) {
         }

         var62 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(aHu.bki.pn));
         var55[26] = var62;
         var62 = var55[44]
            ^ (
                  (long)(
                        !(Math.abs(Float.intBitsToFloat((int)var55[26]) % 90.0F) <= 10.0F)
                              && !(Math.abs(Float.intBitsToFloat((int)var55[26]) % 90.0F) >= 80.0F)
                           ? 0
                           : 1
                     )
                     ^ var55[44]
               )
               & 4294967295L;
         var55[44] = var62;
         Scaffold_WatchdogMode.bj++;
         if (aHu.bki.gX % 1.0 != 0.0) {
            Scaffold_WatchdogMode.bj = 0;
         }

         if (this.ajG == 0) {
            this.kR();
         }

         if (aHu.aLB.ckP.RQ()) {
            this.ajF = 0;
         }

         if (aHu.aLB.ckP.RQ()
            && Scaffold_WatchdogMode.bj >= 6
            && (int)var55[44] != 0
            && this.aiP.xq().getName().equals("Watchdog")
            && (!aHu.aLB.ckP.RS() || aHu.bki.aUE % 3 != 1)) {
            this.ajF = 0;
            this.ajy = new Vector3d(0.0, 0.0, 0.0);
            aHu.bki.cvk = false;
            this.ajy.setY(-1.0);
         }

         this.aba = var2 == null
            ? aiv.a(this.ajy.getX(), this.ajy.getY(), this.ajy.getZ(), (int)(var55[14] >>> 32) != 0 ? (int)Math.floor(this.OC) + (int)this.ajy.getY() : null)
            : var60;
         if (this.aba == null) {
            return;
         }

         var54[49] = aiv.a(this.aba, this.ajy.getY() < 0.0);
         var62 = 0L;
         var55[37] = var62;
         if ((int)var55[28] != 0 && (aip)var54[49] != null && ((aip)var54[49]).vU() != net.minecraft.util.ao.dzH) {
            var54[45] = aiv.a(this.aba, false);
            if ((aip)var54[45] != null && ((aip)var54[45]).vU() == net.minecraft.util.ao.dzH) {
               var54[49] = (aip)var54[45];
            }
         }

         if ((aip)var54[49] != null) {
            this.afs = (aip)var54[49];
            this.ajw = (aip)var54[49];
         } else {
            var54[49] = aiv.a(this.aba, !(this.ajy.getY() < 0.0));
            if ((aip)var54[49] != null) {
               this.afs = (aip)var54[49];
               this.ajw = (aip)var54[49];
            } else {
               if (this.ajw == null) {
                  this.afs = null;
                  return;
               }

               this.afs = this.ajw;
               var62 = 1L;
               var55[37] = var62;
            }
         }

         var54[45] = this.afs != null ? this.afs : this.ajw;
         var62 = var55[14] ^ ((long)(aHu.aLB.ckP.RQ() ? 1 : 0) ^ var55[14]) & 4294967295L;
         var55[14] = var62;
         var62 = var55[28] ^ ((long)((aip)var54[45] != null && ((aip)var54[45]).vU().atx().atB() ? 1 : 0) << 32 ^ var55[28]) & -4294967296L;
         var55[28] = var62;
         if ((int)var55[14] != 0 && (int)(var55[28] >>> 32) != 0 && this.aiP.xq().getName().equals("Watchdog")) {
            this.ajF = 0;
            if ((aip)var54[45] != null && this.a(((aip)var54[45]).vU())) {
               this.ajH = false;
               this.afv = 0;
            }
         }

         net.minecraft.util.b var20 = new net.minecraft.util.b(this.aba.dDW, this.aba.dDX, this.aba.dDY);
         var54[21] = this.afs != null ? this.afs : this.ajw;
         if ((aip)var54[21] == null) {
            return;
         }

         this.abb = var20.ai(((aip)var54[21]).vV().dDW, ((aip)var54[21]).vV().dDX, ((aip)var54[21]).vV().dDY);
         if (this.abb != null && ((aip)var54[21]).vU() != null) {
            if (!this.aiM.xq().getName().equals("Watchdog Jump") || !this.aiW.xq() || !ait.isMoving() && aHu.aLB.ckO.RQ()) {
               this.kl();
            } else {
               var54[43] = this.abb;
               var62 = (long)Float.floatToRawIntBits(12.0F);
               var55[11] = var62;
               this.a((net.minecraft.util.b)var54[43], Float.intBitsToFloat((int)var55[11]));
            }

            if (this.aba != null && this.afs != null && this.abb != null) {
               bu var105 = this.d(bu.class);
               if (bu.bO() != null) {
                  bu var106 = this.d(bu.class);
                  if (bu.bO().bP() instanceof af) {
                     bu var107 = this.d(bu.class);
                     var54[43] = bu.bO();
                     if (((ItemStack)var54[43]).daq <= 0) {
                        String var108 = oOOO0OOOOOOO;
                        if (oOOO0OOOOOOO == null) {
                           var108 = oOOO0OOOOOOO = "RealStackSize is les" + "s than or equal to 0";
                        }

                        ChatUtil.c(var108);
                     }

                     if (((ItemStack)var54[43]).bP() instanceof af && ((ItemStack)var54[43]).daq > 0 && this.afs != null) {
                        int var109 = !aep.a(this.afs.vU(), this.abb, this.aiL.xq().getName().equals("Strict"))
                              && !this.aiL.xq().getName().equals("Off")
                              && ((int)var55[37] == 0 || (int)(var55[14] >>> 32) == 0 || !aHu.bki.aO)
                              && ((int)var55[28] == 0 || !this.ajv.xq())
                              && (!this.aiK.xq().getName().equals("Grim") || !aep.a(new Vector2f(this.aft, this.afu), this.afs.vU(), this.abb, false))
                           ? 0
                           : 1;
                        var62 = -4766474886520520075L;
                        var55[5] = var62;
                        var62 = var55[5] ^ ((long)var109 << 32 ^ var55[5]) & -4294967296L;
                        var55[5] = var62;
                        if (this.ajH && (int)(var55[5] >>> 32) != 0) {
                           if (!bb.a(false, false, false, true, false)) {
                           }

                           this.lb();
                           this.afv = 0;
                           if (!akf) {
                              bu var110 = this.d(bu.class);
                              if (bu.bO() == null) {
                                 throw new AssertionError();
                              }
                           }

                           bu var111 = this.d(bu.class);
                           if (bu.bO() != null) {
                              bu var112 = this.d(bu.class);
                              if (bu.bO().dap == 0) {
                                 ItemStack[] var113 = aHu.bki.cLn.cMS;
                                 bu var114 = this.d(bu.class);
                                 var113[bu.bQ()] = null;
                              }
                           }
                        } else if (Math.random() > 0.3
                           && aHu.bkA != null
                           && aHu.bkA.dCK != null
                           && Optional.ofNullable(aHu.bkA.dh()).map(this::r).orElse(false)
                           && this.abb != null
                           && aHu.bkA.dCL == net.minecraft.util.ao.dzH
                           && this.aiL.xq().getName().equals("Strict")
                           && !(aiv.q(0.0, -1.0, 0.0) instanceof BlockAir)) {
                           aHu.BA();
                        }
                     }

                     this.kX();
                     this.ajG++;
                     continue;
                  }
               }

               return;
            }

            return;
         }

         return;
      }
   }

   public boolean fR() {
      return !this.ajr.xq();
   }

   public void k(ej var1) {
      if (this.e(FlightModule.class).isEnabled()) {
      }

      this.ajy = new Vector3d(0.0, 0.0, 0.0);
      if (this.aba != null && this.afs != null && this.abb != null) {
         aHu.bki.cLV.aX();
         if (this.aiS.xq().floatValue() != 1.0F) {
            aHu.bka.dDF = this.aiS.xq().floatValue();
         }
      }
   }

   public void kl() {
      Object[] var59 = new Object[58];
      long[] var60 = new long[58];
      long var61 = 6772574984354640523L;
      var60[23] = var61;
      var61 = var60[23] ^ ((long)0 ^ var60[23]) & 4294967295L;
      var60[23] = var61;
      int var10000 = Integer.parseInt(String.valueOf(this.ajs.xq().getName()));
      var61 = -1790531481030607171L;
      var60[39] = var61;
      var61 = var60[39] ^ ((long)var10000 ^ var60[39]) & 4294967295L;
      var60[39] = var61;
      var61 = Double.doubleToRawLongBits(this.aiQ.xq().doubleValue());
      var60[25] = var61;
      var61 = Double.doubleToRawLongBits(this.aiQ.xC().doubleValue());
      var60[30] = var61;
      var61 = (long)Float.floatToRawIntBits((float)ahr.l(Double.longBitsToDouble(var60[25]), Double.longBitsToDouble(var60[30])));
      var60[55] = var61;
      var59[1] = this.aiU.xq() ? cb.gH : cb.gG;
      var59[15] = this.afs != null ? this.afs : this.ajw;
      if ((aip)var59[15] != null) {
         var59[14] = this.kT();
         var61 = -3683562957819190582L;
         var60[26] = var61;
         var61 = var60[26] ^ ((long)-1 ^ var60[26]) & 4294967295L;
         var60[26] = var61;
         switch (((String)var59[14]).hashCode()) {
            case -2126575899:
               if (((String)var59[14]).equals("Godbridge")) {
                  var61 = var60[26] ^ (5L ^ var60[26]) & 4294967295L;
                  var60[26] = var61;
               }
               break;
            case -1955878649:
               if (((String)var59[14]).equals("Normal")) {
                  var61 = var60[26] ^ (0L ^ var60[26]) & 4294967295L;
                  var60[26] = var61;
               }
               break;
            case 2581482:
               if (((String)var59[14]).equals("Snap")) {
                  var61 = var60[26] ^ (2L ^ var60[26]) & 4294967295L;
                  var60[26] = var61;
               }
               break;
            case 66715108:
               if (((String)var59[14]).equals("Eagle")) {
                  var61 = var60[26] ^ (3L ^ var60[26]) & 4294967295L;
                  var60[26] = var61;
               }
               break;
            case 80691912:
               if (((String)var59[14]).equals("Telly")) {
                  var61 = var60[26] ^ (4L ^ var60[26]) & 4294967295L;
                  var60[26] = var61;
               }
               break;
            case 145919859:
               if (((String)var59[14]).equals("Breesily")) {
                  var61 = var60[26] ^ (1L ^ var60[26]) & 4294967295L;
                  var60[26] = var61;
               }
         }

         switch ((int)var60[26]) {
            case 0:
               aHu.bkr.al(1.0F);
               if (this.ajH && !aHu.aLB.ckV.RQ() && (aip)var59[15] != null && (aHu.bkA.dCL != ((aip)var59[15]).vU() || !aHu.bkA.dh().equals(this.abb))) {
                  this.D((int)var60[39]);
               }
               break;
            case 1:
               if (this.ajH && (aip)var59[15] != null) {
                  if (((aip)var59[15]).vU() == net.minecraft.util.ao.dzH) {
                     this.afu = 90.0F;
                  } else {
                     var61 = Double.doubleToRawLongBits(
                        (double)((float)(Math.toDegrees(Math.atan2(((aip)var59[15]).vV().dDY, ((aip)var59[15]).vV().dDW)) % 360.0) - 90.0F)
                     );
                     var60[10] = var61;
                     var61 = Double.doubleToRawLongBits(80.0);
                     var60[27] = var61;
                     this.aft = (float)Double.longBitsToDouble(var60[10]) + this.ajz;
                     this.afu = (float)Double.longBitsToDouble(var60[27]) + this.ajA;
                  }
               } else if (Math.random() > 0.99 || this.afu % 90.0F == 0.0F) {
                  this.ajz = (float)(Math.random() - 0.5);
                  this.ajA = (float)(Math.random() - 0.5);
               }

               if (aHu.aLB.ckK.RQ() && !aHu.aLB.ckO.RQ()) {
                  var61 = Double.doubleToRawLongBits(0.0);
                  var60[10] = var61;
                  var61 = Double.doubleToRawLongBits(0.0);
                  var60[27] = var61;
                  switch (uj.akg[aHu.bki.Vc().ordinal()]) {
                     case 1:
                        var61 = Double.doubleToRawLongBits(aHu.bki.gW - Math.floor(aHu.bki.gW));
                        var60[10] = var61;
                        var61 = Double.doubleToRawLongBits(aHu.bki.uh);
                        var60[27] = var61;
                        break;
                     case 2:
                        var61 = Double.doubleToRawLongBits(aHu.bki.gY - Math.floor(aHu.bki.gY));
                        var60[10] = var61;
                        var61 = Double.doubleToRawLongBits(aHu.bki.uf);
                        var60[27] = var61;
                        break;
                     case 3:
                        var61 = Double.doubleToRawLongBits(1.0 - (aHu.bki.gW - Math.floor(aHu.bki.gW)));
                        var60[10] = var61;
                        var61 = Double.doubleToRawLongBits(aHu.bki.uh);
                        var60[27] = var61;
                        break;
                     case 4:
                        var61 = Double.doubleToRawLongBits(1.0 - (aHu.bki.gY - Math.floor(aHu.bki.gY)));
                        var60[10] = var61;
                        var61 = Double.doubleToRawLongBits(aHu.bki.uf);
                        var60[27] = var61;
                        break;
                     default:
                        var61 = Double.doubleToRawLongBits(Math.random());
                        var60[42] = var61;
                        ChatUtil.b("Unknown " + Double.longBitsToDouble(var60[42]));
                  }

                  var61 = Double.doubleToRawLongBits(Math.abs(Double.longBitsToDouble(var60[27])));
                  var60[27] = var61;
                  if (!(Double.longBitsToDouble(var60[27]) < 0.086)
                     || !(Math.abs(Double.longBitsToDouble(var60[10]) - 0.5) < 0.4)
                     || this.aiR.xC().intValue() > (1227134610 << 23 | 1227134610 >>> 9) * -21 * 1762037865) {
                     if (Double.longBitsToDouble(var60[10]) < 0.5 + (Math.random() - 0.5) / 10.0) {
                        aHu.aLB.ckL.az(false);
                        aHu.aLB.ckN.az(true);
                        aHu.aLB.ckN.az(true);
                     } else {
                        aHu.aLB.ckN.az(false);
                        aHu.aLB.ckL.az(true);
                     }
                  }
               }
               break;
            case 2:
               this.D((int)var60[39]);
               if ((aip)var59[15] != null
                  && (this.afv <= 0 || aep.a(bs.fk, ((aip)var59[15]).vU(), this.abb, this.aiL.xq().getName().equals("Strict")) || aHu.bki.cuV < 2 && aHu.bki.aO)
                  )
                {
                  this.aft = (float)Math.toDegrees(ait.direction(aHu.bki.pn, (double)this.jp, (double)this.jq)) - (float)((int)var60[39]);
               }
               break;
            case 3:
               var61 = (long)Float.floatToRawIntBits((aHu.bki.pn + 1.0E7F) % 360.0F);
               var60[10] = var61;
               var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[10]) - 180.0F - Float.intBitsToFloat((int)var60[10]) % 90.0F + 45.0F);
               var60[38] = var61;
               var61 = (long)Float.floatToRawIntBits(78.0F);
               var60[27] = var61;
               var61 = var60[23]
                  ^ (
                        (long)(
                                 Math.min(
                                          Math.abs(Float.intBitsToFloat((int)var60[10]) % 90.0F),
                                          Math.abs(90.0F - Float.intBitsToFloat((int)var60[10])) % 90.0F
                                       )
                                       < Math.min(
                                          Math.abs(Float.intBitsToFloat((int)var60[10]) + 45.0F) % 90.0F,
                                          Math.abs(90.0F - (Float.intBitsToFloat((int)var60[10]) + 45.0F)) % 90.0F
                                       )
                                    ? 1
                                    : 0
                              )
                              << 32
                           ^ var60[23]
                     )
                     & -4294967296L;
               var60[23] = var61;
               if ((int)(var60[23] >>> 32) != 0
                  && aep.c(new Vector2f(Float.intBitsToFloat((int)var60[38]) + 90.0F, Float.intBitsToFloat((int)var60[27])), 3.0).dCK
                     == net.minecraft.util.cf.dCO
                  && aep.c(new Vector2f(Float.intBitsToFloat((int)var60[38]), Float.intBitsToFloat((int)var60[27])), 3.0).dCK != net.minecraft.util.cf.dCO) {
                  var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[38]) + 90.0F);
                  var60[38] = var61;
               }

               var59[1] = cb.gH;
               if (Math.random() > (aHu.bki.aO ? 0.5 : 0.2)) {
                  bu var122 = this.d(bu.class);
                  if (bu.bO().bP() instanceof af) {
                     aHu.BA();
                  }
               }

               aHu.bki.bnP.jr = aHu.bki.bnB.bIo;
               if (aHu.bki.tT >= 4 && ait.isMoving()) {
                  aHu.aLB.ckP.az(true);
               }

               if (aHu.bki.cuV == 1) {
                  aHu.aLB.ckP.az(false);
               }

               if ((int)(var60[23] >>> 32) == 0) {
                  var61 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var60[38]) + 90.0F);
                  var60[38] = var61;
               }

               this.aft = Float.intBitsToFloat((int)var60[38]) + this.ajz / 2.0F;
               this.afu = Float.intBitsToFloat((int)var60[27]) + this.ajA / 2.0F;
               break;
            case 4:
               if (this.ajG == 0 && this.aiZ.xq()) {
                  this.ajK++;
                  var61 = (long)Float.floatToRawIntBits(aHu.bki.pn);
                  var60[51] = var61;
                  var61 = (long)Float.floatToRawIntBits(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var60[51])));
                  var60[17] = var61;
                  bs.d(false);
                  var61 = (long)(
                     !(Math.abs(Float.intBitsToFloat((int)var60[17]) % 90.0F) <= 10.0F) && !(Math.abs(Float.intBitsToFloat((int)var60[17]) % 90.0F) >= 80.0F)
                        ? 0
                        : 1
                  );
                  var60[54] = var61;
                  if (aHu.bki.aO && aHu.bki.cuV == 1) {
                     this.ajO = this.aje.xx().intValue();
                  }

                  var61 = (long)(aHu.bki.aO && ait.enoughMovementForSprinting() && aHu.bki.cuV == this.ajO - 0 && this.ajO > 0 ? 1 : 0);
                  var60[21] = var61;
                  if ((int)var60[21] != 0) {
                     var61 = (long)Float.floatToRawIntBits((float)Math.toDegrees(ait.direction()));
                     var60[0] = var61;
                     var61 = (long)Float.floatToRawIntBits((float)(85.0 + Math.random() * 0.5));
                     var60[24] = var61;
                     this.aft = Float.intBitsToFloat((int)var60[0]);
                     this.afu = Float.intBitsToFloat((int)var60[24]);
                     var59[13] = hackclient.rise.ajj.m(new Vector2f(this.aft, this.afu));
                     bs.a((Vector2f)var59[13], 180.0, cb.gH);
                     var61 = var60[23] ^ (1L ^ var60[23]) & 4294967295L;
                     var60[23] = var61;
                     this.ajN = true;
                  } else {
                     var61 = var60[26]
                        ^ (
                              (long)(
                                       !aHu.bki.aO
                                             || !ait.enoughMovementForSprinting()
                                             || this.ajb.xq() && aHu.aLB.ckO.RQ() && (int)var60[54] == 0
                                             || !aHu.aLB.ckO.RQ() && aHu.bki.cuV > 1 && this.ajK > 3
                                          ? 0
                                          : 1
                                    )
                                    << 32
                                 ^ var60[26]
                           )
                           & -4294967296L;
                     var60[26] = var61;
                     if ((int)(var60[26] >>> 32) != 0) {
                        var59[24] = this.a(this.abb, (aip)var59[15], 360.0F, 0.0F, 90.0F, -45);
                        this.aft = ((Vector2f)var59[24]).x;
                        this.afu = (float)((double)((Vector2f)var59[24]).y + Math.random() * 0.5);
                        var59[13] = hackclient.rise.ajj.m(new Vector2f(this.aft, this.afu));
                        bs.a((Vector2f)var59[13], 10.0, cb.gH);
                        var61 = var60[23] ^ (1L ^ var60[23]) & 4294967295L;
                        var60[23] = var61;
                        this.ajN = true;
                     } else {
                        var61 = var60[39]
                           ^ ((long)((aip)var59[15] != null && !aep.a(bs.fk, ((aip)var59[15]).vU(), this.abb, this.kS()) ? 1 : 0) << 32 ^ var60[39])
                              & -4294967296L;
                        var60[39] = var61;
                        var10000 = aHu.bki.aO && !aHu.aLB.ckO.RQ() ? 1 : 0;
                        var61 = 2995221113593710516L;
                        var60[53] = var61;
                        var61 = var60[53] ^ ((long)var10000 ^ var60[53]) & 4294967295L;
                        var60[53] = var61;
                        if (((int)(var60[39] >>> 32) != 0 || (int)var60[53] != 0 || this.ajK <= 5 || (aip)var59[15] == null) && (aip)var59[15] != null) {
                           var59[19] = this.a(
                              this.abb,
                              (aip)var59[15],
                              (int)(var60[39] >>> 32) != 0 ? this.kS() : false,
                              (float)((double)this.aft + Math.random() * 0.5),
                              (float)((double)this.afu + Math.random() * 0.5),
                              45.0F
                           );
                           var61 = var60[53] ^ ((long)(this.ajN && this.ajh.xq() && !aHu.bki.aO ? 1 : 0) << 32 ^ var60[53]) & -4294967296L;
                           var60[53] = var61;
                           if (this.ajj.xq()) {
                              var61 = var60[53] ^ ((long)((int)(var60[53] >>> 32) != 0 && aHu.aLB.ckO.RQ() ? 1 : 0) << 32 ^ var60[53]) & -4294967296L;
                              var60[53] = var61;
                           }

                           if ((int)(var60[53] >>> 32) != 0) {
                              var61 = (long)Float.floatToRawIntBits(this.aji.xq().floatValue());
                              var60[57] = var61;
                              var61 = (long)Float.floatToRawIntBits(this.aji.xC().floatValue());
                              var60[34] = var61;
                              this.ajN = false;
                           } else {
                              var61 = (long)Float.floatToRawIntBits(this.ajg.xq().floatValue());
                              var60[57] = var61;
                              var61 = (long)Float.floatToRawIntBits(this.ajg.xC().floatValue());
                              var60[34] = var61;
                           }

                           this.aft = this.b(
                              this.aft,
                              ((Vector2f)var59[19]).x,
                              (float)ahr.l((double)Float.intBitsToFloat((int)var60[57]), (double)Float.intBitsToFloat((int)var60[34]))
                           );
                           this.afu = this.b(
                              this.afu,
                              ((Vector2f)var59[19]).y,
                              (float)ahr.l((double)Float.intBitsToFloat((int)var60[57]), (double)Float.intBitsToFloat((int)var60[34]))
                           );
                        }
                     }
                  }

                  if (!this.ajc.xq()) {
                     if ((aHu.bki.ae >= 10 || aHu.bki.tT <= 6 || !(Math.hypot(aHu.bki.cvP, aHu.bki.cvR) > 0.2) || !(Math.random() > 0.5))
                        && ait.enoughMovementForSprinting()
                        && (!(ait.speed() < 0.15) || aHu.aLB.ckO.RQ())
                        && !aHu.bki.cvm
                        && (this.ajK >= 15 || aHu.bki.tT <= 8 || aHu.aLB.ckO.RQ())
                        && (aHu.bki.tT <= 11 || !(Math.random() > 0.5))) {
                        this.aiL.cs("Normal");
                     } else {
                        this.aiL.cs("Off");
                     }
                  }
               } else if (this.ajG == 0 && this.aiY.xq()) {
                  var61 = (long)aHu.bki.tT;
                  var60[51] = var61;
                  if ((int)var60[51] == 1 || (int)var60[51] == 0) {
                     aHu.BA();
                  }

                  if ((int)var60[51] >= 0 && aHu.bki.tT <= (this.aiO.xq().getName().equals("Off") ? 7 : 10) && (!aHu.bki.aO || !aHu.aLB.ckO.RQ())) {
                     if ((aip)var59[15] != null && !aep.a(bs.fk, ((aip)var59[15]).vU(), this.abb, this.aiL.xq().getName().equals("Strict"))) {
                        this.D(45);
                     }
                  } else {
                     this.D(Integer.parseInt(String.valueOf(this.ajs.xq().getName())));
                     this.aft = aHu.bki.pn;
                  }

                  if (aHu.bki.tT <= 0 && aHu.bki.cuV < 2 || aHu.bki.aO && aHu.aLB.ckO.RQ() && aHu.bki.cuV < 2) {
                     this.ajH = false;
                  }
               } else if (this.ajG == 0) {
                  var61 = (long)aHu.bki.tT;
                  var60[51] = var61;
                  if ((int)var60[51] == 2 || (int)var60[51] == 0) {
                     aHu.BA();
                  }

                  if ((int)var60[51] < 3 || aHu.bki.tT > (this.aiO.xq().getName().equals("Off") ? 7 : 10)) {
                     this.D(Integer.parseInt(String.valueOf(this.ajs.xq().getName())));
                     this.aft = aHu.bki.pn;
                  } else if ((aip)var59[15] != null && !aep.a(bs.fk, ((aip)var59[15]).vU(), this.abb, this.aiL.xq().getName().equals("Strict"))) {
                     this.D(0);
                  }

                  if (aHu.bki.tT <= 3) {
                     this.ajH = false;
                  }
               }
               break;
            case 5:
               bu var120 = this.d(bu.class);
               if (bu.bP() instanceof af && this.ajH) {
                  aHu.BA();
               }

               this.aft = aHu.bki.pn - aHu.bki.pn % 90.0F - 180.0F + (float)(45 * (aHu.bki.pn > 0.0F ? 1 : -1));
               this.afu = 76.4F;
               var59[1] = cb.gI;
               var61 = Double.doubleToRawLongBits(0.15);
               var60[51] = var61;
               var61 = (long)(
                  !(Math.abs(aHu.bki.gW % 1.0) > 1.0 - Double.longBitsToDouble(var60[51]))
                        && !(Math.abs(aHu.bki.gW % 1.0) < Double.longBitsToDouble(var60[51]))
                     ? 0
                     : 1
               );
               var60[54] = var61;
               var61 = (long)(
                  !(Math.abs(aHu.bki.gY % 1.0) > 1.0 - Double.longBitsToDouble(var60[51]))
                        && !(Math.abs(aHu.bki.gY % 1.0) < Double.longBitsToDouble(var60[51]))
                     ? 0
                     : 1
               );
               var60[21] = var61;
               aHu.aLB.ckN.az((int)var60[54] != 0 && (int)var60[21] != 0 || Keyboard.isKeyDown(aHu.aLB.ckL.cO()));
               aHu.aLB.ckM.az(Keyboard.isKeyDown(aHu.aLB.ckK.cO()));
               aHu.aLB.ckK.az(Keyboard.isKeyDown(aHu.aLB.ckM.cO()));
               aHu.aLB.ckL.az(Keyboard.isKeyDown(aHu.aLB.ckN.cO()));
               this.ajI++;
               if (Math.abs(net.minecraft.util.bt.aM((double)(this.aft - bs.fn.getX()))) > 10.0) {
                  this.ajI = (int)(Math.random() * 4.0);
                  this.ajz = (float)(Math.random() - 0.5) / 10.0F;
                  this.ajA = (float)(Math.random() - 0.5) / 10.0F;
               }

               if (Math.random() > 0.99) {
                  this.ajz = (float)(Math.random() - 0.5) / 10.0F;
                  this.ajA = (float)(Math.random() - 0.5) / 10.0F;
               }

               if (this.ajI <= 10) {
                  aHu.aLB.ckP.az(true);
               } else if (this.ajI == 11) {
                  aHu.aLB.ckP.az(false);
               }

               this.aft = this.aft + this.ajz;
               this.afu = this.afu + this.ajA;
         }

         if (!this.aiK.xq().getName().equals("Grim")
            && Float.intBitsToFloat((int)var60[55]) != 0.0F
            && this.abb != null
            && (this.afs != null || this.ajw != null)) {
            String var123 = this.aiM.xq().getName();
            String var10001 = o00O000OO00O;
            if (o00O000OO00O == null) {
               var10001 = o00O000OO00O = "Watchdog Predicti" + "on";
            }

            if (!var123.equals(var10001) || !aHu.bki.aO) {
               bs.a(new Vector2f(this.aft, this.afu), (double)Float.intBitsToFloat((int)var60[55]), (cb)var59[1]);
            }
         }
      }
   }

   public boolean fT() {
      return !this.ajr.xq();
   }

   public boolean gf() {
      return !this.aiZ.xq();
   }

   public void h(Vector2f var1) {
      this.ajP = false;
      this.ajS = var1.x;
      this.ajT = var1.y;
      this.ajQ = var1.x;
      this.ajR = var1.y;
   }

   public void lb() {
      Object[] var9 = new Object[8];
      long[] var10 = new long[8];
      if (this.ajE > 3) {
         String var17 = oO0O0O0OOO0O;
         if (oO0O0O0OOO0O == null) {
            var17 = oO0O0O0OOO0O = "Pause is greate" + "r than 3";
         }

         ChatUtil.c(var17);
      } else if (this.afs != null) {
         byte var10000 = (byte)(this.aiK.xq().getName().equals("Grim") ? 1 : 0);
         long var11 = 3246497708617937120L;
         var10[6] = var11;
         var11 = var10[6] ^ ((long)var10000 << 32 ^ var10[6]) & -4294967296L;
         var10[6] = var11;
         var9[7] = this.la();
         if ((int)(var10[6] >>> 32) != 0) {
            var11 = (long)Float.floatToRawIntBits(aHu.bki.pn + net.minecraft.util.bt.bN(this.aft - aHu.bki.pn));
            var10[1] = var11;
            ahu.m(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, Float.intBitsToFloat((int)var10[1]), this.afu, aHu.bki.aO));
            net.minecraft.client.multiplayer.d var15 = aHu.bjS;
            net.minecraft.client.entity.c var10001 = aHu.bki;
            net.minecraft.client.multiplayer.j var10002 = aHu.bkd;
            bu var10003 = this.d(bu.class);
            if (var15.a(var10001, var10002, bu.bO(), this.abb, this.afs.vU(), (Vec3)var9[7])) {
               ahu.m(new net.minecraft.network.play.client.m());
            }

            ahu.m(
               new net.minecraft.network.play.client.h(
                  aHu.bki.gW,
                  aHu.bki.gX,
                  aHu.bki.gY,
                  (float)((double)aHu.bki.pn + Math.random() * 0.03),
                  (float)Math.clamp((double)aHu.bki.po - Math.random(), -90.0, 90.0),
                  aHu.bki.aO
               )
            );
         } else if (this.aiL.xq().getName().equals("Strict")) {
            aHu.BA();
         } else {
            net.minecraft.client.multiplayer.d var16 = aHu.bjS;
            net.minecraft.client.entity.c var18 = aHu.bki;
            net.minecraft.client.multiplayer.j var19 = aHu.bkd;
            bu var20 = this.d(bu.class);
            if (var16.a(var18, var19, bu.bO(), this.abb, this.afs.vU(), (Vec3)var9[7])) {
               ahu.m(new net.minecraft.network.play.client.m());
            }
         }
      }
   }

   public boolean K(int var1) {
      return aHu.bki
         .bes
         .L(new net.minecraft.util.b(net.minecraft.util.bt.aI(aHu.bki.gW), net.minecraft.util.bt.aI(aHu.bki.gX) - var1, net.minecraft.util.bt.aI(aHu.bki.gY)))
         .dg()
         .a(
            aHu.bki.bes,
            new net.minecraft.util.b(net.minecraft.util.bt.aI(aHu.bki.gW), net.minecraft.util.bt.aI(aHu.bki.gX) - var1, net.minecraft.util.bt.aI(aHu.bki.gY))
         );
   }

   public Vector2f a(net.minecraft.util.b var1, aip var2, boolean var3, float var4, float var5, float var6) {
      Object[] var27 = new Object[20];
      long[] var28 = new long[20];
      if (var2 == null) {
         return new Vector2f(var4, var5);
      } else {
         var27[6] = var2.vU();
         long var29 = (long)Float.floatToRawIntBits(aHu.bki.pn);
         var28[1] = var29;
         var29 = (long)Float.floatToRawIntBits((float)Math.toDegrees(ait.direction()));
         var28[3] = var29;
         ArrayList var10 = new ArrayList();
         var10.add(this.l(Float.intBitsToFloat((int)var28[1]) + var6));
         var10.add(this.l(Float.intBitsToFloat((int)var28[1]) + 45.0F + var6));
         var10.add(this.l(Float.intBitsToFloat((int)var28[1]) - 45.0F + var6));
         var10.add(this.l(Float.intBitsToFloat((int)var28[3]) + var6));
         ArrayList var11 = new ArrayList();
         Iterator var12 = var10.iterator();

         while (var12.hasNext()) {
            var29 = (long)Float.floatToRawIntBits((Float)var12.next());
            var28[12] = var29;
            var29 = 8342404621955915013L;
            var28[15] = var29;
            var29 = var28[15] ^ ((long)0 << 32 ^ var28[15]) & -4294967296L;
            var28[15] = var29;
            var27[16] = var11.iterator();

            while (((Iterator)var27[16]).hasNext()) {
               var29 = (long)Float.floatToRawIntBits((Float)((Iterator)var27[16]).next());
               var28[18] = var29;
               if (Math.abs(net.minecraft.util.bt.bN(Float.intBitsToFloat((int)var28[12]) - Float.intBitsToFloat((int)var28[18]))) < 0.1F) {
                  var29 = var28[15] ^ (4294967296L ^ var28[15]) & -4294967296L;
                  var28[15] = var29;
                  break;
               }
            }

            if ((int)(var28[15] >>> 32) == 0) {
               var11.add(Float.intBitsToFloat((int)var28[12]));
            }
         }

         Vector2f var31 = null;
         var29 = (long)Float.floatToRawIntBits(Float.MAX_VALUE);
         var28[12] = var29;
         var27[2] = var11.iterator();

         while (((Iterator)var27[2]).hasNext()) {
            var29 = (long)Float.floatToRawIntBits((Float)((Iterator)var27[2]).next());
            var28[16] = var29;
            var27[18] = this.a(var1, (net.minecraft.util.ao)var27[6], Float.intBitsToFloat((int)var28[16]), var3);
            if ((Vector2f)var27[18] != null) {
               var29 = (long)Float.floatToRawIntBits(Math.abs(net.minecraft.util.bt.bN(((Vector2f)var27[18]).x - var4)));
               var28[17] = var29;
               var29 = (long)Float.floatToRawIntBits(Math.abs(((Vector2f)var27[18]).y - var5));
               var28[14] = var29;
               var29 = (long)Float.floatToRawIntBits(
                  Float.intBitsToFloat((int)var28[17]) * Float.intBitsToFloat((int)var28[17])
                     + Float.intBitsToFloat((int)var28[14]) * Float.intBitsToFloat((int)var28[14])
               );
               var28[8] = var29;
               var29 = (long)Float.floatToRawIntBits(Math.abs(net.minecraft.util.bt.bN(((Vector2f)var27[18]).x - this.l(((Vector2f)var27[18]).x))));
               var28[13] = var29;
               var29 = (long)Float.floatToRawIntBits(Math.abs(net.minecraft.util.bt.bN(((Vector2f)var27[18]).x - Float.intBitsToFloat((int)var28[1]))));
               var28[0] = var29;
               var29 = (long)Float.floatToRawIntBits(
                  Float.intBitsToFloat((int)var28[8]) + Float.intBitsToFloat((int)var28[13]) * 0.001F + Float.intBitsToFloat((int)var28[0]) * 5.0E-4F
               );
               var28[8] = var29;
               if (Float.intBitsToFloat((int)var28[8]) < Float.intBitsToFloat((int)var28[12])) {
                  var29 = (long)Float.floatToRawIntBits(Float.intBitsToFloat((int)var28[8]));
                  var28[12] = var29;
                  var31 = (Vector2f)var27[18];
               }
            }
         }

         return var31 != null
            ? var31
            : hackclient.rise.ajj.a(new Vector3d((double)var1.xf(), (double)var1.xg(), (double)var1.xj()), (net.minecraft.util.ao)var27[6]);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}
