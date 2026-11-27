package com.alan.clients.script.api;

import com.alan.clients.script.api.wrapper.impl.ScriptEntity;
import com.alan.clients.script.api.wrapper.impl.ScriptEntityLiving;
import com.alan.clients.script.api.wrapper.impl.ScriptInventory;
import com.alan.clients.script.api.wrapper.impl.ScriptItemStack;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector2f;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector3d;
import hackclient.rise.ClickGUI;
import hackclient.rise.EventLink;
import hackclient.rise.Event_ff;
import hackclient.rise.Vector2f;
import hackclient.rise.Vector3d;
import hackclient.rise.a;
import hackclient.rise.aep;
import hackclient.rise.ain;
import hackclient.rise.ait;
import hackclient.rise.aiv;
import hackclient.rise.ajj;
import hackclient.rise.bg;
import hackclient.rise.bk;
import hackclient.rise.bs;
import hackclient.rise.bu;
import hackclient.rise.cb;
import hackclient.rise.dk;
import net.minecraft.client.d;
import net.minecraft.client.gui.f;
import net.minecraft.client.gui.inventory.h;
import net.minecraft.client.gui.inventory.q;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.item.cp;
import net.minecraft.item.cq;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.util.ce;
import net.minecraft.util.cf;

public class PlayerAPI extends ScriptEntityLiving {
   @EventLink
   public final dk<Event_ff> onTick = var1 -> {
      if (this.wrapped == null || this.wrapped != MC.bki) {
         this.wrapped = this.wrappedLiving = MC.bki;
      }
   };

   public PlayerAPI() {
      super(MC.bki);
      a.a.e().b(this);
   }

   public String getName() {
      return MC.BX().bX();
   }

   public String getPlayerID() {
      return MC.BX().getPlayerID();
   }

   public boolean isOnGround() {
      return MC.bki.aO;
   }

   public boolean isMoving() {
      return ait.isMoving();
   }

   public void jump() {
      MC.bki.jump();
   }

   public void strafe() {
      ait.strafe();
   }

   public void strafe(double var1) {
      ait.strafe(var1);
   }

   public float getForward() {
      return MC.bki.cyp;
   }

   public float getStrafe() {
      return MC.bki.cyo;
   }

   public double getSpeed() {
      return ait.speed();
   }

   public void stop() {
      ait.stop();
   }

   public void setPosition(double var1, double var3, double var5) {
      MC.bki.setPosition(var1, var3, var5);
   }

   public void setPosition(ScriptVector3d var1) {
      this.setPosition(var1.getX(), var1.getY(), var1.getZ());
   }

   public void setMotion(double var1, double var3, double var5) {
      MC.bki.uf = var1;
      MC.bki.ug = var3;
      MC.bki.uh = var5;
   }

   public int getUseItemProgress() {
      return MC.bki.act();
   }

   @Override
   public void setMotionY(double var1) {
      MC.bki.ug = var1;
   }

   @Override
   public void setMotionX(double var1) {
      MC.bki.uf = var1;
   }

   @Override
   public void setMotionZ(double var1) {
      MC.bki.uh = var1;
   }

   @Override
   public void setMotion(ScriptVector3d var1) {
      this.setMotion(var1.getX(), var1.getY(), var1.getZ());
   }

   public void leftClick() {
      MC.Bz();
   }

   public void rightClick() {
      MC.BA();
   }

   public void attackEntity(ScriptEntityLiving var1) {
      MC.bjS.a(MC.bki, MC.bkd.cn(var1.getEntityId()));
   }

   public void swingItem() {
      MC.bki.swingItem();
   }

   public void message(String var1) {
      if (MC.bki != null && MC.bkd != null) {
         MC.bki.sendChatMessage(var1);
      }
   }

   public void setRotation(ScriptVector2f var1, double var2, boolean var4) {
      bs.a(new Vector2f(var1.getX(), var1.getY()), var2, var4 ? cb.gH : cb.gG);
   }

   public void setRotation(float var1, float var2) {
      bs.a(new Vector2f(var1, var2), 10.0, cb.gH);
   }

   public void setHeldItem(int var1, boolean var2) {
      bu var10000 = a.a.h().b(bu.class);
      bu.setSlot(var1);
   }

   public double[] getLerpedPosition() {
      return new double[]{
         MC.bki.cvC + (MC.bki.gW - MC.bki.cvC) * (double)MC.bka.caw,
         MC.bki.cvD + (MC.bki.gX - MC.bki.cvD) * (double)MC.bka.caw,
         MC.bki.cvE + (MC.bki.gY - MC.bki.cvE) * (double)MC.bka.caw
      };
   }

   public void setSlot(int var1) {
      MC.bki.cLn.cMU = var1;
   }

   public void setHeldItem(int var1) {
      bu var10000 = a.a.h().b(bu.class);
      bu.setSlot(var1);
   }

