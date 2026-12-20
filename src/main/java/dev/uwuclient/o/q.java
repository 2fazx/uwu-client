package dev.uwuclient.o;

import dev.uwuclient.qf;
import dev.uwuclient.qo;
import dev.uwuclient.eb.v;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.i.b;
import dev.uwuclient.o.i.c;
import dev.uwuclient.o.i.f;
import dev.uwuclient.o.i.h;
import dev.uwuclient.o.i.i;
import dev.uwuclient.o.i.l;
import dev.uwuclient.o.i.m;
import dev.uwuclient.o.i.n;
import dev.uwuclient.o.i.r;
import dev.uwuclient.o.i.w;
import dev.uwuclient.o.i.x;
import dev.uwuclient.o.i.y;
import dev.uwuclient.o.i.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3928;
import net.minecraft.class_9779;

public final class q {
   public static final float GAP = 3.0F;
   private static final float PIN_FLIGHT = 0.5F;
   private static final List<p> ELEMENTS = new ArrayList<>();
   private static final List<g> GROUPS = new ArrayList<>();
   private static final Map<String, p> BY_ID = new HashMap<>();
   private static final Set<p> CLAIMED = new HashSet<>();
   private static final t CONTEXT = new t();
   private static final s VANILLA = new s();
   private static long laidOutFrame = -1L;
   public static n potions;
   public static dev.uwuclient.o.i.u target;
   public static c hotbar;

   private q() {
   }

   public static void registerElements(Consumer<v> var0) {
      potions = new n();
      target = new dev.uwuclient.o.i.u();
      hotbar = new c();
      p[] var1 = new p[]{
         hotbar,
         new dev.uwuclient.o.i.v(),
         new b(),
         new dev.uwuclient.o.i.d(),
         new f(),
         new dev.uwuclient.o.i.a(),
         new m(),
         new i(),
         new dev.uwuclient.o.i.t(),
         potions,
         new dev.uwuclient.o.i.p(),
         new dev.uwuclient.o.i.o(),
         new w(),
         new h(),
         new x(),
         new dev.uwuclient.o.i.s(),
         new dev.uwuclient.o.i.e(),
         new y(),
         new r(),
         new dev.uwuclient.o.i.g(),
         new dev.uwuclient.o.i.k(),
         new l(),
         new z(),
         target
      };

      for (p var5 : var1) {
         if (qf.allows(var5.id())) {
            ELEMENTS.add(var5);
            var0.accept(var5);
         }
      }

      var0.accept(dev.uwuclient.eb.y.SPOTIFY);
      ELEMENTS.addAll(dev.uwuclient.eb.y.SPOTIFY.parts());
      if (qf.allows(dev.uwuclient.eb.y.MACE_BOT.id())) {
         ELEMENTS.addAll(dev.uwuclient.eb.y.MACE_BOT.parts());
      }

      if (qf.allows(dev.uwuclient.eb.y.SPEAR_LANCE.id())) {
         ELEMENTS.addAll(dev.uwuclient.eb.y.SPEAR_LANCE.parts());
      }

      ELEMENTS.addAll(dev.uwuclient.eb.y.CHRISTMAS_RADIO.parts());
      if (qf.allows(dev.uwuclient.eb.y.CHUNK_FINDER.id())) {
         ELEMENTS.addAll(dev.uwuclient.eb.y.CHUNK_FINDER.parts());
      }

      if (qf.allows(dev.uwuclient.eb.y.AUTO_BASE_FINDER.id())) {
         ELEMENTS.addAll(dev.uwuclient.eb.y.AUTO_BASE_FINDER.parts());
      }

      for (p var8 : ELEMENTS) {
         BY_ID.put(var8.id(), var8);
      }

      for (int var7 = 1; var7 <= 8; var7++) {
         g var9 = new g(var7);
         GROUPS.add(var9);
         ELEMENTS.add(var9);
      }
   }

   public static List<p> elements() {
      return ELEMENTS;
   }

   static List<g> groups() {
      return GROUPS;
   }

