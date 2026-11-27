package net.minecraft.block.properties;

import java.util.Collection;

public interface IProperty<T extends Comparable<T>> {
   String getName();

   Collection<T> Ax();

   Class<T> Ay();

   String a(T var1);
}
