package net.minecraft.server.management;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

class PlayerProfileCache$1 implements ParameterizedType {
   @Override
   public Type[] getActualTypeArguments() {
      return new Type[]{PlayerProfileCache$ProfileEntry.class};
   }

   @Override
   public Type getRawType() {
      return List.class;
   }

   @Override
   public Type getOwnerType() {
      return null;
   }
}
