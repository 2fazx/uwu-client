package dev.uwuclient.o6;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.uwuclient.e8.u;
import dev.uwuclient.e8.v;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.ei.k;
import dev.uwuclient.ei.x;
import dev.uwuclient.ei.y;
import dev.uwuclient.en.a;
import dev.uwuclient.en.e;
import dev.uwuclient.en.h;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.ql.r;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;
import net.minecraft.class_310;

final class d {
   private static List<d.p> items;
   private static final d.t.o NONE = () -> true;

   private d() {
   }

   static List<d.p> items() {
      if (items == null) {
         ArrayList<d.p> var0 = new ArrayList<>();
         y var1 = dev.uwuclient.eb.y.HALO;
         a var2 = dev.uwuclient.eb.y.WINGS;
         dev.uwuclient.s.m var3 = dev.uwuclient.eb.y.CAPE;
         dev.uwuclient.oi.j var4 = dev.uwuclient.eb.y.AURA;
         dev.uwuclient.ql.m var5 = dev.uwuclient.eb.y.TRAIL;
         dev.uwuclient.j.n var6 = dev.uwuclient.eb.y.JUMP_CIRCLES;
         v var7 = dev.uwuclient.eb.y.SKINS_3D;
         x var8 = new x();
         h var9 = new h();
         dev.uwuclient.s.a var10 = new dev.uwuclient.s.a();
         dev.uwuclient.oi.o var11 = new dev.uwuclient.oi.o();
         r var12 = new r();
         u var13 = new u();
         var0.add(
            new d.p(
               "halo",
               "Halo",
               "circle-dashed",
               var1,
               d.n.HEAD,
               null,
               var1.design,
               var8::draw,
               x::family,
               x::accent,
               new d.t(var1.colour, var1.skin, NONE),
               List.of(var1.skin, var1.size, var1.height, var1.glow, var1.follow, var1.floats),
               k::previewAppear,
               k::previewShine
            )
         );
         var0.add(
            new d.p(
               "wings",
               "Wings",
               "feather",
               var2,
               d.n.BACK,
               "back",
               var2.design,
               var9::draw,
               h::family,
               h::accent,
               new d.t(var2.colour, null, () -> h.tinted(Math.max(0, var2.design.index()))),
               List.of(var2.size, var2.glow, var2.rest, var2.jump),
               () -> e.preview(dev.uwuclient.en.t.b.SPREAD, 2.6F),
               () -> e.preview(dev.uwuclient.en.t.b.FLAP, 1.4F)
            )
         );
         var0.add(
            new d.p(
               "cape",
               "Cape",
               "flag",
               var3,
               d.n.BACK,
               "back",
               var3.design,
               var10::draw,
               dev.uwuclient.s.a::family,
               dev.uwuclient.s.a::accent,
               null,
               List.of(var3.glow, var3.speed, var3.motion),
               () -> {},
               () -> {}
            )
         );
         var0.add(
            new d.p(
               "aura",
               "Aura",
               "sparkles",
               var4,
               d.n.AROUND,
               null,
               var4.style,
               var11::draw,
               dev.uwuclient.oi.o::family,
               var0x -> 0,
               new d.j(var4.palette, var4.color),
               List.of(var4.palette, var4.size, var4.speed, var4.glow),
               dev.uwuclient.oi.u::previewGather,
               dev.uwuclient.oi.u::pulse
            )
         );
         var0.add(
            new d.p(
               "trail",
               "Trail",
               "wand-sparkles",
               var5,
               d.n.PATH,
               null,
               var5.style,
               var12::draw,
               var0x -> "",
               var0x -> 0,
               new d.j(var5.palette, var5.color),
               List.of(var5.palette, var5.length, var5.size, var5.glow),
               () -> {},
               () -> {}
            )
         );
         var0.add(
            new d.p(
               "rings",
               "Jump Circles",
               "circle-dot",
               var6,
               d.n.FEET,
               null,
               var6.palette,
               new m(),
               d::paletteFamily,
               var0x -> 0,
               new d.j(var6.palette, var6.color),
               List.of(var6.size, var6.duration, var6.glow),
               d::ring,
               d::ring
            )
         );
         var0.add(
            new d.p(
               "skin",
               "3D Skins",
               "shirt",
               var7,
               d.n.BODY,
               null,
               var7.skin,
               var13::draw,
               u::family,
               u::accent,
               null,
               List.of(var7.size, var7.depth, var7.hideArmor),
               () -> {},
               () -> {}
            )
         );
         var0.removeIf(var0x -> !dev.uwuclient.eb.y.all().contains(var0x.module));
         items = var0;
      }

      return items;
   }

