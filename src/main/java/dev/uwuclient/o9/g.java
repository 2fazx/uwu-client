package dev.uwuclient.o9;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.z;
import dev.uwuclient.ex.s;
import dev.uwuclient.i.c;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1409;
import dev.uwuclient.o.a;
import dev.uwuclient.o.p;
import dev.uwuclient.o.q;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3928;

public final class g {
   private static final float H = 50.0F;
   private static final float R = 17.0F;
   private static final float TEXT_GAP = 11.0F;
   private static final float END = 22.0F;
   private static final float MAX_TEXT = 220.0F;
   private static final float KICKER = 6.8F;
   private static final float TITLE = 13.5F;
   private static final float LINE = 8.0F;
   private static final float PH = 24.0F;
   private static final float PR = 8.5F;
   private static final float PILL_TEXT = 8.4F;
   private static final float OVERLAP = 5.5F;
   private static final int PILL_FACES = 3;
   private static final float TOP = 9.0F;
   private static final float TOP_BAND = 70.0F;
   private static final float BAND = 150.0F;
   private static final float APPEAR = 0.4F;
   private static final float BEAD = 0.08F;
   private static final float DRAW = 0.8F;
   private static final float OPEN = 0.5F;
   private static final float OPEN_TIME = 0.8F;
   private static final float ROWS = 0.74F;
   private static final float ROW_TIME = 0.5F;
   private static final float STAGGER = 0.08F;
   private static final float REVEAL = 1.12F;
   private static final float REVEAL_TIME = 0.75F;
   private static final float HOLD_END = 4.9F;
   private static final float MIN_HOLD = 2.6F;
   private static final float CLOSE = 0.8F;
   private static final int LILAC = -3294977;
   private static final int CORONA_TAIL = -7443457;
   private static final int CORONA_HEAD = -865025;
   private static final int HALO = -6128641;
   private static final int PING = -5206785;
   private static final int MOON = -16448503;
   private static final int MOON_CORE = -15725284;
   private static g.x alert;
   private static final ArrayDeque<g.x> QUEUE = new ArrayDeque<>();
   private static float pill;
   private static float pillWidth = -1.0F;
   private static float top = -1.0F;
   private static float clock;
   private static final List<u.q> FACES = new ArrayList<>();
   private static float frozenAt = Float.NaN;
   private static Path filmDir;
   private static float filmStep;
   private static int filmFrame;
   private static int filmFrames;

   private g() {
   }

   static void show(List<u.q> var0, u.h var1) {
      QUEUE.add(new g.x(var0, var1));
   }

   static void clear() {
      alert = null;
      QUEUE.clear();
      pill = 0.0F;
      pillWidth = -1.0F;
   }

   private static boolean pillWanted() {
      return y.ANTI_VANISH.reminder.enabled() && !u.watching().isEmpty();
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      t var1 = t.get();
      float var2 = filmDir != null ? filmStep : (Float.isNaN(frozenAt) ? dev.uwuclient.ex.t.MENU.dt(var1.delta()) : 0.0F);
      advance(var2);
      if (shown(var0)) {
         w var3 = var1.hudCanvas();
         float var4 = var3.width() / 2.0F;
         float var5 = top(var0, var4);
         top = !(top < 0.0F) && filmDir == null ? top + (var5 - top) * (1.0F - (float)Math.exp(-var1.delta() * 10.0F)) : var5;
         faces();
         if (pill > 0.004F && !FACES.isEmpty()) {
            drawPill(var3, var4, top, pill);
         }

         g.x var6 = alert;
         if (var6 != null && var6.t >= 0.0F) {
            drawAlert(var3, var6, var4, top);
         }

         if (filmDir != null) {
            capture();
         }
      }
   }

