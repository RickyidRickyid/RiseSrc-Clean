package hackclient.rise;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;

@gm(
   aliases = {"Watchdog TP Aura", "WatchdogTPAura"},
   description = "Teleport-based aura for Hypixel Watchdog",
   category = Category.COMBAT
)
public final class WatchdogTPAuraModule extends gj {
   private final NumberValue qT = new NumberValue("Range", this, 20, 6, 20, 1);
   private final BooleanValue qU = new BooleanValue("Players", this, true);
   private final BooleanValue qV = new BooleanValue("Hostile", this, false);
   private final BooleanValue qW = new BooleanValue("Teammates", this, false);
   private final BooleanValue qX = new BooleanValue("Invisibles", this, true);
   private boolean qY = true;
   private boolean cR = false;
   private EntityLivingBase jF;
   private EntityLivingBase qZ;
   private int ra;
   private final rip.vantage.commons.util.time.a rb = new rip.vantage.commons.util.time.a();
   private final ConcurrentLinkedQueue<Packet<?>> rc = new ConcurrentLinkedQueue<>();
   @EventLink
   public final dk<ej> rd = var1 -> {
      if (this.qY) {
         this.qY = false;
      } else {
         this.gx();
         if (this.jF != null) {
            if (this.cR) {
               var1.setPosX(this.jF.gW);
               var1.setPosY(this.jF.gX);
               var1.setPosZ(this.jF.gY);
               this.qZ = this.jF;
               Vector2f var2 = ajj.z(this.jF);
               var1.setYaw(var2.x);
               var1.setPitch(var2.y);
            } else {
               var1.setPosX(0.0);
               var1.setPosY(0.0);
               var1.setPosZ(0.0);
            }

            aHu.bki.bnM = 20;
         }
      }
   };
   @EventLink
   public final dk<Event_fi> re = var1 -> {
      if (var1.ds() instanceof net.minecraft.network.play.server.i && !this.cR) {
         this.gy();
      }
   };
   @EventLink(
      cH = 0
   )
   public final dk<Event_fj> rf = var1 -> {
      if (this.cR && !var1.isCancelled()) {
         Packet var2 = var1.ds();
         this.rc.add(var2);
         var1.cF();
      }
   };
   @EventLink
   public final dk<fh> rg = var1 -> {
      if (this.cR) {
         this.gz();
      }

      this.rc.clear();
   };
   @EventLink
   public final dk<Event_ek> rh = var1 -> {
      if (this.qZ != null && this.cR) {
         aHu.bjS.If();
         Event_er var2 = new Event_er(this.qZ);
         a.a.e().d(var2);
         if (!var2.isCancelled()) {
            ahu.m(new net.minecraft.network.play.client.m());
            ChatUtil.c("attacked");
            ahu.m(new net.minecraft.network.play.client.c(this.qZ, net.minecraft.network.play.client.d.dek));
         }

         this.qZ = null;
      }

      if (this.cR && ++this.ra > 1) {
         this.gz();
      }
   };
   @EventLink
   public final dk<ft> ri = var1 -> {
      if (this.jF != null && this.cR) {
         ScaledResolution var2 = new ScaledResolution(aHu);
         String var3 = this.jF.yH();
         float var4 = this.jF.getHealth();
         float var5 = this.jF.getMaxHealth();
         int var6 = (int)(var4 / var5 * 100.0F);
         String var7 = String.format("Target: %s [%d%%]", var3, var6);
         int var8 = aHu.fontRendererObj.bQ(var7);
         aHu.fontRendererObj
            .b(var7, (double)((float)var2.getScaledWidth() / 2.0F - (float)var8 / 2.0F), (double)((float)var2.getScaledHeight() / 2.0F + 20.0F), -1);
      }
   };

   private void gx() {
      var var1 = bv.a(this.qT.xq().doubleValue(), this.qU.xq(), this.qX.xq(), false, this.qV.xq(), this.qW.xq());
      if (var1.isEmpty()) {
         this.jF = null;
      } else {
         var1.sort(Comparator.comparingDouble(var0 -> {
            Vector2f var1x = ajj.z(var0);
            float var2 = Math.abs(net.minecraft.util.bt.bN(var1x.x - aHu.bki.pn));
            float var3 = Math.abs(net.minecraft.util.bt.bN(var1x.y - aHu.bki.po));
            return Math.sqrt((double)(var2 * var2 + var3 * var3));
         }));
         this.jF = (EntityLivingBase)var1.get(0);
      }
   }

   private void gy() {
      if (!this.cR) {
         this.cR = true;
         this.ra = 0;
         this.rc.clear();
         this.rb.aX();
         ChatUtil.c("Started blinking");
      }
   }

   private void gz() {
      if (this.cR) {
         this.cR = false;
         ChatUtil.c("Dispatching " + this.rc.size() + " packets");

         while (!this.rc.isEmpty()) {
            ahu.n(this.rc.poll());
         }

         this.qY = false;
         ChatUtil.c("Stopped blinking");
      }
   }

   @Override
   public void onEnable() {
      ChatUtil.b("CREDIT TO https://youtube.com/@authh FOR THIS GOD BYPASS");
      this.qY = true;
      this.cR = false;
      this.jF = null;
      this.qZ = null;
      this.ra = 0;
      this.rc.clear();
   }

   @Override
   public void onDisable() {
      if (this.cR) {
         this.gz();
      }

      this.rc.clear();
      this.jF = null;
      this.qZ = null;
      this.ra = 0;
      this.qY = true;
   }
}
