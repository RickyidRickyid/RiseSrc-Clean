package net.minecraft.item;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ct;
import net.minecraft.world.World;

public class as extends Item {
   public as() {
      this.fU(1);
   }

   public static boolean r(net.minecraft.nbt.n var0) {
      if (!cr.v(var0)) {
         return false;
      } else if (!var0.C("title", 8)) {
         return false;
      } else {
         String var1 = var0.eN("title");
         return var1 != null && var1.length() <= 32 && var0.C("author", 8);
      }
   }

   public static int aC(ItemStack var0) {
      return var0.aeW().eJ("generation");
   }

   @Override
   public String at(ItemStack var1) {
      if (var1.aeV()) {
         net.minecraft.nbt.n var2 = var1.aeW();
         String var3 = var2.eN("title");
         if (!ct.cX(var3)) {
            return var3;
         }
      }

      return super.at(var1);
   }

   @Override
   public void a(ItemStack var1, EntityPlayer var2, List<String> var3, boolean var4) {
      if (var1.aeV()) {
         net.minecraft.nbt.n var5 = var1.aeW();
         String var6 = var5.eN("author");
         if (!ct.cX(var6)) {
            var3.add(net.minecraft.util.an.dzi + net.minecraft.util.cr.d("book.byAuthor", var6));
         }

         var3.add(net.minecraft.util.an.dzi + net.minecraft.util.cr.go("book.generation." + var5.eJ("generation")));
      }
   }

   @Override
   public ItemStack a(ItemStack var1, World var2, EntityPlayer var3) {
      if (!var2.dGM) {
         this.a(var1, var3);
      }

      var3.G(var1);
      var3.a(net.minecraft.stats.n.dtU[Item.p(this)]);
      return var1;
   }

   private void a(ItemStack var1, EntityPlayer var2) {
      if (var1 != null && var1.aeW() != null) {
         net.minecraft.nbt.n var3 = var1.aeW();
         if (!var3.eR("resolved")) {
            var3.o("resolved", true);
            if (r(var3)) {
               net.minecraft.nbt.v var4 = var3.D("pages", 8);

               for (int var5 = 0; var5 < var4.afE(); var5++) {
                  String var6 = var4.gm(var5);

                  Object var7;
                  try {
                     var7 = net.minecraft.util.bb.gk(var6);
                     var7 = net.minecraft.util.m.a(var2, (net.minecraft.util.ba)var7, var2);
                  } catch (Exception var9) {
                     var7 = new net.minecraft.util.s(var6);
                  }

                  var4.a(var5, new net.minecraft.nbt.z(net.minecraft.util.bb.q((net.minecraft.util.ba)var7)));
               }

               var3.b("pages", var4);
               if (var2 instanceof net.minecraft.entity.player.e && var2.acA() == var1) {
                  net.minecraft.inventory.ak var10 = var2.cLq.b(var2.cLn, var2.cLn.cMU);
                  ((net.minecraft.entity.player.e)var2).cMn.B(new net.minecraft.network.play.server.az(0, var10.cXA, var1));
               }
            }
         }
      }
   }

   @Override
   public boolean au(ItemStack var1) {
      return true;
   }
}
