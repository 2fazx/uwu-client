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
import net.minecraft.class_12137;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5250;

public final class l extends dev.uwuclient.o.p {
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
   private static final float NAME_MAX = 96.0F;
   private static final float CHIP_H = 10.0F;
   private static final float CHIP_TEXT = 5.6F;
   private static final float MORE = 12.0F;
   private static final float BOTTOM = 4.0F;
   private static final float MIN_W = 128.0F;
   private static final float BAR = 1.8F;
   private static final float BAR_GAP = 1.1F;
   private static final float PING_W = 10.5F;
   private static final float R = 9.0F;
   private static final float ENTER = 0.46F;
   private static final float EXIT = 0.3F;
   private static final float GREET = 1.9F;
   private static final float ROLL = 0.34F;
   private static final dev.uwuclient.ex.s IN = dev.uwuclient.ex.s.EMPHASIZED;
   private static final dev.uwuclient.ex.s OUT = dev.uwuclient.ex.s.ACCELERATE;
   private static final dev.uwuclient.ex.s POP = dev.uwuclient.ex.s.bezier(0.34F, 1.45F, 0.64F, 1.0F);
   private static final int MINT = -8523576;
   private static final int LIVE = -34122;
   private static final int LILAC = -3954945;
   private static final int AMBER = -15253;
   private static final int GHOST = -30005;
   public final dev.uwuclient.eb.k.y detect = this.section("Detection")
      .mode(
         "detect",
         "Detect by",
         "How staff are recognised: the coloured star servers like Donut SMP show before their name, a rank word in their name tag, both, or only the names you list",
         "Star + rank",
         "Star + rank",
         "Star",
         "Rank",
         "Names only"
      );
   public final dev.uwuclient.eb.k.l names = this.add(
         new dev.uwuclient.eb.k.l("names", "Staff names", "Players who are always staff when they are on, comma separated; a rank can follow a colon", "", 400)
      )
      .placeholder("Notch, jeb_: Admin");
   public final dev.uwuclient.eb.k.l words = this.add(
         new dev.uwuclient.eb.k.l("words", "Rank words", "Words in a name tag that mean staff, most senior first", dev.uwuclient.ow.a.WORDS_TEXT, 300)
      )
      .placeholder("owner, admin, mod");
   public final dev.uwuclient.eb.k.l symbols = this.add(
         new dev.uwuclient.eb.k.l("symbols", "Star symbols", "The marks that mean staff: paste the server's own if it is missed", "★☆✦✧✪✩✫✬✭✮✯⭐✰❂⚝✴✵✶✷✸✹⍟", 64)
      )
      .placeholder("★ ✦");
   public final dev.uwuclient.eb.k.v icons = this.bool(
      "icons", "Server icons", "Icons from the server's resource pack count as the star too, for servers that mark staff with an icon of their own", false
   );
   public final dev.uwuclient.eb.k.v donut = this.bool("donut", "Donut SMP team", "On Donut SMP, its staff team counts by name too", true);
   public final dev.uwuclient.eb.k.v vanished = this.section("List")
      .bool("vanished", "Vanished staff", "Staff in spectator mode or hidden from the tab list, with a ghost on their face", true);
   public final dev.uwuclient.eb.k.v faces = this.bool("faces", "Faces", "Each staff member's face", true);
   public final dev.uwuclient.eb.k.v ranks = this.bool("ranks", "Ranks", "Their rank, in the colour of their star", true);
   public final dev.uwuclient.eb.k.v ping = this.bool("ping", "Ping", "Their connection, as bars", false);
   public final dev.uwuclient.eb.k.t rows = this.number(
      "rows", "Rows", "How many staff the card shows before \"+N more\"", 6.0, 1.0, 12.0, 1.0, dev.uwuclient.eb.k.t.j.INTEGER
   );
   public final dev.uwuclient.eb.k.y alert = this.section("Alerts")
      .mode("alert", "Alert", "What tells you when staff come online while you play", "Notification", "Notification", "Chat", "Off");
   public final dev.uwuclient.eb.k.v sound = this.bool("sound", "Sound", "A soft chime with the alert", true);
   private final dev.uwuclient.ow.r watch = new dev.uwuclient.ow.r();
   private final Map<UUID, l.x> list = new LinkedHashMap<>();
   private final List<l.x> order = new ArrayList<>();
   private final dev.uwuclient.ex.z width = new dev.uwuclient.ex.z(128.0F, 300.0F, 34.0F);
   private final dev.uwuclient.ex.z pillWidth = new dev.uwuclient.ex.z(0.0F, 320.0F, 34.0F);
   private final dev.uwuclient.ex.z more = dev.uwuclient.ex.z.smooth(0.0F);
   private boolean sized;
   private long stepped = -1L;
   private float clock;
   private float listHeight;
   private int total;
   private int hidden;
   private int count = -1;
   private int previousCount;
   private float countAt = -10.0F;
   private boolean pillLive;
   private float pillAt = -10.0F;
   private int greetColor = -3954945;
   private float greetAt = -10.0F;
   private dev.uwuclient.ow.a.q config;
   private String configKey = "";
   private boolean idle = true;
   private static List<dev.uwuclient.ow.r.k> samples;
   private static boolean frozen;
   private static float stepBy;
   private static Runnable filming;