   private static void advance(float var0) {
      clock += var0;
      g.x var1 = alert;
      if (var1 == null && !QUEUE.isEmpty()) {
         var1 = alert = QUEUE.poll();
      }

      if (var1 != null) {
         var1.t = Float.isNaN(frozenAt) ? var1.t + var0 : frozenAt;
         if (!var1.announced) {
            var1.announced = true;
            u.announce(var1.who.getFirst());
         }

         if (!QUEUE.isEmpty() && Float.isNaN(frozenAt) && var1.t >= 2.6F && var1.t < 4.9F) {
            var1.t = 4.9F;
         }

         if (var1.t >= 4.9F && !var1.decided) {
            var1.decided = true;
            var1.toPill = pillWanted() && u.watched(var1.who.getFirst());
         }

         if (var1.t >= 5.7000003F && Float.isNaN(frozenAt)) {
            alert = null;
            if (var1.toPill) {
               pill = 1.0F;
               clock = var1.t - 0.08F - 0.8F;
            }
         }
      }

      boolean var2 = alert == null && pillWanted();
      float var3 = var0 / (var2 ? 0.35F : 0.22F);
      pill = var2 ? Math.min(1.0F, pill + var3) : Math.max(0.0F, pill - var3);
   }

   private static boolean shown(class_310 var0) {
      return !B0.m43()
         && var0.field_1687 != null
         && var0.field_1724 != null
         && !var0.field_1690.field_1842
         && !(var0.field_1755 instanceof class_3928)
         && !a.active();
   }

   private static float top(class_310 var0, float var1) {
      float var2 = 9.0F;
      if (var0.field_1705 != null && (!y.HUD_HIDER.enabled() || !y.HUD_HIDER.bossBars.enabled())) {
         int var3 = ((M1409)var0.field_1705.method_1740()).uwuclient$events().size();
         if (var3 > 0) {
            int var4 = var0.method_22683().method_4502();
            byte var5 = 12;
            int var6 = 0;

            for (int var7 = 0; var7 < var3; var7++) {
               var6 = var5 + 5;
               var5 += 19;
               if (var5 >= var4 / 3) {
                  break;
               }
            }

            var2 = Math.max(var2, t.get().hudFromGui(var6) + 6.0F);
         }
      }

      for (p var9 : q.elements()) {
         if (var9.onScreen() && var9.group() == null && var9 != q.target) {
            float var10 = var9.screenX();
            float var11 = var9.screenY();
            if (var11 < 70.0F && var10 < var1 + 150.0F && var10 + var9.screenWidth() > var1 - 150.0F) {
               var2 = Math.max(var2, var11 + var9.screenHeight() + 6.0F);
            }
         }
      }

      return var2;
   }

   private static void faces() {
      FACES.clear();
      List var0 = u.watching();

      for (int var1 = var0.size() - 1; var1 >= 0 && FACES.size() < 3; var1--) {
         FACES.add((u.q)var0.get(var1));
      }
   }

