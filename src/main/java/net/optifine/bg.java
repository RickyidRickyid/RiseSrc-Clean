package net.optifine;

import java.util.Properties;
import net.minecraft.util.ResourceLocation;

public class bg {
   private String ehs = null;
   private ResourceLocation eht = null;
   private final int ehu;
   private int[] ehv = null;
   private ResourceLocation[] ehq = null;
   private int[] dZj = null;
   private net.minecraft.world.biome.j[] dIl = null;
   private net.optifine.config.o dZf = null;
   private net.optifine.config.o ehw = null;
   private boolean ehx = false;
   private net.optifine.config.l dZn = null;
   public int[] dZo = null;
   public int dZp = 1;
   private net.optifine.config.p[] ecI = null;
   private net.minecraft.item.b[] ehy = null;
   private Boolean ehz = null;
   private net.optifine.config.o ehA = null;
   private net.optifine.config.o ehB = null;
   private net.optifine.config.q[] ehC = null;

   public bg(Properties var1, String var2, ResourceLocation var3, int var4, String var5, net.optifine.config.a var6) {
      this.ehs = var2;
      this.eht = var3;
      this.ehu = var4;
      this.ehv = var6.hQ(var5);
      this.dZj = var6.hQ(var1.getProperty("weights." + var4));
      this.dIl = var6.hO(var1.getProperty("biomes." + var4));
      this.dZf = var6.hz(var1.getProperty("heights." + var4));
      if (this.dZf == null) {
         this.dZf = this.a(var1, var4);
      }

      String var7 = var1.getProperty("health." + var4);
      if (var7 != null) {
         this.ehx = var7.contains("%");
         var7 = var7.replace("%", "");
         this.ehw = var6.hz(var7);
      }

      this.dZn = var6.ag("name", var1.getProperty("name." + var4));
      this.ecI = var6.hT(var1.getProperty("professions." + var4));
      this.ehy = var6.a(var1.getProperty("collarColors." + var4), "collar color", net.optifine.config.a.eim);
      this.ehz = var6.hS(var1.getProperty("baby." + var4));
      this.ehA = var6.hz(var1.getProperty("moonPhase." + var4));
      this.ehB = var6.hz(var1.getProperty("dayTime." + var4));
      this.ehC = var6.a(var1.getProperty("weather." + var4), "weather." + var4, null);
   }

   private net.optifine.config.o a(Properties var1, int var2) {
      String var3 = var1.getProperty("minHeight." + var2);
      String var4 = var1.getProperty("maxHeight." + var2);
      if (var3 == null && var4 == null) {
         return null;
      } else {
         int var5 = 0;
         if (var3 != null) {
            var5 = net.minecraft.src.a.x(var3, -1);
            if (var5 < 0) {
               net.minecraft.src.a.warn("Invalid minHeight: " + var3);
               return null;
            }
         }

         int var6 = 256;
         if (var4 != null) {
            var6 = net.minecraft.src.a.x(var4, -1);
            if (var6 < 0) {
               net.minecraft.src.a.warn("Invalid maxHeight: " + var4);
               return null;
            }
         }

         if (var6 < 0) {
            net.minecraft.src.a.warn("Invalid minHeight, maxHeight: " + var3 + ", " + var4);
            return null;
         } else {
            net.optifine.config.o var7 = new net.optifine.config.o();
            var7.a(new net.optifine.config.n(var5, var6));
            return var7;
         }
      }
   }

   public boolean ha(String var1) {
      if (this.ehv == null || this.ehv.length == 0) {
         net.minecraft.src.a.warn("Invalid skins for rule: " + this.ehu);
         return false;
      } else if (this.ehq != null) {
         return true;
      } else {
         this.ehq = new ResourceLocation[this.ehv.length];
         boolean var2 = this.ehs.startsWith("mcpatcher/mob/");
         ResourceLocation var3 = bd.d(this.eht, var2);
         if (var3 == null) {
            net.minecraft.src.a.warn("Invalid path: " + this.eht.aum());
            return false;
         } else {
            for (int var4 = 0; var4 < this.ehq.length; var4++) {
               int var5 = this.ehv[var4];
               if (var5 <= 1) {
                  this.ehq[var4] = this.eht;
               } else {
                  ResourceLocation var6 = bd.b(var3, var5);
                  if (var6 == null) {
                     net.minecraft.src.a.warn("Invalid path: " + this.eht.aum());
                     return false;
                  }

                  if (!net.minecraft.src.a.F(var6)) {
                     net.minecraft.src.a.warn("Texture not found: " + var6.aum());
                     return false;
                  }

                  this.ehq[var4] = var6;
               }
            }

            if (this.dZj != null) {
               if (this.dZj.length > this.ehq.length) {
                  net.minecraft.src.a.warn("More weights defined than skins, trimming weights: " + var1);
                  int[] var7 = new int[this.ehq.length];
                  System.arraycopy(this.dZj, 0, var7, 0, var7.length);
                  this.dZj = var7;
               }

               if (this.dZj.length < this.ehq.length) {
                  net.minecraft.src.a.warn("Less weights defined than skins, expanding weights: " + var1);
                  int[] var8 = new int[this.ehq.length];
                  System.arraycopy(this.dZj, 0, var8, 0, this.dZj.length);
                  int var10 = net.optifine.util.z.u(this.dZj);

                  for (int var12 = this.dZj.length; var12 < var8.length; var12++) {
                     var8[var12] = var10;
                  }

                  this.dZj = var8;
               }

               this.dZo = new int[this.dZj.length];
               int var9 = 0;

               for (int var11 = 0; var11 < this.dZj.length; var11++) {
                  if (this.dZj[var11] < 0) {
                     net.minecraft.src.a.warn("Invalid weight: " + this.dZj[var11]);
                     return false;
                  }

                  var9 += this.dZj[var11];
                  this.dZo[var11] = var9;
               }

               this.dZp = var9;
               if (this.dZp <= 0) {
                  net.minecraft.src.a.warn("Invalid sum of all weights: " + var9);
                  this.dZp = 1;
               }
            }

            if (this.ecI == net.optifine.config.a.eil) {
               net.minecraft.src.a.warn("Invalid professions or careers: " + var1);
               return false;
            } else if (this.ehy == net.optifine.config.a.eim) {
               net.minecraft.src.a.warn("Invalid collar colors: " + var1);
               return false;
            } else {
               return true;
            }
         }
      }
   }

