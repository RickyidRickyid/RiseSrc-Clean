package net.minecraft.world.storage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.ac;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class l implements b, d {
   private static final Logger dWY = LogManager.getLogger();
   private final File dWZ;
   private final File dXa;
   private final File dXb;
   private final long dXc = MinecraftServer.amz();
   private final String dXd;

   public l(File var1, String var2, boolean var3) {
      this.dWZ = new File(var1, var2);
      this.dWZ.mkdirs();
      this.dXa = new File(this.dWZ, "playerdata");
      this.dXb = new File(this.dWZ, "data");
      this.dXb.mkdirs();
      this.dXd = var2;
      if (var3) {
         this.dXa.mkdirs();
      }

      this.aAt();
   }

   private void aAt() {
      try {
         File var1 = new File(this.dWZ, "session.lock");
         DataOutputStream var2 = new DataOutputStream(new FileOutputStream(var1));

         try {
            var2.writeLong(this.dXc);
         } finally {
            var2.close();
         }
      } catch (IOException var7) {
         var7.printStackTrace();
         throw new RuntimeException("Failed to check session lock, aborting");
      }
   }

   @Override
   public File aAl() {
      return this.dWZ;
   }

   @Override
   public void awo() {
      try {
         File var1 = new File(this.dWZ, "session.lock");
         DataInputStream var2 = new DataInputStream(new FileInputStream(var1));

         try {
            if (var2.readLong() != this.dXc) {
               throw new net.minecraft.world.r("The save is being accessed from another location, aborting");
            }
         } finally {
            var2.close();
         }
      } catch (IOException var7) {
         throw new net.minecraft.world.r("Failed to check session lock, aborting");
      }
   }

   @Override
   public net.minecraft.world.chunk.storage.h b(ac var1) {
      throw new RuntimeException("Old Chunk Storage is no longer supported.");
   }

   @Override
   public o aAj() {
      File var1 = new File(this.dWZ, "level.dat");
      if (var1.exists()) {
         try {
            net.minecraft.nbt.n var7 = net.minecraft.nbt.a.f(new FileInputStream(var1));
            net.minecraft.nbt.n var8 = var7.eQ("Data");
            return new o(var8);
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

      var1 = new File(this.dWZ, "level.dat_old");
      if (var1.exists()) {
         try {
            net.minecraft.nbt.n var2 = net.minecraft.nbt.a.f(new FileInputStream(var1));
            net.minecraft.nbt.n var3 = var2.eQ("Data");
            return new o(var3);
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }

      return null;
   }

   @Override
   public void a(o var1, net.minecraft.nbt.n var2) {
      net.minecraft.nbt.n var3 = var1.P(var2);
      net.minecraft.nbt.n var4 = new net.minecraft.nbt.n();
      var4.b("Data", var3);

      try {
         File var5 = new File(this.dWZ, "level.dat_new");
         File var6 = new File(this.dWZ, "level.dat_old");
         File var7 = new File(this.dWZ, "level.dat");
         net.minecraft.nbt.a.a(var4, new FileOutputStream(var5));
         if (var6.exists()) {
            var6.delete();
         }

         var7.renameTo(var6);
         if (var7.exists()) {
            var7.delete();
         }

         var5.renameTo(var7);
         if (var5.exists()) {
            var5.delete();
         }
      } catch (Exception var8) {
         var8.printStackTrace();
      }
   }

   @Override
   public void b(o var1) {
      net.minecraft.nbt.n var2 = var1.Vh();
      net.minecraft.nbt.n var3 = new net.minecraft.nbt.n();
      var3.b("Data", var2);

      try {
         File var4 = new File(this.dWZ, "level.dat_new");
         File var5 = new File(this.dWZ, "level.dat_old");
         File var6 = new File(this.dWZ, "level.dat");
         net.minecraft.nbt.a.a(var3, new FileOutputStream(var4));
         if (var5.exists()) {
            var5.delete();
         }

         var6.renameTo(var5);
         if (var6.exists()) {
            var6.delete();
         }

         var4.renameTo(var6);
         if (var4.exists()) {
            var4.delete();
         }
      } catch (Exception var7) {
         var7.printStackTrace();
      }
   }

   @Override
   public void O(EntityPlayer var1) {
      try {
         net.minecraft.nbt.n var2 = new net.minecraft.nbt.n();
         var1.b(var2);
         File var3 = new File(this.dXa, var1.UX().toString() + ".dat.tmp");
         File var4 = new File(this.dXa, var1.UX().toString() + ".dat");
         net.minecraft.nbt.a.a(var2, new FileOutputStream(var3));
         if (var4.exists()) {
            var4.delete();
         }

         var3.renameTo(var4);
      } catch (Exception var5) {
         dWY.warn("Failed to save player data for " + var1.yH());
      }
   }

   @Override
   public net.minecraft.nbt.n P(EntityPlayer var1) {
      net.minecraft.nbt.n var2 = null;

      try {
         File var3 = new File(this.dXa, var1.UX().toString() + ".dat");
         if (var3.exists() && var3.isFile()) {
            var2 = net.minecraft.nbt.a.f(new FileInputStream(var3));
         }
      } catch (Exception var4) {
         dWY.warn("Failed to load player data for " + var1.yH());
      }

      if (var2 != null) {
         var1.a(var2);
      }

      return var2;
   }

   @Override
   public b aAk() {
      return this;
   }

   @Override
   public String[] ank() {
      String[] var1 = this.dXa.list();
      if (var1 == null) {
         var1 = new String[0];
      }

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2].endsWith(".dat")) {
            var1[var2] = var1[var2].substring(0, var1[var2].length() - 4);
         }
      }

      return var1;
   }

   @Override
   public void bf() {
   }

   @Override
   public File gQ(String var1) {
      return new File(this.dXb, var1 + ".dat");
   }

   @Override
   public String aAm() {
      return this.dXd;
   }
}