   public static boolean layout(dev.uwuclient.eb.k.d<?> var0) {
      for (p var2 : ELEMENTS) {
         if (var0 != var2.posX && var0 != var2.posY && var0 != var2.placed) {
            if (!(var2 instanceof g var3) || var0 != var3.members && var0 != var3.axis && var0 != var3.size) {
               continue;
            }

            return true;
         }

         return true;
      }

      return false;
   }

   static g freeGroup() {
      for (g var1 : GROUPS) {
         if (var1.free()) {
            return var1;
         }
      }

      return null;
   }

   public static void init() {
      HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, qo.id("hud"), q::extract);
      HudElementRegistry.replaceElement(VanillaHudElements.STATUS_EFFECTS, var0 -> (var1, var2) -> {
         if (!potions.hidesVanillaIcons()) {
            var0.render(var1, var2);
         }
      });
      c.hook();
   }

   public static boolean frontWanted() {
      return hotbar != null && hotbar.enabled();
   }

   private static boolean shouldRender() {
      class_310 var0 = class_310.method_1551();
      if (B0.m43()) {
         return false;
      } else {
         return a.previewing()
            ? true
            : var0.field_1687 != null
               && var0.field_1724 != null
               && !var0.field_1690.field_1842
               && !(var0.field_1755 instanceof class_3928)
               && !(var0.field_1755 instanceof dev.uwuclient.o4.e);
      }
   }

   public static void extract(class_332 var0, class_9779 var1) {
      if (shouldRender()) {
         t var2 = layout();
         if (!(a.hudShown() < 0.5F)) {
            float var3 = dev.uwuclient.er.t.get().hudToGui();

            for (p var5 : ELEMENTS) {
               if (var5.laidOut && !(var5.presence.value() < 0.85F)) {
                  float var6 = var5.renderScale.value();
                  VANILLA.begin(var0, var5.renderX.value() * var3, var5.renderY.value() * var3, var6 * var3);
                  var5.renderVanilla(VANILLA, var2);
               }
            }
         }
      }
   }

   public static void renderLayer() {
      dev.uwuclient.er.t var0 = dev.uwuclient.er.t.get();
      var0.setHudScale(dev.uwuclient.eb.y.HUD.scale.floatValue());
      if (shouldRender()) {
         t var1 = layout();
         dev.uwuclient.er.w var2 = var0.hudCanvas();
         a.renderBackdrop(var2, var1);
         float var3 = a.hudShown();
         if (var3 > 0.005F) {
            var2.pushAlpha(var3);
            p var4 = a.dragged();

            for (p var6 : ELEMENTS) {
               if (var6 != var4 && var6.group == null) {
                  drawUnit(var2, var6, var1);
               }
            }

            if (var4 != null) {
               drawUnit(var2, var4, var1);
            }

            var2.popAlpha();
         }

         if (var3 >= 0.5F) {
            dev.uwuclient.er.w var7 = var0.hudFrontCanvas();

            for (p var9 : ELEMENTS) {
               if (var9.group == null && var9.front() && var9.laidOut && var9.presence.value() >= 0.85F) {
                  drawFront(var7, var9, var1);
               }
            }
         }
      }

      B0.m189();
      B0.m190();
      dev.uwuclient.o5.g.render();
      B0.m191();
      B0.m192();
      B0.m193();
      dev.uwuclient.o9.g.render();
      dev.uwuclient.o4.x.render();
      dev.uwuclient.o8.s.render();
      B0.m194();
      dev.uwuclient.oz.k.render();
      var0.flushHud();
   }

   private static void drawUnit(dev.uwuclient.er.w var0, p var1, t var2) {
      float var3 = a.ghost(var1);
      var0.pushAlpha(var3);
      draw(var0, var1, var2);
      if (var1 instanceof g var4) {
         for (p var6 : var4.list) {
            float var7 = Math.abs(var6.dockX.value()) + Math.abs(var6.dockY.value());
            var0.pushAlpha(1.0F - 0.55F * Math.min(1.0F, var7 / 24.0F));
            draw(var0, var6, var2);
            var0.popAlpha();
         }
      }

      var0.popAlpha();
   }

   private static void draw(dev.uwuclient.er.w var0, p var1, t var2) {
      float var3 = var1.presence.value();
      if (var1.laidOut && !(var3 <= 0.005F)) {
         float var4 = var1.renderScale.value();
         float var5 = var1.width;
         float var6 = var1.height;
         var0.push();
         var0.translate(var1.renderX.value() + var5 * var4 / 2.0F, var1.renderY.value() + var6 * var4 / 2.0F);
         var0.scale(var4 * (0.92F + 0.08F * Math.min(1.0F, var3)));
         var0.translate(-var5 / 2.0F, -var6 / 2.0F);
         var0.pushAlpha(Math.min(1.0F, var3));
         var1.render(var0, var2);
         var0.popAlpha();
         var0.pop();
      }
   }

   private static void drawFront(dev.uwuclient.er.w var0, p var1, t var2) {
      float var3 = var1.presence.value();
      float var4 = var1.renderScale.value();
      float var5 = var1.width;
      float var6 = var1.height;
      var0.push();
      var0.translate(var1.renderX.value() + var5 * var4 / 2.0F, var1.renderY.value() + var6 * var4 / 2.0F);
      var0.scale(var4 * (0.92F + 0.08F * Math.min(1.0F, var3)));
      var0.translate(-var5 / 2.0F, -var6 / 2.0F);
      var1.renderFront(var0, var2);
      var0.pop();
   }

   static t layout() {
      dev.uwuclient.er.t var0 = dev.uwuclient.er.t.get();
      t var1 = CONTEXT;
      if (laidOutFrame == var0.frame()) {
         return var1;
      } else {
         laidOutFrame = var0.frame();
         class_310 var2 = class_310.method_1551();
         dev.uwuclient.er.w var3 = var0.hudCanvas();
         var1.mc = var2;
         var1.player = var2.field_1724;
         var1.level = var2.field_1687;
         var1.time = var0.time();
         var1.dt = var0.delta();
         var1.partialTick = var2.method_61966().method_60637(true);
         var1.editing = a.active();
         var1.width = var3.width();
         var1.height = var3.height();
         B0.m195(var1.dt);
         resolveGroups();

         for (p var5 : ELEMENTS) {
            if (var5 instanceof g var6 && var6.list.isEmpty()) {
               var6.laidOut = false;
               var6.positioned = false;
               var6.presence.snap(0.0F);
            } else {
               boolean var14 = var5.shown() && (var1.editing || var5.hasContent(var1));
               var5.wanted = var14;
               var5.updatePresence(var14, var1.dt);
               if (!var14 && var5.presence.value() <= 0.005F) {
                  var5.laidOut = false;
                  var5.positioned = false;
               } else {
                  var5.measure(var1, var5.measure);
                  var5.width = Math.max(1.0F, var5.measure[0]);
                  var5.height = Math.max(1.0F, var5.measure[1]);
                  if (var5.group != null) {
                     var5.laidOut = true;
                     var5.pinned = false;
                  } else {
                     float var7 = var1.width - 12.0F - var5.screenWidth();
                     float var8 = var1.height - 12.0F - var5.screenHeight();
                     var5.x = 6.0F + (var7 > 0.0F ? var5.posX.floatValue() * var7 : var7 / 2.0F);
                     var5.y = 6.0F + (var8 > 0.0F ? var5.posY.floatValue() * var8 : var8 / 2.0F);
                     var5.laidOut = true;
                     boolean var9 = var5.pinned;
                     var5.pinned = var5.pin(var1, var5.pin);
                     if (var5.pinned) {
                        var5.x = var5.pin[0];
                        var5.y = var5.pin[1];
                        var5.pinScale = var5.pin[2];
                        if (!var9 && var5.positioned) {
                           var5.pinFromX = var5.renderX.value();
                           var5.pinFromY = var5.renderY.value();
                           var5.pinFromScale = var5.renderScale.value();
                           var5.pinFlight = 0.0F;
                        }
                     }
                  }
               }
            }
         }

         flowUnplaced(var1);

         for (p var12 : ELEMENTS) {
            if (var12.laidOut && var12.group == null) {
               var12.dockedTo = null;
               if (var12.pinned) {
                  follow(var12, var1.dt);
               } else if (!var12.positioned) {
                  var12.renderX.snap(var12.x);
                  var12.renderY.snap(var12.y);
                  var12.renderScale.snap(var12.scale());
                  var12.positioned = true;
               } else {
                  var12.renderX.target(var12.x).update(var1.dt);
                  var12.renderY.target(var12.y).update(var1.dt);
                  var12.renderScale.target(var12.scale()).update(var1.dt);
               }
            }
         }

         for (g var13 : GROUPS) {
            if (var13.laidOut) {
               var13.placeMembers(var1);
            }
         }

         return var1;
      }
   }

   private static void resolveGroups() {
      CLAIMED.clear();

      for (p var1 : ELEMENTS) {
         var1.group = null;
      }

      for (g var5 : GROUPS) {
         var5.resolve(BY_ID, CLAIMED);
         if (var5.list.isEmpty() && !var5.free()) {
            var5.clear();
         } else if (var5.list.size() == 1) {
            p var2 = var5.list.getFirst();
            var2.posX.set(var5.posX.get());
            var2.posY.set(var5.posY.get());
            var2.placed.set(var5.placed.get());
            var2.size.set(var5.size.get());
            CLAIMED.remove(var2);
            var5.clear();
         }

         for (p var3 : var5.list) {
            var3.group = var5;
         }
      }
   }

   private static void follow(p var0, float var1) {
      float var2 = var0.x;
      float var3 = var0.y;
      float var4 = var0.pinScale;
      if (!var0.positioned) {
         var0.pinFlight = 1.0F;
         var0.positioned = true;
      }

      if (var0.pinFlight < 1.0F) {
         var0.pinFlight = Math.min(1.0F, var0.pinFlight + dev.uwuclient.ex.t.MENU.dt(var1) / 0.5F);
         float var5 = dev.uwuclient.ex.s.STANDARD.apply(var0.pinFlight);
         var2 = var0.pinFromX + (var2 - var0.pinFromX) * var5;
         var3 = var0.pinFromY + (var3 - var0.pinFromY) * var5;
         var4 = var0.pinFromScale + (var4 - var0.pinFromScale) * var5;
      }

      var0.renderX.snap(var2);
      var0.renderY.snap(var3);
      var0.renderScale.snap(var4);
   }

   private static void flowUnplaced(t var0) {
      for (int var1 = 0; var1 < ELEMENTS.size(); var1++) {
         p var2 = ELEMENTS.get(var1);
         if (var2.arranged() && !var2.placed.enabled()) {
            boolean var3 = var2.y + var2.screenHeight() / 2.0F > var0.height / 2.0F;

            for (int var4 = 0; var4 < ELEMENTS.size(); var4++) {
               boolean var5 = false;

               for (int var6 = 0; var6 < ELEMENTS.size(); var6++) {
                  p var7 = ELEMENTS.get(var6);
                  if (var6 != var1
                     && (var6 < var1 || var7.placed.enabled())
                     && var7.arranged()
                     && var7.presence.value() > 0.05F
                     && overlaps(var2, var2.x, var2.y, var7, 3.0F)) {
                     var2.y = var3 ? var7.y - var2.screenHeight() - 3.0F : var7.y + var7.screenHeight() + 3.0F;
                     var5 = true;
                  }
               }

               if (!var5) {
                  break;
               }
            }

            var2.y = Math.max(6.0F, Math.min(var0.height - 6.0F - var2.screenHeight(), var2.y));
         }
      }
   }

   static boolean overlaps(p var0, float var1, float var2, p var3, float var4) {
      return var1 < var3.x + var3.screenWidth() + var4
         && var1 + var0.screenWidth() + var4 > var3.x
         && var2 < var3.y + var3.screenHeight() + var4
         && var2 + var0.screenHeight() + var4 > var3.y;
   }
}
