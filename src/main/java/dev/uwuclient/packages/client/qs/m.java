package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.uwuclient.qo;
import dev.uwuclient.qs.t;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.class_1011;
import net.minecraft.class_6367;

public final class m {
   private static final int W = 640;
   private static final int H = 340;
   private static final Deque<String> queue = new ArrayDeque<>();
   private static boolean busy;

   private m() {
   }

   public static void start() {
      queue.clear();
      queue.addAll(t.names());
      qo.LOGGER.info("Garage portraits: {}", queue.size());
   }

   public static void frame() {
      if (!busy && !queue.isEmpty()) {
         t.r var0 = t.get(queue.peekFirst());
         class_6367 var1 = j.portrait(var0, 640, 340);
         if (var1 != null) {
            queue.removeFirst();
            GpuDevice var2 = RenderSystem.getDevice();
            CommandEncoder var3 = var2.createCommandEncoder();
            GpuBuffer var4 = var2.createBuffer(() -> "uwu client portrait", 9, 870400L);
            busy = true;
            var3.copyTextureToBuffer(var1.method_30277(), var4, 0L, () -> {
               try {
                  MappedView var3x = var3.mapBuffer(var4, true, false);

                  try {
                     save(var0.id(), var3x.data());
                  } catch (Throwable var12) {
                     if (var3x != null) {
                        try {
                           var3x.close();
                        } catch (Throwable var11) {
                           var12.addSuppressed(var11);
                        }
                     }

                     throw var12;
                  }

                  if (var3x != null) {
                     var3x.close();
                  }
               } catch (Exception var13) {
                  qo.LOGGER.error("Portrait failed", var13);
               } finally {
                  var4.close();
                  busy = false;
               }
            }, 0);
         }
      }
   }

   private static void save(String var0, ByteBuffer var1) throws IOException {
      class_1011 var2 = new class_1011(640, 340, false);

      try {
         for (int var3 = 0; var3 < 340; var3++) {
            for (int var4 = 0; var4 < 640; var4++) {
               int var5 = (var4 + (339 - var3) * 640) * 4;
               int var6 = var1.get(var5) & 255;
               int var7 = var1.get(var5 + 1) & 255;
               int var8 = var1.get(var5 + 2) & 255;
               int var9 = var1.get(var5 + 3) & 255;
               var2.method_4305(var4, var3, var9 << 24 | var8 << 16 | var7 << 8 | var6);
            }
         }

         Path var12 = Path.of("portraits");
         Files.createDirectories(var12);
         var2.method_4314(var12.resolve(var0 + ".png"));
         qo.LOGGER.info("Saved garage portrait {}", var0);
      } catch (Throwable var11) {
         try {
            var2.close();
         } catch (Throwable var10) {
            var11.addSuppressed(var10);
         }

         throw var11;
      }

      var2.close();
   }

}
