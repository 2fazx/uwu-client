package dev.uwuclient.opt;

public final class EnumValues {
   private static final ClassValue<Enum<?>[]> CACHE = new ClassValue<Enum<?>[]>() {
      protected Enum<?>[] computeValue(Class<?> var1) {
         return (Enum<?>[])var1.getEnumConstants();
      }
   };

   private EnumValues() {
   }

   public static Enum<?>[] values(Class<?> var0) {
      return CACHE.get(var0);
   }
}
