package net.minecraft.command.server;

import io.netty.buffer.ByteBuf;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.minecraft.command.av;
import net.minecraft.command.aw;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ba;
import net.minecraft.util.bb;
import net.minecraft.util.cl;
import net.minecraft.world.World;

public abstract class e implements aw {
   private static final SimpleDateFormat csq = new SimpleDateFormat("HH:mm:ss");
   private int csr;
   private boolean css = true;
   private ba cst = null;
   private String csu = "";
   private String csv = "@";
   private final net.minecraft.command.ab csw = new net.minecraft.command.ab();

   public int Ti() {
      return this.csr;
   }

   public ba Tj() {
      return this.cst;
   }

   public void h(net.minecraft.nbt.n var1) {
      var1.R("Command", this.csu);
      var1.B("SuccessCount", this.csr);
      var1.R("CustomName", this.csv);
      var1.o("TrackOutput", this.css);
      if (this.cst != null && this.css) {
         var1.R("LastOutput", bb.q(this.cst));
      }

      this.csw.g(var1);
   }

   public void i(net.minecraft.nbt.n var1) {
      this.csu = var1.eN("Command");
      this.csr = var1.eJ("SuccessCount");
      if (var1.C("CustomName", 8)) {
         this.csv = var1.eN("CustomName");
      }

      if (var1.C("TrackOutput", 1)) {
         this.css = var1.eR("TrackOutput");
      }

      if (var1.C("LastOutput", 8) && this.css) {
         this.cst = bb.gk(var1.eN("LastOutput"));
      }

      this.csw.f(var1);
   }

   @Override
   public boolean c(int var1, String var2) {
      return var1 <= 2;
   }

   public void dZ(String var1) {
      this.csu = var1;
      this.csr = 0;
   }

   public String Tk() {
      return this.csu;
   }

   public void h(World var1) {
      if (var1.dGM) {
         this.csr = 0;
      }

      MinecraftServer var2 = MinecraftServer.age();
      if (var2 != null && var2.alT() && var2.amm()) {
         av var3 = var2.alU();

         try {
            this.cst = null;
            this.csr = var3.i(this, this.csu);
         } catch (Throwable var7) {
            net.minecraft.crash.a var5 = net.minecraft.crash.a.a(var7, "Executing command block");
            net.minecraft.crash.i var6 = var5.eb("Command to be executed");
            var6.a("Command", new f(this));
            var6.a("Name", new g(this));
            throw new cl(var5);
         }
      } else {
         this.csr = 0;
      }
   }

   @Override
   public String yH() {
      return this.csv;
   }

   @Override
   public ba yJ() {
      return new net.minecraft.util.s(this.yH());
   }

   public void setName(String var1) {
      this.csv = var1;
   }

   @Override
   public void a(ba var1) {
      if (this.css && this.SQ() != null && !this.SQ().dGM) {
         this.cst = new net.minecraft.util.s("[" + csq.format(new Date()) + "] ").n(var1);
         this.Tl();
      }
   }

   @Override
   public boolean SS() {
      MinecraftServer var1 = MinecraftServer.age();
      return var1 == null || !var1.alT() || var1.dnW[0].SU().gy("commandBlockOutput");
   }

   @Override
   public void a(net.minecraft.command.ad var1, int var2) {
      this.csw.a(this, var1, var2);
   }

   public abstract void Tl();

   public abstract int Tm();

   public abstract void b(ByteBuf var1);

   public void h(ba var1) {
      this.cst = var1;
   }

   public void aB(boolean var1) {
      this.css = var1;
   }

   public boolean Tn() {
      return this.css;
   }

   public boolean m(EntityPlayer var1) {
      if (!var1.cLJ.cNc) {
         return false;
      } else {
         if (var1.SQ().dGM) {
            var1.a(this);
         }

         return true;
      }
   }

   public net.minecraft.command.ab To() {
      return this.csw;
   }
}
