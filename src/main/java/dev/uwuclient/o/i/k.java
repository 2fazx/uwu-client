package dev.uwuclient.o.i;

import dev.uwuclient.qf;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import net.minecraft.class_1937;
import net.minecraft.class_3532;
import net.minecraft.class_5321;
import net.minecraft.class_638;

public final class k extends dev.uwuclient.o.p {
   private static final float PAD = 8.0F;
   private static final float HEAD = 24.0F;
   private static final float TILE = 18.0F;
   private static final float CELL = 14.0F;
   private static final float GAP = 2.2F;
   private static final float INNER = 0.7F;
   private static final float PITCH = 16.2F;
   private static final float INSET = 3.0F;
   private static final float MAP = 143.6F;
   private static final float WELL = 149.6F;
   private static final float W = 165.6F;
   private static final float LEGEND_ROW = 10.5F;
   private static final int OFF_MAP = -11910301;
   private static final int INK = -14936271;
   private static final int CREAM = -1120513;
   private static final int CROSS = -15651;
   private static final double SAMPLE_X = 96400.0;
   private static final double SAMPLE_Z = 41800.0;
   private static final int GRID = 36;
   private static final String[] ZOOMS = new String[]{"Near", "Normal", "Far", "World"};
   private static final float[] ACROSS = new float[]{6.0F, 9.0F, 14.0F, 36.0F};
   private static final float NUMBER_MIN = 2.8F;
   private static final float ARROW_REACH = 6.6F;
   private static final dev.uwuclient.o4.o.p SAMPLE = new dev.uwuclient.o4.o.p(dev.uwuclient.o4.o.l.NA_EAST, 12);
   private static final dev.uwuclient.o4.o.p SAMPLE_STAFF = new dev.uwuclient.o4.o.p(dev.uwuclient.o4.o.l.NA_EAST, 13);
   private static final dev.uwuclient.o4.o.p SAMPLE_MEDIA = new dev.uwuclient.o4.o.p(dev.uwuclient.o4.o.l.NA_EAST, 3);
   private static final List<dev.uwuclient.o4.o.p> GOLIATHS = dev.uwuclient.o4.o.all();
   private static final int[][] SQUARES = new int[GOLIATHS.size()][];
   private static final int[] JOINS = new int[GOLIATHS.size()];
   private static boolean frozen;
   private static double devX;
   private static double devZ;
   private static class_5321<class_1937> devDimension;
   private final dev.uwuclient.eb.k.y map = this.mode(
      "map", "Map", "Donut SMP's goliaths, or the classic map of its 81 regions", "Goliaths", new String[]{"Goliaths", "Classic"}
   );
   private final dev.uwuclient.eb.k.y zoom = this.mode("zoom", "Zoom", "How much of the goliath map it shows around you", "Normal", ZOOMS);
   private final dev.uwuclient.eb.k.v numbers = this.bool("numbers", "Region numbers", "The number of every region on the map", true);
   private final dev.uwuclient.eb.k.v legend = this.bool("legend", "Legend", "Which colour is which server location", true);
   private final dev.uwuclient.eb.k.v next = this.bool("next", "Next region", "The region you are heading for and how far away it is", true);
   private final dev.uwuclient.eb.k.v staff = this.bool(
      "staff", "Staff and media", "Dots on the goliaths where the Goliath Checker or the Goliath Atlas knows staff or media", true
   );
   private double x;
   private double z;
   private float yaw;
   private boolean overworld = true;
   private long stepped = -1L;
   private class_638 level;
   private boolean placed;
   private boolean live;
   private float clock;
   private final dev.uwuclient.ex.z markX = new dev.uwuclient.ex.z(0.0F, 90.0F, 19.0F);
   private final dev.uwuclient.ex.z markZ = new dev.uwuclient.ex.z(0.0F, 90.0F, 19.0F);
   private final dev.uwuclient.ex.z litX = new dev.uwuclient.ex.z(0.0F, 90.0F, 19.0F);
   private final dev.uwuclient.ex.z litZ = new dev.uwuclient.ex.z(0.0F, 90.0F, 19.0F);
   private final dev.uwuclient.ex.z onMap = dev.uwuclient.ex.z.smooth(1.0F);
   private final dev.uwuclient.ex.z mapped = dev.uwuclient.ex.z.smooth(1.0F);
   private final k.r now = new k.r();
   private final k.r before = new k.r();
   private float roll = 1.0F;
   private j.c ahead;
   private float markPx;
   private float markPy;
   private boolean goliathMode;
   private final dev.uwuclient.ex.z viewU = new dev.uwuclient.ex.z(18.0F, 90.0F, 19.0F);
   private final dev.uwuclient.ex.z viewV = new dev.uwuclient.ex.z(18.0F, 90.0F, 19.0F);
   private final dev.uwuclient.ex.z across = new dev.uwuclient.ex.z(9.0F, 90.0F, 19.0F);
   private dev.uwuclient.o4.o.p litNow;
   private dev.uwuclient.o4.o.p litBefore;
   private float litK = 1.0F;
   private dev.uwuclient.o4.o.n goliathAhead;
   private double scale = 1.0;
   private float ox;
   private float oy;
   private float sq;
   private float outerGap;
   private float innerGap;
   private float roundCorner;
   private float flatCorner;
   private final float[] rect = new float[4];
   private dev.uwuclient.o4.o.p checked;
   private boolean checkedStaff;
   private boolean checkedMedia;
   private final float[] numberDx = new float[GOLIATHS.size()];
   private final float[] numberDy = new float[GOLIATHS.size()];
   private final long[] numberFrame = new long[GOLIATHS.size()];
   private final float[] numberShow = new float[GOLIATHS.size()];
   private float stepDt;
   private float winX0;
   private float winY0;
   private float winX1;
   private float winY1;
   private final k.r scratch = new k.r();

   public k() {
      super("region_map", "Region Map", "Donut SMP's regions, and which one you are in", "earth", 0.0, 0.36);
      this.zoom.visibleWhen(this::goliaths);
      this.staff.visibleWhen(() -> this.goliaths() && knowsStaff());
   }

   private boolean goliaths() {
      return !this.map.is("Classic");
   }

   @Override
   protected float cornerRadius() {
      return 9.0F;
   }

   @Override
   protected void onEnable() {
      this.placed = false;
      this.now.key = "";
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      var2[0] = 165.6F;
      int var3 = this.goliaths() ? 3 : 2;
      var2[1] = this.legendTop() + (this.legend.enabled() ? var3 * 10.5F + 1.0F : 0.0F) + 8.0F - 3.0F;
   }

