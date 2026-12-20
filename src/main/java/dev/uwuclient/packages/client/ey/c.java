package dev.uwuclient.packages.client.ey;

import dev.uwuclient.ey.f;
import dev.uwuclient.ey.g;

public final class c {
   private c() {
   }

   public static void open() {
      g.open(true);
   }

   public static void close() {
      g.close(false);
   }

   public static boolean active() {
      return g.active();
   }

   public static float progress() {
      return g.progress();
   }

   public static void frame(float var0, float var1) {
      g.frame(var0, var1);
   }

   public static void drag(float var0, float var1) {
      g.drag(var0, var1);
   }

   public static void zoom(double var0) {
      g.zoom(var0);
   }

   public static void aim(float var0, float var1, float var2) {
      g.aim(var0, var1, var2);
   }

   public static void back() {
      g.aim(-148.0F - g.side(), 4.0F, 0.95F);
   }

   public static void head() {
      g.aim(0.0F, 9.0F, 0.74F);
   }

   public static void ground() {
      g.aim(0.0F, 22.0F, 1.15F);
   }

   public static void wide() {
      g.aim(0.0F, 26.0F, 1.4F);
   }

   public static void portrait() {
      g.aim(0.0F, 0.0F, 1.0F);
   }

   public static void clearAround() {
      g.clearAround();
   }

   public static String clearing() {
      return f.describe() + "; " + g.describe();
   }

   public static void reset() {
      g.reset();
   }

}
