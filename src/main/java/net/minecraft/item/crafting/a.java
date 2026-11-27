package net.minecraft.item.crafting;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.block.BlockStoneSlabNew$EnumType;
import net.minecraft.block.BlockWall$EnumType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.af;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class a {
   private static final a daG = new a();
   private final List<d> daH = Lists.newArrayList();

   public static a afk() {
      return daG;
   }

   private a() {
      new s().a(this);
      new t().a(this);
      new p().a(this);
      new o().a(this);
      new m().a(this);
      new h().a(this);
      new n().a(this);
      this.daH.add(new i());
      this.daH.add(new e());
      this.daH.add(new q());
      this.daH.add(new r());
      this.daH.add(new f());
      this.daH.add(new g());
      new j().a(this);
      this.a(new ItemStack(Items.cUe, 3), "###", '#', Items.cUd);
      this.b(new ItemStack(Items.cUf, 1), Items.cUe, Items.cUe, Items.cUe, Items.cTZ);
      this.b(new ItemStack(Items.cVg, 1), Items.cUf, new ItemStack(Items.cUq, 1, net.minecraft.item.b.cYh.aea()), Items.cTa);
      this.a(new ItemStack(Blocks.cQg, 3), "W#W", "W#W", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbh.yP()));
      this.a(new ItemStack(Blocks.cQi, 3), "W#W", "W#W", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbj.yP()));
      this.a(new ItemStack(Blocks.cQh, 3), "W#W", "W#W", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbi.yP()));
      this.a(new ItemStack(Blocks.cQj, 3), "W#W", "W#W", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbk.yP()));
      this.a(new ItemStack(Blocks.cQl, 3), "W#W", "W#W", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, 4 + BlockPlanks$EnumType.bbl.yP() - 4));
      this.a(new ItemStack(Blocks.cQk, 3), "W#W", "W#W", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, 4 + BlockPlanks$EnumType.bbm.yP() - 4));
      this.a(new ItemStack(Blocks.cRr, 6, BlockWall$EnumType.bgN.yP()), "###", "###", '#', Blocks.cOw);
      this.a(new ItemStack(Blocks.cRr, 6, BlockWall$EnumType.bgO.yP()), "###", "###", '#', Blocks.cPq);
      this.a(new ItemStack(Blocks.cQR, 6), "###", "###", '#', Blocks.cQQ);
      this.a(new ItemStack(Blocks.cQG, 1), "#W#", "#W#", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbh.yP()));
      this.a(new ItemStack(Blocks.cQI, 1), "#W#", "#W#", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbj.yP()));
      this.a(new ItemStack(Blocks.cQH, 1), "#W#", "#W#", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbi.yP()));
      this.a(new ItemStack(Blocks.cQJ, 1), "#W#", "#W#", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbk.yP()));
      this.a(new ItemStack(Blocks.cQL, 1), "#W#", "#W#", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, 4 + BlockPlanks$EnumType.bbl.yP() - 4));
      this.a(new ItemStack(Blocks.cQK, 1), "#W#", "#W#", '#', Items.cSS, 'W', new ItemStack(Blocks.cOx, 1, 4 + BlockPlanks$EnumType.bbm.yP() - 4));
      this.a(new ItemStack(Blocks.cQf, 1), "###", "#X#", "###", '#', Blocks.cOx, 'X', Items.cSC);
      this.a(new ItemStack(Items.cVH, 2), "~~ ", "~O ", "  ~", '~', Items.cSZ, 'O', Items.cUg);
      this.a(new ItemStack(Blocks.cOT, 1), "###", "#X#", "###", '#', Blocks.cOx, 'X', Items.cTW);
      this.a(new ItemStack(Blocks.cPp, 1), "###", "XXX", "###", '#', Blocks.cOx, 'X', Items.cUf);
      this.a(new ItemStack(Blocks.cQb, 1), "##", "##", '#', Items.cTX);
      this.a(new ItemStack(Blocks.cPZ, 6), "###", '#', Blocks.cQb);
      this.a(new ItemStack(Blocks.cQd, 1), "##", "##", '#', Items.cUc);
      this.a(new ItemStack(Blocks.cPn, 1), "##", "##", '#', Items.cUb);
      this.a(new ItemStack(Blocks.cQp, 1), "##", "##", '#', Items.cUn);
      this.a(new ItemStack(Blocks.cRI, 1), "##", "##", '#', Items.cVA);
      this.a(new ItemStack(Blocks.cPd, 1), "##", "##", '#', Items.cSZ);
      this.a(new ItemStack(Blocks.cPo, 1), "X#X", "#X#", "X#X", 'X', Items.cTb, '#', Blocks.cOE);
      this.a(new ItemStack(Blocks.cPm, 6, BlockStoneSlab$EnumType.bfB.yP()), "###", '#', Blocks.cOw);
      this.a(new ItemStack(Blocks.cPm, 6, BlockStoneSlab$EnumType.bfy.yP()), "###", '#', new ItemStack(Blocks.cOt, BlockStone$EnumType.beV.yP()));
      this.a(new ItemStack(Blocks.cPm, 6, BlockStoneSlab$EnumType.bfz.yP()), "###", '#', Blocks.cOS);
      this.a(new ItemStack(Blocks.cPm, 6, BlockStoneSlab$EnumType.bfC.yP()), "###", '#', Blocks.cPn);
      this.a(new ItemStack(Blocks.cPm, 6, BlockStoneSlab$EnumType.bfD.yP()), "###", '#', Blocks.cQx);
      this.a(new ItemStack(Blocks.cPm, 6, BlockStoneSlab$EnumType.bfE.yP()), "###", '#', Blocks.cQQ);
      this.a(new ItemStack(Blocks.cPm, 6, BlockStoneSlab$EnumType.bfF.yP()), "###", '#', Blocks.cRI);
      this.a(new ItemStack(Blocks.cSh, 6, BlockStoneSlabNew$EnumType.bfO.yP()), "###", '#', Blocks.cSe);
      this.a(new ItemStack(Blocks.cRe, 6, 0), "###", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbh.yP()));
      this.a(new ItemStack(Blocks.cRe, 6, BlockPlanks$EnumType.bbj.yP()), "###", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbj.yP()));
      this.a(new ItemStack(Blocks.cRe, 6, BlockPlanks$EnumType.bbi.yP()), "###", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbi.yP()));
      this.a(new ItemStack(Blocks.cRe, 6, BlockPlanks$EnumType.bbk.yP()), "###", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbk.yP()));
      this.a(
         new ItemStack(Blocks.cRe, 6, 4 + BlockPlanks$EnumType.bbl.yP() - 4), "###", '#', new ItemStack(Blocks.cOx, 1, 4 + BlockPlanks$EnumType.bbl.yP() - 4)
      );
      this.a(
         new ItemStack(Blocks.cRe, 6, 4 + BlockPlanks$EnumType.bbm.yP() - 4), "###", '#', new ItemStack(Blocks.cOx, 1, 4 + BlockPlanks$EnumType.bbm.yP() - 4)
      );
      this.a(new ItemStack(Blocks.cPM, 3), "# #", "###", "# #", '#', Items.cSS);
      this.a(new ItemStack(Items.cTK, 3), "##", "##", "##", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbh.yP()));
      this.a(new ItemStack(Items.cTL, 3), "##", "##", "##", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbi.yP()));
      this.a(new ItemStack(Items.cTM, 3), "##", "##", "##", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbj.yP()));
      this.a(new ItemStack(Items.cTN, 3), "##", "##", "##", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbk.yP()));
      this.a(new ItemStack(Items.cTO, 3), "##", "##", "##", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbl.yP()));
      this.a(new ItemStack(Items.cTP, 3), "##", "##", "##", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbm.yP()));
      this.a(new ItemStack(Blocks.cQv, 2), "###", "###", '#', Blocks.cOx);
      this.a(new ItemStack(Items.cTV, 3), "##", "##", "##", '#', Items.cSD);
      this.a(new ItemStack(Blocks.cRO, 1), "##", "##", '#', Items.cSD);
      this.a(new ItemStack(Items.cTJ, 3), "###", "###", " X ", '#', Blocks.cOx, 'X', Items.cSS);
      this.a(new ItemStack(Items.cUt, 1), "AAA", "BEB", "CCC", 'A', Items.cUa, 'B', Items.cUs, 'C', Items.cTi, 'E', Items.cUj);
      this.a(new ItemStack(Items.cUs, 1), "#", '#', Items.cUd);
      this.a(new ItemStack(Blocks.cOx, 4, BlockPlanks$EnumType.bbh.yP()), "#", '#', new ItemStack(Blocks.cOJ, 1, BlockPlanks$EnumType.bbh.yP()));
      this.a(new ItemStack(Blocks.cOx, 4, BlockPlanks$EnumType.bbi.yP()), "#", '#', new ItemStack(Blocks.cOJ, 1, BlockPlanks$EnumType.bbi.yP()));
      this.a(new ItemStack(Blocks.cOx, 4, BlockPlanks$EnumType.bbj.yP()), "#", '#', new ItemStack(Blocks.cOJ, 1, BlockPlanks$EnumType.bbj.yP()));
      this.a(new ItemStack(Blocks.cOx, 4, BlockPlanks$EnumType.bbk.yP()), "#", '#', new ItemStack(Blocks.cOJ, 1, BlockPlanks$EnumType.bbk.yP()));
      this.a(new ItemStack(Blocks.cOx, 4, 4 + BlockPlanks$EnumType.bbl.yP() - 4), "#", '#', new ItemStack(Blocks.cOK, 1, BlockPlanks$EnumType.bbl.yP() - 4));
      this.a(new ItemStack(Blocks.cOx, 4, 4 + BlockPlanks$EnumType.bbm.yP() - 4), "#", '#', new ItemStack(Blocks.cOK, 1, BlockPlanks$EnumType.bbm.yP() - 4));
      this.a(new ItemStack(Items.cSS, 4), "#", "#", '#', Blocks.cOx);
      this.a(new ItemStack(Blocks.cPs, 4), "X", "#", 'X', Items.cSB, '#', Items.cSS);
      this.a(new ItemStack(Blocks.cPs, 4), "X", "#", 'X', new ItemStack(Items.cSB, 1, 1), '#', Items.cSS);
      this.a(new ItemStack(Items.cST, 4), "# #", " # ", '#', Blocks.cOx);
      this.a(new ItemStack(Items.cUU, 3), "# #", " # ", '#', Blocks.cOO);
      this.a(new ItemStack(Blocks.cPN, 16), "X X", "X#X", "X X", 'X', Items.cSD, '#', Items.cSS);
      this.a(new ItemStack(Blocks.cOV, 6), "X X", "X#X", "XRX", 'X', Items.cSE, 'R', Items.cTW, '#', Items.cSS);
      this.a(new ItemStack(Blocks.cRK, 6), "XSX", "X#X", "XSX", 'X', Items.cSD, '#', Blocks.cPX, 'S', Items.cSS);
      this.a(new ItemStack(Blocks.cOW, 6), "X X", "X#X", "XRX", 'X', Items.cSD, 'R', Items.cTW, '#', Blocks.cPR);
      this.a(new ItemStack(Items.cTT, 1), "# #", "###", '#', Items.cSD);
      this.a(new ItemStack(Items.cVa, 1), "# #", "# #", "###", '#', Items.cSD);
      this.a(new ItemStack(Items.cUZ, 1), " B ", "###", '#', Blocks.cOw, 'B', Items.cUP);
      this.a(new ItemStack(Blocks.cQr, 1), "A", "B", 'A', Blocks.cQm, 'B', Blocks.cPs);
      this.a(new ItemStack(Items.cUh, 1), "A", "B", 'A', Blocks.cPw, 'B', Items.cTT);
      this.a(new ItemStack(Items.cUi, 1), "A", "B", 'A', Blocks.cPD, 'B', Items.cTT);
      this.a(new ItemStack(Items.cVB, 1), "A", "B", 'A', Blocks.cPo, 'B', Items.cTT);
      this.a(new ItemStack(Items.cVC, 1), "A", "B", 'A', Blocks.cRH, 'B', Items.cTT);
      this.a(new ItemStack(Items.cTY, 1), "# #", "###", '#', Blocks.cOx);
      this.a(new ItemStack(Items.cTQ, 1), "# #", " # ", '#', Items.cSD);
      this.a(new ItemStack(Items.cVk, 1), "# #", " # ", '#', Items.cUb);
      this.b(new ItemStack(Items.cSx, 1), new ItemStack(Items.cSD, 1), new ItemStack(Items.cTE, 1));
      this.a(new ItemStack(Items.cTj, 1), "###", '#', Items.cTi);
      this.a(new ItemStack(Blocks.cPv, 4), "#  ", "## ", "###", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbh.yP()));
      this.a(new ItemStack(Blocks.cRn, 4), "#  ", "## ", "###", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbj.yP()));
      this.a(new ItemStack(Blocks.cRm, 4), "#  ", "## ", "###", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbi.yP()));
      this.a(new ItemStack(Blocks.cRo, 4), "#  ", "## ", "###", '#', new ItemStack(Blocks.cOx, 1, BlockPlanks$EnumType.bbk.yP()));
      this.a(new ItemStack(Blocks.cRU, 4), "#  ", "## ", "###", '#', new ItemStack(Blocks.cOx, 1, 4 + BlockPlanks$EnumType.bbl.yP() - 4));
      this.a(new ItemStack(Blocks.cRV, 4), "#  ", "## ", "###", '#', new ItemStack(Blocks.cOx, 1, 4 + BlockPlanks$EnumType.bbm.yP() - 4));
      this.a(new ItemStack(Items.cUl, 1), "  #", " #X", "# X", '#', Items.cSS, 'X', Items.cSZ);
      this.a(new ItemStack(Items.cVs, 1), "# ", " X", '#', Items.cUl, 'X', Items.cVl);
      this.a(new ItemStack(Blocks.cPO, 4), "#  ", "## ", "###", '#', Blocks.cOw);
      this.a(new ItemStack(Blocks.cQM, 4), "#  ", "## ", "###", '#', Blocks.cPn);
      this.a(new ItemStack(Blocks.cQN, 4), "#  ", "## ", "###", '#', Blocks.cQx);
      this.a(new ItemStack(Blocks.cQS, 4), "#  ", "## ", "###", '#', Blocks.cQQ);
      this.a(new ItemStack(Blocks.cRg, 4), "#  ", "## ", "###", '#', Blocks.cOS);
      this.a(new ItemStack(Blocks.cSf, 4), "#  ", "## ", "###", '#', Blocks.cSe);
      this.a(new ItemStack(Blocks.cRJ, 4), "#  ", "## ", "###", '#', Blocks.cRI);
      this.a(new ItemStack(Items.cTH, 1), "###", "#X#", "###", '#', Items.cSS, 'X', Blocks.cPd);
      this.a(new ItemStack(Items.cVj, 1), "###", "#X#", "###", '#', Items.cSS, 'X', Items.cTZ);
      this.a(new ItemStack(Items.cTI, 1, 0), "###", "#X#", "###", '#', Items.cSE, 'X', Items.cSy);
      this.a(new ItemStack(Items.cTI, 1, 1), "###", "#X#", "###", '#', Blocks.cPj, 'X', Items.cSy);
      this.a(new ItemStack(Items.cVq, 1, 0), "###", "#X#", "###", '#', Items.cUR, 'X', Items.cVl);
      this.a(new ItemStack(Items.cVc, 1), "###", "#X#", "###", '#', Items.cUR, 'X', Items.cUz);
      this.a(new ItemStack(Blocks.cPQ, 1), "X", "#", '#', Blocks.cOw, 'X', Items.cSS);
      this.a(new ItemStack(Blocks.cRj, 2), "I", "S", "#", '#', Blocks.cOx, 'S', Items.cSS, 'I', Items.cSD);
      this.a(new ItemStack(Blocks.cPX, 1), "X", "#", '#', Items.cSS, 'X', Items.cTW);
      this.a(new ItemStack(Items.cUv, 1), "#X#", "III", '#', Blocks.cPX, 'X', Items.cTW, 'I', new ItemStack(Blocks.cOt, 1, BlockStone$EnumType.beV.yP()));
      this.a(new ItemStack(Items.cVy, 1), " # ", "#X#", "III", '#', Blocks.cPX, 'X', Items.cVA, 'I', new ItemStack(Blocks.cOt, 1, BlockStone$EnumType.beV.yP()));
      this.a(new ItemStack(Items.cUm, 1), " # ", "#X#", " # ", '#', Items.cSE, 'X', Items.cTW);
      this.a(new ItemStack(Items.cUk, 1), " # ", "#X#", " # ", '#', Items.cSD, 'X', Items.cTW);
      this.a(new ItemStack(Items.cVp, 1), "###", "#X#", "###", '#', Items.cUe, 'X', Items.cUk);
      this.a(new ItemStack(Blocks.cPY, 1), "#", '#', new ItemStack(Blocks.cOt, 1, BlockStone$EnumType.beV.yP()));
      this.a(new ItemStack(Blocks.cRv, 1), "#", '#', Blocks.cOx);
      this.a(new ItemStack(Blocks.cPR, 1), "##", '#', new ItemStack(Blocks.cOt, 1, BlockStone$EnumType.beV.yP()));
      this.a(new ItemStack(Blocks.cPT, 1), "##", '#', Blocks.cOx);
      this.a(new ItemStack(Blocks.cRA, 1), "##", '#', Items.cSD);
      this.a(new ItemStack(Blocks.cRz, 1), "##", '#', Items.cSE);
      this.a(new ItemStack(Blocks.cOR, 1), "###", "#X#", "#R#", '#', Blocks.cOw, 'X', Items.cSz, 'R', Items.cTW);
      this.a(new ItemStack(Blocks.cRL, 1), "###", "# #", "#R#", '#', Blocks.cOw, 'R', Items.cTW);
      this.a(new ItemStack(Blocks.cPb, 1), "TTT", "#X#", "#R#", '#', Blocks.cOw, 'X', Items.cSD, 'R', Items.cTW, 'T', Blocks.cOx);
      this.a(new ItemStack(Blocks.cOX, 1), "S", "P", 'S', Items.cUg, 'P', Blocks.cPb);
      this.a(new ItemStack(Items.cUu, 1), "###", "XXX", '#', Blocks.cPd, 'X', Blocks.cOx);
      this.a(new ItemStack(Blocks.cQU, 1), " B ", "D#D", "###", '#', Blocks.cPr, 'B', Items.cUf, 'D', Items.cSC);
      this.a(new ItemStack(Blocks.cRx, 1), "III", " i ", "iii", 'I', Blocks.cPk, 'i', Items.cSD);
      this.a(new ItemStack(Items.cTZ), "##", "##", '#', Items.cUM);
      this.b(new ItemStack(Items.cVb, 1), Items.cUO, Items.cUX);
      this.b(new ItemStack(Items.cVf, 3), Items.cTb, Items.cUX, Items.cSB);
      this.b(new ItemStack(Items.cVf, 3), Items.cTb, Items.cUX, new ItemStack(Items.cSB, 1, 1));
      this.a(new ItemStack(Blocks.cRD), "GGG", "QQQ", "WWW", 'G', Blocks.cOO, 'Q', Items.cVA, 'W', Blocks.cRe);
      this.a(new ItemStack(Blocks.cRH), "I I", "ICI", " I ", 'I', Items.cSD, 'C', Blocks.cPw);
      this.a(new ItemStack(Items.cVD, 1), "///", " / ", "/_/", '/', Items.cSS, '_', new ItemStack(Blocks.cPm, 1, BlockStoneSlab$EnumType.bfy.yP()));
      Collections.sort(this.daH, new b(this));
   }

   public u a(ItemStack var1, Object... var2) {
      String var3 = "";
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      if (var2[var4] instanceof String[]) {
         String[] var11 = (String[])var2[var4++];

         for (int var8 = 0; var8 < var11.length; var8++) {
            String var9 = var11[var8];
            var6++;
            var5 = var9.length();
            var3 = var3 + var9;
         }
      } else {
         while (var2[var4] instanceof String) {
            String var7 = (String)var2[var4++];
            var6++;
            var5 = var7.length();
            var3 = var3 + var7;
         }
      }

      HashMap var12;
      for (var12 = Maps.newHashMap(); var4 < var2.length; var4 += 2) {
         Character var13 = (Character)var2[var4];
         ItemStack var15 = null;
         if (var2[var4 + 1] instanceof Item) {
            var15 = new ItemStack((Item)var2[var4 + 1]);
         } else if (var2[var4 + 1] instanceof Block) {
            var15 = new ItemStack((Block)var2[var4 + 1], 1, 32767);
         } else if (var2[var4 + 1] instanceof ItemStack) {
            var15 = (ItemStack)var2[var4 + 1];
         }

         var12.put(var13, var15);
      }

      ItemStack[] var14 = new ItemStack[var5 * var6];

      for (int var16 = 0; var16 < var5 * var6; var16++) {
         char var10 = var3.charAt(var16);
         if (var12.containsKey(var10)) {
            var14[var16] = ((ItemStack)var12.get(var10)).aeS();
         } else {
            var14[var16] = null;
         }
      }

      u var17 = new u(var5, var6, var14, var1);
      this.daH.add(var17);
      return var17;
   }

   public void b(ItemStack var1, Object... var2) {
      ArrayList var3 = Lists.newArrayList();

      for (Object var7 : var2) {
         if (var7 instanceof ItemStack) {
            var3.add(((ItemStack)var7).aeS());
         } else if (var7 instanceof Item) {
            var3.add(new ItemStack((Item)var7));
         } else {
            if (!(var7 instanceof Block)) {
               throw new IllegalArgumentException("Invalid shapeless recipe: unknown type " + var7.getClass().getName() + "!");
            }

            var3.add(new ItemStack((Block)var7));
         }
      }

      this.daH.add(new v(var1, var3));
   }

   public void a(d var1) {
      this.daH.add(var1);
   }

   public ItemStack a(af var1, World var2) {
      for (d var4 : this.daH) {
         if (var4.c(var1, var2)) {
            return var4.a(var1);
         }
      }

      return null;
   }

   public ItemStack[] b(af var1, World var2) {
      for (d var4 : this.daH) {
         if (var4.c(var1, var2)) {
            return var4.b(var1);
         }
      }

      ItemStack[] var5 = new ItemStack[var1.Zu()];

      for (int var6 = 0; var6 < var5.length; var6++) {
         var5[var6] = var1.fi(var6);
      }

      return var5;
   }

   public List<d> afl() {
      return this.daH;
   }
}
