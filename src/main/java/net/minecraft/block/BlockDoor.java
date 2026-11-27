package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.ar;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.ce;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockDoor extends Block {
   public static final PropertyDirection aXo = PropertyDirection.a("facing", ar.dAj);
   public static final PropertyBool aXp = PropertyBool.cv("open");
   public static final PropertyEnum<BlockDoor$EnumHingePosition> aXq = PropertyEnum.c("hinge", BlockDoor$EnumHingePosition.class);
   public static final PropertyBool aXr = PropertyBool.cv("powered");
   public static final PropertyEnum<BlockDoor$EnumDoorHalf> aXs = PropertyEnum.c("half", BlockDoor$EnumDoorHalf.class);

   protected BlockDoor(Material var1) {
      super(var1);
      this.h(this.aWe.AE().a(aXo, ao.dzI).a(aXp, false).a(aXq, BlockDoor$EnumHingePosition.aXw).a(aXr, false).a(aXs, BlockDoor$EnumDoorHalf.aXu));
   }

   @Override
   public String yn() {
      return cr.go((this.yo() + ".name").replaceAll("tile", "item"));
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean a(l var1, b var2) {
      return aT(e(var1, var2));
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public AxisAlignedBB c(World var1, b var2) {
      this.c((l)var1, var2);
      return super.c(var1, var2);
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      this.c((l)var1, var2);
      return super.a(var1, var2, var3);
   }

   @Override
   public void c(l var1, b var2) {
      this.aR(e(var1, var2));
   }

   private void aR(int var1) {
      float var2 = 0.1875F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F);
      ao var3 = aQ(var1);
      boolean var4 = aT(var1);
      boolean var5 = aV(var1);
      if (var4) {
         if (var3 == ao.dzL) {
            if (!var5) {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.1875F);
            } else {
               this.a(0.0F, 0.0F, 0.8125F, 1.0F, 1.0F, 1.0F);
            }
         } else if (var3 == ao.dzJ) {
            if (!var5) {
               this.a(0.8125F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            } else {
               this.a(0.0F, 0.0F, 0.0F, 0.1875F, 1.0F, 1.0F);
            }
         } else if (var3 == ao.dzK) {
            if (!var5) {
               this.a(0.0F, 0.0F, 0.8125F, 1.0F, 1.0F, 1.0F);
            } else {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.1875F);
            }
         } else if (var3 == ao.dzI) {
            if (!var5) {
               this.a(0.0F, 0.0F, 0.0F, 0.1875F, 1.0F, 1.0F);
            } else {
               this.a(0.8125F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      } else if (var3 == ao.dzL) {
         this.a(0.0F, 0.0F, 0.0F, 0.1875F, 1.0F, 1.0F);
      } else if (var3 == ao.dzJ) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.1875F);
      } else if (var3 == ao.dzK) {
         this.a(0.8125F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else if (var3 == ao.dzI) {
         this.a(0.0F, 0.0F, 0.8125F, 1.0F, 1.0F, 1.0F);
      }
   }

   @Override
   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      if (this.aWb == Material.bhR) {
         return true;
      } else {
         b var9 = var3.b(aXs) == BlockDoor$EnumDoorHalf.aXu ? var2 : var2.arK();
         IBlockState var10 = var2.equals(var9) ? var3 : var1.L(var9);
         if (var10.dg() != this) {
            return false;
         } else {
            var3 = var10.c(aXp);
            var1.a(var9, var3, 2);
            var1.f(var9, var2);
            var1.b(var4, var3.b(aXp) ? 1003 : 1006, var2, 0);
            return true;
         }
      }
   }

   public void a(World var1, b var2, boolean var3) {
      IBlockState var4 = var1.L(var2);
      if (var4.dg() == this) {
         b var5 = var4.b(aXs) == BlockDoor$EnumDoorHalf.aXu ? var2 : var2.arK();
         IBlockState var6 = var2 == var5 ? var4 : var1.L(var5);
         if (var6.dg() == this && var6.b(aXp) != var3) {
            var1.a(var5, var6.a(aXp, var3), 2);
            var1.f(var5, var2);
            var1.b(null, var3 ? 1003 : 1006, var2, 0);
         }
      }
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, Block var4) {
      if (var3.b(aXs) == BlockDoor$EnumDoorHalf.aXt) {
         b var5 = var2.arK();
         IBlockState var6 = var1.L(var5);
         if (var6.dg() != this) {
            var1.aL(var2);
         } else if (var4 != this) {
            this.a(var1, var5, var6, var4);
         }
      } else {
         boolean var9 = false;
         b var10 = var2.arJ();
         IBlockState var7 = var1.L(var10);
         if (var7.dg() != this) {
            var1.aL(var2);
            var9 = true;
         }

         if (!World.v(var1, var2.arK())) {
            var1.aL(var2);
            var9 = true;
            if (var7.dg() == this) {
               var1.aL(var10);
            }
         }

         if (var9) {
            if (!var1.dGM) {
               this.a(var1, var2, var3, 0);
            }
         } else {
            boolean var8 = var1.bb(var2) || var1.bb(var10);
            if ((var8 || var4.yi()) && var4 != this && var8 != var7.b(aXr)) {
               var1.a(var10, var7.a(aXr, var8), 2);
               if (var8 != var3.b(aXp)) {
                  var1.a(var2, var3.a(aXp, var8), 2);
                  var1.f(var2, var2);
                  var1.b(null, var8 ? 1003 : 1006, var2, 0);
               }
            }
         }
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return var1.b(aXs) == BlockDoor$EnumDoorHalf.aXt ? null : this.bP();
   }

   @Override
   public ce a(World var1, b var2, Vec3 var3, Vec3 var4) {
      this.c((l)var1, var2);
      return super.a(var1, var2, var3, var4);
   }

   @Override
   public boolean d(World var1, b var2) {
      return var2.xg() < 255 && World.v(var1, var2.arK()) && super.d(var1, var2) && super.d(var1, var2.arJ());
   }

   @Override
   public int yr() {
      return 1;
   }

   public static int e(l var0, b var1) {
      IBlockState var2 = var0.L(var1);
      int var3 = var2.dg().c(var2);
      boolean var4 = aU(var3);
      IBlockState var5 = var0.L(var1.arK());
      int var6 = var5.dg().c(var5);
      int var7 = var4 ? var6 : var3;
      IBlockState var8 = var0.L(var1.arJ());
      int var9 = var8.dg().c(var8);
      int var10 = var4 ? var3 : var9;
      boolean var11 = (var10 & 1) != 0;
      boolean var12 = (var10 & 2) != 0;
      return aS(var7) | (var4 ? 8 : 0) | (var11 ? 16 : 0) | (var12 ? 32 : 0);
   }

   @Override
   public Item e(World var1, b var2) {
      return this.bP();
   }

   private Item bP() {
      return this == Blocks.cPS
         ? Items.cTV
         : (
            this == Blocks.cPH
               ? Items.cTL
               : (
                  this == Blocks.cPI
                     ? Items.cTM
                     : (this == Blocks.cPJ ? Items.cTN : (this == Blocks.cPK ? Items.cTO : (this == Blocks.cPL ? Items.cTP : Items.cTK)))
               )
         );
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      b var5 = var2.arK();
      if (var4.cLJ.cNc && var3.b(aXs) == BlockDoor$EnumDoorHalf.aXt && var1.L(var5).dg() == this) {
         var1.aL(var5);
      }
   }

   @Override
   public av ya() {
      return av.dBn;
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      if (var1.b(aXs) == BlockDoor$EnumDoorHalf.aXu) {
         IBlockState var4 = var2.L(var3.arJ());
         if (var4.dg() == this) {
            var1 = var1.a(aXq, var4.b(aXq)).a(aXr, var4.b(aXr));
         }
      } else {
         IBlockState var5 = var2.L(var3.arK());
         if (var5.dg() == this) {
            var1 = var1.a(aXo, var5.b(aXo)).a(aXp, var5.b(aXp));
         }
      }

      return var1;
   }

   @Override
   public IBlockState aM(int var1) {
      return (var1 & 8) > 0
         ? this.yz()
            .a(aXs, BlockDoor$EnumDoorHalf.aXt)
            .a(aXq, (var1 & 1) > 0 ? BlockDoor$EnumHingePosition.aXx : BlockDoor$EnumHingePosition.aXw)
            .a(aXr, (var1 & 2) > 0)
         : this.yz().a(aXs, BlockDoor$EnumDoorHalf.aXu).a(aXo, ao.hz(var1 & 3).ats()).a(aXp, (var1 & 4) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      if (var1.b(aXs) == BlockDoor$EnumDoorHalf.aXt) {
         var2 |= 8;
         if (var1.b(aXq) == BlockDoor$EnumHingePosition.aXx) {
            var2 |= 1;
         }

         if (var1.b(aXr)) {
            var2 |= 2;
         }
      } else {
         var2 |= var1.b(aXo).atp().atm();
         if (var1.b(aXp)) {
            var2 |= 4;
         }
      }

      return var2;
   }

   protected static int aS(int var0) {
      return var0 & 7;
   }

   public static boolean f(l var0, b var1) {
      return aT(e(var0, var1));
   }

   public static ao g(l var0, b var1) {
      return aQ(e(var0, var1));
   }

   public static ao aQ(int var0) {
      return ao.hz(var0 & 3).ats();
   }

   protected static boolean aT(int var0) {
      return (var0 & 4) != 0;
   }

   protected static boolean aU(int var0) {
      return (var0 & 8) != 0;
   }

   protected static boolean aV(int var0) {
      return (var0 & 16) != 0;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, aXs, aXo, aXp, aXq, aXr);
   }
}
