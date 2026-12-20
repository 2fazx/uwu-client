package dev.uwuclient.eb;

import dev.uwuclient.qf;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.ov.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public class v {
   public static final int NO_KEY = -1;
   private final String id;
   private final String name;
   private final String description;
   private final String icon;
   private final b category;
   private final List<d<?>> settings = new ArrayList<>();
   private final Map<d<?>, String> sections = new IdentityHashMap<>();
   private String pendingSection;
   private final boolean toggleable;
   private final boolean inEdition;
   private boolean enabled;
   private boolean onByDefault;
   private boolean previewing;
   private int key = -1;

   public v(String var1, String var2, String var3, String var4, b var5) {
      this(var1, var2, var3, var4, var5, true);
   }

   protected v(String var1, String var2, String var3, String var4, b var5, boolean var6) {
      this.id = var1;
      this.name = var2;
      this.description = var3;
      this.icon = var4;
      this.category = qf.placed(var5);
      this.toggleable = var6;
      this.inEdition = qf.allows(var1);
   }

   public final String id() {
      return this.id;
   }

   public final String name() {
      return this.name;
   }

   public final String description() {
      return this.description;
   }

   public final String icon() {
      return this.icon;
   }

   public final b category() {
      return this.category;
   }

   public final boolean toggleable() {
      return this.toggleable;
   }

   public final boolean enabled() {
      return this.toggleable && this.inEdition && (this.enabled || this.previewing) && x.allows();
   }

   public final boolean switchedOn() {
      return this.toggleable && this.enabled;
   }

   public final void setEnabled(boolean var1) {
      if (this.toggleable && this.enabled != var1) {
         boolean var2 = this.enabled();
         this.enabled = var1;
         this.changed(var2);
      }
   }

   public final void setPreviewing(boolean var1) {
      if (this.toggleable && this.previewing != var1) {
         boolean var2 = this.enabled();
         this.previewing = var1;
         this.changed(var2);
      }
   }

   public final void licenceChanged(boolean var1) {
      this.changed(var1);
   }

   private void changed(boolean var1) {
      if (this.enabled() != var1) {
         if (this.enabled()) {
            this.onEnable();
         } else {
            this.onDisable();
         }
      }
   }

   public final void toggle() {
      this.setEnabled(!this.enabled);
   }

   public final int key() {
      return this.key;
   }

   public boolean keybindToggles() {
      return true;
   }

   public dev.uwuclient.e7.i.y studio() {
      return null;
   }

   public final void setKey(int var1) {
      this.key = var1;
   }

   public final List<d<?>> settings() {
      return Collections.unmodifiableList(this.settings);
   }

   public final d<?> setting(String var1) {
      for (d var3 : this.settings) {
         if (var3.id().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public final String sectionBefore(d<?> var1) {
      return this.sections.get(var1);
   }

   protected final void enabledByDefault() {
      this.enabled = true;
      this.onByDefault = true;
   }

   public final boolean onByDefault() {
      return this.onByDefault;
   }

   protected void onEnable() {
   }

   protected void onDisable() {
   }

   protected <S extends d<?>> S add(S var1) {
      this.settings.add(var1);
      if (this.pendingSection != null) {
         this.sections.put(var1, this.pendingSection);
         this.pendingSection = null;
      }

      return (S)var1;
   }

   protected final v section(String var1) {
      this.pendingSection = var1;
      return this;
   }

   public dev.uwuclient.eb.k.v bool(String var1, String var2, String var3, boolean var4) {
      return this.add(new dev.uwuclient.eb.k.v(var1, var2, var3, var4));
   }

   public t number(String var1, String var2, String var3, double var4, double var6, double var8, double var10, t.j var12) {
      return this.add(new t(var1, var2, var3, var4, var6, var8, var10, var12));
   }

   public dev.uwuclient.eb.k.y mode(String var1, String var2, String var3, String var4, String... var5) {
      return this.add(new dev.uwuclient.eb.k.y(var1, var2, var3, var4, List.of(var5)));
   }

   public w color(String var1, String var2, String var3, int var4, boolean var5) {
      return this.add(new w(var1, var2, var3, var4, var5));
   }

   public k keybind(String var1, String var2, String var3) {
      return this.add(new k(var1, var2, var3));
   }
}
