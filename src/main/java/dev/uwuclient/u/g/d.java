package dev.uwuclient.u.g;

import java.util.List;

public final class d {
   public static final int X = 0;
   public static final int Y = 1;
   public static final int Z = 2;
   public static final int TW = 3;
   public static final int FX = 4;
   public static final int CK = 5;
   public static final int SX = 6;
   public static final int SY = 7;
   public static final int SZ = 8;
   public static final int KX = 9;
   public static final int KY = 10;
   public static final int KZ = 11;
   public static final int SP = 12;
   public static final int TB = 13;
   public static final int RL = 14;
   public static final int J0 = 15;
   public static final int J1 = 16;
   public static final int HP = 17;
   public static final int COUNT = 18;
   public static final List<String> NAMES = List.of("x", "y", "z", "tw", "fx", "ck", "sx", "sy", "sz", "kx", "ky", "kz", "sp", "tb", "rl", "j0", "j1", "hp");

   private d() {
   }

   public static int of(String var0) {
      return NAMES.indexOf(var0);
   }

   static boolean body(int var0) {
      return var0 <= 8;
   }

   static boolean turn(int var0) {
      return var0 == 12 || var0 == 13 || var0 == 14;
   }

   static boolean stepped(int var0) {
      return var0 == 17;
   }

   static float nearest(float var0) {
      float var1 = var0 % 360.0F;
      return var1 > 180.0F ? var1 - 360.0F : (var1 < -180.0F ? var1 + 360.0F : var1);
   }
}
