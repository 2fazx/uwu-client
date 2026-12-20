package dev.uwuclient.packages.client.eu;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import dev.uwuclient.ex.z;
import dev.uwuclient.or.h;
import dev.uwuclient.packages.client.er.o.i;
import dev.uwuclient.packages.client.o2.f;
import dev.uwuclient.packages.client.or.x;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_11876;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;

public final class q extends class_437 {
   private static final float R = 74.0F;
   private static final float ZOOM = 9.0F;
   private static final float MARGIN = 26.0F;
   private static final float CARD_W = 352.0F;
   private static final float CARD_H = 112.0F;
   static q current;
   private final class_437 parent;
   private final s f = new s();
   private final n still = new n();
   private final z in = z.smooth(0.0F);
   private final z loupe = new z(0.0F, 240.0F, 22.0F);
   private final z press = z.snappy(0.0F);
   private final z doneHover = z.smooth(0.0F);
   private final z undoHover = z.smooth(0.0F);
   private final z undoIn = z.smooth(0.0F);
   private final z followHover = z.smooth(0.0F);
   private final z followOn = z.smooth(0.0F);
   private final z songIn = new z(1.0F, 200.0F, 22.0F);
   private final float[] doneRect = new float[4];
   private final float[] undoRect = new float[4];
   private final float[] cardRect = new float[4];
   private final float[] followRect = new float[4];
   private final List<q.d> waves = new ArrayList<>();
   private final int before;
   private final boolean followedBefore;
   private boolean changed;
   private boolean hidGui;
   private boolean pointerDown;
   private boolean closing;
   private float closingFor;
   private float time;
   private float lx = Float.NaN;
   private float ly;
   private float toastAt = -10.0F;
   private int toastColour;
   private String toastText = "";
   private long songKey = Long.MIN_VALUE;
   private GpuBuffer probe;
   private boolean probing;
   private boolean dropProbe;
   private int under = -8355712;
   private boolean underKnown;

   private q(class_437 var1) {
      super(class_2561.method_43470("Pick a colour"));
      this.parent = var1;
      this.before = y.INTERFACE.accent.get() | 0xFF000000;
      this.followedBefore = y.INTERFACE.followMusic.enabled();
   }

