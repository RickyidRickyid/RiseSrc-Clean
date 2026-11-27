package net.minecraft.entity.item;

import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ab;
import net.minecraft.item.Item;
import net.minecraft.tileentity.z;
import net.minecraft.util.ad;
import net.minecraft.util.ah;
import net.minecraft.world.World;

public class r extends o implements net.minecraft.tileentity.a {
   private boolean cGo = true;
   private int cGp = -1;
   private final net.minecraft.util.b cGq = net.minecraft.util.b.dxd;

   public r(World var1) {
      super(var1);
   }

   public r(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   public m WY() {
      return m.cGd;
   }

   @Override
   public IBlockState WZ() {
      return Blocks.cRH.yz();
   }

   @Override
   public int Zq() {
      return 1;
   }

   @Override
   public int Zu() {
      return 5;
   }

   @Override
   public boolean o(EntityPlayer var1) {
      if (!this.bes.dGM) {
         var1.a((ab)this);
      }

      return true;
   }

   @Override
   public void b(int var1, int var2, int var3, boolean var4) {
      boolean var5 = !var4;
      if (var5 != this.Zx()) {
         this.aZ(var5);
      }
   }

   public boolean Zx() {
      return this.cGo;
   }

   public void aZ(boolean var1) {
      this.cGo = var1;
   }

   @Override
   public World df() {
      return this.bes;
   }

   @Override
   public double Zy() {
      return this.gW;
   }

   @Override
   public double Zz() {
      return this.gX + 0.5;
   }

   @Override
   public double ZA() {
      return this.gY;
   }

   @Override
   public void DY() {
      super.DY();
      if (!this.bes.dGM && this.UE() && this.Zx()) {
         net.minecraft.util.b var1 = new net.minecraft.util.b(this);
         if (var1.equals(this.cGq)) {
            this.cGp--;
         } else {
            this.fk(0);
         }

         if (!this.ZC()) {
            this.fk(0);
            if (this.ZB()) {
               this.fk(4);
               this.Mi();
            }
         }
      }
   }

   public boolean ZB() {
      if (z.a(this)) {
         return true;
      } else {
         List var1 = this.bes.a(i.class, this.Ve().af(0.25, 0.0, 0.25), ah.dyW);
         if (var1.size() > 0) {
            z.a(this, (i)var1.get(0));
         }

         return false;
      }
   }

   @Override
   public void c(ad var1) {
      super.c(var1);
      if (this.bes.SU().gy("doEntityDrops")) {
         this.a(Item.I(Blocks.cRH), 1, 0.0F);
      }
   }

   @Override
   protected void d(net.minecraft.nbt.n var1) {
      super.d(var1);
      var1.B("TransferCooldown", this.cGp);
   }

   @Override
   protected void e(net.minecraft.nbt.n var1) {
      super.e(var1);
      this.cGp = var1.eJ("TransferCooldown");
   }

   public void fk(int var1) {
      this.cGp = var1;
   }

   public boolean ZC() {
      return this.cGp > 0;
   }

   @Override
   public String yK() {
      return "minecraft:hopper";
   }

   @Override
   public net.minecraft.inventory.b a(net.minecraft.entity.player.g var1, EntityPlayer var2) {
      return new net.minecraft.inventory.o(var1, this, var2);
   }
}
