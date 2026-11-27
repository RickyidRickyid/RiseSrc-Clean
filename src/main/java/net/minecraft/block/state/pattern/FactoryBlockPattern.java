package net.minecraft.block.state.pattern;

import com.google.common.base.Joiner;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.state.BlockWorldState;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

public class FactoryBlockPattern {
   private static final Joiner bjw = Joiner.on(",");
   private final List<String[]> bjx = Lists.newArrayList();
   private final Map<Character, Predicate<BlockWorldState>> bjy = Maps.newHashMap();
   private int bjz;
   private int bjA;

   private FactoryBlockPattern() {
      this.bjy.put(' ', Predicates.alwaysTrue());
   }

   public FactoryBlockPattern g(String... var1) {
      if (!ArrayUtils.isEmpty(var1) && !StringUtils.isEmpty(var1[0])) {
         if (this.bjx.isEmpty()) {
            this.bjz = var1.length;
            this.bjA = var1[0].length();
         }

         if (var1.length != this.bjz) {
            throw new IllegalArgumentException("Expected aisle with height of " + this.bjz + ", but was given one with a height of " + var1.length + ")");
         } else {
            for (String var5 : var1) {
               if (var5.length() != this.bjA) {
                  throw new IllegalArgumentException(
                     "Not all rows in the given aisle are the correct width (expected " + this.bjA + ", found one with " + var5.length() + ")"
                  );
               }

               for (char var9 : var5.toCharArray()) {
                  if (!this.bjy.containsKey(var9)) {
                     this.bjy.put(var9, null);
                  }
               }
            }

            this.bjx.add(var1);
            return this;
         }
      } else {
         throw new IllegalArgumentException("Empty pattern for aisle");
      }
   }

   public static FactoryBlockPattern AV() {
      return new FactoryBlockPattern();
   }

   public FactoryBlockPattern a(char var1, Predicate<BlockWorldState> var2) {
      this.bjy.put(var1, var2);
      return this;
   }

   public BlockPattern AW() {
      return new BlockPattern(this.AX());
   }

   private Predicate<BlockWorldState>[][][] AX() {
      this.AY();
      Predicate[][][] var1 = (Predicate[][][])Array.newInstance(Predicate.class, this.bjx.size(), this.bjz, this.bjA);

      for (int var2 = 0; var2 < this.bjx.size(); var2++) {
         for (int var3 = 0; var3 < this.bjz; var3++) {
            for (int var4 = 0; var4 < this.bjA; var4++) {
               var1[var2][var3][var4] = this.bjy.get(this.bjx.get(var2)[var3].charAt(var4));
            }
         }
      }

      return var1;
   }

   private void AY() {
      ArrayList var1 = Lists.newArrayList();

      for (Entry var3 : this.bjy.entrySet()) {
         if (var3.getValue() == null) {
            var1.add((Character)var3.getKey());
         }
      }

      if (!var1.isEmpty()) {
         throw new IllegalStateException("Predicates for character(s) " + bjw.join(var1) + " are missing");
      }
   }
}
