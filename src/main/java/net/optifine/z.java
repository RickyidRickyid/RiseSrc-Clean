package net.optifine;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import net.minecraft.client.gui.bp;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class z {
   private String dWO = null;
   private String cdg = null;
   private aa ecB = null;
   private Map<ResourceLocation, ResourceLocation> ecC = null;
   private net.optifine.config.l dZn = null;
   private net.minecraft.world.biome.j[] dIl = null;
   private net.optifine.config.o dZf = null;
   private Boolean ecD = null;
   private Boolean ecE = null;
   private Boolean ecF = null;
   private Boolean ecG = null;
   private net.optifine.config.o ecH = null;
   private net.optifine.config.p[] ecI = null;
   private ab[] ecJ = null;
   private net.minecraft.item.b[] ecK = null;
   private static final ab[] ecL = new ab[]{ab.eds, ab.edt, ab.edu, ab.edv};
   private static final ab[] ecM = new ab[]{ab.edw, ab.edx};
   private static final ab[] ecN = new ab[0];
   private static final net.minecraft.item.b[] ecO = new net.minecraft.item.b[0];
   private static final ResourceLocation ecP = new ResourceLocation("textures/gui/container/anvil.png");
   private static final ResourceLocation ecQ = new ResourceLocation("textures/gui/container/beacon.png");
   private static final ResourceLocation ecR = new ResourceLocation("textures/gui/container/brewing_stand.png");
   private static final ResourceLocation ecS = new ResourceLocation("textures/gui/container/generic_54.png");
   private static final ResourceLocation ecT = new ResourceLocation("textures/gui/container/crafting_table.png");
   private static final ResourceLocation ecU = new ResourceLocation("textures/gui/container/horse.png");
   private static final ResourceLocation ecV = new ResourceLocation("textures/gui/container/dispenser.png");
   private static final ResourceLocation ecW = new ResourceLocation("textures/gui/container/enchanting_table.png");
   private static final ResourceLocation ecX = new ResourceLocation("textures/gui/container/furnace.png");
   private static final ResourceLocation ecY = new ResourceLocation("textures/gui/container/hopper.png");
   private static final ResourceLocation ecZ = new ResourceLocation("textures/gui/container/inventory.png");
   private static final ResourceLocation eda = new ResourceLocation("textures/gui/container/shulker_box.png");
   private static final ResourceLocation edb = new ResourceLocation("textures/gui/container/villager.png");

   public z(Properties var1, String var2) {
      net.optifine.config.a var3 = new net.optifine.config.a("CustomGuis");
      this.dWO = var3.gS(var2);
      this.cdg = var3.gT(var2);
      this.ecB = (aa)var3.a(var1.getProperty("container"), aa.values(), "container");
      this.ecC = a(var1, "texture", this.ecB, "textures/gui/", this.cdg);
      this.dZn = var3.ag("name", var1.getProperty("name"));
      this.dIl = var3.hO(var1.getProperty("biomes"));
      this.dZf = var3.hz(var1.getProperty("heights"));
      this.ecD = var3.hS(var1.getProperty("large"));
      this.ecE = var3.hS(var1.getProperty("trapped"));
      this.ecF = var3.hS(var1.getProperty("christmas"));
      this.ecG = var3.hS(var1.getProperty("ender"));
      this.ecH = var3.hz(var1.getProperty("levels"));
      this.ecI = var3.hT(var1.getProperty("professions"));
      ab[] var4 = a(this.ecB);
      this.ecJ = (ab[])var3.a(var1.getProperty("variants"), var4, "variants", ecN);
      this.ecK = hx(var1.getProperty("colors"));
   }

   private static ab[] a(aa var0) {
      return var0 == aa.edl ? ecL : (var0 == aa.edh ? ecM : new ab[0]);
   }

   private static net.minecraft.item.b[] hx(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.toLowerCase();
         String[] var1 = net.minecraft.src.a.V(var0, " ");
         net.minecraft.item.b[] var2 = new net.minecraft.item.b[var1.length];

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            net.minecraft.item.b var5 = hy(var4);
            if (var5 == null) {
               warn("Invalid color: " + var4);
               return ecO;
            }

            var2[var3] = var5;
         }

         return var2;
      }
   }

   private static net.minecraft.item.b hy(String var0) {
      if (var0 == null) {
         return null;
      } else {
         net.minecraft.item.b[] var1 = net.minecraft.item.b.values();

         for (int var2 = 0; var2 < var1.length; var2++) {
            net.minecraft.item.b var3 = var1[var2];
            if (var3.getName().equals(var0)) {
               return var3;
            }

            if (var3.yo().equals(var0)) {
               return var3;
            }
         }

         return null;
      }
   }

   private static ResourceLocation ab(String var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.trim();
         String var2 = net.optifine.util.ak.M(var0, var1);
         if (!var2.endsWith(".png")) {
            var2 = var2 + ".png";
         }

         return new ResourceLocation(var1 + "/" + var2);
      }
   }

   private static Map<ResourceLocation, ResourceLocation> a(Properties var0, String var1, aa var2, String var3, String var4) {
      HashMap var5 = new HashMap();
      String var6 = var0.getProperty(var1);
      if (var6 != null) {
         ResourceLocation var7 = b(var2);
         ResourceLocation var8 = ab(var6, var4);
         if (var7 != null && var8 != null) {
            var5.put(var7, var8);
         }
      }

      String var16 = var1 + ".";

      for (Object var9 : var0.keySet()) {
         String var10 = (String)var9;
         if (var10.startsWith(var16)) {
            String var11 = var10.substring(var16.length());
            var11 = var11.replace('\\', '/');
            var11 = net.optifine.util.aj.j(var11, "/", ".png");
            String var12 = var3 + var11 + ".png";
            String var13 = var0.getProperty(var10);
            ResourceLocation var14 = new ResourceLocation(var12);
            ResourceLocation var15 = ab(var13, var4);
            var5.put(var14, var15);
         }
      }

      return var5;
   }

   private static ResourceLocation b(aa var0) {
      switch (var0) {
         case edc:
            return ecP;
         case edd:
            return ecQ;
         case ede:
            return ecR;
         case edf:
            return ecS;
         case edg:
            return ecT;
         case edh:
            return ecV;
         case edi:
            return ecW;
         case edj:
            return ecX;
         case edk:
            return ecY;
         case edl:
            return ecU;
         case edm:
            return edb;
         case edn:
            return eda;
         case edo:
            return null;
         case edp:
            return ecZ;
         default:
            return null;
      }
   }

   public boolean ha(String var1) {
      if (this.dWO == null || this.dWO.length() <= 0) {
         warn("No name found: " + var1);
         return false;
      } else if (this.cdg == null) {
         warn("No base path found: " + var1);
         return false;
      } else if (this.ecB == null) {
         warn("No container found: " + var1);
         return false;
      } else if (this.ecC.isEmpty()) {
         warn("No texture found: " + var1);
         return false;
      } else if (this.ecI == net.optifine.config.a.eil) {
         warn("Invalid professions or careers: " + var1);
         return false;
      } else if (this.ecJ == ecN) {
         warn("Invalid variants: " + var1);
         return false;
      } else if (this.ecK == ecO) {
         warn("Invalid colors: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private static void warn(String var0) {
      net.minecraft.src.a.warn("[CustomGuis] " + var0);
   }

   private boolean a(aa var1, net.minecraft.util.b var2, net.minecraft.world.l var3) {
      if (this.ecB != var1) {
         return false;
      } else {
         if (this.dIl != null) {
            net.minecraft.world.biome.j var4 = var3.aF(var2);
            if (!net.optifine.config.k.a(var4, this.dIl)) {
               return false;
            }
         }

         return this.dZf == null || this.dZf.jt(var2.xg());
      }
   }

   public boolean a(aa var1, net.minecraft.util.b var2, net.minecraft.world.l var3, bp var4) {
      if (!this.a(var1, var2, var3)) {
         return false;
      } else {
         if (this.dZn != null) {
            String var5 = d(var4);
            if (!this.dZn.hY(var5)) {
               return false;
            }
         }

         switch (var1) {
            case edd:
               return this.a(var2, var3);
            case ede:
            case edg:
            default:
               return true;
            case edf:
               return this.b(var2, var3);
            case edh:
               return this.c(var2, var3);
         }
      }
   }

   public static String d(bp var0) {
      net.minecraft.world.p var1 = e(var0);
      return var1 == null ? null : var1.yJ().asc();
   }

   private static net.minecraft.world.p e(bp var0) {
      return (net.minecraft.world.p)(var0 instanceof net.minecraft.client.gui.inventory.b
         ? a(var0, net.optifine.reflect.g.euq)
         : (
            var0 instanceof net.minecraft.client.gui.inventory.g
               ? a(var0, net.optifine.reflect.g.eus)
               : (
                  var0 instanceof net.minecraft.client.gui.inventory.h
                     ? a(var0, net.optifine.reflect.g.euu)
                     : (
                        var0 instanceof net.minecraft.client.gui.inventory.n
                           ? ((net.minecraft.client.gui.inventory.n)var0).bAv
                           : (
                              var0 instanceof net.minecraft.client.gui.s
                                 ? a(var0, net.optifine.reflect.g.euw)
                                 : (
                                    var0 instanceof net.minecraft.client.gui.inventory.p
                                       ? a(var0, net.optifine.reflect.g.euy)
                                       : (var0 instanceof net.minecraft.client.gui.y ? a(var0, net.optifine.reflect.g.euA) : null)
                                 )
                           )
                     )
               )
         ));
   }

   private static net.minecraft.world.p a(bp var0, net.optifine.reflect.j var1) {
      Object var2 = net.optifine.reflect.g.a(var0, var1);
      return !(var2 instanceof net.minecraft.world.p) ? null : (net.minecraft.world.p)var2;
   }

   private boolean a(net.minecraft.util.b var1, net.minecraft.world.l var2) {
      if (!(var2.K(var1) instanceof net.minecraft.tileentity.j var4)) {
         return false;
      } else if (this.ecH != null) {
         net.minecraft.nbt.n var5 = new net.minecraft.nbt.n();
         var4.b(var5);
         int var6 = var5.eJ("Levels");
         return this.ecH.jt(var6);
      } else {
         return true;
      }
   }

   private boolean b(net.minecraft.util.b var1, net.minecraft.world.l var2) {
      net.minecraft.tileentity.d var3 = var2.K(var1);
      if (var3 instanceof net.minecraft.tileentity.m var5) {
         return this.a(var5, var1, var2);
      } else {
         return var3 instanceof net.minecraft.tileentity.w var4 ? this.a(var4, var1, var2) : false;
      }
   }

   private boolean a(net.minecraft.tileentity.m var1, net.minecraft.util.b var2, net.minecraft.world.l var3) {
      boolean var4 = var1.dvQ != null || var1.dvP != null || var1.dvO != null || var1.dvR != null;
      boolean var5 = var1.arg() == 1;
      boolean var6 = ac.edC;
      boolean var7 = false;
      return this.b(var4, var5, var6, false);
   }

   private boolean a(net.minecraft.tileentity.w var1, net.minecraft.util.b var2, net.minecraft.world.l var3) {
      return this.b(false, false, false, true);
   }

   private boolean b(boolean var1, boolean var2, boolean var3, boolean var4) {
      return (this.ecD == null || this.ecD == var1)
         && (this.ecE == null || this.ecE == var2)
         && (this.ecF == null || this.ecF == var3)
         && (this.ecG == null || this.ecG == var4);
   }

   private boolean c(net.minecraft.util.b var1, net.minecraft.world.l var2) {
      if (!(var2.K(var1) instanceof net.minecraft.tileentity.s var4)) {
         return false;
      } else if (this.ecJ != null) {
         ab var5 = this.a(var4);
         return net.minecraft.src.a.e(var5, this.ecJ);
      } else {
         return true;
      }
   }

   private ab a(net.minecraft.tileentity.s var1) {
      return var1 instanceof net.minecraft.tileentity.t ? ab.edx : ab.edw;
   }

   public boolean a(aa var1, Entity var2, net.minecraft.world.l var3) {
      if (!this.a(var1, var2.yY(), var3)) {
         return false;
      } else {
         if (this.dZn != null) {
            String var4 = var2.yH();
            if (!this.dZn.hY(var4)) {
               return false;
            }
         }

         switch (var1) {
            case edl:
               return this.b(var2, var3);
            case edm:
               return this.a(var2, var3);
            default:
               return true;
         }
      }
   }

   private boolean a(Entity var1, net.minecraft.world.l var2) {
      if (!(var1 instanceof net.minecraft.entity.passive.z var3)) {
         return false;
      } else if (this.ecI == null) {
         return true;
      } else {
         int var4 = var3.acc();
         int var5 = net.optifine.reflect.g.a(var3, net.optifine.reflect.g.eun, -1);
         if (var5 < 0) {
            return false;
         } else {
            boolean var6 = false;

            for (int var7 = 0; var7 < this.ecI.length; var7++) {
               net.optifine.config.p var8 = this.ecI[var7];
               if (var8.bJ(var4, var5)) {
                  var6 = true;
                  break;
               }
            }

            return var6;
         }
      }
   }

   private boolean b(Entity var1, net.minecraft.world.l var2) {
      if (!(var1 instanceof net.minecraft.entity.passive.f var3)) {
         return false;
      } else if (this.ecJ != null) {
         ab var4 = this.c(var3);
         return net.minecraft.src.a.e(var4, this.ecJ);
      } else {
         return true;
      }
   }

   private ab c(net.minecraft.entity.passive.f var1) {
      int var2 = var1.aaJ();
      switch (var2) {
         case 0:
            return ab.eds;
         case 1:
            return ab.edt;
         case 2:
            return ab.edu;
         default:
            return null;
      }
   }

   public aa aBo() {
      return this.ecB;
   }

   public ResourceLocation I(ResourceLocation var1) {
      ResourceLocation var2 = this.ecC.get(var1);
      return var2 == null ? var1 : var2;
   }

   @Override
   public String toString() {
      return "name: " + this.dWO + ", container: " + this.ecB + ", textures: " + this.ecC;
   }
}
