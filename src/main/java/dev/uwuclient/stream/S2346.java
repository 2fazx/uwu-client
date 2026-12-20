package dev.uwuclient.stream;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.function.Function;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;

public final class S2346 {
   private static final String CLIENT = "dev.uwuclient.";

   private S2346() {
   }

   private static boolean client(Object var0) {
      return var0.getClass().getName().startsWith("dev.uwuclient.");
   }

   public static HudElement element(HudElement var0) {
      return var0 != null && client(var0) ? (var1, var2) -> {
         if (!S2349.clean()) {
            var0.render(var1, var2);
         }
      } : var0;
   }

   public static Function<HudElement, HudElement> replacement(Function<HudElement, HudElement> var0) {
      return var0 != null && client(var0) ? var1 -> {
         HudElement var2 = (HudElement)var0.apply(var1);
         return var2 != var1 && var2 != null && var1 != null ? (var2x, var3) -> (S2349.clean() ? var1 : var2).render(var2x, var3) : var2;
      } : var0;
   }

   public static Object listener(Object var0, Object[] var1) {
      if (var0 != null && var1 != null && client(var0)) {
         Class var2 = var1.getClass().getComponentType();
         return var2 != null && var2.isInterface() && drawn(var2) && var2.isInstance(var0)
            ? Proxy.newProxyInstance(var2.getClassLoader(), new Class[]{var2}, new S2346.S2347(var0))
            : var0;
      } else {
         return var0;
      }
   }

   private static boolean drawn(Class<?> var0) {
      String var1 = var0.getName();
      return var1.startsWith("net.fabricmc.fabric.api.client.rendering.")
         || var1.equals("net.fabricmc.fabric.api.client.screen.v1.ScreenEvents$AfterRender")
         || var1.equals("net.fabricmc.fabric.api.client.screen.v1.ScreenEvents$BeforeRender");
   }

   private record S2347(Object listener) implements InvocationHandler {
      @Override
      public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
         if (var2.getDeclaringClass() == Object.class) {
            String var4 = var2.getName();

            return switch (var4) {
               case "equals" -> var1 == var3[0];
               case "hashCode" -> System.identityHashCode(var1);
               case "toString" -> "Stream Pro guard of " + this.listener;
               default -> var2.invoke(this.listener, var3);
            };
         } else if (var2.getReturnType() == void.class && S2349.clean()) {
            return null;
         } else {
            try {
               return var2.invoke(this.listener, var3);
            } catch (InvocationTargetException var6) {
               throw var6.getCause();
            }
         }
      }
   }
}
