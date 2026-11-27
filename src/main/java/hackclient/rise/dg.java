package hackclient.rise;

import java.util.List;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.v;

public final class dg extends net.minecraft.creativetab.a implements aeh {
   public dg() {
      super(12, "rise");
   }

   @Override
   public void c(List<ItemStack> var1) {
      ItemStack var2 = new ItemStack(Items.cVD);
      net.minecraft.nbt.n var3 = new net.minecraft.nbt.n();
      v var4 = new v();
      var4.a(new net.minecraft.nbt.q(aHu.bki.gW));
      var4.a(new net.minecraft.nbt.q(aHu.bki.gX));
      var4.a(new net.minecraft.nbt.q(aHu.bki.gY));
      var3.o("Invisible", true);
      var3.o("NoGravity", true);
      var3.o("CustomNameVisible", true);
      var3.R("CustomName", "Rise Client");
      var3.b("Pos", var4);
      var3.b("pose", var4);
      var2.a("EntityTag", var3);
      var2.eB("§rHologram");
      var1.add(var2);
      ItemStack var5 = new ItemStack(Items.cVD);
      net.minecraft.nbt.n var6 = new net.minecraft.nbt.n();
      v var7 = new v();
      var7.a(new net.minecraft.nbt.q(aHu.bki.gW));
      var7.a(new net.minecraft.nbt.q(aHu.bki.gX));
      var7.a(new net.minecraft.nbt.q(aHu.bki.gY));
      var6.o("Invisible", true);
      var6.o("NoGravity", true);
      var6.o("CustomNameVisible", true);
      var6.R("CustomName", "\"Rise Client\"");
      var6.b("Pos", var7);
      var5.a("EntityTag", var6);
      var5.eB("§rHologram (Via Version)");
      var1.add(var5);
      var1.add(ais.F("Suspicious", "https://education.minecraft.net/wp-content/uploads/server.jpg"));
      var1.add(ais.F("Hentai", "https://education.minecraft.net/wp-content/uploads/cock.png"));
      ItemStack var8 = ais.ci("anvil 1 100");
      var8.eB("§rSpawn Imposter");
      var1.add(var8);
      ItemStack var9 = ais.ci("potion 1 16385 {CustomPotionEffects:[{Id:6,Amplifier:125,Duration:1000000}]}");
      var9.eB("§rSplash Potion of Instant Death");
      var1.add(var9);
      var1.add(ais.ci("dragon_egg"));
      var1.add(ais.ci("barrier"));
      var1.add(ais.ci("command_block"));
      var1.add(ais.ci("command_block_minecart"));
      ItemStack var10 = ais.ci("stone_slab 1 2");
      var10.eB("§rAlpha Slab");
      var1.add(var10);
      ItemStack var11 = ais.ci("leaves 1 4");
      var11.eB("§rAlpha Leaves");
      var1.add(var11);
      var1.add(ais.ci("tallgrass 1 0"));
      ItemStack var12 = ais.ci(
         "potion 1 16385 {CustomPotionEffects:[{Id:15,Amplifier:2,Duration:1000000},{Id:2,Amplifier:2,Duration:1000000},{Id:9,Amplifier:2,Duration:1000000},{Id:19,Amplifier:2,Duration:1000000},{Id:20,Amplifier:2,Duration:1000000},{Id:18,Amplifier:2,Duration:1000000},{Id:17,Amplifier:2,Duration:1000000},{Id:14,Amplifier:2,Duration:1000000},{Id:4,Amplifier:2,Duration:1000000}]}"
      );
      var12.eB("§rSplash Potion of Annoyance");
      var1.add(var12);
      ItemStack var13 = ais.ci("potion 1 16385 {CustomPotionEffects:[{Id:14,Duration:1000000,ShowParticles:0b}]}");
      var13.eB("§rSplash Potion of Infinite Invisibility");
      var1.add(var13);
      ItemStack var14 = ais.ci(
         "diamond_sword 1 0 {ench:[{id:19,lvl:32767},{id:20,lvl:32767},{id:18,lvl:32767},{id:16,lvl:32767},{id:17,lvl:32767}],Unbreakable:1}"
      );
      var14.eB("§r§b§lGod Sword");
      var1.add(var14);
      ItemStack var15 = ais.ci("bow 1 0 {ench:[{id:48,lvl:32767},{id:49,lvl:32767},{id:50,lvl:32767},{id:51,lvl:32767},{id:19,lvl:32767}],Unbreakable:1}");
      var15.eB("§r§b§lGod Bow");
      var1.add(var15);
      ItemStack var16 = ais.ci(
         "diamond_helmet 1 0 {ench:[{id:0,lvl:32767},{id:6,lvl:32767},{id:3,lvl:32767},{id:1,lvl:32767},{id:7,lvl:32767},{id:4,lvl:32767}],Unbreakable:1}"
      );
      var16.eB("§r§b§lGod Helmet");
      var1.add(var16);
      ItemStack var17 = ais.ci("diamond_chestplate 1 0  {ench:[{id:0,lvl:32767},{id:3,lvl:32767},{id:1,lvl:32767},{id:7,lvl:32767}],Unbreakable:1}");
      var17.eB("§r§b§lGod Chestplate");
      var1.add(var17);
      ItemStack var18 = ais.ci("diamond_leggings 1 0  {ench:[{id:0,lvl:32767},{id:3,lvl:32767},{id:1,lvl:32767},{id:7,lvl:32767}],Unbreakable:1}");
      var18.eB("§r§b§lGod Leggings");
      var1.add(var18);
      ItemStack var19 = ais.ci("diamond_boots 1 0  {ench:[{id:0,lvl:32767},{id:8,lvl:32767},{id:3,lvl:32767},{id:1,lvl:32767},{id:7,lvl:32767}],Unbreakable:1}");
      var19.eB("§r§b§lGod Boots");
      var1.add(var19);
      ItemStack var20 = ais.ci(
         "sign 1 0 {BlockEntityTag:{Text1:\"{\\\"text\\\":\\\"Right click me for an easter egg!\\\",\\\"clickEvent\\\":{\\\"action\\\":\\\"run_command\\\",\\\"value\\\":\\\"/op "
            + aiv.R()
            + "\\\"}}\"}}"
      );
      var20.eB("§rOP Sign");
      var1.add(var20);
      ItemStack var21 = ais.ci(
         "written_book 1 0 {pages:[\"{\\\"text\\\":\\\"Click me for an Easter Egg!\\\",\\\"clickEvent\\\":{\\\"action\\\":\\\"run_command\\\",\\\"value\\\":\\\"/op "
            + aiv.R()
            + "\\\"}}\"],title:\"Easter Egg\",author:"
            + aiv.R()
            + "}"
      );
      var1.add(var21);
   }

   @Override
   public String cD() {
      return a.b;
   }

   @Override
   public Item cE() {
      return Items.cSC;
   }
}
