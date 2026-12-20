package dev.uwuclient.o.i;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.lwjgl.glfw.GLFW;

public final class m extends dev.uwuclient.o.p {
   public static final String LIST = "List";
   public static final String PILLS = "Pills";
   public static final String KEYCAPS = "Keycaps";
   public static final String MINIMAL = "Minimal";
   public static final List<String> STYLES = List.of("List", "Pills", "Keycaps", "Minimal");
   public static final String ALL = "All keys";
   public static final String ONLY_ON = "Only on";
   private static final float PAD = 6.0F;
   private static final float ROW = 21.0F;
   private static final float ICON = 13.0F;
   private static final float NAME = 9.0F;
   private static final float WHAT = 7.0F;
   private static final float KEY = 8.5F;
   private static final float BAR = 1.5F;
   private static final float NAME_MAX = 110.0F;
   private static final float LIST_MIN = 64.0F;
   private static final float HEAD = 18.0F;
   private static final float CAP_H = 11.5F;
   private static final float CAP_DEPTH = 1.6F;
   private static final float CAP_TEXT = 6.2F;
   private static final float CAP_PAD = 3.6F;
   private static final float PILL_H = 15.0F;
   private static final float PILL_GAP = 2.5F;
   private static final float PILL_IN = 1.75F;
   private static final float PILL_NAME = 8.2F;
   private static final float KEY_H = 30.0F;
   private static final float KEY_MIN = 36.0F;
   private static final float KEY_MAX = 60.0F;
   private static final float KEY_GAP = 4.0F;
   private static final float KEY_DEPTH = 2.4F;
   private static final float KEY_R = 5.5F;
   private static final float KEY_TEXT = 9.5F;
   private static final float KEY_NAME = 5.3F;
   private static final float PLATE = 5.0F;
   private static final int KEY_COLUMNS = 5;
   private static final float LINE = 12.5F;
   private static final float MIN_NAME = 8.0F;
   private static final float MIN_KEY = 7.2F;
   private static final float MIN_BAR = 6.0F;
   private static final float CROSS = 4.4F;
   private static final float CROSS_ROOM = 12.8F;
   private static final float UNDO = 5.0F;
   private static final String UNDO_TEXT = "Undo";
   private static final float ENTER = 0.42F;
   private static final float EXIT = 0.28F;
   private static final float STAGGER = 0.045F;
   private static final float SWEEP = 1.1F;
   private static final float REBUILD = 0.25F;
   private static final dev.uwuclient.ex.s IN = dev.uwuclient.ex.s.EMPHASIZED;
   private static final dev.uwuclient.ex.s OUT = dev.uwuclient.ex.s.ACCELERATE;
   private static final dev.uwuclient.ex.s POP = dev.uwuclient.ex.s.bezier(0.34F, 1.45F, 0.64F, 1.0F);
   public final dev.uwuclient.eb.k.y style = this.mode(
         "style", "Style", "How your keys look on screen", "List", new String[]{"List", "Pills", "Keycaps", "Minimal"}
      )
      .renamed(Map.of("Card", "List"));
   public final dev.uwuclient.eb.k.y show = this.mode(
      "show", "Show", "Every key you gave a module, or only the modules that are on", "All keys", new String[]{"All keys", "Only on"}
   );
   public final dev.uwuclient.eb.k.v actions = this.bool("actions", "Action keys", "Keys a module uses while it is on, like Zoom's key or a bot's strike", true);
   public final dev.uwuclient.eb.k.v title = this.bool("header", "Title", "A title above the list, with how many are on", false);
   public final dev.uwuclient.eb.k.w accent = this.color("accent", "Accent", "The colour of keys that are on", -7860231, false).followsAccent();
   private final boolean sample;
   private final Map<String, m.b> rows = new LinkedHashMap<>();
   private final List<m.b> order = new ArrayList<>();
   private boolean reorder = true;
   private final dev.uwuclient.ex.z width = new dev.uwuclient.ex.z(64.0F, 300.0F, 34.0F);
   private final dev.uwuclient.ex.z height = new dev.uwuclient.ex.z(0.0F, 300.0F, 34.0F);
   private final dev.uwuclient.ex.z keyWidth = new dev.uwuclient.ex.z(36.0F, 300.0F, 34.0F);
   private boolean sized;
   private long stepped = -1L;
   private float clock;
   private float nextBuild;
   private int signature;
   private boolean builtEditing;
   private int revision = Integer.MIN_VALUE;
   private String styled = "";
   private float boxW;
   private float boxH;
   private float listHeight;
   private int columns = 1;
   private int maxColumns = 5;
   private float keyW = 36.0F;
   private int count;
   private boolean showingSamples;
   private int demoStep = -1;
   private static boolean frozen;
   private static float stepBy;
   private static final Map<Integer, Float> DEV_DOWN = new HashMap<>();
   private static final m.x[] SAMPLES = new m.x[]{
      new m.x("freecam", 90, true, false),
      new m.x("zoom", 67, false, false),
      new m.x("freelook", 342, false, false),
      new m.x("name_tags", 78, true, true),
      new m.x("time_changer", 84, true, false)
   };
   private static final int SAMPLE_COUNT = 4;

   public m() {
      this(false);
   }

   private m(boolean var1) {
      super("keybinds_hud", "Keybinds", "Your keys on screen, lit while their module is on", "keyboard", 0.0, 0.38);
      this.sample = var1;
      this.title.visibleWhen(() -> this.style.is("List"));
      this.background.visibleWhen(() -> !this.style.is("Minimal"));
      this.opacity.visibleWhen(() -> this.background.enabled() && !this.style.is("Minimal"));
   }

   public static m sample(String var0) {
      m var1 = new m(true);
      var1.style.set(var0);
      var1.maxColumns = 2;
      return var1;
   }

   @Override
   protected void onDisable() {
      this.rows.clear();
      this.order.clear();
      this.sized = false;
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      this.step(var1);
      return !this.order.isEmpty();
   }

   @Override
   protected boolean mergeable() {
      return this.style.is("List");
   }

   @Override
   protected float cornerRadius() {
      String var1 = this.style.get();

      return switch (var1) {
         case "Pills" -> 7.5F;
         case "Keycaps" -> 10.0F;
         case "Minimal" -> 4.0F;
         default -> 7.0F;
      };
   }

   private static int signature() {
      int var0 = 1;

      for (dev.uwuclient.eb.v var2 : dev.uwuclient.eb.y.all()) {
         var0 = var0 * 31 + (var2.switchedOn() ? 1 : 0) + var2.key() * 2;
      }

      return var0;
   }

   private void build(dev.uwuclient.o.t var1) {
      for (m.b var3 : this.rows.values()) {
         var3.wanted = false;
      }

      int var13 = 0;
      int var14 = 0;
      if (!this.sample) {
         boolean var4 = this.show.is("Only on");
         HashMap<dev.uwuclient.eb.v, Integer> var5 = new HashMap<>();
         ArrayList<dev.uwuclient.a.w.b> var6 = new ArrayList();

         for (dev.uwuclient.a.w.b var8 : dev.uwuclient.a.w.bound()) {
            dev.uwuclient.eb.v var9 = var8.module();
            if (var9 != null) {
               boolean var10 = var8.id().indexOf(47) >= 0;
               boolean var11 = !var10 && var9.keybindToggles();
               if ((var11 || this.actions.enabled()) && (!var4 || !var11 || var9.switchedOn())) {
                  var6.add(var8);
                  var5.merge(var9, 1, Integer::sum);
               }
            }
         }

         for (dev.uwuclient.a.w.b var21 : var6) {
            dev.uwuclient.eb.v var24 = var21.module();
            boolean var26 = var21.id().indexOf(47) >= 0;
            m.b var28 = this.rows.get(var21.id());
            if (var28 == null) {
               var28 = new m.b(var21.id());
               var28.delay = 0.045F * var14++;
               this.rows.put(var28.id, var28);
               this.reorder = true;
            }

            var28.removedAt = -1.0F;
            var28.binding = var21;
            var28.module = var24;
            var28.toggles = !var26 && var24.keybindToggles();
            var28.shared = var5.getOrDefault(var24, 1) > 1;
            String var12 = var26 ? shortAction(var21.what()) : "";
            if (!var12.equals(var28.what) || !var24.name().equals(var28.name)) {
               var28.what = var12;
               var28.name = var24.name();
               var28.nameW = -1.0F;
            }

            var28.icon = var24.icon();
            var28.wanted = true;
            if (var28.index != var13) {
               this.reorder = true;
            }

            var28.index = var13++;
         }

         for (m.b var22 : this.rows.values()) {
            if (!var22.wanted && var22.removed()) {
               if (var1.editing && this.clock - var22.removedAt < 5.0F) {
                  var22.wanted = true;
               } else {
                  var22.removedAt = -1.0F;
               }
            }
         }
      }

      this.showingSamples = var13 == 0 && (this.sample || var1.editing || !var1.live());
      if (this.showingSamples) {
         int var15 = 0;

         for (m.x var23 : SAMPLES) {
            dev.uwuclient.eb.v var25 = dev.uwuclient.eb.y.byId(var23.id());
            if (var25 != null && var15 < 4) {
               String var27 = "sample:" + var23.id();
               m.b var29 = this.rows.get(var27);
               if (var29 == null) {
                  var29 = new m.b(var27);
                  var29.delay = 0.045F * var14++;
                  var29.key = var23.key();
                  var29.label = dev.uwuclient.a.i.of(var23.key());
                  var29.sampleOn = var23.on();
                  this.rows.put(var27, var29);
                  this.reorder = true;
               }

               var29.module = var25;
               var29.toggles = var23.toggles();
               var29.shared = false;
               if (!var25.name().equals(var29.name)) {
                  var29.name = var25.name();
                  var29.nameW = -1.0F;
               }

               var29.icon = var25.icon();
               var29.wanted = true;
               if (var29.index != var13) {
                  this.reorder = true;
               }

               var29.index = var13++;
               var15++;
            }
         }
      }
   }