   private static void drawAlert(w var0, g.x var1, float var2, float var3) {
      float var4 = var1.t;
      String var5 = title(var1.who);
      B0.m35();
      float var6 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var5, 13.5F);
      B0.m36();
      float var7 = Math.min(
         220.0F,
         Math.max(
            Math.max(var6, var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var1.kind.line, 8.0F)),
            11.0F + var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "VANISH DETECTED", 6.8F, 0.12F)
         )
      );
      float var8 = 53.0F + var7 + 22.0F;
      float var9 = s.EMPHASIZED.apply(seg(var4, 0.0F, 0.4F));
      float var10 = s.EMPHASIZED.apply(seg(var4, 0.5F, 0.8F));
      float var11 = seg(var4, 0.08F, 0.8F);
      float var12 = s.CUBIC_IN_OUT.apply(seg(var4, 1.12F, 0.75F));
      float var13 = seg(var4, 1.645F, 0.9F);
      float var14 = var13 <= 0.0F ? 0.0F : (float)Math.pow(1.0F - var13, 2.2) * Math.min(1.0F, var13 * 8.0F);
      float var15 = seg(var4, 4.9F, 0.8F);
      float var16 = 0.5F - 0.5F * (float)Math.cos(Math.max(0.0F, var4 - 1.12F - 0.75F) * Math.PI * 2.0 / 2.6F);
      float var17 = lerp(50.0F, var8, var10);
      float var18 = 50.0F;
      float var19 = 17.0F;
      float var20 = var9;
      float var21 = 0.72F + 0.28F * var9;
      float var22 = 1.0F - s.STANDARD.apply(seg(var15, 0.0F, 0.32F));
      float var23 = 0.0F;
      float var24 = 0.0F;
      float var25 = 0.0F;
      if (var15 > 0.0F) {
         if (var1.toPill) {
            var24 = s.STANDARD.apply(var15);
            var25 = pillWidth(var0);
            var17 = lerp(var17, var25, var24);
            var18 = lerp(50.0F, 24.0F, var24);
            var19 = lerp(17.0F, 8.5F, var24);
            var23 = s.SMOOTHSTEP.apply(seg(var15, 0.3F, 0.5F));
         } else {
            float var26 = s.EMPHASIZED.apply(seg(var15, 0.0F, 0.55F));
            var17 = lerp(var17, 50.0F, var26);
            float var27 = s.ACCELERATE.apply(seg(var15, 0.4F, 0.6F));
            var20 = var9 * (1.0F - var27);
            var21 *= 1.0F - 0.3F * var27;
         }
      }

      float var34 = var2 - var17 / 2.0F;
      float var35 = var3 + var18 / 2.0F;
      float var28 = var34 + var18 / 2.0F;
      var0.push();
      var0.translate(var2, var35);
      var0.scale(var21);
      var0.translate(-var2, -var35);
      var0.pushAlpha(var20);
      float var29 = (0.45F + 0.55F * var14 + 0.15F * var16) * (1.0F - var24);
      ping(var0, var28, var35, var19, seg(var4, 0.08F, 1.0F), 0.8F);
      ping(var0, var28, var35, var19, seg(var4, 1.6825F, 1.1F), 0.65F);
      surface(var0, var34, var3, var17, var18, var29);
      float var30 = (0.2F + 0.3F * var14 + 0.06F * var16) * s.SMOOTHSTEP.apply(Math.min(1.0F, var11 * 1.6F)) * (1.0F - var24);
      if (var30 > 0.004F) {
         var0.pushClip(var34, var3, var17, var18, var18 / 2.0F);
         var0.glowCircle(var28, var35, var19 * 1.3F, 30.0F, v.withAlpha(B0.m32(-6128641), var30));
         var0.popClip();
      }

      if (var22 > 0.004F && var10 > 0.01F) {
         var0.pushClip(var34 + 1.0F, var3, var17 - 2.0F, var18, var18 / 2.0F);
         rows(var0, var1, var5, var6, var28 + var19 + 11.0F, var3, var4, var22);
         var0.popClip();
      }

      if (var23 > 0.004F) {
         var0.pushClip(var34 + 1.0F, var3, var17 - 2.0F, var18, var18 / 2.0F);
         pillRow(var0, var34, var3, var25, var23);
         var0.popClip();
      }

      float var31 = Math.max(0.0F, var4 - 0.08F - 0.8F) * 26.0F;
      if (var23 > 0.004F) {
         var0.pushAlpha(var23);

         for (int var32 = FACES.size() - 1; var32 >= 1; var32--) {
            float var33 = var28 + var32 * 11.5F;
            var0.circle(var33, var35, 10.7F, v.withAlpha(B0.m32(-16053995), 0.9F));
            eclipse(var0, FACES.get(var32), var33, var35, 8.5F, var31 + var32 * 120);
         }

         var0.popAlpha();
      }

      eclipse(var0, var1.who.getFirst(), var28, var35, var19, var11, var12, 0.6F * var14 + 0.25F * var16 * (1.0F - var24), var14, var31, var4);
      var0.popAlpha();
      var0.pop();
   }

   private static void rows(w var0, g.x var1, String var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = row(var6, 0);
      float var9 = row(var6, 1);
      float var10 = row(var6, 2);
      float var11 = 7.0F;
      if (var8 > 0.004F) {
         float var12 = -(1.0F - var8) * var11;
         var0.pushAlpha(var8 * var7);
         var0.icon("eye", var4 + 4.0F + var12, var5 + 15.5F, 8.0F, B0.m32(-3294977));
         var0.text(dev.uwuclient.er.o.y.SEMIBOLD, "VANISH DETECTED", var4 + 11.0F + var12, var5 + 15.5F, 6.8F, B0.m32(-3294977), b.LEFT, z.MIDDLE, 0.12F);
         var0.popAlpha();
      }

      if (var9 > 0.004F) {
         float var13 = var4 - 6.0F + (Math.min(var3, 220.0F) + 18.0F) * s.SINE_IN_OUT.apply(var9);
         var0.pushAlpha(var7 * Math.min(1.0F, var9 * 3.0F));
         B0.m35();
         var0.textSweep(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var2,
            var4,
            var5 + 28.5F,
            13.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.e7.w.TEXT & 16777215,
            var13,
            14.0F,
            b.LEFT,
            z.MIDDLE,
            0.0F
         );
         B0.m36();
         var0.popAlpha();
      }

      if (var10 > 0.004F) {
         float var14 = -(1.0F - var10) * var11;
         var0.pushAlpha(var10 * var7);
         var0.text(dev.uwuclient.er.o.y.MEDIUM, var1.kind.line, var4 + var14, var5 + 40.0F, 8.0F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, z.MIDDLE);
         var0.popAlpha();
      }
   }

   private static float row(float var0, int var1) {
      return s.EMPHASIZED.apply(seg(var0, 0.74F + var1 * 0.08F, var1 == 1 ? 0.65F : 0.5F));
   }

   private static String title(List<u.q> var0) {
      String var1 = c.plain(((u.q)var0.getFirst()).name());

      return switch (var0.size()) {
         case 1 -> var1;
         case 2 -> var1 + " & " + c.plain(((u.q)var0.get(1)).name());
         default -> var1 + ", " + c.plain(((u.q)var0.get(1)).name()) + " +" + (var0.size() - 2);
      };
   }

   private static void drawPill(w var0, float var1, float var2, float var3) {
      float var4 = s.EMPHASIZED.apply(var3);
      float var5 = pillWidth(var0);
      float var6 = var1 - var5 / 2.0F;
      var0.push();
      var0.translate(var1, var2 + 12.0F);
      var0.scale(0.86F + 0.14F * var4);
      var0.translate(-var1, -(var2 + 12.0F));
      var0.pushAlpha(var4);
      surface(var0, var6, var2, var5, 24.0F, 0.0F);
      pillRow(var0, var6, var2, var5, 1.0F);
      float var7 = clock * 26.0F;

      for (int var8 = FACES.size() - 1; var8 >= 0; var8--) {
         float var9 = var6 + 12.0F + var8 * 11.5F;
         if (var8 > 0) {
            var0.circle(var9, var2 + 12.0F, 10.7F, v.withAlpha(B0.m32(-16053995), 0.9F));
         }

         eclipse(var0, FACES.get(var8), var9, var2 + 12.0F, 8.5F, var7 + var8 * 120);
      }

      var0.popAlpha();
      var0.pop();
   }

   private static void pillRow(w var0, float var1, float var2, float var3, float var4) {
      int var5 = u.watching().size();
      float var6 = var1 + 12.0F + 8.5F + Math.max(0, FACES.size() - 1) * 11.5F + 6.5F;
      var0.pushAlpha(var4);
      if (var5 == 1) {
         B0.m35();
         var0.text(dev.uwuclient.er.o.y.SEMIBOLD, c.plain(u.watching().getFirst().name()), var6, var2 + 12.0F, 8.4F, dev.uwuclient.e7.w.TEXT, b.LEFT, z.MIDDLE);
         B0.m36();
      } else {
         var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var5 + " in spectator", var6, var2 + 12.0F, 8.4F, dev.uwuclient.e7.w.TEXT, b.LEFT, z.MIDDLE);
      }

      var0.icon("eye", var1 + var3 - 12.5F, var2 + 12.0F, 8.5F, B0.m32(-3294977));
      var0.popAlpha();
   }

   private static float pillWidth(w var0) {
      int var1 = u.watching().size();
      float var2;
      if (var1 == 1) {
         B0.m35();
         var2 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, c.plain(u.watching().getFirst().name()), 8.4F);
         B0.m36();
      } else {
         var2 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var1 + " in spectator", 8.4F);
      }

      float var3 = 20.5F + Math.max(0, Math.min(var1, 3) - 1) * 11.5F + 6.5F + var2 + 22.0F;
      if (!(pillWidth < 0.0F) && filmDir == null && Float.isNaN(frozenAt)) {
         pillWidth = pillWidth + (var3 - pillWidth) * (1.0F - (float)Math.exp(-t.get().delta() * 12.0F));
      } else {
         pillWidth = var3;
      }

      return pillWidth;
   }

   private static void surface(w var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 / 2.0F;
      var0.shadow(var1, var2, var3, var4, var6, 16.0F, 0.0F, 0.0F, 4.0F, v.withAlpha(-16777216, 0.32F));
      if (var5 > 0.005F) {
         var0.glow(var1, var2, var3, var4, var6, 20.0F, v.withAlpha(B0.m32(-6128641), 0.16F * var5));
      }

      if (y.HUD.glass.enabled()) {
         var0.glass(var1, var2, var3, var4, var6, v.withAlpha(B0.m32(-15594714), 0.68F), 1.0F, 1.15F, 0.012F);
      } else {
         var0.roundRect(var1, var2, var3, var4, var6, v.withAlpha(B0.m32(-16053995), 0.86F));
      }

      var0.roundRectCorners(var1, var2, var3, var4, var6, 385875967, 201326591, 16777215, 16777215);
      var0.roundRectOutlineGradient(
         var1,
         var2,
         var3,
         var4,
         var6,
         1.0F,
         90.0F,
         v.lerp(721420287, v.withAlpha(B0.m32(-3294977), 0.7F), var5),
         v.lerp(150994943, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.35F), var5)
      );
   }

   private static void eclipse(w var0, u.q var1, float var2, float var3, float var4, float var5) {
      eclipse(var0, var1, var2, var3, var4, 1.0F, 1.0F, 0.0F, 0.0F, var5, 99.0F);
   }

   private static void eclipse(w var0, u.q var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      float var11 = var4 * 1.11F;
      float var12 = 0.6F + var4 * 0.07F;
      float var13 = s.SMOOTHSTEP.apply(Math.min(1.0F, var5 * 1.6F));
      var0.glowCircle(var2, var3, var4 + 1.0F, var4 * 0.7F + 6.0F + 6.0F * var7, v.withAlpha(B0.m32(-6128641), (0.42F + 0.35F * var7) * var13));
      var0.circle(var2, var3, var4, dev.uwuclient.e7.w.BG_1);
      var0.pushClip(var2 - var4, var3 - var4, var4 * 2.0F, var4 * 2.0F, var4);
      if (var6 > 0.0F) {
         face(var0, u.skin(var1), var2, var3, var4 * 2.2F);
      }

      if (var6 < 1.0F) {
         float var14 = var2 + var6 * 2.25F * var4;
         float var15 = var3 - var6 * 0.5F * var4;
         var0.circleRadial(var14, var15, var4 * 1.08F, B0.m32(-15725284), -16448503);
         var0.ring(var14, var15, var4 * 1.08F - 0.4F, 0.8F, B0.m32(348763391));
         if (var6 > 0.0F) {
            var0.ring(var14, var15, var4 * 1.08F - 0.6F, 1.0F, v.withAlpha(B0.m32(-3294977), 0.45F * (float)Math.sin(Math.PI * var6)));
         }
      }

      if (var8 > 0.004F) {
         var0.glowCircle(var2, var3, var4 * 0.7F, var4 * 1.1F, v.withAlpha(B0.m32(-1186561), 0.3F * var8));
      }

      var0.popClip();
      var0.ring(var2, var3, var4 - 0.25F, 0.5F, 587202559);
      float var24 = seg(var10, 0.88F, 0.35F);
      if (var5 > 0.0F && var24 < 1.0F) {
         var0.pushAlpha(1.0F - var24);
         var0.arc(var2, var3, var11, var12, -90.0F, 360.0F * s.CUBIC_IN_OUT.apply(var5), v.withAlpha(B0.m32(-7443457), 0.85F), B0.m32(-865025), true);
         var0.popAlpha();
      }

      if (var24 > 0.0F) {
         var0.pushAlpha(var24);
         var0.arc(var2, var3, var11, var12, -90.0F + var9, 180.0F, B0.m32(-7443457), B0.m32(-865025), false);
         var0.arc(var2, var3, var11, var12, 90.0F + var9, 180.0F, B0.m32(-865025), B0.m32(-7443457), false);
         var0.popAlpha();
      }

      float var25 = seg(var10, 0.02F, 0.16F) * (1.0F - seg(var10, 0.88F, 0.3F));
      if (var25 > 0.004F) {
         double var16 = Math.toRadians(-90.0F + 360.0F * s.CUBIC_IN_OUT.apply(var5));
         float var18 = var2 + (float)Math.cos(var16) * var11;
         float var19 = var3 + (float)Math.sin(var16) * var11;
         var0.glowCircle(var18, var19, 4.5F, 20.0F, v.withAlpha(B0.m32(-865025), 0.8F * var25));
         var0.glowCircle(var18, var19, 1.9F, 6.0F, v.withAlpha(-1, var25));
         float var20 = 14.0F * var25;
         float var21 = 8.5F * var25;
         int var22 = v.withAlpha(-1, 0.85F * var25);
         int var23 = v.withAlpha(-1, 0.0F);
         var0.line(var18, var19, var18 + var20, var19, 1.0F, var22, var23);
         var0.line(var18, var19, var18 - var20, var19, 1.0F, var22, var23);
         var0.line(var18, var19, var18, var19 + var21, 1.0F, var22, var23);
         var0.line(var18, var19, var18, var19 - var21, 1.0F, var22, var23);
      }
   }

   private static void ping(w var0, float var1, float var2, float var3, float var4, float var5) {
      if (!(var4 <= 0.0F) && !(var4 >= 1.0F)) {
         float var6 = s.CUBIC_OUT.apply(var4);
         var0.ring(
            var1, var2, var3 * 1.11F + 2.0F + 34.0F * var6, 2.0F * (1.0F - var6) + 0.5F, v.withAlpha(B0.m32(-5206785), var5 * (1.0F - var4) * (1.0F - var4))
         );
      }
   }

   private static void face(w var0, class_2960 var1, float var2, float var3, float var4) {
      try {
         class_1044 var5 = class_310.method_1551().method_1531().method_4619(var1);
         GpuTextureView var6 = var5.method_71659();
         class_12137 var7 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         float var8 = var2 - var4 / 2.0F;
         float var9 = var3 - var4 / 2.0F;
         var0.image(var6, var7, false, var8, var9, var4, var4, 0.125F, 0.125F, 0.25F, 0.25F, 0.0F, -1);
         var0.image(var6, var7, false, var8, var9, var4, var4, 0.625F, 0.125F, 0.75F, 0.25F, 0.0F, -1);
      } catch (IllegalStateException var10) {
      }
   }

   private static float seg(float var0, float var1, float var2) {
      return Math.max(0.0F, Math.min(1.0F, (var0 - var1) / var2));
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static void freeze(float var0) {
      frozenAt = var0;
   }

   static void replay() {
      if (alert != null) {
         alert.t = 0.0F;
         alert.announced = true;
         alert.decided = false;
      }
   }

   static void film(Path var0, float var1, float var2) {
      filmDir = var0;
      filmStep = 1.0F / var1;
      filmFrame = 0;
      filmFrames = Math.round(var1 * var2);
      frozenAt = Float.NaN;
      if (alert != null) {
         alert.t = -filmStep;
         alert.announced = true;
         alert.decided = false;
      }

      clock = 0.0F;
   }

   private static void capture() {
      Path var0 = filmDir.resolve(String.format(Locale.ROOT, "f%04d.png", filmFrame++));
      t.get().requestScreenshot(var1 -> {
         try {
            class_1011 var2 = var1;

            try {
               Files.createDirectories(var0.getParent());
               var1.method_4314(var0);
            } catch (Throwable var6) {
               if (var1 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var1 != null) {
               var1.close();
            }
         } catch (Exception var7) {
            qo.LOGGER.error("Could not save an Anti Vanish film frame {}", var0, var7);
         }
      });
      if (filmFrame >= filmFrames) {
         qo.LOGGER.info("Anti Vanish film done: {} frames in {}", filmFrame, filmDir);
         filmDir = null;
      }
   }

   private static final class x {
      final List<u.q> who;
      final u.h kind;
      float t;
      boolean announced;
      boolean decided;
      boolean toPill;

      x(List<u.q> var1, u.h var2) {
         this.who = var1;
         this.kind = var2;
      }
   }
}