   private float mapTop() {
      return 36.0F;
   }

   private float legendTop() {
      return this.mapTop() + 149.6F + 7.0F;
   }

   private void step(dev.uwuclient.o.t var1) {
      long var2 = dev.uwuclient.er.t.get().frame();
      if (var2 != this.stepped) {
         this.stepped = var2;
         boolean var4 = this.goliaths();
         if (var1.level != this.level || var4 != this.goliathMode) {
            this.level = var1.level;
            this.goliathMode = var4;
            this.placed = false;
         }

         float var5 = frozen ? 0.0F : dev.uwuclient.ex.t.PANEL.dt(var1.dt);
         this.stepDt = var5;
         if (!frozen) {
            this.clock = this.clock + var1.dt;
         }

         this.live = var1.live();
         class_5321 var6 = class_1937.field_25179;
         if (var1.live()) {
            float var7 = var1.partialTick;
            this.x = class_3532.method_16436(var7, var1.player.field_6038, var1.player.method_23317());
            this.z = class_3532.method_16436(var7, var1.player.field_5989, var1.player.method_23321());
            this.yaw = var1.player.method_5705(var7);
            var6 = var1.level.method_27983();
            if (!Double.isNaN(devX)) {
               this.x = devX;
               this.z = devZ;
            }

            if (devDimension != null) {
               var6 = devDimension;
            }
         } else if (var4) {
            this.x = SAMPLE.centerX() + 900.0 * Math.sin(var1.time * 0.13);
            this.z = SAMPLE.centerZ() + 2400;
            this.yaw = 215.0F + 20.0F * (float)Math.sin(var1.time * 0.4F);
         } else {
            this.x = 96400.0 + 900.0 * Math.sin(var1.time * 0.13);
            this.z = 41800.0;
            this.yaw = 215.0F + 20.0F * (float)Math.sin(var1.time * 0.4F);
         }

         if (var4) {
            this.stepGoliaths(var6, var5);
         } else {
            this.overworld = var6 == class_1937.field_25179;
            int var17 = j.cell(this.x);
            int var8 = j.cell(this.z);
            int var9 = j.id(var17, var8);
            boolean var10 = this.overworld && var9 >= 0;
            this.rollTo(this.headerFor(var6, var17, var8, var9), var5);
            float var11 = (float)class_3532.method_15350(j.grid(this.x), 0.0, 9.0);
            float var12 = (float)class_3532.method_15350(j.grid(this.z), 0.0, 9.0);
            int var13 = class_3532.method_15340(var17, 0, 8);
            int var14 = class_3532.method_15340(var8, 0, 8);
            if (this.placed && this.overworld) {
               this.markX.target(var11).update(var5);
               this.markZ.target(var12).update(var5);
               this.litX.target(var13).update(var5);
               this.litZ.target(var14).update(var5);
            } else {
               this.markX.snap(var11);
               this.markZ.snap(var12);
               this.litX.snap(var13);
               this.litZ.snap(var14);
               this.placed = this.overworld;
            }

            this.onMap.target(var10 ? 1.0F : 0.0F).update(var5);
            this.mapped.target(this.overworld ? 1.0F : 0.0F).update(var5);
            double var15 = Math.toRadians(this.yaw);
            this.ahead = this.overworld ? j.ahead(this.x, this.z, -Math.sin(var15), Math.cos(var15)) : null;
         }
      }
   }

   private void rollTo(k.r var1, float var2) {
      if (!var1.key.equals(this.now.key)) {
         if (this.now.key.isEmpty()) {
            this.now.set(var1);
         } else {
            this.before.set(this.now);
            this.now.set(var1);
            this.roll = 0.0F;
         }
      }

      this.roll = Math.min(1.0F, this.roll + var2 / 0.38F);
   }

   private void stepGoliaths(class_5321<class_1937> var1, float var2) {
      boolean var3 = var1 == class_1937.field_25180;
      this.overworld = var1 == class_1937.field_25179;
      boolean var4 = this.overworld || var3;
      this.scale = var3 ? 8.0 : 1.0;
      double var5 = this.x * this.scale;
      double var7 = this.z * this.scale;
      dev.uwuclient.o4.o.p var9 = var4 ? dev.uwuclient.o4.o.at(var5, var7) : null;
      this.rollTo(this.goliathHeader(var1, var9), var2);
      float var10 = (float)class_3532.method_15350((var5 + 225000.0) / 12500.0, 0.0, 36.0);
      float var11 = (float)class_3532.method_15350((var7 + 225000.0) / 12500.0, 0.0, 36.0);
      float var12 = ACROSS[class_3532.method_15340(this.zoom.index(), 0, ACROSS.length - 1)];
      float var13 = var12 / 2.0F;
      float var14 = class_3532.method_15363(var10, var13, 36.0F - var13);
      float var15 = class_3532.method_15363(var11, var13, 36.0F - var13);
      if (this.placed && var4) {
         this.markX.target(var10).update(var2);
         this.markZ.target(var11).update(var2);
         this.viewU.target(var14).update(var2);
         this.viewV.target(var15).update(var2);
         this.across.target(var12).update(var2);
      } else {
         this.markX.snap(var10);
         this.markZ.snap(var11);
         this.viewU.snap(var14);
         this.viewV.snap(var15);
         this.across.snap(var12);
         this.litNow = var9;
         this.litBefore = null;
         this.litK = 1.0F;
         this.placed = var4;
      }

      if (!Objects.equals(var9, this.litNow)) {
         this.litBefore = this.litNow;
         this.litNow = var9;
         this.litK = 0.0F;
      }

      this.litK = Math.min(1.0F, this.litK + var2 / 0.45F);
      this.onMap.target(var9 != null ? 1.0F : 0.0F).update(var2);
      this.mapped.target(var4 ? 1.0F : 0.0F).update(var2);
      double var16 = Math.toRadians(this.yaw);
      this.goliathAhead = var9 != null ? dev.uwuclient.o4.o.ahead(var5, var7, -Math.sin(var16), Math.cos(var16)) : null;
   }

