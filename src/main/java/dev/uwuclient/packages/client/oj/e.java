package dev.uwuclient.packages.client.oj;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.lwjgl.system.MemoryUtil;

public final class e {
   private e() {
   }

   public static Path path(String var0) throws IOException {
      ModContainer var1 = (ModContainer)FabricLoader.getInstance()
         .getModContainer("uwuclient_loader")
         .orElseThrow(() -> new IOException("uwu client mod container not found"));
      return (Path)var1.findPath(var0).orElseThrow(() -> new IOException("Missing bundled resource: " + var0));
   }

   public static InputStream open(String var0) throws IOException {
      return Files.newInputStream(path(var0));
   }

   public static byte[] bytes(String var0) throws IOException {
      return Files.readAllBytes(path(var0));
   }

   public static ByteBuffer direct(String var0) throws IOException {
      byte[] var1 = bytes(var0);
      ByteBuffer var2 = MemoryUtil.memAlloc(var1.length);
      var2.put(var1).flip();
      return var2;
   }

}
