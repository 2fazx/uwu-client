package dev.uwuclient.o.i;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_1068;
import net.minecraft.class_11786;
import net.minecraft.class_12137;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_742;
import net.minecraft.class_9296;

public final class z extends dev.uwuclient.o.p {
   public static final String NOTIFICATION = "Notification";
   public static final String CHAT = "Chat";
   public static final String OFF = "Off";
   private static final float PAD = 7.0F;
   private static final float BADGE = 15.0F;
   private static final float LIST = 29.0F;
   private static final float ROW = 19.0F;
   private static final float FACE = 13.0F;
   private static final float FACE_R = 3.5F;
   private static final float NAME = 8.5F;
   private static final float NAME_MAX = 92.0F;
   private static final float MARK = 8.0F;
   private static final float INFO = 6.5F;
   private static final float CHIP_H = 10.0F;
   private static final float CHIP_TEXT = 5.6F;
   private static final float MORE = 12.0F;
   private static final float BOTTOM = 4.0F;
   private static final float MIN_W = 150.0F;
   private static final float R = 9.0F;
   private static final float ENTER = 0.46F;
   private static final float EXIT = 0.3F;
   private static final float GREET = 1.9F;
   private static final float ROLL = 0.34F;
   private static final float TURN = 0.42F;
   private static final dev.uwuclient.ex.s IN = dev.uwuclient.ex.s.EMPHASIZED;
   private static final dev.uwuclient.ex.s OUT = dev.uwuclient.ex.s.ACCELERATE;
   private static final dev.uwuclient.ex.s POP = dev.uwuclient.ex.s.bezier(0.34F, 1.45F, 0.64F, 1.0F);
   private static final int MINT = -8523576;
   private static final int LIVE = -34122;
   private static final int LILAC = -3954945;
   private static final int GHOST = -30005;
   private static final String STAR = "★";
   private static final String SAMPLE_PLACE = "NA East 12";
   public final dev.uwuclient.eb.k.v staff = this.section("Roles")
      .bool("staff", "Staff", "Donut SMP's staff, every rank: the green star, the Team's purple one and the owner", true);
   public final dev.uwuclient.eb.k.v media = this.bool("media", "Media", "Donut SMP's media: the pink camera", true);
   public final dev.uwuclient.eb.k.v faces = this.section("List").bool("faces", "Faces", "Each one's face", true);
   public final dev.uwuclient.eb.k.v ranks = this.bool("ranks", "Ranks", "Their rank, in the colour of their role", true);
   public final dev.uwuclient.eb.k.v distance = this.bool(
      "distance",
      "Distance",
      "How far away the ones near you are, with an arrow that points at them; \"Here\" for the ones elsewhere on your goliath, or when the others were last seen here",
      true
   );
   public final dev.uwuclient.eb.k.t rows = this.number(
      "list_rows", "Rows", "How many the card shows before \"+N more\"", 12.0, 1.0, 40.0, 1.0, dev.uwuclient.eb.k.t.j.INTEGER
   );
   public final dev.uwuclient.eb.k.y alert = this.section("Alerts")
      .mode("alert", "Alert", "What tells you when staff or media come to your goliath while you are on it", "Notification", "Notification", "Chat", "Off");
   public final dev.uwuclient.eb.k.v sound = this.bool("sound", "Sound", "A soft chime with the alert", true);
   public final dev.uwuclient.eb.k.v report = this.bool("report", "Landing report", "On every goliath you come to, what the check found there", true);
   public final dev.uwuclient.eb.k.l apiKey;
   private final dev.uwuclient.o4.f watch = new dev.uwuclient.o4.f();
   private final Map<String, z.f> list = new LinkedHashMap<>();
   private final List<z.f> order = new ArrayList<>();
   private final dev.uwuclient.ex.z width = new dev.uwuclient.ex.z(150.0F, 300.0F, 34.0F);
   private final dev.uwuclient.ex.z pillWidth = new dev.uwuclient.ex.z(0.0F, 320.0F, 34.0F);
   private final dev.uwuclient.ex.z more = dev.uwuclient.ex.z.smooth(0.0F);
   private final Map<String, class_742> near = new HashMap<>();
   private boolean sized;
   private long stepped = -1L;
   private float clock;
   private float listHeight;
   private int total;
   private int hidden;
   private final z.j staffCount = new z.j();
   private final z.j mediaCount = new z.j();
   private final z.j wantedCount = new z.j();
   private z.y pill = z.y.CLEAR;
   private z.y pillBefore = z.y.CLEAR;
   private float pillAt = -10.0F;
   private String place = "";
   private String placeBefore = "";
   private boolean placeIsName;
   private boolean placeBeforeIsName;
   private float placeAt = -10.0F;
   private int badge = -3954945;
   private int badgeBefore = -3954945;
   private float checkShown;
   private int greetColor = -3954945;
   private float greetAt = -10.0F;
   private boolean idle = true;
   private static List<dev.uwuclient.o4.f.d> samples;
   private static long samplesAt;
   private static final Map<String, class_9296> PROFILES = new HashMap<>();
   private static boolean frozen;
   private static float stepBy;
   private static Runnable filming;

   public z() {
      super("goliath_checker", "Goliath Checker", "Whether Donut SMP's staff or media are on the goliath you are on", "castle", 0.0, 0.62);
      this.sound.visibleWhen(() -> !this.alert.is("Off"));
      this.report.visibleWhen(() -> !this.alert.is("Off"));
      this.section("Donut SMP API");
      this.add(dev.uwuclient.o4.h.API_AUTO);
      this.apiKey = this.add(dev.uwuclient.o4.h.API_KEY);
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      dev.uwuclient.o4.b.install();
   }

   @Override
   protected void onDisable() {
      this.watch.clear();
      this.list.clear();
      this.order.clear();
      this.staffCount.value = this.mediaCount.value = this.wantedCount.value = -1;
      this.place = this.placeBefore = "";
      this.sized = false;
   }

   private void tick(class_310 var1) {
      dev.uwuclient.o4.b.tick();
      if (!this.enabled()) {
         if (!this.idle) {
            this.watch.clear();
            this.idle = true;
         }
      } else {
         this.idle = false;
         List var2 = this.watch.tick(var1, this.staff.enabled(), this.media.enabled());
         if (!var2.isEmpty()) {
            this.alert(var1, var2);
         }

         dev.uwuclient.o4.f.g var3 = this.watch.takeReport();
         if (var3 != null) {
            this.report(var1, var3);
         }
      }
   }

