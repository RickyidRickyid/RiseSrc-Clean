package net.minecraft.block;

import net.minecraft.util.bg;

public enum BlockFlowerPot$EnumFlowerType implements bg {
   aYT("empty"),
   aYU("rose"),
   aYV("blue_orchid"),
   aYW("allium"),
   aYX("houstonia"),
   aYY("red_tulip"),
   aYZ("orange_tulip"),
   aZa("white_tulip"),
   aZb("pink_tulip"),
   aZc("oxeye_daisy"),
   aZd("dandelion"),
   aZe("oak_sapling"),
   aZf("spruce_sapling"),
   aZg("birch_sapling"),
   aZh("jungle_sapling"),
   aZi("acacia_sapling"),
   aZj("dark_oak_sapling"),
   aZk("mushroom_red"),
   aZl("mushroom_brown"),
   aZm("dead_bush"),
   aZn("fern"),
   aZo("cactus");

   private final String aZp;

   private BlockFlowerPot$EnumFlowerType(String var3) {
      this.aZp = var3;
   }

   @Override
   public String toString() {
      return this.aZp;
   }

   @Override
   public String getName() {
      return this.aZp;
   }
}
