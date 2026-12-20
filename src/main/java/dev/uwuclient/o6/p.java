package dev.uwuclient.o6;

import com.google.gson.JsonObject;
import dev.uwuclient.qo;
import dev.uwuclient.e7.m.h;
import dev.uwuclient.eb.y;
import dev.uwuclient.en.e;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.ql.o;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import net.minecraft.class_1011;
import net.minecraft.class_11876;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_318;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;
import net.minecraft.class_746;

public final class p extends class_437 {
   private static final float MARGIN = 22.0F;
   private static final float RAIL_W = 318.0F;
   private static final float PAD = 18.0F;
   private static final float CHIP = 34.0F;
   private static final float CARD_GAP = 10.0F;
   private static final float CARD_H = 118.0F;
   private static final float ART_H = 86.0F;
   private static final float SWATCH_R = 10.5F;
   private static final int LILAC = -4222985;
   private static final int[] DROPS = new int[]{-4222985, -7359233, -8395822, -24652, -11654, -790785};
   private static final String[] DROP_NAMES = new String[]{"Lilac", "Sky", "Mint", "Rose", "Honey", "Pearl"};
   private static final float STAND_X = -0.22F;
   private static final float STAND_Y = 0.02F;
   private static final float[] FRAMES = new float[]{0.5625F, 1.0F, 1.7777778F};
   private static final String[] FRAME_NAMES = new String[]{"9:16", "1:1", "16:9"};
   private static final float FIT_LENGTH = 6.5F;
   static final float[] FIT = new float[]{1.0F, 0.78F, -4.0F, 6.0F, 0.06F, -0.06F};
   static float fitHold = -1.0F;
   private static final DateTimeFormatter SHOT_NAME = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH.mm.ss", Locale.ROOT);
   static p current;
   private final class_437 parent;
   private final dev.uwuclient.e7.e.s f = new dev.uwuclient.e7.e.s();
   private final s body = new s();
   private final g handles = new g();
   private p.j page;
   private d.p selected;
   private float time;
   private boolean pointerDown;
   private boolean closing;
   private float closingFor;
   private boolean opened;
   private final z railIn = new z(0.0F, 160.0F, 25.0F);
   private final z tabPill = new z(0.0F, 340.0F, 30.0F);
   private final z[] tabHover = new z[]{z.smooth(0.0F), z.smooth(0.0F), z.smooth(0.0F)};
   private final float[][] tabRect = new float[3][4];
   private final z[] scroll = new z[]{z.snappy(0.0F), z.snappy(0.0F), z.snappy(0.0F)};
   private final float[] scrollTarget = new float[3];
   private final float[] scrollMax = new float[3];
   private float viewTop;
   private float viewBottom;
   private float cardW = 136.0F;
   private final z headerSwap = new z(1.0F, 260.0F, 24.0F);
   private final Map<Object, Object> widgets = new HashMap<>();
   private final List<p.l> rows = new ArrayList<>();
   private dev.uwuclient.e7.m.z sliding;
   private final float[][] swatchRect = new float[DROPS.length + 1][4];
   private final z[] swatchHover = new z[DROPS.length + 1];
   private float rowsTop;
   private final z wearHover = z.smooth(0.0F);
   private final z backHover = z.smooth(0.0F);
   private final float[] wearRect = new float[4];
   private final float[] backRect = new float[4];
   private final z dim = z.smooth(0.0F);
   private final z[] spotGlow = new z[((d.n[])EnumValues.values(d.n.class)).length];
   private final z[] spotHot = new z[((d.n[])EnumValues.values(d.n.class)).length];
   private d.n pointedSpot;
   private d.p pressItem;
   private int pressIndex = -1;
   private int pressDrop = -1;
   private float pressX;
   private float pressY;
   private d.p dragItem;
   private int dragIndex = -1;
   private int dragColour;
   private boolean dragFollows;
   private float ghostX;
   private float ghostY;
   private float ghostTilt;
   private final z magnet = z.smooth(0.0F);
   private final z lift = new z(0.0F, 300.0F, 24.0F);
   private d.n over;
   private boolean tried;
   private boolean triedWasOn;
   private int triedFrom;
   private d.p displaced;
   private g.l holding;
   private g.l pointedHandle;
   private float nextRing;
   private float nextSpread;
   private float nextHandleFx;
   private boolean orbiting;
   private float lastX;
   private float lastY;
   private float returnAt = -1.0F;
   private final List<p.q> flies = new ArrayList<>();
   private final List<p.t> splashes = new ArrayList<>();
   private final p.a[] pills = new p.a[((d.n[])EnumValues.values(d.n.class)).length];
   private p.m toast;
   private dev.uwuclient.o6.j.c changing;
   private float change = -1.0F;
   private final boolean[] changed = new boolean[((d.n[])EnumValues.values(d.n.class)).length];
   private dev.uwuclient.o6.j.c capturing;
   private float captureAt;
   private final z saveHover = z.smooth(0.0F);
   private final float[] saveRect = new float[4];
   private dev.uwuclient.o6.j.c renaming;
   private h nameField;
   private String nameDraft = "";
   private int frame;
   private boolean dof;
   private dev.uwuclient.er.m.t lastShot;
   private float lastShotAspect = 1.0F;
   private final z shotIn = new z(0.0F, 220.0F, 22.0F);
   private final z flash = new z(0.0F, 260.0F, 28.0F);
   private boolean shooting;
   private float fit = -1.0F;
   private final z shutterHover = z.smooth(0.0F);
   private final z fitHover = z.smooth(0.0F);
   private final z dofHover = z.smooth(0.0F);
   private final z[] frameHover = new z[]{z.smooth(0.0F), z.smooth(0.0F), z.smooth(0.0F)};
   private final float[] shutterRect = new float[4];
   private final float[] fitRect = new float[4];
   private final float[] dofRect = new float[4];
   private final float[][] frameRect = new float[3][4];
   private final dev.uwuclient.e7.m.p dofSwitch = new dev.uwuclient.e7.m.p(false);
   private final List<Object[]> laterSplashes = new ArrayList<>();
   private final List<Object[]> laterForget = new ArrayList<>();

   public p(class_437 var1, p.j var2) {
      super(class_2561.method_43470("Closet"));
      this.parent = var1;
      this.page = var2;
      this.tabPill.snap(var2.ordinal());

      for (int var3 = 0; var3 < this.spotGlow.length; var3++) {
         this.spotGlow[var3] = z.smooth(0.0F);
         this.spotHot[var3] = z.smooth(0.0F);
      }

      for (int var5 = 0; var5 < this.swatchHover.length; var5++) {
         this.swatchHover[var5] = z.smooth(0.0F);
      }

      this.selected = d.items().getFirst();

      for (d.p var4 : d.items()) {
         if (var4.on()) {
            this.selected = var4;
            break;
         }
      }
   }

