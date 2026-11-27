package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.Packet;

public class Phase_GrimMode extends aks<PhaseModule> {
   private final List<Packet<?>> Qr = new ArrayList<>();
   private final BooleanModeValue Qs = new BooleanModeValue("Release Mode", this)
      .add(new SubMode("Simple"))
      .add(new SubMode("Double"))
      .add(new SubMode("Desync"))
      .add(new SubMode("None"))
      .cr("Simple");
   private final NumberValue Qt = new NumberValue("Semi Packets", this, 2, 1, 15, 1);
   private boolean Qu;
   private boolean Qv;
   @EventLink
   public final dk<Event_fj> Qw = var1x -> {
      if (aHu.bki != null) {
         Packet var2x = var1x.ds();
         if (var2x instanceof net.minecraft.network.play.client.e) {
            this.Qr.add(var2x);
            var1x.cF();
         }
      }
   };
   @EventLink
   public final dk<Event_ff> Qx = var1x -> {
      if (aHu.bki != null && aHu.bkd != null) {
         boolean var2x = aiv.we();
         if (!this.Qu && var2x) {
            double var3 = aHu.bki.gW;
            double var5 = aHu.bki.gX;
            double var7 = aHu.bki.gY;
            float var9 = aHu.bki.pn;
            float var10 = aHu.bki.po;
            boolean var11 = aHu.bki.aO;

            for (int var12 = 0; var12 < this.Qt.xq().intValue(); var12++) {
               ahu.n(new net.minecraft.network.play.client.h(var3, var5, var7, var9, var10, var11));
            }

            this.Qu = true;
         } else {
            if (this.Qu && !var2x) {
               this.Qv = true;
               this.toggle();
            }
         }
      }
   };
   @EventLink
   public final dk<ej> Qy = var0 -> {
   };
   @EventLink
   public final dk<Event_fi> Qz = var0 -> {
      if (var0.ds() instanceof net.minecraft.network.play.server.i) {
      }
   };

   public Phase_GrimMode(String var1, PhaseModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      this.Qr.clear();
      this.Qu = false;
      this.Qv = false;
   }

   @Override
   public void onDisable() {
      if (!this.Qv && this.Qu) {
         if (!this.Qs.xq().getName().equals("None")) {
            this.A(this.Qs.xq().getName());
         } else {
            ahu.n(new net.minecraft.network.play.client.h(aHu.bki.gW, aHu.bki.gX, aHu.bki.gY, aHu.bki.pn, aHu.bki.po, aHu.bki.aO));
         }
      }

      if (aHu.bki != null && !this.Qr.isEmpty()) {
         this.Qr.forEach(ahu::n);
         this.Qr.clear();
      }
   }

   private void A(String var1) {
      double var2;
      double var4;
      double var6;
      float var8;
      float var9;
      label39: {
         var2 = aHu.bki.gW;
         var4 = aHu.bki.gX;
         var6 = aHu.bki.gY;
         var8 = aHu.bki.pn;
         var9 = aHu.bki.po;
         String var10 = var1.toLowerCase();
         byte var11 = -1;
         label28:
         switch (var10.hashCode()) {
            case -1335230820:
               if (!var10.equals("desync")) {
                  return;
               }

               var11 = 2;
            default:
               switch (var11) {
                  case 0:
                     break label39;
                  case 1:
                     break label28;
                  case 2:
                     ahu.n(new net.minecraft.network.play.client.h(var2, var4 + 0.0625, var6, var8, var9, false));
                     ahu.n(new net.minecraft.network.play.client.h(var2, var4, var6, var8, var9, false));
                     ahu.n(new net.minecraft.network.play.client.h(var2, var4 + 0.03125, var6, var8, var9, true));
                     ahu.n(new net.minecraft.network.play.client.h(var2, var4, var6, var8, var9, aHu.bki.aO));
                     return;
                  default:
                     return;
               }
            case -1325958191:
               if (!var10.equals("double")) {
                  return;
               }

               boolean var13 = true;
               break;
            case -902286926:
               if (!var10.equals("simple")) {
                  return;
               }

               boolean var12 = false;
               break label39;
         }

         ahu.n(new net.minecraft.network.play.client.h(var2 - 5000.0, var4, var6 - 5000.0, var8, var9, false));
         ahu.n(new net.minecraft.network.play.client.h(var2 + 5000.0, var4, var6 + 5000.0, var8, var9, false));
         ahu.n(new net.minecraft.network.play.client.h(var2, var4, var6, var8, var9, aHu.bki.aO));
         return;
      }

      ahu.n(new net.minecraft.network.play.client.h(var2 - 5000.0, var4, var6 - 5000.0, var8, var9, false));
      ahu.n(new net.minecraft.network.play.client.h(var2, var4, var6, var8, var9, aHu.bki.aO));
   }
}
