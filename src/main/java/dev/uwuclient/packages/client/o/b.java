package dev.uwuclient.packages.client.o;

import dev.uwuclient.er.t;
import dev.uwuclient.o.a;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterRender;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.Remove;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AllowKeyPress;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseClick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseDrag;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseRelease;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseScroll;
import net.minecraft.class_408;

public final class b {
   private b() {
   }

   public static void register() {
      ScreenEvents.AFTER_INIT
         .register(
            (AfterInit)(var0, var1, var2, var3) -> {
               if (var1 instanceof class_408 && var0.field_1687 != null && dev.uwuclient.eb.y.HUD.chatEditor.enabled()) {
                  a.beginChat(var1);
                  ScreenMouseEvents.allowMouseClick(var1)
                     .register((AllowMouseClick)(var0x, var1x) -> !a.mouseClicked(hud(var1x.comp_4798()), hud(var1x.comp_4799()), var1x.method_74245()));
                  ScreenMouseEvents.allowMouseDrag(var1)
                     .register((AllowMouseDrag)(var0x, var1x, var2x, var4) -> !a.mouseDragged(hud(var1x.comp_4798()), hud(var1x.comp_4799())));
                  ScreenMouseEvents.allowMouseRelease(var1)
                     .register((AllowMouseRelease)(var0x, var1x) -> !a.mouseReleased(hud(var1x.comp_4798()), hud(var1x.comp_4799())));
                  ScreenMouseEvents.allowMouseScroll(var1)
                     .register((AllowMouseScroll)(var0x, var1x, var3x, var5, var7) -> !a.mouseScrolled(hud(var1x), hud(var3x), var7));
                  ScreenKeyboardEvents.allowKeyPress(var1).register((AllowKeyPress)(var0x, var1x) -> !a.keyPressed(var1x.comp_4795()));
                  ScreenEvents.afterRender(var1).register((AfterRender)(var0x, var1x, var2x, var3x, var4) -> a.renderOverlay(var1x, var0x));
                  ScreenEvents.remove(var1).register((Remove)var0x -> a.endChat());
               }
            }
         );
   }

   private static float hud(double var0) {
      return t.get().hudFromGui(var0);
   }

}
