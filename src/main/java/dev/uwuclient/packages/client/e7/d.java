package dev.uwuclient.packages.client.e7;

import dev.uwuclient.qo;
import dev.uwuclient.packages.client.oj.e;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1011;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class d {
   private static final int[] SIZES = new int[]{16, 32, 48, 128, 256};
   private static long window;
   private static int[][] made;
   private static final int[] WIDTHS = new int[SIZES.length];
   private static final int[] HEIGHTS = new int[SIZES.length];
   private static int shownFor;
   private static boolean tinted;
   private static CompletableFuture<int[][]> recolouring;

   private d() {
   }

   public static boolean apply(long var0) {
      int var2 = GLFW.glfwGetPlatform();
      if (var2 != 393217 && var2 != 393220) {
         return false;
      } else {
         int[][] var3 = new int[SIZES.length][];

         try {
            for (int var4 = 0; var4 < SIZES.length; var4++) {
               try (InputStream var5 = e.open("assets/uwuclient/textures/brand/icon_" + SIZES[var4] + ".png")) {
                  class_1011 var6 = class_1011.method_4309(var5);

                  try {
                     var3[var4] = var6.method_48463();
                     WIDTHS[var4] = var6.method_4307();
                     HEIGHTS[var4] = var6.method_4323();
                  } catch (Throwable var11) {
                     if (var6 != null) {
                        try {
                           var6.close();
                        } catch (Throwable var10) {
                           var11.addSuppressed(var10);
                        }
                     }

                     throw var11;
                  }

                  if (var6 != null) {
                     var6.close();
                  }
               }
            }

            window = var0;
            made = var3;
            show(var3);
            tinted = false;
            shownFor = x.logoGeneration();
            return true;
         } catch (RuntimeException | IOException var13) {
            qo.LOGGER.warn("Could not set the uwu client window icon; Minecraft's stays", var13);
            return false;
         }
      }
   }

   static void frame() {
      int[][] var0 = made;
      if (var0 != null) {
         if (recolouring != null) {
            if (!recolouring.isDone()) {
               return;
            }

            int[][] var1 = recolouring.join();
            recolouring = null;
            if (shownFor == x.logoGeneration()) {
               show(var1);
               tinted = true;
               return;
            }
         }

         int var3 = x.logoGeneration();
         if (var3 != shownFor && !x.logoMoving()) {
            shownFor = var3;
            x.q var2 = x.logoTurn();
            if (var2.identity) {
               if (tinted) {
                  show(var0);
                  tinted = false;
               }
            } else {
               recolouring = CompletableFuture.supplyAsync(() -> recolour(var0, var2));
            }
         }
      }
   }

   private static int[][] recolour(int[][] var0, x.q var1) {
      HashMap<Integer, Integer> var2 = new HashMap<>();
      int[][] var3 = new int[var0.length][];

      for (int var4 = 0; var4 < var0.length; var4++) {
         int[] var5 = var0[var4];
         int[] var6 = new int[var5.length];

         for (int var7 = 0; var7 < var5.length; var7++) {
            int var8 = var5[var7];
            if (var8 >>> 24 == 0) {
               var6[var7] = var8;
            } else {
               int var9 = (var8 & 0xFF) << 16 | var8 & 0xFF00 | var8 >> 16 & 0xFF;
               int var10 = var2.computeIfAbsent(var9, var1::carry);
               var6[var7] = var8 & 0xFF000000 | (var10 & 0xFF) << 16 | var10 & 0xFF00 | var10 >> 16 & 0xFF;
            }
         }

         var3[var4] = var6;
      }

      return var3;
   }

   private static void show(int[][] var0) {
      ArrayList<ByteBuffer> var1 = new ArrayList<>();

      try {
         MemoryStack var2 = MemoryStack.stackPush();

         try {
            Buffer var3 = GLFWImage.malloc(SIZES.length, var2);

            for (int var4 = 0; var4 < SIZES.length; var4++) {
               ByteBuffer var5 = MemoryUtil.memAlloc(WIDTHS[var4] * HEIGHTS[var4] * 4);
               var1.add(var5);
               var5.asIntBuffer().put(var0[var4]);
               ((Buffer)var3.position(var4)).width(WIDTHS[var4]).height(HEIGHTS[var4]).pixels(var5);
            }

            GLFW.glfwSetWindowIcon(window, (Buffer)var3.position(0));
         } catch (Throwable var11) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var2 != null) {
            var2.close();
         }
      } finally {
         var1.forEach(MemoryUtil::memFree);
      }
   }

}
