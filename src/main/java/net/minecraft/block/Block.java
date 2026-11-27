package net.minecraft.block;

import com.google.common.collect.UnmodifiableIterator;
import hackclient.rise.Event_et;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.creativetab.a;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.i;
import net.minecraft.entity.item.w;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.af;
import net.minecraft.stats.n;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.ce;
import net.minecraft.util.cg;
import net.minecraft.util.cj;
import net.minecraft.util.cr;
import net.minecraft.world.World;
import net.minecraft.world.h;
import net.minecraft.world.l;

public class Block {
   private static final ResourceLocation aVs = new ResourceLocation("air");
   public static final cj<ResourceLocation, Block> aVt = new cj<>(aVs);
   public static final cg<IBlockState> aVu = new cg<>();
   private a aVv;
   public static final Block$SoundType aVw = new Block$SoundType("stone", 1.0F, 1.0F);
   public static final Block$SoundType aVx = new Block$SoundType("wood", 1.0F, 1.0F);
   public static final Block$SoundType aVy = new Block$SoundType("gravel", 1.0F, 1.0F);
   public static final Block$SoundType aVz = new Block$SoundType("grass", 1.0F, 1.0F);
   public static final Block$SoundType aVA = new Block$SoundType("stone", 1.0F, 1.0F);
   public static final Block$SoundType aVB = new Block$SoundType("stone", 1.0F, 1.5F);
   public static final Block$SoundType aVC = new Block$1("stone", 1.0F, 1.0F);
   public static final Block$SoundType aVD = new Block$SoundType("cloth", 1.0F, 1.0F);
   public static final Block$SoundType aVE = new Block$SoundType("sand", 1.0F, 1.0F);
   public static final Block$SoundType aVF = new Block$SoundType("snow", 1.0F, 1.0F);
   public static final Block$SoundType aVG = new Block$2("ladder", 1.0F, 1.0F);
   public static final Block$SoundType aVH = new Block$3("anvil", 0.3F, 1.0F);
   public static final Block$SoundType aVI = new Block$4("slime", 1.0F, 1.0F);
   protected boolean aVJ;
   protected int aVK;
   protected boolean aVL;
   protected int aVM;
   protected boolean aVN;
   protected float aVO;
   protected float aVP;
   protected boolean aVQ = true;
   protected boolean aVR;
   protected boolean aVS;
   protected double aVT;
   protected double aVU;
   protected double aVV;
   protected double aVW;
   protected double aVX;
   protected double aVY;
   public Block$SoundType aVZ = aVw;
   public float aWa = 1.0F;
   protected final Material aWb;
   protected final MapColor aWc;
   public float aWd = 0.6F;
   protected final BlockState aWe;
   private IBlockState aWf;
   private String aWg;

   public static int i(Block var0) {
      return aVt.z(var0);
   }

   public static int a(IBlockState var0) {
      Block var1 = var0.dg();
      return i(var1) + (var1.c(var0) << 12);
   }

   public static Block aK(int var0) {
      return aVt.hT(var0);
   }

   public static IBlockState aL(int var0) {
      int var1 = var0 & 4095;
      int var2 = var0 >> 12 & 15;
      return aK(var1).aM(var2);
   }

   public static Block f(Item var0) {
      return var0 instanceof af ? ((af)var0).dg() : null;
   }

   public static Block ct(String var0) {
      ResourceLocation var1 = new ResourceLocation(var0);
      if (aVt.containsKey(var1)) {
         return aVt.w(var1);
      } else {
         try {
            return aVt.hT(Integer.parseInt(var0));
         } catch (NumberFormatException var3) {
            return null;
         }
      }
   }

   public boolean isFullBlock() {
      return this.aVJ;
   }

   public int xK() {
      return this.aVK;
   }

   public boolean xL() {
      return this.aVL;
   }

   public int xM() {
      return this.aVM;
   }

   public boolean xN() {
      return this.aVN;
   }

   public Material xO() {
      return this.aWb;
   }

   public MapColor b(IBlockState var1) {
      return this.aWc;
   }

   public IBlockState aM(int var1) {
      return this.yz();
   }

   public int c(IBlockState var1) {
      if (var1 != null && !var1.AG().isEmpty()) {
         throw new IllegalArgumentException("Don't know how to convert " + var1 + " back into data...");
      } else {
         return 0;
      }
   }

   public IBlockState a(IBlockState var1, l var2, b var3) {
      return var1;
   }

   public Block(Material var1, MapColor var2) {
      this.aWb = var1;
      this.aWc = var2;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      this.aVJ = this.xX();
      this.aVK = this.xX() ? 255 : 0;
      this.aVL = !var1.Aj();
      this.aWe = this.yx();
      this.h(this.aWe.AE());
   }

   protected Block(Material var1) {
      this(var1, var1.Aw());
   }

   protected Block a(Block$SoundType var1) {
      this.aVZ = var1;
      return this;
   }

   protected Block aN(int var1) {
      this.aVK = var1;
      return this;
   }

   protected Block J(float var1) {
      this.aVM = (int)(15.0F * var1);
      return this;
   }

   protected Block K(float var1) {
      this.aVP = var1 * 3.0F;
      return this;
   }

   public boolean xP() {
      return this.aWb.Ak() && this.xS();
   }

   public boolean xQ() {
      return this.aWb.isOpaque() && this.xS() && !this.yi();
   }

   public boolean xR() {
      return this.aWb.Ak() && this.xS();
   }

   public boolean xS() {
      return true;
   }

   public boolean a(l var1, b var2) {
      return !this.aWb.Ak();
   }

   public int xT() {
      return 3;
   }

   public boolean a(World var1, b var2) {
      return false;
   }

   protected Block L(float var1) {
      this.aVO = var1;
      if (this.aVP < var1 * 5.0F) {
         this.aVP = var1 * 5.0F;
      }

      return this;
   }

   protected Block xU() {
      this.L(-1.0F);
      return this;
   }

