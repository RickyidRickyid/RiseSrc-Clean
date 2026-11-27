package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.aw;
import net.minecraft.command.bo;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import net.minecraft.util.ba;
import net.minecraft.world.World;

public class z extends net.minecraft.command.a {
   @Override
   public String SJ() {
      return "summon";
   }

   @Override
   public int SE() {
      return 2;
   }

   @Override
   public String c(aw var1) {
      return "commands.summon.usage";
   }

   @Override
   public void a(aw var1, String[] var2) {
      if (var2.length < 1) {
         throw new bo("commands.summon.usage");
      } else {
         String var3 = var2[0];
         net.minecraft.util.b var4 = var1.yY();
         Vec3 var5 = var1.SP();
         double var6 = var5.dDW;
         double var8 = var5.dDX;
         double var10 = var5.dDY;
         if (var2.length >= 4) {
            var6 = b(var6, var2[1], true);
            var8 = b(var8, var2[2], false);
            var10 = b(var10, var2[3], true);
            var4 = new net.minecraft.util.b(var6, var8, var10);
         }

         World var12 = var1.SQ();
         if (!var12.aJ(var4)) {
            throw new net.minecraft.command.n("commands.summon.outOfWorld");
         } else {
            if ("LightningBolt".equals(var3)) {
               var12.az(new net.minecraft.entity.effect.a(var12, var6, var8, var10));
               a(var1, this, "commands.summon.success", new Object[0]);
            } else {
               net.minecraft.nbt.n var13 = new net.minecraft.nbt.n();
               boolean var14 = false;
               if (var2.length >= 5) {
                  ba var15 = a(var1, var2, 4);

                  try {
                     var13 = net.minecraft.nbt.b.eC(var15.asc());
                     var14 = true;
                  } catch (net.minecraft.nbt.i var20) {
                     throw new net.minecraft.command.n("commands.summon.tagError", var20.getMessage());
                  }
               }

               var13.R("id", var3);

               Entity var21;
               try {
                  var21 = net.minecraft.entity.n.a(var13, var12);
               } catch (RuntimeException var19) {
                  throw new net.minecraft.command.n("commands.summon.failed");
               }

               if (var21 == null) {
                  throw new net.minecraft.command.n("commands.summon.failed");
               }

               var21.b(var6, var8, var10, var21.pn, var21.po);
               if (!var14 && var21 instanceof net.minecraft.entity.p) {
                  ((net.minecraft.entity.p)var21).a(var12.bg(new net.minecraft.util.b(var21)), null);
               }

               var12.H(var21);
               Entity var16 = var21;

               for (net.minecraft.nbt.n var17 = var13; var16 != null && var17.C("Riding", 10); var17 = var17.eQ("Riding")) {
                  Entity var18 = net.minecraft.entity.n.a(var17.eQ("Riding"), var12);
                  if (var18 != null) {
                     var18.b(var6, var8, var10, var18.pn, var18.po);
                     var12.H(var18);
                     var16.E(var18);
                  }

                  var16 = var18;
               }

               a(var1, this, "commands.summon.success", new Object[0]);
            }
         }
      }
   }

   @Override
   public List<String> a(aw var1, String[] var2, net.minecraft.util.b var3) {
      return var2.length == 1 ? a(var2, net.minecraft.entity.n.VB()) : (var2.length > 1 && var2.length <= 4 ? a(var2, 1, var3) : null);
   }
}
