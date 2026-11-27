package net.minecraft.world.chunk.storage;

import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.n;
import net.minecraft.nbt.v;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.s;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class a implements h, net.minecraft.world.storage.e {
   private static final Logger dMC = LogManager.getLogger();
   private final Map<net.minecraft.world.b, n> dMD = new ConcurrentHashMap<>();
   private final Set<net.minecraft.world.b> dME = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private final File dMF;
   private boolean dMG = false;

   public a(File var1) {
      this.dMF = var1;
   }

   @Override
   public net.minecraft.world.chunk.a b(World var1, int var2, int var3) {
      net.minecraft.world.b var4 = new net.minecraft.world.b(var2, var3);
      n var5 = this.dMD.get(var4);
      if (var5 == null) {
         DataInputStream var6 = l.b(this.dMF, var2, var3);
         if (var6 == null) {
            return null;
         }

         var5 = net.minecraft.nbt.a.a(var6);
      }

      return this.a(var1, var2, var3, var5);
   }

   protected net.minecraft.world.chunk.a a(World var1, int var2, int var3, n var4) {
      if (!var4.C("Level", 10)) {
         dMC.error("Chunk file at " + var2 + "," + var3 + " is missing level data, skipping");
         return null;
      } else {
         n var5 = var4.eQ("Level");
         if (!var5.C("Sections", 9)) {
            dMC.error("Chunk file at " + var2 + "," + var3 + " is missing block data, skipping");
            return null;
         } else {
            net.minecraft.world.chunk.a var6 = this.a(var1, var5);
            if (!var6.aV(var2, var3)) {
               dMC.error(
                  "Chunk file at "
                     + var2
                     + ","
                     + var3
                     + " is in the wrong location; relocating. (Expected "
                     + var2
                     + ", "
                     + var3
                     + ", got "
                     + var6.dMa
                     + ", "
                     + var6.dMb
                     + ")"
               );
               var5.B("xPos", var2);
               var5.B("zPos", var3);
               var6 = this.a(var1, var5);
            }

            return var6;
         }
      }
   }

   @Override
   public void a(World var1, net.minecraft.world.chunk.a var2) {
      var1.awo();

      try {
         n var3 = new n();
         n var4 = new n();
         var3.b("Level", var4);
         this.a(var2, var1, var4);
         this.a(var2.ayo(), var3);
      } catch (Exception var5) {
         dMC.error("Failed to save chunk", (Throwable)var5);
      }
   }

   protected void a(net.minecraft.world.b var1, n var2) {
      if (!this.dME.contains(var1)) {
         this.dMD.put(var1, var2);
      }

      net.minecraft.world.storage.n.aAu().a(this);
   }

   @Override
   public boolean ayD() {
      if (this.dMD.isEmpty()) {
         if (this.dMG) {
            dMC.info("ThreadedAnvilChunkStorage ({}): All chunks are saved", this.dMF.getName());
         }

         return false;
      } else {
         net.minecraft.world.b var1 = this.dMD.keySet().iterator().next();

         boolean var2;
         try {
            this.dME.add(var1);
            n var3 = this.dMD.remove(var1);
            if (var3 != null) {
               try {
                  this.b(var1, var3);
               } catch (Exception var8) {
                  dMC.error("Failed to save chunk", (Throwable)var8);
               }
            }

            var2 = true;
         } finally {
            this.dME.remove(var1);
         }

         return var2;
      }
   }

   private void b(net.minecraft.world.b var1, n var2) {
      DataOutputStream var3 = l.c(this.dMF, var1.dFa, var1.dFb);
      net.minecraft.nbt.a.a(var2, (DataOutput)var3);
      var3.close();
   }

   @Override
   public void b(World var1, net.minecraft.world.chunk.a var2) {
   }

   @Override
   public void ayE() {
   }

   @Override
   public void HV() {
      try {
         this.dMG = true;

         while (true) {
            if (this.ayD()) {
            }
         }
      } finally {
         this.dMG = false;
      }
   }

   private void a(net.minecraft.world.chunk.a var1, World var2, n var3) {
      var3.a("V", (byte)1);
      var3.B("xPos", var1.dMa);
      var3.B("zPos", var1.dMb);
      var3.d("LastUpdate", var2.getTotalWorldTime());
      var3.a("HeightMap", var1.ayu());
      var3.o("TerrainPopulated", var1.ayx());
      var3.o("LightPopulated", var1.ayy());
      var3.d("InhabitedTime", var1.ayA());
      g[] var4 = var1.ayi();
      v var5 = new v();
      boolean var6 = !var2.dGB.awR();

      for (g var10 : var4) {
         if (var10 != null) {
            n var11 = new n();
            var11.a("Y", (byte)(var10.ayJ() >> 4 & 0xFF));
            byte[] var12 = new byte[var10.ayL().length];
            net.minecraft.world.chunk.i var13 = new net.minecraft.world.chunk.i();
            net.minecraft.world.chunk.i var14 = null;

            for (int var15 = 0; var15 < var10.ayL().length; var15++) {
               char var16 = var10.ayL()[var15];
               int var17 = var15 & 15;
               int var18 = var15 >> 8 & 15;
               int var19 = var15 >> 4 & 15;
               if (var16 >> '\f' != 0) {
                  if (var14 == null) {
                     var14 = new net.minecraft.world.chunk.i();
                  }

                  var14.u(var17, var18, var19, var16 >> '\f');
               }

               var12[var15] = (byte)(var16 >> 4 & 0xFF);
               var13.u(var17, var18, var19, var16 & 15);
            }

            var11.a("Blocks", var12);
            var11.a("Data", var13.ayC());
            if (var14 != null) {
               var11.a("Add", var14.ayC());
            }

            var11.a("BlockLight", var10.ayM().ayC());
            if (var6) {
               var11.a("SkyLight", var10.ayN().ayC());
            } else {
               var11.a("SkyLight", new byte[var10.ayM().ayC().length]);
            }

            var5.a(var11);
         }
      }

      var3.b("Sections", var5);
      var3.a("Biomes", var1.ayp());
      var1.cE(false);
      v var20 = new v();

      for (int var21 = 0; var21 < var1.ayw().length; var21++) {
         for (Entity var26 : var1.ayw()[var21]) {
            n var29 = new n();
            if (var26.k(var29)) {
               var1.cE(true);
               var20.a(var29);
            }
         }
      }

      var3.b("Entities", var20);
      v var22 = new v();

      for (net.minecraft.tileentity.d var27 : var1.ayv().values()) {
         n var30 = new n();
         var27.b(var30);
         var22.a(var30);
      }

      var3.b("TileEntities", var22);
      List var25 = var2.a(var1, false);
      if (var25 != null) {
         long var28 = var2.getTotalWorldTime();
         v var31 = new v();

         for (s var33 : var25) {
            n var34 = new n();
            ResourceLocation var35 = Block.aVt.y(var33.dg());
            var34.R("i", var35 == null ? "" : var35.toString());
            var34.B("x", var33.dFS.xf());
            var34.B("y", var33.dFS.xg());
            var34.B("z", var33.dFS.xj());
            var34.B("t", (int)(var33.dFT - var28));
            var34.B("p", var33.hH);
            var31.a(var34);
         }

         var3.b("TileTicks", var31);
      }
   }

   private net.minecraft.world.chunk.a a(World var1, n var2) {
      int var3 = var2.eJ("xPos");
      int var4 = var2.eJ("zPos");
      net.minecraft.world.chunk.a var5 = new net.minecraft.world.chunk.a(var1, var3, var4);
      var5.n(var2.eP("HeightMap"));
      var5.cB(var2.eR("TerrainPopulated"));
      var5.cC(var2.eR("LightPopulated"));
      var5.N(var2.eK("InhabitedTime"));
      v var6 = var2.D("Sections", 10);
      byte var7 = 16;
      g[] var8 = new g[16];
      boolean var9 = !var1.dGB.awR();

      for (int var10 = 0; var10 < var6.afE(); var10++) {
         n var11 = var6.gi(var10);
         byte var12 = var11.eH("Y");
         g var13 = new g(var12 << 4, var9);
         byte[] var14 = var11.eO("Blocks");
         net.minecraft.world.chunk.i var15 = new net.minecraft.world.chunk.i(var11.eO("Data"));
         net.minecraft.world.chunk.i var16 = var11.C("Add", 7) ? new net.minecraft.world.chunk.i(var11.eO("Add")) : null;
         char[] var17 = new char[var14.length];

         for (int var18 = 0; var18 < var17.length; var18++) {
            int var19 = var18 & 15;
            int var20 = var18 >> 8 & 15;
            int var21 = var18 >> 4 & 15;
            int var22 = var16 != null ? var16.T(var19, var20, var21) : 0;
            var17[var18] = (char)(var22 << 12 | (var14[var18] & 255) << 4 | var15.T(var19, var20, var21));
         }

         var13.a(var17);
         var13.a(new net.minecraft.world.chunk.i(var11.eO("BlockLight")));
         if (var9) {
            var13.b(new net.minecraft.world.chunk.i(var11.eO("SkyLight")));
         }

         var13.ayK();
         var8[var12] = var13;
      }

      var5.a(var8);
      if (var2.C("Biomes", 7)) {
         var5.m(var2.eO("Biomes"));
      }

      v var23 = var2.D("Entities", 10);
      if (var23 != null) {
         for (int var24 = 0; var24 < var23.afE(); var24++) {
            n var26 = var23.gi(var24);
            Entity var29 = net.minecraft.entity.n.a(var26, var1);
            var5.cE(true);
            if (var29 != null) {
               var5.aF(var29);
               Entity var32 = var29;

               for (n var35 = var26; var35.C("Riding", 10); var35 = var35.eQ("Riding")) {
                  Entity var37 = net.minecraft.entity.n.a(var35.eQ("Riding"), var1);
                  if (var37 != null) {
                     var5.aF(var37);
                     var32.E(var37);
                  }

                  var32 = var37;
               }
            }
         }
      }

      v var25 = var2.D("TileEntities", 10);
      if (var25 != null) {
         for (int var27 = 0; var27 < var25.afE(); var27++) {
            n var30 = var25.gi(var27);
            net.minecraft.tileentity.d var33 = net.minecraft.tileentity.d.D(var30);
            if (var33 != null) {
               var5.a(var33);
            }
         }
      }

      if (var2.C("TileTicks", 9)) {
         v var28 = var2.D("TileTicks", 10);
         if (var28 != null) {
            for (int var31 = 0; var31 < var28.afE(); var31++) {
               n var34 = var28.gi(var31);
               Block var36;
               if (var34.C("i", 8)) {
                  var36 = Block.ct(var34.eN("i"));
               } else {
                  var36 = Block.aK(var34.eJ("i"));
               }

               var1.b(new net.minecraft.util.b(var34.eJ("x"), var34.eJ("y"), var34.eJ("z")), var36, var34.eJ("t"), var34.eJ("p"));
            }
         }
      }

      return var5;
   }
}
