package net.minecraft.util;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Map;

class au extends TypeAdapter<T> {
   au(at var1, Map var2) {
      this.dBk = var1;
      this.dBj = var2;
   }

   public void write(JsonWriter var1, T var2) {
      if (var2 == null) {
         var1.nullValue();
      } else {
         var1.value(this.dBk.v(var2));
      }
   }

   public T read(JsonReader var1) {
      if (var1.peek() == JsonToken.NULL) {
         var1.nextNull();
         return null;
      } else {
         return (T)this.dBj.get(var1.nextString());
      }
   }
}
