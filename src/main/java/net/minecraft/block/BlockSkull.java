package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.block.state.pattern.BlockPattern$PatternHelper;
import net.minecraft.block.state.pattern.BlockStateHelper;
import net.minecraft.block.state.pattern.FactoryBlockPattern;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.aa;
import net.minecraft.nbt.n;
import net.minecraft.tileentity.aj;
import net.minecraft.tileentity.d;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ao;
import net.minecraft.util.ap;
import net.minecraft.util.as;
import net.minecraft.util.b;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.f;
import net.minecraft.world.l;

public class BlockSkull extends BlockContainer {
   public static final PropertyDirection beg = PropertyDirection.cw("facing");
   public static final PropertyBool beh = PropertyBool.cv("nodrop");
   private static final Predicate<BlockWorldState> bei = new BlockSkull$1();
   private BlockPattern bej;
   private BlockPattern bek;

   protected BlockSkull() {
      super(Material.bic);
      this.h(this.aWe.AE().a(beg, ao.dzI).a(beh, false));
      this.a(0.25F, 0.0F, 0.25F, 0.75F, 0.5F, 0.75F);
   }

   @Override
   public String yn() {
      return cr.go("tile.skull.skeleton.name");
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
   public void c(l var1, b var2) {
      switch ((ao)var1.L(var2).b(beg)) {
         case dzH:
         default:
            this.a(0.25F, 0.0F, 0.25F, 0.75F, 0.5F, 0.75F);
            break;
         case dzI:
            this.a(0.25F, 0.25F, 0.5F, 0.75F, 0.75F, 1.0F);
            break;
         case dzJ:
            this.a(0.25F, 0.25F, 0.0F, 0.75F, 0.75F, 0.5F);
            break;
         case dzK:
            this.a(0.5F, 0.25F, 0.25F, 1.0F, 0.75F, 0.75F);
            break;
         case dzL:
            this.a(0.0F, 0.25F, 0.25F, 0.5F, 0.75F, 0.75F);
      }
   }

   @Override
   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      this.c(var1, var2);
      return super.a(var1, var2, var3);
   }

   @Override
   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.yz().a(beg, var8.Vc()).a(beh, false);
   }

   @Override
   public d a(World var1, int var2) {
      return new aj();
   }

   @Override
   public Item e(World var1, b var2) {
      return Items.cVr;
   }

   @Override
   public int f(World var1, b var2) {
      d var3 = var1.K(var2);
      return var3 instanceof aj ? ((aj)var3).arF() : super.f(var1, var2);
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, EntityPlayer var4) {
      if (var4.cLJ.cNc) {
         var3 = var3.a(beh, true);
         var1.a(var2, var3, 4);
      }

      super.a(var1, var2, var3, var4);
   }

   @Override
   public void d(World var1, b var2, IBlockState var3) {
      if (!var1.dGM) {
         if (!var3.b(beh) && var1.K(var2) instanceof aj var5) {
            ItemStack var6 = new ItemStack(Items.cVr, 1, this.f(var1, var2));
            if (var5.arF() == 3 && var5.arD() != null) {
               var6.u(new n());
               n var7 = new n();
               aa.a(var7, var5.arD());
               var6.aeW().b("SkullOwner", var7);
            }

            a(var1, var2, var6);
         }

         super.d(var1, var2, var3);
      }
   }

   @Override
   public Item a(IBlockState var1, Random var2, int var3) {
      return Items.cVr;
   }

   public boolean b(World var1, b var2, ItemStack var3) {
      return var3.yP() == 1 && var2.xg() >= 2 && var1.agY() != f.dFh && !var1.dGM && this.zO().Y(var1, var2) != null;
   }

   public void a(World var1, b var2, aj var3) {
      if (var3.arF() == 1 && var2.xg() >= 2 && var1.agY() != f.dFh && !var1.dGM) {
         BlockPattern var4 = this.zP();
         BlockPattern$PatternHelper var5 = var4.Y(var1, var2);
         if (var5 != null) {
            for (int var6 = 0; var6 < 3; var6++) {
               BlockWorldState var7 = var5.n(var6, 0, 0);
               var1.a(var7.AN(), var7.zG().a(beh, true), 2);
            }

            for (int var12 = 0; var12 < var4.AP(); var12++) {
               for (int var14 = 0; var14 < var4.AO(); var14++) {
                  BlockWorldState var8 = var5.n(var12, var14, 0);
                  var1.a(var8.AN(), Blocks.cOs.yz(), 2);
               }
            }

            b var13 = var5.n(1, 0, 0).AN();
            net.minecraft.entity.boss.d var15 = new net.minecraft.entity.boss.d(var1);
            b var16 = var5.n(1, 2, 0).AN();
            var15.b((double)var16.xf() + 0.5, (double)var16.xg() + 0.55, (double)var16.xj() + 0.5, var5.AR().atx() == ap.dzX ? 0.0F : 90.0F, 0.0F);
            var15.cxY = var5.AR().atx() == ap.dzX ? 0.0F : 90.0F;
            var15.Yu();

            for (EntityPlayer var10 : var1.a(EntityPlayer.class, var15.Ve().af(50.0, 50.0, 50.0))) {
               var10.a(net.minecraft.stats.b.dsx);
            }

            var1.H(var15);

            for (int var17 = 0; var17 < 120; var17++) {
               var1.a(
                  as.dAR,
                  (double)var13.xf() + var1.dGA.nextDouble(),
                  (double)(var13.xg() - 2) + var1.dGA.nextDouble() * 3.9,
                  (double)var13.xj() + var1.dGA.nextDouble(),
                  0.0,
                  0.0,
                  0.0
               );
            }

            for (int var18 = 0; var18 < var4.AP(); var18++) {
               for (int var19 = 0; var19 < var4.AO(); var19++) {
                  BlockWorldState var11 = var5.n(var18, var19, 0);
                  var1.b(var11.AN(), Blocks.cOs);
               }
            }
         }
      }
   }

   @Override
   public IBlockState aM(int var1) {
      return this.yz().a(beg, ao.hy(var1 & 7)).a(beh, (var1 & 8) > 0);
   }

   @Override
   public int c(IBlockState var1) {
      int var2 = 0;
      var2 |= var1.b(beg).PK();
      if (var1.b(beh)) {
         var2 |= 8;
      }

      return var2;
   }

   @Override
   protected BlockState yx() {
      return new BlockState(this, beg, beh);
   }

   protected BlockPattern zO() {
      if (this.bej == null) {
         this.bej = FactoryBlockPattern.AV()
            .g("   ", "###", "~#~")
            .a('#', BlockWorldState.a(BlockStateHelper.y(Blocks.cQo)))
            .a('~', BlockWorldState.a(BlockStateHelper.y(Blocks.cOs)))
            .AW();
      }

      return this.bej;
   }

   protected BlockPattern zP() {
      if (this.bek == null) {
         this.bek = FactoryBlockPattern.AV()
            .g("^^^", "###", "~#~")
            .a('#', BlockWorldState.a(BlockStateHelper.y(Blocks.cQo)))
            .a('^', bei)
            .a('~', BlockWorldState.a(BlockStateHelper.y(Blocks.cOs)))
            .AW();
      }

      return this.bek;
   }
}
