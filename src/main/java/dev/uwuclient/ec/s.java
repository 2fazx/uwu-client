package dev.uwuclient.ec;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public final class s {
   public final String id;
   public final s.b kind;
   public final long added;
   String name;
   UUID uuid;
   final List<s.p> accounts = new ArrayList<>();
   s.x lookup = s.x.PENDING;
   boolean gone;
   long seen;
   String place;

   s(String var1, s.b var2, String var3, long var4) {
      this.id = var1;
      this.kind = var2;
      this.name = var3;
      this.added = var4;
   }

   public String name() {
      return this.name;
   }

   public String label() {
      return this.kind == s.b.UWUCLIENT ? "@" + this.name : this.name;
   }

   public UUID uuid() {
      return this.uuid;
   }

   public List<s.p> accounts() {
      return List.copyOf(this.accounts);
   }

   public s.x lookup() {
      return this.lookup;
   }

   public boolean gone() {
      return this.gone;
   }

   public long seen() {
      return this.seen;
   }

   public String place() {
      return this.place;
   }

   UUID accountOf(String var1) {
      if (this.kind == s.b.PLAYER) {
         return this.name.equalsIgnoreCase(var1) ? this.uuid : null;
      } else {
         for (s.p var3 : this.accounts) {
            if (var3.name().equalsIgnoreCase(var1)) {
               return var3.uuid();
            }
         }

         return null;
      }
   }

   public String minecraftName() {
      if (this.kind == s.b.PLAYER) {
         return this.name;
      } else {
         return this.accounts.isEmpty() ? null : this.accounts.getFirst().name();
      }
   }

   public UUID minecraftId() {
      if (this.kind == s.b.PLAYER) {
         return this.uuid;
      } else {
         return this.accounts.isEmpty() ? null : this.accounts.getFirst().uuid();
      }
   }

   static String key(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   @Override
   public String toString() {
      return this.label() + (this.uuid != null ? " (" + this.uuid + ")" : "");
   }

   public static enum b {
      PLAYER,
      UWUCLIENT;
   }

   public record p(UUID uuid, String name) {
   }

   public static enum x {
      PENDING,
      FOUND,
      UNKNOWN,
      FAILED;
   }
}