   private static String shortAction(String var0) {
      String var1 = var0.strip();
      if (var1.toLowerCase(Locale.ROOT).endsWith(" key")) {
         var1 = var1.substring(0, var1.length() - 4).strip();
      }

      return var1;
   }

   private boolean lit(m.b var1) {
      if (var1.binding == null) {
         return var1.toggles ? var1.sampleOn : this.clock < var1.demoLit;
      } else {
         dev.uwuclient.eb.v var2 = var1.module;
         if (var2 == null || var1.removed()) {
            return false;
         } else if (var1.toggles) {
            return var2.switchedOn() && var2.enabled();
         } else {
            if (var1.what.isEmpty()) {
               if (var2 == dev.uwuclient.eb.y.ZOOM) {
                  return dev.uwuclient.eb.y.ZOOM.active();
               }

               if (var2 == dev.uwuclient.eb.y.FREELOOK) {
                  return dev.uwuclient.eb.y.FREELOOK.active() && !dev.uwuclient.eb.y.FREELOOK.touring();
               }
            }

            return var1.down;
         }
      }
   }

   private static boolean held(long var0, int var2) {
      return var2 >= 32 && var2 <= 348 && GLFW.glfwGetKey(var0, var2) == 1;
   }

   private static boolean devHeld(int var0, float var1) {
      Float var2 = DEV_DOWN.get(var0);
      return var2 != null && var1 < var2;
   }

   private void step(dev.uwuclient.o.t var1) {
      long var2 = dev.uwuclient.er.t.get().frame();
      if (var2 != this.stepped) {
         this.stepped = var2;
         float var4 = var1.dt;
         if (frozen) {
            var4 = stepBy;
            stepBy = 0.0F;
         }

         this.clock += var4;
         float var5 = dev.uwuclient.ex.t.PANEL.dt(var4);
         float var6 = dev.uwuclient.ex.t.HOVER.dt(var4);
         float var7 = dev.uwuclient.ex.t.TOGGLE.dt(var4);
         if (!this.style.get().equals(this.styled)) {
            boolean var8 = this.styled.isEmpty();
            this.styled = this.style.get();
            if (!var8) {
               this.restyle();
            }
         }

         int var25 = B0.m196();
         if (var25 != this.revision) {
            this.revision = var25;

            for (m.b var10 : this.rows.values()) {
               var10.nameW = -1.0F;
            }

            this.reorder = true;
         }

         int var26 = this.sample ? 0 : signature();
         if (this.clock >= this.nextBuild || var26 != this.signature || var1.editing != this.builtEditing) {
            this.signature = var26;
            this.builtEditing = var1.editing;
            this.nextBuild = this.clock + 0.25F;
            this.build(var1);
         }

         this.demo();
         boolean var27 = !this.sample && var1.live() && var1.mc.field_1755 == null && var1.mc.method_18506() == null;
         long var11 = var1.mc.method_22683().method_4490();
         float var13 = dev.uwuclient.er.t.get().time();
         float var14 = this.sample ? Float.NaN : this.pointerX();
         float var15 = this.sample ? Float.NaN : this.pointerY();
         m.b var16 = Float.isNaN(var14) ? null : this.lineAt(var14, var15);
         int var17 = 0;
         Iterator var18 = this.rows.values().iterator();

         while (var18.hasNext()) {
            m.b var19 = (m.b)var18.next();
            if (var19.wanted) {
               if (var19.delay > 0.0F) {
                  var19.delay -= var5;
               } else {
                  var19.appear = Math.min(1.0F, var19.appear + var5 / 0.42F);
               }
            } else {
               var19.appear -= var5 / 0.28F;
               if (var19.appear <= 0.0F) {
                  var18.remove();
                  this.reorder = true;
                  continue;
               }
            }

            int var20 = var19.binding != null ? var19.binding.get() : var19.key;
            if (var20 != var19.key && var20 != -1) {
               if (var19.key != -1 && var19.appear >= 1.0F) {
                  var19.popAt = this.clock;
               }

               var19.key = var20;
               var19.label = dev.uwuclient.a.i.of(var20);
               var19.nameW = -1.0F;
            }

            if (var19.nameW < 0.0F) {
               this.measureRow(var19);
               this.reorder = true;
            }

            boolean var21 = var19.binding != null ? !var19.removed() && (var27 && held(var11, var20) || devHeld(var20, var13)) : this.clock < var19.demoDown;
            if (var21 && !var19.down) {
               var19.tapAt = this.clock;
            }

            var19.down = var21;
            var19.press.target(var21 ? 1.0F : 0.0F).update(var7);
            boolean var22 = this.lit(var19);
            if (!var19.litKnown) {
               var19.litKnown = true;
               var19.lit = var22;
               var19.on.snap(var22 ? 1.0F : 0.0F);
               var19.fill.snap(var22 ? 1.0F : 0.0F);
            } else if (var22 != var19.lit) {
               var19.lit = var22;
               if (var19.appear > 0.6F) {
                  var19.flipAt = this.clock;
               }
            }

            var19.on.target(var22 ? 1.0F : 0.0F).update(var6);
            var19.fill.target(var22 ? 1.0F : 0.0F).update(var6);
            if (var22 && var19.wanted) {
               var17++;
            }

            boolean var23 = var19 == var16 && var19.binding != null && var19.wanted;
            var19.hover.target(var23 && !var19.removed() ? 1.0F : 0.0F).update(var6);
            var19.crossHover.target(var23 && !var19.removed() && this.onCross(var19, var14, var15) ? 1.0F : 0.0F).update(var6);
            var19.undoHover.target(var23 && var19.removed() && this.onUndo(var19, var14, var15) ? 1.0F : 0.0F).update(var6);
            var19.gone.target(var19.removed() ? 1.0F : 0.0F).update(var7);
            float var24 = this.capTarget(var19);
            if (!var19.capSized) {
               var19.capW.snap(var24);
               var19.capSized = true;
            } else {
               var19.capW.target(var24).update(var5);
            }
         }

         this.count = var17;
         if (this.reorder) {
            this.reorder = false;
            this.order.clear();
            this.order.addAll(this.rows.values());
            if (this.styled.equals("Pills")) {
               this.order.sort(Comparator.<m.b>comparingDouble(var1x -> -this.pillTarget(var1x)).thenComparingInt(var0 -> var0.index));
            } else {
               this.order.sort(Comparator.<m.b>comparingInt(var0 -> var0.index).thenComparing(var0 -> var0.wanted));
            }
         }

         this.layout(var5);
      }
   }

   private void restyle() {
      int var1 = 0;

      for (m.b var3 : this.order) {
         var3.appear = 0.0F;
         var3.delay = var3.wanted ? 0.045F * var1++ : 0.0F;
         var3.placed = false;
         var3.gridPlaced = false;
         var3.capSized = false;
         var3.shift.snap(0.0F);
      }

      this.sized = false;
      this.reorder = true;
   }

   private void demo() {
      if (!this.showingSamples) {
         this.demoStep = -1;
      } else {
         ArrayList var1 = new ArrayList(4);

         for (m.b var3 : this.order) {
            if (var3.wanted && var3.binding == null) {
               var1.add(var3);
            }
         }

         if (!var1.isEmpty()) {
            int var4 = (int)Math.floor((this.clock - 0.9F) / 1.9F);
            if (var4 >= 0 && var4 != this.demoStep) {
               this.demoStep = var4;
               m.b var5 = (m.b)var1.get(var4 % var1.size());
               if (var5.toggles) {
                  var5.demoDown = this.clock + 0.16F;
                  var5.sampleOn = !var5.sampleOn;
               } else {
                  var5.demoDown = this.clock + 0.85F;
                  var5.demoLit = this.clock + 0.85F;
               }
            }
         }
      }
   }