   private void alert(class_310 var1, List<dev.uwuclient.o4.f.d> var2) {
      if (!this.alert.is("Off") && var1.field_1724 != null) {
         if (this.alert.is("Chat")) {
            for (dev.uwuclient.o4.f.d var4 : var2) {
               var1.field_1724.method_7353(chatLine(var4), false);
            }
         } else if (var2.size() == 1) {
            dev.uwuclient.o4.f.d var6 = (dev.uwuclient.o4.f.d)var2.getFirst();
            dev.uwuclient.o.d.push(var6.shown(), var6.label() + " · " + B0.m50("on your goliath"), icon(var6.role()), false);
         } else {
            boolean var7 = var2.stream().anyMatch(var0 -> var0.role() == dev.uwuclient.o4.l.r.STAFF);
            StringBuilder var8 = new StringBuilder();

            for (int var5 = 0; var5 < Math.min(3, var2.size()); var5++) {
               var8.append(var5 == 0 ? "" : ", ").append(((dev.uwuclient.o4.f.d)var2.get(var5)).shown());
            }

            if (var2.size() > 3) {
               var8.append(" +").append(var2.size() - 3);
            }

            boolean var9 = var2.stream().anyMatch(var0 -> var0.role() == dev.uwuclient.o4.l.r.MEDIA);
            dev.uwuclient.o.d.push(
               B0.m50(var7 ? "Staff on your goliath" : (var9 ? "Media on your goliath" : "Players you look for on your goliath")),
               var8.toString(),
               icon(var7 ? dev.uwuclient.o4.l.r.STAFF : (var9 ? dev.uwuclient.o4.l.r.MEDIA : dev.uwuclient.o4.l.r.WANTED)),
               false
            );
         }

         if (this.sound.enabled()) {
            B0.m37(dev.uwuclient.or.h.STAFF_ALERT);
         }
      }
   }

   private void report(class_310 var1, dev.uwuclient.o4.f.g var2) {
      if (this.report.enabled() && !this.alert.is("Off") && var1.field_1724 != null) {
         int var3 = 0;
         int var4 = 0;
         int var5 = 0;

         for (dev.uwuclient.o4.f.d var7 : var2.members()) {
            if (var7.role() == dev.uwuclient.o4.l.r.STAFF) {
               var3++;
            } else if (var7.role() == dev.uwuclient.o4.l.r.MEDIA) {
               var4++;
            } else {
               var5++;
            }
         }

         if (this.media.enabled()) {
            var4 += var2.unnamed();
         }

         int var11 = var3 + var4 + var5;
         boolean var8 = this.staff.enabled() == this.media.enabled();
         String var12;
         if (var11 == 0 && dev.uwuclient.o4.o.parse(var2.place()) != null && dev.uwuclient.o4.k.inUse()) {
            var12 = B0.m50(
               var8
                  ? "All clear: no staff or media on this goliath"
                  : (this.staff.enabled() ? "All clear: no staff on this goliath" : "All clear: no media on this goliath")
            );
         } else if (var11 == 0 && dev.uwuclient.o4.o.parse(var2.place()) != null) {
            var12 = B0.m50(var8 ? "No staff or media seen here" : (this.staff.enabled() ? "No staff seen here" : "No media seen here"));
         } else if (var11 == 0) {
            var12 = B0.m50(
               var8 ? "All clear: no staff or media near you" : (this.staff.enabled() ? "All clear: no staff near you" : "All clear: no media near you")
            );
         } else {
            ArrayList var9 = new ArrayList();
            if (var3 > 0) {
               var9.add(B0.m50("Staff") + ": " + var3);
            }

            if (var4 > 0) {
               var9.add(B0.m50("Media") + ": " + var4);
            }

            if (var5 > 0) {
               var9.add(B0.m50("Wanted") + ": " + var5);
            }

            var12 = String.join(" · ", var9);
         }

         String var13 = dev.uwuclient.o4.o.parse(var2.place()) != null ? var2.place() : B0.m50(var2.place());
         if (this.alert.is("Chat")) {
            class_5250 var10 = class_2561.method_43470("✦ ").method_54663(B0.m32(-3954945) & 16777215);
            var10.method_10852(class_2561.method_43470(var13).method_27692(class_124.field_1068));
            var10.method_10852(class_2561.method_43470(": " + var12).method_54663((var11 == 0 ? -8523576 : -34122) & 16777215));
            var1.field_1724.method_7353(var10, false);
         } else {
            dev.uwuclient.o.d.push(var13, var12, "castle", var11 == 0);
         }

         if (var11 > 0 && this.sound.enabled()) {
            B0.m37(dev.uwuclient.or.h.STAFF_ALERT);
         }
      }
   }

   private static class_5250 chatLine(dev.uwuclient.o4.f.d var0) {
      int var1 = color(var0) & 16777215;
      class_5250 var2 = class_2561.method_43470("✦ ").method_54663(B0.m32(-3954945) & 16777215);
      var2.method_10852(
         class_2561.method_43470(
               (var0.role() == dev.uwuclient.o4.l.r.STAFF ? "★" : (var0.role() == dev.uwuclient.o4.l.r.WANTED ? "◎" : new String(Character.toChars(128249))))
                  + " "
                  + var0.label()
                  + " "
            )
            .method_54663(var1)
      );
      var2.method_10852(class_2561.method_43470(var0.name()).method_27692(class_124.field_1068));
      var2.method_10852(class_2561.method_43470(" " + B0.m50("is on your goliath")).method_27692(class_124.field_1080));
      return var2;
   }

   private static String icon(dev.uwuclient.o4.l.r var0) {
      return var0 == dev.uwuclient.o4.l.r.STAFF ? "shield-user" : (var0 == dev.uwuclient.o4.l.r.WANTED ? "user-search" : "video");
   }