   public float b(World var1, b var2) {
      return this.aVO;
   }

   protected Block P(boolean var1) {
      this.aVR = var1;
      return this;
   }

   public boolean xV() {
      return this.aVR;
   }

   public boolean xW() {
      return this.aVS;
   }

   public final void a(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.aVT = (double)var1;
      this.aVU = (double)var2;
      this.aVV = (double)var3;
      this.aVW = (double)var4;
      this.aVX = (double)var5;
      this.aVY = (double)var6;
   }

   public int b(l var1, b var2) {
      Block var3 = var1.L(var2).dg();
      int var4 = var1.b(var2, var3.xM());
      if (var4 == 0 && var3 instanceof BlockSlab) {
         var2 = var2.arK();
         var3 = var1.L(var2).dg();
         return var1.b(var2, var3.xM());
      } else {
         return var4;
      }
   }

   public boolean a(l var1, b var2, ao var3) {
      return var3 == ao.dzG && this.aVU > 0.0
         || var3 == ao.dzH && this.aVX < 1.0
         || var3 == ao.dzI && this.aVV > 0.0
         || var3 == ao.dzJ && this.aVY < 1.0
         || var3 == ao.dzK && this.aVT > 0.0
         || var3 == ao.dzL && this.aVW < 1.0
         || !var1.L(var2).dg().xX();
   }

   public boolean b(l var1, b var2, ao var3) {
      return var1.L(var2).dg().xO().Ai();
   }

   public AxisAlignedBB c(World var1, b var2) {
      return new AxisAlignedBB(
         (double)var2.xf() + this.aVT,
         (double)var2.xg() + this.aVU,
         (double)var2.xj() + this.aVV,
         (double)var2.xf() + this.aVW,
         (double)var2.xg() + this.aVX,
         (double)var2.xj() + this.aVY
      );
   }

   public void a(World var1, b var2, IBlockState var3, AxisAlignedBB var4, List<AxisAlignedBB> var5, Entity var6) {
      AxisAlignedBB var7 = this.a(var1, var2, var3);
      if (var6 == d.BL().bki) {
         Event_et var8 = new Event_et(var1, this, var2, var7, var4);
         hackclient.rise.a.a.e().d(var8);
         if (var8.isCancelled()) {
            return;
         }

         if (var8.di() != null && var8.dj().q(var8.di())) {
            var5.add(var8.di());
         }
      } else if (var7 != null && var4.q(var7)) {
         var5.add(var7);
      }
   }

   public AxisAlignedBB a(World var1, b var2, IBlockState var3) {
      return new AxisAlignedBB(
         (double)var2.xf() + this.aVT,
         (double)var2.xg() + this.aVU,
         (double)var2.xj() + this.aVV,
         (double)var2.xf() + this.aVW,
         (double)var2.xg() + this.aVX,
         (double)var2.xj() + this.aVY
      );
   }

   public boolean xX() {
      return true;
   }

   public boolean a(IBlockState var1, boolean var2) {
      return this.xY();
   }

   public boolean xY() {
      return true;
   }

   public void a(World var1, b var2, IBlockState var3, Random var4) {
      this.b(var1, var2, var3, var4);
   }

   public void b(World var1, b var2, IBlockState var3, Random var4) {
   }

   public void c(World var1, b var2, IBlockState var3, Random var4) {
   }

   public void b(World var1, b var2, IBlockState var3) {
   }

   public void a(World var1, b var2, IBlockState var3, Block var4) {
   }

   public int c(World var1) {
      return 10;
   }

   public void c(World var1, b var2, IBlockState var3) {
   }

   public void d(World var1, b var2, IBlockState var3) {
   }

   public int a(Random var1) {
      return 1;
   }

   public Item a(IBlockState var1, Random var2, int var3) {
      return Item.I(this);
   }

   public float h(EntityPlayer var1) {
      float var2 = this.xZ();
      return var2 < 0.0F ? 0.0F : (!var1.F(this) ? var1.E(this) / var2 / 100.0F : var1.E(this) / var2 / 30.0F);
   }

   public float xZ() {
      return this.aVO;
   }

   public float a(EntityPlayer var1, World var2, b var3) {
      float var4 = this.b(var2, var3);
      return var4 < 0.0F ? 0.0F : (!var1.F(this) ? var1.E(this) / var4 / 100.0F : var1.E(this) / var4 / 30.0F);
   }

