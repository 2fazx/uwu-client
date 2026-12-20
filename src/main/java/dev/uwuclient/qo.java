package dev.uwuclient;

import dev.uwuclient.e5.h;
import dev.uwuclient.e5.p;
import dev.uwuclient.e7.p.d;
import dev.uwuclient.e8.m;
import dev.uwuclient.ec.i;
import dev.uwuclient.ee.t;
import dev.uwuclient.el.s;
import dev.uwuclient.eo.e;
import dev.uwuclient.er.o.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.q;
import dev.uwuclient.o5.g;
import dev.uwuclient.o9.u;
import dev.uwuclient.ob.f;
import dev.uwuclient.ol.l;
import dev.uwuclient.ov.v;
import dev.uwuclient.qe.dh;
import dev.uwuclient.qp.j;
import dev.uwuclient.qw.z;
import dev.uwuclient.u.b;
import dev.uwuclient.x.w;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStarted;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AfterKeyPress;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_433;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_3675.class_307;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class qo implements ClientModInitializer {
   public static final String MOD_ID = "uwuclient";
   public static final String NAME = "uwu client";
   public static final Logger LOGGER = LoggerFactory.getLogger("uwu client");
   public static final boolean DEV = t.development() && Boolean.getBoolean("uwuclient.dev");
   private static class_304 menuKey;
   private static class_304 showcaseKey;

   public static class_2960 id(String var0) {
      return class_2960.method_60655("uwuclient", var0);
   }

   public static class_304 menuKey() {
      return menuKey;
   }

   public void onInitializeClient() {
      h.run();
      v.init();
      y.load();
      dev.uwuclient.eb.y.init();
      p.load();
      B0.m0();
      q.init();
      B0.m1();
      boolean var1 = !qf.visuals();
      if (var1) {
         B0.m2();
         g.init();
      }

      dev.uwuclient.eb.y.HUD_HIDER.initHud();
      B0.m3();
      B0.m4();
      if (var1) {
         dev.uwuclient.ou.h.init();
         dev.uwuclient.c.p.init();
      }

      dev.uwuclient.i.v.init();
      B0.m5();
      B0.m6();
      i.init();
      dev.uwuclient.ov.i.init();
      if (var1) {
         w.init();
         dev.uwuclient.k.p.init();
         dev.uwuclient.ot.y.init();
         dev.uwuclient.e0.p.init();
         l.init();
         dh.init();
         f.init();
         u.init();
      }

      if (DEV && var1) {
         e.init();
      }

      j.init();
      B0.m7();
      if (var1) {
         dev.uwuclient.eb.y.FREECAM.init();
      }

      dev.uwuclient.eb.y.FREELOOK.init();
      z.init();
      dev.uwuclient.om.l.init();
      class_11900 var2 = class_11900.method_74698(id("main"));
      menuKey = KeyBindingHelper.registerKeyBinding(new class_304("key.uwuclient.menu", class_307.field_1668, 344, var2));
      showcaseKey = KeyBindingHelper.registerKeyBinding(
         new class_304("key.uwuclient.showcase", class_307.field_1668, class_3675.field_16237.method_1444(), var2)
      );
      B0.m8(var2);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1x -> {
         if (var1) {
            B0.m21(var1x);
         }

         B0.m22(var1x);
         B0.m23(var1x);
         dev.uwuclient.eb.y.CREAMY_KEYS.tick();
         B0.m24();
         B0.m25(var1x);
         B0.m26(var1x);
         dev.uwuclient.oz.e.tick(var1x);
         B0.m27(var1x);
         dev.uwuclient.e8.j.tick(var1x);
         B0.m28(var1x);
         s.tick(var1x);
         boolean var2x = false;

         while (menuKey.method_1436()) {
            var2x = true;
         }

         B0.m29(var1x, var2x);

         while (showcaseKey.method_1436()) {
            if (!(var1x.field_1755 instanceof d)) {
               var1x.method_1507(new d(var1x.field_1755));
            }
         }
      });
      ScreenEvents.AFTER_INIT.register((AfterInit)(var0, var1x, var2x, var3) -> {
         if (var1x instanceof class_442 || var1x instanceof class_433) {
            ScreenKeyboardEvents.afterKeyPress(var1x).register((AfterKeyPress)(var1xx, var2xx) -> {
               if (menuKey.method_1417(var2xx)) {
                  B0.m20(var0);
               } else if (showcaseKey.method_1417(var2xx)) {
                  var0.method_1507(new d(var1xx));
               }
            });
         }
      });
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> B0.m19());
      WorldRenderEvents.BEFORE_TRANSLUCENT.register(B0::m9);
      WorldRenderEvents.BEFORE_TRANSLUCENT.register(m::render);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var1x, var2x) -> {
         B0.m17(var2x);
         dev.uwuclient.oz.e.reset();
         dev.uwuclient.e8.j.leave();
         if (var1) {
            B0.m18();
         }

         B0.m12();
         B0.m13();
         B0.m14();
         B0.m15();
      });
      ClientLifecycleEvents.CLIENT_STARTED.register((ClientStarted)var0 -> {
         Thread var1x = new Thread(() -> {
            try {
               dev.uwuclient.u.q.warmUp();
            } catch (Throwable var1xx) {
               LOGGER.error("Could not load the knives", var1xx);
            }
         }, "uwu client warm-up");
         var1x.setDaemon(true);
         var1x.setPriority(1);
         var1x.start();
      });
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> B0.m16());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         dev.uwuclient.e8.j.leave();
         m.close();
      });
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> b.close());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         B0.m12();
         B0.m13();
         B0.m14();
         B0.m15();
      });
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> B0.m11());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> p.save());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> B0.m10());
      LOGGER.info("{} initialised", "uwu client");
   }

   public static void openMenu(class_310 var0) {
      if (!(var0.field_1755 instanceof dev.uwuclient.e7.i.h)) {
         class_437 var1 = var0.field_1755;
         var0.method_1507(new dev.uwuclient.e7.i.h(var1));
      }
   }
}
