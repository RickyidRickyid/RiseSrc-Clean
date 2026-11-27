package hackclient.rise;

import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.af;
import net.minecraft.entity.passive.ah;
import net.minecraft.entity.player.EntityPlayer;

public class bv extends am implements aeh {
   private static KillAuraModule gj;

   public static EntityLivingBase e(double var0) {
      return f(var0).stream().findFirst().orElse(null);
   }

   public static List<EntityLivingBase> f(double var0) {
      if (gj == null) {
         gj = a.a.g().c(KillAuraModule.class);
      }

      return b(gj.nB.xq(), gj.nC.xq(), gj.nD.xq(), gj.nE.xq(), gj.nF.xq()).stream().filter(var2 -> aiv.v(var2) <= var0).collect(Collectors.toList());
   }

   public static List<EntityLivingBase> a(double var0, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      return b(var2, var3, var4, var5, var6).stream().filter(var2x -> aiv.v(var2x) <= var0).collect(Collectors.toList());
   }

   public static List<EntityLivingBase> bR() {
      if (gj == null) {
         gj = a.a.g().c(KillAuraModule.class);
      }

      return b(gj.nB.xq(), gj.nC.xq(), gj.nD.xq(), gj.nE.xq(), gj.nF.xq());
   }

   public static List<EntityLivingBase> b(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return b(var0, var1, var2, var3, var4, false);
   }

   public static List<EntityLivingBase> b(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return aHu.bkd
         .dGi
         .stream()
         .filter(
            var5x -> var5x instanceof EntityLivingBase
                  && !a.a.x().a(var5x)
                  && var5x != aHu.Co()
                  && (!bx.isFriend(var5x.yH()) || var5)
                  && (!(var5x instanceof EntityPlayer) || var0)
                  && (!(var5x instanceof net.minecraft.entity.monster.aw) && !(var5x instanceof af) || var3)
                  && (
                     !(var5x instanceof net.minecraft.entity.passive.b) && !(var5x instanceof net.minecraft.entity.passive.a) && !(var5x instanceof ah) || var2
                  )
                  && (!var5x.isInvisible() || var1)
                  && !(var5x instanceof net.minecraft.entity.item.a)
         )
         .map(var0x -> (EntityLivingBase)var0x)
         .filter(var1x -> !(var1x instanceof EntityPlayer) || !aiv.D(var1x) || var4)
         .collect(Collectors.toList());
   }
}
