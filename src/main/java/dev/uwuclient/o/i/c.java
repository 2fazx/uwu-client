package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1562;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_11224;
import net.minecraft.class_124;
import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4061;
import net.minecraft.class_5251;
import net.minecraft.class_746;
import net.minecraft.class_9779;
import org.apache.commons.lang3.tuple.Pair;

public final class c extends dev.uwuclient.o.p {
   private static final float VANILLA_HEIGHT = 22.0F;
   private static final float PAD = 3.0F;
   private static final float CELL = 18.0F;
   private static final float GAP = 2.0F;
   private static final float BAR_W = 184.0F;
   private static final float BAR_H = 24.0F;
   private static final float BAR_R = 7.0F;
   private static final float CELL_R = 4.5F;
   private static final float ITEM = 16.0F;
   private static final float SIDE = 24.0F;
   private static final float SIDE_GAP = 4.0F;
   private static final float XP_H = 3.0F;
   private static final float XP_GAP = 2.5F;
   private static final int HIGH = -7670328;
   private static final int MID = -11654;
   private static final int LOW = -41852;
   private final dev.uwuclient.eb.k.y selection = this.mode(
      "selection", "Selection", "How the selected slot is marked", "Glow", new String[]{"Glow", "Outline", "Underline"}
   );
   private final dev.uwuclient.eb.k.v numbers = this.bool("numbers", "Slot numbers", "A small 1 to 9 in the corner of every slot", false);
   private final dev.uwuclient.eb.k.v itemName = this.bool(
      "item_name", "Item name", "The name of the item you switch to, on a glass pill above the hotbar", true
   );
   private final dev.uwuclient.eb.k.v experience = this.bool("experience", "Experience bar", "A slim experience bar and level in the same look", true);
   private final dev.uwuclient.eb.k.v follow = this.bool(
      "follow", "Bars follow the hotbar", "Health, hunger, armour and the action bar stay right above the hotbar wherever you put it", true
   );
   private final dev.uwuclient.eb.k.v animations = this.bool(
      "animations", "Animations", "The selection glides, items pop and pills fade; off: everything jumps straight to its place", true
   );
   private final dev.uwuclient.ex.z lead = new dev.uwuclient.ex.z(0.0F, 700.0F, 52.0F);
   private final dev.uwuclient.ex.z trail = new dev.uwuclient.ex.z(0.0F, 240.0F, 31.0F);
   private final dev.uwuclient.ex.z[] lift = new dev.uwuclient.ex.z[9];
   private final dev.uwuclient.ex.z offhand = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z charge = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z chargeValue = dev.uwuclient.ex.z.snappy(1.0F);
   private final dev.uwuclient.ex.z xp = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z name = dev.uwuclient.ex.z.smooth(0.0F);
   private int selected = -1;
   private int level = -1;
   private float levelFlash;
   private float selectFlash;
   private float nameTimer;
   private class_1799 nameOf = class_1799.field_8037;
   private String nameText = "";
   private int nameColor = -1;
   private boolean nameEditing;
   private class_1799 lastOffhand = class_1799.field_8037;
   private final class_1799[] slots = new class_1799[9];
   private class_1799 offhandStack = class_1799.field_8037;
   private List<class_1799> preview;
   private final float[] followOffset = new float[2];

   public c() {
      super("hotbar", "Hotbar", "Your hotbar as rounded glass, with a selection that flows between the slots", "panel-bottom", 0.5, 1.0);
      this.enabledByDefault();

      for (int var1 = 0; var1 < 9; var1++) {
         this.lift[var1] = new dev.uwuclient.ex.z(0.0F, 320.0F, 17.0F);
         this.slots[var1] = class_1799.field_8037;
      }
   }

