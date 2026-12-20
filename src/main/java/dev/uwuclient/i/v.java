package dev.uwuclient.i;

import com.mojang.authlib.GameProfile;
import dev.uwuclient.eb.y;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_9296;

public final class v {
   static final String DEFAULT_NICKNAME = "uwu client";
   static final String DEFAULT_OTHERS = "Player";
   private static final String FAKE_UUID = "00000000-0000-0000-0000-000000000000";
   private static final Pattern PLAYER_NAME = Pattern.compile("[.*!~+\\-]?[A-Za-z0-9_]{2,16}|[.*!~+\\-][A-Za-z0-9_][A-Za-z0-9_ ]{0,14}[A-Za-z0-9_]");
   private static final int MAX_SEEN = 4096;
   private static volatile boolean enabled;
   private static volatile v.e state = v.e.OFF;
   private static volatile boolean dirty = true;
   private static volatile int generation;
   private static final Map<UUID, v.m> SEEN = new LinkedHashMap<>();
   private static final Set<UUID> OTHER_IDS = ConcurrentHashMap.newKeySet();
   private static final Map<String, Integer> OTHER_NAMES = new ConcurrentHashMap<>();
   private static int nextNumber = 1;
   private static int chatKey;

   private v() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(v::tick);
   }

   static void setEnabled(boolean var0) {
      enabled = var0;
      dirty = true;
      generation++;
   }

   public static boolean active() {
      return enabled && current().table != null;
   }

   static w table() {
      return enabled ? current().table : null;
   }

   public static int generation() {
      if (enabled) {
         current();
      }

      return generation;
   }

   public static void meet(GameProfile var0) {
      class_310 var1 = class_310.method_1551();
      if (var0 != null && var1 != null && isRealPlayer(var0) && !isSelf(var1, var0)) {
         remember(var0);
         if (hidesOthers()) {
            dirty = true;
         }
      }
   }

   public static void playersChanged() {
      if (hidesOthers()) {
         dirty = true;
      }
   }

   private static boolean hidesOthers() {
      return enabled && y.NICK_HIDER.hideOthers.enabled();
   }

   public static List<String> knownNames() {
      TreeSet var0 = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
      class_310 var1 = class_310.method_1551();
      class_634 var2 = var1.method_1562();
      if (var2 != null) {
         for (class_640 var4 : var2.method_2880()) {
            if (isRealPlayer(var4.method_2966())) {
               var0.add(var4.method_2966().name());
            }
         }
      }

      for (v.m var6 : SEEN.values()) {
         var0.add(var6.name());
      }

      return new ArrayList<>(var0);
   }

   public static boolean hideSkin(GameProfile var0) {
      return var0 != null && hideSkin(var0.id(), var0.name());
   }

   public static boolean hideSkin(class_9296 var0) {
      GameProfile var1 = var0.method_73313();
      return hideSkin(var1.id(), var0.method_73317().orElse(var1.name()));
   }

   private static boolean hideSkin(UUID var0, String var1) {
      if (!enabled) {
         return false;
      } else {
         v.e var2 = current();
         return var2.isSelf(var0, var1) ? var2.hideOwnSkin : var2.hideOthersSkins && var2.isOther(var0, var1);
      }
   }

   private static v.e current() {
      v.e var0 = state;
      if (dirty || var0.stale()) {
         class_310 var1 = class_310.method_1551();
         if (var1 != null && var1.method_18854()) {
            var0 = rebuild(var1);
         }
      }

      return var0;
   }

   private static void tick(class_310 var0) {
      int var1 = enabled ? current().chatKey : 0;
      if (var1 != chatKey) {
         chatKey = var1;
         var0.field_1705.method_1743().method_1817();
      }
   }

   private static v.e rebuild(class_310 var0) {
      dirty = false;
      if (!enabled) {
         state = v.e.OFF;
         return state;
      } else {
         h var1 = y.NICK_HIDER;
         class_746 var2 = var0.field_1724;
         class_634 var3 = var0.method_1562();
         HashSet<UUID> var4 = new HashSet();
         HashSet<String> var5 = new HashSet();
         var4.add(var0.method_1548().method_44717());
         var5.add(var0.method_1548().method_1676());
         if (var3 != null) {
            GameProfile var6 = var3.method_2879();
            var4.add(var6.id());
            var5.add(var6.name());
         }

         if (var2 != null) {
            var4.add(var2.method_7334().id());
            var5.add(var2.method_7334().name());
         }

         if (var3 != null) {
            for (class_640 var7 : var3.method_2880()) {
               if (!var4.contains(var7.method_2966().id()) && isRealPlayer(var7.method_2966())) {
                  remember(var7.method_2966());
               }
            }
         }

         if (var0.field_1687 != null) {
            for (class_742 var17 : var0.field_1687.method_18456()) {
               if (!var4.contains(var17.method_5667()) && isRealPlayer(var17.method_7334())) {
                  remember(var17.method_7334());
               }
            }
         }

         w.p var16 = new w.p();
         int var18 = 0;

         for (dev.uwuclient.eb.k.h.q var9 : var1.customNames.get()) {
            String var10 = var9.from().strip();
            d var11 = d.parse(var9.to());
            if (var10.length() >= 2 && !var11.isEmpty() && !var11.visible.isBlank()) {
               var16.add(var10, w.r.of(var10, var11, 3));
               var16.add(var11.visible, w.r.of(var11.visible, null, 4));
               var18++;
            }
         }

         if (var1.hideOwn.enabled()) {
            d var19 = nickname(var1.nickname.get(), "uwu client");

            for (String var27 : var5) {
               if (var27 != null && var27.length() >= 2) {
                  var16.add(var27, w.r.of(var27, var19, 2));
                  var18++;
               }
            }

            for (String var12 : var1.alsoHide.get().split("[,;\\n]")) {
               String var13 = var12.strip();
               if (var13.length() >= 2) {
                  var16.add(var13, w.r.of(var13, var19, 2));
                  var18++;
               }
            }

            for (UUID var29 : var4) {
               var18 += uuid(var16, var29);
            }

            var16.add(var19.visible, w.r.of(var19.visible, null, 4));
         }

         if (var1.hideOthers.enabled()) {
            String var20 = nickname(var1.othersName.get(), "Player").raw.strip();

            for (Entry var30 : SEEN.entrySet()) {
               v.m var33 = (v.m)var30.getValue();
               String var34 = var33.name();
               if (!var4.contains(var30.getKey()) && !var5.contains(var34)) {
                  d var35 = var33.standIn(var20);
                  var16.add(var34, w.r.of(var34, var35, 0));
                  var16.add(var35.visible, w.r.of(var35.visible, null, 4));
                  var18 += 1 + uuid(var16, (UUID)var30.getKey(), var33);
               }
            }
         }

         HashSet var21 = new HashSet();

         for (String var31 : var5) {
            if (var31 != null) {
               var21.add(var31.toLowerCase(Locale.ROOT));
            }
         }

         generation++;
         state = new v.e(var18 > 0 ? var16.build() : null, var1, var2, var3, var4, var21);
         return state;
      }
   }

   private static void remember(GameProfile var0) {
      v.m var1 = SEEN.get(var0.id());
      if (var1 == null) {
         if (SEEN.size() >= 4096) {
            Iterator var2 = SEEN.entrySet().iterator();
            Entry var3 = (Entry)var2.next();
            var2.remove();
            OTHER_IDS.remove(var3.getKey());
            forgetName(((v.m)var3.getValue()).name());
         }

         SEEN.put(var0.id(), new v.m(var0.name(), nextNumber++));
         OTHER_IDS.add(var0.id());
         OTHER_NAMES.merge(var0.name().toLowerCase(Locale.ROOT), 1, Integer::sum);
      } else if (!var1.name().equals(var0.name())) {
         SEEN.put(var0.id(), new v.m(var0.name(), var1.number()));
         forgetName(var1.name());
         OTHER_NAMES.merge(var0.name().toLowerCase(Locale.ROOT), 1, Integer::sum);
      }
   }

   private static void forgetName(String var0) {
      OTHER_NAMES.computeIfPresent(var0.toLowerCase(Locale.ROOT), (var0x, var1) -> var1 > 1 ? var1 - 1 : null);
   }

   private static boolean isSelf(class_310 var0, GameProfile var1) {
      UUID var2 = var1.id();
      class_634 var3 = var0.method_1562();
      return var2.equals(var0.method_1548().method_44717())
         || var3 != null && var2.equals(var3.method_2879().id())
         || var0.field_1724 != null && var2.equals(var0.field_1724.method_5667());
   }

   private static d nickname(String var0, String var1) {
      d var2 = d.parse(var0);
      return !var2.isEmpty() && !var2.visible.isBlank() ? var2 : d.parse(var1);
   }

   private static int uuid(w.p var0, UUID var1) {
      return uuid(var0, var1, null);
   }

   private static int uuid(w.p var0, UUID var1, v.m var2) {
      if (var1 != null && (var1.getMostSignificantBits() != 0L || var1.getLeastSignificantBits() != 0L)) {
         String var3 = var2 != null && var2.dashed != null ? var2.dashed : var1.toString();
         String var4 = var2 != null && var2.compact != null ? var2.compact : var3.replace("-", "");
         if (var2 != null) {
            var2.dashed = var3;
            var2.compact = var4;
         }

         var0.add(var3, w.r.of(var3, d.plain("00000000-0000-0000-0000-000000000000"), 1));
         var0.add(var4, w.r.of(var4, d.plain("00000000-0000-0000-0000-000000000000".replace("-", "")), 1));
         return 2;
      } else {
         return 0;
      }
   }

   public static boolean isRealPlayer(GameProfile var0) {
      return var0 != null && var0.id() != null && var0.id().version() != 2 && var0.name() != null && PLAYER_NAME.matcher(var0.name()).matches();
   }

   public static void devMeet(UUID var0, String var1) {
      if (!SEEN.containsKey(var0)) {
         SEEN.put(var0, new v.m(var1, nextNumber++));
         OTHER_IDS.add(var0);
         OTHER_NAMES.merge(var1.toLowerCase(Locale.ROOT), 1, Integer::sum);
      }

      dirty = true;
   }

   private static final class e {
      static final v.e OFF = new v.e();
      final w table;
      final boolean hideOwnSkin;
      final boolean hideOthersSkins;
      final int chatKey;
      private final Object[] values;
      private final Object player;
      private final Object connection;
      private final Set<UUID> selfIds;
      private final Set<String> selfNames;

      private e() {
         this.table = null;
         this.hideOwnSkin = false;
         this.hideOthersSkins = false;
         this.chatKey = 0;
         this.values = null;
         this.player = null;
         this.connection = null;
         this.selfIds = Set.of();
         this.selfNames = Set.of();
      }

      e(w var1, h var2, Object var3, Object var4, Set<UUID> var5, Set<String> var6) {
         this.table = var1;
         this.values = values(var2);
         this.hideOwnSkin = var2.hideOwnSkin.enabled();
         this.hideOthersSkins = var2.hideOthersSkins.enabled();
         this.chatKey = Objects.hash(
            true, var2.hideOwn.get(), var2.nickname.get(), var2.alsoHide.get(), var2.hideOthers.get(), var2.othersName.get(), var2.customNames.get()
         );
         this.player = var3;
         this.connection = var4;
         this.selfIds = var5;
         this.selfNames = var6;
      }

      private static Object[] values(h var0) {
         return new Object[]{
            var0.hideOwn.get(),
            var0.nickname.get(),
            var0.alsoHide.get(),
            var0.hideOwnSkin.get(),
            var0.hideOthers.get(),
            var0.othersName.get(),
            var0.hideOthersSkins.get(),
            var0.customNames.get()
         };
      }

      boolean stale() {
         if (this.values == null) {
            return v.enabled;
         } else {
            class_310 var1 = class_310.method_1551();
            if (var1 != null && var1.field_1724 == this.player && var1.method_1562() == this.connection) {
               h var2 = y.NICK_HIDER;
               Object[] var3 = this.values;
               return var2.hideOwn.get() != var3[0]
                  || var2.nickname.get() != var3[1]
                  || var2.alsoHide.get() != var3[2]
                  || var2.hideOwnSkin.get() != var3[3]
                  || var2.hideOthers.get() != var3[4]
                  || var2.othersName.get() != var3[5]
                  || var2.hideOthersSkins.get() != var3[6]
                  || var2.customNames.get() != var3[7];
            } else {
               return true;
            }
         }
      }

      boolean isSelf(UUID var1, String var2) {
         return var1 != null && this.selfIds.contains(var1) || var2 != null && this.selfNames.contains(var2.toLowerCase(Locale.ROOT));
      }

      boolean isOther(UUID var1, String var2) {
         return var1 != null && v.OTHER_IDS.contains(var1) || var2 != null && v.OTHER_NAMES.containsKey(var2.toLowerCase(Locale.ROOT));
      }
   }

   private static final class m {
      final String name;
      final int number;
      private String standInFor;
      private d standIn;
      private String dashed;
      private String compact;

      m(String var1, int var2) {
         this.name = var1;
         this.number = var2;
      }

      String name() {
         return this.name;
      }

      int number() {
         return this.number;
      }

      d standIn(String var1) {
         if (this.standIn == null || !var1.equals(this.standInFor)) {
            this.standIn = d.parse(var1 + " " + this.number);
            this.standInFor = var1;
         }

         return this.standIn;
      }
   }
}