   private void measureRow(m.b var1) {
      var1.nameW = dev.uwuclient.er.o.y.MEDIUM.width(var1.name, 9.0F);
      var1.whatW = var1.what.isEmpty() ? 0.0F : dev.uwuclient.er.o.y.MEDIUM.width(var1.what, 7.0F);
      var1.keyLegendW = legendWidth(var1.label, 8.5F, dev.uwuclient.er.o.y.SEMIBOLD);
      var1.legendW = legendWidth(var1.label, 6.2F, dev.uwuclient.er.o.y.BOLD);
      var1.bigLegendW = legendWidth(var1.label, 9.5F, dev.uwuclient.er.o.y.BOLD);
      var1.smallNameW = dev.uwuclient.er.o.y.MEDIUM.width(var1.caption(), 5.3F);
      var1.pillNameW = dev.uwuclient.er.o.y.SEMIBOLD.width(var1.name, 8.2F);
      var1.pillWhatW = var1.what.isEmpty() ? 0.0F : dev.uwuclient.er.o.y.MEDIUM.width(var1.what, 6.65F);
      var1.minNameW = dev.uwuclient.er.o.y.SEMIBOLD.width(var1.name, 8.0F);
      var1.minWhatW = var1.what.isEmpty() ? 0.0F : dev.uwuclient.er.o.y.MEDIUM.width(var1.what, 6.65F);
      var1.minKeyW = legendWidth(var1.label, 7.2F, dev.uwuclient.er.o.y.BOLD);
      var1.undoW = 11.0F + dev.uwuclient.er.o.y.MEDIUM.width("Undo", 8.0F);
      var1.pillUndoW = 9.940001F + dev.uwuclient.er.o.y.MEDIUM.width("Undo", 6.5099993F);
      var1.minUndoW = dev.uwuclient.er.o.y.MEDIUM.width("Undo", 6.8399997F);
   }

   private float capTarget(m.b var1) {
      String var2 = this.styled;

      return switch (var2) {
         case "Minimal" -> var1.minKeyW;
         case "Pills" -> Math.max(11.5F, var1.legendW + 7.2F);
         default -> var1.keyLegendW;
      };
   }

   private static float pillText(m.b var0) {
      return Math.min(110.0F, var0.pillNameW) + (var0.what.isEmpty() ? 0.0F : 3.0F + var0.pillWhatW);
   }

   private float pillTarget(m.b var1) {
      return 1.75F + Math.max(11.5F, var1.legendW + 7.2F) + 5.5F + pillText(var1) + 7.5F;
   }

   private float pillWidth(m.b var1) {
      float var2 = clamp(var1.gone.value());
      float var3 = 12.8F * clamp(var1.hover.value()) * (1.0F - var2) + (var1.pillUndoW + 5.0F) * var2;
      return 1.75F + var1.capW.value() + 5.5F + pillText(var1) + 7.5F + var3;
   }

   private static float listKeyRoom(m.b var0) {
      float var1 = clamp(var0.gone.value());
      return var0.capW.value() * (1.0F - var1) + var0.undoW * var1 + 12.8F * clamp(var0.hover.value()) * (1.0F - var1);
   }

   private float listRowWidth(m.b var1) {
      float var2 = Math.min(110.0F, var1.nameW) + (var1.what.isEmpty() ? 0.0F : 4.0F + var1.whatW);
      return 25.0F + var2 + 10.0F + listKeyRoom(var1) + 6.0F;
   }

   private float minimalRowWidth(m.b var1) {
      float var2 = clamp(var1.gone.value());
      float var3 = var1.capW.value() * (1.0F - var2) + var1.minUndoW * var2 + 10.0F * clamp(var1.hover.value()) * (1.0F - var2);
      return 6.0F + var1.minNameW + (var1.what.isEmpty() ? 0.0F : 3.0F + var1.minWhatW) + 12.0F + var3;
   }

   private static float fold(m.b var0) {
      return dev.uwuclient.ex.s.STANDARD.apply(clamp(var0.appear));
   }

   private float listTop() {
      return this.title.enabled() ? 24.0F : 6.0F;
   }

   private void layout(float var1) {
      String var3 = this.styled;

      float var2 = switch (var3) {
         case "Pills" -> 17.5F;
         case "Minimal" -> 12.5F;
         default -> 21.0F;
      };
      float var11 = 0.0F;
      float var12 = 0.0F;
      int var5 = 0;

      for (m.b var7 : this.order) {
         if (!var7.placed) {
            var7.placed = true;
         } else if (var7.place != var5) {
            var7.shift.snap(var7.y() - var11);
         }

         var7.layout = var11;
         var7.place = var5++;
         var7.shift.target(0.0F).update(var1);
         var11 += var2 * fold(var7);
         if (var7.wanted) {
            String var8 = this.styled;

            var12 = Math.max(var12, switch (var8) {
               case "Pills" -> this.pillWidth(var7);
               case "Minimal" -> this.minimalRowWidth(var7);
               default -> this.listRowWidth(var7);
            });
         }
      }

      this.listHeight = var11;
      String var15 = this.styled;
      float var13;
      float var14;
      switch (var15) {
         case "Pills":
            var13 = Math.max(30.0F, var12);
            var14 = Math.max(15.0F, var11 - 2.5F * Math.min(1.0F, var11 / var2));
            break;
         case "Minimal":
            var13 = Math.max(30.0F, var12);
            var14 = Math.max(12.5F, var11);
            break;
         case "Keycaps":
            float[] var17 = this.grid(var1);
            var13 = var17[0];
            var14 = var17[1];
            break;
         default:
            float var10 = this.title.enabled() ? 21.0F + dev.uwuclient.er.o.y.SEMIBOLD.width("Keybinds", 8.5F) + 12.0F + this.countWidth() + 6.0F : 0.0F;
            var13 = Math.max(64.0F, Math.max(var10, var12));
            var14 = this.listTop() + var11 - 4.0F * Math.min(1.0F, var11 / 21.0F) + 6.0F;
      }

      if (!this.sized) {
         this.width.snap(var13);
         this.height.snap(var14);
         this.sized = true;
      } else {
         this.width.target(var13).update(var1);
         this.height.target(var14).update(var1);
      }

      this.boxW = this.width.value();
      this.boxH = this.styled.equals("Keycaps") ? this.height.value() : var14;
   }

   private float[] grid(float var1) {
      float var2 = 36.0F;
      int var3 = 0;

      for (m.b var5 : this.order) {
         var3++;
         var2 = Math.max(var2, Math.max(var5.bigLegendW + 14.0F, Math.min(60.0F, var5.smallNameW + 9.0F)));
      }

      if (this.sized) {
         this.keyWidth.target(Math.min(60.0F, var2)).update(var1);
      } else {
         this.keyWidth.snap(Math.min(60.0F, var2));
      }

      this.keyW = this.keyWidth.value();
      int var10 = Math.max(1, (int)Math.ceil((float)var3 / this.maxColumns));
      this.columns = Math.max(1, (int)Math.ceil((float)var3 / var10));
      int var11 = 0;

      for (m.b var7 : this.order) {
         float var8 = var11 % this.columns * (this.keyW + 4.0F);
         float var9 = var11 / this.columns * 34.0F;
         if (!var7.gridPlaced) {
            var7.gx.snap(var8);
            var7.gy.snap(var9);
            var7.gridPlaced = true;
         } else {
            var7.gx.target(var8).update(var1);
            var7.gy.target(var9).update(var1);
         }

         var11++;
      }

      int var12 = Math.min(this.columns, Math.max(1, var3));
      float var13 = this.background.enabled() ? 5.0F : 0.0F;
      return new float[]{var12 * this.keyW + (var12 - 1) * 4.0F + var13 * 2.0F, var10 * 30.0F + (var10 - 1) * 4.0F + var13 * 2.0F};
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.step(var1);
      var2[0] = Math.max(1.0F, this.boxW);
      var2[1] = Math.max(1.0F, this.boxH);
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.step(var2);
      boolean var3 = !this.sample && this.rightSide(var2);
      String var4 = this.styled;
      switch (var4) {
         case "Pills":
            this.renderPills(var1, var3);
            break;
         case "Keycaps":
            this.renderKeycaps(var1);
            break;
         case "Minimal":
            this.renderMinimal(var1, var3);
            break;
         default:
            this.renderList(var1, var3);
      }
   }

   public void previewFrame(dev.uwuclient.o.t var1, float[] var2) {
      this.step(var1);
      var2[0] = Math.max(1.0F, this.boxW);
      var2[1] = Math.max(1.0F, this.boxH);
   }

   public void previewDraw(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.render(var1, var2);
   }

   private void drawn(m.b var1, float var2, float var3, float var4, float var5) {
      var1.hx = var2;
      var1.hy = var3;
      var1.hw = var4;
      var1.hh = var5;
      var1.drawnFrame = this.stepped;
   }

   private void renderList(dev.uwuclient.er.w var1, boolean var2) {
      float var3 = this.boxW;
      float var4 = this.boxH;
      this.panel(var1, var3, var4);
      float var5 = this.listTop();
      if (this.title.enabled()) {
         this.header(var1, var3);
      }

      for (m.b var7 : this.order) {
         this.listRow(var1, var7, var3, var5, var2);
      }
   }

