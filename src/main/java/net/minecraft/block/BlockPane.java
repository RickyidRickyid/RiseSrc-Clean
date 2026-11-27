package net.minecraft.block;

import de.florianmichael.vialoadingbase.ViaLoadingBase;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockPane extends Block {
   public static final PropertyBool baN = PropertyBool.cv("north");
   public static final PropertyBool baO = PropertyBool.cv("east");
   public static final PropertyBool baP = PropertyBool.cv("south");
   public static final PropertyBool baQ = PropertyBool.cv("west");
   private final boolean baR;

   protected BlockPane(Material var1, boolean var2) {
      super(var1);
      this.h(this.aWe.AE().a(baN, false).a(baO, false).a(baP, false).a(baQ, false));
      this.baR = var2;
      this.a(a.csW);
   }

   @Override
   public IBlockState a(IBlockState var1, l var2, b var3) {
      return var1.a(baN, this.o(var2.L(var3.arL()).dg()))
         .a(baP, this.o(var2.L(var3.arM()).dg()))
         .a(baQ, this.o(var2.L(var3.arN()).dg()))
         .a(baO, this.o(var2.L(var3.arO()).dg()));
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return !this.baR ? null : super.a(var1, var2, var3);
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean a(l var1, b var2, ao var3) {
      return var1.L(var2).dg() != this && super.a(var1, var2, var3);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      boolean var7 = this.o(var1.L(var2.arL()).dg());
      boolean var8 = this.o(var1.L(var2.arM()).dg());
      boolean var9 = this.o(var1.L(var2.arN()).dg());
      boolean var10 = this.o(var1.L(var2.arO()).dg());
      if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= 47) {
         if ((!var9 || !var10) && (var9 || var10 || var7 || var8)) {
            if (var9) {
               this.a(0.0F, 0.0F, 0.4375F, 0.5F, 1.0F, 0.5625F);
               super.a(var1, var2, var3, var4, var5, var6);
            } else if (var10) {
               this.a(0.5F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
               super.a(var1, var2, var3, var4, var5, var6);
            }
         } else {
            this.a(0.0F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
            super.a(var1, var2, var3, var4, var5, var6);
         }

         if ((!var7 || !var8) && (var9 || var10 || var7 || var8)) {
            if (var7) {
               this.a(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 0.5F);
               super.a(var1, var2, var3, var4, var5, var6);
            } else if (var8) {
               this.a(0.4375F, 0.0F, 0.5F, 0.5625F, 1.0F, 1.0F);
               super.a(var1, var2, var3, var4, var5, var6);
            }
         } else {
            this.a(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 1.0F);
            super.a(var1, var2, var3, var4, var5, var6);
         }
      } else {
         if ((!var9 || !var10) && (var9 || var10 || var7 || var8)) {
            if (var9) {
               this.a(0.0F, 0.0F, 0.4375F, 0.5F, 1.0F, 0.5625F);
               super.a(var1, var2, var3, var4, var5, var6);
            } else if (var10) {
               this.a(0.5F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
               super.a(var1, var2, var3, var4, var5, var6);
            }
         } else {
            this.a(0.0F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
            super.a(var1, var2, var3, var4, var5, var6);
         }

         if ((!var7 || !var8) && (var9 || var10 || var7 || var8)) {
            if (var7) {
               this.a(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 0.5F);
               super.a(var1, var2, var3, var4, var5, var6);
            } else if (var8) {
               this.a(0.4375F, 0.0F, 0.5F, 0.5625F, 1.0F, 1.0F);
               super.a(var1, var2, var3, var4, var5, var6);
            }
         } else {
            this.a(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 1.0F);
            super.a(var1, var2, var3, var4, var5, var6);
         }
      }
   }

   @Override
   public void yj() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void c(l var1, b var2) {
      float var3 = 0.4375F;
      float var4 = 0.5625F;
      float var5 = 0.4375F;
      float var6 = 0.5625F;
      boolean var7 = this.o(var1.L(var2.arL()).dg());
      boolean var8 = this.o(var1.L(var2.arM()).dg());
      boolean var9 = this.o(var1.L(var2.arN()).dg());
      boolean var10 = this.o(var1.L(var2.arO()).dg());
      if (ViaLoadingBase.getInstance().getTargetVersion().getVersion() <= 47) {
         if ((!var9 || !var10) && (var9 || var10 || var7 || var8)) {
            if (var9) {
               var3 = 0.0F;
            } else if (var10) {
               var4 = 1.0F;
            }
         } else {
            var3 = 0.0F;
            var4 = 1.0F;
         }

         if ((!var7 || !var8) && (var9 || var10 || var7 || var8)) {
            if (var7) {
               var5 = 0.0F;
            } else if (var8) {
               var6 = 1.0F;
            }
         } else {
            var5 = 0.0F;
            var6 = 1.0F;
         }
      } else {
         if ((!var9 || !var10) && (var9 || var10 || var7 || var8)) {
            if (var9) {
               var3 = 0.0F;
            }
         } else if (var9) {
            var3 = 0.0F;
            var4 = 1.0F;
         }

         if ((!var7 || !var8) && (var9 || var10 || var7 || var8)) {
            if (var7) {
               var5 = 0.0F;
            } else if (var8) {
               var6 = 1.0F;
            }
         } else if (var7) {
            var5 = 0.0F;
            var6 = 1.0F;
         }
      }

      this.a(var3, 0.0F, var5, var4, 1.0F, var6);
   }

   public final boolean o(Block var1) {
      return var1.isFullBlock() || var1 == this || var1 == Blocks.cOO || var1 == Blocks.cRY || var1 == Blocks.cRZ || var1 instanceof BlockPane;
   }

   @Override
   protected boolean yk() {
      return true;
   }

   @Override
   public av ya() {
      return av.dBm;
   }

   @Override
   public int c(IBlockState var1) {
      return 0;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, baN, baO, baQ, baP);
   }
}
