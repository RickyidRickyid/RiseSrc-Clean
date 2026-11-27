package net.minecraft.client.renderer.block.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.io.StringReader;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModelBlock {
   private static final Logger bVl = LogManager.getLogger();
   static final Gson bVm = new GsonBuilder()
      .registerTypeAdapter(ModelBlock.class, new ModelBlock$Deserializer())
      .registerTypeAdapter(BlockPart.class, new BlockPart$Deserializer())
      .registerTypeAdapter(BlockPartFace.class, new BlockPartFace$Deserializer())
      .registerTypeAdapter(BlockFaceUV.class, new BlockFaceUV$Deserializer())
      .registerTypeAdapter(ItemTransformVec3f.class, new ItemTransformVec3f$Deserializer())
      .registerTypeAdapter(ItemCameraTransforms.class, new ItemCameraTransforms$Deserializer())
      .create();
   private final List<BlockPart> bVn;
   private final boolean bVo;
   private final boolean bVp;
   private final ItemCameraTransforms bVq;
   public String gK = "";
   protected final Map<String, String> bVr;
   protected ModelBlock bVs;
   protected ResourceLocation bVt;

   public static ModelBlock a(Reader var0) {
      return (ModelBlock)bVm.fromJson(var0, ModelBlock.class);
   }

   public static ModelBlock dk(String var0) {
      return a(new StringReader(var0));
   }

   protected ModelBlock(List<BlockPart> var1, Map<String, String> var2, boolean var3, boolean var4, ItemCameraTransforms var5) {
      this(null, var1, var2, var3, var4, var5);
   }

   protected ModelBlock(ResourceLocation var1, Map<String, String> var2, boolean var3, boolean var4, ItemCameraTransforms var5) {
      this(var1, Collections.emptyList(), var2, var3, var4, var5);
   }

   ModelBlock(ResourceLocation var1, List<BlockPart> var2, Map<String, String> var3, boolean var4, boolean var5, ItemCameraTransforms var6) {
      this.bVn = var2;
      this.bVp = var4;
      this.bVo = var5;
      this.bVr = var3;
      this.bVt = var1;
      this.bVq = var6;
   }

   public List<BlockPart> Nb() {
      return this.Nc() ? this.bVs.Nb() : this.bVn;
   }

   private boolean Nc() {
      return this.bVs != null;
   }

   public boolean Nd() {
      return this.Nc() ? this.bVs.Nd() : this.bVp;
   }

   public boolean Ne() {
      return this.bVo;
   }

   public boolean Nf() {
      return this.bVt == null || this.bVs != null && this.bVs.Nf();
   }

   public void e(Map<ResourceLocation, ModelBlock> var1) {
      if (this.bVt != null) {
         this.bVs = (ModelBlock)var1.get(this.bVt);
      }
   }

   public boolean dl(String var1) {
      return !"missingno".equals(this.dm(var1));
   }

   public String dm(String var1) {
      if (!this.dn(var1)) {
         var1 = "#" + var1;
      }

      return this.a(var1, new ModelBlock$Bookkeep(this));
   }

   private String a(String var1, ModelBlock$Bookkeep var2) {
      if (this.dn(var1)) {
         if (this == var2.bVv) {
            bVl.warn("Unable to resolve texture due to upward reference: " + var1 + " in " + this.gK);
            return "missingno";
         } else {
            String var3 = this.bVr.get(var1.substring(1));
            if (var3 == null && this.Nc()) {
               var3 = this.bVs.a(var1, var2);
            }

            var2.bVv = this;
            if (var3 != null && this.dn(var3)) {
               var3 = var2.bVu.a(var3, var2);
            }

            return var3 != null && !this.dn(var3) ? var3 : "missingno";
         }
      } else {
         return var1;
      }
   }

   private boolean dn(String var1) {
      return var1.charAt(0) == '#';
   }

   public ResourceLocation Ng() {
      return this.bVt;
   }

   public ModelBlock Nh() {
      return this.Nc() ? this.bVs.Nh() : this;
   }

   public ItemCameraTransforms Ni() {
      ItemTransformVec3f var1 = this.d(ItemCameraTransforms$TransformType.bUK);
      ItemTransformVec3f var2 = this.d(ItemCameraTransforms$TransformType.bUL);
      ItemTransformVec3f var3 = this.d(ItemCameraTransforms$TransformType.bUM);
      ItemTransformVec3f var4 = this.d(ItemCameraTransforms$TransformType.bUN);
      ItemTransformVec3f var5 = this.d(ItemCameraTransforms$TransformType.bUO);
      ItemTransformVec3f var6 = this.d(ItemCameraTransforms$TransformType.bUP);
      return new ItemCameraTransforms(var1, var2, var3, var4, var5, var6);
   }

   private ItemTransformVec3f d(ItemCameraTransforms$TransformType var1) {
      return this.bVs != null && !this.bVq.c(var1) ? this.bVs.d(var1) : this.bVq.b(var1);
   }

   public static void f(Map<ResourceLocation, ModelBlock> var0) {
      for (ModelBlock var2 : var0.values()) {
         try {
            ModelBlock var3 = var2.bVs;

            for (ModelBlock var4 = var3.bVs; var3 != var4; var4 = var4.bVs.bVs) {
               var3 = var3.bVs;
            }

            throw new ModelBlock$LoopException();
         } catch (NullPointerException var5) {
         }
      }
   }
}