   private static String paletteFamily(int var0) {
      String var1 = dev.uwuclient.eb.y.JUMP_CIRCLES.palette.modes().get(var0);
      return var1.equals("Custom") ? "Your colour" : (var1.equals("Accent") ? "Your accent" : "Palette");
   }

   static d.p byKey(String var0) {
      for (d.p var2 : items()) {
         if (var2.key.equalsIgnoreCase(var0) || var2.name.equalsIgnoreCase(var0)) {
            return var2;
         }
      }

      return null;
   }

   static void ring() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1724 != null) {
         B0.m63(var0.field_1724, 0.0, 0.0);
      }
   }

   static void begin() {
      for (d.p var1 : items()) {
         var1.wasOn = var1.module.switchedOn();

         for (dev.uwuclient.eb.k.d var3 : var1.module.settings()) {
            var1.was.add(var3.id(), var3.save());
         }

         var1.worn.snap(var1.on() ? 1.0F : 0.0F);
         var1.away = -1;
      }
   }

   static d.p clash(d.p var0) {
      for (d.p var2 : items()) {
         if (var2.on() && var0.clashes(var2)) {
            return var2;
         }
      }

      return null;
   }

   static d.p on(d.n var0) {
      for (d.p var2 : items()) {
         if (var2.spot == var0 && var2.on()) {
            return var2;
         }
      }

      return null;
   }

   static void putOn(d.p var0, boolean var1) {
      if (!var0.module.enabled()) {
         var0.module.setPreviewing(true);
      }

      if (var1) {
         var0.appear.run();
      }
   }

   static void takeOff(d.p var0) {
      var0.module.setPreviewing(false);
      if (var0.module.switchedOn()) {
         var0.module.setEnabled(false);
      }
   }

   static void giveBack() {
      for (d.p var1 : items()) {
         var1.load(var1.was);
         var1.module.setPreviewing(false);
         if (var1.module.switchedOn() != var1.wasOn) {
            var1.module.setEnabled(var1.wasOn);
         }
      }
   }

   static void wearAll() {
      for (d.p var1 : items()) {
         boolean var2 = var1.module.enabled();
         var1.module.setPreviewing(false);
         if (var1.module.switchedOn() != var2) {
            var1.module.setEnabled(var2);
         }
      }
   }

   static boolean changed() {
      for (d.p var1 : items()) {
         if (var1.module.enabled() != var1.wasOn || !var1.save().equals(var1.was)) {
            return true;
         }
      }

      return false;
   }

   static dev.uwuclient.eb.k.t number(d.p var0, String var1) {
      return var0.module.setting(var1) instanceof dev.uwuclient.eb.k.t var2 ? var2 : null;
   }

   static final class j implements d.s {
      private final dev.uwuclient.eb.k.y palette;
      private final w colour;

      j(dev.uwuclient.eb.k.y var1, w var2) {
         this.palette = var1;
         this.colour = var2;
      }

      @Override
      public boolean takes() {
         return true;
      }

      @Override
      public int now() {
         return 0xFF000000 | dev.uwuclient.et.s.resolve(this.palette.get(), this.colour.argb()).second;
      }

      @Override
      public boolean following() {
         return this.palette.is("Accent");
      }

      @Override
      public void set(int var1) {
         this.palette.set("Custom");
         this.colour.set(var1 | 0xFF000000);
      }

      @Override
      public void follow() {
         this.palette.set("Accent");
      }
   }

   static enum n {
      HEAD("On your head"),
      BACK("On your back"),
      BODY("You"),
      AROUND("Around you"),
      FEET("At your feet"),
      PATH("Round you");

      final String label;

      private n(String var3) {
         this.label = var3;
      }
   }

   static final class p {
      final String key;
      final String name;
      final String icon;
      final dev.uwuclient.eb.v module;
      final d.n spot;
      final String group;
      final dev.uwuclient.eb.k.y design;
      final q art;
      final IntFunction<String> family;
      final IntUnaryOperator accent;
      final d.s tint;
      final List<dev.uwuclient.eb.k.d<?>> adjust;
      final Runnable appear;
      final Runnable changed;
      boolean wasOn;
      final JsonObject was = new JsonObject();
      final z chip = z.smooth(0.0F);
      final z chipHover = z.smooth(0.0F);
      final z worn = z.smooth(0.0F);
      final z bump = new z(0.0F, 520.0F, 18.0F);
      final float[] chipRect = new float[4];
      final z[] hover;
      final z[] pick;
      final float[][] cards;
      int away = -1;

      p(
         String var1,
         String var2,
         String var3,
         dev.uwuclient.eb.v var4,
         d.n var5,
         String var6,
         dev.uwuclient.eb.k.y var7,
         q var8,
         IntFunction<String> var9,
         IntUnaryOperator var10,
         d.s var11,
         List<dev.uwuclient.eb.k.d<?>> var12,
         Runnable var13,
         Runnable var14
      ) {
         this.key = var1;
         this.name = var2;
         this.icon = var3;
         this.module = var4;
         this.spot = var5;
         this.group = var6;
         this.design = var7;
         this.art = var8;
         this.family = var9;
         this.accent = var10;
         this.tint = var11;
         this.adjust = var12;
         this.appear = var13;
         this.changed = var14;
         int var15 = var7.modes().size();
         this.hover = new z[var15];
         this.pick = new z[var15];
         this.cards = new float[var15][4];

         for (int var16 = 0; var16 < var15; var16++) {
            this.hover[var16] = z.smooth(0.0F);
            this.pick[var16] = z.smooth(0.0F);
         }
      }

      boolean on() {
         return this.module.enabled();
      }

      int designs() {
         return this.design.modes().size();
      }

      int chosen() {
         return Math.max(0, this.design.index());
      }

      String designName() {
         return this.design.get();
      }

      String designName(int var1) {
         return this.design.modes().get(var1);
      }

      boolean clashes(d.p var1) {
         return var1 != this && (var1.spot == this.spot && this.group == null || this.group != null && this.group.equals(var1.group));
      }

      JsonObject save() {
         JsonObject var1 = new JsonObject();

         for (dev.uwuclient.eb.k.d var3 : this.module.settings()) {
            var1.add(var3.id(), var3.save());
         }

         return var1;
      }

      void load(JsonObject var1) {
         for (dev.uwuclient.eb.k.d var3 : this.module.settings()) {
            JsonElement var4 = var1.get(var3.id());
            if (var4 != null) {
               try {
                  var3.load(var4);
               } catch (RuntimeException var6) {
               }
            }
         }
      }
   }

   interface s {
      boolean takes();

      int now();

      boolean following();

      void set(int var1);

      void follow();
   }

   static final class t implements d.s {
      private final w colour;
      private final dev.uwuclient.eb.k.v skin;
      private final d.t.o takes;

      t(w var1, dev.uwuclient.eb.k.v var2, d.t.o var3) {
         this.colour = var1;
         this.skin = var2;
         this.takes = var3;
      }

      @Override
      public boolean takes() {
         return this.takes.takes();
      }

      @Override
      public int now() {
         return this.colour.argb();
      }

      @Override
      public boolean following() {
         return this.colour.following() && (this.skin == null || !this.skin.enabled());
      }

      @Override
      public void set(int var1) {
         if (this.skin != null) {
            this.skin.set(false);
         }

         this.colour.set(var1 | 0xFF000000);
      }

      @Override
      public void follow() {
         if (this.skin != null) {
            this.skin.set(false);
         }

         this.colour.follow();
      }

      interface o {
         boolean takes();
      }
   }
}