   public static void open(class_437 var0, p.j var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && !d.items().isEmpty()) {
         var2.method_1507(new p(var0, var1));
      }
   }

   protected void method_25426() {
      if (!this.opened) {
         this.opened = true;
         current = this;
         dev.uwuclient.o6.j.load();
         d.begin();
         B0.m44();
         B0.m45(-0.22F, 0.02F);
         B0.m37(dev.uwuclient.or.h.OPEN);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   public void method_25432() {
      if (!this.closing) {
         this.cancelDrag();
         d.wearAll();
         B0.m46();
         dev.uwuclient.e5.p.save();
      }

      o.orbit(0.0, 0.0, 0.0, 0.0);
      this.setDof(false);
      if (this.lastShot != null) {
         this.lastShot.close();
         this.lastShot = null;
      }

      if (current == this) {
         current = null;
      }
   }

   public void method_25419() {
      this.leave(true);
   }

   void leave(boolean var1) {
      if (!this.closing) {
         this.cancelDrag();
         this.stopRename(true);
         if (var1) {
            d.wearAll();
            B0.m47(dev.uwuclient.or.h.SELECT, 1.05F, 0.8F);
         } else {
            d.giveBack();
            B0.m37(dev.uwuclient.or.h.CLOSE);
         }

         dev.uwuclient.e5.p.save();
         this.closing = true;
         this.closingFor = 0.0F;
         this.fit = -1.0F;
         B0.m46();
      }
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      dev.uwuclient.er.t var5 = dev.uwuclient.er.t.get();
      float var6 = Math.min(0.1F, var5.delta());
      this.time += var6;
      class_310 var7 = this.field_22787;
      class_746 var8 = var7.field_1724;
      if (var8 == null) {
         var7.method_1507(null);
      } else {
         if (this.capturing != null && this.time >= this.captureAt) {
            this.capture();
         }

         if (this.shooting) {
            this.shooting = false;
            this.takePhoto();
         }

         var5.setUserScale(y.INTERFACE.scale.floatValue());
         w var9 = var5.canvas();
         float var10 = var5.mouseX();
         float var11 = var5.mouseY();
         this.f.begin(var9, var5.time(), var6, var10, var11, this.pointerDown);
         float var12 = var9.width();
         float var13 = var9.height();
         if (this.closing) {
            this.closingFor += var6;
            if (this.closingFor > 0.45F) {
               var7.method_1507(this.parent);
               return;
            }
         }

         boolean var14 = this.fit >= 0.0F;
         float var15 = this.railIn.target(!this.closing && !var14 && B0.m48() > 0.2F ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.MENU.dt(var6));
         B0.m45(var14 ? 0.0F : -0.22F * Math.max(var15, 0.0F), var14 ? this.fitFrameY() : 0.02F);
         this.body.find(var8, var7.method_61966().method_60637(false), var12, var13);
         this.updateDrag(var6);
         this.updateWorn(var6);
         if (this.returnAt > 0.0F
            && this.time >= this.returnAt
            && this.dragItem == null
            && this.dragColour == 0
            && this.holding == null
            && this.changing == null
            && this.fit < 0.0F) {
            this.returnAt = -1.0F;
            this.aimAt(this.selected, false);
         }

         this.updateChange(var6);
         this.updateFit(var6);
         float var16 = this.dim.target(this.dragItem == null && this.dragColour == 0 ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.MENU.dt(var6));
         if (var16 > 0.002F && this.body.known) {
            float var17 = (this.body.top + this.body.bottom) / 2.0F;
            float var18 = this.body.bottom - this.body.top;
            var9.rect(0.0F, 0.0F, var12, var13, v.withAlpha(-16448498, 0.2F * var16));
            var9.glowCircle(this.body.x, var17, var18 * 0.45F, var18 * 0.95F, v.withAlpha(B0.m49(), 0.08F * var16));
         }

         if (this.page == p.j.PHOTO) {
            this.photoOverlay(var9, var12, var13, var15);
         }

         this.drawChange(var9);
         this.drawSpots(var9, var6);
         boolean var20 = this.page == p.j.WARDROBE
            && this.dragItem == null
            && this.dragColour == 0
            && this.changing == null
            && !var14
            && !this.closing
            && var15 > 0.5F;
         this.handles.update(this.body, var20 ? this.selected : null, this.holding, var6);
         this.pointedHandle = this.holding != null
            ? this.holding
            : (this.interactive() && !this.overRail(var10) && !this.overBar(var10, var11) ? this.handles.at(var10, var11) : null);
         if (this.pointedHandle != null) {
            this.f.claim(this.pointedHandle, dev.uwuclient.e7.e.s.a.HAND);
         }

         this.handles.draw(var9, this.body, this.pointedHandle, var6);
         this.drawSplashes(var9, var6);
         this.drawPills(var9, var6);
         this.drawRail(var9, var12, var13, var15, var6);
         this.drawBar(var9, var12, var13, var15, var6);
         this.drawFlies(var9, var6);
         this.drawGhost(var9, var6);
         this.drawToast(var9, var12, var13, var6);
         float var21 = this.flash.target(0.0F).update(var6);
         if (var21 > 0.002F) {
            var9.rect(0.0F, 0.0F, var12, var13, v.withAlpha(-1, 0.85F * var21));
         }

         if (var14) {
            this.fitOverlay(var9, var12, var13);
         }

         dev.uwuclient.e7.e.s.a var19 = this.dragItem == null && this.dragColour == 0
            ? (this.holding != null ? dev.uwuclient.e7.e.s.a.MOVE : this.f.cursor())
            : dev.uwuclient.e7.e.s.a.MOVE;
         switch (var19) {
            case HAND:
               var1.method_74037(class_11876.field_62455);
               break;
            case MOVE:
               var1.method_74037(class_11876.field_62458);
         }
      }
   }

   private void updateWorn(float var1) {
      d.p var2 = d.byKey("rings");
      d.p var3 = d.byKey("trail");
      d.p var4 = d.byKey("wings");
      boolean var5 = !this.closing && this.fit < 0.0F;
      if (var2 != null && var2.on() && var5 && this.time >= this.nextRing) {
         d.ring();
         this.nextRing = this.time + (this.holding != null && this.holding.item == var2 ? 0.45F : 2.3F);
      }

      if (var3 != null && this.body.known) {
         o.orbit(this.body.feetX, this.body.feetY, this.body.feetZ, var3.on() && var5 ? 1.45 * this.body.tall / 1.8 : 0.0);
      }

      if (var4 != null && var4.on() && this.selected == var4 && this.page == p.j.WARDROBE && var5 && this.time >= this.nextSpread) {
         e.preview(dev.uwuclient.en.t.b.SPREAD, 1.3F);
         this.nextSpread = this.time + 0.9F;
      }

      for (d.p var7 : d.items()) {
         var7.worn.target(var7.on() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1));
      }
   }

   private d.n spotAt(float var1, float var2, Predicate<d.n> var3) {
      if (!this.body.known) {
         return null;
      } else {
         d.n var4 = null;
         float var5 = 1.0F;

         for (d.n var9 : new d.n[]{d.n.HEAD, d.n.BACK, d.n.FEET, d.n.BODY, d.n.PATH}) {
            if (var3.test(var9)) {
               float var10 = this.body.inside(var9, var1, var2) / (var9 != d.n.FEET && var9 != d.n.HEAD ? 1.15F : 1.35F);
               if (var10 < var5) {
                  var5 = var10;
                  var4 = var9;
               }
            }
         }

         if (var4 == null && var3.test(d.n.AROUND) && this.body.inside(d.n.AROUND, var1, var2) < 1.0F) {
            var4 = d.n.AROUND;
         }

         return var4;
      }
   }

   private boolean accepts(d.n var1) {
      if (this.dragItem != null) {
         return this.dragItem.spot == var1;
      } else {
         if (this.dragColour != 0) {
            for (d.p var3 : d.items()) {
               if (var3.spot == var1 && var3.on() && var3.tint != null && var3.tint.takes()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private void drawSpots(w var1, float var2) {
      if (!this.body.known) {
         this.pointedSpot = null;
      } else {
         int var3 = B0.m49();
         boolean var4 = this.dragItem != null || this.dragColour != 0;
         d.n var5 = !var4
               && this.holding == null
               && this.pointedHandle == null
               && this.page == p.j.WARDROBE
               && this.changing == null
               && this.fit < 0.0F
               && this.interactive()
               && !this.overRail(this.f.mouseX)
               && !this.overBar(this.f.mouseX, this.f.mouseY)
            ? this.spotAt(this.f.mouseX, this.f.mouseY, var0 -> d.on(var0) != null)
            : null;
         this.pointedSpot = var5;

         for (d.n var9 : (d.n[])((d.n[])EnumValues.values(d.n.class))) {
            int var10 = var9.ordinal();
            boolean var11 = var4 && this.accepts(var9) || var9 == var5;
            float var12 = this.spotGlow[var10].target(var11 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var2));
            float var13 = this.spotHot[var10].target(var9 != this.over && var9 != var5 ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var2));
            if (!(var12 < 0.003F)) {
               float[] var14 = this.body.spots[var10];
               var1.pushAlpha(var12);
               float var15 = 1.0F + 0.03F * (float)Math.sin(this.time * 3.1F + var10);
               if (var9 != d.n.FEET && var9 != d.n.PATH) {
                  float var21 = var14[2] * var15;
                  float var17 = var14[3] * var15;
                  float var24 = Math.max(var21, var17);
                  var1.push();
                  var1.translate(var14[0], var14[1]);
                  var1.scale(var21 / var24, var17 / var24);
                  var1.glowCircle(0.0F, 0.0F, var24 * 0.55F, var24 * 1.2F, v.withAlpha(var3, (var9 == d.n.AROUND ? 0.04F : 0.07F) + 0.18F * var13));
                  if (var9 != d.n.AROUND && var9 != d.n.BODY) {
                     var1.circle(0.0F, 0.0F, var24, v.withAlpha(var3, 0.05F + 0.08F * var13));
                  }

                  var1.pop();
                  float var19 = var9 != d.n.AROUND && var9 != d.n.BODY ? 0.4F + 0.5F * var13 : 0.22F + 0.38F * var13;
                  ellipse(var1, var14[0], var14[1], var21, var17, 0.0F, 1.0F, 1.2F + 1.0F * var13, v.withAlpha(v.lerp(var3, -1, 0.35F * var13), var19));
                  float var28 = (this.time * 0.25F + var10 * 0.19F) % 1.0F;
                  ellipse(var1, var14[0], var14[1], var21, var17, var28, var28 + 0.14F + 0.11F * var13, 1.7F + var13, v.withAlpha(-1, 0.25F + 0.45F * var13));
               } else {
                  double var16 = (var9 == d.n.FEET ? 0.62 : 1.45) * this.body.tall / 1.8 * var15;
                  double var18 = this.body.feetY + 0.03;
                  this.body
                     .circle(var1, this.body.feetX, var18, this.body.feetZ, var16, 0.0F, 1.0F, 7.0F + 5.0F * var13, v.withAlpha(var3, 0.08F + 0.12F * var13));
                  this.body
                     .circle(
                        var1,
                        this.body.feetX,
                        var18,
                        this.body.feetZ,
                        var16,
                        0.0F,
                        1.0F,
                        1.3F + 1.1F * var13,
                        v.withAlpha(v.lerp(var3, -1, 0.35F * var13), 0.45F + 0.45F * var13)
                     );
                  float var20 = (this.time * 0.22F + var10 * 0.2F) % 1.0F;
                  this.body
                     .circle(
                        var1,
                        this.body.feetX,
                        var18,
                        this.body.feetZ,
                        var16,
                        var20,
                        var20 + 0.14F + 0.1F * var13,
                        2.2F + var13,
                        v.withAlpha(-1, 0.3F + 0.5F * var13)
                     );
                  if (var9 == d.n.FEET) {
                     var1.push();
                     var1.translate(var14[0], var14[1]);
                     var1.scale(1.0F, Math.max(0.15F, var14[3] / Math.max(1.0F, var14[2])));
                     var1.glowCircle(0.0F, 0.0F, var14[2] * 0.5F, var14[2] * 1.1F, v.withAlpha(var3, 0.06F + 0.14F * var13));
                     var1.pop();
                  }
               }

               String var22 = var9.label;
               String var23 = null;
               if (!var4) {
                  d.p var25 = this.wornOn(var9);
                  if (var25 != null) {
                     var22 = B0.m50(var25.name) + "  ·  " + B0.m50(var25.designName());
                     var23 = "Scroll to change  ·  click to adjust";
                  }
               }

               String var26 = var5 == var9 ? var23 : null;
               if (this.pills[var10] == null) {
                  if (var9 != d.n.AROUND && var9 != d.n.BODY) {
                     float var27 = switch (var9) {
                        case FEET, PATH, BACK -> var14[1] + var14[3] + (var26 != null ? 26 : 18);
                        default -> var14[1] - var14[3] - (var26 != null ? 24 : 16);
                     };
                     this.labelPill(var1, var22, var14[0], var27, var13, var26, true);
                  } else {
                     this.labelPill(var1, var22, var14[0] + var14[2] + 12.0F, var9 == d.n.BODY ? var14[1] - var14[3] * 0.35F : var14[1], var13, var26, false);
                  }
               }

               var1.popAlpha();
            }
         }
      }
   }

   private static void ellipse(w var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      int var9 = Math.max(3, Math.round(72.0F * (var6 - var5)));
      float var10 = 0.0F;
      float var11 = 0.0F;

      for (int var12 = 0; var12 <= var9; var12++) {
         double var13 = (var5 + (var6 - var5) * var12 / var9) * Math.PI * 2.0 - (Math.PI / 2);
         float var15 = var1 + (float)Math.cos(var13) * var3;
         float var16 = var2 + (float)Math.sin(var13) * var4;
         if (var12 > 0) {
            var0.line(var10, var11, var15, var16, var7, var8);
         }

         var10 = var15;
         var11 = var16;
      }
   }

   private d.p wornOn(d.n var1) {
      return this.selected.spot == var1 && this.selected.on() ? this.selected : d.on(var1);
   }

   private void labelPill(w var1, String var2, float var3, float var4, float var5, String var6, boolean var7) {
      float var8 = 11.5F;
      float var9 = 9.5F;
      float var10 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var2, var8);
      float var11 = var6 == null ? 0.0F : var1.textWidth(dev.uwuclient.er.o.y.REGULAR, var6, var9);
      float var12 = Math.max(var10, var11) + 26.0F;
      float var13 = var6 == null ? 24.0F : 40.0F;
      float var14 = var7 ? var3 - var12 / 2.0F : var3;
      float var15 = var4 - var13 / 2.0F;
      float var16 = Math.min(var13 / 2.0F, 12.0F);
      var1.roundRect(var14, var15, var12, var13, var16, v.withAlpha(-15725538, 0.82F));
      var1.roundRectOutline(var14, var15, var12, var13, var16, 1.0F, v.withAlpha(B0.m49(), 0.25F + 0.45F * var5));
      float var17 = var14 + var12 / 2.0F;
      float var18 = var6 == null ? var4 : var15 + 13.0F;
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var2,
         var17,
         var18,
         var8,
         v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, 0.4F + 0.6F * var5),
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var6 != null) {
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            var6,
            var17,
            var15 + var13 - 12.0F,
            var9,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void aimAt(d.p var1, boolean var2) {
      switch (var1.spot) {
         case FEET:
            B0.m53();
            break;
         case PATH:
            B0.m54();
            break;
         case BACK:
            B0.m52();
            break;
         case HEAD:
            B0.m51();
            break;
         case BODY:
            B0.m55(0.0F, 2.0F, var2 ? 0.86F : 0.95F);
            break;
         default:
            B0.m56();
      }
   }

   private void updateDrag(float var1) {
      float var2 = this.f.mouseX;
      float var3 = this.f.mouseY;
      if ((this.pressItem != null || this.pressDrop >= 0) && Math.hypot(var2 - this.pressX, var3 - this.pressY) > 7.0) {
         this.startDrag();
      }

      if (this.dragItem == null && this.dragColour == 0) {
         this.magnet.target(0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1));
         this.over = null;
      } else {
         d.n var4 = this.spotAt(var2, var3, this::accepts);
         this.over = var4;
         float var5 = this.magnet.target(var4 != null ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1));
         float var6 = var2;
         float var7 = var3;
         if (var4 != null) {
            var6 = var2 + (this.body.spotX(var4) - var2) * 0.45F * var5;
            var7 = var3 + (this.body.spotY(var4) - var3) * 0.45F * var5;
         }

         float var8 = 1.0F - (float)Math.exp(-var1 * 22.0F);
         float var9 = this.ghostX;
         this.ghostX = this.ghostX + (var6 - this.ghostX) * var8;
         this.ghostY = this.ghostY + (var7 - this.ghostY) * var8;
         float var10 = var1 > 0.0F ? (this.ghostX - var9) / var1 : 0.0F;
         this.ghostTilt = this.ghostTilt + (class_3532.method_15363(var10 * 4.5E-4F, -0.22F, 0.22F) - this.ghostTilt) * (1.0F - (float)Math.exp(-var1 * 10.0F));
         if (this.dragItem != null) {
            if (var4 != null && !this.tried && var5 > 0.3F) {
               this.tryOn(var4);
            } else if (var4 == null && this.tried) {
               this.untry();
               B0.m47(dev.uwuclient.or.h.COLLAPSE, 1.1F, 0.5F);
            }
         }
      }
   }

   private void tryOn(d.n var1) {
      d.p var2 = this.dragItem;
      if (var2 != null) {
         this.tried = true;
         this.triedWasOn = var2.on();
         this.triedFrom = var2.chosen();
         d.p var3 = d.clash(var2);
         if (var3 != null) {
            this.displaced = var3;
            d.takeOff(var3);
         }

         var2.design.select(this.dragIndex);
         if (this.triedWasOn) {
            var2.changed.run();
         } else {
            d.putOn(var2, true);
         }

         this.splash(var1, B0.m49());
         B0.m47(dev.uwuclient.or.h.EXPAND, 1.15F, 0.55F);
      }
   }

   private void untry() {
      d.p var1 = this.dragItem;
      if (var1 != null && this.tried) {
         this.tried = false;
         var1.design.select(this.triedFrom);
         if (!this.triedWasOn) {
            d.takeOff(var1);
         }

         if (this.displaced != null) {
            d.putOn(this.displaced, false);
            this.displaced = null;
         }
      }
   }

   private void startDrag() {
      if (this.pressItem != null) {
         this.dragItem = this.pressItem;
         this.dragIndex = this.pressIndex;
         float[] var1 = this.dragItem.cards[this.dragIndex];
         this.ghostX = var1[0] + var1[2] / 2.0F;
         this.ghostY = var1[1] + var1[3] / 2.0F;
         this.dragItem.away = this.dragIndex;
         this.tried = false;
         this.displaced = null;
         this.aimAt(this.dragItem, true);
      } else {
         this.dragColour = this.pressDrop == 0 ? B0.m49() : DROPS[this.pressDrop - 1];
         this.dragFollows = this.pressDrop == 0;
         float[] var2 = this.swatchRect[this.pressDrop];
         this.ghostX = var2[0] + var2[2] / 2.0F;
         this.ghostY = var2[1] + var2[3] / 2.0F;
      }

      this.pressItem = null;
      this.pressIndex = -1;
      this.pressDrop = -1;
      this.returnAt = -1.0F;
      this.lift.snap(0.0F).target(1.0F);
      B0.m47(dev.uwuclient.or.h.CLICK, 1.2F, 0.6F);
   }

   private void drop() {
      d.n var1 = this.over;
      if (this.dragItem != null) {
         d.p var2 = this.dragItem;
         int var3 = this.dragIndex;
         if (this.tried && var1 != null) {
            if (this.displaced != null) {
               this.flyToChip(this.displaced, this.body.spotX(var1), this.body.spotY(var1));
            }

            float var4 = this.ghostScale();
            this.flies
               .add(new p.q(var2, var3, 0, this.ghostX, this.ghostY, this.body.spotX(var1), this.body.spotY(var1), var4, 0.05F, 0.2F, new float[1], () -> {
                  var2.away = -1;
                  var2.bump.impulse(6.0F);
               }));
            this.selectItem(var2, false);
            this.pill(var1, var2.name, var2.designName());
            this.returnAt = this.time + 1.7F;
            B0.m47(dev.uwuclient.or.h.SELECT, 1.1F, 0.75F);
         } else {
            this.flyHome(var2, var3, this.ghostX, this.ghostY, this.ghostScale());
            this.returnAt = this.time + 0.4F;
            B0.m47(dev.uwuclient.or.h.COLLAPSE, 1.0F, 0.5F);
         }
      } else if (this.dragColour != 0) {
         d.p var5 = null;
         if (var1 != null) {
            for (d.p var7 : d.items()) {
               if (var7.spot == var1 && var7.on() && var7.tint != null && var7.tint.takes()) {
                  var5 = var7;
                  if (var7 == this.selected) {
                     break;
                  }
               }
            }
         }

         if (var5 != null && var5.tint != null) {
            this.colour(var5, this.dragColour, this.dragFollows);
            this.splash(var1, this.dragColour);
            this.later(0.12F, var1, this.dragColour);
            this.pill(var1, var5.name, this.dragFollows ? "Accent colour" : hex(this.dragColour));
         } else {
            this.flies.add(new p.q(null, -1, this.dragColour, this.ghostX, this.ghostY, this.ghostX, this.ghostY, 1.0F, 0.0F, 0.25F, new float[1], null));
         }
      }

      this.dragItem = null;
      this.dragIndex = -1;
      this.dragColour = 0;
      this.over = null;
      this.tried = false;
      this.displaced = null;
   }

   private void cancelDrag() {
      if (this.dragItem != null) {
         this.untry();
         this.dragItem.away = -1;
      }

      this.dragItem = null;
      this.dragIndex = -1;
      this.dragColour = 0;
      this.pressItem = null;
      this.pressIndex = -1;
      this.pressDrop = -1;
      this.tried = false;
      this.displaced = null;
      if (this.holding != null) {
         this.holding = null;
      }

      if (this.sliding != null) {
         this.sliding.mouseUp();
         this.sliding = null;
      }

      this.orbiting = false;
   }

   private void colour(d.p var1, int var2, boolean var3) {
      if (var1.tint != null) {
         if (var3) {
            var1.tint.follow();
         } else {
            var1.tint.set(var2);
         }

         var1.changed.run();
         B0.m47(dev.uwuclient.or.h.SELECT, 1.25F, 0.7F);
      }
   }

   private void flyHome(d.p var1, int var2, float var3, float var4, float var5) {
      if (var1 != this.selected) {
         var1.away = -1;
         this.flyToChip(var1, var3, var4);
      } else {
         float[] var6 = var1.cards[var2];
         this.flies.add(new p.q(var1, var2, 0, var3, var4, var6[0] + var6[2] / 2.0F, var6[1] + var6[3] / 2.0F, var5, 1.0F, 0.42F, new float[1], () -> {
            var1.away = -1;
            var1.bump.impulse(5.0F);
         }));
      }
   }

   private void flyToChip(d.p var1, float var2, float var3) {
      float[] var4 = var1.chipRect;
      this.flies
         .add(
            new p.q(var1, -1, 0, var2, var3, var4[0] + var4[2] / 2.0F, var4[1] + var4[3] / 2.0F, 1.0F, 0.55F, 0.5F, new float[1], () -> var1.bump.impulse(7.0F))
         );
   }

   private void clickCard(d.p var1, int var2) {
      if (this.body.known) {
         if (var1.on() && var1.chosen() == var2) {
            d.takeOff(var1);
            this.splash(var1.spot, -1);
            B0.m47(dev.uwuclient.or.h.COLLAPSE, 1.0F, 0.6F);
         } else {
            this.aimAt(var1, true);
            float[] var3 = var1.cards[var2];
            var1.away = var2;
            d.n var4 = var1.spot;
            this.flies
               .add(
                  new p.q(
                     var1,
                     var2,
                     0,
                     var3[0] + var3[2] / 2.0F,
                     var3[1] + var3[3] / 2.0F,
                     this.body.spotX(var4),
                     this.body.spotY(var4),
                     1.0F,
                     0.3F,
                     0.5F,
                     new float[1],
                     () -> {
                        var1.away = -1;
                        d.p var4x = d.clash(var1);
                        if (var4x != null) {
                           d.takeOff(var4x);
                           this.flyToChip(var4x, this.body.spotX(var4), this.body.spotY(var4));
                        }

                        boolean var5 = var1.on();
                        var1.design.select(var2);
                        if (var5) {
                           var1.changed.run();
                        } else {
                           d.putOn(var1, true);
                        }

                        var1.bump.impulse(6.0F);
                        this.splash(var4, B0.m49());
                        this.pill(var4, var1.name, var1.designName());
                        this.returnAt = this.time + 1.7F;
                        B0.m47(dev.uwuclient.or.h.SELECT, 1.1F, 0.75F);
                     }
                  )
               );
            B0.m47(dev.uwuclient.or.h.CLICK, 1.15F, 0.6F);
         }
      }
   }

   private void splash(d.n var1, int var2) {
      if (var1 != null && this.body.known) {
         this.splashes.add(new p.t(this.body.spotX(var1), this.body.spotY(var1), Math.min(90.0F, this.body.spotR(var1)), var2, new float[1]));
      }
   }

   private void later(float var1, d.n var2, int var3) {
      this.laterSplashes.add(new Object[]{this.time + var1, var2, var3});
   }

   private void pill(d.n var1, String var2, String var3) {
      this.pills[var1.ordinal()] = new p.a(var2, var3, new float[1]);
   }

   private float ghostScale() {
      float var1 = this.lift.value();
      float var2 = this.magnet.value();
      return (0.92F + 0.12F * var1) * (1.0F - 0.55F * var2);
   }

   private void drawGhost(w var1, float var2) {
      this.lift.update(var2);
      Iterator var3 = this.laterSplashes.iterator();

      while (var3.hasNext()) {
         Object[] var4 = (Object[])var3.next();
         if (this.time >= (Float)var4[0]) {
            var3.remove();
            this.splash((d.n)var4[1], (Integer)var4[2]);
         }
      }

      if (this.dragItem != null || this.dragColour != 0) {
         float var5 = this.magnet.value();
         float var6 = 1.0F - 0.7F * var5;
         if (this.dragItem != null) {
            this.cardGhost(var1, this.dragItem, this.dragIndex, this.ghostX, this.ghostY, this.ghostScale(), var6, this.ghostTilt);
         } else {
            this.dropGhost(var1, this.dragColour, this.ghostX, this.ghostY, this.ghostScale() * 1.3F, var6);
         }
      }
   }

   private void cardGhost(w var1, d.p var2, int var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = this.cardW;
      float var10 = 118.0F;
      var1.pushAlpha(var7);
      var1.push();
      var1.translate(var4, var5);
      var1.rotate(var8);
      var1.scale(var6);
      var1.shadow(-var9 / 2.0F, -var10 / 2.0F + 8.0F, var9, var10, 14.0F, 28.0F, Integer.MIN_VALUE);
      var1.roundRect(-var9 / 2.0F, -var10 / 2.0F, var9, var10, 13.0F, B0.m32(-233697506));
      this.art(var1, var2, var3, -var9 / 2.0F, -var10 / 2.0F, var9, 1.0F, true);
      var1.roundRectOutline(-var9 / 2.0F, -var10 / 2.0F, var9, var10, 13.0F, 1.3F, v.withAlpha(B0.m49(), 0.8F));
      var1.pop();
      var1.popAlpha();
   }

   private void tileGhost(w var1, d.p var2, float var3, float var4, float var5, float var6) {
      float var7 = 34.0F * var5;
      var1.pushAlpha(var6);
      var1.shadow(var3 - var7 / 2.0F, var4 - var7 / 2.0F + 4.0F, var7, var7, var7 * 0.32F, 14.0F, 1610612736);
      int var8 = B0.m49();
      var1.roundRectGradient(var3 - var7 / 2.0F, var4 - var7 / 2.0F, var7, var7, var7 * 0.32F, 135.0F, v.lerp(var8, -1, 0.12F), v.lerp(var8, -16053995, 0.5F));
      var1.icon(var2.icon, var3, var4, var7 * 0.46F, -1);
      var1.popAlpha();
   }

   private void dropGhost(w var1, int var2, float var3, float var4, float var5, float var6) {
      var1.pushAlpha(var6);
      var1.glowCircle(var3, var4, 10.5F * var5, 29.4F * var5, v.withAlpha(var2, 0.35F));
      var1.circle(var3, var4, 10.5F * var5, var2);
      var1.ring(var3, var4, 10.5F * var5, 1.5F, -855638017);
      var1.popAlpha();
   }

   private void drawFlies(w var1, float var2) {
      ArrayList<Runnable> var3 = new ArrayList<>();
      Iterator var4 = this.flies.iterator();

      while (var4.hasNext()) {
         p.q var5 = (p.q)var4.next();
         var5.age[0] = var5.age[0] + var2;
         float var6 = Math.min(1.0F, var5.age[0] / var5.length);
         float var7 = dev.uwuclient.ex.s.EMPHASIZED.apply(var6);
         float var8 = class_3532.method_16439(var7, var5.x0, var5.x1);
         float var9 = class_3532.method_16439(var7, var5.y0, var5.y1) - (float)Math.sin(var6 * Math.PI) * (var5.index >= 0 ? 26 : 40);
         float var10 = class_3532.method_16439(var7, var5.s0, var5.s1);
         if (var5.item != null && var5.index >= 0) {
            this.cardGhost(var1, var5.item, var5.index, var8, var9, var10, var6 < 0.85F ? 1.0F : (1.0F - var6) / 0.15F, 0.0F);
         } else if (var5.item != null) {
            this.tileGhost(var1, var5.item, var8, var9, var10, var6 < 0.85F ? 1.0F : (1.0F - var6) / 0.15F);
         } else {
            this.dropGhost(var1, var5.colour, var8, var9, Math.max(0.0F, var10), 1.0F - var6);
         }

         if (var6 >= 1.0F) {
            var4.remove();
            if (var5.done != null) {
               var3.add(var5.done);
            }
         }
      }

      var3.forEach(Runnable::run);
   }

   private void drawSplashes(w var1, float var2) {
      Iterator var3 = this.splashes.iterator();

      while (var3.hasNext()) {
         p.t var4 = (p.t)var3.next();
         var4.age[0] = var4.age[0] + var2;
         float var5 = var4.age[0] / 0.75F;
         if (var5 >= 1.0F) {
            var3.remove();
         } else {
            float var6 = dev.uwuclient.ex.s.CUBIC_OUT.apply(var5);
            float var7 = var4.r * (0.6F + 1.3F * var6);
            var1.ring(var4.x, var4.y, var7, 2.4F * (1.0F - var5) + 0.6F, v.withAlpha(var4.colour, 0.85F * (1.0F - var5)));
            var1.glowCircle(var4.x, var4.y, var7 * 0.5F, var7, v.withAlpha(var4.colour, 0.2F * (1.0F - var5)));
         }
      }
   }

   private void drawPills(w var1, float var2) {
      for (int var3 = 0; var3 < this.pills.length; var3++) {
         p.a var4 = this.pills[var3];
         if (var4 != null) {
            var4.age[0] = var4.age[0] + var2;
            float var5 = var4.age[0];
            if (!(var5 > 2.2F) && this.body.known) {
               float var6 = Math.min(1.0F, var5 / 0.18F) * Math.min(1.0F, (2.2F - var5) / 0.4F);
               float[] var7 = this.body.spots[var3];
               float var8 = var7[0] + Math.min(var7[2], 120.0F) + 26.0F;
               float var9 = var7[1] - 6.0F - 6.0F * (1.0F - Math.min(1.0F, var5 / 0.25F));
               var1.pushAlpha(var6);
               float var10 = Math.max(
                  var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var4.text, 13.0F), var1.textWidth(dev.uwuclient.er.o.y.REGULAR, var4.sub, 11.0F)
               );
               var1.shadow(var8, var9 - 21.0F, var10 + 28.0F, 42.0F, 12.0F, 16.0F, 1342177280);
               var1.roundRect(var8, var9 - 21.0F, var10 + 28.0F, 42.0F, 12.0F, v.withAlpha(-15725538, 0.84F));
               var1.roundRectOutline(var8, var9 - 21.0F, var10 + 28.0F, 42.0F, 12.0F, 1.0F, v.withAlpha(B0.m49(), 0.45F));
               var1.circle(var8 - 10.0F, var9, 3.0F, B0.m49());
               var1.line(var8 - 7.0F, var9, var8, var9, 1.0F, v.withAlpha(B0.m49(), 0.6F));
               var1.text(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var4.text,
                  var8 + 14.0F,
                  var9 - 7.0F,
                  13.0F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               var1.text(
                  dev.uwuclient.er.o.y.REGULAR,
                  var4.sub,
                  var8 + 14.0F,
                  var9 + 9.0F,
                  11.0F,
                  dev.uwuclient.e7.w.TEXT_2,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               var1.popAlpha();
            } else {
               this.pills[var3] = null;
            }
         }
      }
   }

   private float railX(float var1, float var2) {
      return var1 - 22.0F - 318.0F + (1.0F - var2) * 370.0F;
   }

   private boolean overRail(float var1) {
      return this.railIn.value() > 0.5F && var1 >= this.railX(this.canvasWidth(), this.railIn.value()) - 6.0F;
   }

   private float canvasWidth() {
      return dev.uwuclient.er.t.get().canvas().width();
   }

   private boolean interactive() {
      return !this.closing && this.dragItem == null && this.dragColour == 0 && this.holding == null && this.fit < 0.0F && this.sliding == null;
   }

   private void drawRail(w var1, float var2, float var3, float var4, float var5) {
      if (!(var4 < 0.002F)) {
         float var6 = this.railX(var2, var4);
         float var7 = 22.0F;
         float var8 = var3 - 44.0F;
         var1.pushAlpha(Math.min(1.0F, var4 * 1.4F));
         var1.shadow(var6, var7, 318.0F, var8, 22.0F, 44.0F, 1610612736);
         var1.glass(var6, var7, 318.0F, var8, 22.0F, dev.uwuclient.e7.w.GLASS_TINT);
         var1.roundRectGradient(var6, var7, 318.0F, 90.0F, 22.0F, 90.0F, v.withAlpha(B0.m49(), 0.07F), 0);
         var1.roundRectOutline(var6, var7, 318.0F, var8, 22.0F, 1.0F, 872415231);
         float var9 = var6 + 18.0F;
         float var10 = 282.0F;
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD, "Closet", var9, var7 + 30.0F, 21.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            this.page.line,
            var9,
            var7 + 52.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.tabs(var1, var9, var7 + 70.0F, var10, var5);
         float var11 = var7 + 116.0F;
         float var12 = var7 + var8 - 18.0F;
         switch (this.page) {
            case WARDROBE:
               this.wardrobe(var1, var9, var11, var10, var12, var5);
               break;
            case LOOKS:
               this.looks(var1, var9, var11, var10, var12, var5);
               break;
            case PHOTO:
               this.photoRail(var1, var9, var11, var10, var12, var5);
         }

         var1.popAlpha();
      }
   }

   private void tabs(w var1, float var2, float var3, float var4, float var5) {
      float var6 = 32.0F;
      var1.roundRect(var2, var3, var4, var6, var6 / 2.0F, 352321535);
      float var7 = var4 / 3.0F;
      float var8 = this.tabPill.target(this.page.ordinal()).update(dev.uwuclient.ex.t.MENU.dt(var5));
      var1.roundRectGradient(
         var2 + 3.0F + var8 * var7,
         var3 + 3.0F,
         var7 - 6.0F,
         var6 - 6.0F,
         (var6 - 6.0F) / 2.0F,
         0.0F,
         v.lerp(B0.m49(), -1, 0.08F),
         v.lerp(B0.m49(), -15069389, 0.2F)
      );

      for (p.j var12 : (p.j[])((p.j[])EnumValues.values(p.j.class))) {
         int var13 = var12.ordinal();
         float[] var14 = this.tabRect[var13];
         set(var14, var2 + var13 * var7, var3, var7, var6);
         boolean var15 = this.interactive() && this.f.hover(var14, var14[0], var14[1], var14[2], var14[3], dev.uwuclient.e7.e.s.a.HAND);
         float var16 = this.tabHover[var13].target(var15 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var5));
         int var17 = var12 == this.page ? -1 : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var16);
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var12.label,
            var14[0] + var7 / 2.0F,
            var3 + var6 / 2.0F,
            12.0F,
            var17,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private float scrolled(float var1, float var2, float var3, float var4) {
      int var5 = this.page.ordinal();
      this.viewTop = var1;
      this.viewBottom = var2;
      this.scrollMax[var5] = Math.max(0.0F, var3 - (var2 - var1));
      this.scrollTarget[var5] = class_3532.method_15363(this.scrollTarget[var5], 0.0F, this.scrollMax[var5]);
      return this.scroll[var5].target(this.scrollTarget[var5]).update(dev.uwuclient.ex.t.MENU.dt(var4));
   }

   private float visible(float var1, float var2) {
      float var3 = 18.0F;
      float var4 = class_3532.method_15363((var1 + var2 - this.viewTop) / var3, 0.0F, 1.0F);
      float var5 = class_3532.method_15363((this.viewBottom - var1) / var3, 0.0F, 1.0F);
      return Math.min(var4, var5);
   }

   private void scrollBar(w var1, float var2) {
      int var3 = this.page.ordinal();
      float var4 = this.scrollMax[var3];
      if (!(var4 < 1.0F)) {
         float var5 = this.viewBottom - this.viewTop;
         float var6 = Math.max(30.0F, var5 * var5 / (var5 + var4));
         float var7 = this.viewTop + (var5 - var6) * class_3532.method_15363(this.scroll[var3].value() / var4, 0.0F, 1.0F);
         var1.roundRect(var2, var7, 3.0F, var6, 1.5F, 822083583);
      }
   }

   private void wardrobe(w var1, float var2, float var3, float var4, float var5, float var6) {
      List var7 = d.items();
      int var8 = var7.size();
      float var9 = var8 > 1 ? (var4 - var8 * 34.0F) / (var8 - 1) : 0.0F;

      for (int var10 = 0; var10 < var8; var10++) {
         d.p var11 = (d.p)var7.get(var10);
         float var12 = var2 + var10 * (34.0F + var9);
         set(var11.chipRect, var12, var3, 34.0F, 34.0F);
         boolean var13 = this.interactive() && this.f.hover(var11.chipRect, var12, var3, 34.0F, 34.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var14 = var11.chipHover.target(var13 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
         float var15 = var11.chip.target(var11 == this.selected ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.MENU.dt(var6));
         float var16 = var11.bump.target(0.0F).update(var6);
         float var17 = var11.worn.value();
         var1.push();
         var1.scaleAround(1.0F + 0.04F * var14 + 0.03F * var16, var12 + 17.0F, var3 + 17.0F);
         int var18 = B0.m49();
         var1.roundRect(var12, var3, 34.0F, 34.0F, 11.0F, v.lerp(285212671, 486539263, var14));
         if (var15 > 0.01F) {
            var1.pushAlpha(var15);
            var1.glow(var12, var3, 34.0F, 34.0F, 11.0F, 14.0F, v.withAlpha(var18, 0.35F));
            var1.roundRectGradient(var12, var3, 34.0F, 34.0F, 11.0F, 135.0F, v.lerp(var18, -1, 0.14F), v.lerp(var18, -15594714, 0.35F));
            var1.popAlpha();
         }

         var1.roundRectOutline(var12, var3, 34.0F, 34.0F, 11.0F, 1.0F, v.withAlpha(-1, 0.08F + 0.1F * var14 + 0.1F * var15));
         var1.icon(var11.icon, var12 + 17.0F, var3 + 17.0F, 15.0F, v.lerp(v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var14), -1, var15));
         if (var17 > 0.01F) {
            var1.circle(var12 + 17.0F, var3 + 34.0F + 6.0F, 2.2F * var17, v.withAlpha(v.lerp(var18, -1, 0.3F), var17));
         }

         var1.pop();
      }

      d.p var27 = this.selected;
      float var28 = var3 + 34.0F + 26.0F;
      float var29 = this.headerSwap.target(1.0F).update(dev.uwuclient.ex.t.MENU.dt(var6));
      var1.pushAlpha(var29);
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var27.name,
         var2,
         var28 + 6.0F * (1.0F - var29),
         15.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      String var30 = var27.on() ? var27.family.apply(var27.chosen()) : "";
      String var31 = var27.on() ? B0.m50(var27.designName()) + (var30.isEmpty() ? "" : "  ·  " + B0.m50(var30)) : "Drag one onto yourself";
      var1.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         var31,
         var2,
         var28 + 19.0F,
         11.0F,
         var4 - 90.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var32 = var27.worn.value();
      float var33 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, "On you", 10.5F) + 26.0F;
      var1.pushAlpha(var32);
      var1.roundRect(var2 + var4 - var33, var28 - 2.0F, var33, 22.0F, 11.0F, v.withAlpha(B0.m49(), 0.22F));
      var1.circle(var2 + var4 - var33 + 11.0F, var28 + 9.0F, 2.6F, B0.m49());
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "On you",
         var2 + var4 - var33 + 18.0F,
         var28 + 9.0F,
         10.5F,
         v.lerp(B0.m49(), -1, 0.55F),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.popAlpha();
      var1.popAlpha();
      float var34 = var28 + 40.0F;
      int var35 = var27.designs();
      this.cardW = (var4 - 10.0F) / 2.0F;
      int var19 = (var35 + 1) / 2;
      float var20 = var19 * 118.0F + (var19 - 1) * 10.0F;
      float var21 = this.adjustHeight(var27, var4);
      float var22 = this.scrolled(var34, var5, var20 + 26.0F + var21 + 8.0F, var6);
      var1.pushClip(var2 - 18.0F + 1.0F, var34, 316.0F, var5 - var34 + 18.0F - 2.0F);
      float var23 = var34 - var22;

      for (int var24 = 0; var24 < var35; var24++) {
         float var25 = var2 + var24 % 2 * (this.cardW + 10.0F);
         float var26 = var23 + var24 / 2 * 128.0F;
         this.card(var1, var27, var24, var25, var26, this.cardW, var6);
      }

      this.adjust(var1, var27, var2, var23 + var20 + 26.0F, var4, var6);
      var1.popClip();
      this.scrollBar(var1, var2 + var4 + 9.0F - 1.0F);
   }

   private void card(w var1, d.p var2, int var3, float var4, float var5, float var6, float var7) {
      float[] var8 = var2.cards[var3];
      set(var8, var4, var5, var6, 118.0F);
      float var9 = this.visible(var5, 118.0F);
      boolean var10 = var9 > 0.01F;
      boolean var11 = var10 && var9 > 0.5F && this.interactive() && this.f.hover(var8, var4, var5, var6, 118.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var12 = var2.hover[var3].target(var11 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var7));
      boolean var13 = var2.on() && var2.chosen() == var3;
      float var14 = var2.pick[var3].target(var13 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var7));
      if (var10) {
         var1.pushAlpha(var9);
         if (var2.away == var3) {
            var1.roundRectOutline(var4, var5, var6, 118.0F, 13.0F, 1.0F, v.withAlpha(-1, 0.14F));
            var1.icon("move", var4 + var6 / 2.0F, var5 + 59.0F - 8.0F, 14.0F, dev.uwuclient.e7.w.TEXT_3);
            var1.text(
               dev.uwuclient.er.o.y.REGULAR,
               "On its way",
               var4 + var6 / 2.0F,
               var5 + 59.0F + 12.0F,
               10.0F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var1.popAlpha();
         } else {
            var1.push();
            var1.scaleAround(1.0F + 0.015F * var12, var4 + var6 / 2.0F, var5 + 59.0F);
            var1.roundRect(var4, var5, var6, 118.0F, 13.0F, v.lerp(B0.m32(-15725031), B0.m32(-4222985), 0.025F + 0.075F * var14 + var12 * 0.04F));
            this.art(var1, var2, var3, var4, var5, var6, var12, false);
            var1.roundRectOutline(var4, var5, var6, 118.0F, 13.0F, 1.0F + 0.3F * var14, v.withAlpha(B0.m32(-4222985), 0.12F + 0.6F * var14 + var12 * 0.2F));
            if (var14 > 0.01F) {
               var1.pushAlpha(var14);
               var1.circle(var4 + var6 - 12.0F, var5 + 12.0F, 6.0F, B0.m32(-4222985));
               var1.icon("check", var4 + var6 - 12.0F, var5 + 12.0F, 8.5F, dev.uwuclient.e7.w.BG_1);
               var1.popAlpha();
            }

            if (var12 > 0.01F && !var13) {
               var1.pushAlpha(var12 * 0.8F);
               var1.icon("grip-vertical", var4 + 11.0F, var5 + 12.0F, 11.0F, dev.uwuclient.e7.w.TEXT_2);
               var1.popAlpha();
            }

            var1.pop();
            var1.popAlpha();
         }
      }
   }

   private void art(w var1, d.p var2, int var3, float var4, float var5, float var6, float var7, boolean var8) {
      int var9 = var2.accent.applyAsInt(var3);
      if (var9 == 0) {
         var9 = B0.m49();
      }

      var1.glowCircle(var4 + var6 / 2.0F, var5 + 44.719997F, var6 * 0.18F, var6 * 0.48F, v.withAlpha(var9, 0.07F + 0.12F * var7 + (var8 ? 0.1F : 0.0F)));
      var1.pushClip(var4 + 1.0F, var5 + 1.0F, var6 - 2.0F, 86.0F, 12.0F);

      try {
         var2.art.draw(var1, var3, var4 + 1.0F, var5 + 1.0F, var6 - 2.0F, 86.0F, var7, this.time);
      } catch (RuntimeException var12) {
         qo.LOGGER.debug("Atelier art failed", var12);
      }

      var1.popClip();
      String var10 = var2.designName(var3);
      String var11 = var2.family.apply(var3);
      var1.textEllipsized(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var10,
         var4 + var6 / 2.0F,
         var5 + 86.0F + 12.0F,
         11.5F,
         var6 - 12.0F,
         v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, 0.5F + 0.5F * var7),
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (!var11.isEmpty()) {
         var1.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            var11.toUpperCase(Locale.ROOT),
            var4 + var6 / 2.0F,
            var5 + 86.0F + 26.0F,
            7.4F,
            var6 - 12.0F,
            v.lerp(dev.uwuclient.e7.w.TEXT_3, var9, 0.35F + 0.4F * var7),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private float adjustHeight(d.p var1, float var2) {
      float var3 = 22.0F;
      if (var1.tint != null && var1.tint.takes()) {
         var3 += 64.0F;
      }

      for (dev.uwuclient.eb.k.d var5 : var1.adjust) {
         if (var5.visible()) {
            var3 += rowHeight(var5);
         }
      }

      return var3;
   }

   private static float rowHeight(dev.uwuclient.eb.k.d<?> var0) {
      return var0 instanceof dev.uwuclient.eb.k.t ? 50.0F : 40.0F;
   }

   private void adjust(w var1, d.p var2, float var3, float var4, float var5, float var6) {
      this.rows.clear();
      this.rowsTop = var4;
      float var7 = this.visible(var4, 14.0F);
      var1.pushAlpha(var7);
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "ADJUST",
         var3,
         var4 + 6.0F,
         9.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.08F
      );
      if (var2.spot != d.n.BODY && var2.spot != d.n.PATH && var2.key.matches("rings|halo|wings|aura")) {
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            "or drag the dots on you",
            var3 + var5,
            var4 + 6.0F,
            10.0F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var1.popAlpha();
      float var8 = var4 + 22.0F;
      if (var2.tint != null && var2.tint.takes()) {
         this.colourRow(var1, var2, var3, var8, var5, var6);
         var8 += 64.0F;
      }

      for (dev.uwuclient.eb.k.d var10 : var2.adjust) {
         if (var10.visible()) {
            float var11 = rowHeight(var10);
            this.rows.add(new p.l(var10, var8, var11));
            float var12 = this.visible(var8, var11);
            if (var12 > 0.01F) {
               var1.pushAlpha(var12);
               this.row(var1, var10, var3, var8, var5, var11, var12 > 0.6F);
               var1.popAlpha();
            }

            var8 += var11;
         }
      }
   }

   private void row(w var1, dev.uwuclient.eb.k.d<?> var2, float var3, float var4, float var5, float var6, boolean var7) {
      var1.line(var3, var4, var3 + var5, var4, 1.0F, 218103807);
      String var8 = ((dev.uwuclient.eb.k.d)var2).name();
      switch (var2) {
         case dev.uwuclient.eb.k.t var11:
            dev.uwuclient.e7.m.z var17 = (dev.uwuclient.e7.m.z)this.widgets.computeIfAbsent(var2, var1x -> new dev.uwuclient.e7.m.z(var11));
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM, var8, var3, var4 + 15.0F, 12.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
            );
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var11.display(),
               var3 + var5,
               var4 + 15.0F,
               11.5F,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            if (var7 || this.sliding == var17) {
               var17.render(this.f, var3 + 8.0F, var4 + 35.0F, var5 - 16.0F);
            }
            break;
         case dev.uwuclient.eb.k.v var12:
            dev.uwuclient.e7.m.p var18 = (dev.uwuclient.e7.m.p)this.widgets.computeIfAbsent(var2, var1x -> new dev.uwuclient.e7.m.p(var12.enabled()));
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var8,
               var3,
               var4 + var6 / 2.0F,
               12.0F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            boolean var19 = var7 && this.interactive() && this.f.hover(var18, var3, var4, var5, var6, dev.uwuclient.e7.e.s.a.HAND);
            var18.render(this.f, var3 + var5 - 40.0F, var4 + var6 / 2.0F - 11.0F, 40.0F, 22.0F, var12.enabled(), var19, false);
            break;
         case dev.uwuclient.eb.k.y var13:
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var8,
               var3,
               var4 + var6 / 2.0F,
               12.0F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            dev.uwuclient.e7.m.a var14 = (dev.uwuclient.e7.m.a)this.widgets.computeIfAbsent(var2, var1x -> new dev.uwuclient.e7.m.a(var13));
            float var15 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var8, 12.0F);
            if (var14.width() <= var5 - var15 - 14.0F) {
               var14.render(this.f, var3 + var5, var4 + var6 / 2.0F);
            } else {
               dev.uwuclient.e7.m.m var16 = (dev.uwuclient.e7.m.m)this.widgets
                  .computeIfAbsent(new p.b((dev.uwuclient.eb.k.d<?>)var2), var1x -> new dev.uwuclient.e7.m.m(var13));
               var16.render(this.f, var3 + var5, var4 + var6 / 2.0F);
            }
            break;
         default:
      }
   }

   private void colourRow(w var1, d.p var2, float var3, float var4, float var5, float var6) {
      d.s var7 = var2.tint;
      if (var7 != null) {
         float var8 = this.visible(var4, 60.0F);
         var1.pushAlpha(var8);
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM, "Colour", var3, var4 + 14.0F, 12.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            var7.following() ? "Accent" : hex(var7.now()),
            var3 + var5,
            var4 + 14.0F,
            11.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         int var9 = DROPS.length + 1;
         float var10 = (var5 - 21.0F - 8.0F) / (var9 - 1);
         float var11 = var4 + 42.0F;

         for (int var12 = 0; var12 < var9; var12++) {
            float var13 = var3 + 10.5F + 4.0F + var12 * var10;
            float[] var14 = this.swatchRect[var12];
            set(var14, var13 - 10.5F - 4.0F, var11 - 10.5F - 4.0F, 29.0F, 29.0F);
            boolean var15 = var8 > 0.6F && this.interactive() && this.f.hover(var14, var14[0], var14[1], var14[2], var14[3], dev.uwuclient.e7.e.s.a.HAND);
            float var16 = this.swatchHover[var12].target(var15 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
            int var17 = var12 == 0 ? B0.m49() : DROPS[var12 - 1];
            boolean var18 = var12 == 0 ? var7.following() : !var7.following() && (var7.now() & 16777215) == (var17 & 16777215);
            float var19 = 10.5F * (1.0F + 0.1F * var16);
            var1.glowCircle(var13, var11, var19, var19 * 2.2F, v.withAlpha(var17, 0.1F + 0.2F * var16 + (var18 ? 0.15F : 0.0F)));
            if (var12 == 0) {
               var1.circle(var13, var11, var19, var17);
               var1.icon("sparkles", var13, var11, 10.0F, v.withAlpha(-1, 0.9F));
            } else {
               var1.circle(var13, var11, var19, var17);
            }

            var1.ring(var13, var11, var19, 1.0F, v.withAlpha(-1, 0.22F + 0.4F * var16));
            if (var18) {
               var1.ring(var13, var11, var19 + 3.5F, 1.6F, v.withAlpha(-1, 0.85F));
            }
         }

         var1.popAlpha();
      }
   }

   private static String hex(int var0) {
      for (int var1 = 0; var1 < DROPS.length; var1++) {
         if ((DROPS[var1] & 16777215) == (var0 & 16777215)) {
            return DROP_NAMES[var1];
         }
      }

      return String.format(Locale.ROOT, "#%06X", var0 & 16777215);
   }

   private void selectItem(d.p var1, boolean var2) {
      if (var1 != this.selected) {
         this.selected = var1;
         this.headerSwap.snap(0.0F).target(1.0F);
         this.scrollTarget[p.j.WARDROBE.ordinal()] = 0.0F;
         this.scroll[p.j.WARDROBE.ordinal()].snap(0.0F);
         this.nextSpread = 0.0F;
         if (var2) {
            this.aimAt(var1, false);
            if (var1.on()) {
               var1.changed.run();
            }
         }
      }
   }

   private boolean overBar(float var1, float var2) {
      return this.page != p.j.PHOTO && (inside(this.wearRect, var1, var2) || inside(this.backRect, var1, var2));
   }

   private void drawBar(w var1, float var2, float var3, float var4, float var5) {
      if (!(var4 < 0.002F) && this.page != p.j.PHOTO) {
         float var6 = this.railX(var2, 1.0F) - 10.0F;
         float var7 = var6 / 2.0F;
         float var8 = 40.0F;
         float var9 = var3 - 22.0F - var8 + (1.0F - var4) * 70.0F;
         var1.pushAlpha(var4);
         String var10 = "Wear this look";
         String var11 = "Give back";
         float var12 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var10, 12.5F) + 58.0F;
         float var13 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var11, 12.5F) + 52.0F;
         float var14 = 10.0F;
         float var15 = var7 - (var12 + var13 + var14) / 2.0F;
         boolean var16 = this.interactive() && this.f.hover(this.wearRect, var15, var9, var12, var8, dev.uwuclient.e7.e.s.a.HAND);
         float var17 = this.wearHover.target(var16 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var5));
         set(this.wearRect, var15, var9, var12, var8);
         var1.shadow(var15, var9, var12, var8, var8 / 2.0F, 18.0F, 1426063360);
         if (var17 > 0.01F) {
            var1.glow(var15, var9, var12, var8, var8 / 2.0F, 16.0F, v.withAlpha(B0.m49(), 0.35F * var17));
         }

         var1.roundRectGradient(
            var15, var9, var12, var8, var8 / 2.0F, 0.0F, v.lerp(B0.m49(), -1, 0.1F + 0.1F * var17), v.lerp(B0.m49(), -15069389, 0.25F - 0.1F * var17)
         );
         var1.icon("check", var15 + 24.0F, var9 + var8 / 2.0F, 15.0F, -1);
         var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var10, var15 + 40.0F, var9 + var8 / 2.0F, 12.5F, -1, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         float var18 = var15 + var12 + var14;
         boolean var19 = this.interactive() && this.f.hover(this.backRect, var18, var9, var13, var8, dev.uwuclient.e7.e.s.a.HAND);
         float var20 = this.backHover.target(var19 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var5));
         set(this.backRect, var18, var9, var13, var8);
         var1.glass(var18, var9, var13, var8, var8 / 2.0F, dev.uwuclient.e7.w.GLASS_TINT);
         var1.roundRectOutline(var18, var9, var13, var8, var8 / 2.0F, 1.0F, v.lerp(520093695, 872415231, var20));
         var1.icon("undo-2", var18 + 22.0F, var9 + var8 / 2.0F, 14.0F, dev.uwuclient.e7.w.TEXT_2);
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var11,
            var18 + 36.0F,
            var9 + var8 / 2.0F,
            12.5F,
            v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var20),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
      } else {
         set(this.wearRect, 0.0F, 0.0F, 0.0F, 0.0F);
         set(this.backRect, 0.0F, 0.0F, 0.0F, 0.0F);
      }
   }

   private static void set(float[] var0, float var1, float var2, float var3, float var4) {
      var0[0] = var1;
      var0[1] = var2;
      var0[2] = var3;
      var0[3] = var4;
   }

   private static boolean inside(float[] var0, float var1, float var2) {
      return var0[2] > 0.0F && var1 >= var0[0] && var2 >= var0[1] && var1 < var0[0] + var0[2] && var2 < var0[1] + var0[3];
   }

   private void toast(String var1, String var2, String var3, Runnable var4, float var5) {
      this.toast = new p.m(var1, var2, var3, var4, new float[1], var5, new float[4], z.smooth(0.0F));
   }

   private void drawToast(w var1, float var2, float var3, float var4) {
      p.m var5 = this.toast;
      if (var5 != null) {
         var5.age[0] = var5.age[0] + var4;
         float var6 = var5.age[0];
         if (var6 > var5.life) {
            this.toast = null;
         } else if (!(this.fit >= 0.0F)) {
            float var7 = Math.min(1.0F, var6 / 0.2F) * Math.min(1.0F, (var5.life - var6) / 0.35F);
            float var8 = this.page == p.j.PHOTO ? var2 : this.railX(var2, 1.0F) - 10.0F;
            float var9 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var5.text, 12.0F);
            float var10 = var5.action == null ? 0.0F : var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var5.action, 12.0F) + 22.0F;
            float var11 = var9 + var10 + 52.0F;
            float var12 = 38.0F;
            float var13 = var8 / 2.0F - var11 / 2.0F;
            float var14 = var3 - 22.0F - 40.0F - 16.0F - var12 - 8.0F * (1.0F - dev.uwuclient.ex.s.CUBIC_OUT.apply(Math.min(1.0F, var6 / 0.3F)));
            if (this.page == p.j.PHOTO) {
               float[] var15 = this.frameBox();
               var13 = var15[0] + var15[2] / 2.0F - var11 / 2.0F;
               var14 = var15[1] + var15[3] - var12 - 16.0F - 8.0F * (1.0F - dev.uwuclient.ex.s.CUBIC_OUT.apply(Math.min(1.0F, var6 / 0.3F)));
            }

            var1.pushAlpha(var7);
            var1.shadow(var13, var14, var11, var12, var12 / 2.0F, 18.0F, 1610612736);
            var1.roundRect(var13, var14, var11, var12, var12 / 2.0F, v.withAlpha(-15659745, 0.9F));
            var1.roundRectOutline(var13, var14, var11, var12, var12 / 2.0F, 1.0F, v.withAlpha(B0.m49(), 0.4F));
            var1.icon(var5.icon, var13 + 22.0F, var14 + var12 / 2.0F, 14.0F, v.lerp(B0.m49(), -1, 0.4F));
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var5.text,
               var13 + 38.0F,
               var14 + var12 / 2.0F,
               12.0F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            if (var5.action != null) {
               float var18 = var13 + 38.0F + var9 + 14.0F;
               set(var5.rect, var18 - 8.0F, var14 + 5.0F, var10, var12 - 10.0F);
               boolean var16 = this.f.hover(var5.rect, var5.rect[0], var5.rect[1], var5.rect[2], var5.rect[3], dev.uwuclient.e7.e.s.a.HAND);
               float var17 = var5.hover.target(var16 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var4));
               var1.roundRect(var5.rect[0], var5.rect[1], var5.rect[2], var5.rect[3], (var12 - 10.0F) / 2.0F, v.withAlpha(B0.m49(), 0.16F + 0.16F * var17));
               var1.text(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var5.action,
                  var18 + var10 / 2.0F - 8.0F,
                  var14 + var12 / 2.0F,
                  12.0F,
                  v.lerp(B0.m49(), -1, 0.5F + 0.3F * var17),
                  dev.uwuclient.er.o.b.CENTER,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }

            var1.popAlpha();
         }
      }
   }

   private void looks(w var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var5 - 42.0F;
      float var8 = var3;
      float var9 = 12.0F;
      float var10 = (var4 - var9) / 2.0F;
      float var11 = var10 * 1.28F;
      float var12 = var11 + 44.0F;
      int var13 = dev.uwuclient.o6.j.LOOKS.size();
      int var14 = (var13 + 1) / 2;
      float var15 = this.scrolled(var3, var7 - 12.0F, Math.max(0.0F, var14 * var12 + (var14 - 1) * var9), var6);
      if (var13 == 0) {
         float var16 = var3 + 30.0F;
         var1.roundRectOutline(var2, var16, var4, 170.0F, 16.0F, 1.0F, v.withAlpha(-1, 0.1F));
         var1.glowCircle(var2 + var4 / 2.0F, var16 + 64.0F, 22.0F, 56.0F, v.withAlpha(B0.m49(), 0.16F));
         var1.icon("shirt", var2 + var4 / 2.0F, var16 + 64.0F, 26.0F, v.lerp(B0.m49(), -1, 0.45F));
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "No looks yet",
            var2 + var4 / 2.0F,
            var16 + 112.0F,
            13.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            "Save what you wear, with a photo",
            var2 + var4 / 2.0F,
            var16 + 132.0F,
            11.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            "of you in it",
            var2 + var4 / 2.0F,
            var16 + 147.0F,
            11.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var1.pushClip(var2 - 18.0F + 1.0F, var3, 316.0F, var7 - 12.0F - var3);
      int var21 = 0;

      for (dev.uwuclient.o6.j.c var18 : dev.uwuclient.o6.j.LOOKS) {
         float var19 = var2 + var21 % 2 * (var10 + var9);
         float var20 = var8 - var15 + var21 / 2 * (var12 + var9);
         this.lookCard(var1, var18, var19, var20, var10, var11, var6);
         var21++;
      }

      var1.popClip();
      this.scrollBar(var1, var2 + var4 + 9.0F - 1.0F);
      boolean var22 = this.interactive()
         && this.changing == null
         && this.capturing == null
         && this.f.hover(this.saveRect, var2, var7, var4, 42.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var23 = this.saveHover.target(var22 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
      set(this.saveRect, var2, var7, var4, 42.0F);
      var1.shadow(var2, var7, var4, 42.0F, 21.0F, 16.0F, 1342177280);
      if (var23 > 0.01F) {
         var1.glow(var2, var7, var4, 42.0F, 21.0F, 16.0F, v.withAlpha(B0.m49(), 0.3F * var23));
      }

      var1.roundRectGradient(var2, var7, var4, 42.0F, 21.0F, 0.0F, v.lerp(B0.m49(), -1, 0.1F + 0.1F * var23), v.lerp(B0.m49(), -15069389, 0.25F));
      String var24 = this.capturing != null ? "Smile..." : "Save this look";
      float var25 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var24, 12.5F);
      var1.icon("camera", var2 + var4 / 2.0F - var25 / 2.0F - 12.0F, var7 + 21.0F, 15.0F, -1);
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var24,
         var2 + var4 / 2.0F - var25 / 2.0F + 4.0F,
         var7 + 21.0F,
         12.5F,
         -1,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void lookCard(w var1, dev.uwuclient.o6.j.c var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = var6 + 44.0F;
      set(var2.rect, var3, var4, var5, var6);
      float var9 = this.visible(var4, var8);
      boolean var10 = var9 > 0.5F
         && this.interactive()
         && this.changing == null
         && this.renaming == null
         && this.f.hover(var2.rect, var3, var4, var5, var8, dev.uwuclient.e7.e.s.a.HAND);
      float var11 = var2.hover.target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var7));
      boolean var12 = this.changing == var2 || this.changing == null && dev.uwuclient.o6.j.wearing(var2);
      float var13 = var2.chosen.target(var12 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var7));
      float var14 = var2.arrive.target(1.0F).update(var7);
      float var15 = var2.tools.target(!var10 && this.renaming != var2 ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var7));
      if (!(var9 < 0.01F)) {
         var1.pushAlpha(var9 * Math.min(1.0F, var14));
         var1.push();
         var1.scaleAround((0.9F + 0.1F * var14) * (1.0F + 0.015F * var11), var3 + var5 / 2.0F, var4 + var6 / 2.0F);
         var1.shadow(var3, var4, var5, var6, 14.0F, 18.0F, 1342177280);
         if (var2.photo != null) {
            var1.image(var2.photo, var3, var4, var5, var6, 14.0F, -1);
         } else {
            var1.roundRectGradient(var3, var4, var5, var6, 14.0F, 90.0F, B0.m32(-14870991), B0.m32(-16053995));
            var1.icon(var2.photoMissing ? "shirt" : "loader", var3 + var5 / 2.0F, var4 + var6 / 2.0F, 18.0F, dev.uwuclient.e7.w.TEXT_3);
         }

         var1.roundRectCorners(var3, var4 + var6 * 0.55F, var5, var6 * 0.45F, 14.0F, 0, 0, -1341651438, -1341651438);
         var1.roundRectOutline(var3, var4, var5, var6, 14.0F, 1.0F + var13, v.withAlpha(v.lerp(-1, B0.m49(), var13), 0.16F + 0.6F * var13 + 0.2F * var11));
         float var16 = var3 + 10.0F;

         for (d.p var18 : dev.uwuclient.o6.j.worn(var2)) {
            if (var16 > var3 + var5 - 20.0F) {
               break;
            }

            var1.circle(var16 + 8.0F, var4 + var6 - 16.0F, 9.0F, v.withAlpha(-16053995, 0.78F));
            var1.icon(var18.icon, var16 + 8.0F, var4 + var6 - 16.0F, 10.0F, v.lerp(dev.uwuclient.e7.w.TEXT, B0.m49(), 0.3F));
            var16 += 21.0F;
         }

         if (var15 > 0.01F) {
            var1.pushAlpha(var15);
            this.toolButton(var1, "pencil", var3 + var5 - 50.0F, var4 + 8.0F, var2.rename);
            this.toolButton(var1, "trash-2", var3 + var5 - 26.0F, var4 + 8.0F, var2.delete);
            var1.popAlpha();
         } else {
            set(var2.rename, 0.0F, 0.0F, 0.0F, 0.0F);
            set(var2.delete, 0.0F, 0.0F, 0.0F, 0.0F);
         }

         if (this.renaming == var2 && this.nameField != null) {
            this.nameField.render(this.f, var3 - 2.0F, var4 + var6 + 16.0F, var5 + 4.0F, true);
         } else {
            B0.m35();
            var1.textEllipsized(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var2.name,
               var3 + 2.0F,
               var4 + var6 + 14.0F,
               12.5F,
               var5 - 16.0F,
               var12 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
            var1.textEllipsized(
               dev.uwuclient.er.o.y.REGULAR,
               dev.uwuclient.o6.j.describe(var2),
               var3 + 2.0F,
               var4 + var6 + 31.0F,
               9.5F,
               var5 - 4.0F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            if (var12) {
               var1.circle(var3 + var5 - 6.0F, var4 + var6 + 14.0F, 3.0F, B0.m49());
            }
         }

         var1.pop();
         var1.popAlpha();
      }
   }

   private void toolButton(w var1, String var2, float var3, float var4, float[] var5) {
      set(var5, var3, var4, 20.0F, 20.0F);
      boolean var6 = this.f.hover(var5, var3, var4, 20.0F, 20.0F, dev.uwuclient.e7.e.s.a.HAND);
      var1.circle(var3 + 10.0F, var4 + 10.0F, 10.0F, v.withAlpha(-16053995, var6 ? 0.92F : 0.72F));
      var1.ring(var3 + 10.0F, var4 + 10.0F, 10.0F, 1.0F, v.withAlpha(-1, var6 ? 0.4F : 0.16F));
      var1.icon(var2, var3 + 10.0F, var4 + 10.0F, 10.0F, var6 ? -1 : dev.uwuclient.e7.w.TEXT_2);
   }

   void saveLook(String var1) {
      if (this.capturing == null && this.changing == null) {
         this.capturing = dev.uwuclient.o6.j.capture(var1 == null ? dev.uwuclient.o6.j.freshName() : var1);
         this.captureAt = this.time + 0.6F;
         B0.m56();
         B0.m47(dev.uwuclient.or.h.CLICK, 1.1F, 0.6F);
      }
   }

   private void capture() {
      dev.uwuclient.o6.j.c var1 = this.capturing;
      this.capturing = null;
      if (var1 != null) {
         float[] var2 = this.portraitBox();
         float var3 = dev.uwuclient.er.t.get().canvas().width();
         class_318.method_1663(this.field_22787.method_1522(), var3x -> {
            try {
               class_1011 var4x = var3x;

               try {
                  float var5x = var3x.method_4307() / var3;
                  int var6 = class_3532.method_15340(Math.round(var2[0] * var5x), 0, var3x.method_4307() - 2);
                  int var7 = class_3532.method_15340(Math.round(var2[1] * var5x), 0, var3x.method_4323() - 2);
                  int var8 = class_3532.method_15340(Math.round(var2[2] * var5x), 1, var3x.method_4307() - var6);
                  int var9 = class_3532.method_15340(Math.round(var2[3] * var5x), 1, var3x.method_4323() - var7);
                  class_1011 var10 = new class_1011(300, 384, false);
                  var3x.method_4300(var6, var7, var8, var9, var10);
                  dev.uwuclient.o6.j.photo(var1, var10);
               } catch (Throwable var12) {
                  if (var3x != null) {
                     try {
                        var4x.close();
                     } catch (Throwable var11) {
                        var12.addSuppressed(var11);
                     }
                  }

                  throw var12;
               }

               if (var3x != null) {
                  var3x.close();
               }
            } catch (RuntimeException var13) {
               qo.LOGGER.warn("Could not take the photo of your look: {}", var13.toString());
            }
         });
         dev.uwuclient.o6.j.c var4 = dev.uwuclient.o6.j.byName(var1.name);
         if (var4 != null) {
            dev.uwuclient.o6.j.remove(var4);
            dev.uwuclient.o6.j.forget(var4);
         }

         dev.uwuclient.o6.j.LOOKS.add(var1);
         dev.uwuclient.o6.j.store();
         var1.arrive.snap(0.0F).target(1.0F);
         this.flash.snap(0.55F);
         B0.m47(dev.uwuclient.or.h.SELECT, 1.3F, 0.6F);
         if (this.page == p.j.LOOKS) {
            int var5 = this.page.ordinal();
            this.scrollTarget[var5] = Float.MAX_VALUE;
         }

         this.toast("check", "Saved as " + var1.name, "Rename", () -> this.startRename(var1), 4.0F);
      }
   }

   private float[] portraitBox() {
      w var1 = dev.uwuclient.er.t.get().canvas();
      float var2 = var1.width();
      float var3 = var1.height();
      float var4 = 0.78125F;
      if (!this.body.known) {
         float var12 = var3 * 0.7F;
         return new float[]{var2 * 0.4F - var12 * var4 / 2.0F, var3 * 0.15F, var12 * var4, var12};
      } else {
         float var5 = this.body.bottom - this.body.top;
         float var6 = Math.min(var3 - 4.0F, var5 * 1.5F);
         float var7 = var6 * var4;
         float var8 = this.body.x;
         float var9 = (this.body.top + this.body.bottom) / 2.0F - var5 * 0.04F;
         float var10 = class_3532.method_15363(var8 - var7 / 2.0F, 0.0F, var2 - var7);
         float var11 = class_3532.method_15363(var9 - var6 / 2.0F, 0.0F, var3 - var6);
         return new float[]{var10, var11, var7, var6};
      }
   }

   void changeInto(dev.uwuclient.o6.j.c var1) {
      if (this.changing == null) {
         if (dev.uwuclient.o6.j.wearing(var1)) {
            this.toast("check", "You wear this look", null, null, 2.0F);
         } else {
            this.changing = var1;
            this.change = 0.0F;
            Arrays.fill(this.changed, false);
            B0.m56();
            B0.m47(dev.uwuclient.or.h.SELECT, 0.95F, 0.7F);
         }
      }
   }

   private void updateChange(float var1) {
      if (this.changing != null) {
         this.change += var1 / 1.5F;

         for (d.n var5 : (d.n[])((d.n[])EnumValues.values(d.n.class))) {
            int var6 = var5.ordinal();

            float var7 = switch (var5) {
               case FEET -> 0.03F;
               case PATH -> 0.06F;
               case BACK -> 0.68F;
               case HEAD -> 0.97F;
               case BODY -> 0.5F;
               case AROUND -> 0.4F;
            };
            if (!this.changed[var6] && this.ringHeight() >= var7) {
               this.changed[var6] = true;
               this.changeSpot(this.changing, var5);
            }
         }

         if (this.change >= 1.25F) {
            this.changing = null;
            this.change = -1.0F;
         }
      }
   }

   private float ringHeight() {
      return dev.uwuclient.ex.s.SINE_IN_OUT.apply(Math.min(1.0F, this.change)) * 1.06F - 0.02F;
   }

   private void changeSpot(dev.uwuclient.o6.j.c var1, d.n var2) {
      boolean var3 = false;

      for (d.p var5 : d.items()) {
         if (var5.spot == var2) {
            Boolean var6 = var1.on.get(var5.key);
            JsonObject var7 = var1.settings.get(var5.key);
            if (var6 != null) {
               boolean var8 = var5.on();
               String var9 = var5.designName();
               if (var7 != null) {
                  var5.load(var7);
               }

               if (var6) {
                  if (!var8) {
                     d.putOn(var5, true);
                  } else if (!var9.equals(var5.designName())) {
                     var5.changed.run();
                  }

                  var3 = true;
               } else if (var8) {
                  d.takeOff(var5);
                  var3 = true;
               }
            }
         }
      }

      if (var3) {
         this.splash(var2, B0.m49());
      }
   }

   private void drawChange(w var1) {
      if (this.changing != null && this.body.known) {
         float var2 = Math.min(1.0F, this.change);
         float var3 = Math.min(1.0F, var2 / 0.1F) * Math.min(1.0F, (1.25F - this.change) / 0.3F);
         double var4 = this.body.feetY + this.body.tall * class_3532.method_15363(this.ringHeight(), 0.0F, 1.04F);
         int var6 = B0.m49();
         double var7 = 0.62 * this.body.tall / 1.8;
         var1.pushAlpha(Math.max(0.0F, var3));
         this.body.circle(var1, this.body.feetX, var4, this.body.feetZ, var7, 0.0F, 1.0F, 8.0F, v.withAlpha(var6, 0.16F));
         this.body.circle(var1, this.body.feetX, var4, this.body.feetZ, var7, 0.0F, 1.0F, 2.2F, v.withAlpha(v.lerp(var6, -1, 0.55F), 0.95F));
         float[] var9 = new float[2];
         if (this.body.project(this.body.feetX, var4, this.body.feetZ, var9)) {
            var1.glowCircle(var9[0], var9[1], 30.0F, 90.0F, v.withAlpha(var6, 0.16F));
         }

         var1.popAlpha();
      }
   }

   private void startRename(dev.uwuclient.o6.j.c var1) {
      if (this.page != p.j.LOOKS) {
         this.page(p.j.LOOKS);
      }

      this.renaming = var1;
      this.nameDraft = var1.name;
      this.nameField = new h(new h.u() {
         @Override
         public String get() {
            return p.this.nameDraft;
         }

         @Override
         public void set(String var1) {
            p.this.nameDraft = var1;
         }

         @Override
         public int maxLength() {
            return 24;
         }

         @Override
         public String placeholder() {
            return "Name your look";
         }
      }).onSubmit(() -> this.stopRename(true));
      this.nameField.focus();
      this.nameField.selectAll();
   }

   private void stopRename(boolean var1) {
      dev.uwuclient.o6.j.c var2 = this.renaming;
      if (var2 != null) {
         String var3 = this.nameDraft.trim();
         if (var1 && !var3.isEmpty() && !var3.equals(var2.name)) {
            dev.uwuclient.o6.j.c var4 = dev.uwuclient.o6.j.byName(var3);
            if (var4 == null || var4 == var2) {
               var2.name = var3;
               dev.uwuclient.o6.j.store();
            }
         }

         this.renaming = null;
         this.nameField = null;
      }
   }

   private void deleteLook(dev.uwuclient.o6.j.c var1) {
      int var2 = dev.uwuclient.o6.j.remove(var1);
      this.toast("trash-2", "Deleted " + var1.name, "Undo", () -> {
         dev.uwuclient.o6.j.restore(var1, var2);
         var1.arrive.snap(0.0F).target(1.0F);
      }, 5.0F);
      this.laterForget.add(new Object[]{this.time + 5.2F, var1});
      B0.m47(dev.uwuclient.or.h.COLLAPSE, 0.9F, 0.6F);
   }

   private void forgetLater() {
      Iterator var1 = this.laterForget.iterator();

      while (var1.hasNext()) {
         Object[] var2 = (Object[])var1.next();
         if (this.time >= (Float)var2[0]) {
            var1.remove();
            dev.uwuclient.o6.j.c var3 = (dev.uwuclient.o6.j.c)var2[1];
            if (!dev.uwuclient.o6.j.LOOKS.contains(var3)) {
               dev.uwuclient.o6.j.forget(var3);
            }
         }
      }
   }

   private void photoRail(w var1, float var2, float var3, float var4, float var5, float var6) {
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "FRAMING",
         var2,
         var3 + 4.0F,
         9.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.08F
      );
      float var7 = var3 + 18.0F;
      float var8 = (var4 - 16.0F) / 3.0F;
      float var9 = 58.0F;

      for (int var10 = 0; var10 < 3; var10++) {
         float var11 = var2 + var10 * (var8 + 8.0F);
         set(this.frameRect[var10], var11, var7, var8, var9);
         boolean var12 = this.interactive() && this.f.hover(this.frameRect[var10], var11, var7, var8, var9, dev.uwuclient.e7.e.s.a.HAND);
         float var13 = this.frameHover[var10].target(var12 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
         boolean var14 = var10 == this.frame;
         var1.roundRect(var11, var7, var8, var9, 12.0F, var14 ? v.withAlpha(B0.m49(), 0.22F) : v.lerp(234881023, 452984831, var13));
         var1.roundRectOutline(var11, var7, var8, var9, 12.0F, 1.0F, var14 ? v.withAlpha(B0.m49(), 0.8F) : 520093695);
         float var15 = FRAMES[var10];
         float var16 = 22.0F;
         float var17 = var16 * var15;
         if (var17 > 34.0F) {
            var17 = 34.0F;
            var16 = var17 / var15;
         }

         var1.roundRectOutline(
            var11 + var8 / 2.0F - var17 / 2.0F, var7 + 21.0F - var16 / 2.0F, var17, var16, 3.0F, 1.4F, var14 ? -1 : dev.uwuclient.e7.w.TEXT_2
         );
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            FRAME_NAMES[var10],
            var11 + var8 / 2.0F,
            var7 + 45.0F,
            11.0F,
            var14 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      float var26 = var7 + var9 + 16.0F;
      set(this.dofRect, var2, var26, var4, 44.0F);
      boolean var27 = this.interactive() && this.f.hover(this.dofRect, var2, var26, var4, 44.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var28 = this.dofHover.target(var27 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
      var1.roundRect(var2, var26, var4, 44.0F, 14.0F, v.lerp(234881023, 452984831, var28));
      var1.icon("aperture", var2 + 22.0F, var26 + 22.0F, 16.0F, dev.uwuclient.e7.w.TEXT_2);
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "Soft background",
         var2 + 40.0F,
         var26 + 22.0F,
         12.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      this.dofSwitch.render(this.f, var2 + var4 - 52.0F, var26 + 11.0F, 40.0F, 22.0F, this.dof, var27, false);
      float var29 = var26 + 66.0F;
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM, "LAST SHOT", var2, var29, 9.5F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.08F
      );
      float var30 = var5 - 100.0F;
      float var31 = Math.max(40.0F, var30 - var29 - 30.0F);
      float var32 = this.shotIn.update(var6);
      if (this.lastShot != null) {
         float var18 = this.lastShotAspect;
         float var19 = var31 * var18 > var4 ? var4 : var31 * var18;
         float var20 = var19 / var18;
         float var21 = var2 + (var4 - var19) / 2.0F;
         float var22 = var29 + 16.0F + (1.0F - var32) * 30.0F;
         var1.pushAlpha(Math.min(1.0F, var32));
         var1.shadow(var21, var22, var19, var20, 10.0F, 18.0F, 1610612736);
         var1.image(this.lastShot, var21, var22, var19, var20, 10.0F, -1);
         var1.roundRectOutline(var21, var22, var19, var20, 10.0F, 1.0F, 1090519039);
         var1.popAlpha();
      } else {
         var1.roundRectOutline(var2, var29 + 16.0F, var4, var31, 12.0F, 1.0F, 452984831);
         var1.icon("image", var2 + var4 / 2.0F, var29 + 16.0F + var31 / 2.0F - 10.0F, 18.0F, dev.uwuclient.e7.w.TEXT_3);
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            "Your photos go to your screenshots",
            var2 + var4 / 2.0F,
            var29 + 16.0F + var31 / 2.0F + 14.0F,
            10.5F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      set(this.fitRect, var2, var30, var4, 40.0F);
      boolean var33 = this.interactive() && this.f.hover(this.fitRect, var2, var30, var4, 40.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var34 = this.fitHover.target(var33 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
      var1.roundRect(var2, var30, var4, 40.0F, 20.0F, v.lerp(352321535, 620756991, var34));
      var1.roundRectOutline(var2, var30, var4, 40.0F, 20.0F, 1.0F, 872415231);
      float var35 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Fit check", 12.5F);
      var1.icon("film", var2 + var4 / 2.0F - var35 / 2.0F - 12.0F, var30 + 20.0F, 15.0F, dev.uwuclient.e7.w.TEXT);
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         "Fit check",
         var2 + var4 / 2.0F - var35 / 2.0F + 4.0F,
         var30 + 20.0F,
         12.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var36 = var5 - 50.0F;
      set(this.shutterRect, var2, var36, var4, 50.0F);
      boolean var37 = this.interactive() && this.f.hover(this.shutterRect, var2, var36, var4, 50.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var23 = this.shutterHover.target(var37 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
      var1.shadow(var2, var36, var4, 50.0F, 25.0F, 18.0F, 1426063360);
      if (var23 > 0.01F) {
         var1.glow(var2, var36, var4, 50.0F, 25.0F, 16.0F, v.withAlpha(B0.m49(), 0.35F * var23));
      }

      var1.roundRectGradient(var2, var36, var4, 50.0F, 25.0F, 0.0F, v.lerp(B0.m49(), -1, 0.1F + 0.1F * var23), v.lerp(B0.m49(), -15069389, 0.25F));
      float var24 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Take the photo", 13.0F);
      float var25 = var2 + var4 / 2.0F - var24 / 2.0F - 14.0F;
      var1.circle(var25, var36 + 25.0F, 9.0F, -1);
      var1.circle(var25, var36 + 25.0F, 5.5F, B0.m49());
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD, "Take the photo", var25 + 16.0F, var36 + 25.0F, 13.0F, -1, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private float[] frameBox() {
      w var1 = dev.uwuclient.er.t.get().canvas();
      float var2 = var1.width();
      float var3 = var1.height();
      float var4 = this.fit >= 0.0F ? var2 : this.railX(var2, 1.0F) - 10.0F;
      float var5 = FRAMES[this.frame];
      float var6 = var3 - 44.0F - 28.0F;
      float var7 = var6 * var5;
      if (var7 > var4 - 60.0F) {
         var7 = var4 - 60.0F;
         var6 = var7 / var5;
      }

      float var8 = this.fit >= 0.0F ? var2 / 2.0F : var4 / 2.0F;
      return new float[]{var8 - var7 / 2.0F, (var3 - var6) / 2.0F, var7, var6};
   }

   private void photoOverlay(w var1, float var2, float var3, float var4) {
      if (!(this.fit >= 0.0F)) {
         float[] var5 = this.frameBox();
         float var6 = 0.42F * var4;
         var1.rect(0.0F, 0.0F, var2, var5[1], v.withAlpha(-16448502, var6));
         var1.rect(0.0F, var5[1] + var5[3], var2, var3 - var5[1] - var5[3], v.withAlpha(-16448502, var6));
         var1.rect(0.0F, var5[1], var5[0], var5[3], v.withAlpha(-16448502, var6));
         var1.rect(var5[0] + var5[2], var5[1], var2 - var5[0] - var5[2], var5[3], v.withAlpha(-16448502, var6));
         var1.pushAlpha(var4);

         for (int var7 = 1; var7 < 3; var7++) {
            var1.line(var5[0] + var5[2] * var7 / 3.0F, var5[1], var5[0] + var5[2] * var7 / 3.0F, var5[1] + var5[3], 1.0F, 587202559);
            var1.line(var5[0], var5[1] + var5[3] * var7 / 3.0F, var5[0] + var5[2], var5[1] + var5[3] * var7 / 3.0F, 1.0F, 587202559);
         }

         float var9 = 18.0F;
         int var8 = -570425345;
         var1.line(var5[0], var5[1], var5[0] + var9, var5[1], 2.0F, var8);
         var1.line(var5[0], var5[1], var5[0], var5[1] + var9, 2.0F, var8);
         var1.line(var5[0] + var5[2], var5[1], var5[0] + var5[2] - var9, var5[1], 2.0F, var8);
         var1.line(var5[0] + var5[2], var5[1], var5[0] + var5[2], var5[1] + var9, 2.0F, var8);
         var1.line(var5[0], var5[1] + var5[3], var5[0] + var9, var5[1] + var5[3], 2.0F, var8);
         var1.line(var5[0], var5[1] + var5[3], var5[0], var5[1] + var5[3] - var9, 2.0F, var8);
         var1.line(var5[0] + var5[2], var5[1] + var5[3], var5[0] + var5[2] - var9, var5[1] + var5[3], 2.0F, var8);
         var1.line(var5[0] + var5[2], var5[1] + var5[3], var5[0] + var5[2], var5[1] + var5[3] - var9, 2.0F, var8);
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            FRAME_NAMES[this.frame] + "  ·  drag to turn, scroll to zoom",
            var5[0] + var5[2] / 2.0F,
            var5[1] + var5[3] + 14.0F,
            10.5F,
            v.withAlpha(dev.uwuclient.e7.w.TEXT, 0.8F),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
      }
   }

   void shoot() {
      this.flash.snap(1.0F);
      this.shooting = true;
      B0.m47(dev.uwuclient.or.h.SELECT, 1.4F, 0.7F);
   }

   private void takePhoto() {
      float[] var1 = this.frameBox();
      w var2 = dev.uwuclient.er.t.get().canvas();
      float var3 = var2.width();
      Path var4 = this.field_22787.field_1697.toPath().resolve("screenshots");
      String var5 = "UwuClient_" + LocalDateTime.now().format(SHOT_NAME) + ".png";
      class_318.method_1663(this.field_22787.method_1522(), var5x -> {
         class_1011 var6 = null;

         try {
            class_1011 var7 = var5x;

            try {
               float var8 = var5x.method_4307() / var3;
               int var9 = class_3532.method_15340(Math.round(var1[0] * var8), 0, var5x.method_4307() - 2);
               int var10 = class_3532.method_15340(Math.round(var1[1] * var8), 0, var5x.method_4323() - 2);
               int var11 = class_3532.method_15340(Math.round(var1[2] * var8), 1, var5x.method_4307() - var9);
               int var12 = class_3532.method_15340(Math.round(var1[3] * var8), 1, var5x.method_4323() - var10);
               var6 = new class_1011(var11, var12, false);
               var5x.method_47594(var6, var9, var10, 0, 0, var11, var12, false, false);
               float var13 = Math.min(1.0F, 480.0F / Math.max(var11, var12));
               class_1011 var14 = new class_1011(Math.max(1, Math.round(var11 * var13)), Math.max(1, Math.round(var12 * var13)), false);
               var6.method_4300(0, 0, var11, var12, var14);
               if (this.lastShot != null) {
                  this.lastShot.close();
               }

               this.lastShot = dev.uwuclient.er.m.t.of("atelier shot", var14);
               this.lastShotAspect = (float)var11 / var12;
               this.shotIn.snap(0.0F).target(1.0F);
               class_1011 var15 = var6;
               var6 = null;
               class_156.method_27958().execute(() -> {
                  try {
                     class_1011 var3xx = var15;

                     try {
                        Files.createDirectories(var4);
                        var15.method_4314(var4.resolve(var5));
                     } catch (Throwable var7x) {
                        if (var15 != null) {
                           try {
                              var3xx.close();
                           } catch (Throwable var6x) {
                              var7x.addSuppressed(var6x);
                           }
                        }

                        throw var7x;
                     }

                     if (var15 != null) {
                        var15.close();
                     }
                  } catch (IOException var8x) {
                     qo.LOGGER.warn("Could not save the photo: {}", var8x.toString());
                  }
               });
               this.toast("image", "Saved to your screenshots", "Show", () -> class_156.method_668().method_672(new File(var4.toFile(), var5)), 4.5F);
            } catch (Throwable var17) {
               if (var5x != null) {
                  try {
                     var7.close();
                  } catch (Throwable var16) {
                     var17.addSuppressed(var16);
                  }
               }

               throw var17;
            }

            if (var5x != null) {
               var5x.close();
            }
         } catch (RuntimeException var18) {
            qo.LOGGER.warn("Could not take the photo: {}", var18.toString());
            if (var6 != null) {
               var6.close();
            }
         }
      });
   }

   void setDof(boolean var1) {
      if (this.dof != var1) {
         this.dof = var1;
         y.BOKEH.setPreviewing(var1);
      }
   }

   void fitCheck() {
      if (!(this.fit >= 0.0F)) {
         this.fit = 0.0F;
         this.frame = 0;
         B0.m57();
         B0.m47(dev.uwuclient.or.h.SELECT, 0.9F, 0.7F);
      }
   }

   private void updateFit(float var1) {
      if (!(this.fit < 0.0F)) {
         this.fit = fitHold >= 0.0F ? fitHold : this.fit + var1;
         float var2 = Math.min(1.0F, this.fit / 6.5F);
         float var3 = dev.uwuclient.ex.s.SINE_IN_OUT.apply(var2);
         B0.m55(
            class_3532.method_16439(var3, 0.0F, 360.0F),
            class_3532.method_16439(dev.uwuclient.ex.s.CUBIC_IN_OUT.apply(var2), FIT[2], FIT[3]),
            class_3532.method_16439(var3, FIT[0], FIT[1])
         );
         if (this.fit >= 7.1F) {
            this.fit = -1.0F;
            B0.m56();
         }
      }
   }

   private float fitFrameY() {
      float var1 = Math.min(1.0F, this.fit / 6.5F);
      return class_3532.method_16439(dev.uwuclient.ex.s.SINE_IN_OUT.apply(var1), FIT[4], FIT[5]);
   }

   private void fitOverlay(w var1, float var2, float var3) {
      float[] var4 = this.frameBox();
      float var5 = Math.min(1.0F, this.fit / 0.4F) * Math.min(1.0F, (7.1F - this.fit) / 0.4F);
      float var6 = 0.94F * Math.max(0.0F, var5);
      var1.rect(0.0F, 0.0F, var4[0], var3, v.withAlpha(-16448502, var6));
      var1.rect(var4[0] + var4[2], 0.0F, var2 - var4[0] - var4[2], var3, v.withAlpha(-16448502, var6));
      var1.pushAlpha(Math.max(0.0F, var5));
      float var7 = this.fit % 1.0F < 0.6F ? 1.0F : 0.35F;
      var1.circle(var4[0] + 22.0F, var4[1] + 22.0F, 5.0F, v.withAlpha(-42386, var7));
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         "FIT CHECK",
         var4[0] + 34.0F,
         var4[1] + 22.0F,
         11.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.12F
      );
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         String.format(Locale.ROOT, "0:%02d", (int)Math.min(6.5F, this.fit)),
         var4[0] + var4[2] - 20.0F,
         var4[1] + 22.0F,
         11.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.text(
         dev.uwuclient.er.o.y.REGULAR,
         "Esc to stop",
         var4[0] + var4[2] / 2.0F,
         var4[1] + var4[3] - 16.0F,
         10.0F,
         v.withAlpha(dev.uwuclient.e7.w.TEXT_2, 0.7F),
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.popAlpha();
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      dev.uwuclient.er.t var3 = dev.uwuclient.er.t.get();
      float var4 = var3.fromGui(var1.comp_4798());
      float var5 = var3.fromGui(var1.comp_4799());
      this.pointerDown = true;
      if (!this.closing && !(this.fit >= 0.0F) && var1.method_74245() == 0) {
         p.m var6 = this.toast;
         if (var6 != null && var6.action != null && inside(var6.rect, var4, var5)) {
            this.toast = null;
            if (var6.onAction != null) {
               var6.onAction.run();
            }

            B0.m37(dev.uwuclient.or.h.CLICK);
            return true;
         } else {
            if (this.nameField != null) {
               if (this.nameField.mouseDown(var4, var5)) {
                  return true;
               }

               this.stopRename(true);
            }

            if (this.railIn.value() > 0.5F) {
               for (p.j var10 : (p.j[])((p.j[])EnumValues.values(p.j.class))) {
                  if (inside(this.tabRect[var10.ordinal()], var4, var5)) {
                     this.page(var10);
                     return true;
                  }
               }
            }

            if (this.page != p.j.PHOTO) {
               if (inside(this.wearRect, var4, var5)) {
                  this.leave(true);
                  return true;
               }

               if (inside(this.backRect, var4, var5)) {
                  this.leave(false);
                  return true;
               }
            }

            boolean var11 = this.overRail(var4);
            switch (this.page) {
               case WARDROBE:
                  if (var11 && this.wardrobeClick(var4, var5)) {
                     return true;
                  }

                  if (!var11) {
                     g.l var15 = this.handles.at(var4, var5);
                     if (var15 != null) {
                        this.holding = var15;
                        this.nextHandleFx = 0.0F;
                        B0.m47(dev.uwuclient.or.h.CLICK, 1.15F, 0.5F);
                        return true;
                     }

                     d.n var18 = this.spotAt(var4, var5, var0 -> d.on(var0) != null);
                     if (var18 != null) {
                        d.p var20 = this.wornOn(var18);
                        if (var20 != null) {
                           this.selectItem(var20, true);
                           var20.bump.impulse(6.0F);
                           B0.m47(dev.uwuclient.or.h.TAB, 1.1F, 0.6F);
                           return true;
                        }
                     }
                  }
                  break;
               case LOOKS:
                  if (var11) {
                     for (dev.uwuclient.o6.j.c var16 : new ArrayList<>(dev.uwuclient.o6.j.LOOKS)) {
                        if (inside(var16.rename, var4, var5)) {
                           this.startRename(var16);
                           return true;
                        }

                        if (inside(var16.delete, var4, var5)) {
                           this.deleteLook(var16);
                           return true;
                        }
                     }

                     for (dev.uwuclient.o6.j.c var17 : dev.uwuclient.o6.j.LOOKS) {
                        float[] var19 = var17.rect;
                        if (var4 >= var19[0]
                           && var4 < var19[0] + var19[2]
                           && var5 >= var19[1]
                           && var5 < var19[1] + var19[3] + 44.0F
                           && var5 >= this.viewTop
                           && var5 <= this.viewBottom) {
                           this.changeInto(var17);
                           return true;
                        }
                     }

                     if (inside(this.saveRect, var4, var5)) {
                        this.saveLook(null);
                        return true;
                     }
                  }
                  break;
               case PHOTO:
                  for (int var12 = 0; var12 < 3; var12++) {
                     if (inside(this.frameRect[var12], var4, var5)) {
                        this.frame = var12;
                        B0.m37(dev.uwuclient.or.h.TAB);
                        return true;
                     }
                  }

                  if (inside(this.dofRect, var4, var5)) {
                     this.setDof(!this.dof);
                     B0.m37(this.dof ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
                     return true;
                  }

                  if (inside(this.shutterRect, var4, var5)) {
                     this.shoot();
                     return true;
                  }

                  if (inside(this.fitRect, var4, var5)) {
                     this.fitCheck();
                     return true;
                  }
            }

            if (!var11) {
               if (var2) {
                  this.aimAt(this.selected, false);
                  return true;
               }

               this.orbiting = true;
               this.lastX = var4;
               this.lastY = var5;
            }

            return true;
         }
      } else {
         return true;
      }
   }

   private boolean wardrobeClick(float var1, float var2) {
      for (d.p var4 : d.items()) {
         if (inside(var4.chipRect, var1, var2)) {
            if (var4 != this.selected) {
               this.selectItem(var4, true);
               B0.m37(dev.uwuclient.or.h.TAB);
            } else {
               this.aimAt(var4, false);
            }

            return true;
         }
      }

      boolean var17 = var2 >= this.viewTop && var2 <= this.viewBottom;
      if (!var17) {
         return true;
      } else {
         d.p var18 = this.selected;

         for (int var5 = 0; var5 < var18.designs(); var5++) {
            if (inside(var18.cards[var5], var1, var2) && var18.away != var5) {
               this.pressItem = var18;
               this.pressIndex = var5;
               this.pressX = var1;
               this.pressY = var2;
               return true;
            }
         }

         if (var18.tint != null && var18.tint.takes()) {
            for (int var19 = 0; var19 < this.swatchRect.length; var19++) {
               if (inside(this.swatchRect[var19], var1, var2)) {
                  this.pressDrop = var19;
                  this.pressX = var1;
                  this.pressY = var2;
                  return true;
               }
            }
         }

         for (p.l var6 : this.rows) {
            if (!(var2 < var6.y()) && !(var2 > var6.y() + var6.h())) {
               Object var7 = this.widgets.get(var6.setting());
               dev.uwuclient.eb.k.d var10000 = var6.setting();
               Objects.requireNonNull(var10000);
               Object var8 = var10000;
               switch (var8) {
                  case dev.uwuclient.eb.k.t var10:
                     if (var7 instanceof dev.uwuclient.e7.m.z var21 && var21.mouseDown(var1, var2)) {
                        this.sliding = var21;
                        this.touched(var18);
                        return true;
                     }
                     break;
                  case dev.uwuclient.eb.k.v var23:
                     dev.uwuclient.eb.k.v var11 = (dev.uwuclient.eb.k.v)var8;
                     var11.toggle();
                     B0.m37(var11.enabled() ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
                     this.touched(var18);
                     return true;
                  case dev.uwuclient.eb.k.y var24:
                     dev.uwuclient.eb.k.y var12 = (dev.uwuclient.eb.k.y)var8;
                     Object var13 = this.widgets.get(new p.b(var12));
                     boolean var14 = var7 instanceof dev.uwuclient.e7.m.a var16 && var16.mouseDown(var1, var2)
                        || var13 instanceof dev.uwuclient.e7.m.m var15 && var15.mouseDown(var1, var2);
                     if (var14) {
                        this.touched(var18);
                        return true;
                     }
                     break;
                  default:
               }
            }
         }

         return true;
      }
   }

   private void touched(d.p var1) {
      if (!var1.on()) {
         d.p var2 = d.clash(var1);
         if (var2 != null) {
            d.takeOff(var2);
         }

         d.putOn(var1, true);
         this.splash(var1.spot, B0.m49());
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      dev.uwuclient.er.t var6 = dev.uwuclient.er.t.get();
      float var7 = var6.fromGui(var1.comp_4798());
      float var8 = var6.fromGui(var1.comp_4799());
      if (this.nameField != null && this.nameField.focused()) {
         this.nameField.mouseDrag(var7, var8);
         return true;
      } else if (this.sliding != null) {
         this.sliding.mouseDrag(var7);
         if (this.selected.key.equals("rings") && this.time >= this.nextHandleFx) {
            this.nextHandleFx = this.time + 0.45F;
            d.ring();
         }

         return true;
      } else if (this.holding != null) {
         this.handles.drag(this.holding, this.body, var7, var8);
         if (this.holding.item.key.equals("wings") && this.time >= this.nextHandleFx) {
            this.nextHandleFx = this.time + 0.8F;
            e.preview(dev.uwuclient.en.t.b.SPREAD, 1.2F);
         }

         return true;
      } else {
         if (this.orbiting) {
            B0.m58(var7 - this.lastX, var8 - this.lastY);
            this.lastX = var7;
            this.lastY = var8;
            this.returnAt = -1.0F;
         }

         return true;
      }
   }

   public boolean method_25406(class_11909 var1) {
      this.pointerDown = false;
      if (this.nameField != null) {
         this.nameField.mouseUp();
      }

      if (this.pressItem != null) {
         d.p var5 = this.pressItem;
         int var6 = this.pressIndex;
         this.pressItem = null;
         this.pressIndex = -1;
         this.clickCard(var5, var6);
         return true;
      } else if (this.pressDrop >= 0) {
         int var4 = this.pressDrop;
         this.pressDrop = -1;
         d.p var3 = this.selected;
         this.touched(var3);
         this.colour(var3, var4 == 0 ? B0.m49() : DROPS[var4 - 1], var4 == 0);
         this.splash(var3.spot, var4 == 0 ? B0.m49() : DROPS[var4 - 1]);
         return true;
      } else if (this.dragItem == null && this.dragColour == 0) {
         if (this.sliding != null) {
            this.sliding.mouseUp();
            this.sliding = null;
            B0.m37(dev.uwuclient.or.h.SLIDER_TICK);
         }

         if (this.holding != null) {
            d.p var2 = this.holding.item;
            this.holding = null;
            var2.changed.run();
            if (var2.key.equals("rings")) {
               d.ring();
            }

            B0.m37(dev.uwuclient.or.h.SLIDER_TICK);
         }

         this.orbiting = false;
         return true;
      } else {
         this.drop();
         return true;
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      dev.uwuclient.er.t var9 = dev.uwuclient.er.t.get();
      float var10 = var9.fromGui(var1);
      float var11 = var9.fromGui(var3);
      if (this.closing || this.fit >= 0.0F) {
         return true;
      } else if (this.overRail(var10)) {
         int var13 = this.page.ordinal();
         this.scrollTarget[var13] = class_3532.method_15363(this.scrollTarget[var13] - (float)var7 * 48.0F, 0.0F, this.scrollMax[var13]);
         return true;
      } else {
         if (this.page == p.j.WARDROBE && this.holding == null) {
            d.n var12 = this.spotAt(var10, var11, var0 -> d.on(var0) != null);
            if (var12 != null) {
               this.cycle(var12, var7 < 0.0 ? 1 : -1);
               return true;
            }
         }

         B0.m59(var7);
         return true;
      }
   }

   void cycle(d.n var1, int var2) {
      d.p var3 = this.wornOn(var1);
      if (var3 != null) {
         this.selectItem(var3, false);
         dev.uwuclient.eb.k.y var4 = var3.design;
         int var5 = var4.modes().size();
         var4.select(Math.floorMod(var4.index() + var2, var5));
         var3.changed.run();
         this.pill(var1, var3.name, var4.get());
         if (this.returnAt > 0.0F) {
            this.returnAt = this.time + 1.9F;
         }

         this.splash(var1, B0.m49());
         B0.m47(dev.uwuclient.or.h.TAB, 1.1F + 0.05F * (var4.index() % 3), 0.7F);
         float[] var6 = var3.cards[var4.index()];
         int var7 = p.j.WARDROBE.ordinal();
         if (var6[3] > 0.0F && (var6[1] < this.viewTop || var6[1] + var6[3] > this.viewBottom)) {
            this.scrollTarget[var7] = class_3532.method_15363(this.scrollTarget[var7] + var6[1] - this.viewTop - 8.0F, 0.0F, this.scrollMax[var7]);
         }
      }
   }

   public boolean method_25404(class_11908 var1) {
      int var2 = var1.comp_4795();
      if (this.nameField != null && this.nameField.focused()) {
         if (var2 == 256) {
            this.stopRename(false);
            return true;
         } else if (var2 != 257 && var2 != 335) {
            this.nameField.keyPressed(var2);
            return true;
         } else {
            this.stopRename(true);
            return true;
         }
      } else if (var2 == 256) {
         if (this.fit >= 0.0F) {
            this.fit = -1.0F;
            B0.m56();
            return true;
         } else if (this.dragItem == null && this.dragColour == 0 && this.holding == null) {
            this.leave(true);
            return true;
         } else {
            this.cancelDrag();
            return true;
         }
      } else {
         return true;
      }
   }

   public boolean method_25400(class_11905 var1) {
      if (this.nameField != null && this.nameField.focused()) {
         this.nameField.charTyped(var1.comp_4793());
      }

      return true;
   }

   public void method_25393() {
      this.forgetLater();
   }

   void page(p.j var1) {
      if (var1 != this.page) {
         this.page = var1;
         B0.m37(dev.uwuclient.or.h.TAB);
         if (var1 != p.j.PHOTO) {
            this.setDof(false);
         }

         if (var1 != p.j.LOOKS) {
            this.stopRename(true);
         }
      }
   }

   p.j page() {
      return this.page;
   }

   void select(d.p var1) {
      this.selectItem(var1, true);
   }

   void frame(int var1) {
      this.frame = class_3532.method_15340(var1, 0, FRAMES.length - 1);
   }

   void scrollTo(float var1) {
      int var2 = this.page.ordinal();
      this.scrollTarget[var2] = class_3532.method_15363(var1, 0.0F, this.scrollMax[var2]);
   }

   String layoutInGui() {
      float var1 = 1.0F / dev.uwuclient.er.t.get().fromGui(1.0);
      StringBuilder var2 = new StringBuilder();

      for (d.n var6 : (d.n[])((d.n[])EnumValues.values(d.n.class))) {
         float[] var7 = this.body.spots[var6.ordinal()];
         var2.append(String.format(Locale.ROOT, "%s %.0f;%.0f r%.0f/%.0f | ", var6, var7[0] * var1, var7[1] * var1, var7[2] * var1, var7[3] * var1));
      }

      for (d.p var11 : d.items()) {
         var2.append(
            String.format(
               Locale.ROOT,
               "chip:%s %.0f;%.0f | ",
               var11.key,
               (var11.chipRect[0] + var11.chipRect[2] / 2.0F) * var1,
               (var11.chipRect[1] + var11.chipRect[3] / 2.0F) * var1
            )
         );
      }

      d.p var10 = this.selected;

      for (int var12 = 0; var12 < var10.designs(); var12++) {
         float[] var17 = var10.cards[var12];
         var2.append(
            String.format(
               Locale.ROOT, "card:%s %.0f;%.0f | ", var10.designName(var12), (var17[0] + var17[2] / 2.0F) * var1, (var17[1] + var17[3] / 2.0F) * var1
            )
         );
      }

      for (g.l var18 : this.handles.all()) {
         if (var18.visible) {
            var2.append(String.format(Locale.ROOT, "handle:%s.%s %.0f;%.0f | ", var18.item.key, var18.setting.id(), var18.x * var1, var18.y * var1));
         }
      }

      for (p.l var19 : this.rows) {
         var2.append(String.format(Locale.ROOT, "row:%s y%.0f-%.0f | ", var19.setting().id(), var19.y() * var1, (var19.y() + var19.h()) * var1));
      }

      for (int var15 = 0; var15 < this.swatchRect.length; var15++) {
         var2.append(
            String.format(
               Locale.ROOT,
               "swatch%d %.0f;%.0f | ",
               var15,
               (this.swatchRect[var15][0] + this.swatchRect[var15][2] / 2.0F) * var1,
               (this.swatchRect[var15][1] + this.swatchRect[var15][3] / 2.0F) * var1
            )
         );
      }

      float[][] var16 = new float[][]{
         this.wearRect,
         this.backRect,
         this.saveRect,
         this.shutterRect,
         this.fitRect,
         this.dofRect,
         this.tabRect[0],
         this.tabRect[1],
         this.tabRect[2],
         this.frameRect[0],
         this.frameRect[1],
         this.frameRect[2]
      };
      String[] var20 = new String[]{"wear", "back", "save", "shutter", "fit", "dof", "tabWardrobe", "tabLooks", "tabPhoto", "frame0", "frame1", "frame2"};

      for (int var21 = 0; var21 < var16.length; var21++) {
         var2.append(
            String.format(
               Locale.ROOT,
               "%s %.0f;%.0f | ",
               var20[var21],
               (var16[var21][0] + var16[var21][2] / 2.0F) * var1,
               (var16[var21][1] + var16[var21][3] / 2.0F) * var1
            )
         );
      }

      int var22 = 0;

      for (dev.uwuclient.o6.j.c var8 : dev.uwuclient.o6.j.LOOKS) {
         var2.append(
            String.format(
               Locale.ROOT,
               "look%d(%s) %.0f;%.0f | ",
               var22++,
               var8.name,
               (var8.rect[0] + var8.rect[2] / 2.0F) * var1,
               (var8.rect[1] + var8.rect[3] / 2.0F) * var1
            )
         );
      }

      var2.append(String.format(Locale.ROOT, "scroll %.0f/%.0f", this.scroll[this.page.ordinal()].value() * var1, this.scrollMax[this.page.ordinal()] * var1));
      return var2.toString();
   }

   private record a(String text, String sub, float[] age) {
   }

   private record b(dev.uwuclient.eb.k.d<?> setting) {
   }

   public static enum j {
      WARDROBE("Wardrobe", "Drag a design onto yourself"),
      LOOKS("Looks", "Your outfits, one click away"),
      PHOTO("Photo", "Frame yourself, then shoot");

      final String label;
      final String line;

      private j(String var3, String var4) {
         this.label = var3;
         this.line = var4;
      }
   }

   private record l(dev.uwuclient.eb.k.d<?> setting, float y, float h) {
   }

   private record m(String icon, String text, String action, Runnable onAction, float[] age, float life, float[] rect, z hover) {
   }

   private record q(
      d.p item, int index, int colour, float x0, float y0, float x1, float y1, float s0, float s1, float length, float[] age, Runnable done
   ) {
   }

   private record t(float x, float y, float r, int colour, float[] age) {
   }
}
