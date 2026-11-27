package net.minecraft.item.crafting;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.bd;

public class c {
   private static final c daI = new c();
   private final Map<ItemStack, ItemStack> daJ = Maps.newHashMap();
   private final Map<ItemStack, Float> daK = Maps.newHashMap();

   public static c afm() {
      return daI;
   }

   private c() {
      this.a(Blocks.cOH, new ItemStack(Items.cSD), 0.7F);
      this.a(Blocks.cOG, new ItemStack(Items.cSE), 1.0F);
      this.a(Blocks.cPy, new ItemStack(Items.cSC), 1.0F);
      this.a(Blocks.cOE, new ItemStack(Blocks.cOO), 0.1F);
      this.a(Items.cTF, new ItemStack(Items.cTG), 0.35F);
      this.a(Items.cUC, new ItemStack(Items.cUD), 0.35F);
      this.a(Items.cUE, new ItemStack(Items.cUF), 0.35F);
      this.a(Items.cUI, new ItemStack(Items.cUJ), 0.35F);
      this.a(Items.cUG, new ItemStack(Items.cUH), 0.35F);
      this.a(Blocks.cOw, new ItemStack(Blocks.cOt), 0.1F);
      this.a(new ItemStack(Blocks.cQx, 1, BlockStoneBrick.bfj), new ItemStack(Blocks.cQx, 1, BlockStoneBrick.bfl), 0.1F);
      this.a(Items.cUc, new ItemStack(Items.cUb), 0.3F);
      this.a(Blocks.cQd, new ItemStack(Blocks.cRR), 0.35F);
      this.a(Blocks.cQc, new ItemStack(Items.cUq, 1, net.minecraft.item.b.cYf.aea()), 0.2F);
      this.a(Blocks.cOJ, new ItemStack(Items.cSB, 1, 1), 0.15F);
      this.a(Blocks.cOK, new ItemStack(Items.cSB, 1, 1), 0.15F);
      this.a(Blocks.cRh, new ItemStack(Items.cVi), 1.0F);
      this.a(Items.cVm, new ItemStack(Items.cVn), 0.35F);
      this.a(Blocks.cQn, new ItemStack(Items.cVz), 0.1F);
      this.a(new ItemStack(Blocks.cONN, 1, 1), new ItemStack(Blocks.cONN, 1, 0), 0.15F);

      for (bd var4 : bd.values()) {
         if (var4.aeF()) {
            this.a(new ItemStack(Items.cUo, 1, var4.yP()), new ItemStack(Items.cUp, 1, var4.yP()), 0.35F);
         }
      }

      this.a(Blocks.cOI, new ItemStack(Items.cSB), 0.1F);
      this.a(Blocks.cPU, new ItemStack(Items.cTW), 0.7F);
      this.a(Blocks.cOP, new ItemStack(Items.cUq, 1, net.minecraft.item.b.cYd.aea()), 0.2F);
      this.a(Blocks.cRG, new ItemStack(Items.cVA), 0.2F);
   }

   public void a(Block var1, ItemStack var2, float var3) {
      this.a(Item.I(var1), var2, var3);
   }

   public void a(Item var1, ItemStack var2, float var3) {
      this.a(new ItemStack(var1, 1, 32767), var2, var3);
   }

   public void a(ItemStack var1, ItemStack var2, float var3) {
      this.daJ.put(var1, var2);
      this.daK.put(var2, var3);
   }

   public ItemStack aM(ItemStack var1) {
      for (Entry var3 : this.daJ.entrySet()) {
         if (this.f(var1, (ItemStack)var3.getKey())) {
            return (ItemStack)var3.getValue();
         }
      }

      return null;
   }

   private boolean f(ItemStack var1, ItemStack var2) {
      return var2.bP() == var1.bP() && (var2.yP() == 32767 || var2.yP() == var1.yP());
   }

   public Map<ItemStack, ItemStack> afn() {
      return this.daJ;
   }

   public float aN(ItemStack var1) {
      for (Entry var3 : this.daK.entrySet()) {
         if (this.f(var1, (ItemStack)var3.getKey())) {
            return (Float)var3.getValue();
         }
      }

      return 0.0F;
   }
}