   public l() {
      super("staff_list", "Staff List", "Which of the server's staff are online", "shield-user", 0.0, 0.3);
      this.words.visibleWhen(() -> !this.detect.is("Star") && !this.detect.is("Names only"));
      this.symbols.visibleWhen(() -> !this.detect.is("Rank") && !this.detect.is("Names only"));
      this.icons.visibleWhen(() -> !this.detect.is("Rank") && !this.detect.is("Names only"));
      this.sound.visibleWhen(() -> !this.alert.is("Off"));
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   @Override
   protected void onDisable() {
      this.watch.clear();
      this.list.clear();
      this.order.clear();
      this.count = -1;
      this.sized = false;
   }

   private void tick(class_310 var1) {
      if (!this.enabled()) {
         if (!this.idle) {
            this.watch.clear();
            this.idle = true;
         }
      } else {
         this.idle = false;
         List var2 = this.watch.tick(var1, () -> this.config(var1), this.vanished.enabled());
         if (!var2.isEmpty()) {
            this.alert(var1, var2);
         }
      }
   }

   public dev.uwuclient.ow.a.q config(class_310 var1) {
      boolean var2 = this.donut.enabled() && B0.m65(var1);
      String var3 = this.detect.get()
         + "\n"
         + this.names.get()
         + "\n"
         + this.words.get()
         + "\n"
         + this.symbols.get()
         + "\n"
         + this.icons.enabled()
         + "\n"
         + var2;
      if (this.config == null || !var3.equals(this.configKey)) {
         HashMap var4 = new HashMap();
         if (var2) {
            var4.putAll(B0.m107());
         }

         dev.uwuclient.ow.a.parseNames(this.names.get(), var4);
         List var5 = dev.uwuclient.ow.a.parseWords(this.words.get());
         this.config = new dev.uwuclient.ow.a.q(
            this.detect.get(), Map.copyOf(var4), var5.isEmpty() ? dev.uwuclient.ow.a.WORDS : List.copyOf(var5), this.symbols.get(), this.icons.enabled()
         );
         this.configKey = var3;
      }

      return this.config;
   }

   private void alert(class_310 var1, List<dev.uwuclient.ow.r.k> var2) {
      if (!this.alert.is("Off") && var1.field_1724 != null) {
         if (this.alert.is("Chat")) {
            for (dev.uwuclient.ow.r.k var4 : var2) {
               var1.field_1724.method_7353(chatLine(var4), false);
            }
         } else if (var2.size() == 1) {
            dev.uwuclient.ow.r.k var5 = (dev.uwuclient.ow.r.k)var2.getFirst();
            String var7 = var5.rank().isEmpty() ? B0.m50("Staff") : var5.rank();
            dev.uwuclient.o.d.push(var5.shown(), var7 + " · " + B0.m50(var5.vanished() ? "vanished" : "online"), "shield-user", false);
         } else {
            StringBuilder var6 = new StringBuilder();

            for (int var8 = 0; var8 < Math.min(3, var2.size()); var8++) {
               var6.append(var8 == 0 ? "" : ", ").append(((dev.uwuclient.ow.r.k)var2.get(var8)).shown());
            }

            if (var2.size() > 3) {
               var6.append(" +").append(var2.size() - 3);
            }

            dev.uwuclient.o.d.push(B0.m50("Staff online"), var6.toString(), "shield-user", false);
         }

         if (this.sound.enabled()) {
            B0.m37(dev.uwuclient.or.h.STAFF_ALERT);
         }
      }
   }

   private static class_5250 chatLine(dev.uwuclient.ow.r.k var0) {
      int var1 = color(var0) & 16777215;
      class_5250 var2 = class_2561.method_43470("✦ ").method_54663(B0.m32(-3954945) & 16777215);
      if (!var0.rank().isEmpty()) {
         var2.method_10852(class_2561.method_43470(var0.rank() + " ").method_54663(var1));
      }

      var2.method_10852(class_2561.method_43470(var0.name()).method_27692(class_124.field_1068));
      var2.method_10852(class_2561.method_43470(" " + B0.m50(var0.vanished() ? "is online, vanished" : "is online")).method_27692(class_124.field_1080));
      return var2;
   }

   private static int color(dev.uwuclient.ow.r.k var0) {
      return var0.color() == 0
         ? dev.uwuclient.ow.a.rankColor(var0.rank())
         : dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var0.color() | 0xFF000000, -1, 0.2F), B0.m32(-3954945), 0.14F);
   }

   private List<dev.uwuclient.ow.r.k> members(dev.uwuclient.o.t var1) {
      List var2 = this.watch.members();
      return !var2.isEmpty() || !var1.editing && var1.live() ? var2 : samples();
   }

   private static List<dev.uwuclient.ow.r.k> samples() {
      if (samples == null) {
         samples = List.of(sample("Alex", "Admin", -37266, false, 38), sample("Kai", "Mod", -9508865, false, 64), sample("Zuri", "Helper", 0, true, 142));
      }

      return samples;
   }

   private static dev.uwuclient.ow.r.k sample(String var0, String var1, int var2, boolean var3, int var4) {
      UUID var5 = UUID.nameUUIDFromBytes(("uwuclient:staff-sample:" + var0).getBytes(StandardCharsets.UTF_8));
      class_2960 var6 = class_1068.method_4648(var5).comp_1626().comp_3627();
      return new dev.uwuclient.ow.r.k(var5, var0, var0, var1, var2, 0, var3, var4, var6, false, -1.0F);
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      return !this.watch.members().isEmpty() || var1.mc.method_1558() != null || !this.list.isEmpty() || this.watch.byHand();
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
         List var6 = this.members(var1);
         boolean var7 = var6 == samples;
         int var8 = Math.min(var6.size(), Math.max(1, this.rows.intValue()));
         this.total = var6.size();
         this.hidden = var6.size() - var8;

         for (l.x var10 : this.list.values()) {
            var10.wanted = false;
         }

         int var16 = 0;
         int var17 = 0;

         while (var17 < var8) {
            dev.uwuclient.ow.r.k var11 = (dev.uwuclient.ow.r.k)var6.get(var17);
            l.x var12 = this.list.get(var11.id());
            if (var12 == null) {
               var12 = new l.x(var11);
               var12.greet = !var7 && var11.arrived() >= 0.0F && var1.time - var11.arrived() < 2.5F;
               var12.delay = var12.greet ? 0.0F : dev.uwuclient.ex.t.stagger(0.05F) * var16++;
               if (var12.greet) {
                  this.greetColor = color(var11);
                  this.greetAt = this.clock;
               }

               this.list.put(var11.id(), var12);
            }

            var12.member = var11;
            var12.wanted = true;
            var12.index = var17++;
         }

         float var18 = var5 / 0.46F;
         float var19 = var5 / 0.3F;
         Iterator var20 = this.list.values().iterator();

         while (var20.hasNext()) {
            l.x var13 = (l.x)var20.next();
            if (var13.wanted) {
               if (var13.delay > 0.0F) {
                  var13.delay -= var5;
               } else {
                  var13.appear = Math.min(1.0F, var13.appear + var18);
                  var13.age += var5;
               }
            } else {
               var13.appear -= var19;
               if (var13.appear <= 0.0F) {
                  var20.remove();
                  continue;
               }
            }

            var13.ghost.target(var13.member.vanished() ? 1.0F : 0.0F).update(var5);
         }

         this.order.clear();
         this.order.addAll(this.list.values());
         this.order.sort(Comparator.<l.x>comparingInt(var0 -> var0.index).thenComparing(var0 -> var0.wanted));
         float var21 = 0.0F;

         for (l.x var15 : this.order) {
            if (!var15.placed) {
               var15.placed = true;
            } else if (var15.index != var15.lastIndex) {
               var15.shift.snap(var15.y() - var21);
            }

            var15.layout = var21;
            var15.lastIndex = var15.index;
            var15.shift.target(0.0F).update(var5);
            var21 += 19.0F * height(var15);
         }

         this.listHeight = var21;
         this.more.target(this.hidden > 0 ? 1.0F : 0.0F).update(var5);
         if (this.total > 0 != this.pillLive) {
            this.pillLive = this.total > 0;
            this.pillAt = this.sized ? this.clock : -10.0F;
         }

         if (this.total != this.count) {
            this.countAt = this.count < 0 ? -10.0F : this.clock;
            this.previousCount = Math.max(0, this.count);
            this.count = this.total;
         }

         float var22 = this.pillTarget();
         float var23 = this.widthTarget(var22);
         if (!this.sized) {
            this.width.snap(var23);
            this.pillWidth.snap(var22);
            this.sized = true;
         } else {
            this.width.target(var23).update(var5);
            this.pillWidth.target(var22).update(var5);
         }
      }
   }

   private static float height(l.x var0) {
      return dev.uwuclient.ex.s.STANDARD.apply(clamp(var0.appear));
   }

   private float cardHeight() {
      float var1 = Math.min(1.0F, this.listHeight / 19.0F);
      return 29.0F + this.listHeight + 4.0F * var1 + 12.0F * this.more.value();
   }

   private float widthTarget(float var1) {
      float var2 = 28.0F + dev.uwuclient.er.o.y.SEMIBOLD.width("Staff", 8.5F) + 12.0F + var1 + 7.0F;
      B0.m35();

      for (l.x var4 : this.list.values()) {
         if (var4.wanted) {
            var2 = Math.max(var2, this.rowWidth(var4.member));
         }
      }

      B0.m36();
      return Math.max(128.0F, var2);
   }

   private float rowWidth(dev.uwuclient.ow.r.k var1) {
      float var2 = 7.0F + (this.faces.enabled() ? 19.0F : 0.0F) + Math.min(96.0F, dev.uwuclient.er.o.y.SEMIBOLD.width(var1.shown(), 8.5F));
      if (!this.faces.enabled() && var1.vanished()) {
         var2 += 10.0F;
      }

      if (this.ranks.enabled() && !var1.rank().isEmpty()) {
         var2 += 10.0F + chipWidth(var1.rank());
      }

      if (this.ping.enabled()) {
         var2 += (this.ranks.enabled() && !var1.rank().isEmpty() ? 5 : 10) + 10.5F;
      }

      return var2 + 7.0F;
   }

   private static float chipWidth(String var0) {
      return dev.uwuclient.er.o.y.BOLD.width(var0.toUpperCase(Locale.ROOT), 5.6F, 0.06F) + 9.0F;
   }

   private float pillTarget() {
      return this.total > 0
         ? 14.0F
            + dev.uwuclient.er.o.y.SEMIBOLD.width(Integer.toString(Math.max(1, this.total)), 7.0F)
            + 3.0F
            + dev.uwuclient.er.o.y.MEDIUM.width("online", 6.5F)
            + 7.0F
         : 16.5F + dev.uwuclient.er.o.y.MEDIUM.width("All clear", 6.5F) + 7.0F;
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

      for (l.x var8 : this.order) {
         this.greeting(var1, var8, var3);
      }

      for (l.x var13 : this.order) {
         this.row(var1, var13, var3, var9);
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
      float var6 = this.clock - this.greetAt;
      float var7 = var6 >= 0.0F && var6 < 1.3F ? 1.0F - var6 / 1.3F : 0.0F;
      float var8 = var6 >= 0.0F && var6 < 0.45F ? (float)Math.sin(Math.PI * var6 / 0.45F) : 0.0F;
      var1.push();
      var1.scaleAround(1.0F + 0.1F * var8, var4 + 7.5F, var3);
      var1.glow(var4, var5, 15.0F, 15.0F, 4.5F, 7.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.22F));
      if (var7 > 0.0F) {
         var1.glow(var4, var5, 15.0F, 15.0F, 4.5F, 13.0F, dev.uwuclient.er.v.withAlpha(this.greetColor, 0.6F * var7 * var7));
      }

      var1.roundRectGradient(var4, var5, 15.0F, 15.0F, 4.5F, 135.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
      var1.roundRectCorners(var4, var5, 15.0F, 15.0F, 4.5F, 822083583, 419430399, 16777215, 16777215);
      this.icon(var1, "shield-user", var4 + 7.5F, var3, 9.5F, dev.uwuclient.e7.w.TEXT);
      var1.pop();
      this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         "Staff",
         var4 + 15.0F + 6.0F,
         var3 + 0.2F,
         8.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      this.pill(var1, var2 - 7.0F, var3);
   }

   private void pill(dev.uwuclient.er.w var1, float var2, float var3) {
      float var4 = this.pillWidth.value();
      float var5 = 12.0F;
      float var6 = var2 - var4;
      float var7 = clamp((this.clock - this.pillAt) / 0.4F);
      float var8 = this.pillLive ? dev.uwuclient.ex.s.SMOOTHSTEP.apply(var7) : 1.0F - dev.uwuclient.ex.s.SMOOTHSTEP.apply(var7);
      int var9 = dev.uwuclient.er.v.lerp(-8523576, -34122, var8);
      var1.roundRect(var6, var3 - var5 / 2.0F, var4, var5, var5 / 2.0F, dev.uwuclient.er.v.withAlpha(var9, 0.13F));
      var1.roundRectOutline(var6, var3 - var5 / 2.0F, var4, var5, var5 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var9, 0.3F));
      var1.pushClip(var6, var3 - var5 / 2.0F, var4, var5, var5 / 2.0F);
      float var10 = this.pillLive ? 1.0F : -1.0F;
      float var11 = clamp(var7 * 1.8F);
      float var12 = IN.apply(clamp((var7 - 0.22F) / 0.78F));
      if (var7 < 1.0F) {
         var1.pushAlpha(1.0F - var11);
         this.pillContent(var1, !this.pillLive, var6, var3 - 6.0F * var10 * IN.apply(var11));
         var1.popAlpha();
      }

      var1.pushAlpha(var12);
      this.pillContent(var1, this.pillLive, var6, var3 + 6.0F * var10 * (1.0F - var12));
      var1.popAlpha();
      var1.popClip();
   }

   private void pillContent(dev.uwuclient.er.w var1, boolean var2, float var3, float var4) {
      if (!var2) {
         this.icon(var1, "check", var3 + 6.0F + 3.5F, var4, 7.0F, -8523576);
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            "All clear",
            var3 + 6.0F + 7.0F + 3.5F,
            var4 + 0.2F,
            6.5F,
            dev.uwuclient.er.v.lerp(-8523576, dev.uwuclient.e7.w.TEXT, 0.35F),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         float var5 = var3 + 6.0F + 2.0F;
         float var6 = 0.5F + 0.5F * (float)Math.sin(this.clock * 2.6F);
         var1.glowCircle(var5, var4, 1.6F, 3.5F + 2.0F * var6, dev.uwuclient.er.v.withAlpha(-34122, 0.3F + 0.25F * var6));
         var1.circle(var5, var4, 2.0F, -34122);
         float var7 = this.clock - this.greetAt;
         if (var7 >= 0.0F && var7 < 0.9F) {
            float var8 = var7 / 0.9F;
            var1.ring(var5, var4, 2.0F + 5.0F * dev.uwuclient.ex.s.CUBIC_OUT.apply(var8), 0.9F, dev.uwuclient.er.v.withAlpha(-34122, 0.7F * (1.0F - var8)));
         }

         float var10 = var3 + 6.0F + 4.0F + 4.0F;
         float var9 = this.number(var1, var10, var4);
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            "online",
            var10 + var9 + 3.0F,
            var4 + 0.2F,
            6.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private float number(dev.uwuclient.er.w var1, float var2, float var3) {
      int var4 = Math.max(1, this.count);
      String var5 = Integer.toString(var4);
      float var6 = clamp((this.clock - this.countAt) / 0.34F);
      if (!(var6 >= 1.0F) && this.previousCount > 0) {
         float var7 = IN.apply(var6);
         float var8 = var4 > this.previousCount ? 1.0F : -1.0F;
         var1.pushAlpha(1.0F - var7);
         this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            Integer.toString(this.previousCount),
            var2,
            var3 + 0.2F - 6.0F * var7 * var8,
            7.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
         var1.pushAlpha(var7);
         float var9 = this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            var5,
            var2,
            var3 + 0.2F + 6.0F * (1.0F - var7) * var8,
            7.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
         return var9;
      } else {
         return this.text(
            var1, dev.uwuclient.er.o.y.SEMIBOLD, var5, var2, var3 + 0.2F, 7.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void greeting(dev.uwuclient.er.w var1, l.x var2, float var3) {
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

   private void row(dev.uwuclient.er.w var1, l.x var2, float var3, boolean var4) {
      float var5 = clamp(var2.appear);
      if (!(var5 <= 0.004F)) {
         dev.uwuclient.ow.r.k var6 = var2.member;
         float var7 = 29.0F + var2.y();
         float var8 = 19.0F * height(var2);
         float var9 = var7 + 9.5F;
         boolean var10 = var2.wanted;
         float var11 = var10 ? IN.apply(clamp((var5 - 0.1F) / 0.9F)) : 1.0F - OUT.apply(1.0F - var5);
         float var12 = (var10 ? (1.0F - IN.apply(var5)) * 16.0F : (1.0F - var5) * 10.0F) * (var4 ? 1 : -1);
         float var13 = clamp(var2.ghost.value());
         int var14 = color(var6);
         var11 *= 1.0F - 0.4F * Math.min(1.0F, Math.abs(var2.shift.value()) / 19.0F);
         var1.pushClip(0.0F, var7 - 1.5F, var3, var8 + 3.0F);
         var1.push();
         var1.translate(var12, 0.0F);
         var1.pushAlpha(var11);
         float var15 = 7.0F;
         if (this.faces.enabled()) {
            this.face(var1, var2, var15, var9, var14, var13);
            var15 += 19.0F;
         }

         B0.m35();
         String var16 = B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var6.shown(), 8.5F, 96.0F, 0.0F);
         int var17 = dev.uwuclient.er.v.lerp(var6.friend() ? -8523576 : dev.uwuclient.e7.w.TEXT, dev.uwuclient.e7.w.TEXT_2, 0.8F * var13);
         float var18 = this.text(
            var1, dev.uwuclient.er.o.y.SEMIBOLD, var16, var15, var9 + 0.3F, 8.5F, var17, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         if (!this.faces.enabled() && var13 > 0.01F) {
            var1.pushAlpha(var13);
            this.icon(var1, "eye-off", var15 + var18 + 6.0F, var9, 6.5F, -30005);
            var1.popAlpha();
         }

         float var19 = var3 - 7.0F;
         if (this.ping.enabled()) {
            ping(var1, var19, var9, var6.latency());
            var19 -= 15.5F;
         }

         if (this.ranks.enabled() && !var6.rank().isEmpty()) {
            this.chip(var1, var2, var6.rank(), var19, var9, var14, var13);
         }

         B0.m36();
         var1.popAlpha();
         var1.pop();
         var1.popClip();
      }
   }

   private void face(dev.uwuclient.er.w var1, l.x var2, float var3, float var4, int var5, float var6) {
      dev.uwuclient.ow.r.k var7 = var2.member;
      float var8 = var2.wanted ? 0.55F + 0.45F * POP.apply(clamp((var2.appear - 0.04F) / 0.75F)) : 0.85F + 0.15F * clamp(var2.appear);
      float var9 = var4 - 6.5F;
      float var10 = var3 + 6.5F;
      var1.push();
      var1.scaleAround(var8, var10, var4);
      var1.shadow(var3, var9, 13.0F, 13.0F, 3.5F, 6.0F, 0.0F, 0.0F, 1.2F, 1711276032);
      if (!skin(var1, var7.skin(), var3, var9, 13.0F, 3.5F)) {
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
         var1.text(
            dev.uwuclient.er.o.y.BOLD, var11, var10, var4 + 0.3F, 7.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
         );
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

   private void chip(dev.uwuclient.er.w var1, l.x var2, String var3, float var4, float var5, int var6, float var7) {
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
   }

   private static void ping(dev.uwuclient.er.w var0, float var1, float var2, int var3) {
      int var4 = var3 < 0 ? 0 : (var3 <= 80 ? 4 : (var3 <= 150 ? 3 : (var3 <= 300 ? 2 : (var3 <= 600 ? 1 : 0))));
      int var5 = var4 >= 3 ? -8523576 : (var4 == 2 ? -15253 : dev.uwuclient.e7.w.PINK);
      float var6 = var1 - 10.5F;

      for (int var7 = 0; var7 < 4; var7++) {
         float var8 = 2.6F + var7 * 1.6F;
         var0.roundRect(var6 + var7 * 2.9F, var2 + 3.7F - var8, 1.8F, var8, 0.6F, var7 < var4 ? var5 : 788529151);
      }
   }

   private static boolean skin(dev.uwuclient.er.w var0, class_2960 var1, float var2, float var3, float var4, float var5) {
      if (var1 == null) {
         return false;
      } else {
         try {
            GpuTextureView var6 = class_310.method_1551().method_1531().method_4619(var1).method_71659();
            class_12137 var7 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            var0.image(var6, var7, false, var2, var3, var4, var4, 0.125F, 0.125F, 0.25F, 0.25F, var5, -1);
            var0.image(var6, var7, false, var2, var3, var4, var4, 0.625F, 0.125F, 0.75F, 0.25F, var5, -1);
            return true;
         } catch (IllegalStateException var8) {
            return false;
         }
      }
   }

   private static float clamp(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   public dev.uwuclient.ow.r watch() {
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

   private static final class x {
      dev.uwuclient.ow.r.k member;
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

      float y() {
         return this.layout + this.shift.value();
      }

      x(dev.uwuclient.ow.r.k var1) {
         this.member = var1;
      }
   }
}
