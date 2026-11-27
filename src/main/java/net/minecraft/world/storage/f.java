package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.util.bt;
import net.minecraft.util.dc;
import net.minecraft.world.World;
import net.minecraft.world.ah;

public class f extends ah {
   public int dWx;
   public int dWy;
   public byte dWz;
   public byte dWA;
   public byte[] dWB = new byte[16384];
   public List<g> dWC = Lists.newArrayList();
   private final Map<EntityPlayer, g> dWD = Maps.newHashMap();
   public Map<String, dc> dWE = Maps.newLinkedHashMap();

   public f(String var1) {
      super(var1);
   }

   public void a(double var1, double var3, int var5) {
      int var6 = 128 * (1 << var5);
      int var7 = bt.aI((var1 + 64.0) / (double)var6);
      int var8 = bt.aI((var3 + 64.0) / (double)var6);
      this.dWx = var7 * var6 + var6 / 2 - 64;
      this.dWy = var8 * var6 + var6 / 2 - 64;
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      this.dWz = var1.eH("dimension");
      this.dWx = var1.eJ("xCenter");
      this.dWy = var1.eJ("zCenter");
      this.dWA = var1.eH("scale");
      this.dWA = (byte)bt.F(this.dWA, 0, 4);
      short var2 = var1.eI("width");
      short var3 = var1.eI("height");
      if (var2 == 128 && var3 == 128) {
         this.dWB = var1.eO("colors");
      } else {
         byte[] var4 = var1.eO("colors");
         this.dWB = new byte[16384];
         int var5 = (128 - var2) / 2;
         int var6 = (128 - var3) / 2;

         for (int var7 = 0; var7 < var3; var7++) {
            int var8 = var7 + var6;
            if (var8 >= 0 || var8 < 128) {
               for (int var9 = 0; var9 < var2; var9++) {
                  int var10 = var9 + var5;
                  if (var10 >= 0 || var10 < 128) {
                     this.dWB[var10 + var8 * 128] = var4[var9 + var7 * var2];
                  }
               }
            }
         }
      }
   }

   @Override
   public void b(net.minecraft.nbt.n var1) {
      var1.a("dimension", this.dWz);
      var1.B("xCenter", this.dWx);
      var1.B("zCenter", this.dWy);
      var1.a("scale", this.dWA);
      var1.a("width", (short)128);
      var1.a("height", (short)128);
      var1.a("colors", this.dWB);
   }

   public void c(EntityPlayer var1, ItemStack var2) {
      if (!this.dWD.containsKey(var1)) {
         g var3 = new g(this, var1);
         this.dWD.put(var1, var3);
         this.dWC.add(var3);
      }

      if (!var1.cLn.ai(var2)) {
         this.dWE.remove(var1.yH());
      }

      for (int var6 = 0; var6 < this.dWC.size(); var6++) {
         g var4 = this.dWC.get(var6);
         if (!var4.dWF.cvw && (var4.dWF.cLn.ai(var2) || var2.aff())) {
            if (!var2.aff() && var4.dWF.cwk == this.dWz) {
               this.a(0, var4.dWF.bes, var4.dWF.yH(), var4.dWF.gW, var4.dWF.gY, (double)var4.dWF.pn);
            }
         } else {
            this.dWD.remove(var4.dWF);
            this.dWC.remove(var4);
         }
      }

      if (var2.aff()) {
         net.minecraft.entity.item.j var7 = var2.afg();
         net.minecraft.util.b var9 = var7.Vz();
         this.a(1, var1.bes, "frame-" + var7.getEntityId(), (double)var9.xf(), (double)var9.xj(), (double)(var7.cwT.atm() * 90));
      }

      if (var2.aeV() && var2.aeW().C("Decorations", 9)) {
         net.minecraft.nbt.v var8 = var2.aeW().D("Decorations", 10);

         for (int var10 = 0; var10 < var8.afE(); var10++) {
            net.minecraft.nbt.n var5 = var8.gi(var10);
            if (!this.dWE.containsKey(var5.eN("id"))) {
               this.a(var5.eH("type"), var1.bes, var5.eN("id"), var5.eM("x"), var5.eM("z"), var5.eM("rot"));
            }
         }
      }
   }

   private void a(int var1, World var2, String var3, double var4, double var6, double var8) {
      int var10 = 1 << this.dWA;
      float var11 = (float)(var4 - (double)this.dWx) / (float)var10;
      float var12 = (float)(var6 - (double)this.dWy) / (float)var10;
      byte var13 = (byte)((int)((double)(var11 * 2.0F) + 0.5));
      byte var14 = (byte)((int)((double)(var12 * 2.0F) + 0.5));
      byte var15 = 63;
      byte var16;
      if (var11 >= -63.0F && var12 >= -63.0F && var11 <= 63.0F && var12 <= 63.0F) {
         var8 += var8 < 0.0 ? -8.0 : 8.0;
         var16 = (byte)((int)(var8 * 16.0 / 360.0));
         if (this.dWz < 0) {
            int var17 = (int)(var2.awt().getWorldTime() / 10L);
            var16 = (byte)(var17 * var17 * 34187121 + var17 * 121 >> 15 & 15);
         }
      } else {
         if (Math.abs(var11) >= 320.0F || Math.abs(var12) >= 320.0F) {
            this.dWE.remove(var3);
            return;
         }

         var1 = 6;
         var16 = 0;
         if (var11 <= -63.0F) {
            var13 = -128;
         }

         if (var12 <= -63.0F) {
            var14 = -128;
         }

         if (var11 >= 63.0F) {
            var13 = 127;
         }

         if (var12 >= 63.0F) {
            var14 = 127;
         }
      }

      this.dWE.put(var3, new dc((byte)var1, var13, var14, var16));
   }

   public Packet f(ItemStack var1, World var2, EntityPlayer var3) {
      g var4 = this.dWD.get(var3);
      return var4 == null ? null : var4.aY(var1);
   }

   public void bt(int var1, int var2) {
      super.Mi();

      for (g var4 : this.dWC) {
         var4.bu(var1, var2);
      }
   }

   public g Q(EntityPlayer var1) {
      g var2 = this.dWD.get(var1);
      if (var2 == null) {
         var2 = new g(this, var1);
         this.dWD.put(var1, var2);
         this.dWC.add(var2);
      }

      return var2;
   }
}