   public static void open(class_437 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && var1.field_1687 != null) {
         var1.method_1507(new q(var0));
      }
   }

   public static boolean available() {
      return class_310.method_1551().field_1687 != null;
   }

   protected void method_25426() {
      if (current != this) {
         current = this;
         this.hidGui = this.field_22787.field_1690.field_1842;
         this.field_22787.field_1690.field_1842 = true;
         x.play(h.OPEN);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   public void method_25432() {
      this.field_22787.field_1690.field_1842 = this.hidGui;
      this.still.release();
      if (this.probing) {
         this.dropProbe = true;
      } else if (this.probe != null) {
         this.probe.close();
         this.probe = null;
      }

      if (current == this) {
         current = null;
      }
   }

   public void method_25419() {
      if (!this.closing) {
         this.closing = true;
         x.play(h.CLOSE);
      }
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      t var5 = t.get();
      float var6 = Math.min(0.1F, var5.delta());
      this.time += var6;
      var5.setUserScale(y.INTERFACE.scale.floatValue());
      dev.uwuclient.er.w var7 = var5.canvas();
      float var8 = var5.mouseX();
      float var9 = var5.mouseY();
      this.f.begin(var7, var5.time(), var6, var8, var9, this.pointerDown);
      float var10 = var7.width();
      float var11 = var7.height();
      if (this.closing) {
         this.closingFor += var6;
         if (this.closingFor > 0.32F) {
            this.field_22787.method_1507(this.parent);
            return;
         }
      }

      this.still.take();
      this.probe(var8, var9, var10, var11);
      w.watch();
      float var12 = this.in.target(this.closing ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.MENU.dt(var6));
      this.drawWaves(var7, var10, var11);
      var7.pushAlpha(var12);
      this.topBar(var7, var10);
      this.doneButton(var7, var10, var6);
      this.undoButton(var7, var11, var6);
      this.musicCard(var7, var10, var11, var6);
      this.toast(var7, var10);
      var7.popAlpha();
      boolean var13 = this.overUi(var8, var9);
      float var14 = this.loupe.target(!var13 && !this.closing && this.underKnown ? 1.0F : 0.0F).update(var6);
      if (Float.isNaN(this.lx)) {
         this.lx = var8;
         this.ly = var9;
      }

      float var15 = 1.0F - (float)Math.exp(-var6 * 30.0F);
      this.lx = this.lx + (var8 - this.lx) * var15;
      this.ly = this.ly + (var9 - this.ly) * var15;
      if (var14 > 0.01F) {
         this.drawLoupe(var7, this.lx, this.ly, var8, var9, var10, var11, var14 * var12, var6);
      }

      if (var13) {
         if (this.f.cursor() == s.a.HAND) {
            var1.method_74037(class_11876.field_62455);
         }
      } else {
         var1.method_74037(class_11876.field_62454);
      }
   }

   private boolean overUi(float var1, float var2) {
      return inside(this.cardRect, var1, var2)
         || inside(this.doneRect, var1, var2)
         || this.undoIn.value() > 0.5F && inside(this.undoRect, var1, var2)
         || var2 < 72.0F;
   }

   private void probe(float var1, float var2, float var3, float var4) {
      if (!this.probing) {
         GpuTexture var5 = this.field_22787.method_1522().method_30277();
         if (var5 != null) {
            int var6 = var5.getWidth(0);
            int var7 = var5.getHeight(0);
            int var8 = class_3532.method_15340((int)(var1 / var3 * var6), 0, var6 - 1);
            int var9 = class_3532.method_15340(var7 - 1 - (int)(var2 / var4 * var7), 0, var7 - 1);
            GpuDevice var10 = RenderSystem.getDevice();
            long var11 = (long)var6 * var7 * var5.getFormat().pixelSize();
            if (this.probe != null && this.probe.size() < var11) {
               this.probe.close();
               this.probe = null;
            }

            if (this.probe == null) {
               this.probe = var10.createBuffer(() -> "uwu client eyedropper", 9, var11);
            }

            GpuBuffer var13 = this.probe;
            CommandEncoder var14 = var10.createCommandEncoder();
            this.probing = true;
            var14.copyTextureToBuffer(var5, var13, 0L, () -> {
               this.probing = false;
               if (!var13.isClosed()) {
                  MappedView var3x = var14.mapBuffer(var13.slice(0L, 4L), true, false);

                  try {
                     ByteBuffer var4x = var3x.data();
                     this.under = 0xFF000000 | (var4x.get(0) & 255) << 16 | (var4x.get(1) & 255) << 8 | var4x.get(2) & 255;
                     this.underKnown = true;
                  } catch (Throwable var7x) {
                     if (var3x != null) {
                        try {
                           var3x.close();
                        } catch (Throwable var6x) {
                           var7x.addSuppressed(var6x);
                        }
                     }

                     throw var7x;
                  }

                  if (var3x != null) {
                     var3x.close();
                  }

                  if (this.dropProbe) {
                     var13.close();
                  }
               }
            }, 0, var8, var9, 1, 1);
         }
      }
   }

   private void drawLoupe(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float var10 = this.press.target(this.pointerDown ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var9));
      float var11 = 74.0F * (0.6F + 0.4F * var8) * (1.0F - 0.06F * var10);
      float var12 = 8.222222F / var6;
      float var13 = 8.222222F / var7;
      float var14 = var4 / var6;
      float var15 = var5 / var7;
      var1.pushAlpha(var8);
      var1.shadow(var2 - var11, var3 - var11 + 6.0F, 2.0F * var11, 2.0F * var11, var11, 26.0F, 1879048192);
      this.still.draw(var1, var2 - var11, var3 - var11, 2.0F * var11, 2.0F * var11, var14 - var12, var15 - var13, var14 + var12, var15 + var13, var11);
      float var16 = Math.max(4.0F, var6 / Math.max(1, this.still.width()) * 9.0F * (var11 / 74.0F));
      var1.roundRectOutline(var2 - var16 / 2.0F - 1.0F, var3 - var16 / 2.0F - 1.0F, var16 + 2.0F, var16 + 2.0F, 1.5F, 1.5F, -872415232);
      var1.roundRectOutline(var2 - var16 / 2.0F, var3 - var16 / 2.0F, var16, var16, 1.0F, 1.2F, -1);
      var1.ring(var2, var3, var11 + 3.5F, 7.0F, this.under);
      var1.ring(var2, var3, var11, 1.2F, -1711276033);
      var1.ring(var2, var3, var11 + 7.0F, 1.0F, 1426063360);
      String var17 = String.format(Locale.ROOT, "#%06X", this.under & 16777215);
      float var18 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var17, 12.0F) + 40.0F;
      float var19 = var3 + var11 + 22.0F;
      var1.shadow(var2 - var18 / 2.0F, var19 - 12.0F, var18, 28.0F, 14.0F, 12.0F, 1140850688);
      var1.roundRect(var2 - var18 / 2.0F, var19 - 14.0F, var18, 28.0F, 14.0F, v.withAlpha(-15725538, 0.86F));
      var1.circle(var2 - var18 / 2.0F + 15.0F, var19, 6.0F, this.under);
      var1.ring(var2 - var18 / 2.0F + 15.0F, var19, 6.0F, 1.0F, 1728053247);
      var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var17, var2 - var18 / 2.0F + 27.0F, var19, 12.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      var1.popAlpha();
   }

   private void drawWaves(dev.uwuclient.er.w var1, float var2, float var3) {
      Iterator var4 = this.waves.iterator();

      while (var4.hasNext()) {
         q.d var5 = (q.d)var4.next();
         float var6 = (this.time - var5.at) / 1.1F;
         if (var6 >= 1.0F) {
            var4.remove();
         } else {
            float var7 = (float)Math.hypot(Math.max(var5.x, var2 - var5.x), Math.max(var5.y, var3 - var5.y));
            float var8 = dev.uwuclient.ex.s.CUBIC_OUT.apply(var6);
            float var9 = 12.0F + var7 * 1.05F * var8;
            float var10 = 1.0F - var6;
            var1.glowCircle(var5.x, var5.y, var9 * 0.75F, var9 * 0.5F, v.withAlpha(var5.colour, 0.16F * var10));
            var1.ring(var5.x, var5.y, var9, 3.0F + 10.0F * var10, v.withAlpha(var5.colour, 0.75F * var10));
            var1.ring(var5.x, var5.y, var9 * 0.86F, 1.5F, v.withAlpha(-1, 0.35F * var10));
         }
      }
   }

   private void topBar(dev.uwuclient.er.w var1, float var2) {
      String var3 = "Pick a colour from your world";
      String var4 = "Esc to go back";
      float var5 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var3, 13.0F);
      float var6 = var5 + var1.textWidth(dev.uwuclient.er.o.y.REGULAR, var4, 11.5F) + 84.0F;
      float var7 = var2 / 2.0F - var6 / 2.0F;
      float var8 = 26.0F;
      float var9 = 40.0F;
      var1.shadow(var7, var8, var6, var9, var9 / 2.0F, 18.0F, 1140850688);
      var1.glass(var7, var8, var6, var9, var9 / 2.0F, dev.uwuclient.e7.w.GLASS_TINT);
      var1.roundRectOutline(var7, var8, var6, var9, var9 / 2.0F, 1.0F, 872415231);
      int var10 = dev.uwuclient.packages.client.e7.x.accent();
      var1.glowCircle(var7 + 22.0F, var8 + var9 / 2.0F, 9.0F, 14.0F, v.withAlpha(var10, 0.35F));
      var1.circle(var7 + 22.0F, var8 + var9 / 2.0F, 11.0F, var10);
      var1.icon("pipette", var7 + 22.0F, var8 + var9 / 2.0F, 12.0F, -1);
      var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var3, var7 + 42.0F, var8 + var9 / 2.0F, 13.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      var1.text(
         dev.uwuclient.er.o.y.REGULAR,
         var4,
         var7 + 42.0F + var5 + 14.0F,
         var8 + var9 / 2.0F,
         11.5F,
         dev.uwuclient.e7.w.TEXT_3,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void doneButton(dev.uwuclient.er.w var1, float var2, float var3) {
      float var4 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Done", 12.5F) + 62.0F;
      float var5 = 40.0F;
      float var6 = var2 - 26.0F - var4;
      float var7 = 26.0F;
      set(this.doneRect, var6, var7, var4, var5);
      boolean var8 = this.f.hover(this.doneRect, var6, var7, var4, var5, s.a.HAND);
      float var9 = this.doneHover.target(var8 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var3));
      int var10 = dev.uwuclient.packages.client.e7.x.accent();
      var1.shadow(var6, var7, var4, var5, var5 / 2.0F, 18.0F, 1140850688);
      if (var9 > 0.01F) {
         var1.glow(var6, var7, var4, var5, var5 / 2.0F, 16.0F, v.withAlpha(var10, 0.4F * var9));
      }

      var1.roundRectGradient(var6, var7, var4, var5, var5 / 2.0F, 0.0F, v.lerp(var10, -16777216, 0.18F), v.lerp(var10, -1, 0.1F * var9));
      var1.roundRectOutline(var6, var7, var4, var5, var5 / 2.0F, 1.0F, 872415231);
      int var11 = light(var10) ? -15396833 : -1;
      var1.icon("check", var6 + 24.0F, var7 + var5 / 2.0F, 14.0F, var11);
      var1.text(dev.uwuclient.er.o.y.SEMIBOLD, "Done", var6 + 38.0F, var7 + var5 / 2.0F, 12.5F, var11, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
   }

   private void undoButton(dev.uwuclient.er.w var1, float var2, float var3) {
      boolean var4 = this.changed;
      float var5 = this.undoIn.target(var4 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.MENU.dt(var3));
      if (var5 < 0.01F) {
         set(this.undoRect, 0.0F, 0.0F, 0.0F, 0.0F);
      } else {
         String var6 = "Undo";
         float var7 = 40.0F;
         float var8 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var6, 12.5F) + 84.0F;
         float var9 = 26.0F;
         float var10 = var2 - 26.0F - var7 + 10.0F * (1.0F - var5);
         set(this.undoRect, var9, var10, var8, var7);
         boolean var11 = var5 > 0.5F && this.f.hover(this.undoRect, var9, var10, var8, var7, s.a.HAND);
         float var12 = this.undoHover.target(var11 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var3));
         var1.pushAlpha(var5);
         var1.shadow(var9, var10, var8, var7, var7 / 2.0F, 18.0F, 1140850688);
         var1.glass(var9, var10, var8, var7, var7 / 2.0F, dev.uwuclient.e7.w.GLASS_TINT);
         var1.roundRectOutline(var9, var10, var8, var7, var7 / 2.0F, 1.0F, v.lerp(520093695, 872415231, var12));
         var1.icon("undo-2", var9 + 22.0F, var10 + var7 / 2.0F, 14.0F, v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var12));
         var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var6, var9 + 38.0F, var10 + var7 / 2.0F, 12.5F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         float var13 = var9 + var8 - 22.0F;
         var1.glowCircle(var13, var10 + var7 / 2.0F, 5.0F, 10.0F, v.withAlpha(this.before, 0.4F));
         var1.circle(var13, var10 + var7 / 2.0F, 8.0F, this.before);
         var1.ring(var13, var10 + var7 / 2.0F, 8.0F, 1.0F, 1090519039);
         var1.popAlpha();
      }
   }

   private void toast(dev.uwuclient.er.w var1, float var2) {
      float var3 = this.time - this.toastAt;
      if (!(var3 > 2.4F)) {
         float var4 = Math.min(1.0F, var3 / 0.2F) * Math.min(1.0F, (2.4F - var3) / 0.4F);
         float var5 = 80.0F + 8.0F * (1.0F - dev.uwuclient.ex.s.CUBIC_OUT.apply(Math.min(1.0F, var3 / 0.3F)));
         float var6 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, this.toastText, 12.0F) + 50.0F;
         var1.pushAlpha(var4);
         var1.shadow(var2 / 2.0F - var6 / 2.0F, var5 + 2.0F, var6, 32.0F, 16.0F, 12.0F, 1140850688);
         var1.roundRect(var2 / 2.0F - var6 / 2.0F, var5, var6, 32.0F, 16.0F, v.withAlpha(-15725538, 0.86F));
         var1.roundRectOutline(var2 / 2.0F - var6 / 2.0F, var5, var6, 32.0F, 16.0F, 1.0F, v.withAlpha(this.toastColour, 0.6F));
         var1.circle(var2 / 2.0F - var6 / 2.0F + 18.0F, var5 + 16.0F, 7.0F, this.toastColour);
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            this.toastText,
            var2 / 2.0F - var6 / 2.0F + 32.0F,
            var5 + 16.0F,
            12.0F,
            dev.uwuclient.e7.w.TEXT,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
      }
   }

   private void musicCard(dev.uwuclient.er.w var1, float var2, float var3, float var4) {
      float var5 = var2 - 26.0F - 352.0F;
      float var6 = var3 - 26.0F - 112.0F;
      set(this.cardRect, var5, var6, 352.0F, 112.0F);
      w.r var7 = w.song();
      long var8 = var7 == null ? -9223372036854775807L : var7.key();
      if (var8 != this.songKey) {
         if (this.songKey != Long.MIN_VALUE) {
            this.songIn.snap(0.0F).target(1.0F);
         }

         this.songKey = var8;
      }

      this.songIn.update(var4);
      boolean var10 = y.INTERFACE.followMusic.enabled();
      int var11 = var7 != null && var7.colour() != 0 ? var7.colour() | 0xFF000000 : dev.uwuclient.packages.client.e7.x.accent();
      float var12 = this.followOn.target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var4));
      var1.shadow(var5, var6, 352.0F, 112.0F, 20.0F, 24.0F, 1426063360);
      var1.glass(var5, var6, 352.0F, 112.0F, 20.0F, dev.uwuclient.e7.w.GLASS_TINT);
      var1.roundRectOutline(var5, var6, 352.0F, 112.0F, 20.0F, 1.0F, v.lerp(872415231, v.withAlpha(var11, 0.7F), var12));
      if (var12 > 0.01F) {
         var1.glowCircle(var5 + 52.0F, var6 + 52.0F, 30.0F, 62.0F, v.withAlpha(var11, 0.22F * var12));
      }

      float var13 = class_3532.method_15363(this.songIn.value(), 0.0F, 1.0F);
      float var14 = 76.0F;
      float var15 = var5 + 16.0F;
      float var16 = var6 + 16.0F + (1.0F - var13) * 8.0F;
      var1.pushAlpha(var13);
      var1.shadow(var15, var16 + 3.0F, var14, var14, 13.0F, 12.0F, 1426063360);
      if (var7 != null && var7.cover() != null) {
         var1.image(var7.cover(), var15, var16, var14, var14, 13.0F, -1);
      } else {
         int var17 = var7 != null ? var11 : dev.uwuclient.packages.client.e7.x.tint(-14016192);
         int var18 = v.lerp(var17, -16053995, 0.7F);
         var1.roundRectGradient(var15, var16, var14, var14, 13.0F, 150.0F, var17, var18);
         var1.icon("music-2", var15 + var14 / 2.0F, var16 + var14 / 2.0F, 26.0F, v.withAlpha(-1, var7 != null ? 0.85F : 0.45F));
      }

      var1.roundRectOutline(var15, var16, var14, var14, 13.0F, 1.0F, 822083583);
      float var28 = var5 + 108.0F;
      float var29 = 198.0F;
      if (var7 != null) {
         dev.uwuclient.packages.client.o2.f.pause();
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            i.ellipsize(dev.uwuclient.er.o.y.SEMIBOLD, var7.title(), 14.0F, var29, 0.0F),
            var28,
            var6 + 30.0F,
            14.0F,
            dev.uwuclient.e7.w.TEXT,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            i.ellipsize(dev.uwuclient.er.o.y.REGULAR, var7.artist(), 11.5F, var29, 0.0F),
            var28,
            var6 + 49.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_2,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         dev.uwuclient.packages.client.o2.f.resume();
         this.playing(var1, var5 + 352.0F - 30.0F, var6 + 30.0F, var7.playing(), var11);
      } else {
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD, "No music playing", var28, var6 + 30.0F, 14.0F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.REGULAR, "Play a song in Spotify", var28, var6 + 49.0F, 11.5F, dev.uwuclient.e7.w.TEXT_3, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var1.icon("music", var5 + 352.0F - 30.0F, var6 + 30.0F, 13.0F, dev.uwuclient.e7.w.TEXT_3);
      }

      var1.popAlpha();
      float var19 = var6 + 112.0F - 34.0F;
      set(this.followRect, var28 - 6.0F, var19 - 4.0F, 236.0F, 28.0F);
      boolean var20 = this.f.hover(this.followRect, this.followRect[0], this.followRect[1], this.followRect[2], this.followRect[3], s.a.HAND);
      float var21 = this.followHover.target(var20 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var4));
      float var22 = 32.0F;
      float var23 = 18.0F;
      float var25 = var19 + 1.0F;
      var1.roundRect(var28, var25, var22, var23, var23 / 2.0F, v.lerp(v.withAlpha(-1, 0.16F + 0.06F * var21), var11, var12));
      var1.circle(var28 + var23 / 2.0F + (var22 - var23) * var12, var25 + var23 / 2.0F, var23 / 2.0F - 2.5F, -1);
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "Follow the music",
         var28 + var22 + 10.0F,
         var25 + var23 / 2.0F,
         12.0F,
         v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, Math.max(var12, var21)),
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var7 != null && var7.colour() != 0) {
         float var26 = var5 + 352.0F - 30.0F;
         float var27 = var25 + var23 / 2.0F;
         var1.glowCircle(var26, var27, 4.0F, 9.0F, v.withAlpha(var11, 0.5F));
         var1.circle(var26, var27, 5.0F, var11);
      }
   }

   private void playing(dev.uwuclient.er.w var1, float var2, float var3, boolean var4, int var5) {
      if (!var4) {
         var1.icon("pause", var2, var3, 13.0F, dev.uwuclient.e7.w.TEXT_3);
      } else {
         for (int var6 = 0; var6 < 3; var6++) {
            float var7 = 0.5F + 0.5F * (float)Math.sin(this.time * (5.2F + 1.7F * var6) + var6 * 1.9F);
            float var8 = 4.0F + 9.0F * var7;
            var1.roundRect(var2 - 7.0F + var6 * 5.5F, var3 + 6.5F - var8, 3.0F, var8, 1.5F, v.lerp(dev.uwuclient.e7.w.TEXT_2, var5, 0.7F));
         }
      }
   }

   void pick(float var1, float var2) {
      int var3 = this.under;
      w.picked();
      y.INTERFACE.accent.set(var3);
      this.changed = true;
      this.waves.add(new q.d(var1, var2, var3, this.time));
      this.toast(var3, String.format(Locale.ROOT, "Accent colour  ·  #%06X", var3 & 16777215));
      x.play(h.SELECT, 1.15F, 0.8F);
   }

   private void undo() {
      y.INTERFACE.accent.set(this.before);
      y.INTERFACE.followMusic.set(this.followedBefore);
      this.changed = false;
      this.toast(this.before, String.format(Locale.ROOT, "Back to  ·  #%06X", this.before & 16777215));
      x.play(h.TOGGLE_OFF);
   }

   private void follow(boolean var1) {
      y.INTERFACE.followMusic.set(var1);
      if (var1) {
         w.r var2 = w.song();
         this.toast(
            var2 != null && var2.colour() != 0 ? var2.colour() : dev.uwuclient.packages.client.e7.x.accent(),
            var2 != null ? "Your colour follows the music" : "Your colour follows the music once a song plays"
         );
      }

      x.play(var1 ? h.TOGGLE_ON : h.TOGGLE_OFF);
   }

   private void toast(int var1, String var2) {
      this.toastColour = var1 | 0xFF000000;
      this.toastText = var2;
      this.toastAt = this.time;
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      t var3 = t.get();
      float var4 = var3.fromGui(var1.comp_4798());
      float var5 = var3.fromGui(var1.comp_4799());
      this.pointerDown = true;
      if (!this.closing && var1.method_74245() == 0) {
         if (inside(this.doneRect, var4, var5)) {
            this.method_25419();
         } else if (this.undoIn.value() > 0.5F && inside(this.undoRect, var4, var5)) {
            this.undo();
         } else if (inside(this.followRect, var4, var5)) {
            this.follow(!y.INTERFACE.followMusic.enabled());
         } else if (!this.overUi(var4, var5) && this.underKnown) {
            this.pick(var4, var5);
         }

         return true;
      } else {
         return true;
      }
   }

   public boolean method_25406(class_11909 var1) {
      this.pointerDown = false;
      return true;
   }

   public boolean method_25404(class_11908 var1) {
      if (var1.comp_4795() == 256) {
         this.method_25419();
      }

      return true;
   }

   private static boolean light(int var0) {
      return (0.2126F * v.red(var0) + 0.7152F * v.green(var0) + 0.0722F * v.blue(var0)) / 255.0F > 0.72F;
   }

   private static void set(float[] var0, float var1, float var2, float var3, float var4) {
      var0[0] = var1;
      var0[1] = var2;
      var0[2] = var3;
      var0[3] = var4;
   }

   private static boolean inside(float[] var0, float var1, float var2) {
      return var1 >= var0[0] && var2 >= var0[1] && var1 < var0[0] + var0[2] && var2 < var0[1] + var0[3];
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0].trim();
      switch (var2) {
         case "open":
            open(class_310.method_1551().field_1755);
            break;
         case "song":
            w.devSong(var1[2], var1.length > 3 ? var1[3] : "", Integer.parseInt(var1[1].trim(), 16), var1.length <= 4 || !var1[4].equals("paused"));
            break;
         case "nosong":
            w.devSong(null, "", 0, false);
            break;
         case "follow":
            if (current != null) {
               current.follow(var1.length > 1 && var1[1].equals("on"));
            } else {
               y.INTERFACE.followMusic.set(var1.length > 1 && var1[1].equals("on"));
            }
            break;
         case "undo":
            if (current != null) {
               current.undo();
            }
            break;
         case "close":
            if (current != null) {
               current.method_25419();
            }
      }
   }

private record d(float x, float y, int colour, float at) {
}
}
