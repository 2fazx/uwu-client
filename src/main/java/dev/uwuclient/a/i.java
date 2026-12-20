package dev.uwuclient.a;

import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Locale;
import org.lwjgl.glfw.GLFW;

public final class i {
   private static final Int2ObjectOpenHashMap<i.c> CACHE = new Int2ObjectOpenHashMap();
   private static final i.c NONE = new i.c("", "None", null);

   private i() {
   }

   public static i.c of(int var0) {
      if (var0 == -1) {
         return NONE;
      } else {
         i.c var1 = (i.c)CACHE.get(var0);
         if (var1 == null) {
            var1 = make(var0);
            CACHE.put(var0, var1);
         }

         return var1;
      }
   }

   private static i.c make(int var0) {
      String var1 = switch (var0) {
         case 32 -> "Space";
         case 256 -> "Esc";
         case 257 -> "Enter";
         case 258 -> "Tab";
         case 260 -> "Ins";
         case 261 -> "Del";
         case 266 -> "PgUp";
         case 267 -> "PgDn";
         case 268 -> "Home";
         case 269 -> "End";
         case 280 -> "Caps";
         case 281 -> "ScrLk";
         case 282 -> "NumLk";
         case 283 -> "PrtSc";
         case 284 -> "Pause";
         case 348 -> "Menu";
         default -> null;
      };
      if (var1 != null) {
         return new i.c("", var1, null);
      } else {
         String var2 = switch (var0) {
            case 259 -> "delete";
            default -> null;
            case 262 -> "arrow-right";
            case 263 -> "arrow-left";
            case 264 -> "arrow-down";
            case 265 -> "arrow-up";
         };
         if (var2 != null) {
            String var7 = switch (var0) {
               case 262 -> "Right";
               case 263 -> "Left";
               case 264 -> "Down";
               case 265 -> "Up";
               default -> "Backspace";
            };
            return new i.c("", var7, var2);
         } else {
            switch (var0) {
               case 340:
                  return new i.c("L", "Shift", null);
               case 341:
                  return new i.c("L", "Ctrl", null);
               case 342:
                  return new i.c("L", "Alt", null);
               case 343:
                  return new i.c("L", "Win", null);
               case 344:
                  return new i.c("R", "Shift", null);
               case 345:
                  return new i.c("R", "Ctrl", null);
               case 346:
                  return new i.c("R", "Alt", null);
               case 347:
                  return new i.c("R", "Win", null);
               default:
                  if (var0 >= 290 && var0 <= 314) {
                     return new i.c("", "F" + (var0 - 290 + 1), null);
                  } else if (var0 >= 320 && var0 <= 336) {
                     String var6 = switch (var0) {
                        case 330 -> ".";
                        case 331 -> "/";
                        case 332 -> "*";
                        case 333 -> "-";
                        case 334 -> "+";
                        case 335 -> "Enter";
                        case 336 -> "=";
                        default -> Integer.toString(var0 - 320);
                     };
                     return new i.c("Num", var6, null);
                  } else {
                     String var3 = null;

                     try {
                        var3 = GLFW.glfwGetKeyName(var0, 0);
                     } catch (LinkageError | RuntimeException var5) {
                     }

                     if (var3 != null && !var3.isBlank()) {
                        return new i.c("", var3.toUpperCase(Locale.ROOT), null);
                     } else {
                        return var0 >= 32 && var0 <= 96 ? new i.c("", String.valueOf((char)var0), null) : new i.c("", B0.m113(var0), null);
                     }
                  }
            }
         }
      }
   }

   public record c(String mark, String text, String icon) {
      public String plain() {
         return this.icon != null ? this.text : (this.mark.isEmpty() ? this.text : this.mark + " " + this.text);
      }
   }
}
