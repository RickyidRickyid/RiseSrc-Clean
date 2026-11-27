package net.minecraft.command;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

public class aa extends a {
   private static final Map<String, Integer> crx = Maps.newHashMap();

   @Override
   public String SJ() {
      return "replaceitem";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.replaceitem.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 1) {
         throw new bo("commands.replaceitem.usage");
      } else {
         boolean var3;
         if (var2[0].equals("entity")) {
            var3 = false;
         } else {
            if (!var2[0].equals("block")) {
               throw new bo("commands.replaceitem.usage");
            }

            var3 = true;
         }

         int var4;
         if (var3) {
            if (var2.length < 6) {
               throw new bo("commands.replaceitem.block.usage");
            }

            var4 = 4;
         } else {
            if (var2.length < 4) {
               throw new bo("commands.replaceitem.entity.usage");
            }

            var4 = 2;
         }

         int var5 = this.dU(var2[var4++]);

         Item var6;
         try {
            var6 = f(var1, var2[var4]);
         } catch (ax var15) {
            if (Block.ct(var2[var4]) != Blocks.cOs) {
               throw var15;
            }

            var6 = null;
         }

         var4++;
         int var7 = var2.length > var4 ? h(var2[var4++], 1, 64) : 1;
         int var8 = var2.length > var4 ? dP(var2[var4++]) : 0;
         ItemStack var9 = new ItemStack(var6, var7, var8);
         if (var2.length > var4) {
            String var10 = a(var1, var2, var4).asc();

            try {
               var9.u(net.minecraft.nbt.b.eC(var10));
            } catch (net.minecraft.nbt.i var14) {
               throw new n("commands.replaceitem.tagError", var14.getMessage());
            }
         }

         if (var9.bP() == null) {
            var9 = null;
         }

         if (var3) {
            var1.a(ad.crG, 0);
            net.minecraft.util.b var18 = a(var1, var2, 1, false);
            World var11 = var1.SQ();
            net.minecraft.tileentity.d var12 = var11.K(var18);
            if (var12 == null || !(var12 instanceof net.minecraft.inventory.ab var13)) {
               throw new n("commands.replaceitem.noContainer", var18.xf(), var18.xg(), var18.xj());
            }

            if (var5 >= 0 && var5 < var13.Zu()) {
               var13.g(var5, var9);
            }
         } else {
            Entity var19 = b(var1, var2[1]);
            var1.a(ad.crG, 0);
            if (var19 instanceof EntityPlayer) {
               ((EntityPlayer)var19).cLp.adO();
            }

            if (!var19.f(var5, var9)) {
               throw new n("commands.replaceitem.failed", var5, var7, var9 == null ? "Air" : var9.Ey());
            }

            if (var19 instanceof EntityPlayer) {
               ((EntityPlayer)var19).cLp.adO();
            }
         }

         var1.a(ad.crG, var7);
         a(var1, this, "commands.replaceitem.success", new Object[]{var5, var7, var9 == null ? "Air" : var9.Ey()});
      }
   }

   private int dU(String var1) {
      if (!crx.containsKey(var1)) {
         throw new n("commands.generic.parameter.invalid", var1);
      } else {
         return crx.get(var1);
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1
         ? a(var2, new String[]{"entity", "block"})
         : (
            var2.length == 2 && var2[0].equals("entity")
               ? a(var2, this.SX())
               : (
                  var2.length >= 2 && var2.length <= 4 && var2[0].equals("block")
                     ? a(var2, 1, var3)
                     : (
                        (var2.length != 3 || !var2[0].equals("entity")) && (var2.length != 5 || !var2[0].equals("block"))
                           ? (var2.length == 4 && var2[0].equals("entity") || var2.length == 6 && var2[0].equals("block") ? a(var2, Item.cYy.auk()) : null)
                           : a(var2, crx.keySet())
                     )
               )
         );
   }

   protected String[] SX() {
      return MinecraftServer.age().SM();
   }

   @Override
   public boolean d(String[] var1, int var2) {
      return var1.length > 0 && var1[0].equals("entity") && var2 == 1;
   }

   static {
      for (int var0 = 0; var0 < 54; var0++) {
         crx.put("slot.container." + var0, var0);
      }

      for (int var1 = 0; var1 < 9; var1++) {
         crx.put("slot.hotbar." + var1, var1);
      }

      for (int var2 = 0; var2 < 27; var2++) {
         crx.put("slot.inventory." + var2, 9 + var2);
      }

      for (int var3 = 0; var3 < 27; var3++) {
         crx.put("slot.enderchest." + var3, 200 + var3);
      }

      for (int var4 = 0; var4 < 8; var4++) {
         crx.put("slot.villager." + var4, 300 + var4);
      }

      for (int var5 = 0; var5 < 15; var5++) {
         crx.put("slot.horse." + var5, 500 + var5);
      }

      crx.put("slot.weapon", 99);
      crx.put("slot.armor.head", 103);
      crx.put("slot.armor.chest", 102);
      crx.put("slot.armor.legs", 101);
      crx.put("slot.armor.feet", 100);
      crx.put("slot.horse.saddle", 400);
      crx.put("slot.horse.armor", 401);
      crx.put("slot.horse.chest", 499);
   }
}