   public final void a(World var1, b var2, IBlockState var3, int var4) {
      this.a(var1, var2, var3, 1.0F, var4);
   }

   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
      if (!var1.dGM) {
         int var6 = this.a(var5, var1.dGA);

         for (int var7 = 0; var7 < var6; var7++) {
            if (var1.dGA.nextFloat() <= var4) {
               Item var8 = this.a(var3, var1.dGA, var5);
               if (var8 != null) {
                  a(var1, var2, new ItemStack(var8, 1, this.d(var3)));
               }
            }
         }
      }
   }

   public static void a(World var0, b var1, ItemStack var2) {
      if (!var0.dGM && var0.SU().gy("doTileDrops")) {
         float var3 = 0.5F;
         double var4 = (double)(var0.dGA.nextFloat() * 0.5F) + 0.25;
         double var6 = (double)(var0.dGA.nextFloat() * 0.5F) + 0.25;
         double var8 = (double)(var0.dGA.nextFloat() * 0.5F) + 0.25;
         i var10 = new i(var0, (double)var1.xf() + var4, (double)var1.xg() + var6, (double)var1.xj() + var8, var2);
         var10.YZ();
         var0.H(var10);
      }
   }

   protected void a(World var1, b var2, int var3) {
      if (!var1.dGM) {
         while (var3 > 0) {
            int var4 = w.fl(var3);
            var3 -= var4;
            var1.H(new w(var1, (double)var2.xf() + 0.5, (double)var2.xg() + 0.5, (double)var2.xj() + 0.5, var4));
         }
      }
   }

   public int d(IBlockState var1) {
      return 0;
   }

   public float B(Entity var1) {
      return this.aVP / 5.0F;
   }

   public ce a(World var1, b var2, Vec3 var3, Vec3 var4) {
      this.c((l)var1, var2);
      var3 = var3.an((double)(-var2.xf()), (double)(-var2.xg()), (double)(-var2.xj()));
      var4 = var4.an((double)(-var2.xf()), (double)(-var2.xg()), (double)(-var2.xj()));
      Vec3 var5 = var3.a(var4, this.aVT);
      Vec3 var6 = var3.a(var4, this.aVW);
      Vec3 var7 = var3.b(var4, this.aVU);
      Vec3 var8 = var3.b(var4, this.aVX);
      Vec3 var9 = var3.c(var4, this.aVV);
      Vec3 var10 = var3.c(var4, this.aVY);
      if (!this.i(var5)) {
         var5 = null;
      }

      if (!this.i(var6)) {
         var6 = null;
      }

      if (!this.j(var7)) {
         var7 = null;
      }

      if (!this.j(var8)) {
         var8 = null;
      }

      if (!this.k(var9)) {
         var9 = null;
      }

      if (!this.k(var10)) {
         var10 = null;
      }

      Vec3 var11 = null;
      if (var5 != null && (var11 == null || var3.y(var5) < var3.y(var11))) {
         var11 = var5;
      }

      if (var6 != null && (var11 == null || var3.y(var6) < var3.y(var11))) {
         var11 = var6;
      }

      if (var7 != null && (var11 == null || var3.y(var7) < var3.y(var11))) {
         var11 = var7;
      }

      if (var8 != null && (var11 == null || var3.y(var8) < var3.y(var11))) {
         var11 = var8;
      }

      if (var9 != null && (var11 == null || var3.y(var9) < var3.y(var11))) {
         var11 = var9;
      }

      if (var10 != null && (var11 == null || var3.y(var10) < var3.y(var11))) {
         var11 = var10;
      }

      if (var11 == null) {
         return null;
      } else {
         ao var12 = null;
         if (var11 == var5) {
            var12 = ao.dzK;
         }

         if (var11 == var6) {
            var12 = ao.dzL;
         }

         if (var11 == var7) {
            var12 = ao.dzG;
         }

         if (var11 == var8) {
            var12 = ao.dzH;
         }

         if (var11 == var9) {
            var12 = ao.dzI;
         }

         if (var11 == var10) {
            var12 = ao.dzJ;
         }

         return new ce(var11.an((double)var2.xf(), (double)var2.xg(), (double)var2.xj()), var12, var2);
      }
   }

   private boolean i(Vec3 var1) {
      return var1 != null && var1.dDX >= this.aVU && var1.dDX <= this.aVX && var1.dDY >= this.aVV && var1.dDY <= this.aVY;
   }

   private boolean j(Vec3 var1) {
      return var1 != null && var1.dDW >= this.aVT && var1.dDW <= this.aVW && var1.dDY >= this.aVV && var1.dDY <= this.aVY;
   }

   private boolean k(Vec3 var1) {
      return var1 != null && var1.dDW >= this.aVT && var1.dDW <= this.aVW && var1.dDX >= this.aVU && var1.dDX <= this.aVX;
   }

   public void a(World var1, b var2, h var3) {
   }

   public av ya() {
      return av.dBl;
   }

   public boolean a(World var1, b var2, ao var3, ItemStack var4) {
      return this.a(var1, var2, var3);
   }

   public boolean a(World var1, b var2, ao var3) {
      return this.d(var1, var2);
   }

   public boolean d(World var1, b var2) {
      return var1.L(var2).dg().aWb.Aq();
   }

   public boolean a(World var1, b var2, IBlockState var3, EntityPlayer var4, ao var5, float var6, float var7, float var8) {
      return false;
   }

   public void a(World var1, b var2, Entity var3) {
   }

   public IBlockState a(World var1, b var2, ao var3, float var4, float var5, float var6, int var7, EntityLivingBase var8) {
      return this.aM(var7);
   }

   public void a(World var1, b var2, EntityPlayer var3) {
   }

   public Vec3 a(World var1, b var2, Entity var3, Vec3 var4) {
      return var4;
   }

   public void c(l var1, b var2) {
   }

   public final double yb() {
      return this.aVT;
   }

   public final double yc() {
      return this.aVW;
   }

   public final double yd() {
      return this.aVU;
   }

   public final double ye() {
      return this.aVX;
   }

   public final double yf() {
      return this.aVV;
   }

   public final double yg() {
      return this.aVY;
   }

   public int yh() {
      return 16777215;
   }

   public int e(IBlockState var1) {
      return 16777215;
   }

   public int a(l var1, b var2, int var3) {
      return 16777215;
   }

   public final int d(l var1, b var2) {
      return this.a(var1, var2, 0);
   }

   public int a(l var1, b var2, IBlockState var3, ao var4) {
      return 0;
   }

   public boolean yi() {
      return false;
   }

   public void a(World var1, b var2, IBlockState var3, Entity var4) {
   }

   public int b(l var1, b var2, IBlockState var3, ao var4) {
      return 0;
   }

   public void yj() {
   }

   public void a(World var1, EntityPlayer var2, b var3, IBlockState var4, net.minecraft.tileentity.d var5) {
      var2.a(n.dtS[i(this)]);
      var2.bs(0.025F);
      if (this.yk() && net.minecraft.enchantment.l.L(var2)) {
         ItemStack var7 = this.f(var4);
         if (var7 != null) {
            a(var1, var3, var7);
         }
      } else {
         int var6 = net.minecraft.enchantment.l.M(var2);
         this.a(var1, var3, var4, var6);
      }
   }

   protected boolean yk() {
      return this.xS() && !this.aVS;
   }

   protected ItemStack f(IBlockState var1) {
      int var2 = 0;
      Item var3 = Item.I(this);
      if (var3 != null && var3.aee()) {
         var2 = this.c(var1);
      }

      return new ItemStack(var3, 1, var2);
   }

   public int a(int var1, Random var2) {
      return this.a(var2);
   }

   public void a(World var1, b var2, IBlockState var3, EntityLivingBase var4, ItemStack var5) {
   }

   public boolean yl() {
      return !this.aWb.Ai() && !this.aWb.Ah();
   }

   public Block cu(String var1) {
      this.aWg = var1;
      return this;
   }

   public String yn() {
      return cr.go(this.yo() + ".name");
   }

   public String yo() {
      return "tile." + this.aWg;
   }

   public boolean a(World var1, b var2, IBlockState var3, int var4, int var5) {
      return false;
   }

   public boolean yp() {
      return this.aVQ;
   }

   protected Block yq() {
      this.aVQ = false;
      return this;
   }

   public int yr() {
      return this.aWb.As();
   }

   public float ys() {
      return this.xP() ? 0.2F : 1.0F;
   }

   public void a(World var1, b var2, Entity var3, float var4) {
      var3.r(var4, 1.0F);
   }

   public void a(World var1, Entity var2) {
      var2.ug = 0.0;
   }

   public Item e(World var1, b var2) {
      return Item.I(this);
   }

   public int f(World var1, b var2) {
      return this.d(var1.L(var2));
   }

   public void a(Item var1, a var2, List<ItemStack> var3) {
      var3.add(new ItemStack(var1, 1, 0));
   }

   public a yt() {
      return this.aVv;
   }

   public Block a(a var1) {
      this.aVv = var1;
      return this;
   }

   public void a(World var1, b var2, IBlockState var3, EntityPlayer var4) {
   }

   public void g(World var1, b var2) {
   }

   public boolean yu() {
      return false;
   }

   public boolean yv() {
      return true;
   }

   public boolean a(h var1) {
      return true;
   }

   public boolean j(Block var1) {
      return this == var1;
   }

   public static boolean c(Block var0, Block var1) {
      return var0 != null && var1 != null && (var0 == var1 || var0.j(var1));
   }

   public boolean yw() {
      return false;
   }

   public int h(World var1, b var2) {
      return 0;
   }

   public IBlockState g(IBlockState var1) {
      return var1;
   }

   protected BlockState yx() {
      return new BlockState(this);
   }

   public BlockState yy() {
      return this.aWe;
   }

   protected final void h(IBlockState var1) {
      this.aWf = var1;
   }

   public final IBlockState yz() {
      return this.aWf;
   }

   public Block$EnumOffsetType yA() {
      return Block$EnumOffsetType.aWh;
   }

   @Override
   public String toString() {
      return "Block{" + aVt.y(this) + "}";
   }

   public static void yB() {
      a(0, aVs, new BlockAir().cu("air"));
      a(1, "stone", new BlockStone().L(1.5F).K(10.0F).a(aVA).cu("stone"));
      a(2, "grass", new BlockGrass().L(0.6F).a(aVz).cu("grass"));
      a(3, "dirt", new BlockDirt().L(0.5F).a(aVy).cu("dirt"));
      Block var0 = new Block(Material.bhQ).L(2.0F).K(10.0F).a(aVA).cu("stonebrick").a(a.csV);
      a(4, "cobblestone", var0);
      Block var1 = new BlockPlanks().L(2.0F).K(5.0F).a(aVx).cu("wood");
      a(5, "planks", var1);
      a(6, "sapling", new BlockSapling().L(0.0F).a(aVz).cu("sapling"));
      a(7, "bedrock", new Block(Material.bhQ).xU().K(6000000.0F).a(aVA).cu("bedrock").yq().a(a.csV));
      a(8, "flowing_water", new BlockDynamicLiquid(Material.bhT).L(100.0F).aN(3).cu("water").yq());
      a(9, "water", new BlockStaticLiquid(Material.bhT).L(100.0F).aN(3).cu("water").yq());
      a(10, "flowing_lava", new BlockDynamicLiquid(Material.bhU).L(100.0F).J(1.0F).cu("lava").yq());
      a(11, "lava", new BlockStaticLiquid(Material.bhU).L(100.0F).J(1.0F).cu("lava").yq());
      a(12, "sand", new BlockSand().L(0.5F).a(aVE).cu("sand"));
      a(13, "gravel", new BlockGravel().L(0.6F).a(aVy).cu("gravel"));
      a(14, "gold_ore", new BlockOre().L(3.0F).K(5.0F).a(aVA).cu("oreGold"));
      a(15, "iron_ore", new BlockOre().L(3.0F).K(5.0F).a(aVA).cu("oreIron"));
      a(16, "coal_ore", new BlockOre().L(3.0F).K(5.0F).a(aVA).cu("oreCoal"));
      a(17, "log", new BlockOldLog().cu("log"));
      a(18, "leaves", new BlockOldLeaf().cu("leaves"));
      a(19, "sponge", new BlockSponge().L(0.6F).a(aVz).cu("sponge"));
      a(20, "glass", new BlockGlass(Material.bie, false).L(0.3F).a(aVC).cu("glass"));
      a(21, "lapis_ore", new BlockOre().L(3.0F).K(5.0F).a(aVA).cu("oreLapis"));
      a(22, "lapis_block", new Block(Material.bhR, MapColor.bhG).L(3.0F).K(5.0F).a(aVA).cu("blockLapis").a(a.csV));
      a(23, "dispenser", new BlockDispenser().L(3.5F).a(aVA).cu("dispenser"));
      Block var2 = new BlockSandStone().a(aVA).L(0.8F).cu("sandStone");
      a(24, "sandstone", var2);
      a(25, "noteblock", new BlockNote().L(0.8F).cu("musicBlock"));
      a(26, "bed", new BlockBed().a(aVx).L(0.2F).cu("bed").yq());
      a(27, "golden_rail", new BlockRailPowered().L(0.7F).a(aVB).cu("goldenRail"));
      a(28, "detector_rail", new BlockRailDetector().L(0.7F).a(aVB).cu("detectorRail"));
      a(29, "sticky_piston", new BlockPistonBase(true).cu("pistonStickyBase"));
      a(30, "web", new BlockWeb().aN(1).L(4.0F).cu("web"));
      a(31, "tallgrass", new BlockTallGrass().L(0.0F).a(aVz).cu("tallgrass"));
      a(32, "deadbush", new BlockDeadBush().L(0.0F).a(aVz).cu("deadbush"));
      a(33, "piston", new BlockPistonBase(false).cu("pistonBase"));
      a(34, "piston_head", new BlockPistonExtension().cu("pistonBase"));
      a(35, "wool", new BlockColored(Material.bhZ).L(0.8F).a(aVD).cu("cloth"));
      a(36, "piston_extension", new BlockPistonMoving());
      a(37, "yellow_flower", new BlockYellowFlower().L(0.0F).a(aVz).cu("flower1"));
      a(38, "red_flower", new BlockRedFlower().L(0.0F).a(aVz).cu("flower2"));
      Block var3 = new BlockMushroom().L(0.0F).a(aVz).J(0.125F).cu("mushroom");
      a(39, "brown_mushroom", var3);
      Block var4 = new BlockMushroom().L(0.0F).a(aVz).cu("mushroom");
      a(40, "red_mushroom", var4);
      a(41, "gold_block", new Block(Material.bhR, MapColor.bhE).L(3.0F).K(10.0F).a(aVB).cu("blockGold").a(a.csV));
      a(42, "iron_block", new Block(Material.bhR, MapColor.bhg).L(5.0F).K(10.0F).a(aVB).cu("blockIron").a(a.csV));
      a(43, "double_stone_slab", new BlockDoubleStoneSlab().L(2.0F).K(10.0F).a(aVA).cu("stoneSlab"));
      a(44, "stone_slab", new BlockHalfStoneSlab().L(2.0F).K(10.0F).a(aVA).cu("stoneSlab"));
      Block var5 = new Block(Material.bhQ, MapColor.bhC).L(2.0F).K(10.0F).a(aVA).cu("brick").a(a.csV);
      a(45, "brick_block", var5);
      a(46, "tnt", new BlockTNT().L(0.0F).a(aVz).cu("tnt"));
      a(47, "bookshelf", new BlockBookshelf().L(1.5F).a(aVx).cu("bookshelf"));
      a(48, "mossy_cobblestone", new Block(Material.bhQ).L(2.0F).K(10.0F).a(aVA).cu("stoneMoss").a(a.csV));
      a(49, "obsidian", new BlockObsidian().L(50.0F).K(2000.0F).a(aVA).cu("obsidian"));
      a(50, "torch", new BlockTorch().L(0.0F).J(0.9375F).a(aVx).cu("torch"));
      a(51, "fire", new BlockFire().L(0.0F).J(1.0F).a(aVD).cu("fire").yq());
      a(52, "mob_spawner", new BlockMobSpawner().L(5.0F).a(aVB).cu("mobSpawner").yq());
      a(53, "oak_stairs", new BlockStairs(var1.yz().a(BlockPlanks.bbg, BlockPlanks$EnumType.bbh)).cu("stairsWood"));
      a(54, "chest", new BlockChest(0).L(2.5F).a(aVx).cu("chest"));
      a(55, "redstone_wire", new BlockRedstoneWire().L(0.0F).a(aVw).cu("redstoneDust").yq());
      a(56, "diamond_ore", new BlockOre().L(3.0F).K(5.0F).a(aVA).cu("oreDiamond"));
      a(57, "diamond_block", new Block(Material.bhR, MapColor.bhF).L(5.0F).K(10.0F).a(aVB).cu("blockDiamond").a(a.csV));
      a(58, "crafting_table", new BlockWorkbench().L(2.5F).a(aVx).cu("workbench"));
      a(59, "wheat", new BlockCrops().cu("crops"));
      Block var6 = new BlockFarmland().L(0.6F).a(aVy).cu("farmland");
      a(60, "farmland", var6);
      a(61, "furnace", new BlockFurnace(false).L(3.5F).a(aVA).cu("furnace").a(a.csW));
      a(62, "lit_furnace", new BlockFurnace(true).L(3.5F).a(aVA).J(0.875F).cu("furnace"));
      a(63, "standing_sign", new BlockStandingSign().L(1.0F).a(aVx).cu("sign").yq());
      a(64, "wooden_door", new BlockDoor(Material.bhP).L(3.0F).a(aVx).cu("doorOak").yq());
      a(65, "ladder", new BlockLadder().L(0.4F).a(aVG).cu("ladder"));
      a(66, "rail", new BlockRail().L(0.7F).a(aVB).cu("rail"));
      a(67, "stone_stairs", new BlockStairs(var0.yz()).cu("stairsStone"));
      a(68, "wall_sign", new BlockWallSign().L(1.0F).a(aVx).cu("sign").yq());
      a(69, "lever", new BlockLever().L(0.5F).a(aVx).cu("lever"));
      a(70, "stone_pressure_plate", new BlockPressurePlate(Material.bhQ, BlockPressurePlate$Sensitivity.bbF).L(0.5F).a(aVA).cu("pressurePlateStone"));
      a(71, "iron_door", new BlockDoor(Material.bhR).L(5.0F).a(aVB).cu("doorIron").yq());
      a(72, "wooden_pressure_plate", new BlockPressurePlate(Material.bhP, BlockPressurePlate$Sensitivity.bbE).L(0.5F).a(aVx).cu("pressurePlateWood"));
      a(73, "redstone_ore", new BlockRedstoneOre(false).L(3.0F).K(5.0F).a(aVA).cu("oreRedstone").a(a.csV));
      a(74, "lit_redstone_ore", new BlockRedstoneOre(true).J(0.625F).L(3.0F).K(5.0F).a(aVA).cu("oreRedstone"));
      a(75, "unlit_redstone_torch", new BlockRedstoneTorch(false).L(0.0F).a(aVx).cu("notGate"));
      a(76, "redstone_torch", new BlockRedstoneTorch(true).L(0.0F).J(0.5F).a(aVx).cu("notGate").a(a.csX));
      a(77, "stone_button", new BlockButtonStone().L(0.5F).a(aVA).cu("button"));
      a(78, "snow_layer", new BlockSnow().L(0.1F).a(aVF).cu("snow").aN(0));
      a(79, "ice", new BlockIce().L(0.5F).aN(3).a(aVC).cu("ice"));
      a(80, "snow", new BlockSnowBlock().L(0.2F).a(aVF).cu("snow"));
      a(81, "cactus", new BlockCactus().L(0.4F).a(aVD).cu("cactus"));
      a(82, "clay", new BlockClay().L(0.6F).a(aVy).cu("clay"));
      a(83, "reeds", new BlockReed().L(0.0F).a(aVz).cu("reeds").yq());
      a(84, "jukebox", new BlockJukebox().L(2.0F).K(10.0F).a(aVA).cu("jukebox"));
      a(85, "fence", new BlockFence(Material.bhP, BlockPlanks$EnumType.bbh.zn()).L(2.0F).K(5.0F).a(aVx).cu("fence"));
      Block var7 = new BlockPumpkin().L(1.0F).a(aVx).cu("pumpkin");
      a(86, "pumpkin", var7);
      a(87, "netherrack", new BlockNetherrack().L(0.4F).a(aVA).cu("hellrock"));
      a(88, "soul_sand", new BlockSoulSand().L(0.5F).a(aVE).cu("hellsand"));
      a(89, "glowstone", new BlockGlowstone(Material.bie).L(0.3F).a(aVC).J(1.0F).cu("lightgem"));
      a(90, "portal", new BlockPortal().L(-1.0F).a(aVC).J(0.75F).cu("portal"));
      a(91, "lit_pumpkin", new BlockPumpkin().L(1.0F).a(aVx).J(1.0F).cu("litpumpkin"));
      a(92, "cake", new BlockCake().L(0.5F).a(aVD).cu("cake").yq());
      a(93, "unpowered_repeater", new BlockRedstoneRepeater(false).L(0.0F).a(aVx).cu("diode").yq());
      a(94, "powered_repeater", new BlockRedstoneRepeater(true).L(0.0F).a(aVx).cu("diode").yq());
      a(95, "stained_glass", new BlockStainedGlass(Material.bie).L(0.3F).a(aVC).cu("stainedGlass"));
      a(96, "trapdoor", new BlockTrapDoor(Material.bhP).L(3.0F).a(aVx).cu("trapdoor").yq());
      a(97, "monster_egg", new BlockSilverfish().L(0.75F).cu("monsterStoneEgg"));
      Block var8 = new BlockStoneBrick().L(1.5F).K(10.0F).a(aVA).cu("stonebricksmooth");
      a(98, "stonebrick", var8);
      a(99, "brown_mushroom_block", new BlockHugeMushroom(Material.bhP, MapColor.bhk, var3).L(0.2F).a(aVx).cu("mushroom"));
      a(100, "red_mushroom_block", new BlockHugeMushroom(Material.bhP, MapColor.bhC, var4).L(0.2F).a(aVx).cu("mushroom"));
      a(101, "iron_bars", new BlockPane(Material.bhR, true).L(5.0F).K(10.0F).a(aVB).cu("fenceIron"));
      a(102, "glass_pane", new BlockPane(Material.bie, false).L(0.3F).a(aVC).cu("thinGlass"));
      Block var9 = new BlockMelon().L(1.0F).a(aVx).cu("melon");
      a(103, "melon_block", var9);
      a(104, "pumpkin_stem", new BlockStem(var7).L(0.0F).a(aVx).cu("pumpkinStem"));
      a(105, "melon_stem", new BlockStem(var9).L(0.0F).a(aVx).cu("pumpkinStem"));
      a(106, "vine", new BlockVine().L(0.2F).a(aVz).cu("vine"));
      a(107, "fence_gate", new BlockFenceGate(BlockPlanks$EnumType.bbh).L(2.0F).K(5.0F).a(aVx).cu("fenceGate"));
      a(108, "brick_stairs", new BlockStairs(var5.yz()).cu("stairsBrick"));
      a(109, "stone_brick_stairs", new BlockStairs(var8.yz().a(BlockStoneBrick.bfi, BlockStoneBrick$EnumType.bfn)).cu("stairsStoneBrickSmooth"));
      a(110, "mycelium", new BlockMycelium().L(0.6F).a(aVz).cu("mycel"));
      a(111, "waterlily", new BlockLilyPad().L(0.0F).a(aVz).cu("waterlily"));
      Block var10 = new BlockNetherBrick().L(2.0F).K(10.0F).a(aVA).cu("netherBrick").a(a.csV);
      a(112, "nether_brick", var10);
      a(113, "nether_brick_fence", new BlockFence(Material.bhQ, MapColor.bhJ).L(2.0F).K(10.0F).a(aVA).cu("netherFence"));
      a(114, "nether_brick_stairs", new BlockStairs(var10.yz()).cu("stairsNetherBrick"));
      a(115, "nether_wart", new BlockNetherWart().cu("netherStalk"));
      a(116, "enchanting_table", new BlockEnchantmentTable().L(5.0F).K(2000.0F).cu("enchantmentTable"));
      a(117, "brewing_stand", new BlockBrewingStand().L(0.5F).J(0.125F).cu("brewingStand"));
      a(118, "cauldron", new BlockCauldron().L(2.0F).cu("cauldron"));
      a(119, "end_portal", new BlockEndPortal(Material.biq).L(-1.0F).K(6000000.0F));
      a(120, "end_portal_frame", new BlockEndPortalFrame().a(aVC).J(0.125F).L(-1.0F).cu("endPortalFrame").K(6000000.0F).a(a.csW));
      a(121, "end_stone", new Block(Material.bhQ, MapColor.bhc).L(3.0F).K(15.0F).a(aVA).cu("whiteStone").a(a.csV));
      a(122, "dragon_egg", new BlockDragonEgg().L(3.0F).K(15.0F).a(aVA).J(0.125F).cu("dragonEgg"));
      a(123, "redstone_lamp", new BlockRedstoneLight(false).L(0.3F).a(aVC).cu("redstoneLight").a(a.csX));
      a(124, "lit_redstone_lamp", new BlockRedstoneLight(true).L(0.3F).a(aVC).cu("redstoneLight"));
      a(125, "double_wooden_slab", new BlockDoubleWoodSlab().L(2.0F).K(5.0F).a(aVx).cu("woodSlab"));
      a(126, "wooden_slab", new BlockHalfWoodSlab().L(2.0F).K(5.0F).a(aVx).cu("woodSlab"));
      a(127, "cocoa", new BlockCocoa().L(0.2F).K(5.0F).a(aVx).cu("cocoa"));
      a(128, "sandstone_stairs", new BlockStairs(var2.yz().a(BlockSandStone.bdI, BlockSandStone$EnumType.bdL)).cu("stairsSandStone"));
      a(129, "emerald_ore", new BlockOre().L(3.0F).K(5.0F).a(aVA).cu("oreEmerald"));
      a(130, "ender_chest", new BlockEnderChest().L(22.5F).K(1000.0F).a(aVA).cu("enderChest").J(0.5F));
      a(131, "tripwire_hook", new BlockTripWireHook().cu("tripWireSource"));
      a(132, "tripwire", new BlockTripWire().cu("tripWire"));
      a(133, "emerald_block", new Block(Material.bhR, MapColor.bhH).L(5.0F).K(10.0F).a(aVB).cu("blockEmerald").a(a.csV));
      a(134, "spruce_stairs", new BlockStairs(var1.yz().a(BlockPlanks.bbg, BlockPlanks$EnumType.bbi)).cu("stairsWoodSpruce"));
      a(135, "birch_stairs", new BlockStairs(var1.yz().a(BlockPlanks.bbg, BlockPlanks$EnumType.bbj)).cu("stairsWoodBirch"));
      a(136, "jungle_stairs", new BlockStairs(var1.yz().a(BlockPlanks.bbg, BlockPlanks$EnumType.bbk)).cu("stairsWoodJungle"));
      a(137, "command_block", new BlockCommandBlock().xU().K(6000000.0F).cu("commandBlock"));
      a(138, "beacon", new BlockBeacon().cu("beacon").J(1.0F));
      a(139, "cobblestone_wall", new BlockWall(var0).cu("cobbleWall"));
      a(140, "flower_pot", new BlockFlowerPot().L(0.0F).a(aVw).cu("flowerPot"));
      a(141, "carrots", new BlockCarrot().cu("carrots"));
      a(142, "potatoes", new BlockPotato().cu("potatoes"));
      a(143, "wooden_button", new BlockButtonWood().L(0.5F).a(aVx).cu("button"));
      a(144, "skull", new BlockSkull().L(1.0F).a(aVA).cu("skull"));
      a(145, "anvil", new BlockAnvil().L(5.0F).a(aVH).K(2000.0F).cu("anvil"));
      a(146, "trapped_chest", new BlockChest(1).L(2.5F).a(aVx).cu("chestTrap"));
      a(147, "light_weighted_pressure_plate", new BlockPressurePlateWeighted(Material.bhR, 15, MapColor.bhE).L(0.5F).a(aVx).cu("weightedPlate_light"));
      a(148, "heavy_weighted_pressure_plate", new BlockPressurePlateWeighted(Material.bhR, 150).L(0.5F).a(aVx).cu("weightedPlate_heavy"));
      a(149, "unpowered_comparator", new BlockRedstoneComparator(false).L(0.0F).a(aVx).cu("comparator").yq());
      a(150, "powered_comparator", new BlockRedstoneComparator(true).L(0.0F).J(0.625F).a(aVx).cu("comparator").yq());
      a(151, "daylight_detector", new BlockDaylightDetector(false));
      a(152, "redstone_block", new BlockCompressedPowered(Material.bhR, MapColor.bhe).L(5.0F).K(10.0F).a(aVB).cu("blockRedstone").a(a.csX));
      a(153, "quartz_ore", new BlockOre(MapColor.bhJ).L(3.0F).K(5.0F).a(aVA).cu("netherquartz"));
      a(154, "hopper", new BlockHopper().L(3.0F).K(8.0F).a(aVB).cu("hopper"));
      Block var11 = new BlockQuartz().a(aVA).L(0.8F).cu("quartzBlock");
      a(155, "quartz_block", var11);
      a(156, "quartz_stairs", new BlockStairs(var11.yz().a(BlockQuartz.bca, BlockQuartz$EnumType.bcc)).cu("stairsQuartz"));
      a(157, "activator_rail", new BlockRailPowered().L(0.7F).a(aVB).cu("activatorRail"));
      a(158, "dropper", new BlockDropper().L(3.5F).a(aVA).cu("dropper"));
      a(159, "stained_hardened_clay", new BlockColored(Material.bhQ).L(1.25F).K(7.0F).a(aVA).cu("clayHardenedStained"));
      a(160, "stained_glass_pane", new BlockStainedGlassPane().L(0.3F).a(aVC).cu("thinStainedGlass"));
      a(161, "leaves2", new BlockNewLeaf().cu("leaves"));
      a(162, "log2", new BlockNewLog().cu("log"));
      a(163, "acacia_stairs", new BlockStairs(var1.yz().a(BlockPlanks.bbg, BlockPlanks$EnumType.bbl)).cu("stairsWoodAcacia"));
      a(164, "dark_oak_stairs", new BlockStairs(var1.yz().a(BlockPlanks.bbg, BlockPlanks$EnumType.bbm)).cu("stairsWoodDarkOak"));
      a(165, "slime", new BlockSlime().cu("slime").a(aVI));
      a(166, "barrier", new BlockBarrier().cu("barrier"));
      a(167, "iron_trapdoor", new BlockTrapDoor(Material.bhR).L(5.0F).a(aVB).cu("ironTrapdoor").yq());
      a(168, "prismarine", new BlockPrismarine().L(1.5F).K(10.0F).a(aVA).cu("prismarine"));
      a(169, "sea_lantern", new BlockSeaLantern(Material.bie).L(0.3F).a(aVC).J(1.0F).cu("seaLantern"));
      a(170, "hay_block", new BlockHay().L(0.5F).a(aVz).cu("hayBlock").a(a.csV));
      a(171, "carpet", new BlockCarpet().L(0.1F).a(aVD).cu("woolCarpet").aN(0));
      a(172, "hardened_clay", new BlockHardenedClay().L(1.25F).K(7.0F).a(aVA).cu("clayHardened"));
      a(173, "coal_block", new Block(Material.bhQ, MapColor.bhD).L(5.0F).K(10.0F).a(aVA).cu("blockCoal").a(a.csV));
      a(174, "packed_ice", new BlockPackedIce().L(0.5F).a(aVC).cu("icePacked"));
      a(175, "double_plant", new BlockDoublePlant());
      a(176, "standing_banner", new BlockBanner$BlockBannerStanding().L(1.0F).a(aVx).cu("banner").yq());
      a(177, "wall_banner", new BlockBanner$BlockBannerHanging().L(1.0F).a(aVx).cu("banner").yq());
      a(178, "daylight_detector_inverted", new BlockDaylightDetector(true));
      Block var12 = new BlockRedSandstone().a(aVA).L(0.8F).cu("redSandStone");
      a(179, "red_sandstone", var12);
      a(180, "red_sandstone_stairs", new BlockStairs(var12.yz().a(BlockRedSandstone.bcO, BlockRedSandstone$EnumType.bcR)).cu("stairsRedSandStone"));
      a(181, "double_stone_slab2", new BlockDoubleStoneSlabNew().L(2.0F).K(10.0F).a(aVA).cu("stoneSlab2"));
      a(182, "stone_slab2", new BlockHalfStoneSlabNew().L(2.0F).K(10.0F).a(aVA).cu("stoneSlab2"));
      a(183, "spruce_fence_gate", new BlockFenceGate(BlockPlanks$EnumType.bbi).L(2.0F).K(5.0F).a(aVx).cu("spruceFenceGate"));
      a(184, "birch_fence_gate", new BlockFenceGate(BlockPlanks$EnumType.bbj).L(2.0F).K(5.0F).a(aVx).cu("birchFenceGate"));
      a(185, "jungle_fence_gate", new BlockFenceGate(BlockPlanks$EnumType.bbk).L(2.0F).K(5.0F).a(aVx).cu("jungleFenceGate"));
      a(186, "dark_oak_fence_gate", new BlockFenceGate(BlockPlanks$EnumType.bbm).L(2.0F).K(5.0F).a(aVx).cu("darkOakFenceGate"));
      a(187, "acacia_fence_gate", new BlockFenceGate(BlockPlanks$EnumType.bbl).L(2.0F).K(5.0F).a(aVx).cu("acaciaFenceGate"));
      a(188, "spruce_fence", new BlockFence(Material.bhP, BlockPlanks$EnumType.bbi.zn()).L(2.0F).K(5.0F).a(aVx).cu("spruceFence"));
      a(189, "birch_fence", new BlockFence(Material.bhP, BlockPlanks$EnumType.bbj.zn()).L(2.0F).K(5.0F).a(aVx).cu("birchFence"));
      a(190, "jungle_fence", new BlockFence(Material.bhP, BlockPlanks$EnumType.bbk.zn()).L(2.0F).K(5.0F).a(aVx).cu("jungleFence"));
      a(191, "dark_oak_fence", new BlockFence(Material.bhP, BlockPlanks$EnumType.bbm.zn()).L(2.0F).K(5.0F).a(aVx).cu("darkOakFence"));
      a(192, "acacia_fence", new BlockFence(Material.bhP, BlockPlanks$EnumType.bbl.zn()).L(2.0F).K(5.0F).a(aVx).cu("acaciaFence"));
      a(193, "spruce_door", new BlockDoor(Material.bhP).L(3.0F).a(aVx).cu("doorSpruce").yq());
      a(194, "birch_door", new BlockDoor(Material.bhP).L(3.0F).a(aVx).cu("doorBirch").yq());
      a(195, "jungle_door", new BlockDoor(Material.bhP).L(3.0F).a(aVx).cu("doorJungle").yq());
      a(196, "acacia_door", new BlockDoor(Material.bhP).L(3.0F).a(aVx).cu("doorAcacia").yq());
      a(197, "dark_oak_door", new BlockDoor(Material.bhP).L(3.0F).a(aVx).cu("doorDarkOak").yq());
      aVt.auj();

      for (Block var14 : aVt) {
         if (var14.aWb == Material.bhM) {
            var14.aVN = false;
         } else {
            boolean var15 = false;
            boolean var16 = var14 instanceof BlockStairs;
            boolean var17 = var14 instanceof BlockSlab;
            boolean var18 = var14 == var6;
            boolean var19 = var14.aVL;
            boolean var20 = var14.aVK == 0;
            if (var16 || var17 || var18 || var19 || var20) {
               var15 = true;
            }

            var14.aVN = var15;
         }
      }

      for (Block var22 : aVt) {
         UnmodifiableIterator var23 = var22.yy().AC().iterator();

         while (var23.hasNext()) {
            IBlockState var24 = (IBlockState)var23.next();
            int var25 = aVt.z(var22) << 4 | var22.c(var24);
            aVu.a(var24, var25);
         }
      }
   }

   private static void a(int var0, ResourceLocation var1, Block var2) {
      aVt.a(var0, var1, var2);
   }

   private static void a(int var0, String var1, Block var2) {
      a(var0, new ResourceLocation(var1), var2);
   }
}
