package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockColored;
import net.minecraft.block.BlockCommandBlock;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockDropper;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFire;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockPrismarine;
import net.minecraft.block.BlockRedSandstone;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockReed;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSandStone;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockStoneSlabNew;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockWall;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.BlockStateMapper;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.block.statemap.StateMap$Builder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.init.Blocks;

public class BlockModelShapes {
   private final Map<IBlockState, IBakedModel> bLR = Maps.newIdentityHashMap();
   private final BlockStateMapper bLS = new BlockStateMapper();
   private final ModelManager bLT;

   public BlockModelShapes(ModelManager var1) {
      this.bLT = var1;
      this.JJ();
   }

   public BlockStateMapper JG() {
      return this.bLS;
   }

   public TextureAtlasSprite A(IBlockState var1) {
      Block var2 = var1.dg();
      IBakedModel var3 = this.B(var1);
      if (var3 == null || var3 == this.bLT.Rm()) {
         if (var2 == Blocks.cPP || var2 == Blocks.cPF || var2 == Blocks.cPw || var2 == Blocks.cRy || var2 == Blocks.cSc || var2 == Blocks.cSd) {
            return this.bLT.Rn().dt("minecraft:blocks/planks_oak");
         }

         if (var2 == Blocks.cRi) {
            return this.bLT.Rn().dt("minecraft:blocks/obsidian");
         }

         if (var2 == Blocks.cOC || var2 == Blocks.cOD) {
            return this.bLT.Rn().dt("minecraft:blocks/lava_still");
         }

         if (var2 == Blocks.cOA || var2 == Blocks.cOB) {
            return this.bLT.Rn().dt("minecraft:blocks/water_still");
         }

         if (var2 == Blocks.cRw) {
            return this.bLT.Rn().dt("minecraft:blocks/soul_sand");
         }

         if (var2 == Blocks.cRN) {
            return this.bLT.Rn().dt("minecraft:items/barrier");
         }
      }

      if (var3 == null) {
         var3 = this.bLT.Rm();
      }

      return var3.QY();
   }

   public IBakedModel B(IBlockState var1) {
      IBakedModel var2 = this.bLR.get(var1);
      if (var2 == null) {
         var2 = this.bLT.Rm();
      }

      return var2;
   }

   public ModelManager JH() {
      return this.bLT;
   }

   public void JI() {
      this.bLR.clear();

      for (Entry var2 : this.bLS.Nn().entrySet()) {
         this.bLR.put((IBlockState)var2.getKey(), this.bLT.a((ModelResourceLocation)var2.getValue()));
      }
   }

   public void a(Block var1, IStateMapper var2) {
      this.bLS.b(var1, var2);
   }

   public void a(Block... var1) {
      this.bLS.a(var1);
   }

