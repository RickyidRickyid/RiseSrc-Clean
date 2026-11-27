package hackclient.rise;

import java.util.Arrays;
import java.util.List;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.world.World;

public final class aiy implements aeh {
   public static final List<Block> aSY = Arrays.asList(
      Blocks.cQU,
      Blocks.cPw,
      Blocks.cRi,
      Blocks.cRy,
      Blocks.cRx,
      Blocks.cOE,
      Blocks.cOY,
      Blocks.cPs,
      Blocks.cPA,
      Blocks.cPD,
      Blocks.cQP,
      Blocks.cOR,
      Blocks.cPR,
      Blocks.cPT,
      Blocks.cOT,
      Blocks.cRL,
      Blocks.cPo,
      Blocks.cSc,
      Blocks.cSd,
      Blocks.cPX,
      Blocks.cQm
   );
   public static final List<Block> aSZ = Arrays.asList(
      Blocks.cQU, Blocks.cPw, Blocks.cRi, Blocks.cRy, Blocks.cRx, Blocks.cPA, Blocks.cPD, Blocks.cOR, Blocks.cPS, Blocks.cPG, Blocks.cOT, Blocks.cRL
   );

   public static int wr() {
      for (int var0 = 36; var0 < 45; var0++) {
         ItemStack var1 = aHu.bki.cLp.fM(var0).lN();
         if (var1 != null) {
            boolean var2 = var1.bP() instanceof af && (var1.daq > 5 || var1.dap > 20);
            boolean var3 = var1.aeZ() && var1.getDisplayName().contains("Black Hole");
            if (var2) {
               if (var1.bP() instanceof af) {
                  Block var4 = ((af)var1.bP()).dg();
                  if (var4.isFullBlock()
                     || var4 instanceof BlockGlass
                     || var4 instanceof BlockStainedGlass
                     || var4 instanceof BlockTNT
                     || var4 instanceof BlockEndPortalFrame) {
                     return var0 - 36;
                  }
               } else if (var3) {
                  return var0 - 36;
               }
            }
         }
      }

      return -1;
   }

   public static int ws() {
      int var0 = -1;
      float var1 = -1.0F;
      int var2 = -1;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = aHu.bki.cLn.fi(var3);
         if (var4 != null && var4.bP() instanceof net.minecraft.item.cp) {
            net.minecraft.item.cp var5 = (net.minecraft.item.cp)var4.bP();
            int var6 = net.minecraft.enchantment.l.d(net.minecraft.enchantment.a.ctE.ctU, var4);
            float var7 = var5.aeu() + (float)var6 * 1.25F;
            int var8 = var5.aef();
            if (var1 < var7) {
               var1 = var7;
               var0 = var8;
               var2 = var3;
            }

            if (var7 == var1 && var8 > var0) {
               var0 = var8;
               var2 = var3;
            }
         }
      }

