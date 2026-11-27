package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Generated;

@gm(
   aliases = {"module.render.interface.name"},
   description = "module.render.interface.description",
   category = Category.RENDER,
   autoEnabled = true
)
public final class InterfaceModule extends gj {
   private final BooleanModeValue ark = new xq(this, "Mode", this);
   private final BooleanModeValue arl = new xr(this, "Modules to Show", this);
   public BooleanValue arm = new BooleanValue("Suffix", this, true);
   public BooleanValue arn = new BooleanValue("Lowercase", this, false);
   public BooleanValue aro = new BooleanValue("Remove Spaces", this, false);
   public BooleanValue arp = new BooleanValue("Shaders", this, false);
   public BooleanValue arq = new BooleanValue("Toggle Notifications", this, false);
   private final NumberValue arr = new NumberValue("Blur Radius", this, 12, 1, 30, 1);
   private final NumberValue ars = new NumberValue("Blur Compression", this, 3.0, 1.0, 10.0, 0.1);
   private final NumberValue art = new NumberValue("Bloom Radius", this, 14, 1, 30, 1);
   private final NumberValue aru = new NumberValue("Bloom Compression", this, 2.0, 1.0, 10.0, 0.1);
   private final NumberValue arv = new NumberValue("Background Alpha", this, 110, 0, 255, 1);
   private final NumberValue arw = new NumberValue("Rounding Radius", this, 5, 0, 20, 0.5);
   private List<zx> arx = new ArrayList<>();
   private List<zx> ary = new ArrayList<>();
   private BooleanModeValue arz = new xs(this, "Information Type", this);
   private final rip.vantage.commons.util.time.a arA = new rip.vantage.commons.util.time.a();
   private final rip.vantage.commons.util.time.a arB = new rip.vantage.commons.util.time.a();
   public agm arC = gc.ku.a(20, ge.kH);
   public float arD = 12.0F;
   public float arE;
   @EventLink
   public final dk<fh> arF = var1 -> this.mh();
   @EventLink
   public final dk<ChatInputEvent> arG = var1 -> this.mh();
   @EventLink
   public final dk<ModuleToggleEvent> arH = var1 -> {
      if (this.arq.xq()) {
         cg.a("Toggled", "Toggled " + var1.dm().getName() + " " + (var1.dm().isEnabled() ? "on" : "off"), 900);
      }
   };
   rip.vantage.commons.util.time.a arI = new rip.vantage.commons.util.time.a();
   @EventLink
   public final dk<Event_ek> arJ = var1 -> aQf.execute(() -> {
         aef.c(new Color(0, 0, 0, this.arp.xq() ? this.mo() : 150));
         if (this.arI.T(15000L)) {
            this.mj();
            this.arI.aX();
         }

         this.arB.aX();

         for (zx var2 : this.ary) {
            if (var2.awt != 0.0F) {
               for (Value var4 : var2.dm().getValues()) {
                  if (var4 instanceof BooleanModeValue var5) {
                     String var6 = var5.xq().getName();
                     if ("Bloxd".equalsIgnoreCase(var6)) {
                        var2.an("Blocks");
                     } else {
                        var2.an(var6);
                     }
                     break;
                  }

                  var2.an("");
               }
            }
         }

         this.mi();
      });
   @EventLink
   public final dk<ft> arK = var1 -> {
      for (zx var3 : this.arx) {
         float var4 = this.ark.xq().getName().equals("Classic") ? 10.0F : 100.0F;
         if (var3.dm().isEnabled()) {
            var3.awt = Math.min(var3.awt + (float)this.arA.aLy() / var4, 10.0F);
         } else {
            var3.awt = Math.max(var3.awt - (float)this.arA.aLy() / var4, 0.0F);
         }
      }

      float var8 = (float)var1.dz().getScaledWidth();
      Vector2f var9 = new Vector2f(0.0F, 0.0F);

      for (zx var5 : this.ary) {
         if (var5.awt != 0.0F) {
            var5.aws = new Vector2d((double)(var8 - var5.of() - var5.og()), (double)var9.getY());
            if (!var5.dm().isEnabled() && var5.awt < 10.0F) {
               var5.aws = new Vector2d((double)(var8 + var5.of() + var5.og()), (double)var9.getY());
            } else {
               var9.setY(var9.getY() + this.arD);
            }

            float var6 = this.arE;
            float var7 = this.arE;
            var5.aws.x -= (double)var6;
            var5.aws.y += (double)var7;
            if (!(Math.abs(var5.oc().getX() - var5.aws.x) > 0.5) && !(Math.abs(var5.oc().getY() - var5.aws.y) > 0.5) && (var5.awt == 0.0F || var5.awt == 10.0F)
               )
             {
               var5.atb = var5.aws;
            } else {
               var5.atb.x = ahr.n(var5.atb.x, var5.aws.x, (double)(0.015F * (float)this.arA.aLy()));
               var5.atb.y = ahr.n(var5.atb.y, var5.aws.y, (double)(0.015F * (float)this.arA.aLy()));
            }
         }
      }

      this.arA.aX();
   };

