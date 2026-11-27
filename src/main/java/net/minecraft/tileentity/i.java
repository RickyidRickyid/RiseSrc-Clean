package net.minecraft.tileentity;

import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public enum i {
   duF("base", "b"),
   duG("square_bottom_left", "bl", "   ", "   ", "#  "),
   duH("square_bottom_right", "br", "   ", "   ", "  #"),
   duI("square_top_left", "tl", "#  ", "   ", "   "),
   duJ("square_top_right", "tr", "  #", "   ", "   "),
   duK("stripe_bottom", "bs", "   ", "   ", "###"),
   duL("stripe_top", "ts", "###", "   ", "   "),
   duM("stripe_left", "ls", "#  ", "#  ", "#  "),
   duN("stripe_right", "rs", "  #", "  #", "  #"),
   duO("stripe_center", "cs", " # ", " # ", " # "),
   duP("stripe_middle", "ms", "   ", "###", "   "),
   duQ("stripe_downright", "drs", "#  ", " # ", "  #"),
   duR("stripe_downleft", "dls", "  #", " # ", "#  "),
   duS("small_stripes", "ss", "# #", "# #", "   "),
   duT("cross", "cr", "# #", " # ", "# #"),
   duU("straight_cross", "sc", " # ", "###", " # "),
   duV("triangle_bottom", "bt", "   ", " # ", "# #"),
   duW("triangle_top", "tt", "# #", " # ", "   "),
   duX("triangles_bottom", "bts", "   ", "# #", " # "),
   duY("triangles_top", "tts", " # ", "# #", "   "),
   duZ("diagonal_left", "ld", "## ", "#  ", "   "),
   dva("diagonal_up_right", "rd", "   ", "  #", " ##"),
   dvb("diagonal_up_left", "lud", "   ", "#  ", "## "),
   dvc("diagonal_right", "rud", " ##", "  #", "   "),
   dvd("circle", "mc", "   ", " # ", "   "),
   dve("rhombus", "mr", " # ", "# #", " # "),
   dvf("half_vertical", "vh", "## ", "## ", "## "),
   dvg("half_horizontal", "hh", "###", "###", "   "),
   dvh("half_vertical_right", "vhr", " ##", " ##", " ##"),
   dvi("half_horizontal_bottom", "hhb", "   ", "###", "###"),
   dvj("border", "bo", "###", "# #", "###"),
   dvk("curly_border", "cbo", new ItemStack(Blocks.cQF)),
   dvl("creeper", "cre", new ItemStack(Items.cVr, 1, 4)),
   dvm("gradient", "gra", "# #", " # ", " # "),
   dvn("gradient_up", "gru", " # ", " # ", "# #"),
   dvo("bricks", "bri", new ItemStack(Blocks.cPn)),
   dvp("skull", "sku", new ItemStack(Items.cVr, 1, 1)),
   dvq("flower", "flo", new ItemStack(Blocks.cPg, 1, BlockFlower$EnumFlowerType.aYH.yV())),
   dvr("mojang", "moj", new ItemStack(Items.cTI, 1, 1));

   private final String dvs;
   private final String dvt;
   private final String[] dvu = new String[3];
   private ItemStack dvv;

   private i(String var3, String var4) {
      this.dvs = var3;
      this.dvt = var4;
   }

   private i(String var3, String var4, ItemStack var5) {
      this(var3, var4);
      this.dvv = var5;
   }

   private i(String var3, String var4, String var5, String var6, String var7) {
      this(var3, var4);
      this.dvu[0] = var5;
      this.dvu[1] = var6;
      this.dvu[2] = var7;
   }

   public String aqO() {
      return this.dvs;
   }

   public String aqP() {
      return this.dvt;
   }

   public String[] aqQ() {
      return this.dvu;
   }

   public boolean aqR() {
      return this.dvv != null || this.dvu[0] != null;
   }

   public boolean aqS() {
      return this.dvv != null;
   }

   public ItemStack aqT() {
      return this.dvv;
   }

   public static i fZ(String var0) {
      for (i var4 : values()) {
         if (var4.dvt.equals(var0)) {
            return var4;
         }
      }

      return null;
   }
}
