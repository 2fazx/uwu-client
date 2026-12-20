package dev.uwuclient.ey;

import dev.uwuclient.e4.w;
import dev.uwuclient.e6.q;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.ei.k;
import dev.uwuclient.en.e;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.m.x;
import dev.uwuclient.n.t;
import dev.uwuclient.o0.r;
import dev.uwuclient.oi.u;
import dev.uwuclient.ou.h;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_1109;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_746;

final class b {
   private static final class_5819 RANDOM = class_5819.method_43047();
   private final Supplier<List<b.s>> timeline;
   private final Supplier<Float> length;
   final List<b.f> moments;
   private final Consumer<class_746> close;
   private final Supplier<String> note;

   private b(Supplier<List<b.s>> var1, Supplier<Float> var2, List<b.f> var3, Consumer<class_746> var4, Supplier<String> var5) {
      this.timeline = var1;
      this.length = var2;
      this.moments = var3;
      this.close = var4;
      this.note = var5;
   }

   List<b.s> timeline() {
      return this.timeline.get();
   }

   float length() {
      return this.length.get();
   }

   String note() {
      return this.note.get();
   }

   void closed(class_746 var1) {
      if (this.close != null) {
         this.close.accept(var1);
      }
   }

   static b of(v var0) {
      if (var0 == y.TARGET_ESP) {
         return targetEsp();
      } else if (var0 == y.HIT_SPLASH) {
         return hitSplash();
      } else if (var0 == y.RIPPLE) {
         return ripple();
      } else if (var0 == y.AFTERGLOW) {
         return afterglow();
      } else if (var0 == y.GLASS) {
         return look(false);
      } else if (var0 == y.XRAY) {
         return look(true);
      } else if (var0 == y.SHIELD_BREAKER) {
         return shieldBreaker();
      } else if (var0 == y.WINGS) {
         return wings();
      } else if (var0 == y.HALO) {
         return halo();
      } else if (var0 == y.BACKTRACK) {
         return backtrack();
      } else if (var0 == y.JUMP_CIRCLES) {
         return jumpCircles();
      } else if (var0 == y.SHOCKWAVE) {
         return shockwave();
      } else if (var0 == y.AURA) {
         return aura();
      } else {
         return var0 == y.CHRISTMAS_HAT ? christmasHat() : null;
      }
   }

   private static b jumpCircles() {
      Consumer<class_746> var0 = var0x -> {
         overlook();
         B0.m63(var0x, 0.0, 0.0);
      };
      ArrayList<Consumer<class_746>> var1 = new ArrayList<>();

      for (int var2 = 0; var2 < 3; var2++) {
         double var3 = (var2 - 1) * 1.1;
         var1.add(var2x -> {
            overlook();
            class_243 var3x = beside(var2x, var3, 0.0);
            B0.m63(var2x, var3x.field_1352, var3x.field_1350);
         });
      }

      List<b.s> var5 = List.of(
         new b.s(0.0F, "Jump", var0),
         new b.s(1.5F, "Hop", (Consumer<class_746>)var1.get(0)),
         new b.s(1.95F, "Hop", (Consumer<class_746>)var1.get(1)),
         new b.s(2.4F, "Hop", (Consumer<class_746>)var1.get(2))
      );
      List<b.f> var6 = List.of(new b.f("Jump", "arrow-up", var0), new b.f("Hops", "rabbit", var1x -> {
         ((Consumer)var1.get(0)).accept(var1x);
         d.later(0.45F, (Consumer<class_746>)var1.get(1));
         d.later(0.9F, (Consumer<class_746>)var1.get(2));
      }));
      return new b(() -> var5, () -> 2.6F + y.JUMP_CIRCLES.duration.floatValue(), var6, null, () -> null);
   }

