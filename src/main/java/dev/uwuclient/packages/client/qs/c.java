package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.uwuclient.er.m.t;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.opt.EnumValues;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.stream.MemoryCacheImageInputStream;
import net.minecraft.class_12137;
import net.minecraft.class_156;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class c {
   public static final float H = 400.0F;
   private static final float BOOT = 3.1F;
   private static final float DOCK = 96.0F;
   private static final float PAD = 14.0F;
   private static final float GAP = 12.0F;
   private static final long MAP_NANOS = 350000000L;
   private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern(
      NativeModuleVault.literal(c.class, "9f1lpu8hwQ9Cjm5wkMqeoqfw/cWUaFu9P2Vy6VsGnUI5")
   );
   private static final u MAP = new u();
   private static c.a page = c.a.HOME;
   private static c.a previous = c.a.HOME;
   private static float pageMix = 1.0F;
   private static long bootAt;
   private static long lastFrame;
   private static t mark;
   private static t wordmark;
   private static GpuTexture mapTexture;
   private static GpuTexture artTexture;
   private static GpuTextureView mapView;
   private static GpuTextureView artView;
   private static ByteBuffer mapBytes;
   private static ByteBuffer artBytes;
   private static long nextMap;
   private static double mapOffsetX;
   private static double mapOffsetZ;
   private static int mapStep = 2;
   private static BufferedImage cover;
   private static long coverTrack = Long.MIN_VALUE;
   private static byte[] coverData;
   private static CompletableFuture<BufferedImage> decoding;
   private static CompletableFuture<u.q> mapJob;
   private static boolean artDirty;
   private static boolean artReady;
   private static final Matrix4f clipFromSheet = new Matrix4f();
   private static final Matrix4f model = new Matrix4f();
   private static float hoverU = -1.0F;
   private static float hoverV = -1.0F;
   private static boolean bootPending;

   private c() {
   }

   public static void boot() {
      bootPending = true;
      page = previous = c.a.HOME;
      pageMix = 1.0F;
   }

   private static float bootTime() {
      return bootAt == 0L ? 99.0F : (float)(System.nanoTime() - bootAt) / 1.0E9F;
   }

   public static void hover(float[] var0) {
      hoverU = var0 == null ? -1.0F : var0[0];
      hoverV = var0 == null ? -1.0F : var0[1];
   }

   public static void render(Matrix4f var0, Matrix4f var1, Matrix4f var2) {
      class_310 var3 = class_310.method_1551();
      dev.uwuclient.qs.t.r var4 = xk.spec();
      dev.uwuclient.qs.t.f var5 = var4.screen();
      if (var5 != null && n.cockpitActive() && !(xk.boarding(n.partialTick()) < 0.6F)) {
         float var6 = var5.width() / var5.height();
         float var7 = 400.0F * var6;
         Vector3f var8 = var5.right();
         Vector3f var9 = var5.down();
         Vector3f var10 = var5.normal();
         Vector3f var11 = var5.topLeft();
         float var12 = var5.width() / var7;
         float var13 = var5.height() / 400.0F;
         model.set(var2)
            .mul(
               new Matrix4f(
                  var8.x * var12,
                  var8.y * var12,
                  var8.z * var12,
                  0.0F,
                  var9.x * var13,
                  var9.y * var13,
                  var9.z * var13,
                  0.0F,
                  var10.x,
                  var10.y,
                  var10.z,
                  0.0F,
                  var11.x + var10.x * 0.002F,
                  var11.y + var10.y * 0.002F,
                  var11.z + var10.z * 0.002F,
                  1.0F
               )
            );
         clipFromSheet.set(var1).mul(var0).mul(model);
         float var14 = pixelsPerUnit(clipFromSheet, var7, var3.method_1522().field_1482, var3.method_1522().field_1481);
         if (!(var14 <= 0.0F)) {
            long var15 = System.nanoTime();
            if (bootPending) {
               bootPending = false;
               bootAt = var15;
            }

            float var17 = lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var15 - lastFrame) / 1.0E9F);
            lastFrame = var15;
            pageMix = Math.min(1.0F, pageMix + var17 / 0.28F);
            dev.uwuclient.e.i.m var18 = dev.uwuclient.e.i.m.get();
            var18.keepAlive(false);
            dev.uwuclient.e.i.f var19 = spotifyState();
            updateCover(var19, var18.artwork());
            if (page == c.a.HOME || page == c.a.MAP) {
               updateMap(var3, var15);
            }

            uploadArt();
            dev.uwuclient.er.w var20 = dev.uwuclient.er.t.get().beginSheet(clipFromSheet, var7, 400.0F, var14, var1, 0.0F);
            if (var4.kind() != dev.uwuclient.qs.t.j.CAR) {
               arm(var20, var7, var5, var4.kind() == dev.uwuclient.qs.t.j.MOTORBIKE ? 0.05F : 0.13F);
            }

            var20.pushClip(0.0F, 0.0F, var7, 400.0F, 24.0F);
            float var21 = bootTime();
            wallpaper(var20, var7, var4, var21);
            if (var21 < 3.1F) {
               bootScreen(var20, var7, var4, var21);
               if (var21 > 2.5F) {
                  var20.pushAlpha((var21 - 2.5F) / 0.6F);
                  desktop(var20, var7, var4, var19, var18, var15, var21);
                  var20.popAlpha();
               }
            } else {
               desktop(var20, var7, var4, var19, var18, var15, var21);
            }

            var20.popClip();
            var20.roundRectOutlineGradient(0.5F, 0.5F, var7 - 1.0F, 399.0F, 24.0F, 1.4F, 90.0F, 1090519039, 285212671);
            dev.uwuclient.er.t.get().flushSheet();
         }
      }
   }

   private static void arm(dev.uwuclient.er.w var0, float var1, dev.uwuclient.qs.t.f var2, float var3) {
      float var4 = 400.0F / var2.height();
      float var5 = var1 / 2.0F;
      float var6 = 0.013F * var4;
      float var7 = var3 * var4;
      var0.roundRectGradient(var5 - var6 / 2.0F, 400.0F - 0.03F * var4, var6, var7 + 0.03F * var4, var6 / 2.0F, 0.0F, -13882317, -16053490);
      var0.roundRectGradient(var5 - 0.05F * var4, 400.0F - 0.012F * var4, 0.1F * var4, 0.02F * var4, 0.009F * var4, 90.0F, -14935007, -16053490);
   }

   private static float pixelsPerUnit(Matrix4f var0, float var1, int var2, int var3) {
      Vector4f var4 = var0.transform(new Vector4f(var1 / 2.0F, 160.0F, 0.0F, 1.0F));
      Vector4f var5 = var0.transform(new Vector4f(var1 / 2.0F, 240.0F, 0.0F, 1.0F));
      if (!(var4.w <= 0.01F) && !(var5.w <= 0.01F)) {
         float var6 = (var4.x / var4.w - var5.x / var5.w) * var2 * 0.5F;
         float var7 = (var4.y / var4.w - var5.y / var5.w) * var3 * 0.5F;
         return Math.max(0.25F, (float)Math.hypot(var6, var7) / 80.0F);
      } else {
         return 0.0F;
      }
   }

   private static void wallpaper(dev.uwuclient.er.w var0, float var1, dev.uwuclient.qs.t.r var2, float var3) {
      var0.roundRectGradient(
         0.0F, 0.0F, var1, 400.0F, 0.0F, 135.0F, dev.uwuclient.packages.client.e7.x.tint(-15265998), dev.uwuclient.packages.client.e7.x.tint(-16382451)
      );
      float var4 = (float)Math.sin(var3 * 0.22F);
      var0.glowCircle(
         var1 * 0.72F + var4 * 40.0F, 376.0F, var1 * 0.22F, 190.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.packages.client.e7.x.tint(-8630785), 0.42F)
      );
      var0.glowCircle(
         var1 * 0.18F - var4 * 30.0F, 32.0F, var1 * 0.18F, 160.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.packages.client.e7.x.tint(-3069451), 0.26F)
      );
      var0.glowCircle(var1 * 0.96F, 48.0F, var1 * 0.12F, 120.0F, dev.uwuclient.er.v.withAlpha(-13912321, 0.16F));
   }

   private static float ease(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
   }

   private static void ensureBrand() {
      if (mark == null) {
         try {
            mark = t.load("textures/brand/mark.png");
            wordmark = t.load("textures/brand/wordmark.png");
         } catch (RuntimeException var1) {
         }
      }
   }

   private static void bootScreen(dev.uwuclient.er.w var0, float var1, dev.uwuclient.qs.t.r var2, float var3) {
      ensureBrand();
      float var4 = ease(var3 / 0.45F);
      float var5 = 1.0F - Math.clamp((var3 - 2.55F) / 0.55F, 0.0F, 1.0F);
      var0.pushAlpha(var4 * var5);
      float var6 = var1 / 2.0F;
      float var7 = 170.0F;
      float var8 = ease((var3 - 0.15F) / 0.8F);
      float var9 = 118.0F * (0.84F + 0.16F * var8);
      float var10 = 0.5F + 0.5F * (float)Math.sin(var3 * 3.4F);
      var0.glowCircle(
         var6,
         var7,
         56.0F + var10 * 6.0F,
         90.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.MAGENTA), 0.34F * var8)
      );
      if (mark != null) {
         var0.pushAlpha(var8);
         var0.image(mark, var6 - var9 / 2.0F, var7 - var9 / 2.0F, var9, var9);
         var0.popAlpha();
      }

      float var11 = ease((var3 - 0.75F) / 0.6F);
      if (wordmark != null && var11 > 0.0F) {
         float var12 = 30.0F;
         float var13 = var12 * wordmark.aspect();
         var0.pushAlpha(var11);
         var0.image(wordmark, var6 - var13 / 2.0F, var7 + 74.0F + (1.0F - var11) * 10.0F, var13, var12);
         var0.popAlpha();
      }

      float var16 = Math.clamp((var3 - 1.0F) / 1.5F, 0.0F, 1.0F);
      float var17 = Math.min(280.0F, var1 * 0.36F);
      float var14 = 346.0F;
      var0.roundRect(var6 - var17 / 2.0F, var14, var17, 5.0F, 2.5F, 620756991);
      if (var16 > 0.0F) {
         var0.roundRectGradient(
            var6 - var17 / 2.0F,
            var14,
            Math.max(5.0F, var17 * ease(var16)),
            5.0F,
            2.5F,
            0.0F,
            dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.VIOLET),
            dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.PINK)
         );
      }

      float var15 = ease((var3 - 1.25F) / 0.6F);
      var0.pushAlpha(var15);
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var2.name(),
         var6,
         var14 - 26.0F,
         26.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT, 0.92F),
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.popAlpha();
      var0.popAlpha();
   }

   private static void desktop(
      dev.uwuclient.er.w var0, float var1, dev.uwuclient.qs.t.r var2, dev.uwuclient.e.i.f var3, dev.uwuclient.e.i.m var4, long var5, float var7
   ) {
      boolean var8 = var1 < 640.0F;
      float var9 = var8 ? 0.0F : 96.0F;
      float var10 = var9 + (var8 ? 14.0F : 0.0F);
      float var11 = 14.0F;
      float var12 = var1 - var10 - 14.0F;
      float var13 = 372.0F;
      float var14 = ease((var7 - 2.75F) / 0.55F);
      c.h var15 = c.h.of(var3, var4, var5, cover);
      if (!var8) {
         panel(var0, 11.2F, 14.0F, 80.6F, var13, 26.0F);
      }

      if (var8) {
         panel(var0, var10, var11, var12, var13, 22.0F);
         compact(var0, var10, var11, var12, var13, var2, var15);
      } else {
         c.a var16 = page;
         c.b[] var17 = layout(var16, var10, var11, var12, var13);

         for (c.b var21 : var17) {
            panel(var0, var21.x, var21.y + (1.0F - var14) * 18.0F, var21.w, var21.h, 22.0F);
         }

         dockContent(var0, var2);
         var0.pushAlpha(pageMix);
         float var22 = (1.0F - ease(pageMix)) * 10.0F;
         var0.push();
         var0.translate(0.0F, var22 + (1.0F - var14) * 18.0F);
         switch (var16) {
            case MAP:
               map(var0, var17[0], true);
               break;
            case MUSIC:
               music(var0, var17[0], var15, true);
               break;
            case DRIVE:
               drive(var0, var17[0], var17[1], var2);
               break;
            default:
               map(var0, var17[0], false);
               music(var0, var17[1], var15, false);
               vehicleCard(var0, var17[2], var2);
         }

         var0.pop();
         var0.popAlpha();
      }
   }

   private static c.b[] layout(c.a var0, float var1, float var2, float var3, float var4) {
      switch (var0) {
         case MAP:
         case MUSIC:
            return new c.b[]{new c.b(var1, var2, var3, var4)};
         case DRIVE:
            float var8 = var3 * 0.62F;
            return new c.b[]{new c.b(var1, var2, var8, var4), new c.b(var1 + var8 + 12.0F, var2, var3 - var8 - 12.0F, var4)};
         default:
            float var5 = var3 * 0.54F;
            float var6 = var3 - var5 - 12.0F;
            float var7 = var4 * 0.62F;
            return new c.b[]{
               new c.b(var1, var2, var5, var4),
               new c.b(var1 + var5 + 12.0F, var2, var6, var7),
               new c.b(var1 + var5 + 12.0F, var2 + var7 + 12.0F, var6, var4 - var7 - 12.0F)
            };
      }
   }

   private static void panel(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5) {
      var0.glass(var1, var2, var3, var4, var5, dev.uwuclient.er.v.withAlpha(dev.uwuclient.packages.client.e7.x.tint(-15857124), 0.46F), 1.0F, 1.3F, 0.012F);
      var0.roundRectCorners(var1, var2, var3, var4, var5, 352321535, 150994943, 0, 0);
      var0.roundRectOutlineGradient(var1, var2, var3, var4, var5, 1.2F, 90.0F, 956301311, 234881023);
   }

   private static void dockContent(dev.uwuclient.er.w var0, dev.uwuclient.qs.t.r var1) {
      float var2 = 51.5F;
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         LocalTime.now().format(CLOCK),
         var2,
         48.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      String[] var3 = new String[]{"house", "map", "music", "gauge"};
      c.a[] var4 = (c.a[])((c.a[])EnumValues.values(c.a.class));

      for (int var5 = 0; var5 < 4; var5++) {
         float var6 = iconY(var5);
         boolean var7 = page == var4[var5];
         boolean var8 = hoverOnDock(var5);
         if (var7) {
            var0.glowCircle(var2, var6, 22.0F, 26.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.MAGENTA), 0.28F));
            var0.roundRectGradient(
               var2 - 28.0F,
               var6 - 28.0F,
               56.0F,
               56.0F,
               18.0F,
               135.0F,
               dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.INDIGO),
               dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.MAGENTA)
            );
         } else if (var8) {
            var0.roundRect(var2 - 28.0F, var6 - 28.0F, 56.0F, 56.0F, 18.0F, 587202559);
         }

         var0.icon(var3[var5], var2, var6, 30.0F, var7 ? -1 : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var8 ? 1.0F : 0.0F));
      }
   }

   private static float iconY(int var0) {
      return 104 + var0 * 72;
   }

   private static boolean hoverOnDock(int var0) {
      float var1 = hoverV * 400.0F;
      float var2 = hoverU;
      return hoverU >= 0.0F && hoverU * sheetWidth() < 96.0F && Math.abs(var1 - iconY(var0)) < 34.0F;
   }

   private static float sheetWidth() {
      dev.uwuclient.qs.t.f var0 = xk.spec().screen();
      return var0 == null ? 960.0F : 400.0F * var0.width() / var0.height();
   }

   private static void map(dev.uwuclient.er.w var0, c.b var1, boolean var2) {
      float var3 = 6.0F;
      float var4 = var1.x + var3;
      float var5 = var1.y + var3;
      float var6 = var1.w - var3 * 2.0F;
      float var7 = var1.h - var3 * 2.0F;
      if (mapView != null) {
         float var8 = Math.max(var6 / 160.0F, var7 / 112.0F);
         float var9 = var6 / var8 / 160.0F;
         float var10 = var7 / var8 / 112.0F;
         float var11 = 0.5F + (float)mapOffsetX / 160.0F;
         float var12 = 0.5F + (float)mapOffsetZ / 112.0F;
         class_12137 var13 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         var0.image(
            mapView, var13, false, var4, var5, var6, var7, var11 - var9 / 2.0F, var12 - var10 / 2.0F, var11 + var9 / 2.0F, var12 + var10 / 2.0F, 17.0F, -1
         );
      } else {
         var0.roundRect(var4, var5, var6, var7, 17.0F, 872415231);
      }

      var0.roundRectCorners(var4, var5, var6, var7, 17.0F, 335939092, 335939092, 1879442964, 1879442964);
      float var17 = var4 + var6 / 2.0F;
      float var18 = var5 + var7 / 2.0F;
      float var19 = xk.yaw(n.partialTick());
      var0.glowCircle(var17, var18, 14.0F, 30.0F, 1428917503);
      var0.circle(var17, var18, 15.0F, -1);
      var0.circle(var17, var18, 12.5F, -16087809);
      arrow(var0, var17, var18, 8.5F, var19 + 180.0F);
      class_310 var20 = class_310.method_1551();
      class_243 var21 = xk.renderPosition(1.0F);
      chip(var0, var4 + 12.0F, var5 + var7 - 52.0F, 186.0F, 40.0F, 14.0F);
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         Math.round(var21.field_1352) + "  ·  " + Math.round(var21.field_1350),
         var4 + 12.0F + 93.0F,
         var5 + var7 - 32.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      chip(var0, var4 + var6 - 54.0F, var5 + 12.0F, 42.0F, 42.0F, 21.0F);
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         dev.uwuclient.packages.client.o2.f.russian() ? "С" : "N",
         var4 + var6 - 33.0F,
         var5 + 33.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var2) {
         chip(var0, var4 + var6 - 62.0F, var5 + var7 / 2.0F - 62.0F, 50.0F, 124.0F, 18.0F);
         var0.icon("plus", var4 + var6 - 37.0F, var5 + var7 / 2.0F - 30.0F, 26.0F, dev.uwuclient.e7.w.TEXT);
         var0.roundRect(var4 + var6 - 54.0F, var5 + var7 / 2.0F - 1.0F, 34.0F, 1.5F, 0.7F, 1090519039);
         var0.icon("minus", var4 + var6 - 37.0F, var5 + var7 / 2.0F + 30.0F, 26.0F, dev.uwuclient.e7.w.TEXT);
         String var22 = var20.field_1687 == null ? "" : var20.field_1687.method_27983().method_29177().method_12832();

         String var14 = dev.uwuclient.packages.client.o2.f.tr(switch (var22) {
            case "overworld" -> "Overworld";
            case "the_nether" -> "Nether";
            case "the_end" -> "The End";
            default -> var22.replace('_', ' ');
         });
         float var15 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var14, 26.0F) + 34.0F;
         chip(var0, var4 + 12.0F, var5 + 12.0F, var15, 42.0F, 15.0F);
         var0.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var14,
            var4 + 12.0F + var15 / 2.0F,
            var5 + 33.0F,
            26.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private static void arrow(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4) {
      double var5 = Math.toRadians(var4);
      float var7 = (float)Math.sin(var5);
      float var8 = (float)Math.cos(var5);
      float var9 = var1 + var7 * var3;
      float var10 = var2 - var8 * var3;
      float var11 = var1 + (-var7 * var3 * 0.75F - var8 * var3 * 0.69F);
      float var12 = var2 + (var8 * var3 * 0.75F - var7 * var3 * 0.69F);
      float var13 = var1 + (-var7 * var3 * 0.75F + var8 * var3 * 0.69F);
      float var14 = var2 + (var8 * var3 * 0.75F + var7 * var3 * 0.69F);
      float var15 = var1 - var7 * var3 * 0.3F;
      float var16 = var2 + var8 * var3 * 0.3F;
      var0.triangle(var9, var10, var13, var14, var15, var16, -1, -1, -1);
      var0.triangle(var9, var10, var15, var16, var11, var12, -1, -1, -1);
   }

   private static void chip(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5) {
      var0.roundRect(var1, var2, var3, var4, var5, -1207236074);
      var0.roundRectOutline(var1, var2, var3, var4, var5, 1.0F, 587202559);
   }

   private static void music(dev.uwuclient.er.w var0, c.b var1, c.h var2, boolean var3) {
      float var4 = var1.x + 18.0F;
      float var5 = var1.y + 16.0F;
      float var6 = var1.w - 36.0F;
      float var7 = var1.h - 32.0F;
      if (!var2.present()) {
         float var12 = var1.x + var1.w / 2.0F;
         spotify(var0, var12, var1.y + var1.h * 0.3F, 26.0F);
         var0.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "Spotify",
            var12,
            var1.y + var1.h * 0.3F + 48.0F,
            30.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var0.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            dev.uwuclient.packages.client.o2.f.tr(var2.idle()),
            var12,
            var1.y + var1.h * 0.3F + 84.0F,
            25.0F,
            var6,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         float var8 = var3 ? Math.min(var7, 220.0F) : 78.0F;
         art(var0, var4, var5, var8);
         float var9 = var4 + var8 + 18.0F;
         float var10 = var6 - var8 - 18.0F;
         float var11 = var3 ? 42.0F : 30.0F;
         spotify(var0, var9 + 11.0F, var5 + 13.0F, 11.0F);
         var0.text(
            dev.uwuclient.er.o.y.MEDIUM,
            dev.uwuclient.packages.client.o2.f.tr(var2.playing() ? "Now playing" : "Paused"),
            var9 + 30.0F,
            var5 + 14.0F,
            25.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var3) {
            var0.textEllipsized(
               dev.uwuclient.er.o.y.BOLD,
               var2.title(),
               var9,
               var5 + 74.0F,
               var11,
               var10,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var0.textEllipsized(
               dev.uwuclient.er.o.y.MEDIUM,
               var2.artist(),
               var9,
               var5 + 122.0F,
               28.0F,
               var10,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            progress(var0, var9, var5 + 166.0F, var10, var2);
            controls(var0, var9 + var10 / 2.0F, var5 + var7 - 40.0F, var2, 94.0F);
         } else {
            var0.textEllipsized(
               dev.uwuclient.er.o.y.BOLD,
               var2.title(),
               var9,
               var5 + 50.0F,
               var11,
               var10,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var0.textEllipsized(
               dev.uwuclient.er.o.y.MEDIUM,
               var2.artist(),
               var4,
               var5 + var8 + 24.0F,
               26.0F,
               var6,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            controls(var0, var1.x + var1.w / 2.0F, var1.y + var1.h - 44.0F, var2, 74.0F);
         }
      }
   }

   private static void progress(dev.uwuclient.er.w var0, float var1, float var2, float var3, c.h var4) {
      var0.roundRect(var1, var2, var3, 7.0F, 3.5F, 822083583);
      float var5 = var4.durationMs() > 0L ? Math.clamp((float)var4.positionMs() / (float)var4.durationMs(), 0.0F, 1.0F) : 0.0F;
      if (var5 > 0.0F) {
         var0.roundRectGradient(var1, var2, Math.max(7.0F, var3 * var5), 7.0F, 3.5F, 0.0F, -1, dev.uwuclient.packages.client.e7.x.tint(-1849089));
      }

      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         duration(var4.positionMs()),
         var1,
         var2 + 28.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var4.durationMs() > 0L ? duration(var4.durationMs()) : dev.uwuclient.packages.client.o2.f.tr("LIVE"),
         var1 + var3,
         var2 + 28.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private static void controls(dev.uwuclient.er.w var0, float var1, float var2, c.h var3, float var4) {
      var0.circle(var1, var2, 34.0F, dev.uwuclient.er.v.withAlpha(-1, 0.92F));
      var0.icon(var3.playing() ? "pause" : "play", var1, var2, 30.0F, -15593952);
      var0.icon("skip-back", var1 - var4, var2, 34.0F, var3.previous() ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3);
      var0.icon("skip-forward", var1 + var4, var2, 34.0F, var3.next() ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3);
   }

   private static void art(dev.uwuclient.er.w var0, float var1, float var2, float var3) {
      if (artView != null && artReady) {
         var0.image(artView, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), false, var1, var2, var3, var3, 0.0F, 0.0F, 1.0F, 1.0F, 14.0F, -1);
      } else {
         var0.roundRectGradient(
            var1, var2, var3, var3, 14.0F, 135.0F, dev.uwuclient.packages.client.e7.x.tint(-13359012), dev.uwuclient.packages.client.e7.x.tint(-15586252)
         );
         spotify(var0, var1 + var3 / 2.0F, var2 + var3 / 2.0F, var3 * 0.26F);
      }

      var0.roundRectOutline(var1, var2, var3, var3, 14.0F, 1.0F, 654311423);
   }

   private static void spotify(dev.uwuclient.er.w var0, float var1, float var2, float var3) {
      var0.circle(var1, var2, var3, -14756000);

      for (int var4 = 0; var4 < 3; var4++) {
         float var5 = var3 * (0.72F - var4 * 0.12F);
         var0.arc(var1, var2 + var3 * (0.52F + var4 * 0.22F) * 0.9F - var5 * 0.1F, var5 * 1.15F, var3 * 0.13F, 225.0F, 90.0F, -16118772);
      }
   }

   private static void vehicleCard(dev.uwuclient.er.w var0, c.b var1, dev.uwuclient.qs.t.r var2) {
      float var3 = var1.y + var1.h / 2.0F;
      float var4 = xk.speedKmh(n.partialTick());
      var0.text(
         dev.uwuclient.er.o.y.BOLD,
         Integer.toString(Math.round(var4)),
         var1.x + 20.0F,
         var3 - 4.0F,
         56.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var5 = var0.textWidth(dev.uwuclient.er.o.y.BOLD, Integer.toString(Math.round(var4)), 56.0F);
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "km/h",
         var1.x + 20.0F + var5 + 8.0F,
         var3 + 10.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      String var6 = gearName();
      float var7 = var1.x + var1.w - 46.0F;
      var0.roundRectGradient(
         var7 - 28.0F,
         var3 - 28.0F,
         56.0F,
         56.0F,
         16.0F,
         135.0F,
         dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.INDIGO),
         dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.MAGENTA)
      );
      var0.text(dev.uwuclient.er.o.y.BOLD, var6, var7, var3, 34.0F, -1, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
   }

   private static String gearName() {
      int var0 = xk.dashboardGear();
      return var0 < 0 ? "R" : (var0 == 0 ? "N" : Integer.toString(var0));
   }

   private static void drive(dev.uwuclient.er.w var0, c.b var1, c.b var2, dev.uwuclient.qs.t.r var3) {
      float var4 = n.partialTick();
      float var5 = var1.x + var1.w / 2.0F;
      float var6 = var1.y + var1.h * 0.56F;
      float var7 = Math.min(var1.w, var1.h) * 0.36F;
      float var8 = xk.rpm(var4);
      var0.arc(var5, var6, var7, 13.0F, 135.0F, 270.0F, 536870911);
      if (var8 > 0.005F) {
         var0.arc(
            var5,
            var6,
            var7,
            13.0F,
            135.0F,
            270.0F * var8,
            dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.VIOLET),
            dev.uwuclient.packages.client.e7.x.tint(dev.uwuclient.e7.w.PINK),
            true
         );
      }

      float var9 = xk.speedKmh(var4);
      var0.text(
         dev.uwuclient.er.o.y.BOLD,
         Integer.toString(Math.round(var9)),
         var5,
         var6 - 8.0F,
         78.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM, "km/h", var5, var6 + 44.0F, 26.0F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
      );
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var3.name(),
         var1.x + 22.0F,
         var1.y + 34.0F,
         28.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var10 = var2.x + 18.0F;
      float var11 = var2.y + 18.0F;
      float var12 = var2.w - 36.0F;
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         dev.uwuclient.packages.client.o2.f.tr("Gear"),
         var10,
         var11 + 12.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.text(
         dev.uwuclient.er.o.y.BOLD,
         gearName(),
         var10 + var12,
         var11 + 12.0F,
         34.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      bar(var0, var10, var11 + 62.0F, var12, "Throttle", xk.throttle(var4), dev.uwuclient.e7.w.MAGENTA);
      bar(var0, var10, var11 + 128.0F, var12, "Brake", xk.brake(var4), -42406);
      float var13 = xk.yaw(var4);
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         dev.uwuclient.packages.client.o2.f.tr("Heading"),
         var10,
         var11 + 212.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.text(
         dev.uwuclient.er.o.y.BOLD,
         c.h.heading(var13),
         var10 + var12,
         var11 + 212.0F,
         34.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         dev.uwuclient.packages.client.o2.f.tr("Lights"),
         var10,
         var11 + 268.0F,
         25.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         dev.uwuclient.packages.client.o2.f.tr(s.headlights() > 0.5F ? "On" : "Auto"),
         var10 + var12,
         var11 + 268.0F,
         28.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private static void bar(dev.uwuclient.er.w var0, float var1, float var2, float var3, String var4, float var5, int var6) {
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         dev.uwuclient.packages.client.o2.f.tr(var4),
         var1,
         var2,
         25.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.roundRect(var1, var2 + 22.0F, var3, 8.0F, 4.0F, 620756991);
      if (var5 > 0.01F) {
         var0.roundRect(var1, var2 + 22.0F, Math.max(8.0F, var3 * var5), 8.0F, 4.0F, dev.uwuclient.packages.client.e7.x.tint(var6));
      }
   }

   private static void compact(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, dev.uwuclient.qs.t.r var5, c.h var6) {
      float var7 = xk.speedKmh(n.partialTick());
      float var8 = var1 + var3 / 2.0F;
      var0.text(
         dev.uwuclient.er.o.y.BOLD,
         Integer.toString(Math.round(var7)),
         var8,
         var2 + var4 * 0.36F,
         110.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "km/h",
         var8,
         var2 + var4 * 0.36F + 72.0F,
         30.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var6.present()) {
         var0.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var6.title(),
            var8,
            var2 + var4 - 42.0F,
            30.0F,
            var3 - 40.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         var0.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            LocalTime.now().format(CLOCK),
            var8,
            var2 + var4 - 42.0F,
            32.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   public static boolean click(float var0, float var1) {
      if (bootTime() < 2.6999998F) {
         return false;
      } else {
         float var2 = sheetWidth();
         float var3 = var0 * var2;
         float var4 = var1 * 400.0F;
         dev.uwuclient.e.i.f var5 = spotifyState();
         boolean var6 = var5 != null && !var5.title().isBlank();
         if (var2 < 640.0F) {
            return control(var5, var6);
         } else if (var3 < 96.0F) {
            for (int var18 = 0; var18 < 4; var18++) {
               if (Math.abs(var4 - iconY(var18)) < 36.0F) {
                  go(((c.a[])EnumValues.values(c.a.class))[var18]);
                  return true;
               }
            }

            return false;
         } else {
            float var7 = 96.0F;
            float var8 = 14.0F;
            float var9 = var2 - 96.0F - 14.0F;
            float var10 = 372.0F;
            c.b[] var11 = layout(page, var7, var8, var9, var10);
            switch (page) {
               case HOME:
                  if (var11[0].has(var3, var4)) {
                     go(c.a.MAP);
                     return true;
                  }

                  if (var11[1].has(var3, var4)) {
                     if (!var6) {
                        return openSpotify();
                     }

                     float var20 = var11[1].y + var11[1].h - 44.0F;
                     float var21 = var11[1].x + var11[1].w / 2.0F;
                     if (Math.abs(var4 - var20) < 42.0F && media(var3, var21, 74.0F, var5)) {
                        return true;
                     }

                     go(c.a.MUSIC);
                     return true;
                  }

                  if (var11[2].has(var3, var4)) {
                     go(c.a.DRIVE);
                     return true;
                  }
                  break;
               case MAP:
                  c.b var19 = var11[0];
                  if (var3 > var19.x + var19.w - 78.0F && Math.abs(var4 - (var19.y + var19.h / 2.0F)) < 66.0F) {
                     MAP.zoom(var4 < var19.y + var19.h / 2.0F);
                     nextMap = 0L;
                     return true;
                  }
                  break;
               case MUSIC:
                  if (!var6) {
                     return openSpotify();
                  }

                  c.b var12 = var11[0];
                  float var13 = Math.min(var12.h - 32.0F, 220.0F);
                  float var14 = var12.x + 18.0F + var13 + 18.0F;
                  float var15 = var12.w - 36.0F - var13 - 18.0F;
                  float var16 = var12.y + 16.0F + (var12.h - 32.0F) - 40.0F;
                  float var17 = var14 + var15 / 2.0F;
                  if (Math.abs(var4 - var16) < 42.0F) {
                     return media(var3, var17, 94.0F, var5);
                  }
            }

            return false;
         }
      }
   }

   private static boolean control(dev.uwuclient.e.i.f var0, boolean var1) {
      if (var1 && var0.can(128)) {
         dev.uwuclient.e.i.m.get().send(new dev.uwuclient.e.i.i.c());
         return true;
      } else {
         return false;
      }
   }

   private static boolean media(float var0, float var1, float var2, dev.uwuclient.e.i.f var3) {
      if (var3 == null) {
         return false;
      } else {
         dev.uwuclient.e.i.m var4 = dev.uwuclient.e.i.m.get();
         if (!(Math.abs(var0 - var1) < 42.0F)) {
            if (Math.abs(var0 - (var1 - var2)) < 40.0F && var3.can(8)) {
               var4.send(new dev.uwuclient.e.i.i.p());
               return true;
            } else if (Math.abs(var0 - (var1 + var2)) < 40.0F && var3.can(4)) {
               var4.send(new dev.uwuclient.e.i.i.e());
               return true;
            } else {
               return false;
            }
         } else {
            if (var3.can(128)) {
               var4.send(new dev.uwuclient.e.i.i.c());
            } else if (var3.playing() && var3.can(2)) {
               var4.send(new dev.uwuclient.e.i.i.o());
            } else if (!var3.playing() && var3.can(1)) {
               var4.send(new dev.uwuclient.e.i.i.w());
            }

            return true;
         }
      }
   }

   private static boolean openSpotify() {
      class_156.method_668().method_670("spotify:");
      return true;
   }

   public static void devPage(String var0) {
      go(c.a.valueOf(var0.toUpperCase(Locale.ROOT)));
   }

   private static void go(c.a var0) {
      if (var0 != page) {
         previous = page;
         page = var0;
         pageMix = 0.0F;
      }
   }

   private static dev.uwuclient.e.i.f spotifyState() {
      dev.uwuclient.e.i.f var0 = dev.uwuclient.e.i.m.get().state();
      return var0 != null && var0.app().toLowerCase(Locale.ROOT).contains("spotify") ? var0 : null;
   }

   private static void updateMap(class_310 var0, long var1) {
      if (mapJob != null && mapJob.isDone()) {
         u.q var3 = null;

         try {
            var3 = mapJob.join();
         } catch (RuntimeException var5) {
         }

         mapJob = null;
         if (var3 != null) {
            showMap(var3);
         }
      }

      if (mapJob == null && var1 >= nextMap && var0.field_1687 != null) {
         nextMap = var1 + 350000000L;
         class_243 var6 = xk.renderPosition(1.0F);
         class_638 var4 = var0.field_1687;
         mapJob = CompletableFuture.supplyAsync(() -> MAP.update(var4, var6.field_1352, var6.field_1350, var1));
      }
   }

   private static void showMap(u.q var0) {
      mapOffsetX = var0.offsetX();
      mapOffsetZ = var0.offsetZ();
      mapStep = var0.step();
      BufferedImage var1 = var0.image();
      int var2 = var1.getWidth();
      int var3 = var1.getHeight();
      GpuDevice var4 = RenderSystem.getDevice();
      if (mapTexture == null) {
         mapTexture = var4.createTexture(() -> "uwu client screen map", 5, TextureFormat.RGBA8, var2, var3, 1, 1);
         mapView = var4.createTextureView(mapTexture);
         mapBytes = MemoryUtil.memAlloc(var2 * var3 * 4);
      }

      mapBytes.clear();

      for (int var5 = 0; var5 < var3; var5++) {
         for (int var6 = 0; var6 < var2; var6++) {
            int var7 = var1.getRGB(var6, var5);
            mapBytes.put((byte)(var7 >> 16)).put((byte)(var7 >> 8)).put((byte)var7).put((byte)-1);
         }
      }

      mapBytes.flip();
      var4.createCommandEncoder().writeToTexture(mapTexture, mapBytes, class_1012.field_4997, 0, 0, 0, 0, var2, var3);
   }

   private static void updateCover(dev.uwuclient.e.i.f var0, dev.uwuclient.e.i.m.i var1) {
      long var2 = var0 == null ? Long.MIN_VALUE : var0.track();
      if (var2 != coverTrack) {
         coverTrack = var2;
         cover = null;
         coverData = null;
         artReady = false;
         if (decoding != null) {
            decoding.cancel(false);
         }

         decoding = null;
      }

      if (decoding != null && decoding.isDone()) {
         try {
            cover = decoding.join();
            artDirty = cover != null;
         } catch (RuntimeException var5) {
            cover = null;
         }

         decoding = null;
      }

      if (var0 != null && var1 != null && var1.track() == var2 && var1.data() != coverData) {
         coverData = var1.data();
         byte[] var4 = coverData;
         decoding = CompletableFuture.supplyAsync(() -> decode(var4));
      }
   }

   private static void uploadArt() {
      if (artDirty && cover != null) {
         artDirty = false;
         int var0 = cover.getWidth();
         GpuDevice var1 = RenderSystem.getDevice();
         if (artTexture == null) {
            artTexture = var1.createTexture(() -> "uwu client screen art", 5, TextureFormat.RGBA8, var0, var0, 1, 1);
            artView = var1.createTextureView(artTexture);
            artBytes = MemoryUtil.memAlloc(var0 * var0 * 4);
         }

         artBytes.clear();

         for (int var2 = 0; var2 < var0; var2++) {
            for (int var3 = 0; var3 < var0; var3++) {
               int var4 = cover.getRGB(var3, var2);
               artBytes.put((byte)(var4 >> 16)).put((byte)(var4 >> 8)).put((byte)var4).put((byte)-1);
            }
         }

         artBytes.flip();
         var1.createCommandEncoder().writeToTexture(artTexture, artBytes, class_1012.field_4997, 0, 0, 0, 0, var0, var0);
         artReady = true;
      }
   }

   private static BufferedImage decode(byte[] var0) {
      if (var0 != null && var0.length != 0 && var0.length <= 12582912) {
         try {
            BufferedImage var14;
            try (MemoryCacheImageInputStream var1 = new MemoryCacheImageInputStream(new ByteArrayInputStream(var0))) {
               Iterator var2 = ImageIO.getImageReaders(var1);
               if (!var2.hasNext()) {
                  return null;
               }

               ImageReader var3 = (ImageReader)var2.next();

               try {
                  var3.setInput(var1, true, true);
                  int var4 = var3.getWidth(0);
                  int var5 = var3.getHeight(0);
                  if (var4 < 1 || var5 < 1 || var4 > 4096 || var5 > 4096) {
                     return null;
                  }

                  ImageReadParam var6 = var3.getDefaultReadParam();
                  int var7 = Math.max(1, Math.min(var4, var5) / 512);
                  var6.setSourceSubsampling(var7, var7, 0, 0);
                  BufferedImage var8 = var3.read(0, var6);
                  int var9 = Math.min(var8.getWidth(), var8.getHeight());
                  int var10 = (var8.getWidth() - var9) / 2;
                  int var11 = (var8.getHeight() - var9) / 2;
                  BufferedImage var12 = new BufferedImage(280, 280, 1);
                  Graphics2D var13 = var12.createGraphics();
                  var13.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                  var13.drawImage(var8, 0, 0, 280, 280, var10, var11, var10 + var9, var11 + var9, null);
                  var13.dispose();
                  var14 = var12;
               } finally {
                  var3.dispose();
               }
            }

            return var14;
         } catch (Exception var23) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static String duration(long var0) {
      long var2 = Math.max(0L, var0) / 1000L;
      return var2 / 60L + ":" + (var2 % 60L < 10L ? "0" : "") + var2 % 60L;
   }

   public static void close() {
      if (mapView != null) {
         mapView.close();
      }

      if (mapTexture != null) {
         mapTexture.close();
      }

      if (artView != null) {
         artView.close();
      }

      if (artTexture != null) {
         artTexture.close();
      }

      if (mapBytes != null) {
         MemoryUtil.memFree(mapBytes);
      }

      if (artBytes != null) {
         MemoryUtil.memFree(artBytes);
      }

      artView = null;
      mapView = null;
      artTexture = null;
      mapTexture = null;
      artBytes = null;
      mapBytes = null;
      if (decoding != null) {
         decoding.cancel(false);
      }

      decoding = null;
      cover = null;
      coverData = null;
      coverTrack = Long.MIN_VALUE;
      artReady = false;
      MAP.clear();
   }

private static enum a {
      HOME,
      MAP,
      MUSIC,
      DRIVE;

}

   private record b(float x, float y, float w, float h) {
      boolean has(float var1, float var2) {
         return var1 >= this.x && var2 >= this.y && var1 <= this.x + this.w && var2 <= this.y + this.h;
      }

}

   record h(String title, String artist, boolean playing, long positionMs, long durationMs, boolean previous, boolean next, String idle) {
      boolean present() {
         return this.title != null && !this.title.isBlank();
      }

      static c.h of(dev.uwuclient.e.i.f var0, dev.uwuclient.e.i.m var1, long var2, BufferedImage var4) {
         if (var0 != null && !var0.title().isBlank()) {
            return new c.h(
               dev.uwuclient.i.c.plain(var0.title()),
               dev.uwuclient.i.c.plain(var0.artist()),
               var0.playing(),
               var0.positionAt(var2),
               var0.durationMs(),
               var0.can(8),
               var0.can(4),
               ""
            );
         } else {
            String var5 = switch (var1.health()) {
               case UNSUPPORTED -> "Windows player unavailable";
               case FAILED -> "Player not connected";
               default -> "Nothing playing";
            };
            return new c.h("", "", false, 0L, 0L, false, false, var5);
         }
      }

      static String heading(float var0) {
         String[] var1 = dev.uwuclient.packages.client.o2.f.russian()
            ? new String[]{"Ю", "ЮЗ", "З", "СЗ", "С", "СВ", "В", "ЮВ"}
            : new String[]{"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
         return var1[Math.floorMod(Math.round(var0 / 45.0F), 8)];
      }

}
}
