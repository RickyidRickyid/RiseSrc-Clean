package hackclient.rise;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Function;
import lombok.Generated;

public final class do<Event> implements aeh, dn<Event> {
   private final Map<Type, List<dp<Event>>> iV;
   private final Map<Type, List<dk<Event>>> iW;
   private final ConcurrentLinkedQueue<Function<Event, Boolean>> iX = new ConcurrentLinkedQueue<>();
   private static final Lookup iY = MethodHandles.lookup();

   public do() {
      this.iV = new HashMap<>();
      this.iW = new HashMap<>();
   }

   @Override
   public void b(Object var1) {
      try {
         for (Field var5 : var1.getClass().getDeclaredFields()) {
            EventLink var6 = var5.getAnnotation(EventLink.class);
            if (var6 != null) {
               Type var7 = ((ParameterizedType)var5.getGenericType()).getActualTypeArguments()[0];
               if (!var5.isAccessible()) {
                  var5.setAccessible(true);
               }

               try {
                  dk var8 = (dk)iY.unreflectGetter(var5).invokeWithArguments(var1);
                  byte var9 = var6.cH();
                  dp var11 = new dp(var1, var8, var9);
                  if (this.iV.containsKey(var7)) {
                     List var10 = this.iV.get(var7);
                     var10.add(var11);
                     var10.sort((var0, var1x) -> var1x.jb - var0.jb);
                  } else {
                     ArrayList var14 = new ArrayList(1);
                     var14.add(var11);
                     this.iV.put(var7, var14);
                  }
               } catch (Throwable var12) {
                  return;
               }
            }
         }

         this.cI();
      } catch (Exception var13) {
         var13.printStackTrace();
      }
   }

   private void cI() {
      Map var1 = this.iV;
      Map var2 = this.iW;

      for (Type var4 : var1.keySet()) {
         List var5 = (List)var1.get(var4);
         int var6 = var5.size();
         ArrayList var7 = new ArrayList(var6);

         for (int var8 = 0; var8 < var6; var8++) {
            var7.add(((dp)var5.get(var8)).ja);
         }

         var2.put(var4, var7);
      }
   }

   @Override
   public void c(Object var1) {
      for (List var3 : this.iV.values()) {
         var3.removeIf(var1x -> var1x.iZ == var1);
      }

      this.cI();
   }

   @Override
   public void d(Event var1) {
      try {
         if ((aHu.bkd == null || aHu.BG() == null || !aHu.BG().bIo && !(var1 instanceof Event_fj))
            && !(var1 instanceof es)
            && !(var1 instanceof Event_fv)
            && !(var1 instanceof Event_fc)
            && !(var1 instanceof ex)
            && !(var1 instanceof fh)
            && !(var1 instanceof ChatInputEvent)) {
            return;
         }

         List var2 = this.iW.getOrDefault(var1.getClass(), Collections.emptyList());
         int var3 = 0;
         int var4 = var2.size();

         while (var3 < var4) {
            ((dk)var2.get(var3++)).call(var1);
         }

         if (!this.iX.isEmpty()) {
            this.iX.removeIf(var1x -> var1x.apply((Event)var1));
         }
      } catch (Exception var5) {
      }
   }

   public void a(Function<Event, Boolean> var1) {
      this.iX.add(var1);
   }

   public void a(Event var1, Object... var2) {
      try {
         System.out.println(var2.getClass().getDeclaredFields().length);

         for (Field var6 : var2.getClass().getDeclaredFields()) {
            EventLink var7 = var6.getAnnotation(EventLink.class);
            if (var7 != null) {
               Type var8 = ((ParameterizedType)var6.getGenericType()).getActualTypeArguments()[0];
               if (!var6.isAccessible()) {
                  var6.setAccessible(true);
               }

               dk var10000 = (dk)iY.unreflectGetter(var6).invokeWithArguments(var2);
               System.out.println("Name: " + var8.getTypeName());
               System.out.println("Event: " + var1.getClass().getSimpleName());
            }
         }
      } catch (Throwable var9) {
         var9.printStackTrace();
      }
   }

   @Generated
   public Map<Type, List<dp<Event>>> cJ() {
      return this.iV;
   }

   @Generated
   public Map<Type, List<dk<Event>>> cK() {
      return this.iW;
   }
}
