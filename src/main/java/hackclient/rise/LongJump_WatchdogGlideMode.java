package hackclient.rise;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.Packet;

public class LongJump_WatchdogGlideMode extends aks<LongJumpModule> {
   private final List<Packet<?>> Oi = new ArrayList<>();
   private double NV;
   private boolean Eq;
   private boolean Oj;
   private int ui;
   private int Ok;
   private double Ol;
   private int hV;
   @EventLink(
      cH = 3
   )
   public final dk<ej> Om = var1x -> {
      if (aHu.bki.aO) {
      }

      this.hV++;
      if (this.hV > 2) {
         this.hV = -1;
      }
   };
   @EventLink
   public final dk<Event_ep> On = var0 -> {
      if (aHu.bki.aO) {
         ait.strafe(ait.getAllowedHorizontalDistance() - 0.001);
         aHu.bki.jump();
      }

      if (aHu.bki.tT == 1) {
         if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 >= 2) {
            ait.strafe(0.48);
         } else if (aHu.bki.a(net.minecraft.potion.a.djM) && aHu.bki.b(net.minecraft.potion.a.djM).dkA + 1 == 1) {
            ait.strafe(0.4);
         } else {
            ait.strafe(0.33);
         }

         aHu.bki.jump();
      }

      ait.useDiagonalSpeed();
      if (aHu.bki.ug <= 0.0) {
         aHu.bki.ug += 0.0284;
      }

      if (aHu.bki.ug < 0.0) {
      }

      if (aHu.bki.tT == 1) {
      }

      if (aHu.bki.tT == 11) {
         aHu.bki.ug += 0.0904;
      }

      if (aHu.bki.tT == 12) {
         aHu.bki.ug += 0.0904;
      }

      if (aHu.bki.tT >= 10 && aHu.bki.tT % 2 == 0) {
      }
   };
   @EventLink
   public final dk<Event_et> Oo = var0 -> {
      Block var1x = var0.dg();
      net.minecraft.util.b var2x = var0.dh();
      net.minecraft.client.multiplayer.j var3 = aHu.bkd;
      IBlockState var4 = var3.L(var2x);
      var1x.a(var3, var2x, var4);
   };
   @EventLink
   public final dk<Event_ee> Op = var0 -> var0.setJumpMotion(0.42F);

   public LongJump_WatchdogGlideMode(String var1, LongJumpModule var2) {
      super(var1, var2);
   }
}
