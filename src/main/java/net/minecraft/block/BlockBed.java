package net.minecraft.block;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.d;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.t;
import net.minecraft.world.World;
import net.minecraft.world.l;
import net.minecraft.world.biome.j;

public class BlockBed extends BlockDirectional {
   public static final PropertyEnum<BlockBed$EnumPartType> aWA = PropertyEnum.c("part", BlockBed$EnumPartType.class);
   public static final PropertyBool aWB = PropertyBool.cv("occupied");

   public BlockBed() {
      super(Material.bhZ);
      this.h(this.aWe.AE().a(aWA, BlockBed$EnumPartType.aWD).a(aWB, false));
      this.yL();
   }

   @Override
   public void a(World var1, Entity var2) {
      if (!ViaLoadingBase.getInstance().getTargetVersion().olderThan(ProtocolVersion.v1_12)) {
         if (var2.isSneaking()) {
            super.a(var1, var2);
         } else if (var2.ug < 0.0) {
            var2.ug *= -0.66F;
         }
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (var1.dGM) {
         return true;
      } else {
         if (var3.b(aWA) != BlockBed$EnumPartType.aWC) {
            var2 = var2.x(var3.b(aWZ));
            var3 = var1.L(var2);
            if (var3.dg() != this) {
               return true;
            }
         }

         if (var1.dGB.awJ() && var1.aF(var2) != j.dJD) {
            if (var3.b(aWB)) {
               EntityPlayer var11 = this.n(var1, var2);
               if (var11 != null) {
                  var4.b(new t("tile.bed.occupied"));
                  return true;
               }

               var3 = var3.a(aWB, false);
               var1.a(var2, var3, 4);
            }

            d var12 = var4.aj(var2);
            if (var12 == d.cMe) {
               var3 = var3.a(aWB, true);
               var1.a(var2, var3, 4);
               return true;
            } else {
               if (var12 == d.cMg) {
                  var4.b(new t("tile.bed.noSleep"));
               } else if (var12 == d.cMj) {
                  var4.b(new t("tile.bed.notSafe"));
               }

               return true;
            }
         } else {
            var1.aL(var2);
            b var9 = var2.x(var3.b(aWZ).ato());
            if (var1.L(var9).dg() == this) {
               var1.aL(var9);
            }

            var1.a(null, (double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, 5.0F, true, true);
            return true;
         }
      }
   }

   private EntityPlayer n(World var1, b var2) {
      for (EntityPlayer var4 : var1.dGo) {
         if (var4.WS() && var4.cLB.equals(var2)) {
            return var4;
         }
      }

      return null;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public void c(l var1, b var2) {
      this.yL();
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      ao var5 = var3.b(aWZ);
      if (var3.b(aWA) == BlockBed$EnumPartType.aWC) {
         if (var1.L(var2.x(var5.ato())).dg() != this) {
            var1.aL(var2);
         }
      } else if (var1.L(var2.x(var5)).dg() != this) {
         var1.aL(var2);
         if (!var1.dGM) {
            this.a(var1, var2, var3, 0);
         }
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return var1.b(aWA) == BlockBed$EnumPartType.aWC ? null : Items.cUu;
   }

   private void yL() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5625F, 1.0F);
   }

   public static b b(World var0, b var1, int var2) {
      ao var3 = var0.L(var1).b(aWZ);
      int var4 = var1.xf();
      int var5 = var1.xg();
      int var6 = var1.xj();

      for (int var7 = 0; var7 <= 1; var7++) {
         int var8 = var4 - var3.att() * var7 - 1;
         int var9 = var6 - var3.atv() * var7 - 1;
         int var10 = var8 + 2;
         int var11 = var9 + 2;

         for (int var12 = var8; var12 <= var10; var12++) {
            for (int var13 = var9; var13 <= var11; var13++) {
               b var14 = new b(var12, var5, var13);
               if (o(var0, var14)) {
                  if (var2 <= 0) {
                     return var14;
                  }

                  var2--;
               }
            }
         }
      }

      return null;
   }

   protected static boolean o(World var0, b var1) {
      return World.v(var0, var1.arK()) && !var0.L(var1).dg().xO().Ai() && !var0.L(var1.arJ()).dg().xO().Ai();
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      if (var3.b(aWA) == BlockBed$EnumPartType.aWD) {
         super.a(var1, var2, var3, var4, 0);
      }
   }

   @Override
   public int yr() {
      return 1;
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cUu;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      if (var4.cLJ.cNc && var3.b(aWA) == BlockBed$EnumPartType.aWC) {
         b var5 = var2.x(var3.b(aWZ).ato());
         if (var1.L(var5).dg() == this) {
            var1.aL(var5);
         }
      }
   }

   @Override
   public IBlockState aM(int var1) {
      ao var2 = ao.hz(var1);
      return (var1 & 8) > 0
         ? this.yz().a(aWA, BlockBed$EnumPartType.aWC).a(aWZ, var2).a(aWB, (var1 & 4) > 0)
         : this.yz().a(aWA, BlockBed$EnumPartType.aWD).a(aWZ, var2);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      if (var1.b(aWA) == BlockBed$EnumPartType.aWD) {
         IBlockState var4 = var2.L(var3.x(var1.b(aWZ)));
         if (var4.dg() == this) {
            var1 = var1.a(aWB, var4.b(aWB));
         }
      }

      return var1;
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(aWZ).atm();
      if (var1.b(aWA) == BlockBed$EnumPartType.aWC) {
         var2 |= 8;
         if (var1.b(aWB)) {
            var2 |= 4;
         }
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aWZ, aWA, aWB);
   }
}
