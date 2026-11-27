package net.minecraft.item;

import com.google.common.collect.Multimap;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class cq extends Item {
   private final Set<Block> daD;
   protected float cYQ = 4.0F;
   public final float daE;
   protected v daF;

   protected cq(float var1, v var2, Set<Block> var3) {
      this.daF = var2;
      this.daD = var3;
      this.cYD = 1;
      this.fW(var2.aes());
      this.cYQ = var2.aet();
      this.daE = var1 + var2.aeu();
      this.d(net.minecraft.creativetab.a.ctc);
   }

   @Override
   public float a(ItemStack var1, Block var2) {
      return this.daD.contains(var2) ? this.cYQ : 1.0F;
   }

   @Override
   public boolean a(ItemStack var1, EntityLivingBase var2, EntityLivingBase var3) {
      var1.b(2, var3);
      return true;
   }

   @Override
   public boolean a(ItemStack var1, World var2, Block var3, net.minecraft.util.b var4, EntityLivingBase var5) {
      if ((double)var3.b(var2, var4) != 0.0) {
         var1.b(1, var5);
      }

      return true;
   }

   @Override
   public boolean aei() {
      return true;
   }

   public v aeK() {
      return this.daF;
   }

   @Override
   public int aeo() {
      return this.daF.aew();
   }

   public String afj() {
      return this.daF.toString();
   }

   @Override
   public boolean b(ItemStack var1, ItemStack var2) {
      return this.daF.aex() == var2.bP() || super.b(var1, var2);
   }

   @Override
   public Multimap<String, net.minecraft.entity.ai.attributes.a> aer() {
      Multimap var1 = super.aer();
      var1.put(net.minecraft.entity.aj.czJ.Ye(), new net.minecraft.entity.ai.attributes.a(cYA, "Tool modifier", (double)this.daE, 0));
      return var1;
   }
}
