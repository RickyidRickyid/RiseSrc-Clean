package hackclient.rise;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.minecraft.block.BlockSlime;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.ah;
import net.minecraft.network.play.server.ai;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.other.test.name"},
   description = "module.other.test.description",
   category = Category.MOVEMENT
)
public final class TestModule extends gj {
   private final ArrayList<Integer> aaE = new ArrayList<>();
   private final ArrayList<Double> aaF = new ArrayList<>();
   private final ArrayList<Float> aaG = new ArrayList<>();
   private final ArrayList<Packet<?>> aaH = new ArrayList<>();
   private final ArrayList<Packet<?>> aaI = new ArrayList<>();
   private int ui;
   private int Ok;
   private boolean Eq;
   private boolean Oj;
   private boolean yb;
   private double aaJ;
   private double aaK;
   private double HA;
   private double HB;
   private double HC;
   private float aaL;
   private float aaM;
   private Vec3 aaN;
   private Vec3 aaO;
   private Vec3 aaP;
   private Entity jN;
   private Packet<?> aaQ;
   private net.minecraft.client.entity.b aaR;
   private final List<Packet<?>> aaS = new ArrayList<>();
   private final ConcurrentLinkedQueue<ahv> aaT = new ConcurrentLinkedQueue<>();
   private final rip.vantage.commons.util.time.a aaU = new rip.vantage.commons.util.time.a();
   private double aaV;
   private double cl;
   private double xw;
   private double y;
   private double at;
   private double au;
   private double av;
   private int FZ;
   private int aaW;
   public static boolean zI;
   public static boolean aaX;
   private net.minecraft.util.b aaY;
   private final DecimalFormat aaZ = new DecimalFormat("0.0");
   private Vec3 aba;
   private net.minecraft.util.b abb;
   private final DragValue abc = new DragValue("Position", this, new Vector2d(255.0, 255.0));
   public Vec3 LA = new Vec3(0.0, 0.0, 0.0);
   private final StringValue abd = new StringValue("Run If () ->", this, "onGround");
   private final CurveValue abe = new CurveValue("Test Curve", this);
   private final ArrayList<Entity> abf = new ArrayList<>();
   private final ArrayList<Vector3d> abg = new ArrayList<>();
   private World jH;
   private boolean NU;
   private double NV;
   private boolean abh;
   Executor abi = Executors.newFixedThreadPool(1);
   aid abj;
   net.minecraft.client.entity.c abk;
   aej<net.minecraft.util.b> abl = new aej<>(2);
   private final HashMap<Double, HashMap<Integer, net.minecraft.util.cw<Double, Boolean>>> abm = new HashMap<>();
   private Runnable abn;
   private Runnable abo;
   List<Vector2d> abp = new ArrayList<>();
   Vector2d abq = null;
   @EventLink
   public final dk<Event_fs> abr = var1 -> this.abh = true;
   @EventLink(
      cH = 0
   )
   public final dk<Event_fi> abs = var1 -> {
      this.abh = true;
      if (var1.ds() instanceof ah var2) {
         for (ai var4 : var2.ahN()) {
            for (net.minecraft.entity.ai.attributes.a var6 : var4.ahQ()) {
               if (var6.Ya().equals(aHu.bki.UX())) {
                  ChatUtil.c("s");
               }
            }
         }
      }
   };
   @EventLink
   public final dk<Event_fj> abt = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_fe> abu = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_et> abv = var1 -> this.abh = true;
   @EventLink
   public final dk<ft> abw = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_fu> abx = var1 -> this.abh = true;
   private HashMap<Integer, Integer> aby = new HashMap<>();
   public static double abz;
   @EventLink
   public final dk<Event_ek> abA = var1 -> {
      this.abh = true;
      aHu.aLB.ckP.az(aiv.q(0.0, ait.predictedMotion(aHu.bki.ug), 0.0) instanceof BlockSlime && aHu.bki.ug < -0.1);
   };
   @EventLink
   public final dk<Event_eq> abB = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_er> abC = var1 -> {
      this.Ok++;
      this.abh = true;
   };
   @EventLink
   public final dk<fh> abD = var1 -> {
      this.abb = null;
      this.abh = true;
   };
   @EventLink
   public final dk<ej> abE = var1 -> {
      this.abh = true;
      if (aHu.bki.tT == 0) {
         var1.setPosY(aHu.bki.gX - 0.01);
      }
   };
   @EventLink
   public final dk<Event_du> abF = var1 -> this.abq = null;
   @EventLink
   public final dk<Event_ds> abG = var1 -> {
      int var2 = var1.cL();
      int var3 = var1.cM();
      var var4 = new ArrayList<>(this.abp);
      var4.sort(
         (var2x, var3x) -> (int)(
               tb.acq.a(var2x.getX() - (double)var2, var2x.getY() - (double)var3) - tb.acq.a(var3x.getX() - (double)var2, var3x.getY() - (double)var3)
            )
      );
      this.abq = (Vector2d)var4.stream().findFirst().get();
   };
   @EventLink
   public final dk<Event_dr> abH = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_eh> abI = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_ff> abJ = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_ep> abK = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_ei> abL = var1 -> this.abh = true;
   public final dk<Event_ee> abM = var1 -> this.abh = true;
   @EventLink
   public final dk<Event_ea> abN = var1 -> this.abh = true;

