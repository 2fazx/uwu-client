package dev.uwuclient.oz;

import dev.uwuclient.qo;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1101;
import net.minecraft.class_1111;
import net.minecraft.class_1113;
import net.minecraft.class_1144;
import net.minecraft.class_1146;
import net.minecraft.class_156;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_4228;
import net.minecraft.class_4234;
import net.minecraft.class_4856;
import net.minecraft.class_5862;
import net.minecraft.class_1111.class_1112;
import net.minecraft.class_1113.class_1114;

public final class n {
   private static final float FADE = 0.15F;
   private static final String USER = "emote_user/";
   private static final String RECORDINGS = "emote_recordings/";
   private static n.k playing;

   private n() {
   }

   public static Path folder() {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("emotes");
   }

   public static Path own(String var0) {
      if (!var0.matches("[a-z0-9_]{1,48}")) {
         return null;
      } else {
         Path var1 = folder().resolve(var0 + ".ogg");
         return Files.isRegularFile(var1) ? var1 : null;
      }
   }

   public static boolean hasOwn(h var0) {
      return own(var0.id) != null;
   }

   static boolean hasRecording(h var0) {
      return class_310.method_1551().method_1478().method_14486(qo.id("sounds/emote_recordings/" + var0.id + ".ogg")).isPresent();
   }

   static void start(h var0) {
      stop();
      r var1 = e.module();
      if (var1.music.enabled() && !(var1.volume.floatValue() <= 0.001F)) {
         String var2;
         if (hasOwn(var0)) {
            var2 = "emote_user/" + var0.id;
         } else {
            if (!hasRecording(var0)) {
               return;
            }

            var2 = "emote_recordings/" + var0.id;
         }

         n.k var3 = new n.k(var2, var0.loops && var0.songSeconds <= 0.0F);
         playing = var3;
         class_310.method_1551().method_1483().method_4873(var3);
      }
   }

   static boolean isPlaying() {
      return playing != null && class_310.method_1551().method_1483().method_4877(playing);
   }

   static void stop() {
      if (playing != null) {
         playing.fading = true;
         playing = null;
      }
   }

   public static CompletableFuture<class_4234> stream(class_2960 var0, boolean var1) {
      if (var0.method_12836().equals("uwuclient") && var0.method_12832().startsWith("sounds/emote_user/") && var0.method_12832().endsWith(".ogg")) {
         String var2 = var0.method_12832();
         Path var3 = own(var2.substring("sounds/emote_user/".length(), var2.length() - 4));
         return var3 == null ? null : CompletableFuture.supplyAsync(() -> {
            try {
               BufferedInputStream var2x = new BufferedInputStream(Files.newInputStream(var3));
               return (class_4234)(var1 ? new class_4856(class_4228::new, var2x) : new class_4228(var2x));
            } catch (IOException var3x) {
               throw new CompletionException(var3x);
            }
         }, class_156.method_55473());
      } else {
         return null;
      }
   }

   private static final class k extends class_1101 {
      private float level = 1.0F;
      private boolean fading;

      k(String var1, boolean var2) {
         super(class_3414.method_47908(qo.id(var1)), class_3419.field_15248, class_1113.method_43221());
         this.field_5446 = var2;
         this.field_5451 = 0;
         this.field_18936 = true;
         this.field_5440 = class_1114.field_5478;
         this.field_5442 = e.module().volume.floatValue();
      }

      public class_1146 method_4783(class_1144 var1) {
         this.field_5444 = new class_1111(
            this.field_5448, class_5862.method_33908(1.0F), class_5862.method_33908(1.0F), 1, class_1112.field_5474, true, false, 16
         );
         return new class_1146(this.field_5448, null);
      }

      public void method_16896() {
         if (this.fading) {
            this.level -= 0.15F;
         }

         r var1 = e.module();
         if (!(this.level <= 0.0F) && var1.enabled() && var1.music.enabled()) {
            this.field_5442 = var1.volume.floatValue() * this.level;
         } else {
            this.method_24876();
         }
      }
   }
}
