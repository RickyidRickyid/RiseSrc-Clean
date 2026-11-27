package net.minecraft.realms;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.be;

public class c {
   private final net.minecraft.world.storage.c dlH;

   public c(net.minecraft.world.storage.c var1) {
      this.dlH = var1;
   }

   public String getName() {
      return this.dlH.getName();
   }

   public boolean ff(String var1) {
      return this.dlH.gP(var1);
   }

   public boolean a(String var1, be var2) {
      return this.dlH.b(var1, var2);
   }

   public boolean fg(String var1) {
      return this.dlH.gI(var1);
   }

   public boolean fh(String var1) {
      return this.dlH.gN(var1);
   }

   public boolean fi(String var1) {
      return this.dlH.gO(var1);
   }

   public boolean fj(String var1) {
      return this.dlH.gH(var1);
   }

   public void S(String var1, String var2) {
      this.dlH.Z(var1, var2);
   }

   public void akx() {
      this.dlH.ayH();
   }

   public List<l> aky() {
      ArrayList var1 = Lists.newArrayList();

      for (net.minecraft.world.storage.j var3 : this.dlH.ayF()) {
         var1.add(new l(var3));
      }

      return var1;
   }
}
