package dev.uwuclient.ey;

import dev.uwuclient.e7.e.s;
import dev.uwuclient.e7.i.y;
import dev.uwuclient.eb.v;
import dev.uwuclient.er.w;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class d implements y {
   private static final float BAR_H = 34.0F;
   private static final float STRIP_H = 24.0F;
   private static final long DOUBLE_CLICK = 320L;
   private static final float LOOP_GAP = 0.9F;
   private static final float AUTOPLAY = 0.25F;
   private static final float REPLAY = 0.55F;
   private static final Map<v, dev.uwuclient.ey.d> STUDIOS = new IdentityHashMap<>();
   private static dev.uwuclient.ey.d current;
   private static final List<dev.uwuclient.ey.d.m> LATER = new ArrayList<>();
   private static double clock;
   private static long lastNanos;
   private final v module;
   private final b script;
   private boolean open;
   private boolean lent;
   private boolean closeRequested;
   private boolean autoplayDone;
   private double settledAt = -1.0;
   private int settingsSeen;
   private double changedAt = -1.0;
   private List<b.s> played = List.of();
   private double playedAt = -1.0;
   private float playedLength = 1.0F;
   private int fired;
   private final double[] firedAt = new double[16];
   private boolean loop;
   private final dev.uwuclient.ey.d.o play;
   private final dev.uwuclient.ey.d.o loopChip;
   private final dev.uwuclient.ey.d.o reset;
   private final dev.uwuclient.ey.d.o done;
   private final List<dev.uwuclient.ey.d.o> moments = new ArrayList<>();
   private final float[] bar = new float[4];
   private final float[] strip = new float[4];
   private boolean iconsOnly;
   private final z barIn = z.smooth(0.0F);
   private final z stripW = new z(0.0F, 420.0F, 41.0F);
   private final z hintIn = z.smooth(0.0F);
   private final z playing = z.smooth(0.0F);
   private float edge;
   private float width;
   private float height;
   private boolean dragging;
   private float lastX;
   private float lastY;
   private long lastClick;
   private boolean turned;
   private final Object dragKey = new Object();

   private d(v var1, b var2) {
      this.module = var1;
      this.script = var2;
      this.play = new dev.uwuclient.ey.d.o("Play", "play", this::play);
      this.loopChip = new dev.uwuclient.ey.d.o("Loop", "repeat", () -> {
         this.loop = !this.loop;
         B0.m37(this.loop ? h.TOGGLE_ON : h.TOGGLE_OFF);
         if (this.loop && this.playedAt < 0.0) {
            this.play();
         }
      });

      for (b.f var4 : var2.moments) {
         this.moments.add(new dev.uwuclient.ey.d.o(var4.label(), var4.icon(), () -> this.moment(var4)));
      }

      this.reset = new dev.uwuclient.ey.d.o("", "rotate-ccw", () -> {
         g.resetView();
         B0.m92(h.TAB, 1.1F);
      });
      this.done = new dev.uwuclient.ey.d.o("Done", "check", () -> {
         this.closeRequested = true;
         B0.m37(h.CLICK);
      });
   }

   public static dev.uwuclient.ey.d of(v var0) {
      dev.uwuclient.ey.d var1 = STUDIOS.get(var0);
      if (var1 == null) {
         b var2 = b.of(var0);
         if (var2 == null) {
            return null;
         }

         var1 = new dev.uwuclient.ey.d(var0, var2);
         STUDIOS.put(var0, var1);
      }

      return var1;
   }

   public static boolean showing(v var0) {
      dev.uwuclient.ey.d var1 = current;
      return var1 != null && var1.module == var0 && var1.lent;
   }

   public static void stopCurrent() {
      if (current != null) {
         LATER.clear();
         current.release(true);
      }
   }

   static void later(float var0, Consumer<class_746> var1) {
      LATER.add(new dev.uwuclient.ey.d.m(clock + var0, var1));
   }

   @Override
   public String title() {
      return "Live preview";
   }

   @Override
   public String subtitle() {
      return "Step out of yourself and watch it play on you";
   }

   @Override
   public String icon() {
      return "scan-eye";
   }

   @Override
   public String action() {
      return "Preview";
   }

   @Override
   public boolean available() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null
         && var1.field_1724 != null
         && var1.field_1724.method_5805()
         && !var1.field_1724.method_7325()
         && (current == null || current == this || !current.lent);
   }

   @Override
   public y.d dock() {
      return y.d.RIGHT;
   }

   @Override
   public boolean keepsWorldRunning() {
      return true;
   }

   @Override
   public void setOpen(boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (var1 != this.open) {
         this.open = var1;
         this.dragging = false;
         if (var1) {
            if (current != null && current != this) {
               current.release(true);
            }

            current = this;
            if (!this.lent) {
               this.lent = true;
               this.module.setPreviewing(true);
            }

            g.open();
            this.autoplayDone = false;
            this.settledAt = -1.0;
            this.settingsSeen = this.settings();
            this.changedAt = -1.0;
            this.turned = false;
            this.barIn.snap(0.0F);
            this.hintIn.snap(0.0F);
            this.stopPlaying();
         } else {
            this.stopPlaying();
            LATER.clear();
            this.loop = false;
            g.close(!(var2.field_1755 instanceof dev.uwuclient.e7.i.h));
            if (var2.field_1724 != null) {
               this.script.closed(var2.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.closeRequested;
      this.closeRequested = false;
      return var1;
   }

   private void release(boolean var1) {
      if (!this.open || var1) {
         if (var1 && this.open) {
            this.open = false;
            this.stopPlaying();
            class_310 var2 = class_310.method_1551();
            if (var2.field_1724 != null) {
               this.script.closed(var2.field_1724);
            }
         }

         if (var1) {
            g.reset();
         }

         if (this.lent) {
            this.lent = false;
            this.module.setPreviewing(false);
         }

         if (current == this) {
            current = null;
         }
      }
   }

   private static void tick(class_310 var0) {
      dev.uwuclient.ey.d var1 = current;
      if (var1 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var1.open && !(var0.field_1755 instanceof dev.uwuclient.e7.i.h)) {
               var1.setOpen(false);
            }

            if (!var1.open && g.active() && !(var0.field_1755 instanceof dev.uwuclient.e7.i.h)) {
               g.hurry();
            }

            if (!var1.open && !g.active()) {
               var1.release(false);
            }
         } else {
            var1.release(true);
         }
      }
   }

   private void play() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && this.script.note() == null) {
         this.played = this.script.timeline();
         this.playedLength = Math.max(0.5F, this.script.length());
         this.playedAt = clock;
         this.fired = 0;
         B0.m47(h.SELECT, 1.05F, 0.7F);
      } else {
         B0.m37(h.DENY);
      }
   }

   private void moment(b.f var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && this.script.note() == null) {
         var1.action().accept(var2.field_1724);
      } else {
         B0.m37(h.DENY);
      }
   }

   private int settings() {
      int var1 = 1;

      for (dev.uwuclient.eb.k.d var3 : this.module.settings()) {
         try {
            var1 = var1 * 31 + var3.save().hashCode();
         } catch (RuntimeException var5) {
            var1 *= 31;
         }
      }

      return var1;
   }

   private void stopPlaying() {
      this.playedAt = -1.0;
      this.fired = 0;
      this.played = List.of();
   }

   private void step() {
      long var1 = System.nanoTime();
      float var3 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - lastNanos) / 1.0E9F);
      lastNanos = var1;
      clock += var3;
      class_746 var4 = class_310.method_1551().field_1724;
      if (var4 != null) {
         if (this.playedAt >= 0.0) {
            double var5;
            for (var5 = clock - this.playedAt;
               this.fired < this.played.size() && this.played.get(this.fired).at() <= var5;
               this.played.get(this.fired++).action().accept(var4)
            ) {
               if (this.fired < this.firedAt.length) {
                  this.firedAt[this.fired] = clock;
               }
            }

            if (var5 >= this.playedLength + (this.loop ? 0.9F : 0.0F)) {
               if (this.loop && this.open) {
                  this.play();
               } else if (var5 >= this.playedLength + 1.2) {
                  this.stopPlaying();
               }
            }
         }

         Iterator var7 = LATER.iterator();

         while (var7.hasNext()) {
            dev.uwuclient.ey.d.m var6 = (dev.uwuclient.ey.d.m)var7.next();
            if (var6.at <= clock) {
               var7.remove();
               var6.action.accept(var4);
            }
         }

         int var8 = this.settings();
         if (var8 != this.settingsSeen) {
            this.settingsSeen = var8;
            this.changedAt = clock;
         }

         if (this.changedAt >= 0.0 && clock - this.changedAt >= 0.55F) {
            this.changedAt = -1.0;
            boolean var9 = this.playedAt >= 0.0 && clock - this.playedAt < this.playedLength;
            if (this.open && this.autoplayDone && !var9 && this.script.note() == null) {
               this.play();
            }
         }

         if (this.open && g.settled()) {
            if (this.settledAt < 0.0) {
               this.settledAt = clock;
            }

            if (!this.autoplayDone && clock - this.settledAt >= 0.25) {
               this.autoplayDone = true;
               if (this.playedAt < 0.0 && this.script.note() == null) {
                  this.play();
               }
            }
         }
      }
   }

   @Override
   public void render(s var1, float var2, float var3) {
      this.step();
      w var4 = var1.canvas;
      this.edge = var3;
      this.width = var4.width();
      this.height = var4.height();
      float var5 = 16.0F;
      float var6 = Math.max(var5 + 200.0F, var3 - 16.0F);
      float var7 = (var5 + var6) / 2.0F;
      float var8 = 110.0F;
      g.frame(var7 / this.width * 2.0F - 1.0F, 1.0F - (this.height - var8) / this.height);
      float var9 = dev.uwuclient.ex.s.SMOOTHSTEP.apply(clamp01((g.progress() - 0.62F) / 0.38F));
      float var10 = this.barIn.target(this.open ? var9 : 0.0F).update(t.MENU.dt(var1.dt)) * var2;
      if (this.dragging) {
         var1.claim(this.dragKey, s.a.MOVE);
      }

      if (var10 <= 0.01F) {
         this.bar[2] = 0.0F;
      } else {
         var4.pushAlpha(var10);
         float var11 = (1.0F - var10) * 18.0F;
         this.bar(var1, var4, var5, var6, var11);
         this.strip(var1, var4, var11);
         this.hint(var1, var4, var5, var10);
         var4.popAlpha();
      }
   }

   private void bar(s var1, w var2, float var3, float var4, float var5) {
      String var6 = "Live preview";
      float var7 = var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var6, 9.5F);
      List<dev.uwuclient.ey.d.o> var8 = this.chips();
      this.iconsOnly = false;
      float var9 = this.chipsWidth(var2, var8);
      boolean var10 = 32.0F + var7 + var9 + 10.0F > var4 - var3;
      if (var10 && 26.0F + var9 + 10.0F > var4 - var3) {
         this.iconsOnly = true;
         var9 = this.chipsWidth(var2, var8);
      }

      float var11 = var10 ? 26.0F : 32.0F + var7;
      float var12 = var11 + var9 + 10.0F;
      float var13 = Math.max(var3, (var3 + var4) / 2.0F - var12 / 2.0F);
      float var14 = this.height - 22.0F - 34.0F + var5;
      this.bar[0] = var13;
      this.bar[1] = var14 - 24.0F - 8.0F;
      this.bar[2] = var12;
      this.bar[3] = 66.0F;
      var2.shadow(var13, var14, var12, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, 1879048192);
      var2.roundRect(var13, var14, var12, 34.0F, 17.0F, B0.m32(-300872416));
      var2.roundRectOutlineGradient(var13, var14, var12, 34.0F, 17.0F, 1.0F, 90.0F, 788529151, 184549375);
      float var15 = var14 + 17.0F;
      float var16 = t.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin(var1.time * 3.2F);
      var2.glowCircle(var13 + 12.0F + 6.0F, var15, 3.0F, 7.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.45F * var16));
      var2.circle(var13 + 12.0F + 6.0F, var15, 3.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, dev.uwuclient.e7.w.PINK, var16));
      if (!var10) {
         var2.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var6,
            var13 + 12.0F + 14.0F + 6.0F,
            var15,
            9.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      float var17 = var13 + var11;
      boolean var18 = this.playedAt >= 0.0 && clock - this.playedAt < this.playedLength;
      float var19 = this.playing.target(var18 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));

      for (dev.uwuclient.ey.d.o var21 : var8) {
         float var22 = this.gapBefore(var21) ? 14.0F : 5.0F;
         if (this.gapBefore(var21)) {
            var2.rect(var17 + var22 / 2.0F - 0.5F, var14 + 9.0F, 1.0F, 16.0F, 486539263);
         }

         var17 += var22;
         float var23 = this.chipWidth(var2, var21);
         float var24 = 24.0F;
         float var25 = var14 + (34.0F - var24) / 2.0F;
         var21.rect[0] = var17;
         var21.rect[1] = var25;
         var21.rect[2] = var23;
         var21.rect[3] = var24;
         boolean var26 = var21 != this.reset || g.moved();
         boolean var27 = var26 && !this.dragging && !var1.masked() && inside(var21.rect, var1.mouseX, var1.mouseY);
         if (var27) {
            var1.claim(var21, s.a.HAND);
         }

         float var28 = var21.hover.target(var27 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
         float var29 = var21.press.update(t.TOGGLE.dt(var1.dt));
         var2.push();
         var2.scaleAround(1.0F - 0.05F * var29, var17 + var23 / 2.0F, var25 + var24 / 2.0F);
         boolean var30 = var21 == this.loopChip && this.loop;
         if (var21 == this.play) {
            var2.glow(
               var17, var25, var23, var24, var24 / 2.0F, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.22F + 0.2F * var28 + 0.15F * var19)
            );
            var2.roundRectGradient(
               var17,
               var25,
               var23,
               var24,
               var24 / 2.0F,
               0.0F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.88F + 0.12F * var28),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.88F + 0.12F * var28)
            );
            if (var19 > 0.01F && this.playedAt >= 0.0) {
               float var31 = clamp01((float)((clock - this.playedAt) / this.playedLength));
               var2.pushClip(var17, var25, var23, var24, var24 / 2.0F);
               var2.rect(var17, var25, var23 * var31, var24, dev.uwuclient.er.v.withAlpha(-1, 0.13F * var19));
               var2.popClip();
            }
         } else if (var30) {
            var2.roundRectGradient(
               var17,
               var25,
               var23,
               var24,
               var24 / 2.0F,
               0.0F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.7F + 0.2F * var28),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.7F + 0.2F * var28)
            );
         } else {
            var2.roundRect(var17, var25, var23, var24, var24 / 2.0F, dev.uwuclient.er.v.lerp(352321535, 654311423, var28));
         }

         var2.roundRectOutline(var17, var25, var23, var24, var24 / 2.0F, 1.0F, dev.uwuclient.er.v.lerp(452984831, 1124073471, var28));
         int var35 = var21 != this.play && !var30
            ? (
               var26
                  ? dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var28)
                  : dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.6F)
            )
            : dev.uwuclient.e7.w.TEXT;
         if (!var21.label.isEmpty() && (!this.iconsOnly || !this.moments.contains(var21))) {
            String var32 = var21 == this.play && var19 > 0.5F ? "rotate-ccw" : var21.icon;
            int var33 = var21 == this.done ? dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.PURPLE, dev.uwuclient.e7.w.TEXT, var28) : var35;
            var2.icon(var32, var17 + 11.0F + 5.5F, var25 + var24 / 2.0F, 11.0F, var33);
            var2.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var21.label,
               var17 + 11.0F + 11.0F + 5.0F,
               var25 + var24 / 2.0F,
               9.0F,
               var35,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         } else {
            var2.icon(var21.icon, var17 + var23 / 2.0F, var25 + var24 / 2.0F, 12.0F, var35);
         }

         var2.pop();
         var17 += var23;
      }
   }

   private List<dev.uwuclient.ey.d.o> chips() {
      ArrayList var1 = new ArrayList();
      var1.add(this.play);
      var1.add(this.loopChip);
      var1.addAll(this.moments);
      var1.add(this.reset);
      var1.add(this.done);
      return var1;
   }

   private boolean gapBefore(dev.uwuclient.ey.d.o var1) {
      return var1 == this.play || var1 == this.reset || !this.moments.isEmpty() && var1 == this.moments.getFirst();
   }

   private float chipsWidth(w var1, List<dev.uwuclient.ey.d.o> var2) {
      float var3 = 0.0F;

      for (dev.uwuclient.ey.d.o var5 : var2) {
         var3 += this.chipWidth(var1, var5) + (this.gapBefore(var5) ? 14 : 5);
      }

      return var3;
   }

   private float chipWidth(w var1, dev.uwuclient.ey.d.o var2) {
      return !var2.label.isEmpty() && (!this.iconsOnly || !this.moments.contains(var2))
         ? 27.0F + var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var2.label, 9.0F) + 12.0F
         : 28.0F;
   }

   private void strip(s var1, w var2, float var3) {
      float var4 = this.bar[0] + this.bar[2] / 2.0F;
      float var5 = this.height - 22.0F - 34.0F - 8.0F - 24.0F + var3;
      String var6 = this.script.note();
      if (var6 != null) {
         float var29 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var6, 8.5F);
         float var30 = var29 + 40.0F;
         float var31 = var4 - var30 / 2.0F;
         this.pill(var2, var31, var5, var30);
         var2.icon("info", var31 + 16.0F, var5 + 12.0F, 11.0F, dev.uwuclient.e7.w.PINK);
         var2.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var6,
            var31 + 28.0F,
            var5 + 12.0F,
            8.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         List var7 = this.playedAt >= 0.0 ? this.played : this.script.timeline();
         int var8 = var7.size();
         if (var8 != 0) {
            float var9 = 18.0F;
            float[] var10 = new float[var8];
            float var11 = 0.0F;

            for (int var12 = 0; var12 < var8; var12++) {
               var10[var12] = 12.0F + var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, ((b.s)var7.get(var12)).label(), 8.5F);
               var11 += var10[var12] + (var12 > 0 ? var9 : 0.0F);
            }

            float var32 = var11 + 28.0F;
            float var13 = this.stripW.value() <= 0.0F ? this.stripW.snap(var32).value() : this.stripW.target(var32).update(var1.dt);
            float var14 = var4 - var13 / 2.0F;
            this.strip[0] = var14;
            this.strip[1] = var5;
            this.strip[2] = var13;
            this.strip[3] = 24.0F;
            this.pill(var2, var14, var5, var13);
            float var15 = var5 + 12.0F;
            double var16 = this.playedAt >= 0.0 ? clock - this.playedAt : -1.0;
            float var18 = var4 - var11 / 2.0F;

            for (int var19 = 0; var19 < var8; var19++) {
               b.s var20 = (b.s)var7.get(var19);
               boolean var21 = var16 >= var20.at();
               float var22 = var21 && var19 < this.firedAt.length ? (float)(clock - this.firedAt[var19]) : 99.0F;
               float var23 = var21 ? (float)Math.exp(-var22 / 0.18F) : 0.0F;
               float var24 = var18 + 3.5F;
               if (var19 > 0) {
                  b.s var25 = (b.s)var7.get(var19 - 1);
                  float var26 = var18 - var9 + 3.0F;
                  float var27 = var18 - 3.0F;
                  var2.rect(var26, var15 - 0.5F, var27 - var26, 1.0F, 587202559);
                  if (var16 >= var25.at()) {
                     float var28 = clamp01((float)((var16 - var25.at()) / Math.max(0.05F, var20.at() - var25.at())));
                     var2.rect(var26, var15 - 0.75F, (var27 - var26) * var28, 1.5F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.85F));
                  }
               }

               if (var23 > 0.01F) {
                  var2.glowCircle(var24, var15, 3.5F + 3.0F * var23, 9.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.55F * var23));
               }

               var2.circle(var24, var15, 3.0F + 1.2F * var23, var21 ? dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, -1, 0.5F * var23) : 1090519039);
               var2.text(
                  dev.uwuclient.er.o.y.MEDIUM,
                  var20.label(),
                  var18 + 7.0F + 5.0F,
                  var15,
                  8.5F,
                  var21 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               var18 += var10[var19] + var9;
            }
         }
      }
   }

   private void pill(w var1, float var2, float var3, float var4) {
      var1.shadow(var2, var3, var4, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1342177280);
      var1.roundRect(var2, var3, var4, 24.0F, 12.0F, B0.m32(-703525600));
      var1.roundRectOutline(var2, var3, var4, 24.0F, 12.0F, 1.0F, 452984831);
   }

   private void hint(s var1, w var2, float var3, float var4) {
      boolean var5 = this.open && !this.turned && g.settled() && (this.settledAt < 0.0 || clock - this.settledAt < 9.0);
      float var6 = this.hintIn.target(var5 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt) * 0.6F);
      if (!(var6 <= 0.01F)) {
         String var7 = "Drag to look around  ·  Scroll to zoom  ·  Double-click to reset";
         float var8 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var7, 8.5F);
         float var9 = var8 + 40.0F;
         float var10 = 22.0F - (1.0F - var6) * 6.0F;
         float var11 = Math.max(var3, (var3 + this.edge - 16.0F) / 2.0F - var9 / 2.0F);
         var2.pushAlpha(var6 / Math.max(var4, 0.01F) * var4);
         this.pill(var2, var11, var10, var9);
         var2.icon("mouse", var11 + 16.0F, var10 + 12.0F, 11.0F, dev.uwuclient.e7.w.PURPLE);
         var2.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var7,
            var11 + 28.0F,
            var10 + 12.0F,
            8.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var2.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      if (!this.open) {
         return false;
      } else if (this.bar[2] > 0.0F && inside(this.bar, var1, var2)) {
         if (var3 == 0) {
            for (dev.uwuclient.ey.d.o var5 : this.chips()) {
               if (inside(var5.rect, var1, var2) && (var5 != this.reset || g.moved())) {
                  var5.press.snap(1.0F).target(0.0F);
                  var5.action.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var4 = System.currentTimeMillis();
         if (var3 == 0 && var4 - this.lastClick < 320L) {
            this.lastClick = 0L;
            if (g.moved()) {
               g.resetView();
               B0.m92(h.TAB, 1.1F);
            }

            return true;
         } else {
            this.lastClick = var4;
            this.dragging = true;
            this.lastX = var1;
            this.lastY = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.dragging) {
         float var3 = var1 - this.lastX;
         float var4 = var2 - this.lastY;
         this.lastX = var1;
         this.lastY = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            g.drag(var3, var4);
            this.turned = true;
            this.lastClick = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.dragging = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.open && var3 != 0.0) {
         g.zoom(var3);
         this.turned = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      if (!this.open) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.play.press.snap(1.0F).target(0.0F);
               this.play();
               return true;
            case 76:
               this.loopChip.action.run();
               return true;
            default:
               return false;
         }
      }
   }

   public void dev(String var1, String[] var2) {
      switch (var1) {
         case "play":
            this.play();
            break;
         case "moment":
            for (dev.uwuclient.ey.d.o var6 : this.moments) {
               if (var6.label.equalsIgnoreCase(var2[0])) {
                  var6.action.run();
               }
            }
            break;
         case "loop":
            this.loop = var2.length == 0 || Boolean.parseBoolean(var2[0]);
            break;
         case "orbit":
            g.drag(Float.parseFloat(var2[0]), Float.parseFloat(var2[1]));
            break;
         case "zoom":
            g.zoom(Double.parseDouble(var2[0]));
            break;
         case "reset":
            g.resetView();
            break;
         case "hold":
            g.hold(Float.parseFloat(var2[0]));
            break;
         case "done":
            this.closeRequested = true;
      }
   }

   public static dev.uwuclient.ey.d current() {
      return current;
   }

   public String describe() {
      return String.format(
         Locale.ROOT,
         "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s",
         this.module.id(),
         this.open,
         this.lent,
         this.playedAt >= 0.0 ? String.format(Locale.ROOT, "%.2f", clock - this.playedAt) : "no",
         this.loop,
         clock,
         g.describe()
      );
   }

   private static boolean inside(float[] var0, float var1, float var2) {
      return var0[2] > 0.0F && var1 >= var0[0] && var1 <= var0[0] + var0[2] && var2 >= var0[1] && var2 <= var0[1] + var0[3];
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static {
      ClientTickEvents.END_CLIENT_TICK.register(dev.uwuclient.ey.d::tick);
   }

   private record m(double at, Consumer<class_746> action) {
   }

   private static final class o {
      final String label;
      final String icon;
      final Runnable action;
      final float[] rect = new float[4];
      final z hover = z.smooth(0.0F);
      final z press = z.snappy(0.0F);

      o(String var1, String var2, Runnable var3) {
         this.label = var1;
         this.icon = var2;
         this.action = var3;
      }
   }
}