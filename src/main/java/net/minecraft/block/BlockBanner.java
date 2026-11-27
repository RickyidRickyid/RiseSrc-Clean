package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.n;
import net.minecraft.tileentity.d;
import net.minecraft.tileentity.h;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ar;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.l;

public class BlockBanner extends BlockContainer {
   public static final PropertyDirection aWt = PropertyDirection.a("facing", ar.dAj);
   public static final PropertyInteger aWu = PropertyInteger.e("rotation", 0, 15);

   protected BlockBanner() {
      super(Material.bhP);
      float var1 = 0.25F;
      float var2 = 1.0F;
      this.a(0.25F, 0.0F, 0.25F, 0.75F, 1.0F, 0.75F);
   }

   @Override
   public String yn() {
      return cr.go("item.banner.white.name");
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return null;
   }

   @Override
   public AxisAlignedBB c(World var1, b var2) {
      this.c(var1, var2);
      return super.c(var1, var2);
   }

   @Override
   public boolean xS() {
      return false;
   }

   @Override
   public boolean a(l var1, b var2) {
      return true;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public boolean yl() {
      return true;
   }

   @Override
   public d a(World var1, int var2) {
      return new h();
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cVY;
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cVY;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      d var6 = var1.K(var2);
      if (var6 instanceof h) {
         ItemStack var7 = new ItemStack(Items.cVY, 1, ((h)var6).aqI());
         n var8 = new n();
         var6.b(var8);
         var8.eS("x");
         var8.eS("y");
         var8.eS("z");
         var8.eS("id");
         var7.a("BlockEntityTag", var8);
         a(var1, var2, var7);
      } else {
         super.a(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public boolean d(World var1, b var2) {
      return !this.v(var1, var2) && super.d(var1, var2);
   }

   @Override
   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, d var5) {
      if (var5 instanceof h var6) {
         ItemStack var7 = new ItemStack(Items.cVY, 1, ((h)var5).aqI());
         n var8 = new n();
         h.a(var8, var6.aqI(), var6.aqK());
         var7.a("BlockEntityTag", var8);
         a(var1, var3, var7);
      } else {
         super.a(var1, var2, var3, var4, null);
      }
   }
}