   private void JJ() {
      this.a(
         Blocks.cOs,
         Blocks.cOA,
         Blocks.cOB,
         Blocks.cOC,
         Blocks.cOD,
         Blocks.cPe,
         Blocks.cPw,
         Blocks.cRi,
         Blocks.cRy,
         Blocks.cPF,
         Blocks.cRw,
         Blocks.cQX,
         Blocks.cRN,
         Blocks.cPP,
         Blocks.cSd,
         Blocks.cSc
      );
      this.a(Blocks.cOt, new StateMap$Builder().d(BlockStone.beU).No());
      this.a(Blocks.cSa, new StateMap$Builder().d(BlockPrismarine.bbJ).No());
      this.a(Blocks.cOL, new StateMap$Builder().d(BlockOldLeaf.baJ).dq("_leaves").a(BlockLeaves.aZX, BlockLeaves.aZW).No());
      this.a(Blocks.cOM, new StateMap$Builder().d(BlockNewLeaf.baE).dq("_leaves").a(BlockLeaves.aZX, BlockLeaves.aZW).No());
      this.a(Blocks.cQc, new StateMap$Builder().a(BlockCactus.aWM).No());
      this.a(Blocks.cQe, new StateMap$Builder().a(BlockReed.bdx).No());
      this.a(Blocks.cQf, new StateMap$Builder().a(BlockJukebox.aZR).No());
      this.a(Blocks.cRp, new StateMap$Builder().a(BlockCommandBlock.aWV).No());
      this.a(Blocks.cRr, new StateMap$Builder().d(BlockWall.bgM).dq("_wall").No());
      this.a(Blocks.cRX, new StateMap$Builder().d(BlockDoublePlant.aXz).a(BlockDoublePlant.aXB).No());
      this.a(Blocks.cQG, new StateMap$Builder().a(BlockFenceGate.aYh).No());
      this.a(Blocks.cQH, new StateMap$Builder().a(BlockFenceGate.aYh).No());
      this.a(Blocks.cQI, new StateMap$Builder().a(BlockFenceGate.aYh).No());
      this.a(Blocks.cQJ, new StateMap$Builder().a(BlockFenceGate.aYh).No());
      this.a(Blocks.cQK, new StateMap$Builder().a(BlockFenceGate.aYh).No());
      this.a(Blocks.cQL, new StateMap$Builder().a(BlockFenceGate.aYh).No());
      this.a(Blocks.cRk, new StateMap$Builder().a(BlockTripWire.bgq, BlockTripWire.bgn).No());
      this.a(Blocks.cRd, new StateMap$Builder().d(BlockPlanks.bbg).dq("_double_slab").No());
      this.a(Blocks.cRe, new StateMap$Builder().d(BlockPlanks.bbg).dq("_slab").No());
      this.a(Blocks.cPo, new StateMap$Builder().a(BlockTNT.bfU).No());
      this.a(Blocks.cPt, new StateMap$Builder().a(BlockFire.aYj).No());
      this.a(Blocks.cPx, new StateMap$Builder().a(BlockRedstoneWire.bdp).No());
      this.a(Blocks.cPG, new StateMap$Builder().a(BlockDoor.aXr).No());
      this.a(Blocks.cPH, new StateMap$Builder().a(BlockDoor.aXr).No());
      this.a(Blocks.cPI, new StateMap$Builder().a(BlockDoor.aXr).No());
      this.a(Blocks.cPJ, new StateMap$Builder().a(BlockDoor.aXr).No());
      this.a(Blocks.cPK, new StateMap$Builder().a(BlockDoor.aXr).No());
      this.a(Blocks.cPL, new StateMap$Builder().a(BlockDoor.aXr).No());
      this.a(Blocks.cPS, new StateMap$Builder().a(BlockDoor.aXr).No());
      this.a(Blocks.cPd, new StateMap$Builder().d(BlockColored.aWU).dq("_wool").No());
      this.a(Blocks.cRQ, new StateMap$Builder().d(BlockColored.aWU).dq("_carpet").No());
      this.a(Blocks.cRM, new StateMap$Builder().d(BlockColored.aWU).dq("_stained_hardened_clay").No());
      this.a(Blocks.cRZ, new StateMap$Builder().d(BlockColored.aWU).dq("_stained_glass_pane").No());
      this.a(Blocks.cRY, new StateMap$Builder().d(BlockColored.aWU).dq("_stained_glass").No());
      this.a(Blocks.cOS, new StateMap$Builder().d(BlockSandStone.bdI).No());
      this.a(Blocks.cSe, new StateMap$Builder().d(BlockRedSandstone.bcO).No());
      this.a(Blocks.cOZ, new StateMap$Builder().d(BlockTallGrass.bfV).No());
      this.a(Blocks.cOU, new StateMap$Builder().a(BlockBed.aWB).No());
      this.a(Blocks.cPf, new StateMap$Builder().d(Blocks.cPf.zc()).No());
      this.a(Blocks.cPg, new StateMap$Builder().d(Blocks.cPg.zc()).No());
      this.a(Blocks.cPm, new StateMap$Builder().d(BlockStoneSlab.bfx).dq("_slab").No());
      this.a(Blocks.cSh, new StateMap$Builder().d(BlockStoneSlabNew.bfN).dq("_slab").No());
      this.a(Blocks.cQw, new StateMap$Builder().d(BlockSilverfish.bdU).dq("_monster_egg").No());
      this.a(Blocks.cQx, new StateMap$Builder().d(BlockStoneBrick.bfi).No());
      this.a(Blocks.cOR, new StateMap$Builder().a(BlockDispenser.aXm).No());
      this.a(Blocks.cRL, new StateMap$Builder().a(BlockDropper.aXm).No());
      this.a(Blocks.cOJ, new StateMap$Builder().d(BlockOldLog.baK).dq("_log").No());
      this.a(Blocks.cOK, new StateMap$Builder().d(BlockNewLog.baF).dq("_log").No());
      this.a(Blocks.cOx, new StateMap$Builder().d(BlockPlanks.bbg).dq("_planks").No());
      this.a(Blocks.cOy, new StateMap$Builder().d(BlockSapling.bdR).dq("_sapling").No());
      this.a(Blocks.cOE, new StateMap$Builder().d(BlockSand.bdz).No());
      this.a(Blocks.cRH, new StateMap$Builder().a(BlockHopper.aZx).No());
      this.a(Blocks.cRs, new StateMap$Builder().a(BlockFlowerPot.aYP).No());
      this.a(Blocks.cRI, new BlockModelShapes$1(this));
      this.a(Blocks.cPa, new BlockModelShapes$2(this));
      this.a(Blocks.cQD, new BlockModelShapes$3(this));
      this.a(Blocks.cQE, new BlockModelShapes$4(this));
      this.a(Blocks.cOv, new BlockModelShapes$5(this));
      this.a(Blocks.cPl, new BlockModelShapes$6(this));
      this.a(Blocks.cSg, new BlockModelShapes$7(this));
   }
}