   @Override
   public void onDisable() {
      double var1 = 0.0;

      for (double var4 : this.aaF) {
         var1 += var4;
      }

      var1 /= (double)this.aaF.size();
      this.abh = true;
      aHu.aLB.ckP.az(Keyboard.isKeyDown(aHu.aLB.ckP.cO()));
      aHu.aLB.ckO.az(Keyboard.isKeyDown(aHu.aLB.ckO.cO()));
      aHu.aLB.ckN.az(Keyboard.isKeyDown(aHu.aLB.ckN.cO()));
      aHu.aLB.ckL.az(Keyboard.isKeyDown(aHu.aLB.ckL.cO()));
   }

   @Override
   public void onEnable() {
      this.aaF.clear();
      this.abh = true;
      this.Eq = false;
      this.abb = null;
      this.abl.clear();
      this.ui = 0;
      this.Ok = 0;
      this.abp.clear();
      this.abp.add(new Vector2d(100.0, 500.0));
      this.abp.add(new Vector2d(200.0, 100.0));
      this.abp.add(new Vector2d(600.0, 100.0));
      this.abp.add(new Vector2d(700.0, 500.0));
   }

   private void g(List<Vector2d> var1) {
      for (Vector2d var3 : var1) {
         RenderUtil.c(var3.x, var3.y, 3.0, this.sj().sk());
      }

      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GL11.glLineWidth(2.0F);
      GL11.glBegin(3);

      for (float var4 = 0.0F; (double)var4 <= 1.0; var4 += 0.01F) {
         Vector2d var5 = this.a(var4, var1);
         GL11.glVertex2f((float)var5.x, (float)var5.y);
      }

      GL11.glEnd();
      GL11.glDisable(3042);
      GL11.glDisable(2848);
      RenderUtil.e(Color.WHITE);
   }

   private Vector2d a(float var1, List<Vector2d> var2) {
      float var3 = 1.0F - var1;
      float var4 = (float)(
         Math.pow((double)var3, 3.0) * ((Vector2d)var2.get(0)).x
            + 3.0 * Math.pow((double)var3, 2.0) * (double)var1 * ((Vector2d)var2.get(1)).x
            + (double)(3.0F * var3) * Math.pow((double)var1, 2.0) * ((Vector2d)var2.get(2)).x
            + Math.pow((double)var1, 3.0) * ((Vector2d)var2.get(3)).x
      );
      float var5 = (float)(
         Math.pow((double)var3, 3.0) * ((Vector2d)var2.get(0)).y
            + 3.0 * Math.pow((double)var3, 2.0) * (double)var1 * ((Vector2d)var2.get(1)).y
            + (double)(3.0F * var3) * Math.pow((double)var1, 2.0) * ((Vector2d)var2.get(2)).y
            + Math.pow((double)var1, 3.0) * ((Vector2d)var2.get(3)).y
      );
      return new Vector2d((double)var4, (double)var5);
   }

   public void run() {
      if (aHu.aLB.ckP.RQ()) {
         this.aby.clear();
      }

      if (aep.c(bs.fk, 15.0).dCK == net.minecraft.util.cf.dCP) {
         this.aaL = aHu.bki.pn;
         this.aaM = aHu.bki.po;
      } else {
         double var1 = Math.hypot((double)(aHu.bki.pn - this.aaL), (double)(aHu.bki.po - this.aaM));
         int var3 = (int)Math.round(var1);
         this.aby.putIfAbsent(var3, 1);
         this.aby.put(var3, this.aby.get(var3) + 1);
         ChatUtil.b("Outputted");
         this.aby.forEach((var0, var1x) -> System.out.println(var1x + "\t" + var0));
         this.aaL = aHu.bki.pn;
         this.aaM = aHu.bki.po;
      }
   }
}
