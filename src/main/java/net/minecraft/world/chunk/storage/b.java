package net.minecraft.world.chunk.storage;

import com.google.common.collect.Lists;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.nbt.n;
import net.minecraft.util.be;
import net.minecraft.world.ap;
import net.minecraft.world.biome.aj;
import net.minecraft.world.biome.ak;
import net.minecraft.world.storage.o;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class b extends net.minecraft.world.storage.k {
   private static final Logger dMH = LogManager.getLogger();

   public b(File var1) {
      super(var1);
   }

   @Override
   public String getName() {
      return "Anvil";
   }

   @Override
   public List<net.minecraft.world.storage.j> ayF() {
      if (this.dWX != null && this.dWX.exists() && this.dWX.isDirectory()) {
         ArrayList var1 = Lists.newArrayList();
         File[] var2 = this.dWX.listFiles();

         for (File var6 : var2) {
            if (var6.isDirectory()) {
               String var7 = var6.getName();
               o var8 = this.gM(var7);
               if (var8 != null && (var8.ayG() == 19132 || var8.ayG() == 19133)) {
                  boolean var9 = var8.ayG() != this.ayG();
                  String var10 = var8.alZ();
                  if (StringUtils.isEmpty(var10)) {
                     var10 = var7;
                  }

                  long var11 = 0L;
                  var1.add(new net.minecraft.world.storage.j(var7, var10, var8.aAe(), 0L, var8.IR(), var9, var8.aAh(), var8.axp()));
               }
            }
         }

         return var1;
      } else {
         throw new net.minecraft.client.a("Unable to read or access folder where game worlds are saved!");
      }
   }

   protected int ayG() {
      return 19133;
   }

   @Override
   public void ayH() {
      l.ayP();
   }

   @Override
   public net.minecraft.world.storage.d q(String var1, boolean var2) {
      return new d(this.dWX, var1, var2);
   }

   @Override
   public boolean gH(String var1) {
      o var2 = this.gM(var1);
      return var2 != null && var2.ayG() == 19132;
   }

   @Override
   public boolean gI(String var1) {
      o var2 = this.gM(var1);
      return var2 != null && var2.ayG() != this.ayG();
   }

   @Override
   public boolean b(String var1, be var2) {
      var2.bv(0);
      ArrayList var3 = Lists.newArrayList();
      ArrayList var4 = Lists.newArrayList();
      ArrayList var5 = Lists.newArrayList();
      File var6 = new File(this.dWX, var1);
      File var7 = new File(var6, "DIM-1");
      File var8 = new File(var6, "DIM1");
      dMH.info("Scanning folders...");
      this.a(var6, var3);
      if (var7.exists()) {
         this.a(var7, var4);
      }

      if (var8.exists()) {
         this.a(var8, var5);
      }

      int var9 = var3.size() + var4.size() + var5.size();
      dMH.info("Total conversion count is " + var9);
      o var10 = this.gM(var1);
      Object var11 = null;
      if (var10.axo() == ap.dHU) {
         var11 = new ak(net.minecraft.world.biome.j.dJw, 0.5F);
      } else {
         var11 = new aj(var10.awp(), var10.axo(), var10.aAy());
      }

      this.a(new File(var6, "region"), var3, (aj)var11, 0, var9, var2);
      this.a(new File(var7, "region"), var4, new ak(net.minecraft.world.biome.j.dJD, 0.0F), var3.size(), var9, var2);
      this.a(new File(var8, "region"), var5, new ak(net.minecraft.world.biome.j.dJE, 0.0F), var3.size() + var4.size(), var9, var2);
      var10.iP(19133);
      if (var10.axo() == ap.dHZ) {
         var10.a(ap.dHT);
      }

      this.gJ(var1);
      net.minecraft.world.storage.d var12 = this.q(var1, false);
      var12.b(var10);
      return true;
   }

   private void gJ(String var1) {
      File var2 = new File(this.dWX, var1);
      if (!var2.exists()) {
         dMH.warn("Unable to create level.dat_mcr backup");
      } else {
         File var3 = new File(var2, "level.dat");
         if (!var3.exists()) {
            dMH.warn("Unable to create level.dat_mcr backup");
         } else {
            File var4 = new File(var2, "level.dat_mcr");
            if (!var3.renameTo(var4)) {
               dMH.warn("Unable to create level.dat_mcr backup");
            }
         }
      }
   }

   private void a(File var1, Iterable<File> var2, aj var3, int var4, int var5, be var6) {
      for (File var8 : var2) {
         this.a(var1, var8, var3, var4, var5, var6);
         var4++;
         int var9 = (int)Math.round(100.0 * (double)var4 / (double)var5);
         var6.bv(var9);
      }
   }

   private void a(File var1, File var2, aj var3, int var4, int var5, be var6) {
      try {
         String var7 = var2.getName();
         j var8 = new j(var2);
         j var9 = new j(new File(var1, var7.substring(0, var7.length() - ".mcr".length()) + ".mca"));

         for (int var10 = 0; var10 < 32; var10++) {
            for (int var11 = 0; var11 < 32; var11++) {
               if (var8.bf(var10, var11) && !var9.bf(var10, var11)) {
                  DataInputStream var12 = var8.bb(var10, var11);
                  if (var12 == null) {
                     dMH.warn("Failed to fetch input stream");
                  } else {
                     n var13 = net.minecraft.nbt.a.a(var12);
                     var12.close();
                     n var14 = var13.eQ("Level");
                     f var15 = e.M(var14);
                     n var16 = new n();
                     n var17 = new n();
                     var16.b("Level", var17);
                     e.a(var15, var17, var3);
                     DataOutputStream var18 = var9.bc(var10, var11);
                     net.minecraft.nbt.a.a(var16, (DataOutput)var18);
                     var18.close();
                  }
               }
            }

            int var20 = (int)Math.round(100.0 * (double)(var4 * 1024) / (double)(var5 * 1024));
            int var21 = (int)Math.round(100.0 * (double)((var10 + 1) * 32 + var4 * 1024) / (double)(var5 * 1024));
            if (var21 > var20) {
               var6.bv(var21);
            }
         }

         var8.close();
         var9.close();
      } catch (IOException var19) {
         var19.printStackTrace();
      }
   }

   private void a(File var1, Collection<File> var2) {
      File var3 = new File(var1, "region");
      File[] var4 = var3.listFiles(new c(this));
      if (var4 != null) {
         Collections.addAll(var2, var4);
      }
   }
}
