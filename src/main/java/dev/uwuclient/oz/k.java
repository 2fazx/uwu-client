package dev.uwuclient.oz;

import dev.uwuclient.er.v;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;

public final class k {
   private static final int SLOTS = 8;
   private static final float OUTER = 206.0F;
   private static final float INNER = 82.0F;
   private static final float MIDDLE = 144.0F;
   private static final float REACH = 128.0F;
   private static final float DEAD = 34.0F;
   private static final float TAP = 0.24F;
   private static final List<k.g> PAGES = new ArrayList<>();
   private static final float[] LIFT = new float[8];
   private static boolean open;
   private static boolean pointed;
   private static float shown;
   private static float held;
   private static float pointerX;
   private static float pointerY;
   private static float turn;
   private static float clock;
   private static float hoverClock;
   private static float starPulse;
   private static int page;
   private static int hovered = -1;
   private static String lastGroup;
   private static int lastGroupPage;

   private k() {
   }

   public static boolean open() {
      return open;
   }

   static void press() {
      if (!open) {
         pages();
         if (!PAGES.isEmpty()) {
            open = true;
            pointed = false;
            held = 0.0F;
            pointerY = 0.0F;
            pointerX = 0.0F;
            hovered = -1;
            turn = 0.0F;
            B0.m37(dev.uwuclient.or.h.OPEN);
         }
      }
   }

   static void release() {
      if (open) {
         h var0 = hoveredEmote();
         boolean var1 = held < 0.24F && !pointed;
         close();
         if (var0 != null) {
            B0.m37(dev.uwuclient.or.h.SELECT);
            e.play(var0);
         } else if (var1) {
            if (e.playing()) {
               e.stop();
            } else {
               h var2 = e.module().lastPlayed();
               if (var2 != null) {
                  e.play(var2);
               }
            }
         } else {
            B0.m37(dev.uwuclient.or.h.CLOSE);
         }
      }
   }

   static void cancel() {
      if (open) {
         close();
      }
   }

   private static void close() {
      open = false;
      if (page >= 0 && page < PAGES.size()) {
         lastGroup = PAGES.get(page).name;
         lastGroupPage = PAGES.get(page).index;
      }
   }

   static void pointer(double var0, double var2) {
      pointerX += (float)var0 * 0.62F;
      pointerY += (float)var2 * 0.62F;
      float var4 = (float)Math.sqrt(pointerX * pointerX + pointerY * pointerY);
      if (var4 > 128.0F) {
         pointerX *= 128.0F / var4;
         pointerY *= 128.0F / var4;
         var4 = 128.0F;
      }

      int var5 = -1;
      if (var4 > 34.0F) {
         double var6 = Math.toDegrees(Math.atan2(pointerX, -pointerY));
         var5 = Math.floorMod((int)Math.floor((var6 + 22.5) / 45.0), 8);
         pointed = true;
      }

      if (var5 != hovered) {
         hovered = var5;
         hoverClock = 0.0F;
         if (hoveredEmote() != null) {
            B0.m37(dev.uwuclient.or.h.ORBIT_TICK);
         }
      }
   }

   public static boolean scroll(double var0) {
      if (open && var0 != 0.0) {
         int var2 = PAGES.size();
         if (var2 > 1) {
            page = Math.floorMod(page + (var0 < 0.0 ? 1 : -1), var2);
            turn = var0 < 0.0 ? 1.0F : -1.0F;
            hoverClock = 0.0F;
            pointed = true;
            B0.m37(dev.uwuclient.or.h.TAB);
         }

         return true;
      } else {
         return open;
      }
   }