   public boolean a(at var1) {
      if (this.dIl != null && !net.optifine.config.k.a(var1.aCg(), this.dIl)) {
         return false;
      } else {
         if (this.dZf != null) {
            net.minecraft.util.b var2 = var1.aCf();
            if (var2 != null && !this.dZf.jt(var2.xg())) {
               return false;
            }
         }

         if (this.ehw != null) {
            int var10 = var1.aCh();
            if (this.ehx) {
               int var3 = var1.aCi();
               if (var3 > 0) {
                  var10 = (int)((double)(var10 * 100) / (double)var3);
               }
            }

            if (!this.ehw.jt(var10)) {
               return false;
            }
         }

         if (this.dZn != null) {
            String var11 = var1.getName();
            if (!this.dZn.hY(var11)) {
               return false;
            }
         }

         if (this.ecI != null && var1 instanceof be var12 && var12.dl() instanceof net.minecraft.entity.passive.z var4) {
            int var5 = var4.acc();
            int var6 = net.optifine.reflect.g.a(var4, net.optifine.reflect.g.eun, -1);
            if (var5 < 0 || var6 < 0) {
               return false;
            }

            boolean var7 = false;

            for (int var8 = 0; var8 < this.ecI.length; var8++) {
               net.optifine.config.p var9 = this.ecI[var8];
               if (var9.bJ(var5, var6)) {
                  var7 = true;
                  break;
               }
            }

            if (!var7) {
               return false;
            }
         }

         if (this.ehy != null && var1 instanceof be var13 && var13.dl() instanceof net.minecraft.entity.passive.ai var24) {
            if (!var24.abX()) {
               return false;
            }

            net.minecraft.item.b var26 = var24.acp();
            if (!net.minecraft.src.a.e(var26, this.ehy)) {
               return false;
            }
         }

         if (this.ehz != null && var1 instanceof be var14 && var14.dl() instanceof net.minecraft.entity.p var25 && var25.Vl() != this.ehz) {
            return false;
         }

         if (this.ehA != null) {
            net.minecraft.client.multiplayer.j var15 = net.minecraft.src.a.BL().bkd;
            if (var15 != null) {
               int var21 = var15.awe();
               if (!this.ehA.jt(var21)) {
                  return false;
               }
            }
         }

         if (this.ehB != null) {
            net.minecraft.client.multiplayer.j var16 = net.minecraft.src.a.BL().bkd;
            if (var16 != null) {
               int var22 = (int)var16.awt().getWorldTime();
               if (!this.ehB.jt(var22)) {
                  return false;
               }
            }
         }

         if (this.ehC != null) {
            net.minecraft.client.multiplayer.j var17 = net.minecraft.src.a.BL().bkd;
            if (var17 != null) {
               net.optifine.config.q var23 = net.optifine.config.q.a(var17, 0.0F);
               return net.optifine.util.b.c(this.ehC, var23);
            }
         }

         return true;
      }
   }

   public ResourceLocation c(ResourceLocation var1, int var2) {
      if (this.ehq != null && this.ehq.length != 0) {
         int var3 = 0;
         if (this.dZj == null) {
            var3 = var2 % this.ehq.length;
         } else {
            int var4 = var2 % this.dZp;

            for (int var5 = 0; var5 < this.dZo.length; var5++) {
               if (this.dZo[var5] > var4) {
                  var3 = var5;
                  break;
               }
            }
         }

         return this.ehq[var3];
      } else {
         return var1;
      }
   }
}
