package com.alan.clients.script.api;

import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GameSettingsAPI extends API {
   public boolean isKeyBindForwardDown() {
      return MC.aLB.ckK.RQ();
   }

   public boolean isKeyBindBackDown() {
      return MC.aLB.ckM.RQ();
   }

   public boolean isKeyBindLeftDown() {
      return MC.aLB.ckL.RQ();
   }

   public boolean isKeyBindRightDown() {
      return MC.aLB.ckN.RQ();
   }

   public boolean isKeyBindJumpDown() {
      return MC.aLB.ckO.RQ();
   }

   public boolean isKeyBindSneakDown() {
      return MC.aLB.ckP.RQ();
   }

   public boolean isKeyBindAttackDown() {
      return MC.aLB.ckU.RQ();
   }

   public boolean isKeyBindUseItemDown() {
      return MC.aLB.ckS.RQ();
   }

   public boolean isKeyBindDropDown() {
      return MC.aLB.ckT.RQ();
   }

   public boolean isKeyBindInventoryDown() {
      return MC.aLB.ckR.RQ();
   }

   public boolean isKeyBindChatDown() {
      return MC.aLB.ckW.RQ();
   }

   public boolean isKeyBindPlayerListDown() {
      return MC.aLB.ckX.RQ();
   }

   public boolean isKeyBindCommandDown() {
      return MC.aLB.ckY.RQ();
   }

   public boolean isKeyBindScreenshotDown() {
      return MC.aLB.ckZ.RQ();
   }

   public boolean isKeyBindTogglePerspectiveDown() {
      return MC.aLB.cla.RQ();
   }

   public boolean isKeyBindSmoothCameraDown() {
      return MC.aLB.clb.RQ();
   }

   public boolean isKeyBindFullscreenDown() {
      return MC.aLB.clc.RQ();
   }

   public boolean isKeyBindSpectatorOutlinesDown() {
      return MC.aLB.cld.RQ();
   }

   public void setKeyBindForward(boolean var1) {
      MC.aLB.ckK.az(var1);
   }

   public void setKeyBindBack(boolean var1) {
      MC.aLB.ckM.az(var1);
   }

   public void setKeyBindLeft(boolean var1) {
      MC.aLB.ckL.az(var1);
   }

   public void setKeyBindRight(boolean var1) {
      MC.aLB.ckN.az(var1);
   }

   public void setKeyBindJump(boolean var1) {
      MC.aLB.ckO.az(var1);
   }

   public void setKeyBindSneak(boolean var1) {
      MC.aLB.ckP.az(var1);
   }

   public void setKeyBindAttack(boolean var1) {
      MC.aLB.ckU.az(var1);
   }

   public void setKeyBindUseItem(boolean var1) {
      MC.aLB.ckS.az(var1);
   }

   public void setKeyBindDrop(boolean var1) {
      MC.aLB.ckT.az(var1);
   }

   public void setKeyBindInventory(boolean var1) {
      MC.aLB.ckR.az(var1);
   }

   public void setKeyBindChat(boolean var1) {
      MC.aLB.ckW.az(var1);
   }

   public void setKeyBindPlayerList(boolean var1) {
      MC.aLB.ckX.az(var1);
   }

   public void setKeyBindCommand(boolean var1) {
      MC.aLB.ckY.az(var1);
   }

   public void setKeyBindScreenshot(boolean var1) {
      MC.aLB.ckZ.az(var1);
   }

   public void setKeyBindTogglePerspective(boolean var1) {
      MC.aLB.cla.az(var1);
   }

   public void setKeyBindSmoothCamera(boolean var1) {
      MC.aLB.clb.az(var1);
   }

   public void setKeyBindFullscreen(boolean var1) {
      MC.aLB.clc.az(var1);
   }

   public void setKeyBindSpectatorOutlines(boolean var1) {
      MC.aLB.cld.az(var1);
   }

   public boolean isKeyDown(int var1) {
      return Keyboard.isKeyDown(var1);
   }

   public boolean isMouseDown(int var1) {
      return Mouse.isButtonDown(var1);
   }
}
