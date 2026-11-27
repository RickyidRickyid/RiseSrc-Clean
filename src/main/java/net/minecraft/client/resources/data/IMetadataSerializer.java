package net.minecraft.client.resources.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.minecraft.util.at;
import net.minecraft.util.ba;
import net.minecraft.util.bb;
import net.minecraft.util.bf;
import net.minecraft.util.ck;
import net.minecraft.util.v;
import net.minecraft.util.x;

public class IMetadataSerializer {
   private final bf<String, IMetadataSerializer$Registration<? extends IMetadataSection>> cic = new ck<>();
   private final GsonBuilder cid = new GsonBuilder();
   private Gson gson;

   public IMetadataSerializer() {
      this.cid.registerTypeHierarchyAdapter(ba.class, new bb());
      this.cid.registerTypeHierarchyAdapter(v.class, new x());
      this.cid.registerTypeAdapterFactory(new at());
   }

   public <T extends IMetadataSection> void a(IMetadataSectionSerializer<T> var1, Class<T> var2) {
      this.cic.b(var1.QO(), new IMetadataSerializer$Registration<>(this, var1, var2));
      this.cid.registerTypeAdapter(var2, var1);
      this.gson = null;
   }

   public <T extends IMetadataSection> T a(String var1, JsonObject var2) {
      if (var1 == null) {
         throw new IllegalArgumentException("Metadata section name cannot be null");
      } else if (!var2.has(var1)) {
         return null;
      } else if (!var2.get(var1).isJsonObject()) {
         throw new IllegalArgumentException("Invalid metadata for '" + var1 + "' - expected object, found " + var2.get(var1));
      } else {
         IMetadataSerializer$Registration var3 = this.cic.w(var1);
         if (var3 == null) {
            throw new IllegalArgumentException("Don't know how to handle metadata section '" + var1 + "'");
         } else {
            return (T)this.QP().fromJson(var2.getAsJsonObject(var1), var3.cif);
         }
      }
   }

   private Gson QP() {
      if (this.gson == null) {
         this.gson = this.cid.create();
      }

      return this.gson;
   }
}