      return var2;
   }

   public static int e(Item var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = aHu.bki.cLn.fi(var1);
         if (var2 == null) {
            if (var0 == null) {
               return var1;
            }
         } else if (var2.bP() == var0) {
            return var1;
         }
      }

      return -1;
   }

   public static int h(Block var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         ItemStack var2 = aHu.bki.cLn.fi(var1);
         if (var2 == null) {
            if (var0 == null) {
               return var1;
            }
         } else if (var2.bP() instanceof af && ((af)var2.bP()).dg() == var0) {
            return var1;
         }
      }

      return -1;
   }

   public static int v(net.minecraft.util.b var0) {
      float var1 = 1.0F;
      int var2 = -1;
      IBlockState var3 = aHu.bkd.L(var0);

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = aHu.bki.cLn.fi(var4);
         if (var5 != null) {
            float var6 = var5.G(var3.dg());
            if (var6 > var1) {
               var1 = var6;
               var2 = var4;
            }
         }
      }

      return var2;
   }

   public static ItemStack az(int var0) {
      return var0 < 9 && var0 >= 0 ? aHu.bki.cLn.cMS[var0] : null;
   }

   public static float a(Block var0, int var1) {
      float var2 = 1.0F;
      if (aHu.bki.cLn.cMS[var1] != null) {
         var2 *= aHu.bki.cLn.cMS[var1].G(var0);
      }

      return var2;
   }

   public static float a(EntityPlayer var0, World var1, net.minecraft.util.b var2, int var3) {
      Block var4 = aHu.bkd.L(var2).dg();
      float var5 = var4.b(var1, var2);
      return var5 < 0.0F ? 0.0F : (!b(var4, var3) ? c(var4, var3) / var5 / 100.0F : c(var4, var3) / var5 / 30.0F);
   }

   public static boolean b(Block var0, int var1) {
      if (var0.xO().Ar()) {
         return true;
      } else {
         ItemStack var2 = aHu.bki.cLn.fi(var1);
         return var2 != null && var2.F(var0);
      }
   }

   public static float a(World var0, Block var1, net.minecraft.util.b var2, int var3, Item var4, boolean var5) {
      int var6 = 1;
      boolean var7 = false;
      if (var4 == null) {
         var6 = 1;
         var7 = true;
      }

      if (!var7) {
         int var8 = Item.p(var4);
         if (var8 == 269 || var8 == 270 || var8 == 271) {
            var6 = 2;
         }

         if (var8 == 273 || var8 == 274 || var8 == 275) {
            var6 = 4;
         }

         if (var8 == 256 || var8 == 257 || var8 == 258) {
            var6 = 6;
         }

         if (var8 == 277 || var8 == 278 || var8 == 279) {
            var6 = 8;
         }

         if (var8 == 284 || var8 == 285 || var8 == 286) {
            var6 = 12;
         }

         if ((var8 == 267 || var8 == 268 || var8 == 272 || var8 == 276 || var8 == 283) && var1 instanceof BlockWeb) {
            var6 = 1;
         }

         if (var8 == 359 && var1 instanceof BlockVine) {
            var6 = 1;
         } else if (var8 != 359 || !(var1 instanceof BlockWeb) && !(var1 instanceof BlockLeaves)) {
            if (var8 == 359 && (double)var1.b((World)net.minecraft.client.d.BL().bkd, var2) == 0.8) {
               var6 = 5;
            }
         } else {
            var6 = 15;
         }

         if (!b(var1, var3)) {
            var6 = 1;
         } else if (net.minecraft.enchantment.l.K(net.minecraft.client.d.BL().bki) != 0) {
            var6 += net.minecraft.enchantment.l.K(net.minecraft.client.d.BL().bki) ^ 3;
         }
      }

      if (net.minecraft.client.d.BL().bki.a(net.minecraft.potion.a.djO)) {
         var6 = (int)((double)var6 * (0.2 * (double)net.minecraft.client.d.BL().bki.b(net.minecraft.potion.a.djO).ajR() + 1.0));
      }

      if (net.minecraft.client.d.BL().bki.a(net.minecraft.potion.a.djP)) {
         var6 = (int)((float)var6 * switch (net.minecraft.client.d.BL().bki.b(net.minecraft.potion.a.djP).ajR()) {
            case 0 -> 0.3F;
            case 1 -> 0.09F;
            case 2 -> 0.0027F;
            default -> 8.1E-4F;
         });
      }

      if (net.minecraft.client.d.BL().bki.c(Material.bhT) && !net.minecraft.enchantment.l.Q(net.minecraft.client.d.BL().bki)) {
         var6 = (int)((float)var6 / 5.0F);
      }

      if (!var5) {
         var6 = (int)((float)var6 / 5.0F);
      }

      float var11 = (float)var6 / var1.b(var0, var2);
      if (b(var1, var3)) {
         var11 /= 30.0F;
      } else {
         var11 /= 100.0F;
      }

      if (var11 > 1.0F) {
         return 0.0F;
      } else {
         int var10 = (int)Math.ceil((double)(1.0F / var11));
         return (float)var10;
      }
   }

   public static float c(Block var0, int var1) {
      float var2 = a(var0, var1);
      if (var2 > 1.0F) {
         int var3 = net.minecraft.enchantment.l.K(aHu.bki);
         ItemStack var4 = az(var1);
         if (var3 > 0 && var4 != null) {
            var2 += (float)(var3 * var3 + 1);
         }
      }

      if (aHu.bki.a(net.minecraft.potion.a.djO)) {
         var2 *= 1.0F + (float)(aHu.bki.b(net.minecraft.potion.a.djO).ajR() + 1) * 0.2F;
      }

      if (aHu.bki.a(net.minecraft.potion.a.djP)) {
         var2 *= switch (aHu.bki.b(net.minecraft.potion.a.djP).ajR()) {
            case 0 -> 0.3F;
            case 1 -> 0.09F;
            case 2 -> 0.0027F;
            default -> 8.1E-4F;
         };
      }

      if (aHu.bki.c(Material.bhT) && !net.minecraft.enchantment.l.Q(aHu.bki)) {
         var2 /= 5.0F;
      }

      if (!aHu.bki.aO) {
         var2 /= 5.0F;
      }

      return var2;
   }

   @Generated
   private aiy() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