   private static b shockwave() {
      Consumer<class_746> var0 = var0x -> {
         overlook();
         B0.m403(var0x, 2.5);
         thud(var0x, class_3417.field_15018, 0.5F);
      };
      Consumer<class_746> var1 = var0x -> {
         overlook();
         B0.m403(var0x, 7.0);
         thud(var0x, class_3417.field_14928, 0.6F);
      };
      Consumer<class_746> var2 = var0x -> {
         overlook();

         for (int var1x = 0; var1x < 4; var1x++) {
            double var2x = var1x % 2 == 0 ? -0.25 : 0.25;
            double var4x = 0.9 - var1x * 0.6;
            d.later(var1x * 0.32F, var4xx -> {
               class_243 var5x = beside(var4xx, var2x, var4x);
               B0.m402(var4xx, var5x.field_1352, var5x.field_1350);
            });
         }
      };
      Consumer<class_746> var3 = var0x -> {
         overlook();
         class_243 var1x = beside(var0x, 3.5, 2.5);
         B0.m401(var0x, var1x.field_1352, var1x.field_1350);
         class_310.method_1551()
            .method_1483()
            .method_4873(
               new class_1109(
                  (class_3414)class_3417.field_15152.comp_349(),
                  class_3419.field_15245,
                  0.35F,
                  0.9F + RANDOM.method_43057() * 0.2F,
                  RANDOM,
                  var0x.method_23317() + var1x.field_1352,
                  var0x.method_23318(),
                  var0x.method_23321() + var1x.field_1350
               )
            );
      };
      Supplier<List<b.s>> var4 = () -> {
         ArrayList var4x = new ArrayList();
         var4x.add(new b.s(0.0F, "Land", var0));
         var4x.add(new b.s(1.6F, "Big fall", var1));
         if (y.SHOCKWAVE.steps.enabled()) {
            var4x.add(new b.s(3.6F, "Steps", var2));
         }

         if (y.SHOCKWAVE.blasts.enabled()) {
            var4x.add(new b.s(5.0F, "Blast", var3));
         }

         return var4x;
      };
      List<b.f> var5 = List.of(
         new b.f("Land", "arrow-down", var0),
         new b.f("Big fall", "arrow-down-to-line", var1),
         new b.f("Steps", "footprints", var2),
         new b.f("Blast", "bomb", var3)
      );
      return new b(var4, () -> y.SHOCKWAVE.blasts.enabled() ? 7.4F : (y.SHOCKWAVE.steps.enabled() ? 5.6F : 4.4F), var5, null, () -> null);
   }

   private static void overlook() {
      if (!g.moved()) {
         g.overlook(26.0F, 1.55F);
      }
   }