   @Override
   public ScriptItemStack getHeldItemStack() {
      bu var10002 = a.a.h().b(bu.class);
      return new ScriptItemStack(bu.bO());
   }

   public ScriptItemStack getClientHeldItemStack() {
      return new ScriptItemStack(MC.bki.VW());
   }

   public int getClientHeldItemSlot() {
      return MC.bki.cLn.cMU;
   }

   public void itemDamage() {
      bg.damage(true);
   }

   public void damage(boolean var1, float var2) {
      if (!var1) {
         bk.a(var2);
      } else {
         ain.ad(0.5);
      }
   }

   @Override
   public int getHurtTime() {
      return MC.bki.cxN;
   }

   public void damage(boolean var1) {
      this.damage(var1, 1.0F);
   }

   public void fakeDamage() {
      aiv.fakeDamage();
   }

   public boolean isUsingItem() {
      return d.BL().bki.isUsingItem();
   }

   public boolean isHoldingSword() {
      ItemStack var1 = d.BL().bki.VW();
      return var1 != null && var1.bP() instanceof cp;
   }

   public boolean isHoldingTool() {
      ItemStack var1 = d.BL().bki.VW();
      return var1 != null && var1.bP() instanceof cq;
   }

   public boolean isHoldingBlock() {
      ItemStack var1 = d.BL().bki.VW();
      return var1 != null && var1.bP() instanceof af;
   }

   public boolean isHoldingFood() {
      ItemStack var1 = d.BL().bki.VW();
      return var1 != null && var1.bP() instanceof net.minecraft.item.bg;
   }

   public ScriptVector2f calculateRotations(ScriptVector3d var1) {
      Vector2f var2 = ajj.d(new Vector3d(var1.getX(), var1.getY(), var1.getZ()));
      return new ScriptVector2f(var2.x, var2.y);
   }

   public ScriptVector2f calculateRotations(ScriptEntity var1) {
      ScriptVector3d var2 = var1.getPosition();
      var2.add(new ScriptVector3d(0.0, 1.8, 0.0));
      return this.calculateRotations(var2);
   }

   public boolean mouseOverEntity(ScriptEntity var1, int var2) {
      ce var3 = aep.c(bs.fk, (double)var2);
      return var3 != null && var3.dCK == cf.dCP ? var3.dCM != null && var3.dCM.getEntityId() == var1.getEntityId() : false;
   }

   public ScriptInventory getInventory() {
      return new ScriptInventory(MC.bki.cLn);
   }

   public double getBPS() {
      return MC.bki.getDistance(MC.bki.cvC, MC.bki.gX, MC.bki.cvE) * 20.0;
   }

   public void setSprinting(boolean var1) {
      MC.bki.setSprinting(var1);
   }

   public void setClientRotation(float var1, float var2) {
      MC.bki.pn = var1;
      MC.bki.po = var2;
   }

   public float getFallDistance() {
      return MC.bki.cvA;
   }

   public float getHunger() {
      return (float)MC.bki.acK().getFoodLevel();
   }

   public float getAbsorption() {
      return MC.bki.WU();
   }

   public int getFacing() {
      return MC.bki.Vc().PK();
   }

   public float getEyeHeight() {
      return MC.bki.getEyeHeight();
   }

   public boolean isInWater() {
      return MC.bki.isInWater();
   }

   public boolean isInLava() {
      return MC.bki.isInLava();
   }

   public void setSneaking(boolean var1) {
      MC.bki.setSneaking(var1);
   }

   public boolean isInWeb() {
      return MC.bki.cvu;
   }

   public boolean isOnLadder() {
      return MC.bki.isOnLadder();
   }

   public boolean isCollided() {
      return MC.bki.cvs;
   }

   public boolean isCollidedHorizontally() {
      return MC.bki.cvm;
   }

   public boolean isCollidedVertically() {
      return MC.bki.cvr;
   }

   public boolean isPotionActive(int var1) {
      return MC.bki.isPotionActive(var1);
   }

   public void placeBlock(ScriptItemStack var1, ScriptVector3d var2, int var3, ScriptVector3d var4) {
      MC.bjS.a(MC.bki, MC.bkd, var1.getWrapped(), new b(var2.getX(), var2.getY(), var2.getZ()), ao.hy(var3), new Vec3(var4.getX(), var4.getY(), var4.getZ()));
   }

   public String getGUI() {
      if (MC.bkp == null) {
         return "none";
      } else if (MC.bkp instanceof h) {
         return "chest";
      } else if (MC.bkp instanceof ClickGUI) {
         return "clickgui";
      } else if (MC.bkp instanceof f) {
         return "chat";
      } else {
         return MC.bkp instanceof q ? "inventory" : "undefined";
      }
   }

   public int getTicksSinceVelocity() {
      return MC.bki.ae;
   }

   public int getTicksSinceTeleport() {
      return MC.bki.abP;
   }
}