   public static void hook() {
      HudElementRegistry.replaceElement(VanillaHudElements.HOTBAR, var0 -> (var1, var2) -> {
         if (!dev.uwuclient.o.q.hotbar.replacesVanilla()) {
            var0.render(var1, var2);
         }
      });

      for (class_2960 var3 : new class_2960[]{
         VanillaHudElements.HEALTH_BAR,
         VanillaHudElements.ARMOR_BAR,
         VanillaHudElements.FOOD_BAR,
         VanillaHudElements.AIR_BAR,
         VanillaHudElements.MOUNT_HEALTH,
         VanillaHudElements.OVERLAY_MESSAGE
      }) {
         HudElementRegistry.replaceElement(var3, var0 -> (var1, var2) -> dev.uwuclient.o.q.hotbar.follow(var1, var2, var0));
      }

      for (class_2960 var7 : new class_2960[]{VanillaHudElements.INFO_BAR, VanillaHudElements.EXPERIENCE_LEVEL}) {
         HudElementRegistry.replaceElement(var7, var0 -> (var1, var2) -> {
            if (!dev.uwuclient.o.q.hotbar.drawsExperience()) {
               dev.uwuclient.o.q.hotbar.follow(var1, var2, var0);
            }
         });
      }

      HudElementRegistry.replaceElement(VanillaHudElements.HELD_ITEM_TOOLTIP, var0 -> (var1, var2) -> {
         if (!dev.uwuclient.o.q.hotbar.drawsItemName()) {
            dev.uwuclient.o.q.hotbar.follow(var1, var2, var0);
         }
      });
   }

   private boolean replacesVanilla() {
      class_746 var1 = class_310.method_1551().field_1724;
      return this.enabled() && var1 != null && !var1.method_7325();
   }

   private void follow(class_332 var1, class_9779 var2, HudElement var3) {
      float[] var4 = this.followOffset(var1);
      if (var4 == null) {
         var3.render(var1, var2);
      } else {
         var1.method_51448().pushMatrix();
         var1.method_51448().translate(var4[0], var4[1]);
         var3.render(var1, var2);
         var1.method_51448().popMatrix();
      }
   }

   private float[] followOffset(class_332 var1) {
      if (this.follow.enabled() && this.replacesVanilla() && this.onScreen()) {
         float var2 = dev.uwuclient.er.t.get().hudToGui();
         float var3 = (this.drawnX() + this.drawnWidth() / 2.0F) * var2;
         float var4 = this.drawnY() * var2;
         this.followOffset[0] = var3 - var1.method_51421() / 2.0F;
         this.followOffset[1] = var4 - (var1.method_51443() - 22.0F);
         return Math.abs(this.followOffset[0]) < 0.01F && Math.abs(this.followOffset[1]) < 0.01F ? null : this.followOffset;
      } else {
         return null;
      }
   }

   private static boolean hidden(dev.uwuclient.eb.k.v var0) {
      return dev.uwuclient.eb.y.HUD_HIDER.enabled() && var0.enabled();
   }

