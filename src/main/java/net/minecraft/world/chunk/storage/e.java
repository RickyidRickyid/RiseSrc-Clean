package net.minecraft.world.chunk.storage;

import net.minecraft.nbt.n;
import net.minecraft.nbt.v;
import net.minecraft.world.biome.aj;

public class e {
   public static f M(n var0) {
      int var1 = var0.eJ("xPos");
      int var2 = var0.eJ("zPos");
      f var3 = new f(var1, var2);
      var3.dMO = var0.eO("Blocks");
      var3.dMN = new i(var0.eO("Data"), 7);
      var3.dMM = new i(var0.eO("SkyLight"), 7);
      var3.dML = new i(var0.eO("BlockLight"), 7);
      var3.dMK = var0.eO("HeightMap");
      var3.dMJ = var0.eR("TerrainPopulated");
      var3.dMP = var0.D("Entities", 10);
      var3.dMQ = var0.D("TileEntities", 10);
      var3.dMR = var0.D("TileTicks", 10);

      try {
         var3.dMI = var0.eK("LastUpdate");
      } catch (ClassCastException var5) {
         var3.dMI = (long)var0.eJ("LastUpdate");
      }

      return var3;
   }

   public static void a(f var0, n var1, aj var2) {
      var1.B("xPos", var0.dMS);
      var1.B("zPos", var0.dMT);
      var1.d("LastUpdate", var0.dMI);
      int[] var3 = new int[var0.dMK.length];

      for (int var4 = 0; var4 < var0.dMK.length; var4++) {
         var3[var4] = var0.dMK[var4];
      }

      var1.a("HeightMap", var3);
      var1.o("TerrainPopulated", var0.dMJ);
      v var16 = new v();

      for (int var5 = 0; var5 < 8; var5++) {
         boolean var6 = true;

         for (int var7 = 0; var7 < 16 && var6; var7++) {
            for (int var8 = 0; var8 < 16 && var6; var8++) {
               for (int var9 = 0; var9 < 16; var9++) {
                  int var10 = var7 << 11 | var9 << 7 | var8 + (var5 << 4);
                  byte var11 = var0.dMO[var10];
                  if (var11 != 0) {
                     var6 = false;
                     break;
                  }
               }
            }
         }

         if (!var6) {
            byte[] var19 = new byte[4096];
            net.minecraft.world.chunk.i var21 = new net.minecraft.world.chunk.i();
            net.minecraft.world.chunk.i var23 = new net.minecraft.world.chunk.i();
            net.minecraft.world.chunk.i var24 = new net.minecraft.world.chunk.i();

            for (int var25 = 0; var25 < 16; var25++) {
               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     int var14 = var25 << 11 | var13 << 7 | var12 + (var5 << 4);
                     byte var15 = var0.dMO[var14];
                     var19[var12 << 8 | var13 << 4 | var25] = (byte)(var15 & 255);
                     var21.u(var25, var12, var13, var0.dMN.T(var25, var12 + (var5 << 4), var13));
                     var23.u(var25, var12, var13, var0.dMM.T(var25, var12 + (var5 << 4), var13));
                     var24.u(var25, var12, var13, var0.dML.T(var25, var12 + (var5 << 4), var13));
                  }
               }
            }

            n var26 = new n();
            var26.a("Y", (byte)(var5 & 0xFF));
            var26.a("Blocks", var19);
            var26.a("Data", var21.ayC());
            var26.a("SkyLight", var23.ayC());
            var26.a("BlockLight", var24.ayC());
            var16.a(var26);
         }
      }

      var1.b("Sections", var16);
      byte[] var17 = new byte[256];
      net.minecraft.util.g var18 = new net.minecraft.util.g();

      for (int var20 = 0; var20 < 16; var20++) {
         for (int var22 = 0; var22 < 16; var22++) {
            var18.E(var0.dMS << 4 | var20, 0, var0.dMT << 4 | var22);
            var17[var22 << 4 | var20] = (byte)(var2.b(var18, net.minecraft.world.biome.j.dKj).dKE & 0xFF);
         }
      }

      var1.a("Biomes", var17);
      var1.b("Entities", var0.dMP);
      var1.b("TileEntities", var0.dMQ);
      if (var0.dMR != null) {
         var1.b("TileTicks", var0.dMR);
      }
   }
}
