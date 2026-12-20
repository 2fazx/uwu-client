package dev.uwuclient.eb;

import dev.uwuclient.qf;
import dev.uwuclient.c.l;
import dev.uwuclient.c.u;
import dev.uwuclient.e1.d;
import dev.uwuclient.e9.z;
import dev.uwuclient.eh.e;
import dev.uwuclient.eq.i;
import dev.uwuclient.et.j;
import dev.uwuclient.ez.x;
import dev.uwuclient.h.g;
import dev.uwuclient.k.t;
import dev.uwuclient.l.n;
import dev.uwuclient.l.w;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B1;
import dev.uwuclient.m.a;
import dev.uwuclient.o.k;
import dev.uwuclient.o3.h;
import dev.uwuclient.o_.m.s;
import dev.uwuclient.ob.q;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.ox.c;
import dev.uwuclient.oz.r;
import dev.uwuclient.qe.dd;
import dev.uwuclient.qw.p;
import dev.uwuclient.s.m;
import dev.uwuclient.stream.S2356;
import dev.uwuclient.y.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class y {
   private static final Map<String, v> BY_ID = new LinkedHashMap<>();
   private static final Map<b, List<v>> BY_CATEGORY = new EnumMap<>(b.class);
   private static List<v> ALL = List.of();
   public static final c SKY = new c();
   public static final j AMBIENCE = new j();
   public static final x MIST = new x();
   public static final dev.uwuclient.oo.y HAZE = new dev.uwuclient.oo.y();
   public static final dev.uwuclient.w.y WEATHER = new dev.uwuclient.w.y();
   public static final a AFTERGLOW = new a();
   public static final h RADIANCE = new h();
   public static final dev.uwuclient.ou.v TARGET_ESP = new dev.uwuclient.ou.v();
   public static final dev.uwuclient.c.a PLAYER_ESP = new dev.uwuclient.c.a();
   public static final dev.uwuclient.c.v STORAGE_ESP = new dev.uwuclient.c.v();
   public static final l BLOCK_ESP = new l();
   public static final u BLOCK_ENTITY_DEBUG = new u();
   public static final z SHOCKWAVE = new z();
   public static final dev.uwuclient.r.z GLASS = new dev.uwuclient.r.z();
   public static final dev.uwuclient.od.v XRAY = new dev.uwuclient.od.v();
   public static final dev.uwuclient.oc.v BOKEH = new dev.uwuclient.oc.v();
   public static final dev.uwuclient.on.z CUSTOM_CROSSHAIR = new dev.uwuclient.on.z();
   public static final k HUD_HIDER = new k();
   public static final dev.uwuclient.z.l INVENTORY = new dev.uwuclient.z.l();
   public static final e CUTE_WORLD = new e();
   public static final dev.uwuclient.v.x CYBERSPACE = new dev.uwuclient.v.x();
   public static final dev.uwuclient.e_.e CHROMA = new dev.uwuclient.e_.e();
   public static final dev.uwuclient.og.c ZOOM = new dev.uwuclient.og.c();
   public static final d FREECAM = new d();
   public static final dev.uwuclient.ea.e FREELOOK = new dev.uwuclient.ea.e();
   public static final dev.uwuclient.p.v AUTO_TOOL = new dev.uwuclient.p.v();
   public static final dev.uwuclient.oy.a AUTO_TPA = new dev.uwuclient.oy.a();
   public static final w FAKE_PAY = new w();
   public static final n FAKE_STATS = new n();
   public static final dev.uwuclient.o9.k ANTI_VANISH = new dev.uwuclient.o9.k();
   public static final dev.uwuclient.o4.h GOLIATH_ATLAS = new dev.uwuclient.o4.h();
   public static final dev.uwuclient.o4.c GOLIATH_RTP = new dev.uwuclient.o4.c();
   public static final dev.uwuclient.em.j TIME = new dev.uwuclient.em.j();
   public static final p FULLBRIGHT = new p();
   public static final o FACE_USE = new o();
   public static final q BYPASS = new q();
   public static final dev.uwuclient.qs.q MOUNTS = new dev.uwuclient.qs.q();
   public static final dev.uwuclient.u.e KNIVES = new dev.uwuclient.u.e();
   public static final dev.uwuclient.ev.f BLOCK_OUTLINE = new dev.uwuclient.ev.f();
   public static final dev.uwuclient.o1.l PLACE_ANIMATION = new dev.uwuclient.o1.l();
   public static final dev.uwuclient.e3.l LOW_FIRE = new dev.uwuclient.e3.l();
   public static final dev.uwuclient.i.h NICK_HIDER = new dev.uwuclient.i.h();
   public static final S2356 STREAM_PRO = new S2356();
   public static final dev.uwuclient.ek.h ROLES = new dev.uwuclient.ek.h();
   public static final dev.uwuclient.t.q NAME_TAGS = new dev.uwuclient.t.q();
   public static final t SUS_CHUNK_FINDER = new t();
   public static final dev.uwuclient.ot.h OPSEC_AVENGERS = new dev.uwuclient.ot.h();
   public static final dev.uwuclient.e0.o LIGHT_DEBUG = new dev.uwuclient.e0.o();
   public static final dev.uwuclient.ol.b CAVE_ANALYZER = new dev.uwuclient.ol.b();
   public static final dd AUTO_BASE_FINDER = new dd();
   public static final dev.uwuclient.f.q HAND_MOVEMENT = new dev.uwuclient.f.q();
   public static final dev.uwuclient.j.n JUMP_CIRCLES = new dev.uwuclient.j.n();
   public static final m CAPE = new m();
   public static final dev.uwuclient.en.a WINGS = new dev.uwuclient.en.a();
   public static final dev.uwuclient.ei.y HALO = new dev.uwuclient.ei.y();
   public static final r EMOTES = new r();
   public static final dev.uwuclient.e8.v SKINS_3D = new dev.uwuclient.e8.v();
   public static final dev.uwuclient.ql.m TRAIL = new dev.uwuclient.ql.m();
   public static final dev.uwuclient.oi.j AURA = new dev.uwuclient.oi.j();
   public static final dev.uwuclient.qr.z SILENT_AURA = new dev.uwuclient.qr.z();
   public static final dev.uwuclient.oe.c AIM_ASSIST = new dev.uwuclient.oe.c();
   public static final dev.uwuclient.es.j AUTO_CLICKER = new dev.uwuclient.es.j();
   public static final dev.uwuclient.op.j TRIGGERBOT = new dev.uwuclient.op.j();
   public static final dev.uwuclient.ep.u HIT_SELECT = new dev.uwuclient.ep.u();
   public static final dev.uwuclient.ej.k W_TAP = new dev.uwuclient.ej.k();
   public static final dev.uwuclient.ed.v HIT_FLICK = new dev.uwuclient.ed.v();
   public static final dev.uwuclient.d.c SHIELD_BREAKER = new dev.uwuclient.d.c();
   public static final dev.uwuclient.n.m BACKTRACK = new dev.uwuclient.n.m();
   public static final dev.uwuclient.ew.k VELOCITY = new dev.uwuclient.ew.k();
   public static final dev.uwuclient.b.k GRIM_BYPASSES = new dev.uwuclient.b.k();
   public static final dev.uwuclient.eq.z INVENTORY_MOVE = new dev.uwuclient.eq.z();
   public static final i WATER_SPEED = new i();
   public static final dev.uwuclient.eq.h ELYTRA_RECAST = new dev.uwuclient.eq.h();
   public static final dev.uwuclient.om.d AUTO_ELYTRA = new dev.uwuclient.om.d();
   public static final dev.uwuclient.eq.l TARGET_STRAFE = new dev.uwuclient.eq.l();
   public static final dev.uwuclient.eq.u CLICK_PEARL = new dev.uwuclient.eq.u();
   public static final dev.uwuclient.eq.q AUTO_POTION = new dev.uwuclient.eq.q();
   public static final dev.uwuclient.eq.p AUTO_GAPPLE = new dev.uwuclient.eq.p();
   public static final dev.uwuclient.eq.y FAKE_LAG = new dev.uwuclient.eq.y();
   public static final g MACE_BOT = new g();
   public static final dev.uwuclient.o5.e SPEAR_LANCE = new dev.uwuclient.o5.e();
   public static final dev.uwuclient.of.i AUTO_TOTEM = new dev.uwuclient.of.i();
   public static final dev.uwuclient.of.b CRYSTAL_ASSIST = new dev.uwuclient.of.b();
   public static final dev.uwuclient.of.d CRYSTAL_AURA = new dev.uwuclient.of.d();
   public static final dev.uwuclient.eg.c UHC_BOT = new dev.uwuclient.eg.c();
   public static final dev.uwuclient.o_.z BOT_SPEAR_MACE = new dev.uwuclient.o_.h.b();
   public static final dev.uwuclient.o_.z BOT_SWORD = new dev.uwuclient.o_.t.f();
   public static final dev.uwuclient.o_.z BOT_CRYSTAL = new s();
   public static final dev.uwuclient.o_.z BOT_POT = new dev.uwuclient.o_.x.e();
   public static final dev.uwuclient.e6.v RIPPLE = new dev.uwuclient.e6.v();
   public static final dev.uwuclient.e4.v HIT_SPLASH = new dev.uwuclient.e4.v();
   public static final dev.uwuclient.x.h CHUNK_FINDER = new dev.uwuclient.x.h();
   public static final dev.uwuclient.eo.h PACKET_PROBE = new dev.uwuclient.eo.h();
   public static final dev.uwuclient.eb.t.u INTERFACE = new dev.uwuclient.eb.t.u();
   public static final dev.uwuclient.eb.t.y SELF_DESTRUCT = new dev.uwuclient.eb.t.y();
   public static final dev.uwuclient.a.r KEYBINDS = new dev.uwuclient.a.r();
   public static final dev.uwuclient.oh.z HOME = new dev.uwuclient.oh.z();
   public static final dev.uwuclient.eb.t.g HUD = new dev.uwuclient.eb.t.g();
   public static final dev.uwuclient.eb.t.n MOTION = new dev.uwuclient.eb.t.n();
   public static final dev.uwuclient.eb.t.m SOUND = new dev.uwuclient.eb.t.m();
   public static final dev.uwuclient.eb.t.k CREAMY_KEYS = new dev.uwuclient.eb.t.k();
   public static final dev.uwuclient.ok.u PROFILE = new dev.uwuclient.ok.u();
   public static final dev.uwuclient.e.a SPOTIFY = new dev.uwuclient.e.a();
   public static final dev.uwuclient.el.c CHRISTMAS_RADIO = new dev.uwuclient.el.c();
   public static final dev.uwuclient.o0.o SNOWY_MENUS = new dev.uwuclient.o0.o();
   public static final dev.uwuclient.o0.h WINTER_MENU = new dev.uwuclient.o0.h();
   public static final dev.uwuclient.o0.m CHRISTMAS_HAT = new dev.uwuclient.o0.m();
   private static boolean initialised;

   private y() {
   }

   public static void init() {
      if (!initialised) {
         initialised = true;

         for (b var3 : (b[])((b[])EnumValues.values(b.class))) {
            BY_CATEGORY.put(var3, new ArrayList<>());
         }

         register(SKY);
         register(AMBIENCE);
         register(MIST);
         register(HAZE);
         register(AFTERGLOW);
         register(RADIANCE);
         register(TARGET_ESP);
         register(PLAYER_ESP);
         register(STORAGE_ESP);
         register(BLOCK_ESP);
         register(BLOCK_ENTITY_DEBUG);
         register(SHOCKWAVE);
         register(GLASS);
         register(XRAY);
         register(BOKEH);
         register(CUSTOM_CROSSHAIR);
         register(CUTE_WORLD);
         register(CYBERSPACE);
         register(CHROMA);
         register(MOUNTS);
         register(KNIVES);
         f.register(y::register);
         register(SNOWY_MENUS);
         register(WINTER_MENU);
         register(CHRISTMAS_RADIO);
         register(CHRISTMAS_HAT);
         register(HUD_HIDER);
         register(INVENTORY);
         dev.uwuclient.o.q.registerElements(y::register);
         register(INTERFACE);
         register(KEYBINDS);
         register(HOME);
         register(HUD);
         register(MOTION);
         register(SOUND);
         register(CREAMY_KEYS);
         register(SELF_DESTRUCT);
         register(PROFILE);
      }
   }

   private static void register(v var0) {
      if (qf.allows(var0.id())) {
         if (BY_ID.putIfAbsent(var0.id(), var0) != null) {
            throw new IllegalStateException("Duplicate module id " + var0.id());
         } else {
            BY_CATEGORY.get(var0.category()).add(var0);
            ALL = List.copyOf(BY_ID.values());
         }
      }
   }

   public static List<v> all() {
      return ALL;
   }

   public static List<b> shownCategories() {
      ArrayList var0 = new ArrayList();

      for (b var4 : (b[])((b[])EnumValues.values(b.class))) {
         if (shown(var4)) {
            var0.add(var4);
         }
      }

      return var0;
   }

   public static boolean shown(b var0) {
      return switch (var0) {
         case PROFILE, HUD, CLIENT, CONFIGS -> true;
         case CHRISTMAS -> B1.m2() && !BY_CATEGORY.getOrDefault(var0, List.of()).isEmpty();
         default -> {
            List var1 = BY_CATEGORY.get(var0);
            yield var1 == null || !var1.isEmpty();
         }
      };
   }

   public static List<v> of(b var0) {
      return Collections.unmodifiableList(BY_CATEGORY.get(var0));
   }

   public static v byId(String var0) {
      return BY_ID.get(var0);
   }

   public static int enabledCount(b var0) {
      int var1 = 0;

      for (v var3 : BY_CATEGORY.get(var0)) {
         if (var3.switchedOn()) {
            var1++;
         }
      }

      return var1;
   }

   public static void onKey(int var0) {
      if (var0 != -1) {
         if (!dev.uwuclient.ov.x.allows()) {
            for (v var4 : BY_ID.values()) {
               if (var4.toggleable() && var4.keybindToggles() && var4.key() == var0) {
                  B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
                  dev.uwuclient.o.d.push("uwu client", "Link your account to use " + var4.name(), "lock", false);
                  return;
               }
            }
         } else {
            for (v var2 : BY_ID.values()) {
               if (var2.toggleable() && var2.keybindToggles() && var2.key() == var0 && shown(var2.category())) {
                  var2.toggle();
                  B0.m37(var2.enabled() ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
                  dev.uwuclient.o.d.push(var2.name(), var2.enabled() ? "Enabled" : "Disabled", var2.icon(), var2.enabled());
               }
            }
         }
      }
   }
}
