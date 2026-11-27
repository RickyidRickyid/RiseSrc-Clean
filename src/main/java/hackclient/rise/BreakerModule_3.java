package hackclient.rise;

import java.awt.Color;
import java.util.ArrayList;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBed;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

@gm(
   aliases = {"module.player.breaker.name"},
   description = "module.player.breaker.description",
   category = Category.PLAYER
)
public class BreakerModule_3 extends gj {
   public final BooleanModeValue ahA = new BooleanModeValue("Mode", this)
      .add(new SubMode("Through Walls"))
      .add(new SubMode("Surroundings"))
      .cr("Through Walls");
   private final NumberValue ahB = new NumberValue("Range", this, 4, 1, 5, 0.1);
   public final BooleanValue ahC = new BooleanValue("Rotate", this, true);
   public final BooleanValue ahD = new BooleanValue("Movement Correction", this, false);
   public final BooleanValue ahE = new BooleanValue("Whitelist Friendly Bed", this, false);
   public final BooleanValue ahF = new BooleanValue("Aura Check", this, false);
   private final NumberValue ahG = new NumberValue("FastBreak", this, 0, 0, 1, 0.1);
   private final NumberValue ahH = new NumberValue("FastBreak bed", this, 0, 0, 1, 0.1);
   private final NumberValue ahI = new NumberValue("Air Multiplier", this, 1, 0, 3, 0.1);
   private float ahJ;
   private float ahK;
   private int BX;
   private boolean ahL = true;
   private int ahM;
   private int adA;
   private int ahN;
   private Vec3 ahO;
   private net.minecraft.util.b ahP;
   private net.minecraft.util.b ahQ;
   boolean ahR = false;
   @EventLink(
      cH = 4
   )
   public final dk<fh> ahS = var1 -> this.ahL = true;
   @EventLink(
      cH = 4
   )
   public final dk<Event_fe> ahT = var1 -> {
      if (aHu.bki.getDistance(var1.getPosX(), var1.getPosY(), var1.getPosZ()) > 30.0) {
         if (this.ahL) {
            this.ahL = false;
            cg.e("Breaker", "Whitelisted bed");
         }

         this.ahO = new Vec3(var1.getPosX(), var1.getPosY(), var1.getPosZ());
      }
   };
   @EventLink(
      cH = 4
   )
   public final dk<Event_ek> ahU = var1 -> {
      gj var2 = this.e(ScaffoldModule.class);
      if (var2 != null && !var2.isEnabled()) {
         net.minecraft.client.entity.c var3 = aHu.bki;
         this.BX++;
         this.adA--;
         if (this.adA <= 0 && (!this.ahE.xq() || this.ahO == null || !(var3.O(this.ahO.dDW, this.ahO.dDX, this.ahO.dDY) < 1500.0))) {
            boolean var4 = false;
            int var5 = 0;
            int var6 = 0;
            int var7 = 0;

            for (int var8 = -this.ahB.xq().intValue() + 1; var8 <= this.ahB.xq().intValue() + 1; var8++) {
               for (int var9 = -this.ahB.xq().intValue() + 1; var9 <= this.ahB.xq().intValue() + 1; var9++) {
                  for (int var10 = -this.ahB.xq().intValue() + 1; var10 <= this.ahB.xq().intValue() + 1; var10++) {
                     Block var11 = aiv.q((double)var8, (double)var9, (double)var10);
                     if (var11 instanceof BlockBed) {
                        var4 = true;
                        var5 = var8;
                        var6 = var9;
                        var7 = var10;
                        net.minecraft.util.b var12 = new net.minecraft.util.b(var3.gW + (double)var8, var3.gX + (double)var9, var3.gY + (double)var10);
                        if (this.ahK <= 0.0F) {
                           if (this.ahP != null) {
                              if (var12.i(aHu.bki.yY()) < this.ahP.i(aHu.bki.yY())) {
                                 this.ahP = var12;
                              }
                           } else {
                              this.ahP = var12;
                           }
                        }
                     }
                  }
               }
            }

            ArrayList<net.minecraft.util.b> var14 = new ArrayList<>();
            if (var4) {
               this.ahR = true;
               int var15 = 0;
               var14.add(new net.minecraft.util.b(var5 + 1, var6, var7));
               var14.add(new net.minecraft.util.b(var5 - 1, var6, var7));
               var14.add(new net.minecraft.util.b(var5, var6, var7 + 1));
               var14.add(new net.minecraft.util.b(var5, var6, var7 - 1));
               var14.add(new net.minecraft.util.b(var5, var6 + 1, var7));

               for (int var16 = 0; var16 < var14.size(); var16++) {
                  net.minecraft.util.b var20 = (net.minecraft.util.b)var14.get(var16);
                  Block var24 = aiv.q((double)var20.xf(), (double)var20.xg(), (double)var20.xj());
                  if (var24 instanceof BlockBed) {
                     var14.remove(var16);
                     var14.add(new net.minecraft.util.b(var20.xf() + 1, var20.xg(), var20.xj()));
                     var14.add(new net.minecraft.util.b(var20.xf() - 1, var20.xg(), var20.xj()));
                     var14.add(new net.minecraft.util.b(var20.xf(), var20.xg(), var20.xj() + 1));
                     var14.add(new net.minecraft.util.b(var20.xf(), var20.xg(), var20.xj() - 1));
                     var14.add(new net.minecraft.util.b(var20.xf(), var20.xg() + 1, var20.xj()));
                     break;
                  }
               }

               for (int var17 = 0; var17 < var14.size(); var17++) {
                  net.minecraft.util.b var21 = (net.minecraft.util.b)var14.get(var17);
                  Block var25 = aiv.q((double)var21.xf(), (double)var21.xg(), (double)var21.xj());
                  if (var25 instanceof BlockAir) {
                     var15++;
                  }
               }

               if (var15 <= 0 && this.ahA.xq().getName().equals("Surroundings")) {
                  float var18 = 1.0E8F;

                  for (net.minecraft.util.b var26 : var14) {
                     Block var13 = aiv.q((double)var26.xf(), (double)var26.xg(), (double)var26.xj());
                     if (var13.xZ() < var18 && !(var13 instanceof BlockBed)) {
                        var18 = var13.xZ();
                        if (this.ahK <= 0.0F) {
                           this.ahQ = new net.minecraft.util.b(var3.gW + (double)var26.xf(), var3.gX + (double)var26.xg(), var3.gY + (double)var26.xj());
                        }
                     }
                  }

                  for (int var23 = 0; var23 < var14.size(); var23++) {
                     net.minecraft.util.b var27 = (net.minecraft.util.b)var14.get(var23);
                     Block var28 = aiv.q((double)var27.xf(), (double)var27.xg(), (double)var27.xj());
                     if (var18 == var28.xZ() && var27.b(var3.yY()).j(var3.yY()) < this.ahQ.j(var3.yY()) && this.ahK <= 0.0F) {
                        this.ahQ = new net.minecraft.util.b(var3.gW + (double)var27.xf(), var3.gX + (double)var27.xg(), var3.gY + (double)var27.xj());
                     }
                  }
               } else {
                  this.ahQ = this.ahP;
               }

               if (this.ahQ.j(var3.yY()) <= (double)this.ahB.xq().floatValue()) {
                  if (this.ahC.xq()) {
                     this.q(this.ahQ);
                  }

                  int var19 = aiy.v(this.ahQ);
                  if (var19 != -1) {
                     ahu.m(new net.minecraft.network.play.client.l(var19));
                  }

                  if (var19 != -1) {
                     this.ahJ = aiy.a(var3, aHu.bkd, this.ahQ, var19);
                  } else {
                     net.minecraft.client.multiplayer.j var10002 = aHu.bkd;
                     net.minecraft.util.b var10003 = this.ahQ;
                     bu var10004 = this.d(bu.class);
                     this.ahJ = aiy.a(var3, var10002, var10003, bu.bQ());
                  }

                  if (!aHu.bki.aO) {
                     this.ahJ = this.ahJ * this.ahI.xq().floatValue();
                  }

                  if (this.ahK == 0.0F) {
                     ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.dep, this.ahQ, net.minecraft.util.ao.dzG));
                  }

                  aHu.bki.swingItem();
                  this.ahK = this.ahK + this.ahJ;
                  aHu.bkd.b(var3.getEntityId(), this.ahQ, (int)(this.ahK * 10.0F - 1.0F));
                  if (this.ahK
                     >= (
                        aiv.q((double)this.ahQ.xf(), (double)this.ahQ.xg(), (double)this.ahQ.xj()) instanceof BlockBed
                           ? 1.0F - this.ahH.xq().floatValue()
                           : 1.0F - this.ahG.xq().floatValue()
                     )) {
                     this.ahK = 0.0F;
                     ahu.m(new net.minecraft.network.play.client.i(net.minecraft.network.play.client.j.der, this.ahQ, net.minecraft.util.ao.dzG));
                     aHu.bjS.d(this.ahQ, net.minecraft.util.ao.dzH);
                  }

                  if (var19 != -1) {
                     bu var29 = this.d(bu.class);
                     ahu.m(new net.minecraft.network.play.client.l(bu.bQ()));
                  }
               }
            } else {
               if (this.ahR) {
                  this.ahK = 0.0F;
               }

               this.ahR = false;
            }

            aHu.bjS.bGV = this.ahK;
         }
      }
   };
   @EventLink
   public final dk<Event_er> ahV = var1 -> {
      if (this.ahE.xq()) {
         this.BX = 0;
      } else if (this.BX < 10) {
         this.BX++;
      }

      if (this.BX < 10) {
         this.ahR = true;
      } else {
         this.ahR = false;
      }
   };
   @EventLink
   public final dk<ft> ahW = var1 -> {
      if (this.ahR) {
         ScaledResolution var2 = var1.dz();
         double var3 = (double)var2.getScaledHeight() * 0.8;
         RenderUtil.a(
            (double)(((float)var2.getScaledWidth() - aHu.bjS.bGV * 100.0F) / 2.0F),
            var3,
            (double)(aHu.bjS.bGV * 100.0F),
            10.0,
            4.0,
            this.sj().sk(),
            this.sj().sl(),
            true
         );
         RenderUtil.e(Color.WHITE);
      }
   };
   @EventLink
   public final dk<Event_fu> ahX = var1 -> {
      if (this.ahR) {
         try {
            double var10000 = (double)this.ahQ.xf();
            aHu.Cr();
            double var2 = var10000 - RenderManager.bYY;
            var10000 = (double)this.ahQ.xg();
            aHu.Cr();
            double var4 = var10000 - RenderManager.bYZ;
            var10000 = (double)this.ahQ.xj();
            aHu.Cr();
            double var6 = var10000 - RenderManager.bZa;
            double var8 = var2 + 1.0;
            double var10 = var4 + 1.0;
            double var12 = var6 + 1.0;
            this.a(var2, var4, var6, var8, var10, var12);
         } catch (NullPointerException var14) {
         }
      }
   };

   @Override
   public void onDisable() {
      aHu.bjS.bGV = 0.0F;
   }

   @Override
   public void onEnable() {
      this.ahJ = 0.0F;
      this.ahK = 0.0F;
   }

   private void a(double var1, double var3, double var5, double var7, double var9, double var11) {
      GL11.glPushMatrix();
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      GL11.glLineWidth(2.0F);
      GL11.glBegin(1);
      if (this.ahP == this.ahQ) {
         GL11.glColor3f(255.0F, 0.0F, 0.0F);
      } else {
         GL11.glColor3f(255.0F, 255.0F, 255.0F);
      }

      GL11.glVertex3d(var1, var3, var5);
      GL11.glVertex3d(var7, var3, var5);
      GL11.glVertex3d(var7, var3, var5);
      GL11.glVertex3d(var7, var9, var5);
      GL11.glVertex3d(var7, var9, var5);
      GL11.glVertex3d(var1, var9, var5);
      GL11.glVertex3d(var1, var9, var5);
      GL11.glVertex3d(var1, var3, var5);
      GL11.glVertex3d(var1, var3, var5);
      GL11.glVertex3d(var1, var3, var11);
      GL11.glVertex3d(var7, var3, var5);
      GL11.glVertex3d(var7, var3, var11);
      GL11.glVertex3d(var7, var9, var5);
      GL11.glVertex3d(var7, var9, var11);
      GL11.glVertex3d(var1, var9, var5);
      GL11.glVertex3d(var1, var9, var11);
      GL11.glVertex3d(var1, var3, var11);
      GL11.glVertex3d(var7, var3, var11);
      GL11.glVertex3d(var7, var3, var11);
      GL11.glVertex3d(var7, var9, var11);
      GL11.glVertex3d(var7, var9, var11);
      GL11.glVertex3d(var1, var9, var11);
      GL11.glVertex3d(var1, var9, var11);
      GL11.glVertex3d(var1, var3, var11);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glDisable(2848);
      GL11.glPopMatrix();
   }

   public void q(net.minecraft.util.b var1) {
      if (this.ahC.xq()) {
         Vector2f var2 = ajj.w(var1);
         bs.a(var2, 10.0, this.ahD.xq() ? cb.gH : cb.gG);
         aHu.bkA.a(var1);
         aHu.bkA.dCL = net.minecraft.util.ao.dzH;
         aHu.bkA.dei = new Vec3(Math.random(), 1.0, Math.random());
         aHu.bkA.dCK = net.minecraft.util.cf.dCO;
      }
   }

   @Generated
   public boolean kJ() {
      return this.ahR;
   }
}