   private boolean drawsExperience() {
      if (this.experience.enabled() && this.replacesVanilla() && this.onScreen()) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1761 != null && var1.field_1761.method_2913()) {
            Pair var2 = ((M1562)var1.field_1705).uwuclient$contextualInfoBar();
            return var2 != null && var2.getValue() instanceof class_11224;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean drawsItemName() {
      return this.itemName.enabled() && this.replacesVanilla() && this.onScreen();
   }

   private static float unit() {
      return 1.0F / Math.max(0.001F, dev.uwuclient.er.t.get().hudToGui());
   }

   @Override
   protected boolean shown() {
      if (this.enabled() && !hidden(dev.uwuclient.eb.y.HUD_HIDER.hotbar)) {
         class_746 var1 = class_310.method_1551().field_1724;
         return var1 == null || !var1.method_7325();
      } else {
         return false;
      }
   }

   @Override
   protected boolean front() {
      return true;
   }

   @Override
   protected float cornerRadius() {
      return 7.0F * unit();
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.collect(var1);
      this.animate(var1);
      float var3 = unit();
      var2[0] = 184.0F * var3;
      var2[1] = 24.0F * var3;
   }

   private List<class_1799> preview() {
      if (this.preview == null) {
         class_1799 var1 = new class_1799(class_1802.field_22022);
         var1.method_7974(var1.method_7936() / 3);
         this.preview = List.of(
            var1,
            new class_1799(class_1802.field_8377),
            new class_1799(class_1802.field_8102),
            new class_1799(class_1802.field_8634, 16),
            new class_1799(class_1802.field_8463, 12),
            new class_1799(class_1802.field_8176, 32),
            new class_1799(class_1802.field_8118, 64),
            new class_1799(class_1802.field_8705),
            new class_1799(class_1802.field_8288),
            new class_1799(class_1802.field_8255)
         );
      }

      return this.preview;
   }

   private void collect(dev.uwuclient.o.t var1) {
      if (var1.live()) {
         for (int var2 = 0; var2 < 9; var2++) {
            this.slots[var2] = var1.player.method_31548().method_5438(var2);
         }

         this.offhandStack = var1.player.method_6079();
      } else {
         List var4 = this.preview();

         for (int var3 = 0; var3 < 9; var3++) {
            this.slots[var3] = (class_1799)var4.get(var3);
         }

         this.offhandStack = (class_1799)var4.get(9);
      }
   }

   private int selectedSlot(dev.uwuclient.o.t var1) {
      return var1.live() ? Math.max(0, Math.min(8, var1.player.method_31548().method_67532())) : 0;
   }

   private void animate(dev.uwuclient.o.t var1) {
      float var2 = var1.dt;
      int var3 = this.selectedSlot(var1);
      if (this.selected < 0) {
         this.lead.snap(var3);
         this.trail.snap(var3);
      } else if (var3 != this.selected) {
         this.selectFlash = 1.0F;
      }

      this.selected = var3;
      this.lead.target(var3).update(var2);
      this.trail.target(var3).update(var2);

      for (int var4 = 0; var4 < 9; var4++) {
         this.lift[var4].target(var4 == var3 ? 1.0F : 0.0F).update(var2);
      }

      this.selectFlash = Math.max(0.0F, this.selectFlash - var2 * 3.2F);
      this.offhand.target(this.offhandStack.method_7960() ? 0.0F : 1.0F).update(var2);
      if (!this.offhandStack.method_7960()) {
         this.lastOffhand = this.offhandStack;
      }

      float var8 = 1.0F;
      boolean var5 = false;
      if (var1.live() && var1.mc.field_1690.method_42565().method_41753() == class_4061.field_18153) {
         var8 = var1.player.method_7261(0.0F);
         var5 = var8 < 1.0F;
      }

      this.charge.target(var5 ? 1.0F : 0.0F).update(var2);
      if (var5) {
         this.chargeValue.snap(var8);
      } else {
         this.chargeValue.target(1.0F).update(var2);
      }

      if (var1.live()) {
         int var6 = var1.player.field_7520;
         float var7 = Math.max(0.0F, Math.min(1.0F, var1.player.field_7510));
         if (this.level >= 0 && var6 > this.level) {
            this.levelFlash = 1.0F;
            this.xp.snap(0.0F);
         } else if (this.level >= 0 && var6 < this.level) {
            this.xp.snap(var7);
         }

         this.level = var6;
         this.xp.target(var7).update(var2);
      } else {
         this.level = 30;
         this.xp.target(0.62F).update(var2);
      }

      this.levelFlash = Math.max(0.0F, this.levelFlash - var2 * 1.3F);
      this.animateName(var1, var2);
      if (!this.animations.enabled()) {
         this.settle();
      }
   }

   private void settle() {
      for (dev.uwuclient.ex.z var4 : new dev.uwuclient.ex.z[]{this.lead, this.trail, this.offhand, this.charge, this.chargeValue, this.xp, this.name}) {
         var4.snap(var4.target());
      }

      for (dev.uwuclient.ex.z var8 : this.lift) {
         var8.snap(var8.target());
      }

      this.selectFlash = 0.0F;
      this.levelFlash = 0.0F;
   }

   private void animateName(dev.uwuclient.o.t var1, float var2) {
      class_1799 var3 = var1.live() ? var1.player.method_31548().method_7391() : class_1799.field_8037;
      if (var1.editing && !var1.live()) {
         var3 = this.slots[0];
      }

      if (var3.method_7960()) {
         this.nameTimer = 0.0F;
      } else if (!this.nameOf.method_7960() && var3.method_31574(this.nameOf.method_7909()) && var3.method_7964().equals(this.nameOf.method_7964())) {
         this.nameTimer = Math.max(0.0F, this.nameTimer - var2);
      } else {
         this.nameTimer = (float)(2.0 * (Double)var1.mc.field_1690.method_48191().method_41753());
         this.nameText = itemName(var3);
         this.nameColor = itemColor(var3);
      }

      this.nameOf = var3;
      this.nameEditing = var1.editing && !var3.method_7960();
      if (this.nameEditing) {
         this.nameText = itemName(var3);
         this.nameColor = itemColor(var3);
      }

      this.name.target(!(this.nameTimer > 0.15F) && !this.nameEditing ? 0.0F : 1.0F).update(var2);
   }

   private static String itemName(class_1799 var0) {
      return dev.uwuclient.i.c.plain(var0.method_7964().getString());
   }

   private static int itemColor(class_1799 var0) {
      class_2561 var1 = var0.method_63015();
      class_5251 var2 = var1.method_10866().method_10973();
      if (var2 != null) {
         int var5 = var2.method_27716();
         return var5 == 16777215 ? dev.uwuclient.e7.w.TEXT : 0xFF000000 | var5;
      } else {
         class_124 var3 = var0.method_7932().method_58413();
         Integer var4 = var3.method_532();
         return var4 != null && var3 != class_124.field_1068 ? 0xFF000000 | var4 : dev.uwuclient.e7.w.TEXT;
      }
   }

   private static float cellX(float var0) {
      return 3.0F + var0 * 20.0F;
   }

   private boolean offhandLeft(dev.uwuclient.o.t var1) {
      return !var1.live() || var1.player.method_6068() == class_1306.field_6183;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      float var3 = unit();
      float var4 = this.contentWidth();
      float var5 = this.contentHeight();
      boolean var6 = this.offhandLeft(var2);
      this.renderExperience(var1, var2, var3, var4);
      this.renderItemName(var1, var2, var3, var4);
      this.renderSide(var1, var2, var3, var4, var5, var6, this.offhand.value(), false);
      this.renderSide(var1, var2, var3, var4, var5, !var6, this.charge.value(), true);
      this.panel(var1, 0.0F, 0.0F, var4, var5, 7.0F * var3);

      for (int var7 = 0; var7 < 9; var7++) {
         float var8 = cellX(var7) * var3;
         float var9 = 3.0F * var3;
         float var10 = 18.0F * var3;
         boolean var11 = this.slots[var7].method_7960();
         var1.roundRect(var8, var9, var10, var10, 4.5F * var3, var11 ? 201326591 : 352321535);
         var1.roundRectCorners(var8, var9, var10, var10, 4.5F * var3, 251658239, 150994943, 16777215, 16777215);
         float var12 = this.popOf(var2, this.slots[var7]);
         if (var12 > 0.0F) {
            var1.glow(var8, var9, var10, var10, 4.5F * var3, 6.0F * var3, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.35F * var12));
            var1.roundRect(var8, var9, var10, var10, 4.5F * var3, dev.uwuclient.er.v.withAlpha(B0.m32(-1453313), 0.16F * var12));
         }
      }

      this.renderSelection(var1, var3);
   }