   public InterfaceModule() {
      this.mh();
   }

   public void mh() {
      this.arx.clear();
      a.a.g().eh().stream().sorted(Comparator.comparingDouble(var1 -> (double)(-this.arC.bQ(var1.getName())))).forEach(var1 -> this.arx.add(new zx(var1)));
      this.mj();
   }

   public void mi() {
      this.ary = this.arx
         .stream()
         .filter(var1 -> var1.a(this))
         .sorted(Comparator.comparingDouble(var0 -> (double)(-var0.of() - var0.og())))
         .collect(Collectors.toCollection(ArrayList::new));
   }

   public void mj() {
      for (zx var2 : this.arx) {
         var2.ao(var2.dm().getName());
      }
   }

   public int mk() {
      return this.arr.xq().intValue();
   }

   public float ml() {
      return this.ars.xq().floatValue();
   }

   public int mm() {
      return this.art.xq().intValue();
   }

   public float mn() {
      return this.aru.xq().floatValue();
   }

   public int mo() {
      return this.arv.xq().intValue();
   }

   public double mp() {
      return this.arw.xq().doubleValue();
   }

   @Generated
   public BooleanModeValue hn() {
      return this.ark;
   }

   @Generated
   public BooleanModeValue mq() {
      return this.arl;
   }

   @Generated
   public BooleanValue mr() {
      return this.arm;
   }

   @Generated
   public BooleanValue ms() {
      return this.arn;
   }

   @Generated
   public BooleanValue mt() {
      return this.aro;
   }

   @Generated
   public BooleanValue mu() {
      return this.arp;
   }

   @Generated
   public BooleanValue mv() {
      return this.arq;
   }

   @Generated
   public List<zx> mw() {
      return this.arx;
   }

   @Generated
   public List<zx> mx() {
      return this.ary;
   }

   @Generated
   public BooleanModeValue my() {
      return this.arz;
   }

   @Generated
   public rip.vantage.commons.util.time.a mz() {
      return this.arA;
   }

   @Generated
   public rip.vantage.commons.util.time.a mA() {
      return this.arB;
   }

   @Generated
   public agm mB() {
      return this.arC;
   }

   @Generated
   public float mC() {
      return this.arD;
   }

   @Generated
   public float mD() {
      return this.arE;
   }

   @Generated
   public dk<fh> getOnWorldChange() {
      return this.arF;
   }

   @Generated
   public dk<ChatInputEvent> mE() {
      return this.arG;
   }

   @Generated
   public dk<ModuleToggleEvent> mF() {
      return this.arH;
   }

   @Generated
   public rip.vantage.commons.util.time.a mG() {
      return this.arI;
   }

   @Generated
   public dk<Event_ek> mH() {
      return this.arJ;
   }

   @Generated
   public dk<ft> mI() {
      return this.arK;
   }

   @Generated
   public void a(BooleanValue var1) {
      this.arm = var1;
   }

   @Generated
   public void b(BooleanValue var1) {
      this.arn = var1;
   }

   @Generated
   public void c(BooleanValue var1) {
      this.aro = var1;
   }

   @Generated
   public void d(BooleanValue var1) {
      this.arp = var1;
   }

   @Generated
   public void e(BooleanValue var1) {
      this.arq = var1;
   }

   @Generated
   public void n(List<zx> var1) {
      this.arx = var1;
   }

   @Generated
   public void o(List<zx> var1) {
      this.ary = var1;
   }

   @Generated
   public void a(BooleanModeValue var1) {
      this.arz = var1;
   }

   @Generated
   public void a(agm var1) {
      this.arC = var1;
   }

   @Generated
   public void a(rip.vantage.commons.util.time.a var1) {
      this.arI = var1;
   }

   @Generated
   public void n(float var1) {
      this.arD = var1;
   }

   @Generated
   public void o(float var1) {
      this.arE = var1;
   }

   private static void a(zx var0) {
      var0.atb = var0.aws;
   }
}
