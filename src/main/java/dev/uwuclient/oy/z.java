package dev.uwuclient.oy;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10185;

public final class z {
   private static final List<Object> HOLDERS = new ArrayList<>(2);

   private z() {
   }

   public static void hold(Object var0) {
      if (!HOLDERS.contains(var0)) {
         HOLDERS.add(var0);
      }
   }

   public static void release(Object var0) {
      HOLDERS.remove(var0);
   }

   public static boolean held() {
      return !HOLDERS.isEmpty();
   }

   static void releaseAll() {
      HOLDERS.clear();
   }

   public static class_10185 filter() {
      return HOLDERS.isEmpty() ? null : class_10185.field_54098;
   }
}
