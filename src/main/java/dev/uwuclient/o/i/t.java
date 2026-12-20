package dev.uwuclient.o.i;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3489;
import net.minecraft.class_9334;

public final class t extends dev.uwuclient.o.p {
   private static final float ITEM = 13.0F;
   private static final float PAD = 5.0F;
   private static final float ROW = 17.0F;
   private static final float TEXT = 8.5F;
   private static final class_1304[] ARMOR = new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166};
   private static final int HIGH = -7670328;
   private static final int MID = -11654;
   private static final int LOW = -41852;
   private final dev.uwuclient.eb.k.y layout = this.mode("layout", "Layout", null, "Vertical", new String[]{"Vertical", "Horizontal"});
   private final dev.uwuclient.eb.k.y durability = this.mode("durability", "Durability", null, "Value", new String[]{"Value", "Percent", "Bar only"});
   private final dev.uwuclient.eb.k.v held = this.bool("held", "Held items", "Main and off hand as well", true);
   private final List<class_1799> items = new ArrayList<>();
   private List<class_1799> preview;

   public t() {
      super("armor_status", "Armor Status", "Durability of everything you wear", "shield-half", 1.0, 0.72);
      this.enabledByDefault();
   }

   private List<class_1799> preview() {
      if (this.preview == null) {
         this.preview = List.of(
            new class_1799(class_1802.field_8805),
            new class_1799(class_1802.field_8058),
            new class_1799(class_1802.field_8348),
            new class_1799(class_1802.field_8285),
            new class_1799(class_1802.field_22022)
         );

         for (int var1 = 0; var1 < this.preview.size(); var1++) {
            class_1799 var2 = this.preview.get(var1);
            var2.method_7974((int)(var2.method_7936() * (0.1F + 0.2F * var1)));
         }
      }

      return this.preview;
   }

   private void collect(dev.uwuclient.o.t var1) {
      this.items.clear();
      if (!var1.live()) {
         if (var1.editing) {
            this.items.addAll(this.preview());
         }
      } else {
         for (class_1304 var5 : ARMOR) {
            class_1799 var6 = var1.player.method_6118(var5);
            if (!var6.method_7960()) {
               this.items.add(var6);
            }
         }

         if (this.held.enabled()) {
            for (class_1799 var10 : new class_1799[]{var1.player.method_6047(), var1.player.method_6079()}) {
               if (!var10.method_7960()) {
                  this.items.add(var10);
               }
            }
         }

         if (this.items.isEmpty() && var1.editing) {
            this.items.addAll(this.preview());
         }
      }
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      this.collect(var1);
      return !this.items.isEmpty();
   }

   private boolean horizontal() {
      return this.layout.is("Horizontal");
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected void renderMiniature(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.render(var1, var2);

      for (int var3 = 0; var3 < this.items.size(); var3++) {
         float[] var4 = this.cell(var3);
         class_1799 var5 = this.items.get(var3);
         var1.roundRect(var4[0] + 0.5F, var4[1] + 0.5F, 12.0F, 12.0F, 3.0F, 536870911);
         var1.icon(icon(var5), var4[0] + 6.5F, var4[1] + 6.5F, 8.06F, dev.uwuclient.e7.w.TEXT_2);
      }
   }

   private static String icon(class_1799 var0) {
      class_10192 var1 = (class_10192)var0.method_58694(class_9334.field_54196);
      if (var1 != null) {
         return switch (var1.comp_3174()) {
            case field_6169 -> "hard-hat";
            case field_6174 -> "shirt";
            case field_6166 -> "footprints";
            default -> "shield-half";
         };
      } else {
         return var0.method_31573(class_3489.field_42611) ? "sword" : (var0.method_31573(class_3489.field_42612) ? "axe" : "box");
      }
   }

   private String label(class_1799 var1) {
      if (!var1.method_7963()) {
         return var1.method_7947() > 1 ? Integer.toString(var1.method_7947()) : "";
      } else {
         int var2 = var1.method_7936() - var1.method_7919();
         String var3 = this.durability.get();

         return switch (var3) {
            case "Percent" -> Math.round(100.0F * var2 / var1.method_7936()) + "%";
            case "Bar only" -> "";
            default -> Integer.toString(var2);
         };
      }
   }

   private float cellWidth() {
      return this.durability.is("Bar only") ? 23.0F : 19.0F + dev.uwuclient.er.o.y.SEMIBOLD.width("0000", 8.5F);
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.collect(var1);
      int var3 = Math.max(1, this.items.size());
      if (this.horizontal()) {
         var2[0] = 10.0F + var3 * this.cellWidth() + (var3 - 1) * 4;
         var2[1] = 23.0F;
      } else {
         var2[0] = 10.0F + this.cellWidth();
         var2[1] = 10.0F + var3 * 17.0F - 2.0F;
      }
   }

   private float[] cell(int var1) {
      return this.horizontal() ? new float[]{5.0F + var1 * (this.cellWidth() + 4.0F), 3.0F} : new float[]{5.0F, 5.0F + var1 * 17.0F - 1.0F};
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.panel(var1, this.contentWidth(), this.contentHeight());

      for (int var3 = 0; var3 < this.items.size(); var3++) {
         class_1799 var4 = this.items.get(var3);
         float[] var5 = this.cell(var3);
         float var6 = var5[0];
         float var7 = var5[1];
         String var8 = this.label(var4);
         if (!var8.isEmpty()) {
            this.text(
               var1,
               dev.uwuclient.er.o.y.SEMIBOLD,
               var8,
               var6 + 13.0F + 5.0F,
               var7 + 8.5F - 1.0F,
               8.5F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         if (var4.method_7963()) {
            float var9 = 1.0F - (float)var4.method_7919() / var4.method_7936();
            int var10 = var9 > 0.5F ? dev.uwuclient.er.v.lerp(-11654, -7670328, (var9 - 0.5F) * 2.0F) : dev.uwuclient.er.v.lerp(-41852, -11654, var9 * 2.0F);
            float var11 = this.durability.is("Bar only") ? 19.0F : 13.0F;
            float var12 = var7 + 13.0F + 1.5F;
            var1.roundRect(var6, var12, var11, 1.6F, 0.8F, 872415231);
            var1.roundRect(var6, var12, Math.max(1.6F, var11 * var9), 1.6F, 0.8F, var10);
         }
      }
   }

   @Override
   protected void renderVanilla(dev.uwuclient.o.s var1, dev.uwuclient.o.t var2) {
      for (int var3 = 0; var3 < this.items.size(); var3++) {
         float[] var4 = this.cell(var3);
         var1.item(this.items.get(var3), var4[0], var4[1], 13.0F);
      }
   }
}