   private void renderSelection(dev.uwuclient.er.w var1, float var2) {
      float var3 = this.lead.value();
      float var4 = this.trail.value();
      float var5 = cellX(Math.min(var3, var4)) * var2;
      float var6 = (cellX(Math.max(var3, var4)) + 18.0F) * var2;
      float var7 = 3.0F * var2;
      float var8 = 18.0F * var2;
      float var9 = 4.5F * var2;
      float var10 = Math.abs(var3 - var4);
      float var11 = Math.min(0.12F, var10 * 0.08F) * var8;
      float var12 = var7 + var11 / 2.0F;
      float var13 = var8 - var11;
      float var14 = this.selectFlash;
      String var15 = this.selection.get();
      switch (var15) {
         case "Outline":
            var1.roundRect(var5, var12, var6 - var5, var13, var9, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.14F + 0.1F * var14));
            var1.glow(var5, var12, var6 - var5, var13, var9, 5.0F * var2, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.25F + 0.2F * var14));
            var1.roundRectOutlineGradient(
               var5,
               var12,
               var6 - var5,
               var13,
               var9,
               Math.max(1.0F, 0.9F * var2),
               0.0F,
               dev.uwuclient.er.v.withAlpha(B0.m32(-1586945), 0.95F),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.85F)
            );
            break;
         case "Underline":
            float var17 = Math.max(5.0F * var2, (var6 - var5) * 0.45F);
            float var18 = (var5 + var6) / 2.0F;
            float var19 = var7 + var8 + 0.9F * var2;
            var1.roundRect(var5, var12, var6 - var5, var13, var9, dev.uwuclient.er.v.withAlpha(-1, 0.07F + 0.06F * var14));
            var1.glow(var18 - var17 / 2.0F, var19, var17, 1.4F * var2, 0.7F * var2, 4.0F * var2, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.55F));
            var1.roundRectGradient(var18 - var17 / 2.0F, var19, var17, 1.4F * var2, 0.7F * var2, 0.0F, dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.PINK);
            break;
         default:
            var1.glow(var5, var12, var6 - var5, var13, var9, 7.0F * var2, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.3F + 0.25F * var14));
            var1.roundRectGradient(
               var5,
               var12,
               var6 - var5,
               var13,
               var9,
               135.0F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.42F + 0.12F * var14),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F + 0.12F * var14)
            );
            var1.roundRectCorners(var5, var12, var6 - var5, var13, var9, 822083583, 419430399, 16777215, 117440511);
            var1.roundRectOutlineGradient(
               var5,
               var12,
               var6 - var5,
               var13,
               var9,
               Math.max(1.0F, 0.75F * var2),
               90.0F,
               dev.uwuclient.er.v.withAlpha(B0.m32(-991489), 0.85F),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.45F)
            );
      }
   }

   private void renderSide(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, float var3, float var4, float var5, boolean var6, float var7, boolean var8) {
      if (!(var7 <= 0.01F)) {
         float var9 = 24.0F * var3;
         float var10 = (1.0F - var7) * 8.0F * var3;
         float var11 = var6 ? -4.0F * var3 - var9 + var10 : var4 + 4.0F * var3 - var10;
         var1.pushAlpha(Math.min(1.0F, var7));
         this.panel(var1, var11, 0.0F, var9, var9, 7.0F * var3);
         if (var8) {
            float var12 = var11 + var9 / 2.0F;
            float var13 = var9 / 2.0F;
            float var14 = 6.2F * var3;
            float var15 = this.chargeValue.value();
            var1.ring(var12, var13, var14, 1.6F * var3, 587202559);
            var1.arc(var12, var13, var14, 1.6F * var3, -90.0F, 360.0F * var15, dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.PINK, true);
            var1.icon("sword", var12, var13, 6.5F * var3, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT, 0.55F + 0.45F * var15));
         } else {
            float var16 = 18.0F * var3;
            float var17 = var11 + (var9 - var16) / 2.0F;
            var1.roundRect(var17, 3.0F * var3, var16, var16, 4.5F * var3, 352321535);
            var1.roundRectCorners(var17, 3.0F * var3, var16, var16, 4.5F * var3, 251658239, 150994943, 16777215, 16777215);
         }

         var1.popAlpha();
      }
   }

   private float offhandX(dev.uwuclient.o.t var1, float var2, float var3) {
      float var4 = 24.0F * var2;
      float var5 = (1.0F - this.offhand.value()) * 8.0F * var2;
      return this.offhandLeft(var1) ? -4.0F * var2 - var4 + var5 : var3 + 4.0F * var2 - var5;
   }

   private void renderExperience(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, float var3, float var4) {
      if (this.experience.enabled() && this.level >= 0 && !hidden(dev.uwuclient.eb.y.HUD_HIDER.infoBar)) {
         if (!var2.live() || var2.mc.field_1761 != null && var2.mc.field_1761.method_2913() && this.experienceBarShown(var2)) {
            float var5 = 3.0F * var3;
            float var6 = var4 - 6.0F * var3;
            float var7 = 3.0F * var3;
            float var8 = -(2.5F * var3) - var7;
            float var9 = var7 / 2.0F;
            float var10 = this.levelFlash;
            var1.shadow(var5, var8, var6, var7, var9, 4.0F * var3, dev.uwuclient.er.v.withAlpha(-16777216, 0.35F));
            var1.roundRect(var5, var8, var6, var7, var9, dev.uwuclient.er.v.withAlpha(B0.m32(-16053995), 0.72F));
            var1.roundRectOutline(var5, var8, var6, var7, var9, Math.max(0.75F, 0.5F * var3), 486539263);
            float var11 = Math.max(0.0F, Math.min(1.0F, this.xp.value())) * var6;
            if (var11 > 0.2F) {
               var1.glow(
                  var5,
                  var8,
                  Math.max(var7, var11),
                  var7,
                  var9,
                  (3.0F + 5.0F * var10) * var3,
                  dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.35F + 0.4F * var10)
               );
               var1.roundRectGradient(var5, var8, Math.max(var7, var11), var7, var9, 0.0F, dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.PINK);
               var1.roundRectCorners(var5, var8, Math.max(var7, var11), var7, var9, 1090519039, 1090519039, 16777215, 16777215);
            }

            if (this.level > 0) {
               String var12 = Integer.toString(this.level);
               float var13 = 7.4F * var3;
               float var14 = var1.textWidth(dev.uwuclient.er.o.y.BOLD, var12, var13);
               float var15 = var14 + 7.0F * var3;
               float var16 = 8.6F * var3;
               float var17 = var4 / 2.0F - var15 / 2.0F;
               float var18 = var8 - 0.6F * var3 - var16;
               float var19 = 1.0F + 0.18F * var10 * var10;
               var1.push();
               var1.scaleAround(var19, var4 / 2.0F, var18 + var16 / 2.0F);
               var1.shadow(var17, var18, var15, var16, var16 / 2.0F, 5.0F * var3, dev.uwuclient.er.v.withAlpha(-16777216, 0.35F));
               var1.glass(var17, var18, var15, var16, var16 / 2.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
               if (var10 > 0.01F) {
                  var1.glow(var17, var18, var15, var16, var16 / 2.0F, 7.0F * var3, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.55F * var10));
               }

               var1.roundRectOutlineGradient(
                  var17,
                  var18,
                  var15,
                  var16,
                  var16 / 2.0F,
                  Math.max(0.75F, 0.55F * var3),
                  90.0F,
                  dev.uwuclient.er.v.withAlpha(B0.m32(-1586945), 0.55F),
                  dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.25F)
               );
               var1.textGradient(
                  dev.uwuclient.er.o.y.BOLD,
                  var12,
                  var4 / 2.0F,
                  var18 + var16 / 2.0F,
                  var13,
                  B0.m32(-792833),
                  dev.uwuclient.er.v.lerp(B0.m32(-1918721), dev.uwuclient.e7.w.PINK, var10),
                  dev.uwuclient.er.o.b.CENTER,
                  dev.uwuclient.er.o.z.MIDDLE,
                  0.02F
               );
               var1.pop();
            }
         }
      }
   }

   private boolean experienceBarShown(dev.uwuclient.o.t var1) {
      Pair var2 = ((M1562)var1.mc.field_1705).uwuclient$contextualInfoBar();
      return var2 != null && var2.getValue() instanceof class_11224;
   }

   private void renderItemName(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, float var3, float var4) {
      float var5 = this.name.value();
      if (this.itemName.enabled() && !(var5 <= 0.01F) && !this.nameText.isEmpty() && !hidden(dev.uwuclient.eb.y.HUD_HIDER.itemName)) {
         boolean var6 = !var2.live() || var2.mc.field_1761 == null || var2.mc.field_1761.method_2908();
         float var7 = 7.6F * var3;
         B0.m35();
         float var8 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, this.nameText, var7);
         float var9 = var8 + 12.0F * var3;
         float var10 = 11.0F * var3;
         float var11 = -(var6 ? 39 : 25) * var3 + (1.0F - var5) * 3.0F * var3;
         float var12 = var4 / 2.0F - var9 / 2.0F;
         var1.pushAlpha(Math.min(1.0F, var5));
         var1.push();
         var1.scaleAround(0.94F + 0.06F * var5, var4 / 2.0F, var11 + var10 / 2.0F);
         var1.shadow(var12, var11, var9, var10, var10 / 2.0F, 6.0F * var3, dev.uwuclient.er.v.withAlpha(-16777216, 0.3F));
         var1.glass(var12, var11, var9, var10, var10 / 2.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.58F), 1.0F, 1.15F, 0.012F);
         var1.roundRectCorners(var12, var11, var9, var10, var10 / 2.0F, 385875967, 218103807, 16777215, 16777215);
         var1.roundRectOutlineGradient(var12, var11, var9, var10, var10 / 2.0F, Math.max(0.75F, 0.55F * var3), 90.0F, 788529151, 184549375);
         var1.circle(var12 + 5.2F * var3, var11 + var10 / 2.0F, 1.3F * var3, dev.uwuclient.er.v.withAlpha(this.nameColor, 0.95F));
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.nameText,
            var4 / 2.0F + 2.0F * var3,
            var11 + var10 / 2.0F,
            var7,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT, this.nameColor, 0.55F),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.pop();
         var1.popAlpha();
         B0.m36();
      }
   }

   private float popOf(dev.uwuclient.o.t var1, class_1799 var2) {
      if (var1.live() && !var2.method_7960() && this.animations.enabled()) {
         float var3 = var2.method_7965() - var1.partialTick;
         return var3 > 0.0F ? Math.min(1.0F, var3 / 5.0F) : 0.0F;
      } else {
         return 0.0F;
      }
   }

   @Override
   protected void renderVanilla(dev.uwuclient.o.s var1, dev.uwuclient.o.t var2) {
      float var3 = unit();

      for (int var4 = 0; var4 < 9; var4++) {
         class_1799 var5 = this.slots[var4];
         if (!var5.method_7960()) {
            float var6 = this.lift[var4].value();
            float var7 = this.popOf(var2, var5);
            float var8 = 16.0F * var3 * (1.0F + 0.08F * var6 + 0.22F * var7 * var7);
            float var9 = (cellX(var4) + 9.0F) * var3;
            float var10 = (12.0F - 0.4F * var6) * var3;
            if (var2.live()) {
               var1.heldItem(var2.player, var5, var9, var10, var8, var4 + 1);
            } else {
               var1.item(var5, var9 - var8 / 2.0F, var10 - var8 / 2.0F, var8);
            }
         }
      }

      if (this.offhand.value() > 0.6F && !this.offhandStack.method_7960()) {
         float var11 = this.offhandX(var2, var3, this.contentWidth());
         float var12 = 16.0F * var3 * (1.0F + 0.22F * square(this.popOf(var2, this.offhandStack)));
         float var13 = var11 + 24.0F * var3 / 2.0F;
         float var14 = 24.0F * var3 / 2.0F;
         if (var2.live()) {
            var1.heldItem(var2.player, this.offhandStack, var13, var14, var12, 10);
         } else {
            var1.item(this.offhandStack, var13 - var12 / 2.0F, var14 - var12 / 2.0F, var12);
         }
      }
   }

   private static float square(float var0) {
      return var0 * var0;
   }

   @Override
   protected void renderFront(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      float var3 = unit();

      for (int var4 = 0; var4 < 9; var4++) {
         float var5 = cellX(var4) * var3;
         float var6 = 3.0F * var3;
         this.decorate(var1, var2, this.slots[var4], var5, var6, var3);
         if (this.numbers.enabled()) {
            boolean var7 = var4 == this.selected;
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               Integer.toString(var4 + 1),
               var5 + 1.6F * var3,
               var6 + 1.1F * var3,
               4.6F * var3,
               var7 ? dev.uwuclient.er.v.withAlpha(B0.m32(-792833), 0.9F) : dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_2, 0.55F),
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.TOP
            );
         }
      }

      if (this.offhand.value() > 0.6F && !this.offhandStack.method_7960()) {
         float var8 = this.offhandX(var2, var3, this.contentWidth()) + 3.0F * var3;
         this.decorate(var1, var2, this.offhandStack, var8, 3.0F * var3, var3);
      }
   }

   private void decorate(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, class_1799 var3, float var4, float var5, float var6) {
      if (!var3.method_7960()) {
         float var7 = 18.0F * var6;
         if (var2.live()) {
            float var8 = var2.player.method_7357().method_7905(var3, var2.partialTick);
            if (var8 > 0.0F) {
               var1.pushClip(var4, var5, var7, var7, 4.5F * var6);
               var1.rect(var4, var5 + var7 * (1.0F - var8), var7, var7 * var8, dev.uwuclient.er.v.withAlpha(B0.m32(-2505985), 0.3F));
               var1.rect(var4, var5 + var7 * (1.0F - var8), var7, Math.max(0.6F, 0.5F * var6), dev.uwuclient.er.v.withAlpha(-1, 0.55F));
               var1.popClip();
            }
         }

         if (var3.method_31578()) {
            float var14 = var3.method_31579() / 13.0F;
            int var9 = var14 > 0.5F ? dev.uwuclient.er.v.lerp(-11654, -7670328, (var14 - 0.5F) * 2.0F) : dev.uwuclient.er.v.lerp(-41852, -11654, var14 * 2.0F);
            float var10 = var7 - 6.0F * var6;
            float var11 = 1.5F * var6;
            float var12 = var4 + 3.0F * var6;
            float var13 = var5 + var7 - 2.6F * var6;
            var1.roundRect(var12 - 0.4F * var6, var13 - 0.4F * var6, var10 + 0.8F * var6, var11 + 0.8F * var6, var11, -1728053248);
            var1.roundRect(var12, var13, Math.max(var11, var10 * var14), var11, var11 / 2.0F, var9);
         }

         if (var3.method_7947() != 1) {
            String var15 = Integer.toString(var3.method_7947());
            float var16 = 6.6F * var6;
            float var17 = var4 + var7 - 1.2F * var6;
            float var18 = var5 + var7 - 0.6F * var6;
            var1.textGlow(
               dev.uwuclient.er.o.y.BOLD,
               var15,
               var17,
               var18 + 0.35F * var6,
               var16,
               -1275068416,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.BOTTOM,
               0.0F,
               0.5F,
               1.4F
            );
            var1.text(
               dev.uwuclient.er.o.y.BOLD,
               var15,
               var17,
               var18,
               var16,
               var3.method_7947() <= 0 ? -41852 : dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.BOTTOM
            );
         }
      }
   }

   @Override
   protected void renderMiniature(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.render(var1, var2);
      float var3 = unit();

      for (int var4 = 0; var4 < 9; var4++) {
         if (!this.slots[var4].method_7960()) {
            float var5 = (cellX(var4) + 9.0F) * var3;
            float var6 = 12.0F * var3;
            var1.circle(var5, var6, 2.4F * var3, var4 == this.selected ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3);
         }
      }
   }
}
