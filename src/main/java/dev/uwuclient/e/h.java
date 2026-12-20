package dev.uwuclient.e;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.e7.w;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_350;
import net.minecraft.class_364;
import net.minecraft.class_403;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_8030;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public final class h {
   public static final int GROUND = 0;
   public static final int WATER = 1;
   public static final int TREE = 2;
   private static final float WORLD_EM = 0.066F;
   private static final float LANE_EM = 0.072F;
   private static final float LINE_SCALE = 0.7F;
   private static final float[] WORLD_FEET = new float[]{0.84F, 0.65F};
   private static final float[] WORLD_TRIES = new float[]{0.0F, -0.035F, 0.035F, -0.07F, 0.06F};
   private static final float[] ACROSS_TRIES = new float[]{0.0F, -0.2F, 0.2F, -0.38F, 0.38F};
   private static final int LANE_SLOTS = 3;
   private static final float LANE_PITCH = 1.9F;
   private static final float LANE_MIDDLE = 0.5F;
   private static final float[] LANE_FEET = new float[]{0.43F, 0.72F};
   private static final float WORLD_TOP = 0.3F;
   private static final float WORLD_BOTTOM = 0.97F;
   private static final float LANE_TOP = 0.14F;
   private static final float LANE_BOTTOM = 0.86F;
   private static final float GAP = 14.0F;
   private static final float EDGE = 12.0F;
   private static final float WIDEST = 260.0F;
   private static final float NARROWEST = 72.0F;
   private static final float FILL = 0.9F;
   private static final float NEAREST = 5.0F;
   private static final float FURTHEST = 56.0F;
   private static final float STEP = 1.1F;
   private static final float BEHIND = 0.75F;
   private static final float LOW_GROWTH = 0.9F;
   private static final float LIFT = 0.03F;
   private static final float LINE_FOOT = 0.12F;
   private static final float LYING = 0.3F;
   private static final float LANE_SHADE = 0.8F;
   private static final float LANE_DARK = 0.55F;
   private static final float LOST_FOR = 0.35F;
   private static final float HIDDEN_EVERY = 0.12F;
   private static final float UNPLACED_EVERY = 0.2F;
   private static final long STALE = 3L;
   private static final float EM = 64.0F;
   private static final dev.uwuclient.e.t<h.i> lyrics = new dev.uwuclient.e.t<>();
   private static final d<h.i> trail = new d<>();
   private static final y.p look = new y.p();
   private static final h.o placer = new h.o();
   private static final h.l wordPlacer = new h.l();
   private static h.x mode = h.x.NONE;
   private static boolean wordMode;
   private static long lastNanos;
   private static long lastFrame = -4611686018427387904L;
   private static float frameDt;
   private static float unplacedAt;
   private static int lineSide = 1;
   private static int lineBand = 1;
   private static final int[] lastSlot = new int[]{-1, -1};
   private static dev.uwuclient.e.t.y pairItem;
   private static int pairIndex;
   private static int pairSlot;
   private static float lineWidth = -1.0F;
   private static h.t stage;
   private static float guiW = 1.0F;
   private static float guiH = 1.0F;
   private static float mainH = 1.0F;
   private static float pixels = 1.0F;
   private static final float[] room = new float[4];
   private static float[] obstacles = new float[128];
   private static int obstacleCount;
   private static float[] written = new float[64];
   private static int writtenCount;
   private static final Matrix4f viewRel = new Matrix4f();
   private static final Matrix4f model = new Matrix4f();
   private static final Matrix4f clipFromSheet = new Matrix4f();
   private static final Vector3f eye = new Vector3f();
   private static final Vector3f right = new Vector3f();
   private static final Vector3f up = new Vector3f();
   private static final Vector3f forward = new Vector3f();
   private static final Vector3f ray = new Vector3f();
   private static final Vector4f corner = new Vector4f();
   private static float tanX = 1.0F;
   private static float tanY = 1.0F;
   private static final float[] box = new float[4];
   private static final int[] hit = new int[1];
   private static boolean devPlaces;
   private static String lastProblem = "";
   private static double cpuMillis;
   private static int placed;
   private static int refused;
   private static final float[][] LOOKS = new float[][]{
      {0.0F, 0.45F}, {-1.02F, 0.3F}, {-0.5F, 0.3F}, {0.5F, 0.3F}, {1.02F, 0.3F}, {-0.7F, 0.8F}, {0.0F, 0.85F}, {0.7F, 0.8F}
   };

   private h() {
   }

   public static void draw(class_437 var0, h.t var1) {
      long var2 = System.nanoTime();
      long var4 = dev.uwuclient.er.t.get().frame();
      if (var4 - lastFrame > 3L) {
         forget();
         lastNanos = 0L;
      }

      lastFrame = var4;
      float var6 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var2 - lastNanos) / 1.0E9F);
      lastNanos = var2;

      try {
         frame(var0, var1, var6);
         cpuMillis = cpuMillis + ((System.nanoTime() - var2) / 1000000.0 - cpuMillis) * 0.05;
      } catch (RuntimeException var9) {
         String var8 = var9.toString();
         if (!var8.equals(lastProblem)) {
            lastProblem = var8;
            qo.LOGGER.error("Spotify Player: the lyrics behind the menus failed", var9);
         }

         forget();
      }
   }

   private static void frame(class_437 var0, h.t var1, float var2) {
      a var3 = dev.uwuclient.eb.y.SPOTIFY;
      boolean var4 = var3.enabled() && var3.inMenus();
      if (!var4 && lyrics.shown.isEmpty() && trail.words.isEmpty()) {
         mode = h.x.NONE;
      } else {
         if (var4) {
            var3.frame(var2);
         }

         stage = var1;
         frameDt = var2;
         camera(var1);
         h.x var5 = var4 ? mode(var0, var1) : h.x.NONE;
         s var6 = q.get().pick(false);
         boolean var7 = var5 != h.x.NONE && var3.visible(var6);
         if (var5 != mode) {
            mode = var5;
            var7 = false;
         }

         boolean var8 = var3.worldWords.is("Whole line");
         wordMode = !var8;
         lyrics.update(var6, var7, dev.uwuclient.ex.t.MENU.dt(var2), var3.lines.intValue(), var8, lineWidth(var3, var8), placer);
         double var9 = var6.lyricsTime();
         trail.update(lyrics, var9, var7 && wordMode, wordPlacer);
         look.wholeLine = var8;
         look.glow = var3.glow.enabled();
         look.accent = var3.colors.is("Album") ? var6.accent() : w.PURPLE;
         look.alpha = var3.pausedAlpha(var6);
         look.level = var6.level();
         look.time = dev.uwuclient.er.t.get().time();
         look.sky = false;
         float var11 = lyrics.clock();

         for (dev.uwuclient.e.t.s var13 : lyrics.shown) {
            if (var13.spot != null && !((h.i)var13.spot).words) {
               shadow((h.i)var13.spot, var13.item.width * 64.0F, look.alpha * y.presence(var13, var9, var11, look));
            }
         }

         for (d.q var17 : trail.words) {
            if (var17.spot != null) {
               shadow((h.i)var17.spot, var17.width(), look.alpha * y.presence(var17, var11));
            }
         }

         for (dev.uwuclient.e.t.s var18 : lyrics.shown) {
            if (var18.spot != null && !((h.i)var18.spot).words) {
               line(var18, var9);
            }
         }

         for (d.q var19 : trail.words) {
            if (var19.spot != null) {
               word(var19);
            }
         }
      }
   }

   private static void forget() {
      lyrics.clear();
      trail.clear();
      mode = h.x.NONE;
      lineSide = 1;
      lineBand = 1;
      lastSlot[0] = lastSlot[1] = -1;
      pairItem = null;
   }

   private static h.x mode(class_437 var0, h.t var1) {
      if (!(var0 instanceof class_442)) {
         if (dev.uwuclient.oh.x.skins(var0) && !(var0 instanceof class_403)) {
            return measure(var0, false) ? h.x.LANES : h.x.NONE;
         } else {
            return h.x.NONE;
         }
      } else {
         return var1.settled() && measure(var0, true) ? h.x.WORLD : h.x.NONE;
      }
   }

   private static float lineWidth(a var0, boolean var1) {
      String var3 = var0.width.get();

      float var2 = switch (var3) {
         case "Narrow" -> 9.5F;
         case "Wide" -> 16.0F;
         default -> 12.5F;
      };
      if (!var1) {
         return var2;
      } else {
         if (mode != h.x.NONE) {
            float var7 = 0.7F * (mode == h.x.WORLD ? mainH * 0.066F * size() / pixels : guiH * 0.072F * size());
            float var8 = Math.min(Math.min(room[1] - room[0], 260.0F), Math.min(room[3] - room[2], 260.0F));
            float var5 = Math.max(4.0F, (float)Math.floor(var8 * 0.9F / Math.max(1.0F, var7) * 2.0F) / 2.0F);
            float var6 = Math.min(var2, var5);
            if (lineWidth < 0.0F || Math.abs(var6 - lineWidth) >= 1.0F) {
               lineWidth = var6;
            }
         }

         return lineWidth < 0.0F ? var2 : Math.min(lineWidth, var2);
      }
   }

   private static float size() {
      return dev.uwuclient.eb.y.SPOTIFY.worldSize.floatValue();
   }

   private static boolean measure(class_437 var0, boolean var1) {
      guiW = Math.max(1, var0.field_22789);
      guiH = Math.max(1, var0.field_22790);
      mainH = Math.max(1, class_310.method_1551().method_1522().field_1481);
      pixels = mainH / guiH;
      float var2 = guiH * (var1 ? 0.3F : 0.14F);
      float var3 = guiH * (var1 ? 0.97F : 0.86F);
      float var4 = Float.MAX_VALUE;
      float var5 = -Float.MAX_VALUE;
      obstacleCount = 0;

      for (class_364 var7 : var0.method_25396()) {
         if (bounds(var7)) {
            obstacle(box[0], box[1], box[2], box[3]);
            float var8 = (box[0] + box[2]) / 2.0F;
            if (box[3] > var2 && box[1] < var3 && var8 > guiW * 0.2F && var8 < guiW * 0.8F) {
               var4 = Math.min(var4, box[0]);
               var5 = Math.max(var5, box[2]);
            }
         }
      }

      if (var1) {
         obstacle(guiW - 64.0F, guiH - 34.0F, guiW, guiH);
         if (var4 > var5) {
            var4 = guiW / 2.0F - 100.0F;
            var5 = guiW / 2.0F + 100.0F;
         }
      }

      if (var4 > var5) {
         return false;
      } else {
         room[0] = Math.max(12.0F, var4 - 14.0F - 260.0F);
         room[1] = var4 - 14.0F;
         room[2] = var5 + 14.0F;
         room[3] = Math.min(guiW - 12.0F, var5 + 14.0F + 260.0F);
         return room[1] - room[0] >= 72.0F && room[3] - room[2] >= 72.0F;
      }
   }

   private static boolean bounds(class_364 var0) {
      if (var0 instanceof class_350 var1) {
         if (!var1.field_22764) {
            return false;
         }

         box[0] = var1.method_25342() - 2;
         box[1] = var1.method_46427();
         box[2] = var1.method_31383() + 16;
         box[3] = var1.method_46427() + var1.method_25364();
      } else if (var0 instanceof class_339 var2) {
         if (!var2.field_22764) {
            return false;
         }

         box[0] = var2.method_46426();
         box[1] = var2.method_46427();
         box[2] = var2.method_46426() + var2.method_25368();
         box[3] = var2.method_46427() + var2.method_25364();
      } else {
         class_8030 var3 = var0.method_48202();
         box[0] = var3.method_49620();
         box[1] = var3.method_49618();
         box[2] = var3.method_49621();
         box[3] = var3.method_49619();
      }

      return box[2] > box[0] && box[3] > box[1];
   }

   private static void obstacle(float var0, float var1, float var2, float var3) {
      if (obstacleCount * 4 >= obstacles.length) {
         obstacles = Arrays.copyOf(obstacles, obstacles.length * 2);
      }

      int var4 = obstacleCount++ * 4;
      obstacles[var4] = var0;
      obstacles[var4 + 1] = var1;
      obstacles[var4 + 2] = var2;
      obstacles[var4 + 3] = var3;
   }

   private static boolean free(float[] var0, float var1) {
      for (byte var2 = 0; var2 < obstacleCount * 4; var2 += 4) {
         if (overlaps(var0, obstacles, var2, var1)) {
            return false;
         }
      }

      for (byte var3 = 0; var3 < writtenCount * 4; var3 += 4) {
         if (overlaps(var0, written, var3, var1)) {
            return false;
         }
      }

      return true;
   }

   private static boolean overlaps(float[] var0, float[] var1, int var2, float var3) {
      return var0[0] - var3 < var1[var2 + 2] && var0[2] + var3 > var1[var2] && var0[1] - var3 < var1[var2 + 3] && var0[3] + var3 > var1[var2 + 1];
   }

   private static boolean inRoom(float[] var0) {
      return var0[1] >= 0.0F
         && var0[3] <= guiH
         && (var0[0] >= room[0] - 1.0F && var0[2] <= room[1] + 1.0F || var0[0] >= room[2] - 1.0F && var0[2] <= room[3] + 1.0F);
   }

   private static void collectWritten() {
      writtenCount = 0;

      for (dev.uwuclient.e.t.s var1 : lyrics.shown) {
         if (var1.spot != null
            && !((h.i)var1.spot).words
            && !var1.leaving()
            && ((h.i)var1.spot).world == (mode == h.x.WORLD)
            && (
               ((h.i)var1.spot).world
                  ? worldBox((h.i)var1.spot, var1.item.width, 0.12F + var1.item.height)
                  : laneBox((h.i)var1.spot, var1.item.width, 0.12F + var1.item.height)
            )) {
            addWritten();
         }
      }

      for (d.q var6 : trail.words) {
         h.i var2 = (h.i)var6.spot;
         if (var2 != null && !var6.leaving() && var2.world == (mode == h.x.WORLD)) {
            float var3 = var6.width() / 64.0F;
            float var4 = y.standHeight(var6);
            if (var2.world ? worldBox(var2, var3, var4) : laneBox(var2, var3, var4)) {
               addWritten();
            }
         }
      }
   }

   private static void addWritten() {
      if (writtenCount * 4 >= written.length) {
         written = Arrays.copyOf(written, written.length * 2);
      }

      System.arraycopy(box, 0, written, writtenCount++ * 4, 4);
   }

   private static boolean taken(List<d.q<h.i>> var0, int var1, int var2) {
      for (d.q var4 : var0) {
         h.i var5 = (h.i)var4.spot;
         if (var5 != null
            && var4.side == var1
            && var5.band == var2
            && var5.world == (mode == h.x.WORLD)
            && (!var4.leaving() || lyrics.clock() - var4.leaving < 0.4F)) {
            return true;
         }
      }

      return false;
   }

   private static float laneSlot(int var0) {
      float var1 = guiH * 0.072F * size();
      return guiH * 0.5F + 0.45F * var1 + (var0 - 1.0F) * 1.9F * var1;
   }

   private static h.i placed(h.i var0, float var1, int var2, int var3) {
      writtenCount = 0;
      if (var0 != null) {
         placed++;
      } else {
         refused++;
      }

      if (devPlaces) {
         qo.LOGGER
            .info(
               var0 == null
                  ? String.format(Locale.ROOT, "Spotify dev: menu %s, side %d, band %d, %.1f em wide: no place", mode, var2, var3, var1)
                  : (
                     var0.world
                        ? String.format(
                           Locale.ROOT,
                           "Spotify dev: menu ground, side %d, band %d, %.1f em wide: %.1f blocks away, em %.2f blocks / %.0f px",
                           var2,
                           var0.band,
                           var1,
                           Math.sqrt(sq(var0.x - eye.x) + sq(var0.y - eye.y) + sq(var0.z - eye.z)),
                           var0.emBlocks,
                           var0.emPixels
                        )
                        : String.format(
                           Locale.ROOT,
                           "Spotify dev: beside the menu, side %d, band %d, %.1f em wide: foot %.0f,%.0f, em %.1f GUI",
                           var2,
                           var0.band,
                           var1,
                           var0.gx,
                           var0.gy,
                           var0.emGui
                        )
                  )
            );
      }

      return var0;
   }

   private static void roomOf(int var0, float[] var1) {
      var1[0] = var0 < 0 ? room[0] : room[2];
      var1[1] = var0 < 0 ? room[1] : room[3];
   }

   private static h.i lane(float var0, float var1, int var2, int var3, float var4, float var5) {
      float[] var6 = new float[2];
      roomOf(var2, var6);
      float var7 = var6[1] - var6[0];
      h.i var8 = new h.i();
      var8.side = var2;
      var8.band = var3;
      var8.gx = (var6[0] + var6[1]) / 2.0F;
      var8.gy = var4;
      var8.emGui = Math.min(guiH * 0.072F * size() * var5, var7 * 0.9F / Math.max(0.5F, var0));
      var8.dark = 0.55F + 0.27F * stage.dark();
      return laneBox(var8, var0, var1) && box[1] >= guiH * 0.14F && box[3] <= guiH * 0.86F && free(box, 3.0F) ? var8 : null;
   }

   private static boolean laneBox(h.i var0, float var1, float var2) {
      float var3 = var1 * var0.emGui / 2.0F;
      box[0] = var0.gx - var3;
      box[1] = var0.gy - var2 * var0.emGui;
      box[2] = var0.gx + var3;
      box[3] = var0.gy;
      return true;
   }

   private static h.i ground(float var0, float var1, int var2, int var3, float var4) {
      h.t var5 = stage;
      if (var5 == null) {
         return null;
      } else {
         float[] var6 = new float[2];
         roomOf(var2, var6);
         float var7 = var6[1] - var6[0];
         float var8 = Math.min(mainH * 0.066F * size() * var4, var7 * pixels * 0.9F / Math.max(0.5F, var0));
         float var9 = var8 / pixels;
         float var10 = var0 * var9 / 2.0F;

         for (float var14 : WORLD_TRIES) {
            for (float var18 : ACROSS_TRIES) {
               float var19 = Math.clamp((var6[0] + var6[1]) / 2.0F + var18 * var7 * var2, var6[0] + var10, Math.max(var6[0] + var10, var6[1] - var10));
               float var20 = guiH * (WORLD_FEET[var3] + var14);
               box[0] = var19 - var10;
               box[1] = var20 - var1 * var9;
               box[2] = var19 + var10;
               box[3] = var20;
               if (!(box[1] < guiH * 0.3F) && !(box[3] > guiH * 0.95F) && free(box, 3.0F)) {
                  look(var19 / guiW * 2.0F - 1.0F, 1.0F - var20 / guiH * 2.0F);
                  float var21 = var5.trace(ray.x, ray.y, ray.z, 56.0F, hit);
                  if (!(var21 < 5.0F) && !(var21 > 56.0F) && hit[0] != 2) {
                     h.i var22 = new h.i();
                     var22.world = true;
                     var22.side = var2;
                     var22.band = var3;
                     var22.x = eye.x + ray.x * var21;
                     var22.y = eye.y + ray.y * var21;
                     var22.z = eye.z + ray.z * var21;
                     float var23 = ray.dot(forward) * var21;
                     var22.emPixels = var8;
                     var22.emBlocks = var8 * 2.0F * var23 * tanY / mainH;
                     float var24 = var0 * var22.emBlocks / 2.0F;
                     float var25 = Math.max(
                        var5.ground(var22.x - right.x * var24, var22.z - right.z * var24), var5.ground(var22.x + right.x * var24, var22.z + right.z * var24)
                     );
                     if (var25 > var22.y && var25 - var22.y < 1.1F) {
                        var22.y = var25;
                     }

                     var22.dark = var5.dark();
                     if (seen(var22, var0, var1, true) && worldBox(var22, var0, var1) && free(box, 2.0F)) {
                        return var22;
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   private static void look(float var0, float var1) {
      ray.set(forward).fma(var0 * tanX, right).fma(var1 * tanY, up).normalize();
   }

   private static boolean seen(h.i var0, float var1, float var2, boolean var3) {
      h.t var4 = stage;
      float var5 = var1 * var0.emBlocks / 2.0F;
      float var6 = var2 * var0.emBlocks;
      int var7 = 0;

      for (float[] var11 : LOOKS) {
         float var12 = var11[0] * var5;
         float var13 = var11[1] * var6;
         float var14 = var0.x + right.x * var12 + up.x * var13 - eye.x;
         float var15 = var0.y + right.y * var12 + up.y * var13 - eye.y;
         float var16 = var0.z + right.z * var12 + up.z * var13 - eye.z;
         float var17 = (float)Math.sqrt(var14 * var14 + var15 * var15 + var16 * var16);
         if (!(var17 < 0.001F)) {
            float var18 = var4.trace(var14 / var17, var15 / var17, var16 / var17, var17, hit);
            if (var18 < var17 - 0.35F) {
               var7++;
            }
         }
      }

      return var3 ? var7 == 0 : var7 <= LOOKS.length / 3;
   }

   private static boolean worldBox(h.i var0, float var1, float var2) {
      float var3 = var1 * var0.emBlocks / 2.0F;
      float var4 = var2 * var0.emBlocks;
      float var5 = Float.MAX_VALUE;
      float var6 = Float.MAX_VALUE;
      float var7 = -Float.MAX_VALUE;
      float var8 = -Float.MAX_VALUE;

      for (int var9 = 0; var9 < 4; var9++) {
         float var10 = (var9 & 1) == 0 ? -var3 : var3;
         float var11 = (var9 & 2) == 0 ? 0.0F : var4;
         corner.set(
            var0.x - eye.x + right.x * var10 + up.x * var11,
            var0.y - eye.y + right.y * var10 + up.y * var11,
            var0.z - eye.z + right.z * var10 + up.z * var11,
            1.0F
         );
         viewRel.transform(corner);
         if (corner.w <= 1.0E-4F) {
            return false;
         }

         float var12 = (corner.x / corner.w + 1.0F) / 2.0F * guiW;
         float var13 = (1.0F - corner.y / corner.w) / 2.0F * guiH;
         var5 = Math.min(var5, var12);
         var6 = Math.min(var6, var13);
         var7 = Math.max(var7, var12);
         var8 = Math.max(var8, var13);
      }

      box[0] = var5;
      box[1] = var6;
      box[2] = var7;
      box[3] = var8;
      return true;
   }

   private static boolean stays(h.i var0, float var1, float var2, float var3) {
      if (mode != h.x.NONE && var0.world == (mode == h.x.WORLD)) {
         boolean var4;
         if (var0.world) {
            var0.hiddenAt -= var3;
            if (var0.hiddenAt <= 0.0F) {
               var0.hiddenAt = 0.12F;
               var0.hidden = !seen(var0, var1, var2, false);
            }

            var4 = !var0.hidden && worldBox(var0, var1, var2) && box[0] >= 0.0F && box[2] <= guiW && box[3] <= guiH && free(box, 0.0F);
         } else {
            var4 = laneBox(var0, var1, var2) && inRoom(box) && free(box, 0.0F);
         }

         var0.lost = var4 ? Math.max(0.0F, var0.lost - var3) : var0.lost + var3;
         return var0.lost < 0.35F;
      } else {
         return false;
      }
   }

   private static void camera(h.t var0) {
      eye.set(var0.eye());
      right.set(var0.right());
      up.set(var0.up());
      forward.set(var0.forward());
      viewRel.set(var0.viewProj()).translate(eye.x, eye.y, eye.z);
      Matrix4fc var1 = var0.projection();
      tanX = 1.0F / Math.max(1.0E-4F, Math.abs(var1.m00()));
      tanY = 1.0F / Math.max(1.0E-4F, Math.abs(var1.m11()));
   }

   private static void line(dev.uwuclient.e.t.s<h.i> var0, double var1) {
      h.i var3 = (h.i)var0.spot;
      dev.uwuclient.e.t.y var4 = var0.item;
      look.dark = var3.dark;
      float var5 = 0.12F + var4.height / 2.0F;
      if (var3.world) {
         look.shade = 1.0F;
         dev.uwuclient.er.w var6 = standing(var3, var4.width * 64.0F, var4.height * 64.0F, var5 * var3.emBlocks);
         if (var6 != null) {
            y.draw(var6, var0, var1, lyrics.clock(), look);
            dev.uwuclient.er.t.get().flushSheet();
         }
      } else {
         look.shade = 0.8F;
         dev.uwuclient.er.w var7 = dev.uwuclient.er.t.get().menuCanvas();
         var7.push();
         var7.translate(var3.gx, var3.gy - var5 * var3.emGui);
         var7.scale(var3.emGui / 64.0F);
         y.draw(var7, var0, var1, lyrics.clock(), look);
         var7.pop();
      }
   }

   private static void word(d.q<h.i> var0) {
      h.i var1 = (h.i)var0.spot;
      look.dark = var1.dark;
      if (var1.world) {
         look.shade = 1.0F;
         dev.uwuclient.er.w var2 = standing(var1, var0.width(), y.standHeight(var0) * 64.0F, 0.0F);
         if (var2 != null) {
            y.stand(var2, var0, lyrics.clock(), look);
            dev.uwuclient.er.t.get().flushSheet();
         }
      } else {
         look.shade = 0.8F;
         dev.uwuclient.er.w var3 = dev.uwuclient.er.t.get().menuCanvas();
         var3.push();
         var3.translate(var1.gx, var1.gy);
         var3.scale(var1.emGui / 64.0F);
         y.stand(var3, var0, lyrics.clock(), look);
         var3.pop();
      }
   }

   private static dev.uwuclient.er.w standing(h.i var0, float var1, float var2, float var3) {
      h.t var4 = stage;
      if (var4 == null) {
         return null;
      } else {
         float var5 = var0.emBlocks / 64.0F;
         model.set(
            right.x * var5,
            right.y * var5,
            right.z * var5,
            0.0F,
            -up.x * var5,
            -up.y * var5,
            -up.z * var5,
            0.0F,
            -forward.x,
            -forward.y,
            -forward.z,
            0.0F,
            var0.x - eye.x + up.x * var3,
            var0.y - eye.y + up.y * var3,
            var0.z - eye.z + up.z * var3,
            1.0F
         );
         clipFromSheet.set(viewRel).mul(model);
         dev.uwuclient.er.t.m var6 = new dev.uwuclient.er.t.m(new Matrix4f(model), var0.y + 0.9F - eye.y);
         return dev.uwuclient.er.t.get().beginSheet(clipFromSheet, var1, var2, var0.emPixels / 64.0F, var4.projection(), 0.75F, null, var6, var4.depth());
      }
   }

   private static void shadow(h.i var0, float var1, float var2) {
      if (!(var2 <= 0.002F)) {
         look.dark = var0.dark;
         if (var0.world) {
            h.t var3 = stage;
            if (var3 == null) {
               return;
            }

            look.shade = 1.0F;
            float var4 = (float)Math.sqrt(forward.x * forward.x + forward.z * forward.z);
            float var5 = var4 > 1.0E-4F ? forward.x / var4 : 0.0F;
            float var6 = var4 > 1.0E-4F ? forward.z / var4 : 1.0F;
            float var7 = var0.emBlocks / 64.0F;
            model.set(
               -var6 * var7,
               0.0F,
               var5 * var7,
               0.0F,
               -var5 * var7,
               0.0F,
               -var6 * var7,
               0.0F,
               0.0F,
               1.0F,
               0.0F,
               0.0F,
               var0.x - eye.x,
               var0.y + 0.03F - eye.y,
               var0.z - eye.z,
               1.0F
            );
            clipFromSheet.set(viewRel).mul(model);
            dev.uwuclient.er.w var8 = dev.uwuclient.er.t.get()
               .beginSheet(clipFromSheet, var1, 64.0F, var0.emPixels / 64.0F, var3.projection(), 0.0F, null, null, var3.depth());
            y.shadow(var8, var1, var2, look);
            dev.uwuclient.er.t.get().flushSheet();
         } else {
            look.shade = 0.8F;
            dev.uwuclient.er.w var9 = dev.uwuclient.er.t.get().menuCanvas();
            float var10 = var0.emGui / 64.0F;
            var9.push();
            var9.translate(var0.gx, var0.gy);
            var9.scale(var10, var10 * 0.3F);
            y.shadow(var9, var1, var2, look);
            var9.pop();
         }
      }
   }

   private static float sq(float var0) {
      return var0 * var0;
   }

   public static void dev(String[] var0) {
      String var1 = var0.length > 1 ? var0[1] : "log";
      switch (var1) {
         case "places":
            devPlaces = var0.length < 3 || Boolean.parseBoolean(var0[2]);
            break;
         case "log":
            qo.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "Spotify dev: menu lyrics %s, room %.0f..%.0f and %.0f..%.0f of %.0f GUI, %d lines, %d words, %d placed, %d without a place, %.3f ms",
                     mode,
                     room[0],
                     room[1],
                     room[2],
                     room[3],
                     guiW,
                     lyrics.shown.size(),
                     trail.words.size(),
                     placed,
                     refused,
                     cpuMillis
                  )
               );
            break;
         default:
            qo.LOGGER.warn("Dev step spotify=menu: unknown action {}", var1);
      }
   }

   static final class i {
      boolean world;
      boolean words;
      int side;
      int band;
      float x;
      float y;
      float z;
      float emBlocks;
      float emPixels;
      float gx;
      float gy;
      float emGui;
      float dark;
      float lost;
      boolean hidden;
      float hiddenAt;
   }

   private static final class l implements d.l<h.i> {
      public h.i place(d.q<h.i> var1, List<d.q<h.i>> var2) {
         if (h.mode == h.x.NONE) {
            return null;
         } else {
            h.collectWritten();
            int var3 = h.mode == h.x.WORLD ? h.WORLD_FEET.length : 3;
            int var4 = var1.side < 0 ? 0 : 1;
            boolean var5 = var1.side > 0 && h.pairItem == var1.item && h.pairIndex == var1.index - 1;
            int var6 = var5 ? h.pairSlot : (h.lastSlot[var4] + 1) % var3;
            float var7 = var1.width() / 64.0F;
            float var8 = y.standHeight(var1);
            h.i var9 = null;

            for (int var10 = 0; var10 < 2 && var9 == null; var10++) {
               for (int var11 = 0; var11 < var3 && var9 == null; var11++) {
                  int var12 = (var6 + var11) % var3;
                  if (var10 != 0 || !h.taken(var2, var1.side, var12)) {
                     var9 = h.mode == h.x.WORLD ? h.ground(var7, var8, var1.side, var12, 1.0F) : h.lane(var7, var8, var1.side, var12, h.laneSlot(var12), 1.0F);
                  }
               }
            }

            if (var9 != null) {
               h.lastSlot[var4] = var9.band;
               if (var1.side < 0) {
                  h.pairItem = var1.item;
                  h.pairIndex = var1.index;
                  h.pairSlot = var9.band;
               }
            }

            return h.placed(var9, var7, var1.side, var6);
         }
      }

      @Override
      public boolean keeps(d.q<h.i> var1) {
         h.i var2 = (h.i)var1.spot;
         return var2 != null && h.stays(var2, var1.width() / 64.0F, y.standHeight(var1), h.frameDt);
      }
   }

   private static final class o implements dev.uwuclient.e.t.c<h.i> {
      public h.i place(dev.uwuclient.e.t.s<h.i> var1, List<dev.uwuclient.e.t.s<h.i>> var2) {
         var1.spelled = h.wordMode && var1.item.kind == dev.uwuclient.e.t.q.LINE;
         if (var1.spelled) {
            h.i var10 = new h.i();
            var10.words = true;
            return var10;
         } else if (h.mode == h.x.NONE) {
            return null;
         } else {
            int var3 = -1;
            int var4 = 0;
            if (var1.item.kind == dev.uwuclient.e.t.q.LINE) {
               h.i var5 = (h.i)var1.spot;
               if (var5 != null && var5.side != 0) {
                  var3 = var5.side;
                  var4 = var5.band;
               } else {
                  h.lineSide = -h.lineSide;
                  if (h.lineSide < 0) {
                     h.lineBand ^= 1;
                  }

                  var3 = h.lineSide;
                  var4 = h.lineBand;
               }
            }

            h.collectWritten();
            float var11 = var1.item.width;
            float var6 = 0.12F + var1.item.height;
            h.i var7 = null;

            for (int var8 = 0; var8 < 2 && var7 == null; var8++) {
               int var9 = (var4 + var8) % 2;
               var7 = h.mode == h.x.WORLD ? h.ground(var11, var6, var3, var9, 0.7F) : h.lane(var11, var6, var3, var9, h.guiH * h.LANE_FEET[var9], 0.7F);
            }

            return h.placed(var7, var11, var3, var4);
         }
      }

      @Override
      public boolean keeps(dev.uwuclient.e.t.s<h.i> var1, float var2) {
         h.i var3 = (h.i)var1.spot;
         if (var3 != null && var3.words) {
            return h.wordMode;
         } else if (var3 == null) {
            if (h.mode != h.x.NONE && !(h.lyrics.clock() < h.unplacedAt)) {
               h.unplacedAt = h.lyrics.clock() + 0.2F;
               return false;
            } else {
               return true;
            }
         } else {
            return h.stays(var3, var1.item.width, 0.12F + var1.item.height, var2);
         }
      }
   }

   public interface t {
      Matrix4fc viewProj();

      Matrix4fc projection();

      Vector3fc eye();

      Vector3fc right();

      Vector3fc up();

      Vector3fc forward();

      GpuTextureView depth();

      float trace(float var1, float var2, float var3, float var4, int[] var5);

      float ground(float var1, float var2);

      float dark();

      boolean settled();
   }

   private static enum x {
      NONE,
      WORLD,
      LANES;
   }
}
