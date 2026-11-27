package net.minecraft.tileentity;

import com.google.gson.JsonParseException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.bd;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ba;
import net.minecraft.util.bb;

public class ag extends d {
   public final ba[] dwN = new ba[]{new net.minecraft.util.s(""), new net.minecraft.util.s(""), new net.minecraft.util.s(""), new net.minecraft.util.s("")};
   public int dwO = -1;
   private boolean dwP = true;
   private EntityPlayer blH;
   final net.minecraft.command.ab dwQ = new net.minecraft.command.ab();

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);

      for (int var2 = 0; var2 < 4; var2++) {
         String var3 = bb.q(this.dwN[var2]);
         var1.R("Text" + (var2 + 1), var3);
      }

      this.dwQ.g(var1);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      this.dwP = false;
      super.a(var1);
      ah var2 = new ah(this);

      for (int var3 = 0; var3 < 4; var3++) {
         String var4 = var1.eN("Text" + (var3 + 1));

         try {
            ba var5 = bb.gk(var4);

            try {
               this.dwN[var3] = net.minecraft.util.m.a(var2, var5, null);
            } catch (net.minecraft.command.n var7) {
               this.dwN[var3] = var5;
            }
         } catch (JsonParseException var8) {
            this.dwN[var3] = new net.minecraft.util.s(var4);
         }
      }

      this.dwQ.f(var1);
   }

   @Override
   public Packet aqC() {
      ba[] var1 = new ba[4];
      System.arraycopy(this.dwN, 0, var1, 0, 4);
      return new bd(this.bes, this.bcD, var1);
   }

   @Override
   public boolean aqH() {
      return true;
   }

   public boolean arA() {
      return this.dwP;
   }

   public void cr(boolean var1) {
      this.dwP = var1;
      if (!var1) {
         this.blH = null;
      }
   }

   public void J(EntityPlayer var1) {
      this.blH = var1;
   }

   public EntityPlayer arB() {
      return this.blH;
   }

   public boolean K(EntityPlayer var1) {
      ai var2 = new ai(this, var1);

      for (int var3 = 0; var3 < this.dwN.length; var3++) {
         net.minecraft.util.v var4 = this.dwN[var3] == null ? null : this.dwN[var3].asb();
         if (var4 != null && var4.asn() != null) {
            net.minecraft.event.a var5 = var4.asn();
            if (var5.adE() == net.minecraft.event.b.cOa) {
               MinecraftServer.age().alU().i(var2, var5.Tz());
            }
         }
      }

      return true;
   }

   public net.minecraft.command.ab arC() {
      return this.dwQ;
   }
}
