package net.minecraft.tileentity;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockJukebox$TileEntityJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class d {
   private static final Logger dur = LogManager.getLogger();
   private static final Map<String, Class<? extends d>> dus = Maps.newHashMap();
   static final Map<Class<? extends d>, String> dut = Maps.newHashMap();
   protected World bes;
   protected net.minecraft.util.b bcD = net.minecraft.util.b.dxd;
   protected boolean duu;
   private int duv = -1;
   protected Block aXW;

   private static void a(Class<? extends d> var0, String var1) {
      if (dus.containsKey(var1)) {
         throw new IllegalArgumentException("Duplicate id: " + var1);
      } else {
         dus.put(var1, var0);
         dut.put(var0, var1);
      }
   }

   public World df() {
      return this.bes;
   }

   public void n(World var1) {
      this.bes = var1;
   }

   public boolean aqA() {
      return this.bes != null;
   }

   public void a(net.minecraft.nbt.n var1) {
      this.bcD = new net.minecraft.util.b(var1.eJ("x"), var1.eJ("y"), var1.eJ("z"));
   }

   public void b(net.minecraft.nbt.n var1) {
      String var2 = dut.get(this.getClass());
      if (var2 == null) {
         throw new RuntimeException(this.getClass() + " is missing a mapping! This is a bug!");
      } else {
         var1.R("id", var2);
         var1.B("x", this.bcD.xf());
         var1.B("y", this.bcD.xg());
         var1.B("z", this.bcD.xj());
      }
   }

   public static d D(net.minecraft.nbt.n var0) {
      d var1 = null;

      try {
         Class var2 = dus.get(var0.eN("id"));
         if (var2 != null) {
            var1 = (d)var2.newInstance();
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      if (var1 != null) {
         var1.a(var0);
      } else {
         dur.warn("Skipping BlockEntity with id " + var0.eN("id"));
      }

      return var1;
   }

   public int zS() {
      if (this.duv == -1) {
         IBlockState var1 = this.bes.L(this.bcD);
         this.duv = var1.dg().c(var1);
      }

      return this.duv;
   }

   public void Mi() {
      if (this.bes != null) {
         IBlockState var1 = this.bes.L(this.bcD);
         this.duv = var1.dg().c(var1);
         this.bes.b(this.bcD, this);
         if (this.ahX() != Blocks.cOs) {
            this.bes.f(this.bcD, this.ahX());
         }
      }
   }

   public double O(double var1, double var3, double var5) {
      double var7 = (double)this.bcD.xf() + 0.5 - var1;
      double var9 = (double)this.bcD.xg() + 0.5 - var3;
      double var11 = (double)this.bcD.xj() + 0.5 - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double aqB() {
      return 2048.0;
   }

   public net.minecraft.util.b AN() {
      return this.bcD;
   }

   public Block ahX() {
      if (this.aXW == null) {
         this.aXW = this.bes.L(this.bcD).dg();
      }

      return this.aXW;
   }

   public Packet aqC() {
      return null;
   }

   public boolean aqD() {
      return this.duu;
   }

   public void aqE() {
      this.duu = true;
   }

   public void aqF() {
      this.duu = false;
   }

   public boolean aE(int var1, int var2) {
      return false;
   }

   public void aqG() {
      this.aXW = null;
      this.duv = -1;
   }

   public void b(net.minecraft.crash.i var1) {
      var1.a("Name", new e(this));
      if (this.bes != null) {
         net.minecraft.crash.i.a(var1, this.bcD, this.ahX(), this.zS());
         var1.a("Actual block type", new f(this));
         var1.a("Actual block data value", new g(this));
      }
   }

   public void ap(net.minecraft.util.b var1) {
      this.bcD = var1;
   }

   public boolean aqH() {
      return false;
   }

   static {
      a(y.class, "Furnace");
      a(m.class, "Chest");
      a(w.class, "EnderChest");
      a(BlockJukebox$TileEntityJukebox.class, "RecordPlayer");
      a(s.class, "Trap");
      a(t.class, "Dropper");
      a(ag.class, "Sign");
      a(ab.class, "MobSpawner");
      a(ad.class, "Music");
      a(ae.class, "Piston");
      a(l.class, "Cauldron");
      a(u.class, "EnchantTable");
      a(v.class, "Airportal");
      a(o.class, "Control");
      a(j.class, "Beacon");
      a(aj.class, "Skull");
      a(r.class, "DLDetector");
      a(z.class, "Hopper");
      a(q.class, "Comparator");
      a(x.class, "FlowerPot");
      a(h.class, "Banner");
   }
}