   private void header(dev.uwuclient.er.w var1, float var2) {
      float var3 = 11.5F;
      int var4 = this.accent.argb();
      this.icon(var1, "keyboard", 11.0F, var3, 10.0F, dev.uwuclient.er.v.lerp(var4, -1, 0.25F));
      this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         "Keybinds",
         21.0F,
         var3 + 0.2F,
         8.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      String var5 = Integer.toString(this.count);
      float var6 = var2 - 6.0F - dev.uwuclient.er.o.y.MEDIUM.width("on", 7.0F);
      this.text(
         var1, dev.uwuclient.er.o.y.MEDIUM, "on", var6, var3 + 0.3F, 7.0F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
      );
      var6 -= 2.5F + dev.uwuclient.er.o.y.SEMIBOLD.width(var5, 7.5F);
      this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         var5,
         var6,
         var3 + 0.2F,
         7.5F,
         this.count > 0 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.circle(var6 - 4.0F, var3, 1.6F, this.count > 0 ? dev.uwuclient.er.v.lerp(var4, -1, 0.2F) : 1442840575);
      float var7 = 19.0F;
      float var8 = (var2 - 12.0F) / 2.0F;
      var1.line(6.0F, var7, 6.0F + var8, var7, 1.0F, 16777215, 520093695);
      var1.line(6.0F + var8, var7, var2 - 6.0F, var7, 1.0F, 520093695, 16777215);
   }

   private float countWidth() {
      return 6.0F + dev.uwuclient.er.o.y.SEMIBOLD.width(Integer.toString(this.count), 7.5F) + 2.5F + dev.uwuclient.er.o.y.MEDIUM.width("on", 7.0F);
   }

