package dev.uwuclient.o9;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.l;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

public final class k extends v {
   public static final String ICON = "eye-dashed";
   private static final int STAFF_LENGTH = 400;
   public final y who;
   public final l staff;
   public final dev.uwuclient.eb.k.v sound;
   public final t volume;
   public final dev.uwuclient.eb.k.v reminder;
   public final dev.uwuclient.eb.k.v comeBack;
   private String staffParsedFrom = "";
   private Set<String> staffNames = Set.of();

   public k() {
      super("anti_vanish", "Anti Vanish", "Know when staff are watching from spectator", "eye-dashed", b.UTILITY);
      this.who = this.mode(
         "who",
         "Alert for",
         "Everyone: anyone who goes into spectator (on survival servers, only staff can). Staff list: only the names below",
         "Everyone",
         new String[]{"Everyone", "Staff list"}
      );
      this.staff = this.add(new l("staff", "Staff", "Names, separated by commas", "", 400)).placeholder("Name, Name");
      this.staff.visibleWhen(() -> this.who.is("Staff list"));
      this.section("Alert");
      this.sound = this.bool("sound", "Sound", "Plays with every alert: the staff member's own voice when uwu client has one", true);
      this.volume = this.number("volume", "Volume", null, 0.8, 0.1, 1.0, 0.05, t.j.PERCENT);
      this.volume.visibleWhen(this.sound::enabled);
      this.reminder = this.bool("reminder", "Keep showing", "A small pill at the top shows who is still in spectator", true);
      this.comeBack = this.bool("come_back", "When they leave", "A notification when someone leaves spectator", true);
   }

   @Override
   protected void onEnable() {
      u.restart();
   }

   @Override
   protected void onDisable() {
      u.restart();
   }

   boolean watches(String var1) {
      return this.who.is("Everyone") || this.staffNames().contains(var1.toLowerCase(Locale.ROOT));
   }

   private Set<String> staffNames() {
      String var1 = this.staff.get();
      if (!var1.equals(this.staffParsedFrom)) {
         TreeSet var2 = new TreeSet();

         for (String var6 : var1.split("[,;\\s]+")) {
            if (!var6.isBlank()) {
               var2.add(var6.strip().toLowerCase(Locale.ROOT));
            }
         }

         this.staffNames = Set.copyOf(var2);
         this.staffParsedFrom = var1;
      }

      return this.staffNames;
   }
}