   private static int color(dev.uwuclient.o4.f.d var0) {
      int var1 = var0.color() != 0 ? var0.color() : dev.uwuclient.o4.l.color(var0.role(), var0.rank());
      return dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var1 | 0xFF000000, -1, 0.2F), B0.m32(-3954945), 0.14F);
   }

   private static boolean ghost(dev.uwuclient.o4.f.d var0) {
      return var0.role() == dev.uwuclient.o4.l.r.STAFF && (var0.spectator() || !var0.listed());
   }

   private List<dev.uwuclient.o4.f.d> members(dev.uwuclient.o.t var1) {
      List var2 = this.watch.members();
      return !var2.isEmpty() || this.watch.byHand() || this.onDonut() || !var1.editing && var1.live() ? var2 : samples();
   }

   private boolean onDonut() {
      dev.uwuclient.o4.f.r var1 = this.watch.place();
      return var1 == dev.uwuclient.o4.f.r.GOLIATH || var1 == dev.uwuclient.o4.f.r.OFF_MAP || var1 == dev.uwuclient.o4.f.r.END;
   }

   private static List<dev.uwuclient.o4.f.d> samples() {
      long var0 = System.currentTimeMillis();
      if (samples == null || var0 - samplesAt > 30000L) {
         samplesAt = var0;
         samples = List.of(
            sample("Kai", dev.uwuclient.o4.l.r.STAFF, 5, dev.uwuclient.o4.f.v.NEAR, 48.0F, false, var0),
            sample("Juno", dev.uwuclient.o4.l.r.STAFF, 7, dev.uwuclient.o4.f.v.NEAR, 77.0F, true, var0),
            sample("Zuri", dev.uwuclient.o4.l.r.MEDIA, 9, dev.uwuclient.o4.f.v.LIST, 0.0F, false, var0),
            sample("Ivy", dev.uwuclient.o4.l.r.MEDIA, 9, dev.uwuclient.o4.f.v.SEEN, 0.0F, false, var0)
         );
      }

      return samples;
   }

   private static dev.uwuclient.o4.f.d sample(String var0, dev.uwuclient.o4.l.r var1, int var2, dev.uwuclient.o4.f.v var3, float var4, boolean var5, long var6) {
      UUID var8 = UUID.nameUUIDFromBytes(("uwuclient:goliath-sample:" + var0).getBytes(StandardCharsets.UTF_8));
      class_2960 var9 = class_1068.method_4648(var8).comp_1626().comp_3627();
      return new dev.uwuclient.o4.f.d(
         var0,
         var0,
         var8,
         var1,
         var2,
         dev.uwuclient.o4.l.title(var2, var1),
         var3,
         var4,
         var3 == dev.uwuclient.o4.f.v.SEEN ? var6 - 240000L : var6,
         !var5,
         false,
         false,
         -1.0F,
         var9,
         0
      );
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      return this.onDonut() || this.watch.byHand() || !this.list.isEmpty();
   }

   private void step(dev.uwuclient.o.t var1) {
      long var2 = dev.uwuclient.er.t.get().frame();
      if (var2 != this.stepped) {
         this.stepped = var2;
         if (filming != null) {
            filming.run();
         }

         float var4 = var1.dt;
         if (frozen) {
            var4 = stepBy;
            stepBy = 0.0F;
         }

         this.clock += var4;
         float var5 = dev.uwuclient.ex.t.PANEL.dt(var4);
         this.near.clear();
         if (var1.mc.field_1687 != null) {
            for (class_742 var7 : var1.mc.field_1687.method_18456()) {
               if (var7 != var1.mc.field_1724) {
                  this.near.put(var7.method_7334().name().toLowerCase(Locale.ROOT), var7);
               }
            }
         }

         List<dev.uwuclient.o4.f.d> var23 = this.members(var1);
         boolean var24 = var23 == samples;
         int var8 = Math.min(var23.size(), Math.max(1, this.rows.intValue()));
         this.total = var23.size();
         int var9 = !var24 && this.media.enabled() && !this.watch.checking() ? this.watch.unnamed() : 0;
         this.hidden = var23.size() - var8 + var9;

         for (z.f var11 : this.list.values()) {
            var11.wanted = false;
         }

         int var25 = 0;
         int var26 = 0;

         while (var26 < var8) {
            dev.uwuclient.o4.f.d var12 = (dev.uwuclient.o4.f.d)var23.get(var26);
            z.f var13 = this.list.get(var12.key());
            if (var13 == null) {
               var13 = new z.f(var12);
               var13.greet = !var24 && var12.arrived() >= 0.0F && var1.time - var12.arrived() < 2.5F;
               var13.delay = var13.greet ? 0.0F : 0.05F / dev.uwuclient.ex.t.CASCADE.speed() * var25++;
               if (var13.greet) {
                  this.greetColor = color(var12);
                  this.greetAt = this.clock;
               }

               this.list.put(var12.key(), var13);
            }

            var13.member = var12;
            var13.wanted = true;
            var13.index = var26++;
         }

         float var27 = var5 / 0.46F;
         float var28 = var5 / 0.3F;
         Iterator var29 = this.list.values().iterator();

         while (var29.hasNext()) {
            z.f var14 = (z.f)var29.next();
            if (var14.wanted) {
               if (var14.delay > 0.0F) {
                  var14.delay -= var5;
               } else {
                  var14.appear = Math.min(1.0F, var14.appear + var27);
                  var14.age += var5;
               }
            } else {
               var14.appear -= var28;
               if (var14.appear <= 0.0F) {
                  var29.remove();
                  continue;
               }
            }

            var14.ghost.target(ghost(var14.member) ? 1.0F : 0.0F).update(var5);
         }

         this.order.clear();
         this.order.addAll(this.list.values());
         this.order.sort(Comparator.<z.f>comparingInt(var0 -> var0.index).thenComparing(var0 -> var0.wanted));
         float var30 = 0.0F;

         for (z.f var16 : this.order) {
            if (!var16.placed) {
               var16.placed = true;
            } else if (var16.index != var16.lastIndex) {
               var16.shift.snap(var16.y() - var30);
            }

            var16.layout = var30;
            var16.lastIndex = var16.index;
            var16.shift.target(0.0F).update(var5);
            var30 += 19.0F * height(var16);
         }

         this.listHeight = var30;
         this.more.target(this.hidden > 0 ? 1.0F : 0.0F).update(var5);
         String var31 = var24 ? "NA East 12" : this.watch.label();
         if (!var31.equals(this.place)) {
            this.placeBefore = this.place;
            this.placeBeforeIsName = this.placeIsName;
            this.place = var31;
            this.placeIsName = dev.uwuclient.o4.o.parse(var31) != null;
            this.placeAt = this.sized && !this.placeBefore.isEmpty() ? this.clock : -10.0F;
            this.badgeBefore = this.placeAt < 0.0F ? this.badgeColor(var24) : this.badge;
            this.badge = this.badgeColor(var24);
         }

         int var32 = 0;
         int var17 = var9;
         int var18 = 0;

         for (dev.uwuclient.o4.f.d var20 : var23) {
            if (var20.role() == dev.uwuclient.o4.l.r.STAFF) {
               var32++;
            } else if (var20.role() == dev.uwuclient.o4.l.r.MEDIA) {
               var17++;
            } else {
               var18++;
            }
         }

         this.wantedCount.set(var18, this.clock, this.sized);
         this.staffCount.set(var32, this.clock, this.sized);
         this.mediaCount.set(var17, this.clock, this.sized);
         z.y var33 = !var24 && this.watch.checking() ? z.y.CHECKING : (this.total + var9 > 0 ? z.y.LIVE : (var24 ? z.y.CLEAR : this.quiet()));
         if (var33 != this.pill) {
            this.pillBefore = this.pill;
            this.pill = var33;
            this.pillAt = this.sized ? this.clock : -10.0F;
            if (var33 == z.y.CHECKING) {
               this.checkShown = 0.0F;
            }
         }

         float var34 = var24 ? 1.0F : this.watch.checked();
         this.checkShown = this.checkShown + (var34 - this.checkShown) * Math.min(1.0F, var4 * 9.0F);
         float var21 = this.pillTarget();
         float var22 = this.widthTarget(var21);
         if (!this.sized) {
            this.width.snap(var22);
            this.pillWidth.snap(var21);
            this.sized = true;
         } else {
            this.width.target(var22).update(var5);
            this.pillWidth.target(var21).update(var5);
         }
      }
   }

   private z.y quiet() {
      if (this.watch.place() == dev.uwuclient.o4.f.r.GOLIATH && !this.watch.byHand()) {
         return dev.uwuclient.o4.k.inUse() ? z.y.CLEAR : z.y.NONE;
      } else {
         return z.y.CLEAR;
      }
   }

   private int badgeColor(boolean var1) {
      dev.uwuclient.o4.o.p var2 = var1 ? dev.uwuclient.o4.o.parse("NA East 12") : this.watch.goliath();
      return var2 != null ? var2.region().color : -3954945;
   }

   private static float height(z.f var0) {
      return dev.uwuclient.ex.s.STANDARD.apply(clamp(var0.appear));
   }

   private float cardHeight() {
      float var1 = Math.min(1.0F, this.listHeight / 19.0F);
      return 29.0F + this.listHeight + 4.0F * var1 + 12.0F * this.more.value();
   }

   private float widthTarget(float var1) {
      float var2 = Math.max(dev.uwuclient.er.o.y.BOLD.width(this.caption(), 5.2F, 0.12F), this.placeWidth(this.place, this.placeIsName));
      float var3 = 28.0F + var2 + 12.0F + var1 + 7.0F;

      for (z.f var5 : this.list.values()) {
         if (var5.wanted) {
            var3 = Math.max(var3, this.rowWidth(var5.member));
         }
      }

      return Math.max(150.0F, var3);
   }

   private float placeWidth(String var1, boolean var2) {
      if (var2) {
         B0.m35();
      }

      float var3 = dev.uwuclient.er.o.y.SEMIBOLD.width(var1, 8.0F);
      if (var2) {
         B0.m36();
      }

      return var3;
   }

   private String caption() {
      return this.placeIsName ? "GOLIATH" : "DONUT SMP";
   }

   private float rowWidth(dev.uwuclient.o4.f.d var1) {
      float var2 = 7.0F + (this.faces.enabled() ? 19.0F : 0.0F) + 8.0F + 3.0F;
      B0.m35();
      var2 += Math.min(92.0F, dev.uwuclient.er.o.y.SEMIBOLD.width(var1.shown(), 8.5F));
      if (this.ranks.enabled()) {
         var2 += 10.0F + chipWidth(var1.label());
      }

      B0.m36();
      if (!this.faces.enabled() && ghost(var1)) {
         var2 += 10.0F;
      }

      if (this.distance.enabled()) {
         var2 += (this.ranks.enabled() ? 6 : 10) + infoWidth(var1.how());
      }

      return var2 + 7.0F;
   }

   private static float infoWidth(dev.uwuclient.o4.f.v var0) {
      if (var0 == dev.uwuclient.o4.f.v.NEAR) {
         return 8.0F + dev.uwuclient.er.o.y.MEDIUM.width("888 m", 6.5F);
      } else if (var0 == dev.uwuclient.o4.f.v.API) {
         return 8.0F + dev.uwuclient.er.o.y.MEDIUM.width("API", 6.5F);
      } else {
         return var0 == dev.uwuclient.o4.f.v.LIST
            ? 8.0F + dev.uwuclient.er.o.y.MEDIUM.width("Here", 6.5F)
            : 8.0F + Math.max(dev.uwuclient.er.o.y.MEDIUM.width("10m ago", 6.5F), dev.uwuclient.er.o.y.MEDIUM.width("just now", 6.5F));
      }
   }

   private static float chipWidth(String var0) {
      return dev.uwuclient.er.o.y.BOLD.width(var0.toUpperCase(Locale.ROOT), 5.6F, 0.06F) + 9.0F;
   }

   private float pillTarget() {
      return switch (this.pill) {
         case CLEAR -> 16.5F + dev.uwuclient.er.o.y.MEDIUM.width("All clear", 6.5F) + 7.0F;
         case NONE -> 16.5F + dev.uwuclient.er.o.y.MEDIUM.width("None seen", 6.5F) + 7.0F;
         case CHECKING -> 16.5F + dev.uwuclient.er.o.y.MEDIUM.width("Checking", 6.5F) + 7.0F;
         case LIVE -> 6.0F + this.liveWidth() + 7.0F;
      };
   }

   private float liveWidth() {
      float var1 = 0.0F;
      if (this.staffCount.value > 0) {
         var1 += 8.5F + dev.uwuclient.er.o.y.SEMIBOLD.width(Integer.toString(this.staffCount.value), 7.0F);
      }

      if (this.mediaCount.value > 0) {
         var1 += (var1 > 0.0F ? 7 : 0) + 7 + 2.5F + dev.uwuclient.er.o.y.SEMIBOLD.width(Integer.toString(this.mediaCount.value), 7.0F);
      }

      if (this.wantedCount.value > 0) {
         var1 += (var1 > 0.0F ? 7 : 0) + 7 + 2.5F + dev.uwuclient.er.o.y.SEMIBOLD.width(Integer.toString(this.wantedCount.value), 7.0F);
      }

      return var1;
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.step(var1);
      var2[0] = this.width.value();
      var2[1] = this.cardHeight();
   }

   @Override
   protected float cornerRadius() {
      return 9.0F;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      this.step(var2);
      float var3 = this.width.value();
      float var4 = this.cardHeight();
      this.panel(var1, 0.0F, 0.0F, var3, var4, 9.0F);
      this.header(var1, var3);
      float var5 = Math.min(1.0F, this.listHeight / 19.0F);
      if (var5 > 0.005F) {
         float var6 = 25.5F;
         float var7 = (var3 - 14.0F) / 2.0F;
         var1.pushAlpha(var5);
         var1.line(7.0F, var6, 7.0F + var7, var6, 1.0F, 16777215, 520093695);
         var1.line(7.0F + var7, var6, var3 - 7.0F, var6, 1.0F, 520093695, 16777215);
         var1.popAlpha();
      }

      boolean var9 = this.rightSide(var2);
      var1.pushClip(0.0F, 0.0F, var3, var4, 9.0F);

      for (z.f var8 : this.order) {
         this.greeting(var1, var8, var3);
      }

      for (z.f var13 : this.order) {
         this.row(var1, var2, var13, var3, var9);
      }

      var1.popClip();
      float var12 = this.more.value();
      if (var12 > 0.01F && this.hidden > 0) {
         var1.pushAlpha(var12);
         float var14 = 7.0F + (this.faces.enabled() ? 19.0F : 0.0F);
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            "+" + this.hidden + " more",
            var14,
            29.0F + this.listHeight + 6.0F - 1.0F,
            7.0F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
      }
   }

   private void header(dev.uwuclient.er.w var1, float var2) {
      float var3 = 14.5F;
      float var4 = 7.0F;
      float var5 = 7.0F;
      float var6 = clamp((this.clock - this.placeAt) / 0.42F);
      int var7 = dev.uwuclient.er.v.lerp(this.badgeBefore, this.badge, dev.uwuclient.ex.s.SMOOTHSTEP.apply(var6));
      float var8 = this.clock - this.greetAt;
      float var9 = var8 >= 0.0F && var8 < 1.3F ? 1.0F - var8 / 1.3F : 0.0F;
      float var10 = var8 >= 0.0F && var8 < 0.45F ? (float)Math.sin(Math.PI * var8 / 0.45F) : 0.0F;
      float var11 = this.clock - this.placeAt;
      if (var11 >= 0.0F && var11 < 0.45F) {
         var10 = Math.max(var10, (float)Math.sin(Math.PI * var11 / 0.45F));
      }

      var1.push();
      var1.scaleAround(1.0F + 0.1F * var10, var4 + 7.5F, var3);
      var1.glow(var4, var5, 15.0F, 15.0F, 4.5F, 7.0F, dev.uwuclient.er.v.withAlpha(var7, 0.26F));
      if (var9 > 0.0F) {
         var1.glow(var4, var5, 15.0F, 15.0F, 4.5F, 13.0F, dev.uwuclient.er.v.withAlpha(this.greetColor, 0.6F * var9 * var9));
      }

      var1.roundRectGradient(
         var4,
         var5,
         15.0F,
         15.0F,
         4.5F,
         135.0F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.INDIGO, var7, 0.6F),
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, var7, 0.3F)
      );
      var1.roundRectCorners(var4, var5, 15.0F, 15.0F, 4.5F, 822083583, 419430399, 16777215, 16777215);
      this.icon(var1, "castle", var4 + 7.5F, var3, 9.5F, dev.uwuclient.e7.w.TEXT);
      var1.pop();
      float var12 = var4 + 15.0F + 6.0F;
      int var13 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, var7, 0.45F);
      if (this.needsShadow()) {
         var1.textGlow(
            dev.uwuclient.er.o.y.BOLD,
            this.caption(),
            var12,
            var3 - 3.9F + 0.36F,
            5.2F,
            dev.uwuclient.er.v.withAlpha(-16777216, 0.75F * dev.uwuclient.er.v.alpha(var13) / 255.0F),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE,
            0.12F,
            0.6F,
            1.6F
         );
      }

      var1.text(dev.uwuclient.er.o.y.BOLD, this.caption(), var12, var3 - 3.9F, 5.2F, var13, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.12F);
      float var14 = this.pillWidth.value();
      var1.pushClip(var12 - 2.0F, var3 - 0.8F, Math.max(10.0F, var2 - 7.0F - var14 - 4.0F - (var12 - 2.0F)), 9.6F);
      float var15 = var3 + 3.6F;
      if (var6 < 1.0F && !this.placeBefore.isEmpty()) {
         float var16 = IN.apply(clamp(var6 * 1.4F));
         var1.pushAlpha(1.0F - clamp(var6 * 1.8F));
         this.place(var1, this.placeBefore, this.placeBeforeIsName, var12, var15 - 7.0F * var16);
         var1.popAlpha();
      }

      float var17 = var6 < 1.0F ? IN.apply(clamp((var6 - 0.18F) / 0.82F)) : 1.0F;
      var1.pushAlpha(var17);
      this.place(var1, this.place, this.placeIsName, var12, var15 + 7.0F * (1.0F - var17));
      var1.popAlpha();
      var1.popClip();
      this.pill(var1, var2 - 7.0F, var3);
   }

   private void place(dev.uwuclient.er.w var1, String var2, boolean var3, float var4, float var5) {
      if (var3) {
         B0.m35();
      }

      this.text(var1, dev.uwuclient.er.o.y.SEMIBOLD, var2, var4, var5, 8.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      if (var3) {
         B0.m36();
      }
   }

   private void pill(dev.uwuclient.er.w var1, float var2, float var3) {
      float var4 = this.pillWidth.value();
      float var5 = 12.0F;
      float var6 = var2 - var4;
      float var7 = clamp((this.clock - this.pillAt) / 0.4F);
      int var8 = dev.uwuclient.er.v.lerp(pillColor(this.pillBefore), pillColor(this.pill), dev.uwuclient.ex.s.SMOOTHSTEP.apply(var7));
      var1.roundRect(var6, var3 - var5 / 2.0F, var4, var5, var5 / 2.0F, dev.uwuclient.er.v.withAlpha(var8, 0.13F));
      var1.roundRectOutline(var6, var3 - var5 / 2.0F, var4, var5, var5 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var8, 0.3F));
      var1.pushClip(var6, var3 - var5 / 2.0F, var4, var5, var5 / 2.0F);
      float var9 = this.pill.ordinal() > this.pillBefore.ordinal() ? 1.0F : -1.0F;
      float var10 = clamp(var7 * 1.8F);
      float var11 = IN.apply(clamp((var7 - 0.22F) / 0.78F));
      if (var7 < 1.0F) {
         var1.pushAlpha(1.0F - var10);
         this.pillContent(var1, this.pillBefore, var6, var3 - 6.0F * var9 * IN.apply(var10));
         var1.popAlpha();
      }

      var1.pushAlpha(var11);
      this.pillContent(var1, this.pill, var6, var3 + 6.0F * var9 * (1.0F - var11));
      var1.popAlpha();
      var1.popClip();
   }

   private static int pillColor(z.y var0) {
      return switch (var0) {
         case CLEAR, NONE -> -8523576;
         case CHECKING -> -3954945;
         case LIVE -> -34122;
      };
   }

   private void pillContent(dev.uwuclient.er.w var1, z.y var2, float var3, float var4) {
      switch (var2) {
         case CLEAR:
         case NONE:
            this.icon(var1, var2 == z.y.CLEAR ? "check" : "eye", var3 + 6.0F + 3.5F, var4, 7.0F, -8523576);
            this.text(
               var1,
               dev.uwuclient.er.o.y.MEDIUM,
               var2 == z.y.CLEAR ? "All clear" : "None seen",
               var3 + 6.0F + 7.0F + 3.5F,
               var4 + 0.2F,
               6.5F,
               dev.uwuclient.er.v.lerp(-8523576, dev.uwuclient.e7.w.TEXT, 0.35F),
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            break;
         case CHECKING:
            float var10 = var3 + 6.0F + 3.5F;
            var1.ring(var10, var4, 2.9F, 1.1F, dev.uwuclient.er.v.withAlpha(-3954945, 0.22F));
            var1.arc(var10, var4, 2.9F, 1.1F, -90.0F, 360.0F * clamp(this.checkShown), -3954945);
            this.text(
               var1,
               dev.uwuclient.er.o.y.MEDIUM,
               "Checking",
               var3 + 6.0F + 7.0F + 3.5F,
               var4 + 0.2F,
               6.5F,
               dev.uwuclient.er.v.lerp(-3954945, dev.uwuclient.e7.w.TEXT, 0.35F),
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            break;
         case LIVE:
            float var5 = var3 + 6.0F;
            if (this.staffCount.value > 0) {
               int var6 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(-16712568, -1, 0.2F), B0.m32(-3954945), 0.14F);
               this.text(var1, dev.uwuclient.er.o.y.BOLD, "★", var5 + 3.0F, var4 + 0.1F, 7.0F, var6, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
               var5 += 8.5F;
               var5 += this.count(var1, this.staffCount, var5, var4) + 7.0F;
            }

            if (this.mediaCount.value > 0) {
               int var11 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(-62556, -1, 0.2F), B0.m32(-3954945), 0.14F);
               this.camera(var1, var5, var4, 0.95F, var11);
               var5 += 9.5F;
               var5 += this.count(var1, this.mediaCount, var5, var4) + 7.0F;
            }

            if (this.wantedCount.value > 0) {
               this.icon(var1, "user-search", var5 + 3.5F, var4, 7.0F, dev.uwuclient.er.v.lerp(-8599297, -1, 0.2F));
               var5 += 9.5F;
               this.count(var1, this.wantedCount, var5, var4);
            }
      }
   }

   private float count(dev.uwuclient.er.w var1, z.j var2, float var3, float var4) {
      int var5 = Math.max(0, var2.value);
      String var6 = Integer.toString(var5);
      float var7 = clamp((this.clock - var2.at) / 0.34F);
      if (!(var7 >= 1.0F) && var2.previous > 0) {
         float var8 = IN.apply(var7);
         float var9 = var5 > var2.previous ? 1.0F : -1.0F;
         var1.pushAlpha(1.0F - var8);
         this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            Integer.toString(var2.previous),
            var3,
            var4 + 0.2F - 6.0F * var8 * var9,
            7.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
         var1.pushAlpha(var8);
         float var10 = this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            var6,
            var3,
            var4 + 0.2F + 6.0F * (1.0F - var8) * var9,
            7.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
         return var10;
      } else {
         return this.text(
            var1, dev.uwuclient.er.o.y.SEMIBOLD, var6, var3, var4 + 0.2F, 7.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void camera(dev.uwuclient.er.w var1, float var2, float var3, float var4, int var5) {
      float var6 = var3 + 3.5F * var4;
      if (this.needsShadow()) {
         B0.m200(var1, var2, var6, var4, 1711276032);
      }

      B0.m109(var1, var2, var6, var4, var5);
   }

   private void greeting(dev.uwuclient.er.w var1, z.f var2, float var3) {
      if (var2.greet && !(var2.age <= 0.0F) && !(var2.age >= 1.9F) && var2.wanted) {
         float var4 = var2.age;
         float var5 = 29.0F + var2.y();
         float var6 = 19.0F * height(var2);
         int var7 = color(var2.member);
         float var8 = Math.min(1.0F, var4 / 0.15F) * (1.0F - clamp((var4 - 0.35F) / 1.55F));
         float var9 = 3.0F;
         float var10 = var3 - 6.0F;
         float var11 = Math.max(0.0F, var6 - 2.0F);
         if (var8 > 0.003F && var11 > 0.5F) {
            var1.roundRect(var9, var5 + 1.0F, var10, var11, 6.0F, dev.uwuclient.er.v.withAlpha(var7, 0.15F * var8));
            var1.roundRectOutline(var9, var5 + 1.0F, var10, var11, 6.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var7, 0.16F * var8 * var8));
         }

         if (var4 < 0.95F && var11 > 0.5F) {
            float var12 = clamp((var4 - 0.08F) / 0.85F);
            float var13 = -24.0F + (var3 + 48.0F) * dev.uwuclient.ex.s.SINE_IN_OUT.apply(var12);
            var1.pushClip(var9, var5 + 1.0F, var10, var11, 6.0F);
            var1.push();
            var1.translate(var13, var5 + 9.5F);
            var1.rotate(0.38F);
            var1.glow(-6.0F, -19.0F, 12.0F, 38.0F, 6.0F, 14.0F, dev.uwuclient.er.v.withAlpha(-1, 0.13F * (float)Math.sin(Math.PI * var12)));
            var1.pop();
            var1.popClip();
         }

         if (this.faces.enabled() && var4 > 0.1F && var4 < 1.1F) {
            float var15 = (var4 - 0.1F) / 1.0F;
            float var16 = 1.0F + 5.5F * dev.uwuclient.ex.s.CUBIC_OUT.apply(var15);
            float var14 = 13.0F + var16 * 2.0F;
            var1.roundRectOutline(
               7.0F - var16,
               var5 + 9.5F - var14 / 2.0F,
               var14,
               var14,
               3.5F + var16 * 0.7F,
               1.1F,
               dev.uwuclient.er.v.withAlpha(var7, 0.75F * (1.0F - var15) * (1.0F - var15))
            );
         }
      }
   }

   private void row(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, z.f var3, float var4, boolean var5) {
      float var6 = clamp(var3.appear);
      if (!(var6 <= 0.004F)) {
         dev.uwuclient.o4.f.d var7 = var3.member;
         float var8 = 29.0F + var3.y();
         float var9 = 19.0F * height(var3);
         float var10 = var8 + 9.5F;
         boolean var11 = var3.wanted;
         float var12 = var11 ? IN.apply(clamp((var6 - 0.1F) / 0.9F)) : 1.0F - OUT.apply(1.0F - var6);
         float var13 = (var11 ? (1.0F - IN.apply(var6)) * 16.0F : (1.0F - var6) * 10.0F) * (var5 ? 1 : -1);
         float var14 = clamp(var3.ghost.value());
         int var15 = color(var7);
         var12 *= 1.0F - 0.4F * Math.min(1.0F, Math.abs(var3.shift.value()) / 19.0F);
         var1.pushClip(0.0F, var8 - 1.5F, var4, var9 + 3.0F);
         var1.push();
         var1.translate(var13, 0.0F);
         var1.pushAlpha(var12);
         float var16 = 7.0F;
         if (this.faces.enabled()) {
            this.face(var1, var3, var16, var10, var15, var14);
            var16 += 19.0F;
         }

         this.mark(var1, var3, var16, var10, var15, var14);
         var16 += 11.0F;
         B0.m35();
         String var17 = B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var7.shown(), 8.5F, 92.0F, 0.0F);
         int var18 = dev.uwuclient.er.v.lerp(var7.friend() ? -8523576 : dev.uwuclient.e7.w.TEXT, dev.uwuclient.e7.w.TEXT_2, 0.8F * var14);
         float var19 = this.text(
            var1, dev.uwuclient.er.o.y.SEMIBOLD, var17, var16, var10 + 0.3F, 8.5F, var18, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         if (!this.faces.enabled() && var14 > 0.01F) {
            var1.pushAlpha(var14);
            this.icon(var1, "eye-off", var16 + var19 + 6.0F, var10, 6.5F, -30005);
            var1.popAlpha();
         }

         float var20 = var4 - 7.0F;
         if (this.ranks.enabled()) {
            var20 = this.chip(var1, var3, var7.label(), var20, var10, var15, var14) - 6.0F;
         }

         B0.m36();
         if (this.distance.enabled()) {
            this.info(var1, var2, var3, var20, var10, var15);
         }

         var1.popAlpha();
         var1.pop();
         var1.popClip();
      }
   }

   private void face(dev.uwuclient.er.w var1, z.f var2, float var3, float var4, int var5, float var6) {
      dev.uwuclient.o4.f.d var7 = var2.member;
      float var8 = var2.wanted ? 0.55F + 0.45F * POP.apply(clamp((var2.appear - 0.04F) / 0.75F)) : 0.85F + 0.15F * clamp(var2.appear);
      float var9 = var4 - 6.5F;
      float var10 = var3 + 6.5F;
      var1.push();
      var1.scaleAround(var8, var10, var4);
      var1.shadow(var3, var9, 13.0F, 13.0F, 3.5F, 6.0F, 0.0F, 0.0F, 1.2F, 1711276032);
      if (!skin(var1, var7, var3, var9, 13.0F, 3.5F)) {
         var1.roundRectGradient(
            var3,
            var9,
            13.0F,
            13.0F,
            3.5F,
            135.0F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.7F),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.6F)
         );
         String var11 = var7.shown().isEmpty() ? "?" : var7.shown().substring(0, 1).toUpperCase(Locale.ROOT);
         B0.m35();
         var1.text(
            dev.uwuclient.er.o.y.BOLD, var11, var10, var4 + 0.3F, 7.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      }

      if (var6 > 0.005F) {
         var1.roundRect(var3, var9, 13.0F, 13.0F, 3.5F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.BG_1, 0.58F * var6));
      }

      var1.roundRectOutline(var3, var9, 13.0F, 13.0F, 3.5F, 1.0F, dev.uwuclient.er.v.withAlpha(var7.friend() ? -8523576 : var5, 0.75F - 0.25F * var6));
      var1.pop();
      if (var6 > 0.005F) {
         float var14 = POP.apply(var6);
         float var12 = var3 + 13.0F - 0.5F;
         float var13 = var9 + 13.0F - 0.5F;
         var1.push();
         var1.scaleAround(var14, var12, var13);
         var1.circle(var12, var13, 4.1F, B0.m32(-15593953));
         var1.ring(var12, var13, 3.6F, 0.9F, dev.uwuclient.er.v.withAlpha(-30005, 0.85F));
         var1.icon("eye-off", var12, var13, 4.4F, -30005);
         var1.pop();
      }
   }

   private void mark(dev.uwuclient.er.w var1, z.f var2, float var3, float var4, int var5, float var6) {
      float var7 = var2.wanted ? 0.5F + 0.5F * POP.apply(clamp((var2.appear - 0.12F) / 0.7F)) : 1.0F;
      float var8 = var3 + 4.0F;
      var1.push();
      var1.scaleAround(var7, var8, var4);
      var1.pushAlpha(1.0F - 0.35F * var6);
      if (var2.member.role() == dev.uwuclient.o4.l.r.STAFF) {
         this.text(var1, dev.uwuclient.er.o.y.BOLD, "★", var8, var4 + 0.1F, 8.0F, var5, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      } else if (var2.member.role() == dev.uwuclient.o4.l.r.WANTED) {
         this.icon(var1, "user-search", var8, var4, 7.5F, var5);
      } else {
         this.camera(var1, var8 - 3.325F, var4, 0.95F, var5);
      }

      var1.popAlpha();
      var1.pop();
   }

   private float chip(dev.uwuclient.er.w var1, z.f var2, String var3, float var4, float var5, int var6, float var7) {
      String var8 = var3.toUpperCase(Locale.ROOT);
      float var9 = chipWidth(var3);
      float var10 = var2.wanted ? IN.apply(clamp((var2.appear - 0.28F) / 0.72F)) : 1.0F;
      float var11 = var4 - var9 + 7.0F * (1.0F - var10);
      var1.pushAlpha(var10 * (1.0F - 0.4F * var7));
      var1.roundRect(var11, var5 - 5.0F, var9, 10.0F, 5.0F, dev.uwuclient.er.v.withAlpha(var6, 0.17F));
      var1.roundRectOutline(var11, var5 - 5.0F, var9, 10.0F, 5.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var6, 0.45F));
      var1.text(
         dev.uwuclient.er.o.y.BOLD,
         var8,
         var11 + var9 / 2.0F,
         var5 + 0.25F,
         5.6F,
         dev.uwuclient.er.v.lerp(var6, -1, 0.35F),
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE,
         0.06F
      );
      var1.popAlpha();
      return var4 - var9;
   }

   private void info(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, z.f var3, float var4, float var5, int var6) {
      dev.uwuclient.o4.f.d var7 = var3.member;
      float var8 = var3.wanted ? IN.apply(clamp((var3.appear - 0.22F) / 0.78F)) : 1.0F;
      var1.pushAlpha(var8);
      if (var7.how() == dev.uwuclient.o4.f.v.NEAR) {
         class_742 var9 = this.near.get(var7.key());
         class_310 var10 = var2.mc;
         float var11 = var9 != null && var10.field_1724 != null ? var9.method_5739(var10.field_1724) : var7.distance();
         float var12 = this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            Math.round(var11) + " m",
            var4,
            var5 + 0.2F,
            6.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         float var13;
         if (var9 != null && var10.field_1724 != null) {
            double var14 = var9.method_23317() - var10.field_1724.method_23317();
            double var16 = var9.method_23321() - var10.field_1724.method_23321();
            float var18 = (float)(class_3532.method_15349(var16, var14) * (180.0 / Math.PI)) - 90.0F;
            var13 = class_3532.method_15393(var18 - var10.field_1724.method_36454());
         } else {
            var13 = var7.name().hashCode() % 140 + 12.0F * (float)Math.sin(this.clock * 0.7F + var7.name().length());
         }

         float var23 = var4 - var12 - 3.0F - 2.5F;
         var1.push();
         var1.rotateAround((float)Math.toRadians(var13), var23, var5);
         this.icon(var1, "navigation-2", var23, var5, 6.2F, dev.uwuclient.er.v.lerp(var6, -1, 0.3F));
         var1.pop();
      } else if (var7.how() != dev.uwuclient.o4.f.v.API && var7.how() != dev.uwuclient.o4.f.v.LIST) {
         long var20 = Math.max(0L, (System.currentTimeMillis() - var7.seen()) / 1000L);
         String var21 = var20 < 60L ? "just now" : var20 / 60L + "m ago";
         float var22 = this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            var21,
            var4,
            var5 + 0.2F,
            6.5F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.icon(var1, "history", var4 - var22 - 3.0F - 2.5F, var5, 5.8F, dev.uwuclient.e7.w.TEXT_3);
      } else {
         float var19 = this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            var7.how() == dev.uwuclient.o4.f.v.API ? "API" : "Here",
            var4,
            var5 + 0.2F,
            6.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.icon(var1, "radar", var4 - var19 - 3.0F - 2.5F, var5, 5.8F, dev.uwuclient.er.v.lerp(var6, -1, 0.3F));
      }

      var1.popAlpha();
   }

   private static boolean skin(dev.uwuclient.er.w var0, dev.uwuclient.o4.f.d var1, float var2, float var3, float var4, float var5) {
      GpuTextureView var6 = null;
      if (var1.skin() != null) {
         try {
            var6 = class_310.method_1551().method_1531().method_4619(var1.skin()).method_71659();
         } catch (IllegalStateException var9) {
         }
      }

      if (var6 == null && var1.id() == null) {
         class_9296 var7 = PROFILES.get(var1.key());
         if (var7 == null) {
            if (PROFILES.size() > 256) {
               PROFILES.clear();
            }

            var7 = class_9296.method_74889(var1.name());
            PROFILES.put(var1.key(), var7);
         }

         class_11786 var8 = class_310.method_1551().method_73362();
         if (var8.method_74320(var7).isDone()) {
            var6 = var8.method_73495(var7).method_74051();
         }
      }

      if (var6 == null) {
         return false;
      } else {
         class_12137 var10 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         var0.image(var6, var10, false, var2, var3, var4, var4, 0.125F, 0.125F, 0.25F, 0.25F, var5, -1);
         var0.image(var6, var10, false, var2, var3, var4, var4, 0.625F, 0.125F, 0.75F, 0.25F, var5, -1);
         return true;
      }
   }

   private static float clamp(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   public dev.uwuclient.o4.f watch() {
      return this.watch;
   }

   public static void clock(String var0, String var1) {
      switch (var0) {
         case "freeze":
            frozen = Boolean.parseBoolean(var1);
            break;
         case "advance":
            stepBy = stepBy + Float.parseFloat(var1);
      }
   }

   public static void film(Runnable var0) {
      filming = var0;
      frozen = var0 != null;
   }

   private static final class f {
      dev.uwuclient.o4.f.d member;
      boolean wanted;
      int index;
      float appear;
      float delay;
      float age;
      boolean greet;
      boolean placed;
      float layout;
      int lastIndex;
      final dev.uwuclient.ex.z shift = new dev.uwuclient.ex.z(0.0F, 300.0F, 34.0F);
      final dev.uwuclient.ex.z ghost = dev.uwuclient.ex.z.smooth(0.0F);

      f(dev.uwuclient.o4.f.d var1) {
         this.member = var1;
      }

      float y() {
         return this.layout + this.shift.value();
      }
   }

   private static final class j {
      int value = -1;
      int previous;
      float at = -10.0F;

      void set(int var1, float var2, boolean var3) {
         if (var1 != this.value) {
            this.previous = Math.max(0, this.value);
            this.at = var3 && this.value >= 0 ? var2 : -10.0F;
            this.value = var1;
         }
      }
   }

   private static enum y {
      CLEAR,
      NONE,
      CHECKING,
      LIVE;
   }
}
