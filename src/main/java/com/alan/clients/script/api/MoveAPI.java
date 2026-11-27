package com.alan.clients.script.api;

import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector2d;
import com.alan.clients.script.api.wrapper.impl.vector.ScriptVector3d;
import hackclient.rise.Vector3d;
import hackclient.rise.aeh;
import hackclient.rise.ait;
import javax.vecmath.Vector2d;

public class MoveAPI implements aeh {
   public boolean isMoving() {
      return ait.isMoving();
   }

   public boolean enoughMovementForSprinting() {
      return ait.enoughMovementForSprinting();
   }

   public boolean canSprint(boolean var1) {
      return ait.canSprint(var1);
   }

   public double speed() {
      return ait.speed();
   }

   public double movementDelta() {
      return ait.movementDelta();
   }

   public double getBaseMoveSpeed() {
      return ait.vX();
   }

   public double getAllowedHorizontalDistance() {
      return ait.getAllowedHorizontalDistance();
   }

   public double getLastVelocityDelta() {
      return ait.getLastVelocityDelta();
   }

   public void strafe() {
      ait.strafe();
   }

   public void strafe(double var1) {
      ait.strafe(var1);
   }

   public void strafeNoFriction(double var1) {
      ait.strafeNoFriction(var1);
   }

   public void stop() {
      ait.stop();
   }

   public void forward(double var1) {
      ait.forward(var1);
   }

   public double jumpMotion() {
      return ait.jumpMotion();
   }

   public double jumpBoostMotion(double var1) {
      return ait.jumpBoostMotion(var1);
   }

   public void jumpRandom(double var1) {
      ait.jumpRandom(var1);
   }

   public double predictedMotion(double var1) {
      return ait.predictedMotion(var1);
   }

   public double predictedMotion(double var1, int var3) {
      return ait.predictedMotion(var1, var3);
   }

   public double direction() {
      return ait.direction();
   }

   public double wrappedDirection() {
      return ait.wrappedDirection();
   }

   public double direction(float var1, double var2, double var4) {
      return ait.direction(var1, var2, var4);
   }

   public float moveYaw(double var1, double var3) {
      return ait.moveYaw(var1, var3);
   }

   public float getMoveX() {
      return ait.getMoveX();
   }

   public float getMoveZ() {
      return ait.getMoveZ();
   }

   public float getMoveX(float var1) {
      return ait.getMoveX(var1);
   }

   public float getMoveZ(float var1) {
      return ait.getMoveZ(var1);
   }

   public void partialStrafeMax(double var1) {
      ait.partialStrafeMax(var1);
   }

   public void partialStrafePercent(double var1) {
      ait.partialStrafePercent(var1);
   }

   public void moveFlying(double var1) {
      ait.moveFlying(var1);
   }

   public void moveFlying2(double var1, float var3) {
      ait.moveFlying2(var1, var3);
   }

   public void preventDiagonalSpeed() {
      ait.preventDiagonalSpeed();
   }

   public void useDiagonalSpeed() {
      ait.useDiagonalSpeed();
   }

   public double getMCFriction() {
      return ait.getMCFriction();
   }

   public double roundToGround(double var1) {
      return ait.roundToGround(var1);
   }

   public double speedPotionAmp(double var1) {
      return ait.speedPotionAmp(var1);
   }

   public int depthStriderLevel() {
      return ait.depthStriderLevel();
   }

   public float fallDistanceForDamage() {
      return ait.fallDistanceForDamage();
   }

   public ScriptVector2d getMotion(double var1) {
      Vector2d var3 = ait.ae(var1);
      return new ScriptVector2d(var3.x, var3.y);
   }

   public ScriptVector2d moveFlyingVec(float var1, float var2, boolean var3, float var4, boolean var5) {
      hackclient.rise.Vector2d var6 = ait.b(var1, var2, var3, var4, var5);
      return var6 == null ? null : new ScriptVector2d(var6.x, var6.y);
   }

   public Double moveFlyingSpeed(float var1, float var2, boolean var3, float var4, boolean var5) {
      return ait.moveFlyingSpeed(var1, var2, var3, var4, var5);
   }

   public Double moveFlyingSpeed(boolean var1) {
      return ait.moveFlyingSpeed(var1);
   }

   public double moveMaxFlying(boolean var1) {
      return ait.moveMaxFlying(var1);
   }

   public float simulationStrafeAngle(float var1, float var2) {
      return ait.simulationStrafeAngle(var1, var2);
   }

   public float simulationStrafe(float var1) {
      return ait.simulationStrafe(var1);
   }

   public ScriptVector3d predictedPosition() {
      Vector3d var1 = ait.vY();
      return new ScriptVector3d(var1.x, var1.y, var1.z);
   }

   public double getWalkSpeed() {
      return 0.221;
   }

   public double getBunnySlope() {
      return 0.66;
   }

   public double getModSprinting() {
      return 1.3F;
   }

   public double getModSneak() {
      return 0.3F;
   }

   public double getModIce() {
      return 2.5;
   }

   public double getModWeb() {
      return 0.4751131221719457;
   }

   public double getJumpHeight() {
      return 0.42F;
   }

   public double getBunnyFriction() {
      return 159.9F;
   }

   public double getYOnGroundMin() {
      return 1.0E-5;
   }

   public double getYOnGroundMax() {
      return 0.0626;
   }

   public double getAirFriction() {
      return 0.98F;
   }

   public double getWaterFriction() {
      return 0.8F;
   }

   public double getLavaFriction() {
      return 0.5;
   }

   public double getModSwim() {
      return 0.5203620003898759;
   }

   public double getUnloadedChunkMotion() {
      return -0.09800000190735147;
   }

   public double getHeadHitterMotion() {
      return -0.0784000015258789;
   }
}
