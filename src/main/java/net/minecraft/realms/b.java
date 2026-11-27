package net.minecraft.realms;

import com.google.common.util.concurrent.ListenableFuture;
import com.mojang.authlib.GameProfile;
import com.mojang.util.UUIDTypeAdapter;
import java.net.Proxy;
import net.minecraft.client.gui.am;
import net.minecraft.util.cp;
import net.minecraft.world.ao;

public class b {
   public static boolean akk() {
      return net.minecraft.client.d.BL().aLB.ckm;
   }

   public static Proxy Cb() {
      return net.minecraft.client.d.BL().Cb();
   }

   public static String akl() {
      cp var0 = net.minecraft.client.d.BL().BX();
      return var0 == null ? null : var0.aup();
   }

   public static String akm() {
      cp var0 = net.minecraft.client.d.BL().BX();
      return var0 == null ? null : var0.bX();
   }

   public static long afK() {
      return net.minecraft.client.d.BV();
   }

   public static String akn() {
      return net.minecraft.client.d.BL().BX().aup();
   }

   public static String ako() {
      return net.minecraft.client.d.BL().BX().getPlayerID();
   }

   public static String getName() {
      return net.minecraft.client.d.BL().BX().bX();
   }

   public static String fe(String var0) {
      return net.minecraft.client.d.BL().Cm().fillProfileProperties(new GameProfile(UUIDTypeAdapter.fromString(var0), null), false).getName();
   }

   public static void a(n var0) {
      net.minecraft.client.d.BL().a(var0.getProxy());
   }

   public static String akp() {
      return net.minecraft.client.d.BL().bkD.getAbsolutePath();
   }

   public static int akq() {
      return ao.dHN.axq();
   }

   public static int akr() {
      return ao.dHO.axq();
   }

   public static int aks() {
      return ao.dHP.axq();
   }

   public static int akt() {
      return ao.dHQ.axq();
   }

   public static void bY(boolean var0) {
      net.minecraft.client.d.BL().S(var0);
   }

   public static ListenableFuture<Object> L(String var0, String var1) {
      return net.minecraft.client.d.BL().Ce().L(var0, var1);
   }

   public static void aku() {
      net.minecraft.client.d.BL().Ce().Qz();
   }

   public static boolean akv() {
      return net.minecraft.client.d.BL().aLB.b(net.minecraft.client.settings.c.cnP);
   }

   public static boolean akw() {
      return net.minecraft.client.d.BL().bkp != null && net.minecraft.client.d.BL().bkp instanceof am;
   }
}