   private void listRow(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, boolean var5) {
      float var6 = clamp(var2.appear);
      if (!(var6 <= 0.004F)) {
         float var7 = var4 + var2.y();
         float var8 = 21.0F * fold(var2);
         float var9 = var7 + 6.5F + 0.5F;
         float var10 = this.fade(var2);
         float var11 = this.slide(var2, 14.0F, 10.0F, var5);
         float var12 = clamp(var2.on.value());
         float var13 = clamp(var2.gone.value());
         float var14 = clamp(var2.hover.value());
         int var15 = this.accent.argb();
         this.drawn(var2, 0.0F, var7 - 2.0F, var3, 21.0F);
         var1.pushClip(-2.0F, var7 - 3.0F, var3 + 4.0F, var8 + 4.0F);
         var1.push();
         var1.translate(var11, 0.0F);
         var1.pushAlpha(var10);
         if (var14 > 0.005F) {
            var1.roundRect(2.0F, var7 - 2.5F, var3 - 4.0F, 20.0F, 5.0F, dev.uwuclient.er.v.withAlpha(-1, 0.05F * var14));
         }

         this.wash(var1, var2, 2.0F, var7 - 2.5F, var3 - 4.0F, 20.0F, 5.0F);
         var1.pushAlpha(1.0F - 0.55F * var13);
         float var16 = 12.5F;
         if (var12 > 0.01F) {
            var1.glowCircle(var16, var9, 3.0F, 7.0F, dev.uwuclient.er.v.withAlpha(var15, 0.3F * var12));
         }

         this.icon(var1, var2.icon, var16, var9, 10.66F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.v.lerp(var15, -1, 0.3F), var12));
         this.flipRing(var1, var2, var16, var9, 4.0F, 8.0F);
         float var17 = 25.0F;
         String var18 = var2.nameW > 110.0F ? B0.m34(dev.uwuclient.er.o.y.MEDIUM, var2.name, 9.0F, 110.0F, 0.0F) : var2.name;
         int var19 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, Math.max(var12, 0.4F * clamp(var2.press.value())));
         float var20 = this.text(var1, dev.uwuclient.er.o.y.MEDIUM, var18, var17, var9, 9.0F, var19, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         if (!var2.what.isEmpty()) {
            this.text(
               var1,
               dev.uwuclient.er.o.y.MEDIUM,
               var2.what,
               var17 + var20 + 4.0F,
               var9 + 0.4F,
               7.0F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         var1.popAlpha();
         this.strike(var1, var2, var17, var9, var20);
         float var21 = var7 + 13.0F + 2.5F;
         float var22 = var3 - 12.0F - 13.0F - 6.0F;
         var1.roundRect(var17, var21, var22, 1.5F, 0.75F, dev.uwuclient.er.v.withAlpha(-1, 0.15F * (1.0F - 0.5F * var13)));
         float var23 = clamp(var2.fill.value()) * (1.0F - var13);
         if (var23 > 0.004F) {
            var1.roundRectGradient(
               var17,
               var21,
               Math.max(1.5F, var22 * var23),
               1.5F,
               0.75F,
               0.0F,
               dev.uwuclient.er.v.shade(var15, -0.1F),
               dev.uwuclient.er.v.lerp(var15, dev.uwuclient.e7.w.MAGENTA, 0.5F)
            );
         }

         if (var13 > 0.004F) {
            float var24 = this.undoLeft(var2);
            var1.pushAlpha(var13);
            var1.roundRect(
               var17,
               var21,
               Math.max(1.5F, var22 * var24),
               1.5F,
               0.75F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, dev.uwuclient.e7.w.TEXT, 0.35F), 0.75F)
            );
            var1.popAlpha();
         }

         float var27 = keyOut(var2);
         float var25 = undoIn(var2);
         float var26 = var3 - 6.0F - 12.8F * var14 * (1.0F - var13);
         if (var27 < 0.995F) {
            var1.pushAlpha(1.0F - var27);
            this.listKey(var1, var2, var26, var9, var15);
            var1.popAlpha();
         }

         if (var25 > 0.005F) {
            this.listUndo(var1, var2, var3 - 6.0F + 4.0F * (1.0F - var25), var9, var25);
         }

         if (var14 > 0.005F && var27 < 0.995F) {
            this.cross(var1, var2, var3 - 6.0F - 4.4F, var9, var14 * (1.0F - var27));
         }

         var1.popAlpha();
         var1.pop();
         var1.popClip();
      }
   }

   private void listKey(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, int var5) {
      float var6 = clamp(var2.on.value());
      float var7 = clamp(var2.press.value());
      float var8 = var2.capW.value();
      float var9 = var3 - var8 / 2.0F;
      this.ripple(var1, var2, var9 - var8 / 2.0F - 2.0F, var4 - 5.5F, var8 + 4.0F, 11.0F, 4.0F, var5, 5.0F);
      if (var7 > 0.01F) {
         var1.glowCircle(var9, var4, 2.5F, 6.0F + 2.0F * var7, dev.uwuclient.er.v.withAlpha(var5, 0.4F * var7));
      }

      var1.push();
      var1.scaleAround((1.0F + 0.14F * var7) * this.pop(var2), var9, var4);
      int var10 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.v.lerp(var5, -1, 0.55F), Math.max(var6, var7));
      this.legendText(var1, var2.label, var9, var4, 8.5F, var10, dev.uwuclient.er.o.y.SEMIBOLD);
      var1.pop();
   }

   private void listUndo(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, float var5) {
      float var6 = clamp(var2.undoHover.value());
      float var7 = var2.undoW;
      float var8 = var3 - var7;
      var2.ux = var8 - 3.0F;
      var2.uy = var4 - 6.0F;
      var2.uw = var7 + 6.0F;
      var2.uh = 12.0F;
      var1.pushAlpha(var5);
      if (var6 > 0.005F) {
         var1.roundRect(var2.ux, var2.uy, var2.uw, var2.uh, 6.0F, dev.uwuclient.er.v.withAlpha(-1, 0.08F * var6));
      }

      int var9 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var6);
      this.icon(var1, "undo-2", var8 + 4.25F, var4, 8.5F, var9);
      this.text(var1, dev.uwuclient.er.o.y.MEDIUM, "Undo", var8 + 8.5F + 2.5F, var4 + 0.2F, 8.0F, var9, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      var1.popAlpha();
   }

   private void renderPills(dev.uwuclient.er.w var1, boolean var2) {
      float var3 = this.boxW;
      int var4 = this.accent.argb();

      for (m.b var6 : this.order) {
         float var7 = clamp(var6.appear);
         if (!(var7 <= 0.004F)) {
            float var8 = this.pillWidth(var6);
            float var9 = this.fade(var6);
            float var10 = this.slide(var6, var8 * 0.6F + 10.0F, var8 * 0.4F + 8.0F, var2);
            float var11 = (var2 ? var3 - var8 : 0.0F) + var10;
            float var12 = var6.y();
            float var13 = var12 + 7.5F;
            float var14 = clamp(var6.on.value());
            float var15 = clamp(var6.gone.value());
            float var16 = clamp(var6.hover.value());
            this.drawn(var6, var11 - var10, var12, var8, 15.0F);
            var1.pushAlpha(var9);
            this.panel(var1, var11, var12, var8, 15.0F, 7.5F);
            if (var14 > 0.01F) {
               var1.roundRectGradient(
                  var11,
                  var12,
                  var8,
                  15.0F,
                  7.5F,
                  var2 ? 180.0F : 0.0F,
                  dev.uwuclient.er.v.withAlpha(var4, 0.2F * var14),
                  dev.uwuclient.er.v.withAlpha(var4, 0.02F * var14)
               );
               var1.roundRectOutline(var11, var12, var8, 15.0F, 7.5F, 1.0F, dev.uwuclient.er.v.withAlpha(var4, 0.26F * var14));
            }

            if (var16 > 0.005F) {
               var1.roundRect(var11, var12, var8, 15.0F, 7.5F, dev.uwuclient.er.v.withAlpha(-1, 0.05F * var16));
            }

            this.wash(var1, var6, var11, var12, var8, 15.0F, 7.5F);
            float var17 = var6.capW.value();
            float var18 = var2 ? var11 + var8 - 1.75F - var17 : var11 + 1.75F;
            var1.pushAlpha(1.0F - 0.55F * var15);
            this.cap(var1, var6, var18, var12 + 1.75F + 0.2F, var17, 11.5F, 4.95F);
            float var19 = pillText(var6);
            float var20 = var2 ? var18 - 5.5F - var19 : var18 + var17 + 5.5F;
            String var21 = var6.pillNameW > 110.0F ? B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var6.name, 8.2F, 110.0F, 0.0F) : var6.name;
            int var22 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, Math.max(var14, 0.4F * clamp(var6.press.value())));
            float var23 = this.text(
               var1, dev.uwuclient.er.o.y.SEMIBOLD, var21, var20, var13 + 0.3F, 8.2F, var22, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
            );
            if (!var6.what.isEmpty()) {
               this.text(
                  var1,
                  dev.uwuclient.er.o.y.MEDIUM,
                  var6.what,
                  var20 + var23 + 3.0F,
                  var13 + 0.45F,
                  6.65F,
                  dev.uwuclient.e7.w.TEXT_3,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }

            var1.popAlpha();
            this.strike(var1, var6, var20, var13 + 0.3F, var23);
            float var24 = var2 ? var11 + 7.5F : var11 + var8 - 7.5F;
            float var25 = keyOut(var6);
            float var26 = undoIn(var6);
            if (var16 > 0.005F && var25 < 0.995F) {
               this.cross(var1, var6, var2 ? var24 + 4.4F - 1.0F : var24 - 4.4F + 1.0F, var13, var16 * (1.0F - var25));
            }

            if (var26 > 0.005F) {
               float var27 = var6.pillUndoW;
               float var28 = (var2 ? var24 - 1.0F : var24 - var27 + 1.0F) + 4.0F * (1.0F - var26) * (var2 ? -1 : 1);
               var6.ux = var28 - 3.0F;
               var6.uy = var12 + 1.0F;
               var6.uw = var27 + 6.0F;
               var6.uh = 13.0F;
               float var29 = clamp(var6.undoHover.value());
               int var30 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var29);
               var1.pushAlpha(var26);
               float var31 = 7.44F;
               this.icon(var1, "undo-2", var28 + var31 / 2.0F, var13, var31, var30);
               this.text(
                  var1,
                  dev.uwuclient.er.o.y.MEDIUM,
                  "Undo",
                  var28 + var31 + 2.5F,
                  var13 + 0.3F,
                  6.5099993F,
                  var30,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               float var32 = this.undoLeft(var6);
               var1.roundRect(
                  var28,
                  var12 + 15.0F - 3.2F,
                  var27 * var32,
                  1.0F,
                  0.5F,
                  dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, dev.uwuclient.e7.w.TEXT, 0.35F), 0.75F)
               );
               var1.popAlpha();
            }

            var1.popAlpha();
         }
      }
   }

   private void renderKeycaps(dev.uwuclient.er.w var1) {
      float var2 = this.boxW;
      float var3 = this.boxH;
      float var4 = this.background.enabled() ? 5.0F : 0.0F;
      this.panel(var1, 0.0F, 0.0F, var2, var3, 10.0F);

      for (m.b var6 : this.order) {
         float var7 = clamp(var6.appear);
         if (!(var7 <= 0.004F)) {
            boolean var8 = var6.wanted;
            float var9 = var4 + var6.gx.value();
            float var10 = var4 + var6.gy.value();
            float var11 = var8 ? 0.62F + 0.38F * POP.apply(var7) : 0.82F + 0.18F * var7;
            float var12 = var8 ? -5.0F * (1.0F - IN.apply(var7)) : 0.0F;
            float var13 = var8 ? IN.apply(clamp(var7 * 1.4F)) : 1.0F - OUT.apply(1.0F - var7);
            this.drawn(var6, var9, var10, this.keyW, 30.0F);
            var1.push();
            var1.scaleAround(var11, var9 + this.keyW / 2.0F, var10 + 15.0F);
            var1.translate(0.0F, var12);
            var1.pushAlpha(var13);
            this.bigCap(var1, var6, var9, var10, this.keyW, 30.0F);
            var1.popAlpha();
            var1.pop();
         }
      }
   }

   private void bigCap(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, float var5, float var6) {
      float var7 = clamp(var2.on.value());
      float var8 = clamp(var2.press.value());
      float var9 = clamp(var2.hover.value());
      float var10 = clamp(var2.gone.value());
      int var11 = this.accent.argb();
      float var12 = 2.4F;
      float var13 = var12 * var8;
      float var14 = var6 - var12;
      float var15 = var4 + var13;
      float var16 = 5.5F;
      float var17 = this.pop(var2);
      var1.push();
      if (var17 != 1.0F) {
         var1.scaleAround(var17, var3 + var5 / 2.0F, var4 + var6 / 2.0F);
      }

      this.ripple(var1, var2, var3, var15, var5, var14, var16, var11, 7.0F);
      var1.pushAlpha(1.0F - 0.5F * var10);
      var1.shadow(var3, var4 + var12, var5, var14, var16, 5.0F, 0.0F, 0.0F, 1.4F * (1.0F - var8 * 0.5F), dev.uwuclient.er.v.withAlpha(-16777216, 0.38F));
      var1.roundRect(var3, var4 + var12, var5, var14, var16, dev.uwuclient.er.v.lerp(B0.m32(-15659747), dev.uwuclient.er.v.shade(var11, -0.55F), var7));
      if (var7 > 0.01F) {
         var1.glow(var3 - 1.0F, var4 + var12, var5 + 2.0F, var14, var16, 9.0F + 4.0F * var8, dev.uwuclient.er.v.withAlpha(var11, (0.3F + 0.25F * var8) * var7));
      }

      var1.roundRectGradient(var3, var15, var5, var14, var16, 90.0F, B0.m32(-13752507), B0.m32(-14541771));
      if (var7 > 0.01F) {
         var1.pushAlpha(var7);
         var1.roundRectGradient(
            var3, var15, var5, var14, var16, 135.0F, dev.uwuclient.er.v.shade(var11, -0.12F), dev.uwuclient.er.v.lerp(var11, dev.uwuclient.e7.w.MAGENTA, 0.5F)
         );
         var1.popAlpha();
      }

      var1.roundRectCorners(var3, var15, var5, var14, var16, 754974719, 452984831, 16777215, 16777215);
      int var18 = dev.uwuclient.er.v.withAlpha(-1, 0.1F + 0.18F * Math.max(var9, var7 * 0.5F));
      var1.roundRectOutlineGradient(var3, var15, var5, var14, var16, 1.0F, 90.0F, var18, dev.uwuclient.er.v.fade(var18, 0.45F));
      this.wash(var1, var2, var3, var15, var5, var14, var16);
      float var19 = var3 + var5 - 5.4F;
      float var20 = var15 + 5.2F;
      var1.pushAlpha(1.0F - var9);
      if (var7 > 0.01F) {
         var1.glowCircle(var19, var20, 1.2F, 4.5F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(var11, -1, 0.5F), 0.75F * var7));
      }

      var1.circle(var19, var20, 1.35F, dev.uwuclient.er.v.lerp(620756991, dev.uwuclient.er.v.lerp(var11, -1, 0.7F), var7));
      var1.popAlpha();
      int var21 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, Math.max(var9, 0.5F)), -1, var7);
      float var22 = var3 + var5 / 2.0F;
      float var23 = keyOut(var2);
      float var24 = undoIn(var2);
      if (var23 < 0.995F) {
         var1.pushAlpha(1.0F - var23);
         legend(var1, var2.label, var22, var15 + var14 * 0.42F, 9.5F, var21, dev.uwuclient.er.o.y.BOLD);
         String var25 = B0.m34(dev.uwuclient.er.o.y.MEDIUM, var2.caption(), 5.3F, var5 - 8.0F, 0.0F);
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var25,
            var22,
            var15 + var14 - 5.6F,
            5.3F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, -637534209, var7),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
      }

      var1.popAlpha();
      if (var24 > 0.005F) {
         float var29 = clamp(var2.undoHover.value());
         var2.ux = var3;
         var2.uy = var4;
         var2.uw = var5;
         var2.uh = var6;
         int var26 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var29);
         var1.pushAlpha(var24);
         if (var29 > 0.005F) {
            var1.roundRect(var3, var15, var5, var14, var16, dev.uwuclient.er.v.withAlpha(-1, 0.06F * var29));
         }

         this.icon(var1, "undo-2", var22, var15 + var14 * 0.42F + 3.0F * (1.0F - var24), 9.025F, var26);
         var1.text(dev.uwuclient.er.o.y.MEDIUM, "Undo", var22, var15 + var14 - 5.6F, 5.3F, var26, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
         float var27 = this.undoLeft(var2);
         float var28 = var5 - 2.0F * var16;
         var1.roundRect(
            var3 + var16,
            var15 + var14 - 1.6F,
            var28 * var27,
            1.0F,
            0.5F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, dev.uwuclient.e7.w.TEXT, 0.35F), 0.8F)
         );
         var1.popAlpha();
      }

      var1.pop();
      if (var9 > 0.005F && var23 < 0.995F) {
         this.cross(var1, var2, var3 + var5 - 2.0F, var4 + 2.0F, var9 * (1.0F - var23));
      }
   }

   private void renderMinimal(dev.uwuclient.er.w var1, boolean var2) {
      float var3 = this.boxW;
      int var4 = this.accent.argb();

      for (m.b var6 : this.order) {
         float var7 = clamp(var6.appear);
         if (!(var7 <= 0.004F)) {
            float var8 = var6.y();
            float var9 = 12.5F * fold(var6);
            float var10 = var8 + 6.25F;
            float var11 = this.fade(var6);
            float var12 = this.slide(var6, 12.0F, 8.0F, var2);
            float var13 = clamp(var6.on.value());
            float var14 = clamp(var6.press.value());
            float var15 = clamp(var6.gone.value());
            float var16 = clamp(var6.hover.value());
            this.drawn(var6, -3.0F, var8, var3 + 6.0F, 12.5F);
            var1.pushClip(-6.0F, var8 - 2.0F, var3 + 12.0F, var9 + 4.0F);
            var1.push();
            var1.translate(var12, 0.0F);
            var1.pushAlpha(var11);
            if (var13 > 0.01F) {
               float var17 = 7.0F * dev.uwuclient.ex.s.CUBIC_OUT.apply(var13);
               var1.glow(0.0F, var10 - var17 / 2.0F, 2.0F, var17, 1.0F, 4.0F, dev.uwuclient.er.v.withAlpha(var4, 0.45F * var13));
               var1.roundRect(0.0F, var10 - var17 / 2.0F, 2.0F, var17, 1.0F, dev.uwuclient.er.v.lerp(var4, -1, 0.15F));
            }

            var1.pushAlpha(1.0F - 0.55F * var15);
            int var27 = dev.uwuclient.er.v.lerp(
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_2, 0.85F), dev.uwuclient.e7.w.TEXT, Math.max(var13, Math.max(0.4F * var14, 0.5F * var16))
            );
            float var18 = shadowed(var1, dev.uwuclient.er.o.y.SEMIBOLD, var6.name, 6.0F, var10 + 0.3F, 8.0F, var27, dev.uwuclient.er.o.b.LEFT);
            if (!var6.what.isEmpty()) {
               shadowed(
                  var1,
                  dev.uwuclient.er.o.y.MEDIUM,
                  var6.what,
                  6.0F + var18 + 3.0F,
                  var10 + 0.45F,
                  6.65F,
                  dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.95F),
                  dev.uwuclient.er.o.b.LEFT
               );
            }

            var1.popAlpha();
            this.strike(var1, var6, 6.0F, var10 + 0.3F, var18);
            float var19 = var6.capW.value();
            float var20 = var3 - var19 - 10.0F * var16 * (1.0F - var15);
            float var21 = keyOut(var6);
            float var22 = undoIn(var6);
            if (var21 < 0.995F) {
               int var23 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.v.lerp(var4, -1, 0.35F), var13);
               if (var14 > 0.01F) {
                  var1.glowCircle(var20 + var19 / 2.0F, var10, 2.5F, 6.0F, dev.uwuclient.er.v.withAlpha(var4, 0.35F * var14));
               }

               float var24 = this.clock - var6.tapAt;
               if (var24 >= 0.0F && var24 < 0.5F) {
                  float var25 = var24 / 0.5F;
                  var1.ring(
                     var20 + var19 / 2.0F,
                     var10,
                     3.0F + 6.0F * dev.uwuclient.ex.s.CUBIC_OUT.apply(var25),
                     0.8F,
                     dev.uwuclient.er.v.withAlpha(var4, 0.5F * (1.0F - var25) * (1.0F - var25))
                  );
               }

               var1.push();
               var1.scaleAround((1.0F + 0.16F * var14 * (1.0F - var14 * 0.3F)) * this.pop(var6), var20 + var19 / 2.0F, var10);
               var1.pushAlpha(1.0F - var21);
               shadowedLegend(var1, var6.label, var20 + var19 / 2.0F, var10, 7.2F, var23);
               var1.popAlpha();
               var1.pop();
            }

            if (var16 > 0.005F && var21 < 0.995F) {
               this.cross(var1, var6, var3 - 4.4F + 1.0F, var10, var16 * (1.0F - var21));
            }

            if (var22 > 0.005F) {
               float var28 = clamp(var6.undoHover.value());
               float var29 = var6.minUndoW;
               float var30 = var3 - var29;
               var6.ux = var30 - 3.0F;
               var6.uy = var8;
               var6.uw = var29 + 6.0F;
               var6.uh = 12.5F;
               var1.pushAlpha(var22);
               shadowed(
                  var1,
                  dev.uwuclient.er.o.y.MEDIUM,
                  "Undo",
                  var3 + 4.0F * (1.0F - var22),
                  var10 + 0.3F,
                  6.8399997F,
                  dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var4, -1, 0.4F), -1, var28),
                  dev.uwuclient.er.o.b.RIGHT
               );
               float var26 = this.undoLeft(var6);
               var1.roundRect(var30, var10 + 5.0F, var29 * var26, 1.0F, 0.5F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(var4, -1, 0.4F), 0.7F));
               var1.popAlpha();
            }

            var1.popAlpha();
            var1.pop();
            var1.popClip();
         }
      }
   }

   private float fade(m.b var1) {
      float var2 = clamp(var1.appear);
      return var1.wanted ? IN.apply(clamp((var2 - 0.1F) / 0.9F)) : 1.0F - OUT.apply(1.0F - var2);
   }

   private float slide(m.b var1, float var2, float var3, boolean var4) {
      float var5 = clamp(var1.appear);
      return (var1.wanted ? (1.0F - IN.apply(var5)) * var2 : (1.0F - var5) * var3) * (var4 ? 1 : -1);
   }

   private float pop(m.b var1) {
      float var2 = this.clock - var1.popAt;
      return var2 >= 0.0F && var2 < 0.42F ? 1.0F + 0.14F * (float)Math.sin(Math.PI * var2 / 0.42F) * (1.0F - var2 / 0.42F * 0.4F) : 1.0F;
   }

   private static float keyOut(m.b var0) {
      return clamp(clamp(var0.gone.value()) * 1.8F);
   }

   private static float undoIn(m.b var0) {
      return dev.uwuclient.ex.s.STANDARD.apply(clamp(clamp(var0.gone.value()) * 1.8F - 0.8F));
   }

   private float undoLeft(m.b var1) {
      return var1.removed() ? clamp(1.0F - (this.clock - var1.removedAt) / 5.0F) : 0.0F;
   }

   private void ripple(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, float var5, float var6, float var7, int var8, float var9) {
      float var10 = this.clock - var2.tapAt;
      if (!(var10 < 0.0F) && !(var10 >= 0.5F)) {
         float var11 = var10 / 0.5F;
         float var12 = var9 * dev.uwuclient.ex.s.CUBIC_OUT.apply(var11);
         int var13 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var8, -1, 0.45F), var8, clamp(var2.on.value()));
         var1.roundRectOutline(
            var3 - var12,
            var4 - var12,
            var5 + var12 * 2.0F,
            var6 + var12 * 2.0F,
            var7 + var12 * 0.85F,
            1.0F,
            dev.uwuclient.er.v.withAlpha(var13, 0.55F * (1.0F - var11) * (1.0F - var11))
         );
      }
   }

   private void flipRing(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, float var5, float var6) {
      float var7 = this.clock - var2.flipAt;
      if (var2.lit && !(var7 < 0.0F) && !(var7 >= 0.7F)) {
         float var8 = var7 / 0.7F;
         var1.ring(
            var3,
            var4,
            var5 + var6 * dev.uwuclient.ex.s.CUBIC_OUT.apply(var8),
            0.9F,
            dev.uwuclient.er.v.withAlpha(this.accent.argb(), 0.65F * (1.0F - var8) * (1.0F - var8))
         );
      }
   }

   private void wash(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = this.clock - var2.flipAt;
      if (var2.lit && var2.wanted && !(var8 < 0.0F) && !(var8 >= 1.1F) && !(var6 <= 0.5F)) {
         int var9 = this.accent.argb();
         float var10 = Math.min(1.0F, var8 / 0.12F) * (1.0F - clamp((var8 - 0.3F) / 0.8F));
         if (var10 > 0.003F) {
            var1.roundRect(var3, var4, var5, var6, var7, dev.uwuclient.er.v.withAlpha(var9, 0.14F * var10));
         }

         if (var8 < 0.75F) {
            float var11 = clamp((var8 - 0.04F) / 0.7F);
            float var12 = var3 - 16.0F + (var5 + 32.0F) * dev.uwuclient.ex.s.SINE_IN_OUT.apply(var11);
            var1.pushClip(var3, var4, var5, var6, var7);
            var1.push();
            var1.translate(var12, var4 + var6 / 2.0F);
            var1.rotate(0.38F);
            var1.glow(-5.0F, -var6, 10.0F, var6 * 2.0F, 5.0F, 12.0F, dev.uwuclient.er.v.withAlpha(-1, 0.13F * (float)Math.sin(Math.PI * var11)));
            var1.pop();
            var1.popClip();
         }
      }
   }

   private void strike(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, float var5) {
      float var6 = clamp(var2.gone.value());
      if (!(var6 <= 0.005F) && var2.removed()) {
         float var7 = dev.uwuclient.ex.s.STANDARD.apply(clamp((this.clock - var2.removedAt) / 0.28F));
         var1.pushAlpha(var6);
         var1.line(
            var3 - 1.0F, var4 + 0.3F, var3 - 1.0F + (var5 + 2.0F) * var7, var4 + 0.3F, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_2, 0.85F)
         );
         var1.popAlpha();
      }
   }

   private void cross(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, float var5) {
      var2.xx = var3;
      var2.xy = var4;
      float var6 = clamp(var2.crossHover.value());
      float var7 = 0.55F + 0.45F * POP.apply(clamp(var5));
      var1.push();
      var1.scaleAround(var7 * (1.0F + 0.08F * var6), var3, var4);
      var1.pushAlpha(clamp(var5));
      var1.shadow(var3 - 4.4F, var4 - 4.4F, 8.8F, 8.8F, 4.4F, 4.0F, 0.0F, 0.0F, 0.6F, 1426063360);
      var1.circle(
         var3, var4, 4.4F, dev.uwuclient.er.v.lerp(B0.m32(-14476234), dev.uwuclient.er.v.lerp(B0.m32(-14476234), dev.uwuclient.e7.w.PINK, 0.35F), var6)
      );
      var1.ring(var3, var4, 3.9F, 1.0F, dev.uwuclient.er.v.lerp(654311423, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.7F), var6));
      var1.icon(
         "x",
         var3,
         var4,
         5.94F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.TEXT, 0.45F), var6)
      );
      var1.popAlpha();
      var1.pop();
   }

   private void cap(dev.uwuclient.er.w var1, m.b var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = clamp(var2.on.value());
      float var9 = clamp(var2.press.value());
      float var10 = clamp(var2.hover.value());
      int var11 = this.accent.argb();
      float var12 = 1.6F;
      float var13 = var12 * var9;
      float var14 = var6 - var12;
      float var15 = var4 + var13;
      var7 = Math.min(var7, var14 / 2.0F);
      float var16 = this.pop(var2);
      var1.push();
      if (var16 != 1.0F) {
         var1.scaleAround(var16, var3 + var5 / 2.0F, var4 + var6 / 2.0F);
      }

      this.ripple(var1, var2, var3, var15, var5, var14, var7, var11, 5.5F);
      var1.shadow(var3, var4 + var12, var5, var14, var7, 3.0F, 0.0F, 0.0F, 0.8F * (1.0F - var9 * 0.5F), dev.uwuclient.er.v.withAlpha(-16777216, 0.32F));
      var1.roundRect(var3, var4 + var12, var5, var14, var7, dev.uwuclient.er.v.lerp(B0.m32(-15593954), dev.uwuclient.er.v.shade(var11, -0.5F), var8));
      if (var8 > 0.01F) {
         var1.glow(var3, var4 + var12 * 0.5F, var5, var14, var7, 5.0F + 3.0F * var9, dev.uwuclient.er.v.withAlpha(var11, (0.28F + 0.24F * var9) * var8));
      }

      int var17 = dev.uwuclient.er.v.lerp(B0.m32(-13884094), dev.uwuclient.er.v.lerp(var11, -1, 0.1F), var8);
      int var18 = dev.uwuclient.er.v.lerp(
         B0.m32(-14673357), dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.shade(var11, -0.12F), dev.uwuclient.e7.w.MAGENTA, 0.35F), var8
      );
      var1.roundRectGradient(var3, var15, var5, var14, var7, 90.0F, var17, var18);
      var1.roundRectCorners(var3, var15, var5, var14, var7, 654311423, 385875967, 16777215, 16777215);
      var1.roundRectOutline(var3, var15, var5, var14, var7, 1.0F, dev.uwuclient.er.v.withAlpha(-1, 0.1F + 0.18F * Math.max(var10, var8 * 0.55F)));
      int var19 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var10), -1, var8);
      legend(var1, var2.label, var3 + var5 / 2.0F, var15 + var14 / 2.0F, 6.2F, var19, dev.uwuclient.er.o.y.BOLD);
      var1.pop();
   }

   private static float legendWidth(dev.uwuclient.a.i.c var0, float var1, dev.uwuclient.er.o.q var2) {
      if (var0.icon() != null) {
         return var1 * 1.2F;
      } else {
         float var3 = var2.width(var0.text(), var1);
         if (!var0.mark().isEmpty()) {
            var3 += dev.uwuclient.er.o.y.SEMIBOLD.width(var0.mark(), var1 * 0.72F) + var1 * 0.3F;
         }

         return var3;
      }
   }

   private static void legend(dev.uwuclient.er.w var0, dev.uwuclient.a.i.c var1, float var2, float var3, float var4, int var5, dev.uwuclient.er.o.q var6) {
      if (var1.icon() != null) {
         var0.icon(var1.icon(), var2, var3, var4 * 1.2F, var5);
      } else {
         float var7 = var2 - legendWidth(var1, var4, var6) / 2.0F;
         if (!var1.mark().isEmpty()) {
            var7 += var0.text(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var1.mark(),
                  var7,
                  var3 + 0.2F,
                  var4 * 0.72F,
                  dev.uwuclient.er.v.fade(var5, 0.62F),
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               )
               + var4 * 0.3F;
         }

         var0.text(var6, var1.text(), var7, var3 + 0.2F, var4, var5, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      }
   }

   private void legendText(dev.uwuclient.er.w var1, dev.uwuclient.a.i.c var2, float var3, float var4, float var5, int var6, dev.uwuclient.er.o.q var7) {
      if (var2.icon() != null) {
         this.icon(var1, var2.icon(), var3, var4, var5 * 1.2F, var6);
      } else {
         float var8 = var3 - legendWidth(var2, var5, var7) / 2.0F;
         if (!var2.mark().isEmpty()) {
            var8 += this.text(
                  var1,
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var2.mark(),
                  var8,
                  var4 + 0.2F,
                  var5 * 0.72F,
                  dev.uwuclient.er.v.fade(var6, 0.62F),
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               )
               + var5 * 0.3F;
         }

         this.text(var1, var7, var2.text(), var8, var4 + 0.2F, var5, var6, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      }
   }

   private static float shadowed(
      dev.uwuclient.er.w var0, dev.uwuclient.er.o.q var1, String var2, float var3, float var4, float var5, int var6, dev.uwuclient.er.o.b var7
   ) {
      var0.textGlow(
         var1,
         var2,
         var3,
         var4 + var5 * 0.07F,
         var5,
         dev.uwuclient.er.v.withAlpha(-16777216, 0.75F * dev.uwuclient.er.v.alpha(var6) / 255.0F),
         var7,
         dev.uwuclient.er.o.z.MIDDLE,
         0.0F,
         0.6F,
         1.6F
      );
      return var0.text(var1, var2, var3, var4, var5, var6, var7, dev.uwuclient.er.o.z.MIDDLE);
   }

   private static void shadowedLegend(dev.uwuclient.er.w var0, dev.uwuclient.a.i.c var1, float var2, float var3, float var4, int var5) {
      if (var1.icon() != null) {
         var0.softCircle(var2, var3, var4 * 0.4F, var4, 1426063360);
         var0.icon(var1.icon(), var2, var3, var4 * 1.2F, var5);
      } else {
         float var6 = var2 - legendWidth(var1, var4, dev.uwuclient.er.o.y.BOLD) / 2.0F;
         if (!var1.mark().isEmpty()) {
            var6 += shadowed(
                  var0,
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var1.mark(),
                  var6,
                  var3 + 0.2F,
                  var4 * 0.72F,
                  dev.uwuclient.er.v.fade(var5, 0.62F),
                  dev.uwuclient.er.o.b.LEFT
               )
               + var4 * 0.3F;
         }

         shadowed(var0, dev.uwuclient.er.o.y.BOLD, var1.text(), var6, var3 + 0.2F, var4, var5, dev.uwuclient.er.o.b.LEFT);
      }
   }

   private static float clamp(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private boolean drawnLately(m.b var1) {
      return var1.drawnFrame >= this.stepped - 1L;
   }

   private m.b lineAt(float var1, float var2) {
      for (m.b var4 : this.order) {
         if (var4.binding != null
            && var4.wanted
            && var4.appear > 0.5F
            && this.drawnLately(var4)
            && var1 >= var4.hx
            && var1 <= var4.hx + var4.hw
            && var2 >= var4.hy
            && var2 <= var4.hy + var4.hh) {
            return var4;
         }
      }

      return null;
   }

   private boolean onCross(m.b var1, float var2, float var3) {
      float var4 = var2 - var1.xx;
      float var5 = var3 - var1.xy;
      return clamp(var1.hover.value()) > 0.3F && var4 * var4 + var5 * var5 <= 40.960003F;
   }

   private boolean onUndo(m.b var1, float var2, float var3) {
      return var2 >= var1.ux && var2 <= var1.ux + var1.uw && var3 >= var1.uy && var3 <= var1.uy + var1.uh;
   }

   @Override
   protected boolean pointerDown(float var1, float var2, int var3) {
      if (!this.sample && var3 == 0) {
         m.b var4 = this.lineAt(var1, var2);
         if (var4 == null || var4.binding == null) {
            return false;
         } else if (var4.removed()) {
            if (this.onUndo(var4, var1, var2)) {
               this.undo(var4);
               return true;
            } else {
               return false;
            }
         } else if (this.onCross(var4, var1, var2)) {
            this.remove(var4);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void remove(m.b var1) {
      if (var1.binding != null && var1.binding.removable()) {
         var1.lastKey = var1.key;
         var1.removedAt = this.clock;
         var1.binding.set(-1);
         B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
         this.nextBuild = 0.0F;
      }
   }

   private void undo(m.b var1) {
      if (var1.binding != null && var1.lastKey != -1) {
         var1.binding.set(var1.lastKey);
         var1.removedAt = -1.0F;
         var1.popAt = this.clock;
         B0.m37(dev.uwuclient.or.h.KEY_SET);
         this.nextBuild = 0.0F;
      }
   }

   @Override
   protected String editorHint(float var1, float var2) {
      m.b var3 = this.lineAt(var1, var2);
      if (var3 != null && var3.removed()) {
         return this.onUndo(var3, var1, var2) ? "Bring the key back" : "Key removed  ·  Undo brings it back";
      } else if (var3 != null) {
         return this.onCross(var3, var1, var2) ? "Remove this key" : "The cross removes this key  ·  Drag to move  ·  Right-click for settings";
      } else {
         return this.showingSamples ? "Examples: give a module a key in its settings and it shows here" : null;
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      float var2 = dev.uwuclient.er.t.get().time();
      m var3 = dev.uwuclient.eb.y.byId("keybinds_hud") instanceof m var4 ? var4 : null;
      String var8 = var1[0];
      switch (var8) {
         case "press":
            int var11 = devKey(var1[1]);
            DEV_DOWN.put(var11, var2 + 0.16F);
            dev.uwuclient.eb.y.onKey(var11);
            break;
         case "hold":
            DEV_DOWN.put(devKey(var1[1]), var2 + (var1.length > 2 ? Float.parseFloat(var1[2]) : 0.8F));
            break;
         case "freeze":
            frozen = Boolean.parseBoolean(var1[1]);
            break;
         case "advance":
            stepBy = stepBy + Float.parseFloat(var1[1]);
            break;
         case "point":
         case "click":
            float[] var10 = var3 != null ? var3.devSpot(Integer.parseInt(var1[1]), var1.length > 2 ? var1[2] : "line") : null;
            if (var10 != null) {
               dev.uwuclient.o.a.devPointer(var10[0], var10[1]);
               if (var1[0].equals("click")) {
                  dev.uwuclient.o.a.mouseClicked(var10[0], var10[1], 0);
                  dev.uwuclient.o.a.mouseReleased(var10[0], var10[1]);
               }
            }
            break;
         case "log":
            if (var3 != null) {
               for (m.b var7 : var3.order) {
                  qo.LOGGER
                     .info(
                        "KBHUD {} '{}' {} key={} lit={} on={} removed={} hover={}",
                        new Object[]{
                           var7.id,
                           var7.name,
                           var7.what,
                           var7.label.plain(),
                           var7.lit,
                           String.format(Locale.ROOT, "%.2f", var7.on.value()),
                           var7.removed(),
                           String.format(Locale.ROOT, "%.2f", var7.hover.value())
                        }
                     );
               }

               qo.LOGGER.info("KBHUD box {}x{} at {},{} style={}", new Object[]{var3.boxW, var3.boxH, var3.screenX(), var3.screenY(), var3.styled});
            }
            break;
         default:
            qo.LOGGER.warn("KBHUD unknown dev step {}", var0);
      }
   }

   private float[] devSpot(int var1, String var2) {
      int var3 = 0;

      for (m.b var5 : this.order) {
         if (var5.wanted && var3++ == var1) {
            float var6;
            float var7;
            switch (var2) {
               case "cross":
                  var6 = var5.xx;
                  var7 = var5.xy;
                  break;
               case "undo":
                  var6 = var5.ux + var5.uw / 2.0F;
                  var7 = var5.uy + var5.uh / 2.0F;
                  break;
               default:
                  var6 = var5.hx + var5.hw / 2.0F;
                  var7 = var5.hy + var5.hh / 2.0F;
            }

            float var8 = this.scale();
            return new float[]{this.screenX() + var6 * var8, this.screenY() + var7 * var8};
         }
      }

      return null;
   }

   private static int devKey(String var0) {
      if (var0.length() > 1) {
         try {
            return Integer.parseInt(var0);
         } catch (NumberFormatException var3) {
         }
      }

      try {
         return GLFW.class.getField("GLFW_KEY_" + var0.toUpperCase(Locale.ROOT)).getInt(null);
      } catch (ReflectiveOperationException var2) {
         return -1;
      }
   }

   private static final class b {
      final String id;
      dev.uwuclient.a.w.b binding;
      dev.uwuclient.eb.v module;
      String name = "";
      String what = "";
      String icon = "keyboard";
      boolean toggles;
      boolean shared;
      int key = -1;
      dev.uwuclient.a.i.c label = dev.uwuclient.a.i.of(-1);
      boolean sampleOn;
      float demoDown = -10.0F;
      float demoLit = -10.0F;
      boolean wanted;
      int index;
      float appear;
      float delay;
      boolean placed;
      float layout;
      int place = -1;
      final dev.uwuclient.ex.z shift = new dev.uwuclient.ex.z(0.0F, 300.0F, 34.0F);
      final dev.uwuclient.ex.z gx = new dev.uwuclient.ex.z(0.0F, 300.0F, 34.0F);
      final dev.uwuclient.ex.z gy = new dev.uwuclient.ex.z(0.0F, 300.0F, 34.0F);
      boolean gridPlaced;
      final dev.uwuclient.ex.z on = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z fill = new dev.uwuclient.ex.z(0.0F, 120.0F, 22.0F);
      final dev.uwuclient.ex.z press = new dev.uwuclient.ex.z(0.0F, 700.0F, 38.0F);
      final dev.uwuclient.ex.z capW = new dev.uwuclient.ex.z(0.0F, 320.0F, 32.0F);
      boolean capSized;
      boolean down;
      boolean lit;
      boolean litKnown;
      float tapAt = -10.0F;
      float flipAt = -10.0F;
      float popAt = -10.0F;
      final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z crossHover = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z undoHover = dev.uwuclient.ex.z.smooth(0.0F);
      float removedAt = -1.0F;
      int lastKey = -1;
      final dev.uwuclient.ex.z gone = dev.uwuclient.ex.z.smooth(0.0F);
      float nameW = -1.0F;
      float whatW;
      float keyLegendW;
      float legendW;
      float bigLegendW;
      float smallNameW;
      float pillNameW;
      float pillWhatW;
      float minNameW;
      float minWhatW;
      float minKeyW;
      float undoW;
      float pillUndoW;
      float minUndoW;
      float hx;
      float hy;
      float hw;
      float hh;
      float xx;
      float xy;
      float ux;
      float uy;
      float uw;
      float uh;
      long drawnFrame = -10L;

      b(String var1) {
         this.id = var1;
      }

      float y() {
         return this.layout + this.shift.value();
      }

      boolean removed() {
         return this.removedAt >= 0.0F;
      }

      String caption() {
         return this.shared && !this.what.isEmpty() ? this.what : this.name;
      }
   }

   private record x(String id, int key, boolean toggles, boolean on) {
   }
}