package dev.uwuclient.ow;

import dev.uwuclient.eb.y;
import dev.uwuclient.i.v;
import dev.uwuclient.o.i.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1934;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;

public final class s {
   private final Map<UUID, s.a> entries = new HashMap<>();
   private dev.uwuclient.ow.a.q config;
   private List<String> names = List.of();
   private int media;
   private int staff;
   private int players;
   private int listed;

   public List<String> names() {
      return this.names;
   }

   public int media() {
      return this.media;
   }

   public int staff() {
      return this.staff;
   }

   public int entries() {
      return this.players;
   }

   public int listed() {
      return this.listed;
   }

   public void clear() {
      this.entries.clear();
      this.config = null;
      this.names = List.of();
      this.media = 0;
      this.staff = 0;
      this.players = 0;
      this.listed = 0;
   }

   public void read(class_310 var1, boolean var2, boolean var3) {
      class_634 var4 = var1.method_1562();
      dev.uwuclient.ow.a.q var5 = y.byId("staff_list") instanceof l var6 ? var6.config(var1) : null;
      if (var4 != null && var1.field_1724 != null && var5 != null) {
         if (var5 != this.config) {
            this.config = var5;
            this.entries.clear();
         }

         UUID var20 = var1.field_1724.method_5667();
         Collection var21 = var4.method_45732();
         ArrayList var8 = new ArrayList();
         ArrayList var9 = new ArrayList();
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;

         for (class_640 var14 : var4.method_2880()) {
            UUID var15 = var14.method_2966().id();
            if (var15 != null && !var15.equals(var20)) {
               var10++;
               var11 += var21.contains(var14) ? 1 : 0;
               s.a var16 = this.judged(var15, var14, var5);
               if ((var16.media() || var16.staff() != null) && var14.method_2958() != class_1934.field_9219) {
                  var8.add(var14);
                  var9.add(var16);
                  var12 += var16.staff() != null && var16.staff().iconOnly() ? 1 : 0;
               }
            }
         }

         if (this.entries.size() > var10) {
            HashSet var22 = new HashSet();

            for (class_640 var26 : var4.method_2880()) {
               var22.add(var26.method_2966().id());
            }

            this.entries.keySet().retainAll(var22);
         }

         boolean var23 = r.iconsCount(var12, var10);
         ArrayList var25 = new ArrayList();
         int var27 = 0;
         int var28 = 0;

         for (int var17 = 0; var17 < var8.size(); var17++) {
            s.a var18 = (s.a)var9.get(var17);
            boolean var19 = var18.staff() != null && (var23 || !var18.staff().iconOnly());
            var27 += var18.media() ? 1 : 0;
            var28 += var19 ? 1 : 0;
            if (var2 && var18.media() || var3 && var19) {
               var25.add(((class_640)var8.get(var17)).method_2966().name());
            }
         }

         this.names = var25;
         this.media = var27;
         this.staff = var28;
         this.players = var10;
         this.listed = var11;
      } else {
         this.clear();
      }
   }

   private s.a judged(UUID var1, class_640 var2, dev.uwuclient.ow.a.q var3) {
      class_2561 var4 = var2.method_2971();
      class_268 var5 = var2.method_2955();
      class_2561 var6 = var5 == null ? null : var5.method_1144();
      class_2561 var7 = var5 == null ? null : var5.method_1136();
      s.a var8 = this.entries.get(var1);
      if (var8 != null && var8.display() == var4 && var8.team() == var5 && var8.prefix() == var6 && var8.suffix() == var7) {
         return var8;
      } else {
         String var9 = var2.method_2966().name();
         String var10 = var5 == null ? null : var5.method_1197();
         boolean var11 = v.isRealPlayer(var2.method_2966());
         var8 = new s.a(
            var4,
            var5,
            var6,
            var7,
            var11 && dev.uwuclient.ow.a.media(var9, var4, var6, var10),
            var11 ? dev.uwuclient.ow.a.classify(var9, var4, var6, var7, var10, var3) : null
         );
         this.entries.put(var1, var8);
         return var8;
      }
   }

   private record a(
      class_2561 display,
      class_268 team,
      class_2561 prefix,
      class_2561 suffix,
      boolean media,
      dev.uwuclient.ow.a.l staff
   ) {
   }
}
