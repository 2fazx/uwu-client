package dev.uwuclient.o.i;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1584;
import dev.uwuclient.mixin.M1623;
import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1044;
import net.minecraft.class_1068;
import net.minecraft.class_11890;
import net.minecraft.class_11901;
import net.minecraft.class_12137;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1531;
import net.minecraft.class_1569;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3988;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_9064;
import net.minecraft.class_9334;
import net.minecraft.class_9381;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class u extends dev.uwuclient.o.p {
   private static final float W = 180.0F;
   private static final float H = 66.0F;
   public static final float CARD_W = 180.0F;
   public static final float CARD_H = 66.0F;
   private static final float PAD = 7.0F;
   private static final float R = 9.0F;
   private static final float FACE = 26.0F;
   private static final float FACE_R = 6.0F;
   private static final float TEXT_X = 41.0F;
   private static final float NAME_Y = 13.5F;
   private static final float HEALTH_Y = 27.0F;
   private static final float BAR_Y = 38.5F;
   private static final float BAR_H = 3.5F;
   private static final float ARMOR_Y = 44.0F;
   private static final float ARMOR_H = 1.5F;
   private static final float CHIP_Y = 49.0F;
   private static final float CHIP_H = 12.0F;
   private static final float CHIP_GAP = 4.0F;
   private static final float CHIP_W = 52.666668F;
   private static final float BADGE_H = 11.0F;
   private static final float ENTER = 0.45F;
   private static final float EXIT = 0.26F;
   private static final float SAMPLE_CYCLE = 3.4F;
   private static final float SAMPLE_LOOP = 6.8F;
   private static final float REACH = 0.2F;
   private static final float HEAD = 0.1F;
   private static final float SIDE_GAP = 7.0F;
   private static final float TAG_GAP = 5.0F;
   private static final float FLIP = 0.34F;
   private static final float GLIDE = 0.5F;
   private static final float HEAD_GAP = 9.0F;
   private static final double VANILLA_TAG = 0.525;
   private static final double VANILLA_LINE = 0.25875;
   private static final int HEAD_X = 0;
   private static final int HEAD_Y = 1;
   private static final int LEFT = 2;
   private static final int RIGHT = 3;
   private static final int FEET = 4;
   private static final int GOLD = -11654;
   private static final int MINT = -7670328;
   private static final int LOW = -41852;
   private static final int EMBER = -30116;
   private static final float NEVER = -1000.0F;
   private static final dev.uwuclient.ex.s IN = dev.uwuclient.ex.s.EMPHASIZED;
   private static final dev.uwuclient.ex.s OUT = dev.uwuclient.ex.s.ACCELERATE;
   private static final dev.uwuclient.ex.s POP = dev.uwuclient.ex.s.bezier(0.34F, 1.45F, 0.64F, 1.0F);
   private static final class_1304[] ARMOR = new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166};
   private static final UUID SAMPLE = UUID.nameUUIDFromBytes("uwuclient:target-sample".getBytes(StandardCharsets.UTF_8));
   private static Int2ObjectOpenHashMap<class_6880<class_1291>> effectsByColor;
   private static Map<class_6880<class_1291>, String> effectIcons;
   public final dev.uwuclient.eb.k.y placement;
   private final dev.uwuclient.eb.k.t range;
   private final dev.uwuclient.eb.k.t hold;
   private final dev.uwuclient.eb.k.y targets;
   private final dev.uwuclient.eb.k.v fights;
   private final dev.uwuclient.eb.k.v auto;
   private final dev.uwuclient.eb.k.y manual;
   private final dev.uwuclient.eb.k.v[] detect = new dev.uwuclient.eb.k.v[((dev.uwuclient.o.v.o[])EnumValues.values(dev.uwuclient.o.v.o.class)).length];
   private final dev.uwuclient.eb.k.y healthFormat;
   private final dev.uwuclient.eb.k.v numbers;
   private final dev.uwuclient.eb.k.y sounds;
   private u.b view;
   private u.b leaving;
   private float panel;
   private boolean entering;
   private long frame = -1L;
   private dev.uwuclient.o.v.o shownMode = dev.uwuclient.o.v.o.GENERAL;
   private dev.uwuclient.o.v.o previousMode;
   private String previousBadge = "";
   private String previousBadgeIcon = "";
   private float modeAt = -1000.0F;
   private float modeProgress = 1.0F;
   private final dev.uwuclient.ex.z badgeWidth = new dev.uwuclient.ex.z(0.0F, 420.0F, 40.0F);
   private boolean badgeFresh = true;
   private final Object2FloatOpenHashMap<UUID> lastShown = new Object2FloatOpenHashMap();
   private final u.k[] cells = new u.k[]{new u.k(), new u.k(), new u.k()};
   private final u.k[] previousCells = new u.k[]{new u.k(), new u.k(), new u.k()};
   private class_1799[] sampleDiamond;
   private class_1799[] sampleNetherite;
   private final float[] point = new float[2];
   private final float[] tag = new float[4];
   private final float[] body = new float[5];
   private int side = 1;
   private int shownSide = 1;
   private float flip = 1.0F;
   private float glide = 1.0F;
   private float glideX;
   private float glideY;
   private float glideScale;
   private float pinX;
   private float pinY;
   private float pinScale = 1.0F;
   private boolean hasPin;
   private final dev.uwuclient.ex.z dodge = new dev.uwuclient.ex.z(0.0F, 420.0F, 42.0F);
   private final dev.uwuclient.ex.z inView = dev.uwuclient.ex.z.smooth(1.0F);
   private final dev.uwuclient.ex.z tagged = dev.uwuclient.ex.z.smooth(0.0F);
   private float tagLift;
   private float tagShift;
   private boolean placedAbove;

   public u() {
      super("target_hud", "Target HUD", "Health and fight stats of whoever you aim at", "crosshair", 0.62, 0.56);
      this.placement = this.mode(
         "placement",
         "Placement",
         "On your screen, or in the world beside or above whoever you fight",
         "Screen",
         new String[]{"Screen", "Beside target", "Above head"}
      );
      this.range = this.number(
         "range", "Range", "How far away someone can be when you aim at them", 12.0, 3.0, 64.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
      );
      this.hold = this.number("hold", "Hold time", "How long it stays after you look away", 3.0, 0.0, 10.0, 0.5, dev.uwuclient.eb.k.t.j.unit("s"));
      this.targets = this.mode("targets", "Targets", null, "Players", new String[]{"Players", "Players & mobs"});
      this.fights = this.bool("fights", "Lock on in fights", "Also show whoever you hit or who hits you", true);
      this.auto = this.bool("auto_detect", "Auto-detect PvP", "Recognise the mode from gear, items and the fight", true);
      this.manual = this.mode("pvp", "PvP mode", "Which stats to show", dev.uwuclient.o.v.o.CRYSTAL.label, dev.uwuclient.o.v.o.labels());
      this.manual.visibleWhen(() -> !this.auto.enabled());

      for (dev.uwuclient.o.v.o var4 : (dev.uwuclient.o.v.o[])((dev.uwuclient.o.v.o[])EnumValues.values(dev.uwuclient.o.v.o.class))) {
         if (var4 != dev.uwuclient.o.v.o.GENERAL) {
            dev.uwuclient.eb.k.v var5 = this.bool("detect_" + var4.name().toLowerCase(Locale.ROOT), var4.title, var4.description, true);
            var5.visibleWhen(this.auto::enabled);
            this.detect[var4.ordinal()] = var5;
         }
      }

      this.healthFormat = this.mode("health", "Health", null, "Hearts", new String[]{"Hearts", "Points", "Percent"});
      this.numbers = this.bool("damage_numbers", "Damage numbers", "Hits and heals float up from the health bar", true);
      this.sounds = this.mode("sounds", "Sounds", "Lock-on, totem pops and eliminations", "All", new String[]{"All", "Events", "Off"});
      this.lastShown.defaultReturnValue(-1000.0F);
      this.enabledByDefault();
   }

   public float range() {
      return this.range.floatValue();
   }

   public float holdSeconds() {
      return this.hold.floatValue();
   }

   public boolean includesMobs() {
      return !this.targets.is("Players");
   }

   public boolean locksInFights() {
      return this.fights.enabled();
   }

   public boolean detects(dev.uwuclient.o.v.o var1) {
      dev.uwuclient.eb.k.v var2 = this.detect[var1.ordinal()];
      return var2 != null && var2.enabled();
   }

   public boolean inWorld() {
      return !this.placement.is("Screen");
   }

   public boolean aboveHead() {
      return this.placement.is("Above head");
   }

   @Override
   protected void onDisable() {
      this.view = null;
      this.leaving = null;
      this.panel = 0.0F;
      this.entering = false;
      this.hasPin = false;
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      this.update(var1);
      return this.view != null;
   }

   @Override
   protected boolean shown() {
      return this.enabled() && (!this.inWorld() || !dev.uwuclient.o.a.active() || this.view != null || B0.m203() != null);
   }

   public void renderSample(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.render(var1, var2);
   }

   public float healthShown() {
      u.b var1 = this.view;
      return var1 == null ? 1.0F : clamp(var1.health / var1.maxHealth);
   }

   public float absorptionShown() {
      u.b var1 = this.view;
      return var1 == null ? 0.0F : clamp(var1.absorption / var1.maxHealth);
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.update(var1);
      var2[0] = 180.0F;
      var2[1] = 66.0F;
   }

   private float panelValue() {
      return this.entering ? IN.apply(this.panel) : 1.0F - OUT.apply(1.0F - this.panel);
   }

   private void direction(boolean var1) {
      if (var1 != this.entering) {
         float var2 = this.panelValue();
         this.entering = var1;
         float var3 = 0.0F;
         float var4 = 1.0F;

         for (int var5 = 0; var5 < 18; var5++) {
            this.panel = (var3 + var4) / 2.0F;
            if (this.panelValue() < var2) {
               var3 = this.panel;
            } else {
               var4 = this.panel;
            }
         }

         this.panel = (var3 + var4) / 2.0F;
      }
   }

   private void update(dev.uwuclient.o.t var1) {
      long var2 = dev.uwuclient.er.t.get().frame();
      if (var2 != this.frame) {
         this.frame = var2;
         float var4 = var1.time;
         float var5 = dev.uwuclient.ex.t.MENU.dt(var1.dt);
         float var6 = dev.uwuclient.ex.t.HOVER.dt(var1.dt);
         class_1309 var7 = var1.live() ? B0.m203() : null;
         u.b var8 = this.view;
         if (var7 != null) {
            float var9 = B0.m204();
            if (var8 == null || var8.entity != var7) {
               this.show(new u.b(var7, var9), var4);
            } else if (var8.acquiredAt != var9) {
               if (this.entering && this.panel > 0.9F) {
                  var8.acquiredAt = var9;
               } else {
                  this.show(new u.b(var7, var9), var4);
               }
            }
         } else if (var1.editing && !this.inWorld() && (var8 == null || !var8.sample)) {
            this.show(new u.b(null, var4), var4);
         }

         var8 = this.view;
         boolean var14 = var8 != null && (var7 != null || var1.editing && !this.inWorld());
         if (!var14 && this.entering && var8 != null && !var8.sample && var8.deathAt == -1000.0F && var8.age > 1.0F) {
            this.play(dev.uwuclient.or.h.TARGET_RELEASE, 1.0F, false);
         }

         this.direction(var14);
         this.panel = this.entering ? Math.min(1.0F, this.panel + var5 / 0.45F) : Math.max(0.0F, this.panel - var5 / 0.26F);
         if (!this.entering && this.panel <= 0.0F) {
            if (var8 != null && !var8.sample) {
               this.lastShown.put(var8.uuid, var4);
            }

            this.view = null;
            this.leaving = null;
            this.badgeFresh = true;
            this.hasPin = false;
            this.side = 1;
            this.shownSide = 1;
            this.flip = 1.0F;
            this.glide = 1.0F;
         } else if (var8 != null) {
            dev.uwuclient.o.v.o var10 = this.pickMode(var8, var4);
            if (var8.sample) {
               this.sample(var8, var10, var4);
            } else if (var8.entity != null) {
               this.read(var8, var8.entity, var1, var10);
            }

            this.switchMode(var10, var8, var4);
            this.animate(var8, var4, var5, var6);
            u.b var11 = this.leaving;
            if (var11 != null) {
               var11.leaving += var5;
               this.animate(var11, var4, var5, var6);
               if (var11.leaving > 0.2F) {
                  this.leaving = null;
               }
            }

            float var12 = badgeWidth(badgeText(var10, var8));
            if (this.badgeFresh) {
               this.badgeWidth.snap(var12);
               this.badgeFresh = false;
            } else {
               this.badgeWidth.target(var12).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
            }
         }
      }
   }

   private void show(u.b var1, float var2) {
      u.b var3 = this.view;
      boolean var4 = var3 != null && this.entering && this.panelValue() > 0.05F;
      this.leaving = var4 ? var3 : null;
      if (this.leaving != null) {
         this.leaving.leaving = 0.0F;
      }

      if (var4 && this.hasPin && !var1.sample) {
         this.glide = 0.0F;
         this.glideX = this.pinX;
         this.glideY = this.pinY;
         this.glideScale = this.pinScale;
      }

      this.view = var1;
      if (!var1.sample) {
         if (var2 - this.lastShown.getFloat(var1.uuid) > 12.0F) {
            this.play(dev.uwuclient.or.h.TARGET_LOCK, 1.0F, false);
         }

         if (this.lastShown.size() > 128) {
            this.lastShown.object2FloatEntrySet().removeIf(var1x -> var2 - var1x.getFloatValue() > 60.0F);
         }

         this.lastShown.put(var1.uuid, var2);
      }
   }

   private dev.uwuclient.o.v.o pickMode(u.b var1, float var2) {
      if (!this.auto.enabled()) {
         return dev.uwuclient.o.v.o.byLabel(this.manual.get());
      } else if (!var1.sample) {
         return B0.m205();
      } else {
         ArrayList var3 = new ArrayList();

         for (dev.uwuclient.o.v.o var7 : (dev.uwuclient.o.v.o[])((dev.uwuclient.o.v.o[])EnumValues.values(dev.uwuclient.o.v.o.class))) {
            if (this.detects(var7)) {
               var3.add(var7);
            }
         }

         return var3.isEmpty() ? dev.uwuclient.o.v.o.GENERAL : (dev.uwuclient.o.v.o)var3.get((int)(var2 / 3.4F) % var3.size());
      }
   }

   private void switchMode(dev.uwuclient.o.v.o var1, u.b var2, float var3) {
      if (var1 != this.shownMode) {
         boolean var4 = this.panelValue() > 0.3F && var2.age > 0.35F;
         if (var4) {
            this.previousMode = this.shownMode;
            this.previousBadge = badgeText(this.shownMode, var2);
            this.previousBadgeIcon = badgeIcon(this.shownMode, var2);
            this.modeAt = var3;
            if (!var2.sample && this.sounds.is("All")) {
               B0.m47(dev.uwuclient.or.h.ORBIT_TICK, 1.15F, 0.7F);
            }
         } else {
            this.previousMode = null;
         }

         this.shownMode = var1;
      }

      this.modeProgress = this.previousMode == null ? 1.0F : Math.min(1.0F, (var3 - this.modeAt) * dev.uwuclient.ex.t.MENU.speed() / 0.45F);
      if (this.modeProgress >= 1.0F) {
         this.previousMode = null;
      }
   }

   private void play(dev.uwuclient.or.h var1, float var2, boolean var3) {
      if (!this.sounds.is("Off") && (var3 || this.sounds.is("All"))) {
         B0.m92(var1, var2);
      }
   }

   @Override
   protected boolean pin(dev.uwuclient.o.t var1, float[] var2) {
      u.b var3 = this.view;
      if (this.inWorld() && var3 != null && !var3.sample) {
         float var4 = dev.uwuclient.ex.t.MENU.dt(var1.dt);
         boolean var5 = !this.hasPin;
         boolean var6 = this.aboveHead();
         if (var6 != this.placedAbove) {
            this.placedAbove = var6;
            if (!var5) {
               this.glide = 0.0F;
               this.glideX = this.pinX;
               this.glideY = this.pinY;
               this.glideScale = this.pinScale;
            }
         }

         boolean var7 = B0.m60() && (var6 ? this.placeAbove(var3, var1, var2, var5) : this.place(var3, var1, var2, var4, var5));
         if (var7) {
            if (this.glide < 1.0F) {
               this.glide = Math.min(1.0F, this.glide + var4 / 0.5F);
               float var8 = dev.uwuclient.ex.s.STANDARD.apply(this.glide);
               var2[0] = class_3532.method_16439(var8, this.glideX, var2[0]);
               var2[1] = class_3532.method_16439(var8, this.glideY, var2[1]);
               var2[2] = class_3532.method_16439(var8, this.glideScale, var2[2]);
            }

            this.pinX = var2[0];
            this.pinY = var2[1];
            this.pinScale = var2[2];
            this.hasPin = true;
         } else if (this.hasPin) {
            var2[0] = this.pinX;
            var2[1] = this.pinY;
            var2[2] = this.pinScale;
         } else {
            var2[0] = -720.0F;
            var2[1] = -264.0F;
            var2[2] = this.scale();
         }

         if (var5) {
            this.inView.snap(var7 ? 1.0F : 0.0F);
         } else {
            this.inView.target(var7 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         }

         return true;
      } else {
         this.hasPin = false;
         return false;
      }
   }

   private boolean place(u.b var1, dev.uwuclient.o.t var2, float[] var3, float var4, boolean var5) {
      if (!this.body(var1, var2)) {
         return false;
      } else {
         class_1309 var6 = var1.entity;
         float var7 = var2.width;
         float var8 = var2.height;
         float[] var9 = this.body;
         float var10 = var9[1];
         float var11 = var9[2];
         float var12 = var9[3];
         float var13 = var9[4];
         float var14 = this.worldScale(var1);
         float var15 = 180.0F * var14;
         float var16 = 66.0F * var14;
         float var17 = 7.0F * var14;
         float var18 = var12 + var17;
         float var19 = var11 - var17 - var15;
         float var20 = var7 - 6.0F - (var18 + var15);
         float var21 = var19 - 6.0F;
         boolean var22 = var12 > 0.0F && var11 < var7;
         int var23 = this.side;
         if (this.side > 0 ? var20 < 0.0F && var21 > var20 : var20 >= 24.0F * var14 || var21 < 0.0F && var20 > var21) {
            var23 = -this.side;
         }

         if (var5) {
            this.side = var23;
            this.flip = 1.0F;
         } else if (var23 != this.side && var22) {
            this.side = var23;
            this.flip = this.flip < 1.0F ? 1.0F - this.flip : 0.0F;
         }

         if (this.flip < 1.0F) {
            this.flip = Math.min(1.0F, this.flip + var4 / 0.34F);
         }

         this.shownSide = this.flip < 0.5F ? -this.side : this.side;
         float var24 = this.shownSide > 0 ? var18 : var19;
         var24 = Math.min(var24, Math.max(var7 - 6.0F - var15, var11 - var15 * 0.4F));
         var24 = Math.max(var24, Math.min(6.0F, var12 - var15 * 0.6F));
         var24 += this.shownSide * 10 * var14 * (1.0F - this.flipFade());
         float var25 = 0.0F;
         if (var6 != null && B0.m206(var6, this.tag)) {
            float var26 = this.tag[0] * var7;
            float var27 = this.tag[1] * var8;
            float var28 = this.tag[2] * var7;
            float var29 = this.tag[3] * var8;
            float var30 = 5.0F * var14;
            if (var24 < var28 + var30 && var24 + var15 > var26 - var30 && var10 < var29 + var30 && var10 + var16 > var27 - var30) {
               var25 = var29 + var30 - var10;
            }
         }

         if (var5) {
            this.dodge.snap(var25);
         } else {
            this.dodge.target(var25).update(dev.uwuclient.ex.t.HOVER.dt(var2.dt));
         }

         float var34 = var10 + Math.max(0.0F, this.dodge.value());
         var34 = Math.max(var34, Math.min(6.0F, var13 - var16 * 0.6F));
         var3[0] = var24;
         var3[1] = var34;
         var3[2] = var14;
         return true;
      }
   }

   private boolean placeAbove(u.b var1, dev.uwuclient.o.t var2, float[] var3, boolean var4) {
      if (!this.body(var1, var2)) {
         return false;
      } else {
         class_1309 var5 = var1.entity;
         float var6 = var2.width;
         float var7 = var2.height;
         float[] var8 = this.body;
         float var9 = var8[0];
         float var10 = var8[1];
         float var11 = this.worldScale(var1);
         float var12 = 180.0F * var11;
         float var13 = 66.0F * var11;
         this.flip = 1.0F;
         if (var5 != null && !var5.method_31481() && !var5.method_29504()) {
            boolean var14 = false;
            float[] var15 = this.point;
            if (B0.m206(var5, this.tag)) {
               this.tagShift = (this.tag[0] + this.tag[2]) / 2.0F * var6 - var9;
               this.tagLift = var10 - this.tag[1] * var7;
               var14 = true;
            } else {
               double var16;
               if (!Double.isNaN(var16 = vanillaTagTop(var5, var1)) && B0.m62(var1.worldX, var16, var1.worldZ, var6, var7, var15)) {
                  this.tagShift = var15[0] - var9;
                  this.tagLift = var10 - var15[1];
                  var14 = true;
               }
            }

            if (var4) {
               this.tagged.snap(var14 ? 1.0F : 0.0F);
            } else {
               this.tagged.target(var14 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var2.dt));
            }
         }

         float var18 = this.tagged.value();
         float var19 = class_3532.method_16439(var18, 9.0F * var11, Math.max(0.0F, this.tagLift) + 5.0F * var11);
         float var20 = var9 + var18 * this.tagShift - var12 / 2.0F;
         float var17 = var10 - var19 - var13;
         var20 = Math.min(var20, Math.max(var6 - 6.0F - var12, var8[2] - var12));
         var20 = Math.max(var20, Math.min(6.0F, var8[3]));
         var17 = Math.max(var17, Math.min(6.0F, var8[4] - var13));
         var3[0] = var20;
         var3[1] = var17;
         var3[2] = var11;
         return true;
      }
   }

   private boolean body(u.b var1, dev.uwuclient.o.t var2) {
      class_1309 var3 = var1.entity;
      if (var3 != null && !var3.method_31481()) {
         float var4 = B0.m102();
         var1.worldX = class_3532.method_16436(var4, var3.field_6038, var3.method_23317());
         var1.worldY = class_3532.method_16436(var4, var3.field_5971, var3.method_23318());
         var1.worldZ = class_3532.method_16436(var4, var3.field_5989, var3.method_23321());
         var1.bodyHeight = var3.method_17682() + (var3 instanceof class_11890 ? 0.1F : 0.0F);
         var1.bodyHalf = var3.method_17681() / 2.0F;
         var1.located = true;
      }

      if (!var1.located) {
         return false;
      } else {
         float var25 = var2.width;
         float var5 = var2.height;
         float[] var6 = this.point;
         float[] var7 = this.body;
         double var8 = var1.worldX;
         double var10 = var1.worldZ;
         double var12 = var1.worldY + var1.bodyHeight;
         double var14 = var1.worldY + var1.bodyHeight * 0.55;
         B0.m61(var8, var10, var6);
         double var16 = var6[0] * (var1.bodyHalf + 0.2F);
         double var18 = var6[1] * (var1.bodyHalf + 0.2F);
         if (!B0.m62(var8, var12, var10, var25, var5, var6)) {
            return false;
         } else {
            var7[0] = var6[0];
            var7[1] = var6[1];
            float var20 = -Float.MAX_VALUE;
            float var21 = Float.MAX_VALUE;

            for (int var22 = 0; var22 < 2; var22++) {
               double var23 = var22 == 0 ? var12 : var14;
               if (!B0.m62(var8 + var16, var23, var10 + var18, var25, var5, var6)) {
                  return false;
               }

               var20 = Math.max(var20, var6[0]);
               if (!B0.m62(var8 - var16, var23, var10 - var18, var25, var5, var6)) {
                  return false;
               }

               var21 = Math.min(var21, var6[0]);
            }

            var7[2] = var21;
            var7[3] = var20;
            var7[4] = B0.m62(var8, var1.worldY, var10, var25, var5, var6) ? var6[1] : var5 * 2.0F;
            return true;
         }
      }
   }

   private float worldScale(u.b var1) {
      return this.scale() * distanceScale(B0.m70(var1.worldX, var1.worldY + var1.bodyHeight * 0.55, var1.worldZ), B0.m69());
   }

   private static double vanillaTagTop(class_1309 var0, u.b var1) {
      dev.uwuclient.t.q var2 = dev.uwuclient.eb.y.NAME_TAGS;
      if (!var2.enabled() || !(var0 instanceof class_11890) && (!var2.mobs.enabled() || var0 instanceof class_1531)) {
         float var3 = B0.m70(var1.worldX, var1.worldY, var1.worldZ);
         double var4 = (double)var3 * var3;
         if (class_310.method_1551().method_1561().method_3953(var0) instanceof M1623 var6 && var6.uwuclient$shouldShowName(var0, var4)) {
            class_243 var10 = var0.method_56072().method_55675(class_9064.field_47745, 0, var0.method_61415(B0.m102()));
            if (var10 == null) {
               return Double.NaN;
            } else {
               boolean var8 = var0 instanceof class_11901 var9 && var4 < 100.0 && var9.method_74193() != null;
               return var1.worldY + var10.field_1351 + 0.525 + (var8 ? 0.25875 : 0.0);
            }
         } else {
            return Double.NaN;
         }
      } else {
         return Double.NaN;
      }
   }

   private float flipFade() {
      return this.flip >= 1.0F ? 1.0F : dev.uwuclient.ex.s.SINE_IN_OUT.apply(Math.abs(1.0F - 2.0F * this.flip));
   }

   static float distanceScale(float var0, float var1) {
      float var2 = var1 / 1.428148F * 4.5F / Math.max(0.5F, var0);
      return Math.max(0.6F, Math.min(1.0F, (float)Math.sqrt(var2)));
   }

   private void read(u.b var1, class_1309 var2, dev.uwuclient.o.t var3, dev.uwuclient.o.v.o var4) {
      class_746 var5 = var3.player;
      var1.name = dev.uwuclient.i.c.plain(var2.method_5477().getString());
      var1.player = var2 instanceof class_11890;
      var1.skin = var2 instanceof class_11901 var6 ? var6.method_52814().comp_1626().comp_3627() : null;
      var1.icon = mobIcon(var2);
      var1.kind = var1.player ? "PLAYER" : var2.method_5864().method_5897().getString().toUpperCase(Locale.ROOT);
      var1.health = Math.max(0.0F, var2.method_6032());
      var1.maxHealth = Math.max(1.0F, var2.method_6063());
      var1.absorption = Math.max(0.0F, var2.method_6067());
      if (var5 != null) {
         class_243 var11 = var5.method_5836(var3.partialTick);
         var1.distance = (float)Math.sqrt(var2.method_5829().method_49271(var11));
         var1.mine = var5.method_6032() + var5.method_6067();
      }

      double var12 = var2.method_23317() - var2.field_6014;
      double var8 = var2.method_23321() - var2.field_5969;
      var1.speed = (float)Math.sqrt(var12 * var12 + var8 * var8) * 20.0F;
      var1.falling = var2.method_23318() - var2.field_6036 < -0.15;
      var1.gliding = var2.method_6128();
      var1.height = var4 == dev.uwuclient.o.v.o.MACE ? height(var2) : 0.0F;
      var1.totem = var2.method_6047().method_57826(class_9334.field_54274) || var2.method_6079().method_57826(class_9334.field_54274);
      var1.shield = B0.m207(var2) != null;
      var1.blocking = var2.method_6039();

      for (int var10 = 0; var10 < ARMOR.length; var10++) {
         var1.armor[var10] = var2.method_6118(ARMOR[var10]);
      }

      var1.armorPoints = var2.method_6096();
      var1.held = var2.method_6047();
      effects(var2, var1.effects);
      dev.uwuclient.o.v.m var13 = B0.m208(var2);
      var1.pops = var13.pops;
      var1.popAt = var13.popAt;
      var1.hitsDealt = var13.hitsDealt;
      var1.hitsTaken = var13.hitsTaken;
      var1.combo = var13.combo;
      var1.potions = var13.potions;
      var1.xp = var13.xpBottles;
      var1.pearls = var13.pearls;
      var1.wind = var13.windCharges;
      var1.arrowHits = var13.arrowHits;
      var1.gapples = var13.gapples;
      var1.gappleAt = var13.gappleAt;
      var1.shieldFrom = var13.shieldDisabledAt;
      var1.shieldUntil = var13.shieldDisabledUntil;
      var1.diedAt = var13.diedAt;
      var1.lastPops = var13.lastPops;
      var1.lastHits = var13.lastHitsDealt;
      System.arraycopy(var13.armorBrokeAt, 0, var1.brokeAt, 0, 4);
      if (var1.fresh) {
         var1.fresh = false;
         var1.seenPopAt = var1.popAt;
         var1.seenDiedAt = var1.diedAt;
         var1.seenCombo = var1.combo;
         var1.seenGappleAt = var1.gappleAt;
      }
   }

   private static float height(class_1309 var0) {
      if (var0.method_24828()) {
         return 0.0F;
      } else {
         class_243 var1 = var0.method_73189();
         class_3965 var2 = var0.method_73183()
            .method_17742(new class_3959(var1, var1.method_1031(0.0, -64.0, 0.0), class_3960.field_17558, class_242.field_1347, var0));
         return var2.method_17783() == class_240.field_1333 ? 64.0F : (float)(var1.field_1351 - var2.method_17784().field_1351);
      }
   }

   private static void effects(class_1309 var0, List<class_6880<class_1291>> var1) {
      var1.clear();
      if (effectsByColor == null) {
         Int2ObjectOpenHashMap var2 = new Int2ObjectOpenHashMap();
         class_7923.field_41174.method_42017().forEach(var1x -> var2.putIfAbsent(((class_1291)var1x.comp_349()).method_5556() & 16777215, var1x));
         effectsByColor = var2;
      }

      for (class_2394 var3 : (List<class_2394>)var0.method_5841().method_12789(M1584.uwuclient$effectParticles())) {
         if (var3 instanceof class_9381 var4) {
            int var5 = Math.round(var4.method_58259() * 255.0F) << 16
               | Math.round(var4.method_58263() * 255.0F) << 8
               | Math.round(var4.method_58264() * 255.0F);
            class_6880 var6 = (class_6880)effectsByColor.get(var5);
            if (var6 != null && !var1.contains(var6)) {
               var1.add(var6);
            }
         }
      }
   }

   private static String mobIcon(class_1309 var0) {
      if (var0 instanceof class_11890) {
         return "user";
      } else if (var0 instanceof class_1569) {
         return "skull";
      } else if (var0 instanceof class_1429) {
         return "paw-print";
      } else {
         return var0 instanceof class_3988 ? "user-round" : "ghost";
      }
   }

   private void sample(u.b var1, dev.uwuclient.o.v.o var2, float var3) {
      var1.name = "Stardust";
      var1.player = true;
      var1.kind = "PLAYER";
      var1.icon = "user";
      var1.skin = class_1068.method_62620().comp_1626().comp_3627();
      var1.maxHealth = 20.0F;
      boolean var4 = var2 == dev.uwuclient.o.v.o.CRYSTAL
         || var2 == dev.uwuclient.o.v.o.MACE
         || var2 == dev.uwuclient.o.v.o.NETHOP
         || var2 == dev.uwuclient.o.v.o.SMP;
      int var5 = (int)(var3 / 6.8F);
      float var6 = var3 - var5 * 6.8F;
      boolean var7 = var4 && var6 >= 5.0F;
      if (var6 < 1.2F) {
         var1.health = 16.0F;
      } else if (var6 < 2.6F) {
         var1.health = 12.5F;
      } else if (var6 < 3.8F) {
         var1.health = 15.0F;
      } else if (var6 < 5.0F) {
         var1.health = 8.5F;
      } else {
         var1.health = var7 ? 1.0F : 8.5F;
      }

      var1.absorption = var7 ? 8.0F : (var4 ? 4.0F : 0.0F);
      var1.distance = 3.2F + 0.4F * (float)Math.sin(var3 * 0.9);
      var1.mine = 17.0F;
      var1.speed = 5.6F + 2.4F * (float)Math.sin(var3 * 0.7);
      var1.pops = 2 + var5 % 4 + (var7 ? 1 : 0);
      var1.popAt = var4 ? (var7 ? var5 : var5 - 1) * 6.8F + 5.0F : -1000.0F;
      var1.totem = !var7 || !(var6 < 5.7F);
      int var8 = (var6 >= 1.2F ? 1 : 0) + (var6 >= 3.8F ? 1 : 0);
      var1.hitsDealt = 11 + var8;
      var1.hitsTaken = 7;
      var1.combo = 2 + var8;
      var1.potions = 9 + var5 % 5;
      var1.xp = 18;
      var1.pearls = 3;
      var1.wind = 5;
      var1.arrowHits = 4;
      var1.gapples = 3;
      var1.gappleAt = -1000.0F;
      var1.height = !(var6 > 1.0F) || !(var6 < 3.6F)
         ? 0.0F
         : (var6 < 2.6F ? 9.0F * dev.uwuclient.ex.s.QUAD_OUT.apply((var6 - 1.0F) / 1.6F) : 9.0F * (1.0F - (var6 - 2.6F)));
      var1.falling = var6 >= 2.6F && var6 < 3.6F;
      var1.gliding = false;
      var1.shield = true;
      var1.blocking = var6 >= 0.6F && var6 < 2.0F;
      var1.shieldFrom = var5 * 6.8F + 2.0F;
      var1.shieldUntil = var1.shieldFrom + 5.0F;
      var1.diedAt = -1000.0F;
      var1.effects.clear();
      var1.effects.add(class_1294.field_5904);
      var1.effects.add(class_1294.field_5910);
      var1.effects.add(class_1294.field_5918);
      class_1799[] var9 = var4 ? this.sampleNetherite() : this.sampleDiamond();
      System.arraycopy(var9, 0, var1.armor, 0, 4);
      var1.armorPoints = 20;
      var1.held = var9[4];
      if (var1.fresh) {
         var1.fresh = false;
         var1.seenPopAt = var1.popAt;
         var1.seenCombo = var1.combo;
      }
   }

   private class_1799[] sampleDiamond() {
      if (this.sampleDiamond == null) {
         this.sampleDiamond = worn(class_1802.field_8805, class_1802.field_8058, class_1802.field_8348, class_1802.field_8285, class_1802.field_8802);
      }

      return this.sampleDiamond;
   }

   private class_1799[] sampleNetherite() {
      if (this.sampleNetherite == null) {
         this.sampleNetherite = worn(class_1802.field_22027, class_1802.field_22028, class_1802.field_22029, class_1802.field_22030, class_1802.field_22022);
      }

      return this.sampleNetherite;
   }

   private static class_1799[] worn(class_1792... var0) {
      float[] var1 = new float[]{0.12F, 0.38F, 0.22F, 0.71F, 0.1F};
      class_1799[] var2 = new class_1799[var0.length];

      for (int var3 = 0; var3 < var0.length; var3++) {
         var2[var3] = new class_1799(var0[var3]);
         var2[var3].method_7974((int)(var2[var3].method_7936() * var1[var3]));
      }

      return var2;
   }

   private void animate(u.b var1, float var2, float var3, float var4) {
      var1.age += var3;
      float var5 = Math.min(1.0F, var1.health / var1.maxHealth);
      if (!Float.isNaN(var1.lastHealth)) {
         float var6 = var1.health - var1.lastHealth;
         if (var6 <= -0.05F) {
            this.hurt(var1, -var6, var2);
         } else if (var6 >= 1.0F) {
            var1.healAt = var2;
            if (var6 >= 2.0F && var1.age > 0.4F) {
               this.floater(var1, var6, var2);
            }
         }
      }

      var1.lastHealth = var1.health;
      var1.bar.target(var5).update(var4);
      var1.gold.target(Math.min(1.0F, var1.absorption / var1.maxHealth)).update(var4);
      var1.speedShown.target(var1.speed).update(var4);
      var1.heightShown.target(var1.height).update(var4);
      float var8 = var1.bar.value();
      if (var8 >= var1.ghost) {
         var1.ghost = var8;
      } else if (var2 >= var1.ghostHold) {
         var1.ghost = Math.max(var8, var1.ghost - var3 * 0.85F);
      }

      var1.bump.update(var3);
      var1.comboBump.update(var3);
      if (var1.popAt > var1.seenPopAt) {
         var1.seenPopAt = var1.popAt;
         if (var2 - var1.popAt < 0.5F) {
            this.pop(var1, var2);
         }
      }

      if (var1.combo > var1.seenCombo) {
         var1.comboBump.impulse(9.0F);
      }

      var1.seenCombo = var1.combo;
      if (var1.gappleAt > var1.seenGappleAt) {
         var1.seenGappleAt = var1.gappleAt;
         if (var2 - var1.gappleAt < 0.5F) {
            var1.gappleFlashAt = var2;
         }
      }

      if (var1.diedAt > var1.seenDiedAt) {
         var1.seenDiedAt = var1.diedAt;
         if (var1.deathAt == -1000.0F && !var1.sample && var2 - var1.diedAt < 1.0F) {
            var1.deathAt = var2;
            this.play(dev.uwuclient.or.h.TARGET_KILL, 1.0F, true);
         }
      }

      float var7 = dev.uwuclient.ex.t.MENU.speed();
      var1.floaters.removeIf(var2x -> (var2 - var2x.bornAt()) * var7 > 1.05F);
      var1.sparks.removeIf(var2x -> (var2 - var2x.bornAt()) * var7 > var2x.life());
   }

   private void hurt(u.b var1, float var2, float var3) {
      var1.hurtAt = var3;
      var1.ghostHold = var3 + 0.35F / Math.max(0.01F, dev.uwuclient.ex.t.MENU.speed());
      var1.shakeAt = var3;
      var1.shakeAmp = Math.min(2.2F, 0.6F + var2 * 0.22F) * (ThreadLocalRandom.current().nextBoolean() ? 1 : -1);
      this.floater(var1, -var2, var3);
   }

   private void floater(u.b var1, float var2, float var3) {
      if (this.numbers.enabled()) {
         u.e var4 = var1.floaters.isEmpty() ? null : var1.floaters.getLast();
         if (var4 != null && var3 - var4.bornAt() < 0.15F && Math.signum(var4.amount()) == Math.signum(var2)) {
            var1.floaters.removeLast();
            var2 += var4.amount();
         }

         float var5 = var1.healthEnd + 8.0F + var1.floaters.size() % 3 * 7;
         var1.floaters.add(new u.e(var2, var3, var5));
      }
   }

   private void pop(u.b var1, float var2) {
      var1.popFlashAt = var2;
      var1.bump.snap(0.0F).impulse(11.0F);
      if (!var1.sample) {
         this.play(dev.uwuclient.or.h.TARGET_POP, 1.0F + Math.min(8, Math.max(0, var1.pops - 1)) * 0.035F, true);
      }

      int var3 = popsChip(this.shownMode);
      float var4 = var3 < 0 ? 20.0F : 7.0F + var3 * 56.666668F + 6.5F;
      float var5 = var3 < 0 ? 20.0F : 55.0F;
      var1.burstX = var4;
      var1.burstY = var5;
      ThreadLocalRandom var6 = ThreadLocalRandom.current();

      for (int var7 = 0; var7 < 14; var7++) {
         double var8 = (Math.PI * 2) * var7 / 14.0 + var6.nextDouble(-0.2, 0.2);
         float var10 = (float)var6.nextDouble(20.0, 42.0);
         int var11 = var7 % 3 == 0 ? -7670328 : (var7 % 3 == 1 ? -11654 : -2858);
         var1.sparks
            .add(
               new u.l(
                  var4,
                  var5,
                  (float)Math.cos(var8) * var10,
                  (float)Math.sin(var8) * var10 - 10.0F,
                  var2,
                  (float)var6.nextDouble(0.5, 0.85),
                  var11,
                  (float)var6.nextDouble(0.7, 1.3)
               )
            );
      }
   }

   private static int popsChip(dev.uwuclient.o.v.o var0) {
      return switch (var0) {
         case CRYSTAL, SMP -> 0;
         case MACE -> 1;
         case NETHOP -> 2;
         default -> -1;
      };
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.update(var2);
      u.b var3 = this.view;
      float var4 = this.panelValue();
      boolean var5 = this.pinned();
      float var6 = var5 ? this.inView.value() * this.flipFade() : 1.0F;
      if (var3 != null && !(var4 <= 0.004F) && !(var6 <= 0.004F)) {
         float var7 = var2.time;
         float var8 = this.entering ? 0.86F + 0.14F * POP.apply(this.panel) : 0.93F + 0.07F * var4;
         boolean var9 = var5 && !this.aboveHead();
         float var10 = var9 ? -this.shownSide * 12 * (1.0F - var4) : 0.0F;
         var1.push();
         var1.translate(90.0F + shake(var3, var7) + var10, 33.0F + (var9 ? 0.0F : (1.0F - var4) * 6.0F));
         var1.scale(var8);
         var1.translate(-90.0F, -33.0F);
         var1.pushAlpha(var4 * var6);
         this.frame(var1, var3, var7);
         u.b var11 = this.leaving;
         float var12 = 1.0F;
         if (var11 != null) {
            float var13 = Math.min(1.0F, var11.leaving / 0.18F);
            var1.push();
            var1.translate(-8.0F * IN.apply(var13), 0.0F);
            var1.pushAlpha(1.0F - var13);
            this.content(var1, var11, var7);
            var1.popAlpha();
            var1.pop();
            var12 = clamp((var3.age - 0.06F) / 0.22F);
         }

         var1.push();
         var1.translate(8.0F * (1.0F - IN.apply(var12)), 0.0F);
         var1.pushAlpha(var12);
         this.content(var1, var3, var7);
         var1.popAlpha();
         var1.pop();
         var1.popAlpha();
         var1.pop();
      }
   }

   private static float shake(u.b var0, float var1) {
      float var2 = (var1 - var0.shakeAt) * dev.uwuclient.ex.t.MENU.speed();
      return !(var2 < 0.0F) && !(var2 > 0.4F) ? var0.shakeAmp * (float)Math.sin(var2 * 58.0F) * (float)Math.exp(-var2 * 11.0F) : 0.0F;
   }

   private void frame(dev.uwuclient.er.w var1, u.b var2, float var3) {
      this.panel(var1, 0.0F, 0.0F, 180.0F, 66.0F, 9.0F);
      float var4 = 1.0F - clamp(var2.age / 0.9F);
      if (var4 > 0.0F) {
         var1.glow(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 16.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.22F * var4 * var4));
      }

      float var5 = flash(var3, var2.popFlashAt, 0.8F);
      if (var5 > 0.0F) {
         var1.glow(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 18.0F, dev.uwuclient.er.v.withAlpha(-11654, 0.3F * var5));
         var1.roundRectOutline(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 1.0F, dev.uwuclient.er.v.withAlpha(-11654, 0.7F * var5));
      }

      if (var2.deathAt != -1000.0F) {
         float var6 = clamp((var3 - var2.deathAt) / 0.3F);
         float var7 = 1.0F - 0.6F * clamp((var3 - var2.deathAt - 0.6F) / 0.8F);
         var1.glow(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 18.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.26F * var6 * var7));
         var1.roundRectOutline(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.55F * var6 * var7));
      } else if (var2.health / var2.maxHealth <= 0.3F) {
         float var8 = 0.5F + 0.5F * (float)Math.sin(var3 * 6.0F);
         var1.roundRectOutline(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.18F + 0.2F * var8));
      }

      if (var2.age < 0.8F) {
         float var9 = var2.age / 0.8F;
         float var10 = -30.0F + 240.0F * dev.uwuclient.ex.s.SINE_IN_OUT.apply(var9);
         var1.pushClip(0.0F, 0.0F, 180.0F, 66.0F, 9.0F);
         var1.push();
         var1.translate(var10, 33.0F);
         var1.rotate(0.38F);
         var1.glow(-7.0F, -66.0F, 14.0F, 132.0F, 7.0F, 18.0F, dev.uwuclient.er.v.withAlpha(-1, 0.08F * (float)Math.sin(Math.PI * var9)));
         var1.pop();
         var1.popClip();
      }
   }

   private void content(dev.uwuclient.er.w var1, u.b var2, float var3) {
      this.face(var1, var2, var3);
      this.brackets(var1, var2, var3);
      this.title(var1, var2, var3);
      this.healthLine(var1, var2, var3);
      this.healthBar(var1, var2, var3);
      this.armorStrip(var1, var2, var3);
      this.stats(var1, var2, var3);
      this.floaters(var1, var2, var3);
      this.sparks(var1, var2, var3);
   }

   private void face(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = 7.0F;
      float var5 = 7.0F;
      float var6 = var4 + 13.0F;
      float var7 = var5 + 13.0F;
      float var8 = 0.6F + 0.4F * dev.uwuclient.ex.s.BACK_OUT.apply(clamp(var2.age / 0.4F));
      var1.push();
      var1.scaleAround(var8, var6, var7);
      var1.pushAlpha(clamp(var2.age / 0.12F));
      var1.shadow(var4, var5, 26.0F, 26.0F, 6.0F, 8.0F, 0.0F, 0.0F, 1.5F, 1426063360);
      if (!skin(var1, var2.skin, var4, var5, 26.0F, 6.0F)) {
         var1.roundRectGradient(
            var4,
            var5,
            26.0F,
            26.0F,
            6.0F,
            135.0F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.6F),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F)
         );
         var1.icon(var2.icon, var6, var7, 13.0F, dev.uwuclient.e7.w.TEXT);
      }

      float var9 = flash(var3, var2.hurtAt, 0.35F);
      if (var9 > 0.0F) {
         var1.roundRect(var4, var5, 26.0F, 26.0F, 6.0F, dev.uwuclient.er.v.withAlpha(-41852, 0.5F * var9));
      }

      float var10 = flash(var3, var2.popFlashAt, 0.7F);
      if (var10 > 0.0F) {
         var1.glow(var4, var5, 26.0F, 26.0F, 6.0F, 12.0F, dev.uwuclient.er.v.withAlpha(-11654, 0.55F * var10));
         var1.roundRect(var4, var5, 26.0F, 26.0F, 6.0F, dev.uwuclient.er.v.withAlpha(-11654, 0.45F * var10));
      }

      if (var2.deathAt != -1000.0F) {
         var1.roundRect(var4, var5, 26.0F, 26.0F, 6.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-16053995), 0.62F * clamp((var3 - var2.deathAt) / 0.35F)));
         float var11 = dev.uwuclient.ex.s.BACK_OUT.apply(clamp((var3 - var2.deathAt - 0.08F) / 0.35F));
         if (var11 > 0.0F) {
            var1.push();
            var1.scaleAround(var11, var6, var7);
            var1.icon("skull", var6, var7, 14.56F, dev.uwuclient.e7.w.PINK);
            var1.pop();
         }
      }

      var1.roundRectOutline(var4, var5, 26.0F, 26.0F, 6.0F, 1.0F, 788529151);
      var1.popAlpha();
      var1.pop();
   }

   private static boolean skin(dev.uwuclient.er.w var0, class_2960 var1, float var2, float var3, float var4, float var5) {
      if (var1 == null) {
         return false;
      } else {
         try {
            class_1044 var6 = class_310.method_1551().method_1531().method_4619(var1);
            GpuTextureView var7 = var6.method_71659();
            class_12137 var8 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            var0.image(var7, var8, false, var2, var3, var4, var4, 0.125F, 0.125F, 0.25F, 0.25F, var5, -1);
            var0.image(var7, var8, false, var2, var3, var4, var4, 0.625F, 0.125F, 0.75F, 0.25F, var5, -1);
            return true;
         } catch (IllegalStateException var9) {
            return false;
         }
      }
   }

   private void brackets(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = IN.apply(clamp(var2.age / 0.5F));
      float var5 = clamp((var2.age - 0.55F) / 0.45F);
      float var6 = clamp(var2.age / 0.12F) * (1.0F - 0.55F * var5);
      if (var2.deathAt != -1000.0F) {
         var6 *= 1.0F - clamp((var3 - var2.deathAt) / 0.3F);
      }

      if (!(var6 <= 0.01F)) {
         float var7 = 9.0F - 6.5F * var4 + 0.5F * var5 * (float)Math.sin(var3 * 2.4F);
         float var8 = 2.0F + 3.5F * var4;
         float var9 = 1.2F;
         float var10 = 7.0F - var7;
         float var11 = 7.0F - var7;
         float var12 = 33.0F + var7;
         float var13 = 33.0F + var7;
         int var14 = dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.PURPLE, dev.uwuclient.e7.w.MAGENTA, 0.5F), var6);
         var1.roundRect(var10, var11, var8, var9, var9 / 2.0F, var14);
         var1.roundRect(var10, var11, var9, var8, var9 / 2.0F, var14);
         var1.roundRect(var12 - var8, var11, var8, var9, var9 / 2.0F, var14);
         var1.roundRect(var12 - var9, var11, var9, var8, var9 / 2.0F, var14);
         var1.roundRect(var10, var13 - var9, var8, var9, var9 / 2.0F, var14);
         var1.roundRect(var10, var13 - var8, var9, var8, var9 / 2.0F, var14);
         var1.roundRect(var12 - var8, var13 - var9, var8, var9, var9 / 2.0F, var14);
         var1.roundRect(var12 - var9, var13 - var8, var9, var8, var9 / 2.0F, var14);
      }
   }

   private void title(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = this.badge(var1, var2);
      float var5 = IN.apply(clamp((var2.age - 0.05F) / 0.3F));
      B0.m35();
      String var6 = B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var2.name, 10.0F, 173.0F - var4 - 6.0F - 41.0F, 0.0F);
      var1.pushAlpha(var5);
      float var7 = this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         var6,
         41.0F + 6.0F * (1.0F - var5),
         13.5F,
         10.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.popAlpha();
      B0.m36();
      if (var2.deathAt != -1000.0F) {
         float var8 = dev.uwuclient.ex.s.STANDARD.apply(clamp((var3 - var2.deathAt - 0.12F) / 0.35F));
         var1.roundRect(40.0F, 13.0F, (var7 + 2.0F) * var8, 1.1F, 0.55F, dev.uwuclient.e7.w.PINK);
      }
   }

   private float badge(dev.uwuclient.er.w var1, u.b var2) {
      float var3 = this.badgeWidth.value();
      float var4 = IN.apply(clamp((var2.age - 0.15F) / 0.3F));
      float var5 = 173.0F - var3 + 8.0F * (1.0F - var4);
      float var6 = 8.0F;
      var1.pushAlpha(var4);
      var1.roundRectGradient(
         var5,
         var6,
         var3,
         11.0F,
         5.5F,
         0.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.34F),
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.26F)
      );
      var1.roundRectOutlineGradient(
         var5,
         var6,
         var3,
         11.0F,
         5.5F,
         1.0F,
         0.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.6F),
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F)
      );
      var1.pushClip(var5, var6, var3, 11.0F, 5.5F);
      float var7 = this.modeProgress;
      if (var7 < 1.0F && this.previousMode != null) {
         float var8 = clamp(var7 * 1.6F);
         var1.pushAlpha(1.0F - var8);
         badgeContent(var1, this.previousBadgeIcon, this.previousBadge, var5, 13.5F - 5.0F * IN.apply(var8));
         var1.popAlpha();
      }

      float var9 = this.previousMode == null ? 1.0F : IN.apply(clamp((var7 - 0.25F) / 0.75F));
      var1.pushAlpha(var9);
      badgeContent(var1, badgeIcon(this.shownMode, var2), badgeText(this.shownMode, var2), var5, 13.5F + 5.0F * (1.0F - var9));
      var1.popAlpha();
      var1.popClip();
      var1.popAlpha();
      return var3;
   }

   private static void badgeContent(dev.uwuclient.er.w var0, String var1, String var2, float var3, float var4) {
      var0.icon(var1, var3 + 5.0F + 3.25F, var4, 6.5F, dev.uwuclient.e7.w.TEXT);
      var0.text(
         dev.uwuclient.er.o.y.BOLD,
         var2,
         var3 + 5.0F + 6.5F + 3.0F,
         var4 + 0.2F,
         6.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.08F
      );
   }

   private static String badgeText(dev.uwuclient.o.v.o var0, u.b var1) {
      return var0 == dev.uwuclient.o.v.o.GENERAL ? B0.m34(dev.uwuclient.er.o.y.BOLD, var1.kind, 6.0F, 64.0F, 0.08F) : var0.badge();
   }

   private static String badgeIcon(dev.uwuclient.o.v.o var0, u.b var1) {
      return var0 == dev.uwuclient.o.v.o.GENERAL ? var1.icon : var0.icon;
   }

   private static float badgeWidth(String var0) {
      return 14.5F + dev.uwuclient.er.o.y.BOLD.width(var0, 6.0F, 0.08F) + 6.0F;
   }

   private void healthLine(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = IN.apply(clamp((var2.age - 0.1F) / 0.3F));
      var1.pushAlpha(var4);
      boolean var5 = var2.deathAt != -1000.0F;
      boolean var6 = !var5 && var2.health / var2.maxHealth <= 0.3F;
      float var7 = var6 ? (float)Math.pow(Math.max(0.0, Math.sin(var3 * 6.4)), 12.0) : 0.0F;
      float var8 = 45.5F;
      var1.push();
      var1.scaleAround(1.0F + 0.2F * var7, var8, 27.0F);
      this.icon(var1, "heart", var8, 27.0F, 9.0F, var5 ? dev.uwuclient.e7.w.TEXT_3 : dev.uwuclient.e7.w.PINK);
      var1.pop();
      float var9 = var5 ? 0.0F : var2.bar.value() * var2.maxHealth;
      float var10 = 53.0F;
      var10 += this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         this.health(var9, var2.maxHealth),
         var10,
         27.0F,
         10.0F,
         var6 ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.healthEnd = var10;
      float var11 = var2.gold.value() * var2.maxHealth;
      if (var11 >= 0.05F && !var5) {
         this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            "+" + this.health(var11, var2.maxHealth),
            var10 + 3.0F,
            27.5F,
            8.0F,
            -11654,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      this.text(
         var1,
         dev.uwuclient.er.o.y.MEDIUM,
         distance(var2.distance),
         173.0F,
         27.5F,
         8.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.popAlpha();
   }

   private void healthBar(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = 7.0F;
      float var5 = 38.5F;
      float var6 = 166.0F;
      var1.pushAlpha(clamp((var2.age - 0.08F) / 0.2F));
      var1.roundRect(var4, var5, var6, 3.5F, 1.75F, 536870911);
      float var7 = clamp(var2.bar.value());
      float var8 = clamp(var2.ghost);
      if (var8 > var7 + 0.003F) {
         var1.roundRect(var4, var5, var6 * var8, 3.5F, 1.75F, B0.m32(-1711290648));
      }

      boolean var9 = var2.deathAt == -1000.0F && var2.health / var2.maxHealth <= 0.3F;
      float var10 = var9 ? 0.5F + 0.5F * (float)Math.sin(var3 * 7.0F) : 0.0F;
      if (var7 > 0.001F) {
         float var11 = Math.max(3.5F, var6 * var7);
         float var12 = flash(var3, var2.healAt, 0.6F);
         if (var12 > 0.0F) {
            var1.glow(var4, var5, var11, 3.5F, 1.75F, 8.0F, dev.uwuclient.er.v.withAlpha(-7670328, 0.55F * var12));
         }

         if (var9) {
            var1.glow(var4, var5, var11, 3.5F, 1.75F, 8.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.25F + 0.25F * var10));
         }

         var1.roundRectGradient(
            var4,
            var5,
            var11,
            3.5F,
            1.75F,
            0.0F,
            var9 ? dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.PINK, -41852, var10) : dev.uwuclient.e7.w.INDIGO,
            var9 ? -30116 : dev.uwuclient.e7.w.MAGENTA
         );
         var1.roundRectCorners(var4, var5, var11, 3.5F, 1.75F, 956301311, 956301311, 16777215, 16777215);
         float var13 = var3 % 3.6F / 1.1F;
         if (var13 < 1.0F) {
            float var14 = var4 - 12.0F + (var11 + 24.0F) * dev.uwuclient.ex.s.SINE_IN_OUT.apply(var13);
            var1.pushClip(var4, var5, var11, 3.5F, 1.75F);
            var1.glow(var14 - 5.0F, var5 - 1.0F, 10.0F, 5.5F, 2.0F, 6.0F, 1040187391);
            var1.popClip();
         }
      }

      float var15 = clamp(var2.gold.value());
      if (var15 > 0.003F && var2.deathAt == -1000.0F) {
         float var16 = Math.max(1.4F, var6 * var15);
         var1.glow(var4, var5 - 0.5F, var16, 1.4F, 0.7F, 5.0F, dev.uwuclient.er.v.withAlpha(-11654, 0.45F));
         var1.roundRect(var4, var5 - 0.5F, var16, 1.4F, 0.7F, -11654);
      }

      var1.popAlpha();
   }

   private void armorStrip(dev.uwuclient.er.w var1, u.b var2, float var3) {
      boolean var4 = false;

      for (class_1799 var8 : var2.armor) {
         var4 |= !var8.method_7960();
      }

      if (var4) {
         float var12 = 2.0F;
         float var13 = (166.0F - var12 * 3.0F) / 4.0F;
         var1.pushAlpha(clamp((var2.age - 0.14F) / 0.25F));

         for (int var14 = 0; var14 < 4; var14++) {
            class_1799 var15 = var2.armor[var14];
            float var9 = flash(var3, var2.brokeAt[var14], 0.9F);
            float var10 = 7.0F + var14 * (var13 + var12) + (var9 > 0.0F ? (float)Math.sin(var3 * 60.0F) * 1.2F * var9 : 0.0F);
            var1.roundRect(var10, 44.0F, var13, 1.5F, 0.75F, var15.method_7960() ? 234881023 : 536870911);
            if (!var15.method_7960()) {
               float var11 = durability(var15);
               var1.roundRect(var10, 44.0F, Math.max(1.5F, var13 * var11), 1.5F, 0.75F, var15.method_7963() ? wear(var11) : dev.uwuclient.e7.w.TEXT_3);
            }

            if (var9 > 0.0F) {
               var1.glow(var10, 44.0F, var13, 1.5F, 0.75F, 6.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.8F * var9));
            }
         }

         var1.popAlpha();
      }
   }

   private void stats(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = var2.deathAt == -1000.0F ? 0.0F : dev.uwuclient.ex.s.STANDARD.apply(clamp((var3 - var2.deathAt - 0.15F) / 0.35F));
      if (var4 < 1.0F) {
         var1.pushAlpha(1.0F - var4);
         float var5 = this.modeProgress;
         if (var5 < 1.0F && this.previousMode != null) {
            float var6 = clamp(var5 * 1.6F);
            var1.push();
            var1.translate(0.0F, -4.0F * IN.apply(var6));
            var1.pushAlpha(1.0F - var6);
            this.chips(var1, var2, this.previousMode, this.previousCells, var3, false);
            var1.popAlpha();
            var1.pop();
         }

         float var7 = this.previousMode == null ? 1.0F : IN.apply(clamp((var5 - 0.25F) / 0.75F));
         var1.push();
         var1.translate(0.0F, 4.0F * (1.0F - var7));
         var1.pushAlpha(var7);
         this.chips(var1, var2, this.shownMode, this.cells, var3, true);
         var1.popAlpha();
         var1.pop();
         var1.popAlpha();
      }

      if (var4 > 0.0F) {
         this.eliminated(var1, var2, var4);
      }
   }

   private void chips(dev.uwuclient.er.w var1, u.b var2, dev.uwuclient.o.v.o var3, u.k[] var4, float var5, boolean var6) {
      this.cells(var2, var3, var4, var5);

      for (int var7 = 0; var7 < var4.length; var7++) {
         float var8 = var6 ? IN.apply(clamp((var2.age - 0.2F - 0.06F * var7) / 0.3F)) : 1.0F;
         if (!(var8 <= 0.01F)) {
            var1.push();
            var1.translate(0.0F, 4.0F * (1.0F - var8));
            var1.pushAlpha(var8);
            this.chip(var1, var4[var7], 7.0F + var7 * 56.666668F, 49.0F);
            var1.popAlpha();
            var1.pop();
         }
      }
   }

   private void chip(dev.uwuclient.er.w var1, u.k var2, float var3, float var4) {
      float var5 = 12.0F;
      float var6 = var4 + var5 / 2.0F;
      var1.roundRect(var3, var4, 52.666668F, var5, 4.0F, dev.uwuclient.er.v.lerp(234881023, dev.uwuclient.er.v.withAlpha(var2.accent, 0.16F), var2.flash));
      var1.roundRectOutline(
         var3, var4, 52.666668F, var5, 4.0F, 1.0F, dev.uwuclient.er.v.lerp(285212671, dev.uwuclient.er.v.withAlpha(var2.accent, 0.5F), var2.flash)
      );
      float var7 = var3 + 6.5F;
      if (var2.glow > 0.0F) {
         var1.glowCircle(var7, var6, 2.0F, 7.0F, dev.uwuclient.er.v.withAlpha(var2.iconColor, 0.45F * var2.glow));
      }

      var1.push();
      var1.scaleAround(1.0F + 0.35F * var2.bump, var7, var6);
      this.icon(var1, var2.icon, var7, var6, 7.5F, var2.iconColor);
      var1.pop();
      if (var2.ring >= 0.0F) {
         var1.ring(var7, var6, 5.4F, 1.0F, 452984831);
         var1.arc(var7, var6, 5.4F, 1.0F, -90.0F, 360.0F * var2.ring, var2.iconColor);
      }

      float var8 = var3 + 12.0F;
      float var9 = var3 + 52.666668F - 3.0F - var8;
      if (var2.effects != null) {
         this.effectIcons(var1, var2.effects, var8, var6, var9);
      } else {
         float var10 = Math.max(7.0F, Math.min(8.5F, 8.5F * var9 / Math.max(1.0F, dev.uwuclient.er.o.y.SEMIBOLD.width(var2.value, 8.5F))));
         String var11 = B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var2.value, var10, var9, 0.0F);
         var1.push();
         var1.scaleAround(1.0F + 0.2F * var2.bump, var8, var6);
         float var12 = this.text(
            var1, dev.uwuclient.er.o.y.SEMIBOLD, var11, var8, var6, var10, var2.color, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var1.pop();
         if (!var2.label.isEmpty() && var12 + 2.5F + dev.uwuclient.er.o.y.MEDIUM.width(var2.label, 6.5F) <= var9) {
            this.text(
               var1,
               dev.uwuclient.er.o.y.MEDIUM,
               var2.label,
               var8 + var12 + 2.5F,
               var6 + 0.4F,
               6.5F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }
      }
   }

   private void effectIcons(dev.uwuclient.er.w var1, List<class_6880<class_1291>> var2, float var3, float var4, float var5) {
      if (var2.isEmpty()) {
         this.text(
            var1, dev.uwuclient.er.o.y.SEMIBOLD, "None", var3, var4, 8.5F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         int var6 = (int)((var5 + 2.5F) / 10.5F);
         int var7 = var2.size() > var6 ? var6 - 1 : var2.size();

         for (int var8 = 0; var8 < var7; var8++) {
            class_6880 var9 = (class_6880)var2.get(var8);
            this.icon(var1, effectIcon(var9), var3 + 4.0F + var8 * 10.5F, var4, 8.0F, ((class_1291)var9.comp_349()).method_5556() | 0xFF000000);
         }

         if (var7 < var2.size()) {
            this.text(
               var1,
               dev.uwuclient.er.o.y.SEMIBOLD,
               "+" + (var2.size() - var7),
               var3 + var7 * 10.5F,
               var4,
               7.5F,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }
      }
   }

   private void eliminated(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = 7.0F;
      float var5 = 49.0F;
      float var6 = 166.0F;
      float var7 = var5 + 6.0F;
      var1.pushAlpha(var3);
      var1.push();
      var1.translate(0.0F, 4.0F * (1.0F - var3));
      var1.roundRectGradient(
         var4,
         var5,
         var6,
         12.0F,
         4.0F,
         0.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.2F),
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.12F)
      );
      var1.roundRectOutline(var4, var5, var6, 12.0F, 4.0F, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.45F));
      this.icon(var1, "skull", var4 + 6.5F, var7, 7.5F, dev.uwuclient.e7.w.PINK);
      var1.textGradient(
         dev.uwuclient.er.o.y.BOLD,
         "ELIMINATED",
         var4 + 12.0F,
         var7 + 0.2F,
         7.5F,
         dev.uwuclient.e7.w.PINK,
         dev.uwuclient.e7.w.MAGENTA,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.12F
      );
      StringBuilder var8 = new StringBuilder();
      if (var2.lastPops > 0) {
         var8.append(var2.lastPops).append(' ').append(B0.m90(var2.lastPops, "pop", "pops"));
      }

      if (var2.lastHits > 0) {
         var8.append(var8.isEmpty() ? "" : "  ·  ").append(var2.lastHits).append(' ').append(B0.m90(var2.lastHits, "hit", "hits"));
      }

      if (!var8.isEmpty()) {
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            var8.toString(),
            var4 + var6 - 5.0F,
            var7 + 0.3F,
            7.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var1.pop();
      var1.popAlpha();
   }

   private void floaters(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = dev.uwuclient.ex.t.MENU.speed();

      for (u.e var6 : var2.floaters) {
         float var7 = (var3 - var6.bornAt()) * var4;
         float var8 = var7 < 0.08F ? var7 / 0.08F : 1.0F - clamp((var7 - 0.55F) / 0.45F);
         float var9 = 12.0F * dev.uwuclient.ex.s.EXPO_OUT.apply(clamp(var7));
         float var10 = 1.0F + 0.3F * (1.0F - clamp(var7 / 0.15F));
         float var11 = 23.0F - var9;
         boolean var12 = var6.amount() > 0.0F;
         String var13 = (var12 ? "+" : "−") + this.health(Math.abs(var6.amount()), var2.maxHealth);
         var1.push();
         var1.scaleAround(var10, var6.x(), var11);
         var1.pushAlpha(var8);
         var1.textGlow(
            dev.uwuclient.er.o.y.BOLD, var13, var6.x(), var11, 8.5F, -1728053248, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.0F, 0.8F, 1.8F
         );
         var1.text(dev.uwuclient.er.o.y.BOLD, var13, var6.x(), var11, 8.5F, var12 ? -7670328 : -41852, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         var1.popAlpha();
         var1.pop();
      }
   }

   private void sparks(dev.uwuclient.er.w var1, u.b var2, float var3) {
      float var4 = dev.uwuclient.ex.t.MENU.speed();
      float var5 = (var3 - var2.popFlashAt) * var4 / 0.5F;
      if (var5 >= 0.0F && var5 < 1.0F) {
         float var6 = dev.uwuclient.ex.s.EXPO_OUT.apply(var5);
         var1.ring(var2.burstX, var2.burstY, 3.0F + 16.0F * var6, 1.6F * (1.0F - var5) + 0.3F, dev.uwuclient.er.v.withAlpha(-11654, 0.85F * (1.0F - var5)));
      }

      for (u.l var7 : var2.sparks) {
         float var8 = (var3 - var7.bornAt()) * var4;
         float var9 = clamp(var8 / var7.life());
         float var10 = var7.x() + var7.vx() * var8;
         float var11 = var7.y() + var7.vy() * var8 + 38.0F * var8 * var8;
         float var12 = var7.size() * (1.0F - 0.6F * var9);
         if (var9 < 0.5F) {
            var1.glowCircle(var10, var11, var12, 3.0F, dev.uwuclient.er.v.withAlpha(var7.color(), 0.5F * (1.0F - var9 * 2.0F)));
         }

         var1.circle(var10, var11, var12, dev.uwuclient.er.v.withAlpha(var7.color(), 1.0F - var9));
      }
   }

   private void cells(u.b var1, dev.uwuclient.o.v.o var2, u.k[] var3, float var4) {
      switch (var2) {
         case CRYSTAL:
            this.pops(var3[0], var1, var4);
            totem(var3[1], var1, var4);
            armor(var3[2], var1);
            break;
         case SMP:
            this.pops(var3[0], var1, var4);
            count(var3[1], "circle-dot", var1.pearls, "pearls", "pearl");
            gapples(var3[2], var1, var4);
            break;
         case MACE:
            height(var3[0], var1, var4);
            this.pops(var3[1], var1, var4);
            count(var3[2], "wind", var1.wind, "charges", "charge");
            break;
         case NETHOP:
            count(var3[0], "flask-conical", var1.potions, "pots", "pot");
            count(var3[1], "sparkle", var1.xp, "bottles", "bottle");
            this.pops(var3[2], var1, var4);
            break;
         case SWORD:
            combo(var3[0], var1, var4);
            hits(var3[1], var1);
            this.ahead(var3[2], var1);
            break;
         case AXE:
            shield(var3[0], var1, var4);
            hits(var3[1], var1);
            armor(var3[2], var1);
            break;
         case UHC:
            gapples(var3[0], var1, var4);
            count(var3[1], "bow-arrow", var1.arrowHits, "arrows", "arrow");
            armor(var3[2], var1);
            break;
         case POT:
            count(var3[0], "flask-conical", var1.potions, "pots", "pot");
            var3[1].set("sparkles", "", "", dev.uwuclient.e7.w.TEXT, accent()).effects = var1.effects;
            armor(var3[2], var1);
            break;
         case SPEAR:
            var3[0].set("gauge", String.format(Locale.ROOT, "%.1f", var1.speedShown.value()), "b/s", dev.uwuclient.e7.w.TEXT, accent());
            hits(var3[1], var1);
            this.ahead(var3[2], var1);
            break;
         default:
            var3[0].set("shield-half", Integer.toString(var1.armorPoints), "armor", dev.uwuclient.e7.w.TEXT, accent());
            var3[1]
               .set(
                  heldIcon(var1.held),
                  var1.held.method_7960() ? "Empty hand" : var1.held.method_7964().getString(),
                  "",
                  var1.held.method_7960() ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT,
                  accent()
               );
            this.ahead(var3[2], var1);
      }
   }

   private void pops(u.k var1, u.b var2, float var3) {
      var1.set("shield-plus", Integer.toString(var2.pops), B0.m90(var2.pops, "pop", "pops"), var2.pops > 0 ? -11654 : dev.uwuclient.e7.w.TEXT, -11654);
      var1.bump = var2.bump.value();
      var1.flash = flash(var3, var2.popFlashAt, 0.8F);
   }

   private static void totem(u.k var0, u.b var1, float var2) {
      if (var1.totem) {
         var0.set("circle-check", "Totem", "", dev.uwuclient.e7.w.TEXT, -7670328);
      } else {
         var0.set("circle-x", "No totem", "", dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.PINK);
         var0.accent = dev.uwuclient.e7.w.PINK;
         var0.flash = 0.25F + 0.25F * (float)Math.sin(var2 * 6.0F);
      }
   }

   private static void armor(u.k var0, u.b var1) {
      float var2 = 2.0F;

      for (class_1799 var6 : var1.armor) {
         if (!var6.method_7960() && var6.method_7963()) {
            var2 = Math.min(var2, durability(var6));
         }
      }

      if (var2 > 1.0F) {
         var0.set("shield-half", "—", "armor", dev.uwuclient.e7.w.TEXT_2, accent());
      } else {
         var0.set("shield-half", Math.round(var2 * 100.0F) + "%", "armor", wear(var2), accent());
      }
   }

   private static void combo(u.k var0, u.b var1, float var2) {
      boolean var3 = var1.combo >= 3;
      var0.set("flame", Integer.toString(var1.combo), "combo", dev.uwuclient.e7.w.TEXT, var3 ? -30116 : accent());
      var0.bump = var1.comboBump.value();
      var0.glow = var3 ? 0.6F + 0.4F * (float)Math.sin(var2 * 9.0F) : 0.0F;
   }

   private static void hits(u.k var0, u.b var1) {
      var0.set("swords", var1.hitsDealt + "–" + var1.hitsTaken, "hits", dev.uwuclient.e7.w.TEXT, accent());
   }

   private void ahead(u.k var1, u.b var2) {
      float var3 = var2.mine - (var2.health + var2.absorption);
      String var4 = (var3 >= 0.0F ? "+" : "−") + this.health(Math.abs(var3), var2.maxHealth);
      if (var3 > 0.25F) {
         var1.set("trending-up", var4, "ahead", -7670328, -7670328);
      } else if (var3 < -0.25F) {
         var1.set("trending-down", var4, "behind", dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.PINK);
      } else {
         var1.set("minus", "Even", "", dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT_2);
      }
   }

   private static void shield(u.k var0, u.b var1, float var2) {
      float var3 = var1.shieldUntil - var2;
      if (var3 > 0.0F && var1.shieldUntil != -1000.0F) {
         var0.set("shield-off", String.format(Locale.ROOT, "%.1fs", var3), "down", dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.PINK);
         var0.ring = clamp(var3 / Math.max(0.1F, var1.shieldUntil - var1.shieldFrom));
         var0.accent = dev.uwuclient.e7.w.PINK;
         var0.flash = 0.35F;
      } else if (!var1.shield) {
         var0.set("shield-off", "None", "shield", dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT_3);
      } else if (var1.blocking) {
         var0.set("shield", "Up", "shield", dev.uwuclient.e7.w.TEXT, accent());
         var0.glow = 0.6F;
      } else if (var2 - var1.shieldUntil < 0.8F) {
         var0.set("shield-check", "Ready", "", -7670328, -7670328);
         var0.accent = -7670328;
         var0.flash = 1.0F - clamp((var2 - var1.shieldUntil) / 0.8F);
      } else {
         var0.set("shield", "Down", "shield", dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT_2);
      }
   }

   private static void height(u.k var0, u.b var1, float var2) {
      float var3 = var1.heightShown.value();
      if (var3 < 0.3F) {
         var0.set("footprints", "Ground", "", dev.uwuclient.e7.w.TEXT_2, accent());
      } else if (var1.falling && var3 > 2.5F) {
         var0.set("chevrons-down", String.format(Locale.ROOT, "%.1f", var3), "m up", dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.PINK);
         var0.accent = dev.uwuclient.e7.w.PINK;
         var0.flash = 0.3F + 0.3F * (float)Math.sin(var2 * 12.0F);
      } else {
         var0.set(var1.gliding ? "feather" : "arrow-up-from-line", String.format(Locale.ROOT, "%.1f", var3), "m up", dev.uwuclient.e7.w.TEXT, accent());
      }
   }

   private static void gapples(u.k var0, u.b var1, float var2) {
      var0.set("apple", Integer.toString(var1.gapples), B0.m90(var1.gapples, "gapple", "gapples"), dev.uwuclient.e7.w.TEXT, -11654);
      var0.flash = flash(var2, var1.gappleFlashAt, 1.0F);
      var0.accent = -11654;
   }

   private static void count(u.k var0, String var1, int var2, String var3, String var4) {
      var0.set(var1, Integer.toString(var2), B0.m90(var2, var4, var3), var2 > 0 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2, accent());
   }

   private static String heldIcon(class_1799 var0) {
      if (var0.method_7960()) {
         return "hand";
      } else if (var0.method_31573(class_3489.field_42611)) {
         return "sword";
      } else if (var0.method_31573(class_3489.field_42612)) {
         return "axe";
      } else if (var0.method_31574(class_1802.field_49814)) {
         return "hammer";
      } else if (var0.method_31573(class_3489.field_63257)) {
         return "move-up-right";
      } else if (var0.method_31574(class_1802.field_8102) || var0.method_31574(class_1802.field_8399)) {
         return "bow-arrow";
      } else if (var0.method_57826(class_9334.field_56396)) {
         return "shield";
      } else if (var0.method_57826(class_9334.field_54274)) {
         return "shield-plus";
      } else if (var0.method_31574(class_1802.field_8301) || var0.method_31574(class_1802.field_23141)) {
         return "gem";
      } else if (var0.method_57826(class_9334.field_49651)) {
         return "flask-conical";
      } else if (var0.method_31574(class_1802.field_8634)) {
         return "circle-dot";
      } else if (var0.method_57826(class_9334.field_50075)) {
         return "apple";
      } else {
         return var0.method_7909() instanceof class_1747 ? "box" : "package";
      }
   }

   private static String effectIcon(class_6880<class_1291> var0) {
      if (effectIcons == null) {
         effectIcons = Map.ofEntries(
            Map.entry(class_1294.field_5904, "wind"),
            Map.entry(class_1294.field_5910, "biceps-flexed"),
            Map.entry(class_1294.field_5918, "flame"),
            Map.entry(class_1294.field_5924, "heart-pulse"),
            Map.entry(class_1294.field_5907, "shield"),
            Map.entry(class_1294.field_5898, "heart"),
            Map.entry(class_1294.field_5914, "heart"),
            Map.entry(class_1294.field_5905, "eye-off"),
            Map.entry(class_1294.field_5909, "turtle"),
            Map.entry(class_1294.field_5911, "heart-crack"),
            Map.entry(class_1294.field_5899, "biohazard"),
            Map.entry(class_1294.field_5920, "skull"),
            Map.entry(class_1294.field_5913, "arrow-big-up"),
            Map.entry(class_1294.field_5906, "feather"),
            Map.entry(class_1294.field_5925, "eye"),
            Map.entry(class_1294.field_5923, "droplets"),
            Map.entry(class_1294.field_5917, "zap")
         );
      }

      return effectIcons.getOrDefault(var0, "sparkle");
   }

   private String health(float var1, float var2) {
      String var3 = this.healthFormat.get();

      return switch (var3) {
         case "Points" -> number(var1);
         case "Percent" -> Math.round(100.0F * var1 / var2) + "%";
         default -> number(var1 / 2.0F);
      };
   }

   private static String number(float var0) {
      float var1 = Math.round(var0 * 10.0F) / 10.0F;
      return var1 == (int)var1 ? Integer.toString((int)var1) : String.format(Locale.ROOT, "%.1f", var1);
   }

   private static String distance(float var0) {
      return var0 >= 10.0F ? Math.round(var0) + " m" : String.format(Locale.ROOT, "%.1f m", var0);
   }

   private static float durability(class_1799 var0) {
      return var0.method_7963() ? 1.0F - (float)var0.method_7919() / var0.method_7936() : 1.0F;
   }

   private static int wear(float var0) {
      return var0 > 0.5F ? dev.uwuclient.er.v.lerp(-11654, -7670328, (var0 - 0.5F) * 2.0F) : dev.uwuclient.er.v.lerp(-41852, -11654, var0 * 2.0F);
   }

   private static float flash(float var0, float var1, float var2) {
      if (var1 == -1000.0F) {
         return 0.0F;
      } else {
         float var3 = (var0 - var1) * dev.uwuclient.ex.t.MENU.speed() / var2;
         return !(var3 < 0.0F) && !(var3 >= 1.0F) ? (1.0F - var3) * (1.0F - var3) : 0.0F;
      }
   }

   private static float clamp(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private static final class b {
      final class_1309 entity;
      final boolean sample;
      final UUID uuid;
      float acquiredAt;
      float age;
      float leaving;
      boolean fresh = true;
      String name = "";
      class_2960 skin;
      String icon = "user";
      String kind = "PLAYER";
      boolean player;
      float health;
      float maxHealth = 20.0F;
      float absorption;
      float distance;
      float speed;
      float height;
      float mine;
      boolean falling;
      boolean gliding;
      boolean totem;
      boolean shield;
      boolean blocking;
      final class_1799[] armor = new class_1799[]{class_1799.field_8037, class_1799.field_8037, class_1799.field_8037, class_1799.field_8037};
      int armorPoints;
      class_1799 held = class_1799.field_8037;
      final List<class_6880<class_1291>> effects = new ArrayList<>();
      int pops;
      int hitsDealt;
      int hitsTaken;
      int combo;
      int potions;
      int xp;
      int pearls;
      int wind;
      int arrowHits;
      int gapples;
      int lastPops;
      int lastHits;
      float popAt = -1000.0F;
      float gappleAt = -1000.0F;
      float shieldFrom = -1000.0F;
      float shieldUntil = -1000.0F;
      float diedAt = -1000.0F;
      final float[] brokeAt = new float[]{-1000.0F, -1000.0F, -1000.0F, -1000.0F};
      final dev.uwuclient.ex.z bar = new dev.uwuclient.ex.z(0.0F, 170.0F, 26.0F);
      final dev.uwuclient.ex.z gold = new dev.uwuclient.ex.z(0.0F, 170.0F, 26.0F);
      final dev.uwuclient.ex.z bump = new dev.uwuclient.ex.z(0.0F, 320.0F, 14.0F);
      final dev.uwuclient.ex.z comboBump = new dev.uwuclient.ex.z(0.0F, 320.0F, 14.0F);
      final dev.uwuclient.ex.z speedShown = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z heightShown = dev.uwuclient.ex.z.smooth(0.0F);
      float ghost;
      float ghostHold = -1000.0F;
      float lastHealth = Float.NaN;
      float hurtAt = -1000.0F;
      float healAt = -1000.0F;
      float shakeAt = -1000.0F;
      float shakeAmp;
      float popFlashAt = -1000.0F;
      float gappleFlashAt = -1000.0F;
      float deathAt = -1000.0F;
      float seenPopAt = -1000.0F;
      float seenDiedAt = -1000.0F;
      float seenGappleAt = -1000.0F;
      int seenCombo;
      float healthEnd = 71.0F;
      float burstX;
      float burstY;
      double worldX;
      double worldY;
      double worldZ;
      float bodyHeight;
      float bodyHalf;
      boolean located;
      final List<u.e> floaters = new ArrayList<>();
      final List<u.l> sparks = new ArrayList<>();

      b(class_1309 var1, float var2) {
         this.entity = var1;
         this.sample = var1 == null;
         this.uuid = var1 == null ? u.SAMPLE : var1.method_5667();
         this.acquiredAt = var2;
      }
   }

   private record e(float amount, float bornAt, float x) {
   }

   private static final class k {
      String icon = "";
      String value = "";
      String label = "";
      int color;
      int iconColor;
      int accent;
      float bump;
      float glow;
      float flash;
      float ring = -1.0F;
      List<class_6880<class_1291>> effects;

      u.k set(String var1, String var2, String var3, int var4, int var5) {
         this.icon = var1;
         this.value = var2;
         this.label = var3;
         this.color = var4;
         this.iconColor = var5;
         this.accent = var5;
         this.bump = 0.0F;
         this.glow = 0.0F;
         this.flash = 0.0F;
         this.ring = -1.0F;
         this.effects = null;
         return this;
      }
   }

   private record l(float x, float y, float vx, float vy, float bornAt, float life, int color, float size) {
   }
}