   private static void thud(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + RANDOM.method_43057() * 0.1F, RANDOM, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static b backtrack() {
      Consumer<class_746> var0 = var0x -> t.preview(beside(var0x, -1.7, 1.0));
      Consumer<class_746> var1 = var0x -> t.preview(beside(var0x, 0.9, 2.2));
      Consumer<class_746> var2 = var0x -> t.preview(class_243.field_1353);
      List<b.s> var3 = List.of(new b.s(0.0F, "Back off", var0), new b.s(1.5F, "Strafe", var1), new b.s(3.0F, "Catch up", var2));
      List<b.f> var4 = List.of(new b.f("Back off", "move-right", var0), new b.f("Strafe", "arrow-left-right", var1), new b.f("Catch up", "undo-2", var2));
      return new b(() -> var3, () -> 4.2F, var4, var0x -> t.previewEnd(), () -> t.previewReady() ? null : "Switch Ghost on to see where your target really is");
   }

   private static class_243 beside(class_746 var0, double var1, double var3) {
      class_243 var5 = g.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static b halo() {
      Consumer<class_746> var0 = var0x -> g.turntable(9.0F);
      Consumer<class_746> var1 = var0x -> {
         k.previewAppear();
         chime(var0x, class_3417.field_43154, 0.45F, 1.6F);
      };
      Consumer<class_746> var2 = var0x -> {
         k.previewShine();
         chime(var0x, class_3417.field_26980, 0.8F, 1.25F);
      };
      Consumer<class_746> var3 = var0x -> hit(var0x, false);
      List<b.s> var4 = List.of(new b.s(0.0F, "Turn", var0), new b.s(0.3F, "Appear", var1), new b.s(2.8F, "Shine", var2), new b.s(4.6F, "Shiver", var3));
      List<b.f> var5 = List.of(
         new b.f("Appear", "sparkles", var1), new b.f("Shine", "sun", var2), new b.f("Shiver", "zap", var3), new b.f("Turn", "rotate-3d", var0)
      );
      return new b(() -> var4, () -> 7.4F, var5, null, () -> null);
   }

   private static void chime(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + RANDOM.method_43057() * 0.1F,
               RANDOM,
               var0.method_23317(),
               var0.method_23318() + var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   private static b wings() {
      Consumer<class_746> var0 = var0x -> g.turntable(9.0F);
      Consumer<class_746> var1 = var0x -> e.preview(dev.uwuclient.en.t.b.SPREAD, 2.6F);
      Consumer<class_746> var2 = var0x -> {
         e.preview(dev.uwuclient.en.t.b.FLAP, 1.6F);
         class_310.method_1551()
            .method_1483()
            .method_4873(
               new class_1109(
                  class_3417.field_14550,
                  class_3419.field_15248,
                  0.35F,
                  1.5F + RANDOM.method_43057() * 0.2F,
                  RANDOM,
                  var0x.method_23317(),
                  var0x.method_23318() + var0x.method_17682() * 0.7,
                  var0x.method_23321()
               )
            );
      };
      Consumer<class_746> var3 = var0x -> e.preview(dev.uwuclient.en.t.b.GLIDE, 2.2F);
      Consumer<class_746> var4 = var0x -> e.preview(dev.uwuclient.en.t.b.FOLD, 1.6F);
      List<b.s> var5 = List.of(
         new b.s(0.0F, "Turn", var0), new b.s(0.3F, "Spread", var1), new b.s(3.0F, "Beat", var2), new b.s(4.8F, "Glide", var3), new b.s(7.2F, "Fold", var4)
      );
      List<b.f> var6 = List.of(
         new b.f("Spread", "maximize-2", var1),
         new b.f("Beat", "feather", var2),
         new b.f("Glide", "wind", var3),
         new b.f("Fold", "minimize-2", var4),
         new b.f("Turn", "rotate-3d", var0)
      );
      return new b(() -> var5, () -> 9.2F, var6, var0x -> e.preview(dev.uwuclient.en.t.b.FOLD, 0.1F), () -> null);
   }

   private static b christmasHat() {
      Consumer<class_746> var0 = var0x -> g.turntable(9.0F);
      Consumer<class_746> var1 = var0x -> {
         r.preview(false);
         chime(var0x, class_3417.field_15226, 0.5F, 1.3F);
      };
      Consumer<class_746> var2 = var0x -> {
         r.preview(true);
         chime(var0x, (class_3414)class_3417.field_14793.comp_349(), 0.35F, 1.4F);
      };
      List var3 = List.of(new b.s(0.0F, "Turn", var0), new b.s(1.2F, "Shake", var1), new b.s(3.4F, "Hop", var2), new b.s(5.4F, "Shake", var1));
      List var4 = List.of(new b.f("Shake", "move-horizontal", var1), new b.f("Hop", "arrow-up", var2), new b.f("Turn", "rotate-3d", var0));
      return new b(() -> var3, () -> 7.6F, var4, null, () -> null);
   }

   private static b aura() {
      Consumer<class_746> var0 = var0x -> u.previewGather();
      Consumer<class_746> var1 = var0x -> g.turntable(9.0F);
      Consumer<class_746> var2 = var0x -> u.pulse();
      List var3 = List.of(new b.s(0.0F, "Gather", var0), new b.s(0.5F, "Turn", var1), new b.s(4.4F, "Pulse", var2), new b.s(6.9F, "Pulse", var2));
      List var4 = List.of(new b.f("Gather", "sparkles", var0), new b.f("Pulse", "radio", var2), new b.f("Turn", "rotate-3d", var1));
      return new b(() -> var3, () -> 9.6F, var4, null, () -> null);
   }

   private static b shieldBreaker() {
      Consumer<class_746> var0 = var0x -> {
         dev.uwuclient.d.e.preview(var0x);
         class_310.method_1551()
            .method_1483()
            .method_4873(
               new class_1109(
                  (class_3414)class_3417.field_15239.comp_349(),
                  class_3419.field_15248,
                  0.6F,
                  0.9F + RANDOM.method_43057() * 0.2F,
                  RANDOM,
                  var0x.method_23317(),
                  var0x.method_23318() + var0x.method_17682() * 0.6,
                  var0x.method_23321()
               )
            );
      };
      List var1 = List.of(new b.s(0.0F, "Break", var0));
      List var2 = List.of(new b.f("Break", "shield-off", var0), new b.f("Clear", "eraser", var0x -> dev.uwuclient.d.e.clear()));
      return new b(() -> var1, () -> 6.4F, var2, var0x -> dev.uwuclient.d.e.clear(), () -> null);
   }

   private static b targetEsp() {
      Consumer<class_746> var0 = var0x -> {
         h.preview(var0x);
         B0.m47(dev.uwuclient.or.h.TARGET_LOCK, 1.0F, 0.6F);
      };
      Consumer<class_746> var1 = var0x -> {
         if (h.target() != var0x) {
            h.preview(var0x);
         }

         hit(var0x, false);
         h.previewHit();
      };
      Consumer<class_746> var2 = var0x -> {
         hit(var0x, true);
         h.previewKill();
         B0.m47(dev.uwuclient.or.h.TARGET_KILL, 1.0F, 0.6F);
      };
      List var3 = List.of(
         new b.s(0.0F, "Lock on", var0), new b.s(1.05F, "Hit", var1), new b.s(1.6F, "Hit", var1), new b.s(2.15F, "Hit", var1), new b.s(3.1F, "Kill", var2)
      );
      List<b.f> var4 = List.of(new b.f("Hit", "swords", var1), new b.f("Kill", "skull", var2x -> {
         if (h.target() == var2x) {
            var2.accept(var2x);
         } else {
            var0.accept(var2x);
            d.later(0.75F, var2);
         }
      }));
      return new b(() -> var3, () -> 3.85F, var4, var0x -> h.preview(null), () -> null);
   }

   private static b hitSplash() {
      Consumer<class_746> var0 = var0x -> {
         hit(var0x, false);
         w.previewHit(var0x, from(var0x), false);
      };
      Consumer<class_746> var1 = var0x -> {
         hit(var0x, true);
         w.previewHit(var0x, from(var0x), true);
      };
      Consumer<class_746> var2 = var0x -> {
         hit(var0x, true);
         w.previewKill(var0x, from(var0x));
      };
      List<b.s> var3 = List.of(new b.s(0.0F, "Hit", var0), new b.s(0.45F, "Hit", var0), new b.s(0.9F, "Critical", var1), new b.s(1.6F, "Kill", var2));
      List var4 = List.of(
         new b.f("Hit", "swords", var0), new b.f("Critical", "sparkle", var1), new b.f("Kill", "skull", var2), new b.f("Clear", "eraser", var0x -> w.clear())
      );
      return new b(() -> var3, () -> 2.6F, var4, null, () -> null);
   }

   private static b ripple() {
      Consumer<class_746> var0 = var0x -> {
         hit(var0x, false);
         q.previewHit(var0x, from(var0x), false);
      };
      Consumer<class_746> var1 = var0x -> {
         hit(var0x, true);
         q.previewHit(var0x, from(var0x), true);
      };
      Consumer<class_746> var2 = var0x -> {
         hit(var0x, true);
         q.previewHit(var0x, from(var0x), false);
         q.previewKill(var0x);
      };
      List<b.s> var3 = List.of(new b.s(0.0F, "Hit", var0), new b.s(0.85F, "Hit", var0), new b.s(1.7F, "Critical", var1), new b.s(2.75F, "Kill", var2));
      List<b.f> var4 = List.of(new b.f("Hit", "swords", var0), new b.f("Critical", "sparkle", var1), new b.f("Kill", "skull", var2));
      return new b(() -> var3, () -> 4.6F, var4, null, () -> null);
   }

   private static b afterglow() {
      Consumer<class_746> var0 = var0x -> {
         hit(var0x, true);
         x.preview(var0x);
      };
      Consumer<class_746> var1 = var0x -> {};
      Supplier<List<b.s>> var2 = () -> List.of(new b.s(0.0F, "Fall", var0), new b.s(x.previewGone() * 0.45F, "Light", var1), new b.s(x.previewGone(), "Return", var1));
      return new b(
         var2, () -> x.previewLength() + 0.3F, List.of(), x::previewEnd, () -> x.previewReady() ? null : "With a shader pack on, the fallen fall as in vanilla"
      );
   }

   private static b look(boolean var0) {
      Consumer<class_746> var1 = var0x -> hit(var0x, false);
      Consumer<class_746> var2 = var0x -> g.turntable(7.0F);
      Consumer<class_746> var3 = dev.uwuclient.od.b::previewAppear;
      ArrayList<b.s> var4 = new ArrayList<>();
      if (var0) {
         var4.add(new b.s(0.0F, "Scan", var3));
      }

      var4.add(new b.s(var0 ? 0.5F : 0.0F, "Turn", var2));
      var4.add(new b.s(2.6F, "Hit", var1));
      var4.add(new b.s(4.8F, "Hit", var1));
      ArrayList<b.f> var5 = new ArrayList<>();
      var5.add(new b.f("Hit", "swords", var1));
      if (var0) {
         var5.add(new b.f("Scan", "scan-line", var3));
      }

      var5.add(new b.f("Turn", "rotate-3d", var2));
      List<b.s> var6 = List.copyOf(var4);
      return new b(() -> var6, () -> var0 ? 7.6F : 7.1F, List.copyOf(var5), null, () -> null);
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = g.position();
      return new class_243(var1.field_1352, var0.method_23318() + var0.method_17682() * 0.7, var1.field_1350);
   }

   static void hit(class_746 var0, boolean var1) {
      var0.field_6254 = 10;
      var0.field_6235 = 10;
      class_3414 var2 = var1 ? class_3417.field_15016 : class_3417.field_14840;
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var2,
               class_3419.field_15248,
               0.5F,
               0.95F + RANDOM.method_43057() * 0.1F,
               RANDOM,
               var0.method_23317(),
               var0.method_23318() + var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   record f(String label, String icon, Consumer<class_746> action) {
   }

   record s(float at, String label, Consumer<class_746> action) {
   }
}
