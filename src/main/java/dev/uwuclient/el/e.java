package dev.uwuclient.el;

import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1111;
import net.minecraft.class_1117;
import net.minecraft.class_1144;
import net.minecraft.class_1146;
import net.minecraft.class_2960;
import net.minecraft.class_3419;
import net.minecraft.class_4234;
import net.minecraft.class_4237;
import net.minecraft.class_5862;
import net.minecraft.class_1111.class_1112;
import net.minecraft.class_1113.class_1114;

final class e implements class_1117 {
   static final class_2960 ID = class_2960.method_60655("uwuclient", "christmas_radio");
   private static final class_1111 SOUND = new class_1111(
      ID, class_5862.method_33908(1.0F), class_5862.method_33908(1.0F), 1, class_1112.field_5474, true, false, 16
   );
   private static final class_1146 EVENTS = new class_1146(ID, null);
   private final class_4234 stream;
   final int format;
   float volume;
   private boolean stopped;

   e(class_4234 var1, int var2, float var3) {
      this.stream = var1;
      this.format = var2;
      this.volume = var3;
   }

   void stop() {
      this.stopped = true;
   }

   public CompletableFuture<class_4234> getAudioStream(class_4237 var1, class_2960 var2, boolean var3) {
      return CompletableFuture.completedFuture(this.stream);
   }

   public class_2960 method_4775() {
      return ID;
   }

   public class_1146 method_4783(class_1144 var1) {
      return EVENTS;
   }

   public class_1111 method_4776() {
      return SOUND;
   }

   public class_3419 method_4774() {
      return class_3419.field_61058;
   }

   public boolean method_4786() {
      return false;
   }

   public boolean method_4787() {
      return true;
   }

   public int method_4780() {
      return 0;
   }

   public float method_4781() {
      return this.volume;
   }

   public float method_4782() {
      return 1.0F;
   }

   public double method_4784() {
      return 0.0;
   }

   public double method_4779() {
      return 0.0;
   }

   public double method_4778() {
      return 0.0;
   }

   public class_1114 method_4777() {
      return class_1114.field_5478;
   }

   public boolean method_4785() {
      return true;
   }

   public boolean method_4793() {
      return this.stopped;
   }

   public void method_16896() {
   }
}
