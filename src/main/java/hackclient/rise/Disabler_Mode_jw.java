package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockStairs;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;

public class Disabler_Mode_jw extends aks<DisablerModule> {
   private final NumberValue xO = new NumberValue("Ticks", this, 5, 1, 20, 1);
   public List<Packet<?>> xP = new ArrayList<>();
   @EventLink
   public final dk<Event_fj> xQ = var0 -> {
      Packet var1x = var0.ds();
      if (var1x instanceof net.minecraft.network.play.client.e && aHu.bki.abP > 3) {
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> xR = var0 -> {
      if (aiv.q(0.0, -1.0, 0.0) != Blocks.cOs) {
      }

      if (aHu.bki.aO) {
      }
   };
   @EventLink
   public final dk<ej> xS = var1x -> {
      if (Math.abs(aHu.bki.gX - (double)Math.round(aHu.bki.gX)) > 0.03
         && aHu.bki.aO
         && !(aiv.p(aHu.bki.gW, aHu.bki.gX - 0.5, aHu.bki.gY) instanceof BlockStairs)) {
         aHu.bki.jump();
      }

      if (var1x.isOnGround()
         || aHu.bki.aO
         || this.e(FlightModule.class).isEnabled()
         || this.e(LongJumpModule.class).isEnabled()
         || aHu.bki.ug == -0.0784000015258789 && Math.abs(aHu.bki.gX - Math.floor(aHu.bki.gX)) < 1.0E-6) {
         var1x.setPosY(var1x.getPosY() + 0.001);
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> xT = var0 -> {
      if (aHu.bki.aUE < 2) {
         cg.a(
            "Watchdog Fly Disabler",
            "once you're in the game kill yourself and land on the ground while spectating, then you'll be able to highjump and speed",
            5000
         );
      }
   };
   @EventLink
   public final dk<fh> xU = var0 -> ChatUtil.b(
         "once you're in the game kill yourself and land on the ground while spectating, then you'll be able to highjump and speed"
      );
   @EventLink
   public final dk<Event_et> xV = var0 -> {
      AxisAlignedBB var1x = var0.di();
      if (var1x != null) {
      }
   };

   public Disabler_Mode_jw(String var1, DisablerModule var2) {
      super(var1, var2);
   }

   @Override
   public void onEnable() {
      aHu.bki.setPosition(aHu.bki.gW, aHu.bki.gX + 0.001, aHu.bki.gY);
      if (this.xk().wK.xq()) {
         ;
      }
   }

   @Override
   public void onDisable() {
      if (this.xk().wK.xq()) {
         ;
      }
   }
}
