package net.minecraft.client.multiplayer;

import com.google.common.collect.Lists;
import java.io.File;
import java.util.List;
import net.minecraft.client.gui.aq;
import net.minecraft.nbt.v;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class h {
   private static final Logger bHv = LogManager.getLogger();
   private final net.minecraft.client.d bHw;
   private final List<f> bHx = Lists.newArrayList();

   public h(net.minecraft.client.d var1) {
      this.bHw = var1;
      this.Iv();
   }

   public void Iv() {
      try {
         this.bHx.clear();
         net.minecraft.nbt.n var1 = net.minecraft.nbt.a.h(new File(this.bHw.bkD + (aq.bts ? "/" + hackclient.rise.a.b : ""), "servers.dat"));
         if (var1 == null) {
            return;
         }

         v var2 = var1.D("servers", 10);

         for (int var3 = 0; var3 < var2.afE(); var3++) {
            this.bHx.add(f.c(var2.gi(var3)));
         }
      } catch (Exception var4) {
         bHv.error("Couldn't load server list", (Throwable)var4);
      }
   }

   public void Iw() {
      try {
         v var1 = new v();

         for (f var3 : this.bHx) {
            var1.a(var3.Ip());
         }

         net.minecraft.nbt.n var5 = new net.minecraft.nbt.n();
         var5.b("servers", var1);
         net.minecraft.nbt.a.a(var5, new File(this.bHw.bkD + (aq.bts ? "/" + hackclient.rise.a.b : ""), "servers.dat"));
      } catch (Exception var4) {
         bHv.error("Couldn't save server list", (Throwable)var4);
      }
   }

   public f cl(int var1) {
      return this.bHx.get(var1);
   }

   public void cm(int var1) {
      this.bHx.remove(var1);
   }

   public void e(f var1) {
      this.bHx.add(var1);
   }

   public void Ix() {
      this.bHx.clear();
   }

   public int Iy() {
      return this.bHx.size();
   }

   public void L(int var1, int var2) {
      f var3 = this.cl(var1);
      this.bHx.set(var1, this.cl(var2));
      this.bHx.set(var2, var3);
      this.Iw();
   }

   public void a(int var1, f var2) {
      this.bHx.set(var1, var2);
   }

   public static void f(f var0) {
      h var1 = new h(net.minecraft.client.d.BL());
      var1.Iv();

      for (int var2 = 0; var2 < var1.Iy(); var2++) {
         f var3 = var1.cl(var2);
         if (var3.fc.equals(var0.fc) && var3.bHf.equals(var0.bHf)) {
            var1.a(var2, var0);
            break;
         }
      }

      var1.Iw();
   }
}
