package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class b extends dev.uwuclient.o.p {
   private static final float ROW = 14.0F;
   private static final float TEXT = 9.5F;
   private static final float PAD = 6.0F;
   private static final float BAR = 2.0F;
   private static final List<String> SAMPLE = List.of("Hand Movement", "Name Tags", "Zoom", "Freelook");
   private final dev.uwuclient.eb.k.y sort = this.mode("sort", "Order", null, "Length", new String[]{"Length", "Alphabetical"});
   private final dev.uwuclient.eb.k.v gradient = this.bool("gradient", "Gradient", "Colour the list with the uwu client gradient", true);
   private final dev.uwuclient.eb.k.v includeHud = this.bool("hud", "HUD elements", "List enabled HUD elements as well", false);
   private final Map<String, b.p> rows = new LinkedHashMap<>();
   private final List<b.p> ordered = new ArrayList<>();
   private boolean reorder = true;
   private int measuredRevision = Integer.MIN_VALUE;
   private String sortedBy = "";
   private final List<String> names = new ArrayList<>();
   private long namesFrame = -1L;
   private boolean namesEditing;
   private boolean namesHud;

   public b() {
      super("active_modules", "Active Modules", "Every module you have switched on, as a list", "list", 1.0, 0.0);
      this.enabledByDefault();
   }

   private List<String> names(dev.uwuclient.o.t var1) {
      long var2 = dev.uwuclient.er.t.get().frame();
      boolean var4 = this.includeHud.enabled();
      if (var2 == this.namesFrame && var1.editing == this.namesEditing && var4 == this.namesHud) {
         return this.names;
      } else {
         this.namesFrame = var2;
         this.namesEditing = var1.editing;
         this.namesHud = var4;
         List var5 = this.names;
         var5.clear();

         for (dev.uwuclient.eb.v var7 : dev.uwuclient.eb.y.all()) {
            if (var7.switchedOn() && var7.enabled() && var7.category() != dev.uwuclient.eb.b.CLIENT && (var7.category() != dev.uwuclient.eb.b.HUD || var4)) {
               var5.add(var7.name());
            }
         }

         if (var5.isEmpty() && var1.editing) {
            var5.addAll(SAMPLE);
         }

         return var5;
      }
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      for (b.p var3 : this.rows.values()) {
         if (var3.presence.value() > 0.01F) {
            return true;
         }
      }

      return !this.names(var1).isEmpty();
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      List<String> var3 = this.names(var1);

      for (b.p var5 : this.rows.values()) {
         var5.wanted = false;
      }

      for (String var12 : var3) {
         b.p var6 = this.rows.get(var12);
         if (var6 == null) {
            var6 = new b.p(var12);
            this.rows.put(var12, var6);
            this.reorder = true;
         }

         var6.wanted = true;
      }

      int var11 = B0.m196();
      String var13 = this.sort.get();
      if (var11 != this.measuredRevision || !var13.equals(this.sortedBy)) {
         this.measuredRevision = var11;
         this.sortedBy = var13;

         for (b.p var7 : this.rows.values()) {
            var7.width = -1.0F;
         }

         this.reorder = true;
      }

      for (b.p var17 : this.rows.values()) {
         var17.presence.target(var17.wanted ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         if (var17.width < 0.0F) {
            var17.width = dev.uwuclient.er.o.y.SEMIBOLD.width(var17.name, 9.5F) + 12.0F + 2.0F + 2.0F;
         }
      }

      if (this.rows.values().removeIf(var0 -> !var0.wanted && var0.presence.value() <= 0.01F)) {
         this.reorder = true;
      }

      if (this.reorder) {
         this.reorder = false;
         this.ordered.clear();
         this.ordered.addAll(this.rows.values());
         if (this.sort.is("Length")) {
            this.ordered.sort(Comparator.<b.p>comparingDouble(var0 -> -var0.width).thenComparing(var0 -> var0.name));
         } else {
            this.ordered.sort(Comparator.comparing(var0 -> B0.m50(var0.name)));
         }
      }

      float var16 = 0.0F;
      float var18 = 40.0F;

      for (b.p var9 : this.ordered) {
         if (!var9.placed) {
            var9.y.snap(var16);
            var9.placed = true;
         }

         var9.y.target(var16).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         var16 += 14.0F * Math.max(0.0F, Math.min(1.0F, var9.presence.value()));
         var18 = Math.max(var18, var9.width);
      }

      var2[0] = var18;
      var2[1] = Math.max(14.0F, var16);
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      boolean var3 = this.rightSide(var2);
      float var4 = this.contentWidth();
      int var5 = this.ordered.size();

      for (int var6 = 0; var6 < var5; var6++) {
         b.p var7 = this.ordered.get(var6);
         float var8 = Math.max(0.0F, Math.min(1.0F, var7.presence.value()));
         if (!(var8 <= 0.01F)) {
            float var9 = var7.width;
            float var10 = (1.0F - var8) * (var9 * 0.6F + 10.0F) * (var3 ? 1 : -1);
            float var11 = (var3 ? var4 - var9 : 0.0F) + var10;
            float var12 = var7.y.value();
            int var13 = this.gradient.enabled()
               ? dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.PURPLE, dev.uwuclient.e7.w.INDIGO, var5 <= 1 ? 0.0F : (float)var6 / (var5 - 1))
               : dev.uwuclient.e7.w.TEXT;
            var1.pushAlpha(var8);
            float var14 = 4.0F;
            if (var3) {
               this.panel(var1, var11, var12, var9, 14.0F, var14);
               var1.roundRect(var11 + var9 - 2.0F - 1.0F, var12 + 3.0F, 2.0F, 8.0F, 1.0F, var13);
               this.text(
                  var1,
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var7.name,
                  var11 + var9 - 2.0F - 1.0F - 6.0F,
                  var12 + 7.0F,
                  9.5F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.RIGHT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            } else {
               this.panel(var1, var11, var12, var9, 14.0F, var14);
               var1.roundRect(var11 + 1.0F, var12 + 3.0F, 2.0F, 8.0F, 1.0F, var13);
               this.text(
                  var1,
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var7.name,
                  var11 + 1.0F + 2.0F + 6.0F,
                  var12 + 7.0F,
                  9.5F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }

            var1.popAlpha();
         }
      }
   }

   private static final class p {
      final String name;
      final dev.uwuclient.ex.z presence = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z y = new dev.uwuclient.ex.z(0.0F, 260.0F, 32.0F);
      boolean wanted;
      boolean placed;
      float width = -1.0F;

      p(String var1) {
         this.name = var1;
      }
   }
}