   private k.r headerFor(class_5321<class_1937> var1, int var2, int var3, int var4) {
      k.r var5 = this.scratch;
      var5.titleLiteral = false;
      if (var1 != class_1937.field_25179) {
         var5.key = "dim:" + var1.method_29177();
         var5.title = var1 == class_1937.field_25180 ? "Nether" : (var1 == class_1937.field_25181 ? "The End" : "Not mapped");
         var5.detail = "Regions are in the overworld";
         var5.literal = false;
         var5.icon = "map-pin-off";
         var5.color = B0.m32(-11910301);
      } else if (var4 < 0) {
         var5.key = "off";
         var5.title = "Off the map";
         var5.detail = "No region out here";
         var5.literal = false;
         var5.icon = "compass";
         var5.color = B0.m32(-11910301);
      } else {
         j.g var6 = j.host(var2, var3);
         var5.key = "region:" + var4;
         var5.title = "Region " + var4;
         var5.detail = var6.title;
         var5.literal = true;
         var5.icon = "map-pin";
         var5.color = var6.color;
      }

      return var5;
   }

   private k.r goliathHeader(class_5321<class_1937> var1, dev.uwuclient.o4.o.p var2) {
      k.r var3 = this.scratch;
      boolean var4 = var1 == class_1937.field_25180;
      var3.titleLiteral = false;
      var3.literal = false;
      if (var1 != class_1937.field_25179 && !var4) {
         var3.key = "dim:" + var1.method_29177();
         var3.title = var1 == class_1937.field_25181 ? "The End" : "Not mapped";
         var3.detail = "Goliaths are in the overworld";
         var3.icon = "map-pin-off";
         var3.color = B0.m32(-11910301);
      } else if (var2 == null) {
         var3.key = "off";
         var3.title = "Off the map";
         var3.detail = "No goliath out here";
         var3.icon = "compass";
         var3.color = B0.m32(-11910301);
      } else {
         var3.key = "goliath:" + var2.label() + (var4 ? ":nether" : "");
         var3.title = var2.label();
         var3.titleLiteral = true;
         var3.detail = var4 ? "Under it, in the Nether" : size(var2);
         var3.icon = "castle";
         var3.color = var2.region().color;
      }

      return var3;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.step(var2);
      float var3 = this.contentWidth();
      float var4 = this.contentHeight();
      this.panel(var1, 0.0F, 0.0F, var3, var4, this.cornerRadius());
      this.header(var1);
      if (this.goliathMode) {
         this.goliathMap(var1);
         if (this.legend.enabled()) {
            this.goliathLegend(var1);
         }
      } else {
         this.map(var1);
         if (this.legend.enabled()) {
            this.legend(var1);
         }
      }
   }

   private void header(dev.uwuclient.er.w var1) {
      float var2 = 19.0F;
      float var3 = 8.0F;
      float var4 = var2 - 9.0F;
      float var5 = dev.uwuclient.ex.s.STANDARD.apply(this.roll);
      int var6 = dev.uwuclient.er.v.lerp(this.before.color, this.now.color, var5);
      int var7 = dev.uwuclient.er.v.lerp(var6, dev.uwuclient.e7.w.INDIGO, 0.45F);
      var1.glow(var3, var4, 18.0F, 18.0F, 5.5F, 8.0F, dev.uwuclient.er.v.withAlpha(var6, 0.3F));
      var1.roundRectGradient(var3, var4, 18.0F, 18.0F, 5.5F, 135.0F, var6, var7);
      var1.roundRectOutline(var3, var4, 18.0F, 18.0F, 5.5F, 1.0F, 822083583);
      float var8 = var3 + 18.0F + 7.0F;
      if (var5 < 1.0F) {
         var1.pushAlpha(1.0F - var5);
         this.headerText(var1, this.before, var3, var2, var8, -5.0F * var5);
         var1.popAlpha();
      }

      var1.pushAlpha(var5);
      this.headerText(var1, this.now, var3, var2, var8, 5.0F * (1.0F - var5));
      var1.popAlpha();
      if (this.next.enabled()) {
         if (this.goliathMode) {
            this.goliathNext(var1, var2);
         } else {
            j.c var9 = this.ahead;
            if (var9 != null) {
               float var10 = 157.6F;
               String var11 = var9.id() >= 0 ? Integer.toString(var9.id()) : "Map edge";
               float var12 = this.text(
                  var1,
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var11,
                  var10,
                  var2 - 4.4F,
                  8.4F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.RIGHT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               g.arrow(var1, var10 - var12 - 5.5F, var2 - 4.4F, g.facing(this.yaw, true), 0.62F, dev.uwuclient.e7.w.TEXT_2);
               this.text(
                  var1,
                  dev.uwuclient.er.o.y.MEDIUM,
                  "in " + distance(var9.distance()),
                  var10,
                  var2 + 5.4F,
                  6.4F,
                  dev.uwuclient.e7.w.TEXT_2,
                  dev.uwuclient.er.o.b.RIGHT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }
         }
      }
   }

   private void headerText(dev.uwuclient.er.w var1, k.r var2, float var3, float var4, float var5, float var6) {
      this.icon(var1, var2.icon, var3 + 9.0F, var4 + var6 * 0.6F, 9.5F, -218103809);
      if (var2.titleLiteral) {
         B0.m35();
      }

      this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         var2.title,
         var5,
         var4 - 4.4F + var6,
         8.6F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var2.titleLiteral) {
         B0.m36();
      }

      if (var2.literal) {
         B0.m35();
      }

      this.text(
         var1,
         dev.uwuclient.er.o.y.MEDIUM,
         var2.detail,
         var5,
         var4 + 5.4F + var6,
         6.6F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var2.literal) {
         B0.m36();
      }
   }

   private void map(dev.uwuclient.er.w var1) {
      float var2 = this.mapTop();
      var1.roundRect(8.0F, var2, 149.6F, 149.6F, 7.0F, 855638016);
      var1.roundRectOutline(8.0F, var2, 149.6F, 149.6F, 7.0F, 1.0F, 234881023);
      float var3 = 11.0F;
      float var4 = var2 + 3.0F;
      float var5 = this.onMap.value();
      float var6 = this.mapped.value();
      float var7 = this.litX.value();
      float var8 = this.litZ.value();
      float var9 = var3 + this.markX.value() * 16.2F - 1.1F;
      float var10 = var4 + this.markZ.value() * 16.2F - 1.1F;
      this.markPx = var9;
      this.markPy = var10;
      var1.pushAlpha(0.45F + 0.55F * var6);

      for (int var11 = 0; var11 < 9; var11++) {
         for (int var12 = 0; var12 < 9; var12++) {
            float var13 = var5 * Math.max(0.0F, 1.0F - Math.abs(var12 - var7)) * Math.max(0.0F, 1.0F - Math.abs(var11 - var8));
            this.region(var1, var3, var4, var12, var11, var13);
         }
      }

      if (var5 > 0.01F) {
         float var16 = var3 + var7 * 16.2F;
         float var17 = var4 + var8 * 16.2F;
         j.g var18 = j.host(Math.round(var7), Math.round(var8));
         int var14 = var18 != null ? var18.color : B0.m32(-11910301);
         var1.glow(var16, var17, 14.0F, 14.0F, 4.0F, 9.0F, dev.uwuclient.er.v.withAlpha(var14, 0.45F * var5));
         var1.roundRectOutline(var16 - 1.2F, var17 - 1.2F, 16.4F, 16.4F, 4.6F, 1.2F, dev.uwuclient.er.v.withAlpha(-1, 0.92F * var5));
         float var15 = g.facing(this.yaw, true);
         var1.pushAlpha(var5);
         var1.softCircle(var9, var10 + 0.4F, 4.2F, 5.0F, -1728053248);
         g.arrow(var1, var9, var10, var15, 1.0F, B0.m32(-15593954));
         g.arrow(var1, var9, var10, var15, 0.72F, dev.uwuclient.e7.w.TEXT);
         var1.popAlpha();
      }

      var1.popAlpha();
   }

   private void region(dev.uwuclient.er.w var1, float var2, float var3, int var4, int var5, float var6) {
      j.g var7 = j.host(var4, var5);
      if (var7 != null) {
         boolean var8 = j.host(var4 - 1, var5) == var7;
         boolean var9 = j.host(var4 + 1, var5) == var7;
         boolean var10 = j.host(var4, var5 - 1) == var7;
         boolean var11 = j.host(var4, var5 + 1) == var7;
         float var12 = 0.75F;
         float var13 = var2 + var4 * 16.2F - (var8 ? var12 : 0.0F);
         float var14 = var3 + var5 * 16.2F - (var10 ? var12 : 0.0F);
         float var15 = var2 + var4 * 16.2F + 14.0F + (var9 ? var12 : 0.0F);
         float var16 = var3 + var5 * 16.2F + 14.0F + (var11 ? var12 : 0.0F);
         float var17 = 4.0F;
         float var18 = 1.2F;
         float var19 = !var8 && !var10 ? var17 : var18;
         float var20 = !var9 && !var10 ? var17 : var18;
         float var21 = !var9 && !var11 ? var17 : var18;
         float var22 = !var8 && !var11 ? var17 : var18;
         int var23 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(B0.m32(-14936271), var7.color, 0.55F), var7.color, var6);
         var1.roundRect(var13, var14, var15 - var13, var16 - var14, var19, var20, var21, var22, var23);
         if (var6 > 0.01F) {
            var1.roundRectGradient(
               var13, var14, var15 - var13, var16 - var14, Math.min(var19, var20), 90.0F, dev.uwuclient.er.v.withAlpha(-1, 0.22F * var6), 16777215
            );
         }

         if (this.numbers.enabled()) {
            String var24 = j.number(var4, var5);
            float var25 = var24.length() >= 3 ? 5.0F : 5.8F;
            float var26 = var2 + var4 * 16.2F + 7.0F;
            float var27 = var3 + var5 * 16.2F + 7.0F;
            float var28 = (float)Math.hypot(var26 - this.markPx, var27 - this.markPy);
            float var29 = 1.0F - this.onMap.value() * (1.0F - class_3532.method_15363((var28 - 3.5F) / 4.5F, 0.0F, 1.0F));
            int var30 = dev.uwuclient.er.v.fade(dev.uwuclient.er.v.lerp(-1275068417, B0.m32(-267186654), var6), var29);
            var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var24, var26, var27 + 0.2F, var25, var30, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
         }
      }
   }

