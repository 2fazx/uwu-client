package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_329;
import net.minecraft.class_4081;
import net.minecraft.class_6880;

public final class n extends dev.uwuclient.o.p {
   private static final float PAD = 6.0F;
   private static final float ROW = 21.0F;
   private static final float ICON = 13.0F;
   private static final String[] ROMAN = new String[]{"", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
   private final dev.uwuclient.eb.k.v hideVanilla = this.bool("hide_vanilla", "Hide vanilla icons", "Remove the effect icons in the top right corner", true);
   private final dev.uwuclient.eb.k.v names = this.bool("names", "Names", "Effect names next to the icons", true);
   private final List<n.d> entries = new ArrayList<>();
   private final Object2IntOpenHashMap<class_6880<class_1291>> longest = new Object2IntOpenHashMap();

   public n() {
      super("potion_effects", "Potion Effects", "Active effects and their timers", "flask-conical", 1.0, 0.0);
      this.enabledByDefault();
   }

   public boolean hidesVanillaIcons() {
      return this.enabled() && this.hideVanilla.enabled();
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected void renderMiniature(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.render(var1, var2);

      for (int var3 = 0; var3 < this.entries.size(); var3++) {
         int var4 = ((class_1291)this.entries.get(var3).effect().comp_349()).method_5556() | 0xFF000000;
         float var5 = 12.5F;
         float var6 = 6.0F + var3 * 21.0F + 6.5F;
         var1.glowCircle(var5, var6, 2.6000001F, 6.5F, dev.uwuclient.er.v.withAlpha(var4, 0.35F));
         var1.circle(var5, var6, 4.6800003F, dev.uwuclient.er.v.lerp(var4, -1, 0.15F));
      }
   }

   private void collect(dev.uwuclient.o.t var1) {
      this.entries.clear();
      if (var1.live()) {
         ArrayList<class_1293> var2 = new ArrayList(var1.player.method_6026());
         var2.sort(Comparator.comparingInt(class_1293::method_5584).reversed());

         for (class_1293 var4 : var2) {
            class_6880 var5 = var4.method_5579();
            int var6 = var4.method_5584();
            int var7 = Math.max(var6, this.longest.getInt(var5));
            this.longest.put(var5, var7);
            this.entries
               .add(
                  new n.d(
                     var5,
                     name(var4),
                     var6,
                     var4.method_48559(),
                     ((class_1291)var5.comp_349()).method_18792() == class_4081.field_18272,
                     var7 <= 0 ? 1.0F : (float)var6 / var7
                  )
               );
         }

         this.longest.keySet().removeIf(var1x -> var2.stream().noneMatch(var1xx -> var1xx.method_5579().equals(var1x)));
      }

      if (this.entries.isEmpty() && var1.editing) {
         this.entries.add(new n.d(class_1294.field_5904, B0.m50("Speed II"), 1920, false, false, 0.7F));
         this.entries.add(new n.d(class_1294.field_5925, B0.m50("Night Vision"), 3600, false, false, 0.95F));
         this.entries.add(new n.d(class_1294.field_5899, B0.m50("Poison"), 180, false, true, 0.2F));
      }
   }

   private static String name(class_1293 var0) {
      String var1 = ((class_1291)var0.method_5579().comp_349()).method_5560().getString();
      int var2 = var0.method_5578();
      return var2 > 0 && var2 < ROMAN.length ? var1 + " " + ROMAN[var2] : var1;
   }

   private static String time(n.d var0) {
      if (var0.infinite()) {
         return "∞";
      } else {
         int var1 = var0.duration() / 20;
         return String.format(Locale.ROOT, "%d:%02d", var1 / 60, var1 % 60);
      }
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      this.collect(var1);
      return !this.entries.isEmpty();
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.collect(var1);
      float var3 = 0.0F;

      for (n.d var5 : this.entries) {
         float var6 = 19.0F + dev.uwuclient.er.o.y.SEMIBOLD.width(q.stable(time(var5)), 8.5F);
         if (this.names.enabled()) {
            var6 += dev.uwuclient.er.o.y.MEDIUM.width(var5.name(), 9.0F) + 10.0F;
         }

         var3 = Math.max(var3, var6);
      }

      var2[0] = 12.0F + Math.max(var3, 40.0F);
      var2[1] = 12.0F + Math.max(1, this.entries.size()) * 21.0F - 4.0F;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      float var3 = this.contentWidth();
      this.panel(var1, var3, this.contentHeight());

      for (int var4 = 0; var4 < this.entries.size(); var4++) {
         n.d var5 = this.entries.get(var4);
         float var6 = 6.0F + var4 * 21.0F;
         float var7 = var6 + 6.5F + 0.5F;
         boolean var8 = !var5.infinite() && var5.duration() < 200;
         float var9 = var8 ? 0.55F + 0.45F * (float)Math.abs(Math.cos(var2.time * 3.2)) : 1.0F;
         var1.pushAlpha(var9);
         float var10 = 25.0F;
         if (this.names.enabled()) {
            B0.m35();
            this.text(
               var1,
               dev.uwuclient.er.o.y.MEDIUM,
               var5.name(),
               var10,
               var7,
               9.0F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
         }

         this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            time(var5),
            var3 - 6.0F,
            var7,
            8.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
         float var11 = var6 + 13.0F + 2.5F;
         float var12 = var3 - 12.0F - 13.0F - 6.0F;
         var1.roundRect(var10, var11, var12, 1.5F, 0.75F, 654311423);
         int var13 = var5.harmful() ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.INDIGO;
         int var14 = var5.harmful() ? -30116 : dev.uwuclient.e7.w.MAGENTA;
         var1.roundRectGradient(var10, var11, Math.max(1.5F, var12 * Math.max(0.0F, Math.min(1.0F, var5.fraction()))), 1.5F, 0.75F, 0.0F, var13, var14);
      }
   }

   @Override
   protected void renderVanilla(dev.uwuclient.o.s var1, dev.uwuclient.o.t var2) {
      for (int var3 = 0; var3 < this.entries.size(); var3++) {
         n.d var4 = this.entries.get(var3);
         boolean var5 = !var4.infinite() && var4.duration() < 200;
         float var6 = var5 ? 0.55F + 0.45F * (float)Math.abs(Math.cos(var2.time * 3.2)) : 1.0F;
         var1.sprite(class_329.method_71644(var4.effect()), 6.0F, 6.0F + var3 * 21.0F, 13.0F, var6);
      }
   }

   private record d(class_6880<class_1291> effect, String name, int duration, boolean infinite, boolean harmful, float fraction) {
   }
}