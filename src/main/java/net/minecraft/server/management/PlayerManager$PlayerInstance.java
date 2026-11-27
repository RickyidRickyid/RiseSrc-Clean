package net.minecraft.server.management;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.player.e;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.aj;
import net.minecraft.network.play.server.al;
import net.minecraft.network.play.server.an;
import net.minecraft.tileentity.d;
import net.minecraft.world.b;
import net.minecraft.world.chunk.a;

class PlayerManager$PlayerInstance {
   final List<e> dpu;
   final b dpv;
   private final short[] dpw;
   private int dpx;
   private int dpy;
   private long dpz;

   public PlayerManager$PlayerInstance(PlayerManager var1, int var2, int var3) {
      this.dpA = var1;
      this.dpu = Lists.newArrayList();
      this.dpw = new short[64];
      this.dpv = new b(var2, var3);
      var1.amW().dHr.I(var2, var3);
   }

   public void k(e var1) {
      if (this.dpu.contains(var1)) {
         PlayerManager.dpk.debug("Failed to add player. {} already is in chunk {}, {}", var1, this.dpv.dFa, this.dpv.dFb);
      } else {
         if (this.dpu.isEmpty()) {
            this.dpz = this.dpA.dpl.getTotalWorldTime();
         }

         this.dpu.add(var1);
         var1.cMs.add(this.dpv);
      }
   }

   public void m(e var1) {
      if (this.dpu.contains(var1)) {
         a var2 = this.dpA.dpl.aN(this.dpv.dFa, this.dpv.dFb);
         if (var2.ayn()) {
            var1.cMn.B(new aj(var2, true, 0));
         }

         this.dpu.remove(var1);
         var1.cMs.remove(this.dpv);
         if (this.dpu.isEmpty()) {
            long var3 = (long)this.dpv.dFa + 2147483647L | (long)this.dpv.dFb + 2147483647L << 32;
            this.a(var2);
            this.dpA.dpn.E(var3);
            this.dpA.dpp.remove(this);
            if (this.dpx > 0) {
               this.dpA.dpo.remove(this);
            }

            this.dpA.amW().dHr.bh(this.dpv.dFa, this.dpv.dFb);
         }
      }
   }

   public void amY() {
      this.a(this.dpA.dpl.aN(this.dpv.dFa, this.dpv.dFb));
   }

   private void a(a var1) {
      var1.N(var1.ayA() + this.dpA.dpl.getTotalWorldTime() - this.dpz);
      this.dpz = this.dpA.dpl.getTotalWorldTime();
   }

   public void z(int var1, int var2, int var3) {
      if (this.dpx == 0) {
         this.dpA.dpo.add(this);
      }

      this.dpy |= 1 << (var2 >> 4);
      if (this.dpx < 64) {
         short var4 = (short)(var1 << 12 | var3 << 8 | var2);

         for (int var5 = 0; var5 < this.dpx; var5++) {
            if (this.dpw[var5] == var4) {
               return;
            }
         }

         this.dpw[this.dpx++] = var4;
      }
   }

   public void G(Packet var1) {
      for (int var2 = 0; var2 < this.dpu.size(); var2++) {
         e var3 = this.dpu.get(var2);
         if (!var3.cMs.contains(this.dpv)) {
            var3.cMn.B(var1);
         }
      }
   }

   public void DY() {
      if (this.dpx != 0) {
         if (this.dpx == 1) {
            int var8 = (this.dpw[0] >> 12 & 15) + this.dpv.dFa * 16;
            int var10 = this.dpw[0] & 255;
            int var12 = (this.dpw[0] >> 8 & 15) + this.dpv.dFb * 16;
            net.minecraft.util.b var14 = new net.minecraft.util.b(var8, var10, var12);
            this.G(new an(this.dpA.dpl, var14));
            if (this.dpA.dpl.L(var14).dg().xW()) {
               this.e(this.dpA.dpl.K(var14));
            }
         } else if (this.dpx != 64) {
            this.G(new al(this.dpx, this.dpw, this.dpA.dpl.aN(this.dpv.dFa, this.dpv.dFb)));

            for (int var7 = 0; var7 < this.dpx; var7++) {
               int var9 = (this.dpw[var7] >> 12 & 15) + this.dpv.dFa * 16;
               int var11 = this.dpw[var7] & 255;
               int var13 = (this.dpw[var7] >> 8 & 15) + this.dpv.dFb * 16;
               net.minecraft.util.b var15 = new net.minecraft.util.b(var9, var11, var13);
               if (this.dpA.dpl.L(var15).dg().xW()) {
                  this.e(this.dpA.dpl.K(var15));
               }
            }
         } else {
            int var1 = this.dpv.dFa * 16;
            int var2 = this.dpv.dFb * 16;
            this.G(new aj(this.dpA.dpl.aN(this.dpv.dFa, this.dpv.dFb), false, this.dpy));

            for (int var3 = 0; var3 < 16; var3++) {
               if ((this.dpy & 1 << var3) != 0) {
                  int var4 = var3 << 4;
                  List var5 = this.dpA.dpl.h(var1, var4, var2, var1 + 16, var4 + 16, var2 + 16);

                  for (int var6 = 0; var6 < var5.size(); var6++) {
                     this.e((d)var5.get(var6));
                  }
               }
            }
         }

         this.dpx = 0;
         this.dpy = 0;
      }
   }

   private void e(d var1) {
      if (var1 != null) {
         Packet var2 = var1.aqC();
         if (var2 != null) {
            this.G(var2);
         }
      }
   }
}
