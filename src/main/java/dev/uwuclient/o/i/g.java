package dev.uwuclient.o.i;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.class_1068;
import net.minecraft.class_11890;
import net.minecraft.class_11901;
import net.minecraft.class_12137;
import net.minecraft.class_1297;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class g extends dev.uwuclient.o.p {
   public static final String FOLLOW = "Follow view";
   public static final String NORTH = "North up";
   private static final float SIZE = 96.0F;
   private static final float BAND = 8.0F;
   private static final float FACE = 10.0F;
   private static final float DOT = 2.7F;
   private static final float HIGH = 6.0F;
   private static final int LILAC = -3954945;
   private static final int FRIEND = -8523576;
   private static final g.e[] SAMPLES = new g.e[]{
      new g.e(0.46F, -0.56F, 6.0F, "Alex", false, new UUID(20978L, 2590L)),
      new g.e(-0.62F, 0.12F, -9.0F, "Noor", true, new UUID(31761L, 15111L)),
      new g.e(0.14F, 0.74F, 0.0F, "Steve", false, new UUID(7482L, 28242L))
   };
   public final dev.uwuclient.eb.k.t range = this.number(
      "range", "Range", "How far away a player is at the edge of the radar", 64.0, 16.0, 160.0, 8.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.t minimum = this.number(
      "minimum", "Hide closer than", "Players nearer than this stay off the radar", 10.0, 0.0, 64.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.y rotation = this.mode(
      "rotation", "Rotation", "Turn with your view, or keep north at the top", "Follow view", new String[]{"Follow view", "North up"}
   );
   public final dev.uwuclient.eb.k.v faces = this.bool("faces", "Faces", "Each player's face, or a simple dot", true);
   public final dev.uwuclient.eb.k.v names = this.bool("names", "Names", "Their name under them", false);
   private static final String[] NAMES = new String[]{"N", "E", "S", "W"};
   private static final String[] NAMES_RU = new String[]{"С", "В", "Ю", "З"};
   private static final float[][] DIRECTIONS = new float[][]{{0.0F, -1.0F}, {1.0F, 0.0F}, {0.0F, 1.0F}, {-1.0F, 0.0F}};
   private static boolean frozen;
   private final Int2ObjectOpenHashMap<g.k> blips = new Int2ObjectOpenHashMap();
   private final float[] dish = new float[2];
   private float[] spots = new float[32];
   private float[] labels = new float[48];
   private int labelCount;
   private final List<g.k> order = new ArrayList<>();
   private class_638 level;
   private long stepped = -1L;
   private float watching;
   private float samples;

   public g() {
      super("radar", "Radar", "The players around you, on a dish that turns with you", "radar", 1.0, 0.2);
   }

   @Override
   protected float cornerRadius() {
      return 48.0F;
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      var2[0] = 96.0F;
      var2[1] = 96.0F;
   }

   @Override
   protected void onDisable() {
      this.blips.clear();
      this.watching = 0.0F;
   }

   private void step(dev.uwuclient.o.t var1) {
      long var2 = dev.uwuclient.er.t.get().frame();
      if (var2 != this.stepped) {
         this.stepped = var2;
         float var4 = frozen ? 0.0F : var1.dt;
         if (var1.level != this.level) {
            this.level = var1.level;
            this.blips.clear();
            this.watching = 0.0F;
         }

         this.watching += var4;
         ObjectIterator var5 = this.blips.values().iterator();

         while (var5.hasNext()) {
            g.k var6 = (g.k)var5.next();
            var6.present = false;
         }

         if (var1.live()) {
            this.find(var1);
         }

         float var10 = dev.uwuclient.ex.t.PANEL.dt(var4) / 0.4F;
         float var11 = dev.uwuclient.ex.t.PANEL.dt(var4) / 0.28F;
         boolean var7 = false;
         ObjectIterator var8 = this.blips.values().iterator();

         while (var8.hasNext()) {
            g.k var9 = (g.k)var8.next();
            var9.appear = var9.present ? Math.min(1.0F, var9.appear + var10) : var9.appear - var11;
            if (var9.ping >= 0.0F) {
               var9.ping = var9.ping + dev.uwuclient.ex.t.PANEL.dt(var4);
            }

            if (var9.appear <= 0.0F) {
               var8.remove();
            } else {
               var7 = true;
            }
         }

         boolean var12 = !var7 && (var1.editing || !var1.live());
         this.samples = Math.max(0.0F, Math.min(1.0F, this.samples + (var12 ? var10 : -var11)));
         this.order.clear();
         this.order.addAll(this.blips.values());
         this.order.sort((var0, var1x) -> Float.compare(var1x.distance, var0.distance));
      }
   }

   private void find(dev.uwuclient.o.t var1) {
      class_746 var2 = var1.player;
      float var3 = var1.partialTick;
      double var4 = class_3532.method_16436(var3, var2.field_6038, var2.method_23317());
      double var6 = class_3532.method_16436(var3, var2.field_5971, var2.method_23318());
      double var8 = class_3532.method_16436(var3, var2.field_5989, var2.method_23321());
      float var10 = this.minimum.floatValue();

      for (class_1297 var12 : var1.level.method_18112()) {
         if (var12 instanceof class_11890 var13 && var12 != var2 && var13.method_5805() && !var13.method_7325() && !var13.method_31481()) {
            float var14 = (float)(class_3532.method_16436(var3, var13.field_6038, var13.method_23317()) - var4);
            float var15 = (float)(class_3532.method_16436(var3, var13.field_5989, var13.method_23321()) - var8);
            float var16 = (float)Math.sqrt(var14 * var14 + var15 * var15);
            if (!(var16 < var10)) {
               g.k var17 = (g.k)this.blips.get(var13.method_5628());
               if (var17 == null) {
                  var17 = new g.k();
                  var17.ping = this.watching > 1.0F ? 0.0F : -1.0F;
                  this.blips.put(var13.method_5628(), var17);
               }

               var17.present = true;
               var17.dx = var14;
               var17.dz = var15;
               var17.dy = (float)(class_3532.method_16436(var3, var13.field_5971, var13.method_23318()) - var6);
               var17.distance = var16;
               var17.friend = dev.uwuclient.ec.i.is(var13);
               var17.name = dev.uwuclient.i.c.plain(var13.method_5477().getString());
               var17.skin = var13 instanceof class_11901 var18 ? var18.method_52814().comp_1626().comp_3627() : null;
            }
         }
      }
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.step(var2);
      float var3 = 48.0F;
      float var4 = var3;
      float var5 = var3;
      float var6 = var3 - 8.0F;
      this.panel(var1, 0.0F, 0.0F, 96.0F, 96.0F, var3);
      boolean var7 = this.rotation.is("North up");
      float var8 = var2.live() ? var2.player.method_5705(var2.partialTick) : 205.0F + 18.0F * (float)Math.sin(var2.time * 0.5F);
      float var9 = facing(var8, var7);
      var1.pushClip(0.0F, 0.0F, 96.0F, 96.0F, var3);
      if (this.background.enabled()) {
         var1.circleRadial(
            var3,
            var3,
            var3 - 1.0F,
            dev.uwuclient.er.v.withAlpha(B0.m32(-16317170), 0.3F * this.opacity.floatValue()),
            dev.uwuclient.er.v.withAlpha(B0.m32(-16317170), 0.62F * this.opacity.floatValue())
         );
      }

      float var10 = this.range.floatValue();
      float var11 = Math.min(1.0F, this.minimum.floatValue() / var10) * var6;
      var1.ring(var3, var3, var6, 1.0F, 352321535);
      if (Math.abs(var11 - var6 * 0.5F) > 4.0F) {
         var1.ring(var3, var3, var6 * 0.5F, 1.0F, 268435455);
      }

      var1.line(var3 - var6 + 2.0F, var3, var3 - 3.0F, var3, 0.8F, 201326591);
      var1.line(var3 + 3.0F, var3, var3 + var6 - 2.0F, var3, 0.8F, 201326591);
      var1.line(var3, var3 - var6 + 2.0F, var3, var3 - 3.0F, 0.8F, 201326591);
      var1.line(var3, var3 + 3.0F, var3, var3 + var6 - 2.0F, 0.8F, 201326591);
      if (var11 > 0.5F) {
         var1.circle(var3, var3, var11, 469762048);
         var1.ring(var3, var3, var11, 0.8F, 452984831);
      }

      wedge(var1, var3, var3, var9, (float)Math.toRadians(38.0), var6 * 0.86F, dev.uwuclient.er.v.withAlpha(B0.m32(-3954945), 0.3F));
      int var12 = this.order.size();
      float var13 = this.samples;
      int var14 = var12 + (var13 > 0.005F ? SAMPLES.length : 0);
      if (this.spots.length < var14 * 2) {
         this.spots = new float[var14 * 4];
      }

      float[] var15 = this.dish;

      for (int var16 = 0; var16 < var12; var16++) {
         g.k var17 = this.order.get(var16);
         toDish(var17.dx, var17.dz, var8, var7, var15);
         float var18 = Math.min(var17.distance, var10) / var10 * var6;
         float var19 = Math.max(0.001F, (float)Math.sqrt(var15[0] * var15[0] + var15[1] * var15[1]));
         this.spots[var16 * 2] = var4 + var15[0] / var19 * var18;
         this.spots[var16 * 2 + 1] = var5 + var15[1] / var19 * var18;
      }

      for (int var20 = var12; var20 < var14; var20++) {
         g.e var25 = SAMPLES[var20 - var12];
         this.spots[var20 * 2] = var4 + var25.x() * var6;
         this.spots[var20 * 2 + 1] = var5 + var25.y() * var6;
      }

      this.compass(var1, var4, var5, var3 - 4.0F, var8, var7, var14);

      for (int var21 = 0; var21 < var12; var21++) {
         g.k var26 = this.order.get(var21);
         this.blip(var1, this.spots[var21 * 2], this.spots[var21 * 2 + 1], var26.skin, var26.friend, var26.dy, var26.distance > var10, var26.appear, var26.ping);
      }

      if (var14 > var12) {
         var1.pushAlpha(var13);

         for (int var22 = var12; var22 < var14; var22++) {
            g.e var27 = SAMPLES[var22 - var12];
            class_2960 var30 = class_1068.method_4648(var27.id()).comp_1626().comp_3627();
            this.blip(var1, this.spots[var22 * 2], this.spots[var22 * 2 + 1], var30, var27.friend(), var27.dy(), false, 1.0F, -1.0F);
         }

         var1.popAlpha();
      }

      if (this.names.enabled()) {
         this.labelCount = 0;
         B0.m35();

         for (int var23 = var12 - 1; var23 >= 0; var23--) {
            g.k var28 = this.order.get(var23);
            if (var28.distance <= var10) {
               this.label(var1, this.spots[var23 * 2], this.spots[var23 * 2 + 1], var4, var5, var6, var28.name, var28.friend, var28.dy, var28.appear);
            }
         }

         if (var14 > var12) {
            var1.pushAlpha(var13);

            for (int var24 = var12; var24 < var14; var24++) {
               g.e var29 = SAMPLES[var24 - var12];
               this.label(var1, this.spots[var24 * 2], this.spots[var24 * 2 + 1], var4, var5, var6, var29.name(), var29.friend(), var29.dy(), 1.0F);
            }

            var1.popAlpha();
         }

         B0.m36();
      }

      var1.popClip();
      var1.glowCircle(var4, var5, 2.5F, 9.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-3954945), 0.42F));
      arrow(var1, var4, var5, var9, 1.0F, dev.uwuclient.e7.w.TEXT);
   }

   private void blip(dev.uwuclient.er.w var1, float var2, float var3, class_2960 var4, boolean var5, float var6, boolean var7, float var8, float var9) {
      float var10 = dev.uwuclient.ex.s.CUBIC_OUT.apply(Math.max(0.0F, Math.min(1.0F, var8)));
      if (!(var10 <= 0.005F)) {
         int var11 = var5 ? -8523576 : -218103809;
         float var12 = (this.faces.enabled() ? 10.0F : 5.4F) * (var7 ? 0.78F : 1.0F) * (0.55F + 0.45F * var10);
         float var13 = var12 / 2.0F;
         if (var9 >= 0.0F && var9 < 0.9F) {
            float var14 = var9 / 0.9F;
            var1.ring(
               var2,
               var3,
               var13 + 1.0F + 9.0F * dev.uwuclient.ex.s.CUBIC_OUT.apply(var14),
               1.0F,
               dev.uwuclient.er.v.withAlpha(var5 ? -8523576 : B0.m32(-3954945), 0.55F * (1.0F - var14) * var10)
            );
         }

         var1.pushAlpha(var10 * (var7 ? 0.5F : 1.0F));
         if (this.faces.enabled()) {
            var1.softCircle(var2, var3 + 0.6F, var13 + 0.8F, 3.0F, Integer.MIN_VALUE);
            if (!face(var1, var4, var2 - var13, var3 - var13, var12)) {
               var1.circleRadial(
                  var2,
                  var3,
                  var13,
                  dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.9F),
                  dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.9F)
               );
            }

            var1.ring(var2, var3, var13 + 0.4F, 1.0F, var11);
         } else {
            int var15 = var5 ? -8523576 : B0.m32(-3954945);
            var1.glowCircle(var2, var3, var13 * 0.8F, 5.0F, dev.uwuclient.er.v.withAlpha(var15, 0.45F));
            var1.circle(var2, var3, var13, var15);
            var1.circle(var2 - var13 * 0.25F, var3 - var13 * 0.3F, var13 * 0.38F, 1728053247);
         }

         if (!var7 && (var6 > 6.0F || var6 < -6.0F)) {
            boolean var16 = var6 > 0.0F;
            var1.icon(var16 ? "chevron-up" : "chevron-down", var2, var16 ? var3 - var13 - 3.4F : var3 + var13 + 3.4F, 5.5F, -637534209);
         }

         var1.popAlpha();
      }
   }

   private void label(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, String var7, boolean var8, float var9, float var10) {
      float var11 = dev.uwuclient.ex.s.CUBIC_OUT.apply(Math.max(0.0F, Math.min(1.0F, var10)));
      if (!(var11 <= 0.005F) && !var7.isEmpty()) {
         float var12 = (this.faces.enabled() ? 10.0F : 5.4F) * (0.55F + 0.45F * var11) / 2.0F;
         String var13 = B0.m34(dev.uwuclient.er.o.y.MEDIUM, var7, 5.2F, 44.0F, 0.0F);
         float var14 = dev.uwuclient.er.o.y.MEDIUM.width(var13, 5.2F);
         float var15 = var3 + var12 + (var9 < -6.0F ? 8.6F : 4.6F);
         float var16 = var3 - var12 - (var9 > 6.0F ? 8.6F : 4.6F);
         boolean var17 = var3 > var5 + var6 * 0.45F;
         if (Math.abs(var2 - var4) < var14 / 2.0F + 5.0F && Math.abs((var17 ? var16 : var15) - var5) < 9.5F) {
            var17 = !var17;
         }

         if (this.covers(var2, var17 ? var16 : var15, var14)) {
            var17 = !var17;
            if (this.covers(var2, var17 ? var16 : var15, var14)) {
               return;
            }
         }

         float var18 = var17 ? var16 : var15;
         if (this.labelCount * 3 + 3 > this.labels.length) {
            this.labels = Arrays.copyOf(this.labels, this.labels.length * 2);
         }

         this.labels[this.labelCount * 3] = var2;
         this.labels[this.labelCount * 3 + 1] = var18;
         this.labels[this.labelCount * 3 + 2] = var14;
         this.labelCount++;
         var1.pushAlpha(var11);
         this.text(
            var1, dev.uwuclient.er.o.y.MEDIUM, var13, var2, var18, 5.2F, var8 ? -8523576 : -419430401, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
      }
   }

   private boolean covers(float var1, float var2, float var3) {
      for (int var4 = 0; var4 < this.labelCount; var4++) {
         float var5 = this.labels[var4 * 3];
         float var6 = this.labels[var4 * 3 + 1];
         float var7 = this.labels[var4 * 3 + 2];
         if (Math.abs(var1 - var5) < (var3 + var7) / 2.0F + 1.5F && Math.abs(var2 - var6) < 6.2F) {
            return true;
         }
      }

      return false;
   }

   private void compass(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, boolean var6, int var7) {
      String[] var8 = B0.m30() ? NAMES_RU : NAMES;
      float[] var9 = this.dish;

      for (int var10 = 0; var10 < 4; var10++) {
         toDish(DIRECTIONS[var10][0], DIRECTIONS[var10][1], var5, var6, var9);
         float var11 = var2 + var9[0] * var4;
         float var12 = var3 + var9[1] * var4;
         float var13 = 1.0F;

         for (int var14 = 0; var14 < var7; var14++) {
            float var15 = (float)Math.hypot(this.spots[var14 * 2] - var11, this.spots[var14 * 2 + 1] - var12);
            var13 = Math.min(var13, Math.max(0.0F, Math.min(1.0F, (var15 - 5.5F) / 5.0F)));
         }

         if (!(var13 <= 0.01F)) {
            boolean var16 = var10 == 0;
            var1.pushAlpha(0.15F + 0.85F * var13);
            this.text(
               var1,
               var16 ? dev.uwuclient.er.o.y.BOLD : dev.uwuclient.er.o.y.SEMIBOLD,
               var8[var10],
               var11,
               var12 + 0.3F,
               var16 ? 6.5F : 5.5F,
               var16 ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var1.popAlpha();
         }
      }
   }

   static void toDish(float var0, float var1, float var2, boolean var3, float[] var4) {
      if (var3) {
         var4[0] = var0;
         var4[1] = var1;
      } else {
         double var5 = Math.toRadians(var2);
         float var7 = (float)(-Math.sin(var5));
         float var8 = (float)Math.cos(var5);
         float var9 = (float)(-Math.cos(var5));
         float var10 = (float)(-Math.sin(var5));
         var4[0] = var0 * var9 + var1 * var10;
         var4[1] = -(var0 * var7 + var1 * var8);
      }
   }

   static float facing(float var0, boolean var1) {
      if (!var1) {
         return 0.0F;
      } else {
         double var2 = Math.toRadians(var0);
         return (float)Math.atan2(-Math.sin(var2), -Math.cos(var2));
      }
   }

   static void wedge(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      byte var7 = 12;
      byte var8 = 3;

      for (int var9 = 0; var9 < 3; var9++) {
         float var10 = var5 * var9 / 3.0F;
         float var11 = var5 * (var9 + 1) / 3.0F;

         for (int var12 = 0; var12 < 12; var12++) {
            float var13 = -1.0F + 2.0F * var12 / 12.0F;
            float var14 = -1.0F + 2.0F * (var12 + 1) / 12.0F;
            float var15 = var3 + var4 * var13;
            float var16 = var3 + var4 * var14;
            float var17 = (float)Math.sin(var15);
            float var18 = (float)Math.cos(var15);
            float var19 = (float)Math.sin(var16);
            float var20 = (float)Math.cos(var16);
            int var21 = wedgeColor(var6, var10 / var5, var13);
            int var22 = wedgeColor(var6, var10 / var5, var14);
            int var23 = wedgeColor(var6, var11 / var5, var13);
            int var24 = wedgeColor(var6, var11 / var5, var14);
            float var25 = var1 + var17 * var10;
            float var26 = var2 - var18 * var10;
            float var27 = var1 + var19 * var10;
            float var28 = var2 - var20 * var10;
            float var29 = var1 + var17 * var11;
            float var30 = var2 - var18 * var11;
            float var31 = var1 + var19 * var11;
            float var32 = var2 - var20 * var11;
            var0.triangle(var25, var26, var29, var30, var31, var32, var21, var23, var24);
            if (var9 > 0) {
               var0.triangle(var25, var26, var31, var32, var27, var28, var21, var24, var22);
            }
         }
      }
   }

   private static int wedgeColor(int var0, float var1, float var2) {
      float var3 = Math.min(1.0F, (1.0F - Math.abs(var2)) / 0.7F);
      float var4 = var3 * var3 * (3.0F - 2.0F * var3);
      float var5 = (1.0F - var1) * (0.4F + 0.6F * (1.0F - var1));
      return dev.uwuclient.er.v.fade(var0, var4 * var5);
   }

   static void arrow(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, int var5) {
      var0.push();
      var0.translate(var1, var2);
      var0.rotate(var3);
      var0.scale(var4);
      float var6 = -5.2F;
      float var7 = 4.0F;
      float var8 = 3.9F;
      float var9 = 1.7F;
      var0.triangle(0.0F, var6, -var8, var7, 0.0F, var9, var5);
      var0.triangle(0.0F, var6, 0.0F, var9, var8, var7, var5);
      float var10 = 1.1F;
      var0.line(0.0F, var6, -var8, var7, var10, var5);
      var0.line(-var8, var7, 0.0F, var9, var10, var5);
      var0.line(0.0F, var9, var8, var7, var10, var5);
      var0.line(var8, var7, 0.0F, var6, var10, var5);
      var0.pop();
   }

   public static void dev(String var0) {
      if (dev.uwuclient.eb.y.byId("radar") instanceof g var1) {
         String[] var7 = var0.split(";");
         String var3 = var7[0];
         switch (var3) {
            case "log":
               qo.LOGGER
                  .info(
                     "Radar: {} players, range {}, hidden closer than {}, samples {}",
                     new Object[]{var1.order.size(), var1.range.get(), var1.minimum.get(), var1.samples}
                  );

               for (g.k var6 : var1.order) {
                  qo.LOGGER
                     .info(
                        "Radar:   {} at {} m (east {}, south {}, up {}) friend {} appear {} skin {}",
                        new Object[]{
                           var6.name,
                           String.format(Locale.ROOT, "%.1f", var6.distance),
                           String.format(Locale.ROOT, "%.1f", var6.dx),
                           String.format(Locale.ROOT, "%.1f", var6.dz),
                           String.format(Locale.ROOT, "%.1f", var6.dy),
                           var6.friend,
                           String.format(Locale.ROOT, "%.2f", var6.appear),
                           var6.skin
                        }
                     );
               }
               break;
            case "freeze":
               frozen = var7.length < 2 || Boolean.parseBoolean(var7[1]);
               break;
            default:
               qo.LOGGER.warn("Radar dev step: unknown {}", var0);
         }
      }
   }

   private static boolean face(dev.uwuclient.er.w var0, class_2960 var1, float var2, float var3, float var4) {
      if (var1 == null) {
         return false;
      } else {
         try {
            GpuTextureView var5 = class_310.method_1551().method_1531().method_4619(var1).method_71659();
            class_12137 var6 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            var0.image(var5, var6, false, var2, var3, var4, var4, 0.125F, 0.125F, 0.25F, 0.25F, var4 / 2.0F, -1);
            var0.image(var5, var6, false, var2, var3, var4, var4, 0.625F, 0.125F, 0.75F, 0.25F, var4 / 2.0F, -1);
            return true;
         } catch (IllegalStateException var7) {
            return false;
         }
      }
   }

   private record e(float x, float y, float dy, String name, boolean friend, UUID id) {
   }

   private static final class k {
      float dx;
      float dz;
      float dy;
      float distance;
      boolean present;
      boolean friend;
      class_2960 skin;
      String name = "";
      float appear;
      float ping = -1.0F;
   }
}
