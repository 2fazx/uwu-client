package dev.uwuclient.packages.client.qs;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_304;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_3675.class_307;

public final class d {
   private static class_304 action;
   private static class_304 up;
   private static class_304 down;
   private static class_304 horn;

   private d() {
   }

   public static void init(class_11900 var0) {
      action = KeyBindingHelper.registerKeyBinding(new class_304("key.uwuclient.mount_action", class_307.field_1668, 71, var0));
      up = KeyBindingHelper.registerKeyBinding(new class_304("key.uwuclient.mount_shift_up", class_307.field_1668, 61, var0));
      down = KeyBindingHelper.registerKeyBinding(new class_304("key.uwuclient.mount_shift_down", class_307.field_1668, 45, var0));
      horn = KeyBindingHelper.registerKeyBinding(new class_304("key.uwuclient.mount_horn", class_307.field_1668, 72, var0));
   }

   public static void tick() {
      if (action != null) {
         while (action.method_1436()) {
            xk.action();
         }

         while (up.method_1436()) {
            xk.shift(1);
         }

         while (down.method_1436()) {
            xk.shift(-1);
         }

         while (horn.method_1436()) {
            xk.horn();
         }
      }
   }

   public static String actionName() {
      return action == null ? "G" : action.method_16007().getString();
   }

   public static String upName() {
      return up == null ? "=" : up.method_16007().getString();
   }

   public static String downName() {
      return down == null ? "-" : down.method_16007().getString();
   }

}
