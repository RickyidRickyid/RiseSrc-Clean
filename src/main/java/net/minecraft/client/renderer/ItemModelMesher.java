package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.src.a;
import net.minecraftforge.client.model.c;
import net.optifine.ae;
import net.optifine.reflect.g;

public class ItemModelMesher {
   private final Map<Integer, ModelResourceLocation> bPy = Maps.newHashMap();
   private final Map<Integer, IBakedModel> bPz = Maps.newHashMap();
   private final Map<Item, ItemMeshDefinition> bPA = Maps.newHashMap();
   private final ModelManager bPB;

   public ItemModelMesher(ModelManager var1) {
      this.bPB = var1;
   }

   public TextureAtlasSprite g(Item var1) {
      return this.a(var1, 0);
   }

   public TextureAtlasSprite a(Item var1, int var2) {
      return this.M(new ItemStack(var1, 1, var2)).QY();
   }

   public IBakedModel M(ItemStack var1) {
      Item var2 = var1.bP();
      IBakedModel var3 = this.b(var2, this.N(var1));
      if (var3 == null) {
         ItemMeshDefinition var4 = this.bPA.get(var2);
         if (var4 != null) {
            var3 = this.bPB.a(var4.L(var1));
         }
      }

      if (g.esj.aEm() && var3 instanceof c) {
         var3 = ((c)var3).aZ(var1);
      }

      if (var3 == null) {
         var3 = this.bPB.Rm();
      }

      if (a.apF()) {
         var3 = ae.a(var1, var3, null, true);
      }

      return var3;
   }

   protected int N(ItemStack var1) {
      return var1.aeP() ? 0 : var1.yP();
   }

   protected IBakedModel b(Item var1, int var2) {
      return this.bPz.get(this.c(var1, var2));
   }

   private int c(Item var1, int var2) {
      return Item.p(var1) << 16 | var2;
   }

   public void a(Item var1, int var2, ModelResourceLocation var3) {
      this.bPy.put(this.c(var1, var2), var3);
      this.bPz.put(this.c(var1, var2), this.bPB.a(var3));
   }

   public void a(Item var1, ItemMeshDefinition var2) {
      this.bPA.put(var1, var2);
   }

   public ModelManager JH() {
      return this.bPB;
   }

   public void KW() {
      this.bPz.clear();

      for (Entry var2 : this.bPy.entrySet()) {
         this.bPz.put((Integer)var2.getKey(), this.bPB.a((ModelResourceLocation)var2.getValue()));
      }
   }
}
