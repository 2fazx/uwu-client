package dev.uwuclient.o.i;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_156;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2561;

public final class f extends dev.uwuclient.o.p {
   private static final float PAD = 7.0F;
   private static final float ROW = 13.0F;
   private static final float VALUE = 9.5F;
   private static final float LABEL = 9.0F;
   private final dev.uwuclient.eb.k.y layout = this.mode("layout", "Layout", null, "Stacked", new String[]{"Stacked", "Single line"});
   private final dev.uwuclient.eb.k.y precision = this.mode("precision", "Precision", null, "Blocks", new String[]{"Blocks", "Decimals"});
   private final dev.uwuclient.eb.k.v facing = this.bool("facing", "Facing", "The direction you are looking, like North (-Z)", true);
   private final dev.uwuclient.eb.k.v biome = this.bool("biome", "Biome", null, false);
   private final dev.uwuclient.eb.k.v other = this.bool("other", "Other dimension", "Matching Overworld or Nether position", false);
   private final List<String[]> lines = new ArrayList<>();
   private class_2338 biomeAt;
   private class_1937 biomeLevel;
   private String biomeName = "";

   public f() {
      super("coordinates", "Coordinates", "Where you are, always in view", "navigation", 0.0, 0.0);
      this.enabledByDefault();
   }

   private String number(double var1) {
      return this.precision.is("Blocks") ? Integer.toString((int)Math.floor(var1)) : String.format(Locale.ROOT, "%.1f", var1);
   }

   private void collect(dev.uwuclient.o.t var1) {
      this.lines.clear();
      double var2 = 128.5;
      double var4 = 72.0;
      double var6 = -340.3;
      float var8 = 180.0F;
      String var9 = "Cherry Grove";
      boolean var10 = false;
      if (var1.live()) {
         var2 = var1.player.method_23317();
         var4 = var1.player.method_23318();
         var6 = var1.player.method_23321();
         var8 = var1.player.method_5705(var1.partialTick);
         var10 = var1.level.method_27983() == class_1937.field_25180;
         if (this.biome.enabled()) {
            class_2338 var11 = var1.player.method_24515();
            if (!var11.equals(this.biomeAt) || var1.level != this.biomeLevel) {
               this.biomeAt = var11;
               this.biomeLevel = var1.level;
               this.biomeName = var1.level
                  .method_23753(var11)
                  .method_40230()
                  .map(var0 -> class_2561.method_43471(class_156.method_646("biome", var0.method_29177())).getString())
                  .orElse("Unknown");
            }

            var9 = this.biomeName;
         }
      }

      this.lines.add(new String[]{"X", this.number(var2)});
      this.lines.add(new String[]{"Y", this.number(var4)});
      this.lines.add(new String[]{"Z", this.number(var6)});
      if (this.facing.enabled()) {
         this.lines.add(new String[]{"@compass", facing(var8)});
      }

      if (this.biome.enabled()) {
         this.lines.add(new String[]{"@trees", var9});
      }

      if (this.other.enabled()) {
         double var13 = var10 ? 8.0 : 0.125;
         this.lines.add(new String[]{"@globe", (var10 ? "Overworld  " : "Nether  ") + this.number(var2 * var13) + ", " + this.number(var6 * var13)});
      }
   }

   private static String facing(float var0) {
      float var1 = (var0 % 360.0F + 360.0F) % 360.0F;
      int var2 = Math.round(var1 / 90.0F) % 4;

      return switch (var2) {
         case 0 -> "South  +Z";
         case 1 -> "West  -X";
         case 2 -> "North  -Z";
         default -> "East  +X";
      };
   }

   private boolean singleLine() {
      return this.layout.is("Single line");
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected float cornerRadius() {
      return this.singleLine() ? 10.0F : 7.0F;
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.collect(var1);
      if (this.singleLine()) {
         float var7 = 7.0F;

         for (int var9 = 0; var9 < 3; var9++) {
            var7 += dev.uwuclient.er.o.y.SEMIBOLD.width(this.lines.get(var9)[0], 9.0F)
               + 4.0F
               + dev.uwuclient.er.o.y.MEDIUM.width(q.stable(this.lines.get(var9)[1]), 9.5F);
            var7 += var9 < 2 ? 9.0F : 0.0F;
         }

         var2[0] = var7 + 7.0F;
         var2[1] = 20.0F;
      } else {
         float var3 = 60.0F;

         for (String[] var5 : this.lines) {
            float var6 = var5[0].startsWith("@") ? 14.0F : dev.uwuclient.er.o.y.SEMIBOLD.width(var5[0], 9.0F) + 6.0F;
            var3 = Math.max(var3, var6 + dev.uwuclient.er.o.y.MEDIUM.width(q.stable(var5[1]), 9.5F));
         }

         var2[0] = 7.0F + var3 + 7.0F;
         var2[1] = 5.0F + this.lines.size() * 13.0F + 5.0F;
      }
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      float var3 = this.contentWidth();
      float var4 = this.contentHeight();
      this.panel(var1, 0.0F, 0.0F, var3, var4, this.cornerRadius());
      if (this.singleLine()) {
         float var8 = 7.0F;

         for (int var10 = 0; var10 < 3; var10++) {
            var8 += this.text(
                  var1,
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  this.lines.get(var10)[0],
                  var8,
                  10.0F,
                  9.0F,
                  accent(),
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               )
               + 4.0F;
            this.text(
               var1,
               dev.uwuclient.er.o.y.MEDIUM,
               this.lines.get(var10)[1],
               var8,
               10.0F,
               9.5F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var8 += dev.uwuclient.er.o.y.MEDIUM.width(q.stable(this.lines.get(var10)[1]), 9.5F);
            if (var10 < 2) {
               var1.circle(var8 + 4.5F, 10.0F, 0.9F, dev.uwuclient.e7.w.TEXT_3);
               var8 += 9.0F;
            }
         }
      } else {
         float var5 = 11.5F;

         for (int var6 = 0; var6 < this.lines.size(); var6++) {
            String[] var7 = this.lines.get(var6);
            if (var6 == 3) {
               var1.rect(7.0F, var5 - 6.5F - 0.5F, var3 - 14.0F, 1.0F, 318767103);
            }

            if (var7[0].startsWith("@")) {
               this.icon(var1, var7[0].substring(1), 11.5F, var5, 9.0F, accent());
               this.text(
                  var1,
                  dev.uwuclient.er.o.y.MEDIUM,
                  var7[1],
                  21.0F,
                  var5,
                  9.0F,
                  dev.uwuclient.e7.w.TEXT_2,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            } else {
               this.text(var1, dev.uwuclient.er.o.y.SEMIBOLD, var7[0], 7.0F, var5, 9.0F, accent(), dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
               this.text(
                  var1,
                  dev.uwuclient.er.o.y.MEDIUM,
                  var7[1],
                  19.0F,
                  var5,
                  9.5F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }

            var5 += 13.0F;
         }
      }
   }
}