   public static boolean click(int var0) {
      if (!open) {
         return false;
      } else {
         h var1 = hoveredEmote();
         pointed = true;
         if (var1 == null) {
            return true;
         } else {
            if (var0 == 0) {
               close();
               B0.m37(dev.uwuclient.or.h.SELECT);
               e.play(var1);
            } else if (var0 == 1) {
               boolean var2 = e.module().toggleFavourite(var1);
               starPulse = 1.0F;
               B0.m37(var2 ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
            }

            return true;
         }
      }
   }

   private static h hoveredEmote() {
      if (hovered >= 0 && page >= 0 && page < PAGES.size()) {
         List var0 = PAGES.get(page).emotes;
         return hovered < var0.size() ? (h)var0.get(hovered) : null;
      } else {
         return null;
      }
   }

   private static void pages() {
      PAGES.clear();
      List var0 = e.module().favourites();
      add("Favourites", "star", var0, true);

      for (q.w var2 : q.groups()) {
         add(var2.name, var2.icon, var2.emotes, false);
      }

      page = 0;

      for (int var3 = 0; var3 < PAGES.size(); var3++) {
         k.g var4 = PAGES.get(var3);
         if (var4.name.equals(lastGroup) && var4.index == Math.min(lastGroupPage, var4.count - 1)) {
            page = var3;
            return;
         }
      }
   }

   private static void add(String var0, String var1, List<h> var2, boolean var3) {
      int var4 = (var2.size() + 8 - 1) / 8;

      for (int var5 = 0; var5 < var4; var5++) {
         PAGES.add(new k.g(var0, var1, new ArrayList<>(var2.subList(var5 * 8, Math.min(var2.size(), (var5 + 1) * 8))), var5, var4, var3));
      }
   }

   static void tick(class_310 var0) {
      if (open && (var0.field_1755 != null || var0.method_18506() != null || var0.field_1724 == null || !e.active())) {
         cancel();
      }
   }

   static void frame(float var0) {
      var0 = Math.min(var0, 0.1F);
      float var1 = t.MENU.speed();
      shown = shown + ((open ? 1 : 0) - shown) * (1.0F - (float)Math.exp(-var0 * (open ? 20 : 26) * var1));
      if (!open && shown < 0.004F) {
         shown = 0.0F;
      } else {
         if (open) {
            held += var0;
         }

         clock += var0;
         hoverClock += var0;
         turn = turn * (float)Math.exp(-var0 * 13.0F * var1);
         if (Math.abs(turn) < 0.002F) {
            turn = 0.0F;
         }

         starPulse = Math.max(0.0F, starPulse - var0 * 3.0F);
         float var2 = 1.0F - (float)Math.exp(-var0 * 22.0F * t.HOVER.speed());

         for (int var3 = 0; var3 < 8; var3++) {
            LIFT[var3] = LIFT[var3] + ((open && var3 == hovered && hoveredEmote() != null ? 1 : 0) - LIFT[var3]) * var2;
         }
      }
   }

   public static void render() {
      if (!(shown <= 0.004F) && !PAGES.isEmpty() && page < PAGES.size()) {
         class_310 var0 = class_310.method_1551();
         if (var0.field_1687 != null && var0.field_1724 != null) {
            dev.uwuclient.er.w var1 = dev.uwuclient.er.t.get().hudCanvas();
            float var2 = Math.min(var1.height() / 720.0F, var1.width() / 1000.0F);
            float var3 = shown * shown * (3.0F - 2.0F * shown);
            boolean var4 = t.reduced();
            k.g var5 = PAGES.get(page);
            h var6 = hoveredEmote();
            r var7 = e.module();
            int var8 = B0.m49();
            var1.push();
            var1.translate(var1.width() / 2.0F, var1.height() / 2.0F);
            var1.scale(var2 * (var4 ? 1.0F : 0.94F + 0.06F * var3));
            var1.pushAlpha(var3);
            var1.shadow(-206.0F, -206.0F, 412.0F, 412.0F, 206.0F, 46.0F, v.withAlpha(-16777216, 0.34F));
            var1.glass(-206.0F, -206.0F, 412.0F, 412.0F, 206.0F, v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.2F, 0.012F);
            var1.ring(0.0F, 0.0F, 205.5F, 1.0F, 654311423);
            var1.ring(0.0F, 0.0F, 82.5F, 1.0F, 452984831);
            float var9 = 114.0F;

            for (int var10 = 0; var10 < 8; var10++) {
               float var11 = LIFT[var10];
               float var12 = -90 + var10 * 45 - 22.5F + 1.6F;
               boolean var13 = var10 < var5.emotes.size();
               int var14 = v.withAlpha(-1, var13 ? 0.035F : 0.012F);
               var1.arc(0.0F, 0.0F, 144.0F, var9, var12, 41.8F, var14, var14, false);
               if (var11 > 0.01F) {
                  var1.arc(
                     0.0F,
                     0.0F,
                     144.0F + 3.0F * var11,
                     var9 + 6.0F * var11,
                     var12,
                     41.8F,
                     v.withAlpha(var8, 0.3F * var11),
                     v.withAlpha(v.lerp(var8, -1, 0.25F), 0.16F * var11),
                     false
                  );
                  var1.arc(0.0F, 0.0F, 202.0F, 3.0F, var12 + 2.0F, 37.8F, v.withAlpha(v.lerp(var8, -1, 0.35F), 0.95F * var11));
               }
            }

            float var22 = var4 ? 0.0F : turn * 16.0F;
            float var23 = 1.0F - Math.min(1.0F, Math.abs(turn) * 1.25F);
            var1.pushAlpha(var23);

            for (int var24 = 0; var24 < var5.emotes.size(); var24++) {
               h var26 = var5.emotes.get(var24);
               float var30 = LIFT[var24];
               double var15 = Math.toRadians(var24 * 45 + var22);
               float var17 = 144.0F + 5.0F * var30;
               float var18 = (float)Math.sin(var15) * var17;
               float var19 = (float)(-Math.cos(var15)) * var17;
               int var20 = v.lerp(dev.uwuclient.e7.w.TEXT_2, -1, var30);
               float var21 = 50.0F + 5.0F * var30;
               b.draw(var1, var26, var26.still, var18, var19 + 15.0F + var21 * 0.04F, var21, -0.38F, v.withAlpha(var20, 0.82F + 0.18F * var30));
               var1.textEllipsized(
                  dev.uwuclient.er.o.y.MEDIUM,
                  var26.name,
                  var18,
                  var19 + 29.0F,
                  10.2F,
                  92.0F,
                  v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var30),
                  dev.uwuclient.er.o.b.CENTER,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               if (var7.favourite(var26)) {
                  var1.icon("star", var18 + 21.0F, var19 - 30.0F, 8.5F, v.withAlpha(v.lerp(var8, -1, 0.3F), 0.9F));
               }
            }

            if (var5.emotes.isEmpty()) {
               var1.text(
                  dev.uwuclient.er.o.y.REGULAR,
                  "Right click an emote to keep it here",
                  0.0F,
                  -144.0F,
                  11.0F,
                  dev.uwuclient.e7.w.TEXT_3,
                  dev.uwuclient.er.o.b.CENTER,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }

            var1.popAlpha();
            float var25 = 73.0F;
            var1.circle(0.0F, 0.0F, var25, v.withAlpha(B0.m32(-16053995), 0.74F));
            var1.ring(0.0F, 0.0F, var25 - 0.5F, 1.0F, v.withAlpha(v.lerp(var8, -1, 0.2F), 0.22F + 0.3F * (var6 != null ? 1 : 0)));
            if (var6 != null) {
               float var27 = hoverClock;
               if (!var6.loops) {
                  var27 %= var6.seconds + 0.7F;
               }

               var1.glowCircle(0.0F, -4.0F, 20.0F, 46.0F, v.withAlpha(var8, 0.2F));
               b.draw(var1, var6, var27, 0.0F, 32.0F, 70.0F, -0.38F, v.lerp(var8, -1, 0.72F));
               var1.textEllipsized(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var6.name,
                  0.0F,
                  47.0F,
                  11.5F,
                  var25 * 2.0F - 30.0F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.CENTER,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               if (var7.favourite(var6) || starPulse > 0.0F) {
                  float var31 = 9.0F + 5.0F * starPulse;
                  var1.icon(var7.favourite(var6) ? "star" : "star-off", 0.0F, -var25 + 16.0F, var31, v.lerp(var8, -1, 0.3F));
               }
            } else {
               var1.icon(var5.icon, 0.0F, -15.0F, 22.0F, v.lerp(var8, -1, 0.3F));
               var1.text(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var5.name,
                  0.0F,
                  10.0F,
                  13.5F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.CENTER,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               String var28 = e.playing() ? "Tap to stop" : "Point and let go";
               var1.text(
                  dev.uwuclient.er.o.y.REGULAR, var28, 0.0F, 28.0F, 9.6F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
               );
               if (var5.count > 1) {
                  dots(var1, 0.0F, 44.0F, var5.index, var5.count, var8);
               }
            }

            float var29 = (float)Math.sqrt(pointerX * pointerX + pointerY * pointerY);
            if (var29 > 3.0F && open) {
               float var32 = pointerX / 128.0F * 68.0F;
               float var33 = pointerY / 128.0F * 68.0F;
               var1.glowCircle(var32, var33, 3.0F, 9.0F, v.withAlpha(var8, 0.5F));
               var1.circle(var32, var33, 2.6F, -1);
            }

            tabs(var1, var5, var8);
            hints(var1);
            var1.popAlpha();
            var1.pop();
         }
      }
   }

   private static void tabs(dev.uwuclient.er.w var0, k.g var1, int var2) {
      float var3 = 25.0F;
      float var4 = 6.0F;
      float var5 = -var4;
      ArrayList<k.g> var6 = new ArrayList<>();

      for (k.g var8 : PAGES) {
         if (var8.index == 0) {
            var6.add(var8);
            var5 += width(var0, var8) + var4;
         }
      }

      boolean var14 = var5 > 476.0F;
      if (var14) {
         var5 = (var6.size() - 1) * (32.0F + var4) + width(var0, var1);
      }

      float var15 = -var5 / 2.0F;
      float var9 = -256.0F;

      for (k.g var11 : var6) {
         boolean var12 = var11.name.equals(var1.name);
         float var13 = var14 && !var12 ? 32.0F : width(var0, var11);
         if (var12) {
            var0.roundRect(var15, var9, var13, var3, var3 / 2.0F, v.withAlpha(var2, 0.3F));
            var0.roundRectOutline(var15, var9, var13, var3, var3 / 2.0F, 1.0F, v.withAlpha(v.lerp(var2, -1, 0.3F), 0.55F));
         } else {
            var0.glass(var15, var9, var13, var3, var3 / 2.0F, v.withAlpha(B0.m32(-16119788), 0.55F), 1.0F, 1.15F, 0.012F);
            var0.roundRectOutline(var15, var9, var13, var3, var3 / 2.0F, 1.0F, 486539263);
         }

         var0.icon(var11.icon, var15 + 15.0F, var9 + var3 / 2.0F, 11.5F, var12 ? -1 : dev.uwuclient.e7.w.TEXT_2);
         if (!var14 || var12) {
            var0.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var11.name,
               var15 + 26.0F,
               var9 + var3 / 2.0F,
               10.5F,
               var12 ? -1 : dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         var15 += var13 + var4;
      }
   }

   private static float width(dev.uwuclient.er.w var0, k.g var1) {
      return 26.0F + var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var1.name, 10.5F) + 13.0F;
   }

   private static void dots(dev.uwuclient.er.w var0, float var1, float var2, int var3, int var4, int var5) {
      float var6 = 9.0F;
      float var7 = var1 - (var4 - 1) * var6 / 2.0F;

      for (int var8 = 0; var8 < var4; var8++) {
         var0.circle(var7 + var8 * var6, var2, var8 == var3 ? 2.6F : 2.0F, var8 == var3 ? v.lerp(var5, -1, 0.35F) : 1358954495);
      }
   }

   private static void hints(dev.uwuclient.er.w var0) {
      String[][] var1 = new String[][]{{"mouse", "Scroll", "browse"}, {"star", "Right click", "favourite"}, {"play", "Release", "play"}};
      float var2 = 22.0F;
      float var3 = -var2;
      float[] var4 = new float[var1.length];

      for (int var5 = 0; var5 < var1.length; var5++) {
         var4[var5] = 16.0F
            + var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var1[var5][1], 9.6F)
            + 5.0F
            + var0.textWidth(dev.uwuclient.er.o.y.REGULAR, var1[var5][2], 9.6F);
         var3 += var4[var5] + var2;
      }

      float var9 = -var3 / 2.0F;
      float var6 = -273.0F;
      var0.roundRect(var9 - 10.0F, var6 - 10.0F, var3 + 20.0F, 20.0F, 10.0F, v.withAlpha(B0.m32(-16119788), 0.8F));

      for (int var7 = 0; var7 < var1.length; var7++) {
         var0.icon(var1[var7][0], var9 + 6.0F, var6, 10.5F, dev.uwuclient.e7.w.TEXT_2);
         float var8 = var0.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var1[var7][1],
            var9 + 16.0F,
            var6,
            9.6F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var0.text(
            dev.uwuclient.er.o.y.REGULAR,
            var1[var7][2],
            var9 + 16.0F + var8 + 5.0F,
            var6,
            9.6F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var9 += var4[var7] + var2;
      }
   }

   static void dev(String[] var0) {
      String var1 = var0.length > 0 ? var0[0] : "";
      switch (var1) {
         case "open":
            press();
            break;
         case "close":
            cancel();
            break;
         case "release":
            release();
            break;
         case "point":
            double var3 = Math.toRadians(Float.parseFloat(var0[1]));
            float var5 = (var0.length > 2 ? Float.parseFloat(var0[2]) : 0.8F) * 128.0F;
            pointerY = 0.0F;
            pointerX = 0.0F;
            pointer(Math.sin(var3) * var5 / 0.62, -Math.cos(var3) * var5 / 0.62);
            break;
         case "page":
            scroll(var0.length > 1 && var0[1].equals("back") ? 1.0 : -1.0);
            break;
         case "click":
            click(var0.length > 1 ? Integer.parseInt(var0[1]) : 0);
      }
   }

   private static final class g {
      final String name;
      final String icon;
      final List<h> emotes;
      final int index;
      final int count;
      final boolean favourites;

      g(String var1, String var2, List<h> var3, int var4, int var5, boolean var6) {
         this.name = var1;
         this.icon = var2;
         this.emotes = var3;
         this.index = var4;
         this.count = var5;
         this.favourites = var6;
      }
   }
}
