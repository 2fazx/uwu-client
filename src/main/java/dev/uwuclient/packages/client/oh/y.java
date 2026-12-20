package dev.uwuclient.packages.client.oh;

import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.uwuclient.qo;
import dev.uwuclient.er.p.x;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.packages.client.oj.e;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_12289;
import net.minecraft.class_2960;
import net.minecraft.class_5912;
import org.apache.commons.io.IOUtils;

public final class y {
   private static final Pattern IMPORT = Pattern.compile(
      NativeModuleVault.literal(y.class, "XycRElItCJjsyAUpquLr3j4+urYI4rbYS74c/UTZUZghdTEEZmb04VXUZmPVz7uUqrd50vpsHbRZTJ6Y8bDnKzIrVFoBihSw/E9+VQpRJQ=="), 8
   );

   private y() {
   }

   public static void preload(class_5912 var0) {
      class_12289 var1 = (var1x, var2x) -> read(var0, var1x, var2x);
      GpuDevice var2 = RenderSystem.getDevice();

      try {
         var2.precompilePipeline(x.UI, var1);
         var2.precompilePipeline(x.BLUR_DOWN, var1);
         var2.precompilePipeline(x.BLUR_UP, var1);
      } catch (RuntimeException var4) {
         qo.LOGGER.warn("uwu client could not prepare its shaders for the loading screen", var4);
      }
   }

   private static String read(class_5912 var0, class_2960 var1, ShaderType var2) {
      class_2960 var3 = var2.idConverter().method_45112(var1);

      try {
         if ("uwuclient".equals(var1.method_12836())) {
            return expand(text("assets/uwuclient/" + var3.method_12832()), 0);
         } else {
            String var5;
            try (BufferedReader var4 = var0.openAsReader(var3)) {
               var5 = IOUtils.toString(var4);
            }

            return var5;
         }
      } catch (IOException var9) {
         qo.LOGGER.warn("uwu client could not read shader {}", var3, var9);
         return null;
      }
   }

   private static String expand(String var0, int var1) throws IOException {
      if (var1 > 8) {
         return var0;
      } else {
         Matcher var2 = IMPORT.matcher(var0);
         StringBuilder var3 = new StringBuilder();

         while (var2.find()) {
            String var4 = text("assets/" + var2.group(1) + "/shaders/include/" + var2.group(2));
            var4 = var4.replaceFirst("(?m)^#version.*$", "");
            var2.appendReplacement(var3, Matcher.quoteReplacement(expand(var4, var1 + 1)));
         }

         var2.appendTail(var3);
         return var3.toString();
      }
   }

   private static String text(String var0) throws IOException {
      String var2;
      try (InputStream var1 = e.open(var0)) {
         var2 = new String(var1.readAllBytes(), StandardCharsets.UTF_8);
      }

      return var2;
   }

}