   private void legend(dev.uwuclient.er.w var1) {
      j.g[] var2 = (j.g[])((j.g[])EnumValues.values(j.g.class));
      float var3 = this.legendTop();
      float var4 = 49.86667F;
      j.g var5 = this.onMap.target() > 0.5F ? j.host(j.cell(this.x), j.cell(this.z)) : null;

      for (int var6 = 0; var6 < var2.length; var6++) {
         j.g var7 = var2[var6];
         float var8 = 11.0F + var6 / 2 * var4;
         float var9 = var3 + var6 % 2 * 10.5F + 5.25F;
         boolean var10 = var7 == var5;
         if (var10) {
            var1.ring(var8 + 2.6F, var9, 4.1F, 1.0F, dev.uwuclient.er.v.withAlpha(var7.color, 0.75F));
         }

         var1.circle(var8 + 2.6F, var9, 2.6F, var7.color);
         B0.m35();
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            var7.title,
            var8 + 9.0F,
            var9 + 0.2F,
            6.4F,
            var10 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      }
   }

   private void goliathNext(dev.uwuclient.er.w var1, float var2) {
      dev.uwuclient.o4.o.n var3 = this.goliathAhead;
      if (var3 != null) {
         float var4 = 157.6F;
         dev.uwuclient.o4.o.p var5 = var3.goliath();
         float var6;
         if (var5 != null) {
            B0.m35();
            var6 = this.text(
               var1,
               dev.uwuclient.er.o.y.SEMIBOLD,
               var5.shortLabel(),
               var4,
               var2 - 4.4F,
               8.4F,
               dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT, var5.region().color, 0.35F),
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
         } else {
            var6 = this.text(
               var1,
               dev.uwuclient.er.o.y.SEMIBOLD,
               "Map edge",
               var4,
               var2 - 4.4F,
               8.4F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         g.arrow(var1, var4 - var6 - 5.5F, var2 - 4.4F, g.facing(this.yaw, true), 0.62F, dev.uwuclient.e7.w.TEXT_2);
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            "in " + distance(var3.distance() / this.scale),
            var4,
            var2 + 5.4F,
            6.4F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void goliathMap(dev.uwuclient.er.w var1) {
      float var2 = this.mapTop();
      var1.roundRect(8.0F, var2, 149.6F, 149.6F, 7.0F, 855638016);
      var1.roundRectOutline(8.0F, var2, 149.6F, 149.6F, 7.0F, 1.0F, 234881023);
      this.winX0 = 9.0F;
      this.winY0 = var2 + 1.0F;
      this.winX1 = 156.6F;
      this.winY1 = var2 + 149.6F - 1.0F;
      float var3 = 11.0F;
      float var4 = var2 + 3.0F;
      float var5 = Math.max(1.0F, this.across.value());
      float var6 = var5 / 2.0F;
      this.sq = 143.6F / var5;
      float var7 = class_3532.method_15363(this.viewU.value(), var6, 36.0F - var6);
      float var8 = class_3532.method_15363(this.viewV.value(), var6, 36.0F - var6);
      this.ox = var3 + 71.8F - var7 * this.sq;
      this.oy = var4 + 71.8F - var8 * this.sq;
      this.outerGap = class_3532.method_15363(this.sq * 0.14F, 0.9F, 2.4F);
      this.innerGap = class_3532.method_15363(this.sq * 0.05F, 0.35F, 0.8F);
      this.roundCorner = class_3532.method_15363(this.sq * 0.28F, 1.4F, 4.5F);
      this.flatCorner = Math.min(1.1F, this.roundCorner);
      float var9 = this.onMap.value();
      float var10 = this.mapped.value();
      float var11 = class_3532.method_15363(this.ox + this.markX.value() * this.sq, var3 + 5.0F, var3 + 143.6F - 5.0F);
      float var12 = class_3532.method_15363(this.oy + this.markZ.value() * this.sq, var4 + 5.0F, var4 + 143.6F - 5.0F);
      this.markPx = var11;
      this.markPy = var12;
      dev.uwuclient.o4.o.l var13 = this.litNow != null && var9 > 0.5F ? this.litNow.region() : null;
      dev.uwuclient.o4.k.e var14 = this.staff.enabled() && qf.allows("goliath_atlas") ? dev.uwuclient.o4.k.snapshot() : null;
      this.checkerHere();
      Set var15 = dev.uwuclient.eb.y.GOLIATH_RTP.travelling() ? dev.uwuclient.eb.y.GOLIATH_RTP.targets() : Set.of();
      dev.uwuclient.o4.p var16 = dev.uwuclient.eb.y.GOLIATH_RTP.seek();
      long var17 = System.currentTimeMillis();
      float var19 = dev.uwuclient.ex.s.STANDARD.apply(this.litK);
      float var20 = 0.5F + 0.5F * (float)Math.sin(this.clock * 3.2F);
      var1.pushClip(8.5F, var2 + 0.5F, 148.6F, 148.6F, 6.5F);
      var1.pushAlpha(0.45F + 0.55F * var10);

      for (int var21 = 0; var21 < GOLIATHS.size(); var21++) {
         float[] var22 = this.tileRect(var21, this.rect);
         if (!(var22[0] + var22[2] < var3 - 2.0F)
            && !(var22[1] + var22[3] < var4 - 2.0F)
            && !(var22[0] > var3 + 143.6F + 2.0F)
            && !(var22[1] > var4 + 143.6F + 2.0F)) {
            dev.uwuclient.o4.o.p var23 = GOLIATHS.get(var21);
            float var24 = var9 * (var23.equals(this.litNow) ? var19 : (var23.equals(this.litBefore) ? 1.0F - var19 : 0.0F));
            this.goliathTile(var1, var21, var23, var22, var24, var13, var14, var15.contains(var23), var20, var16 != null ? var16.struck(var23, var17) : 0.0F);
         }
      }

      if (var9 > 0.01F && this.litNow != null) {
         float[] var29 = this.tileRect(GOLIATHS.indexOf(this.litNow), new float[4]);
         float[] var31 = this.litBefore != null && var19 < 1.0F ? this.tileRect(GOLIATHS.indexOf(this.litBefore), new float[4]) : var29;
         float var33 = class_3532.method_16439(var19, var31[0], var29[0]);
         float var34 = class_3532.method_16439(var19, var31[1], var29[1]);
         float var25 = class_3532.method_16439(var19, var31[2], var29[2]);
         float var26 = class_3532.method_16439(var19, var31[3], var29[3]);
         float var27 = Math.min(this.roundCorner, Math.min(var25, var26) / 2.0F);
         int var28 = this.litBefore != null
            ? dev.uwuclient.er.v.lerp(this.litBefore.region().color, this.litNow.region().color, var19)
            : this.litNow.region().color;
         var1.glow(var33, var34, var25, var26, var27, 9.0F, dev.uwuclient.er.v.withAlpha(var28, 0.45F * var9));
         var1.roundRectOutline(var33 - 1.2F, var34 - 1.2F, var25 + 2.4F, var26 + 2.4F, var27 + 1.1F, 1.2F, dev.uwuclient.er.v.withAlpha(-1, 0.92F * var9));
      }

      float var30 = var10 * (0.5F + 0.5F * var9);
      if (var30 > 0.01F) {
         float var32 = g.facing(this.yaw, true);
         var1.pushAlpha(var30);
         var1.softCircle(var11, var12 + 0.4F, 4.2F, 5.0F, -1728053248);
         g.arrow(var1, var11, var12, var32, 1.0F, B0.m32(-15593954));
         g.arrow(var1, var11, var12, var32, 0.72F, dev.uwuclient.e7.w.TEXT);
         var1.popAlpha();
      }

      var1.popAlpha();
      var1.popClip();
   }

   private float[] tileRect(int var1, float[] var2) {
      int[] var3 = SQUARES[var1];
      int var4 = JOINS[var1];
      float var5 = ((var4 & 1) != 0 ? this.innerGap : this.outerGap) / 2.0F;
      float var6 = ((var4 & 2) != 0 ? this.innerGap : this.outerGap) / 2.0F;
      float var7 = ((var4 & 4) != 0 ? this.innerGap : this.outerGap) / 2.0F;
      float var8 = ((var4 & 8) != 0 ? this.innerGap : this.outerGap) / 2.0F;
      float var9 = this.ox + var3[0] * this.sq + var5;
      float var10 = this.oy + var3[1] * this.sq + var6;
      var2[0] = var9;
      var2[1] = var10;
      var2[2] = this.ox + var3[2] * this.sq - var7 - var9;
      var2[3] = this.oy + var3[3] * this.sq - var8 - var10;
      return var2;
   }

   private void goliathTile(
      dev.uwuclient.er.w var1,
      int var2,
      dev.uwuclient.o4.o.p var3,
      float[] var4,
      float var5,
      dev.uwuclient.o4.o.l var6,
      dev.uwuclient.o4.k.e var7,
      boolean var8,
      float var9,
      float var10
   ) {
      int var11 = JOINS[var2];
      boolean var12 = (var11 & 1) != 0;
      boolean var13 = (var11 & 2) != 0;
      boolean var14 = (var11 & 4) != 0;
      boolean var15 = (var11 & 8) != 0;
      float var16 = this.roundCorner;
      float var17 = this.flatCorner;
      float var18 = !var12 && !var13 ? var16 : var17;
      float var19 = !var14 && !var13 ? var16 : var17;
      float var20 = !var14 && !var15 ? var16 : var17;
      float var21 = !var12 && !var15 ? var16 : var17;
      float var22 = var4[0];
      float var23 = var4[1];
      float var24 = var4[2];
      float var25 = var4[3];
      if (!(var24 <= 0.5F) && !(var25 <= 0.5F)) {
         dev.uwuclient.o4.o.l var26 = var3.region();
         int var27 = dev.uwuclient.er.v.lerp(
            dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(B0.m32(-14936271), var26.color, 0.66F), B0.m32(-1120513), 0.12F), var26.color, var5
         );
         float var28 = var10 * (1.0F - var5);
         if (var28 > 0.005F) {
            var27 = dev.uwuclient.er.v.lerp(var27, B0.m32(-14936271), 0.5F * var28);
         }

         var1.roundRect(var22, var23, var24, var25, var18, var19, var20, var21, var27);
         var1.roundRectGradient(var22, var23, var24, var25, Math.min(var18, var19), 90.0F, dev.uwuclient.er.v.withAlpha(-1, 0.05F + 0.17F * var5), 16777215);
         if (var8) {
            float var29 = Math.min(1.4F, Math.min(var24, var25) * 0.12F);
            var1.roundRectOutline(
               var22 + var29,
               var23 + var29,
               var24 - 2.0F * var29,
               var25 - 2.0F * var29,
               Math.max(0.8F, Math.min(var18, var19) - var29),
               1.0F,
               dev.uwuclient.er.v.withAlpha(-1, 0.3F + 0.35F * var9)
            );
         }

         if (this.numbers.enabled()) {
            this.tileNumber(var1, var2, var3, var22, var23, var24, var25, var5, var26 != var6 && Math.min(var24, var25) >= 22.0F);
         }

         float var38 = Math.max(var22, this.winX0);
         float var30 = Math.min(var23 + var25, this.winY1);
         float var31 = Math.min(var22 + var24, this.winX1) - var38;
         float var32 = var30 - Math.max(var23, this.winY0);
         if (var28 > 0.01F && Math.min(var31, var32) >= 9.0F) {
            float var33 = class_3532.method_15363(Math.min(var24, var25) * 0.12F, 1.25F, 2.0F);
            float var34 = var38 + var33 + Math.min(2.4F, var31 * 0.15F);
            float var35 = var30 - var33 - Math.min(2.4F, var32 * 0.15F);
            int var36 = dev.uwuclient.er.v.withAlpha(-16777216, 0.35F * var28);
            int var37 = dev.uwuclient.er.v.withAlpha(-15651, (0.4F + 0.55F * var10) * (1.0F - var5));
            var1.line(var34 - var33, var35 - var33, var34 + var33, var35 + var33, 2.1F, var36);
            var1.line(var34 - var33, var35 + var33, var34 + var33, var35 - var33, 2.1F, var36);
            var1.line(var34 - var33, var35 - var33, var34 + var33, var35 + var33, 0.95F, var37);
            var1.line(var34 - var33, var35 + var33, var34 + var33, var35 - var33, 0.95F, var37);
         }

         boolean var39 = false;
         boolean var40 = false;
         if (!this.live) {
            if (this.staff.enabled() && knowsStaff()) {
               var39 = var3.equals(SAMPLE_STAFF);
               var40 = var3.equals(SAMPLE_MEDIA);
            }
         } else {
            if (var7 != null) {
               for (dev.uwuclient.o4.k.t var43 : var7.on(var3)) {
                  var39 |= var43.role() == dev.uwuclient.o4.l.r.STAFF;
                  var40 |= var43.role() == dev.uwuclient.o4.l.r.MEDIA;
               }
            }

            if (var3.equals(this.checked)) {
               var39 |= this.checkedStaff;
               var40 |= this.checkedMedia;
            }
         }

         if (var39 || var40) {
            float var42 = class_3532.method_15363(this.sq * 0.11F, 1.3F, 2.1F);
            float var44 = var22 + var24 - var42 - Math.min(2.2F, var24 * 0.14F);
            float var45 = var23 + var42 + Math.min(2.2F, var25 * 0.14F);
            if (var39) {
               dot(var1, var44, var45, var42, -16712568);
               var44 -= 2.0F * var42 + 1.3F;
            }

            if (var40) {
               dot(var1, var44, var45, var42, -62556);
            }
         }
      }
   }

   private void tileNumber(
      dev.uwuclient.er.w var1, int var2, dev.uwuclient.o4.o.p var3, float var4, float var5, float var6, float var7, float var8, boolean var9
   ) {
      long var10 = this.stepped;
      boolean var12 = this.numberFrame[var2] != var10;
      boolean var13 = this.numberFrame[var2] >= var10 - 1L;
      float var14 = Math.max(var4, this.winX0);
      float var15 = Math.max(var5, this.winY0);
      float var16 = Math.min(var4 + var6, this.winX1) - var14;
      float var17 = Math.min(var5 + var7, this.winY1) - var15;
      if (!(var16 <= 1.0F) && !(var17 <= 1.0F)) {
         boolean var18 = var16 < var6 - 0.01F || var17 < var7 - 0.01F;
         String var19 = Integer.toString(var3.number());
         dev.uwuclient.er.o.q var20 = dev.uwuclient.er.o.y.SEMIBOLD;
         float var21 = var20.capHeight;
         float var22 = var1.textWidth(var20, var19, 1.0F);
         float var23 = class_3532.method_15363(this.sq * 0.38F, 4.6F, 7.2F);
         float var24 = class_3532.method_15363(Math.min(var6, var7) * 0.1F, 0.4F, 1.6F);
         float var25 = Math.min(var23, Math.min((var6 - 2.0F * var24) / var22, (var7 - 2.0F * var24) / var21));
         float var26 = Math.min(var23, Math.min((var7 - 2.0F * var24) / var22, (var6 - 2.0F * var24) / var21));
         boolean var27 = !var9 && var26 > var25 + 0.4F;
         float var28 = var27
            ? Math.min((var17 - 2.0F * var24) / var22, (var16 - 2.0F * var24) / var21)
            : Math.min((var16 - 2.0F * var24) / var22, (var17 - 2.0F * var24) / var21);
         boolean var29 = var28 >= 2.8F && (!var18 || var28 >= 0.8F * var23);
         if (var29 || var13 && !(this.numberShow[var2] <= 0.002F)) {
            float var30 = class_3532.method_15363(var28, 2.8F, var23);
            String var31 = var3.region().tag.toUpperCase(Locale.ROOT);
            float var32 = var30 * 0.56F;
            float var33 = var9 ? var1.textWidth(dev.uwuclient.er.o.y.BOLD, var31, var32, 0.06F) : 0.0F;
            var9 &= var17 - 2.0F * var24 >= var30 * 1.46F && var16 - 2.0F * var24 >= var33;
            float var34 = (var27 ? var21 : var22) * var30 / 2.0F;
            float var35 = (var27 ? var22 : var21) * var30 / 2.0F;
            if (var9) {
               var34 = Math.max(var34, var33 / 2.0F);
               var35 = var30 * 0.73F;
            }

            float var36 = var14 + var16 / 2.0F;
            float var37 = var15 + var17 / 2.0F + 0.2F;
            float var38 = this.markPx;
            float var39 = this.markPy;
            float var40 = this.onMap.value();
            float var41 = 0.0F;
            float var42 = 0.0F;
            if (var29 && var40 > 0.01F && clearance(var36, var37, var34, var35, var38, var39) < 6.6F) {
               float var43 = var14 + var24 + var34 - var36;
               float var44 = var14 + var16 - var24 - var34 - var36;
               float var45 = var15 + var24 + var35 - var37;
               float var46 = var15 + var17 - var24 - var35 - var37;
               if (var43 <= var44 && var45 <= var46) {
                  boolean var47 = false;
                  float var48 = Float.MAX_VALUE;
                  float var49 = -1.0F;

                  for (int var50 = 0; var50 < 4; var50++) {
                     float var51 = var50 < 2 ? 0.0F : var38 - var36 + (var50 == 2 ? 1 : -1) * (6.6F + var34);
                     float var52 = var50 >= 2 ? 0.0F : var39 - var37 + (var50 == 0 ? 1 : -1) * (6.6F + var35);
                     var51 = class_3532.method_15363(var51, var43, var44);
                     var52 = class_3532.method_15363(var52, var45, var46);
                     float var53 = clearance(var36 + var51, var37 + var52, var34, var35, var38, var39);
                     float var54 = var51 * var51 + var52 * var52;
                     boolean var55 = var53 >= 6.5899997F;
                     if (var55 ? !var47 || var54 < var48 : !var47 && var53 > var49) {
                        var47 |= var55;
                        var48 = var54;
                        var49 = var53;
                        var41 = var51;
                        var42 = var52;
                     }
                  }
               }
            }

            if (var12) {
               this.numberFrame[var2] = var10;
               this.numberShow[var2] = this.numberShow[var2]
                  + ((var29 ? 1 : 0) - this.numberShow[var2]) * (var13 ? 1.0F - (float)Math.exp(-this.stepDt * 12.0F) : 1.0F);
               if (var29) {
                  float var57 = var13 ? 1.0F - (float)Math.exp(-this.stepDt * 14.0F) : 1.0F;
                  this.numberDx[var2] = this.numberDx[var2] + (var41 - this.numberDx[var2]) * var57;
                  this.numberDy[var2] = this.numberDy[var2] + (var42 - this.numberDy[var2]) * var57;
               }
            }

            float var58 = var36 + this.numberDx[var2];
            float var59 = var37 + this.numberDy[var2];
            float var60 = clearance(var58, var59, var34, var35, var38, var39);
            float var61 = 1.0F - var40 * (1.0F - class_3532.method_15363((var60 - 3.3999999F) / 3.2F, 0.0F, 1.0F));
            int var62 = dev.uwuclient.er.v.fade(dev.uwuclient.er.v.lerp(-637534209, B0.m32(-267186654), var8), var61 * this.numberShow[var2]);
            if (var62 >>> 24 != 0) {
               B0.m35();
               if (var9) {
                  var1.text(
                     dev.uwuclient.er.o.y.BOLD,
                     var31,
                     var58,
                     var59 - var30 * 0.5F,
                     var32,
                     dev.uwuclient.er.v.fade(var62, 0.62F),
                     dev.uwuclient.er.o.b.CENTER,
                     dev.uwuclient.er.o.z.MIDDLE,
                     0.06F
                  );
                  var59 += var30 * 0.38F;
               }

               if (var27) {
                  var1.push();
                  var1.rotateAround((float) (-Math.PI / 2), var58, var59);
                  var1.text(var20, var19, var58, var59, var30, var62, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
                  var1.pop();
               } else {
                  var1.text(var20, var19, var58, var59, var30, var62, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
               }

               B0.m36();
            }
         } else {
            this.numberFrame[var2] = var10;
            this.numberShow[var2] = 0.0F;
         }
      } else {
         this.numberFrame[var2] = var10;
         this.numberShow[var2] = 0.0F;
      }
   }

   private static float clearance(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = Math.max(Math.abs(var4 - var0) - var2, 0.0F);
      float var7 = Math.max(Math.abs(var5 - var1) - var3, 0.0F);
      return (float)Math.sqrt(var6 * var6 + var7 * var7);
   }

   private static boolean knowsStaff() {
      return qf.allows("goliath_checker") || qf.allows("goliath_atlas");
   }

   private void checkerHere() {
      this.checked = null;
      this.checkedStaff = false;
      this.checkedMedia = false;
      if (this.live && this.staff.enabled() && dev.uwuclient.eb.y.byId("goliath_checker") instanceof z var1 && var1.enabled()) {
         dev.uwuclient.o4.f var5 = var1.watch();
         this.checked = var5.goliath();
         this.checkedMedia = var5.unnamed() > 0;

         for (dev.uwuclient.o4.f.d var4 : var5.members()) {
            if (var4.role() == dev.uwuclient.o4.l.r.STAFF) {
               this.checkedStaff = true;
            } else if (var4.role() == dev.uwuclient.o4.l.r.MEDIA) {
               this.checkedMedia = true;
            }
         }
      }
   }

   private static void dot(dev.uwuclient.er.w var0, float var1, float var2, float var3, int var4) {
      var0.circle(var1, var2, var3 + 0.75F, B0.m32(-535687650));
      var0.circle(var1, var2, var3, dev.uwuclient.er.v.lerp(var4 | 0xFF000000, -1, 0.2F));
   }

   private void goliathLegend(dev.uwuclient.er.w var1) {
      float var2 = this.legendTop();
      float var3 = 49.86667F;
      dev.uwuclient.o4.o.l var4 = this.onMap.target() > 0.5F && this.litNow != null ? this.litNow.region() : null;

      for (dev.uwuclient.o4.o.l var8 : (dev.uwuclient.o4.o.l[])((dev.uwuclient.o4.o.l[])EnumValues.values(dev.uwuclient.o4.o.l.class))) {
         int var9 = var8.ordinal();
         int var10 = var9 < 3 ? 0 : (var9 < 5 ? 1 : 2);
         int var11 = var9 - (var10 == 0 ? 0 : (var10 == 1 ? 3 : 5));
         float var12 = 11.0F + var10 * var3;
         float var13 = var2 + var11 * 10.5F + 5.25F;
         boolean var14 = var8 == var4;
         if (var14) {
            var1.ring(var12 + 2.6F, var13, 4.1F, 1.0F, dev.uwuclient.er.v.withAlpha(var8.color, 0.75F));
         }

         var1.circle(var12 + 2.6F, var13, 2.6F, var8.color);
         B0.m35();
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            var8.title,
            var12 + 9.0F,
            var13 + 0.2F,
            6.4F,
            var14 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      }
   }

   static String size(dev.uwuclient.o4.o.p var0) {
      int[] var1 = var0.blocks();
      return km(var1[0]) + " × " + km(var1[1]) + " km";
   }

   private static String km(int var0) {
      return var0 % 1000 == 0 ? Integer.toString(var0 / 1000) : String.format(Locale.ROOT, "%.1f", var0 / 1000.0);
   }

   public static void dev(String var0) {
      if (dev.uwuclient.eb.y.byId("region_map") instanceof k var1) {
         String[] var8 = var0.split(";");
         String var3 = var8[0];
         switch (var3) {
            case "log":
               if (var1.goliathMode) {
                  dev.uwuclient.o4.o.n var10 = var1.goliathAhead;
                  qo.LOGGER
                     .info(
                        "Region map (goliaths, zoom {}): at {} {} x{} on {} overworld {}; header '{}' / '{}'; ahead {}; view {} {} across {} (square {}); mark {} {}; lit {} {} before {}",
                        new Object[]{
                           var1.zoom.get(),
                           Math.round(var1.x),
                           Math.round(var1.z),
                           (int)var1.scale,
                           var1.litNow != null ? var1.litNow.label() : "none",
                           var1.overworld,
                           var1.now.title,
                           var1.now.detail,
                           var10 == null
                              ? "none"
                              : (var10.goliath() != null ? var10.goliath().label() : "map edge") + " in " + distance(var10.distance() / var1.scale),
                           String.format(Locale.ROOT, "%.2f", var1.viewU.value()),
                           String.format(Locale.ROOT, "%.2f", var1.viewV.value()),
                           String.format(Locale.ROOT, "%.2f", var1.across.value()),
                           String.format(Locale.ROOT, "%.2f", var1.sq),
                           String.format(Locale.ROOT, "%.3f", var1.markX.value()),
                           String.format(Locale.ROOT, "%.3f", var1.markZ.value()),
                           var1.litNow != null ? var1.litNow.label() : "none",
                           String.format(Locale.ROOT, "%.2f", var1.litK),
                           var1.litBefore != null ? var1.litBefore.label() : "none"
                        }
                     );
                  return;
               }

               int var9 = j.cell(var1.x);
               int var11 = j.cell(var1.z);
               j.c var7 = var1.ahead;
               qo.LOGGER
                  .info(
                     "Region map: at {} {} (column {}, row {}) region {} {} overworld {}; header '{}' / '{}'; ahead {}; lit {} {}; mark {} {}",
                     new Object[]{
                        Math.round(var1.x),
                        Math.round(var1.z),
                        var9,
                        var11,
                        j.id(var9, var11),
                        j.host(var9, var11),
                        var1.overworld,
                        var1.now.title,
                        var1.now.detail,
                        var7 == null ? "none" : var7.id() + " in " + distance(var7.distance()),
                        String.format(Locale.ROOT, "%.2f", var1.litX.value()),
                        String.format(Locale.ROOT, "%.2f", var1.litZ.value()),
                        String.format(Locale.ROOT, "%.3f", var1.markX.value()),
                        String.format(Locale.ROOT, "%.3f", var1.markZ.value())
                     }
                  );
               break;
            case "freeze":
               frozen = var8.length < 2 || Boolean.parseBoolean(var8[1]);
               break;
            case "at":
               if (var8.length >= 3) {
                  devX = Double.parseDouble(var8[1]);
                  devZ = Double.parseDouble(var8[2]);
               } else {
                  devX = Double.NaN;
               }
               break;
            case "dim":
               String var5 = var8.length > 1 ? var8[1] : "off";

               devDimension = switch (var5) {
                  case "nether" -> class_1937.field_25180;
                  case "end" -> class_1937.field_25181;
                  default -> null;
               };
               break;
            default:
               qo.LOGGER.warn("Region map dev step: unknown {}", var0);
         }
      }
   }

   static String distance(double var0) {
      long var2 = Math.max(10L, Math.round(var0 / 10.0) * 10L);
      if (var2 < 1000L) {
         return var2 + " m";
      } else {
         double var4 = var0 / 1000.0;
         return var4 < 9.95 ? String.format(Locale.ROOT, "%.1f km", var4) : Math.round(var4) + " km";
      }
   }

   static {
      for (int var0 = 0; var0 < GOLIATHS.size(); var0++) {
         SQUARES[var0] = GOLIATHS.get(var0).cells();
         JOINS[var0] = dev.uwuclient.o4.o.joins(GOLIATHS.get(var0));
      }

      devX = Double.NaN;
   }

   private static final class r {
      String key = "";
      String title = "";
      String detail = "";
      boolean titleLiteral;
      boolean literal;
      String icon = "map-pin";
      int color = B0.m32(-11910301);

      void set(k.r var1) {
         this.key = var1.key;
         this.title = var1.title;
         this.detail = var1.detail;
         this.titleLiteral = var1.titleLiteral;
         this.literal = var1.literal;
         this.icon = var1.icon;
         this.color = var1.color;
      }
   }
}
