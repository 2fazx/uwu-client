package dev.uwuclient.qw;

import dev.uwuclient.qo;
import dev.uwuclient.opt.EnumValues;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_1087;
import net.minecraft.class_10889;
import net.minecraft.class_2246;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3749;
import net.minecraft.class_5611;
import net.minecraft.class_5819;
import net.minecraft.class_777;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryUtil;

public final class e {
   public static final int CLASSIC = 0;
   public static final int MODERN = 1;
   public static final int WALL = 2;
   public static final int LANTERN = 3;
   public static final int BODY = 0;
   public static final int GLASS = 255;
   public static final int LIT_TEXTURE = 64;
   public static final int GLOW_TEXTURE = 128;
   public static final int VERTEX_BYTES = 28;
   private static List<e.o> pack;
   private static ByteBuffer packVertices;
   private static ByteBuffer packIndices;
   private static int packVertexCount;
   private static boolean failed;
   private static Object lanternSource;
   private static e.o lantern;
   private static e.o chain;
   private static int meshVersion;
   private static e.z lanternMesh;
   private static e.z lanternBuffers;

   private e() {
   }

   public static List<e.o> pack() {
      if (pack == null && !failed) {
         try {
            load();
         } catch (RuntimeException | IOException var1) {
            failed = true;
            pack = List.of();
            qo.LOGGER.error("uwu client fullbright: the lamps could not be loaded", var1);
         }
      }

      return pack == null ? List.of() : pack;
   }

   public static List<e.o> family(int var0) {
      ArrayList var1 = new ArrayList();

      for (e.o var3 : pack()) {
         if (var3.family == var0) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public static e.o byName(String var0) {
      for (e.o var2 : pack()) {
         if (var2.name.equals(var0)) {
            return var2;
         }
      }

      return null;
   }

   private static void load() throws IOException {
      try (InputStream var0 = e.class.getResourceAsStream("/assets/uwuclient/fullbright/lamps.bin")) {
         if (var0 == null) {
            throw new IOException("fullbright/lamps.bin is missing");
         }

         byte[] var1 = var0.readAllBytes();
         ByteBuffer var2 = ByteBuffer.wrap(var1).order(ByteOrder.LITTLE_ENDIAN);
         if (var2.get() != 80 || var2.get() != 88 || var2.get() != 76 || var2.get() != 77) {
            throw new IOException("fullbright/lamps.bin is not a lamp file");
         }

         int var3 = var2.getShort() & '\uffff';
         int var4 = var2.getShort() & '\uffff';
         if (var3 != 1) {
            throw new IOException("fullbright/lamps.bin version " + var3);
         }

         ArrayList var5 = new ArrayList();
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList();
         int var8 = 0;
         int var9 = 0;

         for (int var10 = 0; var10 < var4; var10++) {
            byte[] var11 = new byte[var2.get() & 255];
            var2.get(var11);
            int var12 = var2.get() & 255;
            int var13 = var2.get() & 255;
            float[] var14 = new float[6];

            for (int var15 = 0; var15 < 6; var15++) {
               var14[var15] = var2.getFloat();
            }

            ArrayList var24 = new ArrayList();

            for (int var16 = 0; var16 < var13; var16++) {
               var24.add(new e.j(var2.getFloat(), var2.getFloat(), var2.getFloat(), var2.getFloat()));
            }

            int var25 = var2.getInt();
            int var17 = var2.getInt();
            e.o var18 = new e.o(var10, new String(var11, StandardCharsets.UTF_8), var12, var14, var24);
            var18.baseVertex = var8;
            var18.firstIndex = var9;
            var18.indexCount = var17;
            ByteBuffer var19 = var2.slice(var2.position(), var25 * 28);
            var2.position(var2.position() + var25 * 28);
            ByteBuffer var20 = var2.slice(var2.position(), var17 * 4);
            var2.position(var2.position() + var17 * 4);
            var6.add(var19);
            var7.add(var20);
            var8 += var25;
            var9 += var17;
            var5.add(var18);
         }

         packVertices = MemoryUtil.memAlloc(var8 * 28).order(ByteOrder.LITTLE_ENDIAN);
         packIndices = MemoryUtil.memAlloc(var9 * 4).order(ByteOrder.LITTLE_ENDIAN);

         for (int var23 = 0; var23 < var5.size(); var23++) {
            packVertices.put((ByteBuffer)var6.get(var23));
            packIndices.put((ByteBuffer)var7.get(var23));
         }

         packVertices.flip();
         packIndices.flip();
         packVertexCount = var8;
         pack = Collections.unmodifiableList(var5);
         qo.LOGGER.info("uwu client fullbright: {} lamps, {} vertices", var5.size(), var8);
      }
   }

   public static e.o lantern() {
      refreshLantern();
      return lantern;
   }

   public static e.o chain() {
      refreshLantern();
      return chain;
   }

   public static int meshVersion() {
      refreshLantern();
      return meshVersion;
   }

   private static class_2680 hangingLantern() {
      return (class_2680)class_2246.field_16541.method_9564().method_11657(class_3749.field_16545, true);
   }

   private static void refreshLantern() {
      class_310 var0 = class_310.method_1551();
      if (var0.method_1554() != null) {
         class_1087 var1;
         try {
            var1 = var0.method_1554().method_4743().method_3335(hangingLantern());
         } catch (RuntimeException var3) {
            return;
         }

         if (var1 != lanternSource) {
            lanternSource = var1;
            meshVersion++;
            lanternMesh = null;
         }
      }
   }

   public static e.z mesh() {
      List var0 = pack();
      if (var0.isEmpty()) {
         return null;
      } else {
         refreshLantern();
         if (lanternMesh != null) {
            return lanternMesh;
         } else {
            List var1 = quads(hangingLantern());
            List var2 = quads(class_2246.field_23985.method_9564());
            int var3 = (var1.size() + var2.size()) * 4;
            int var4 = (var1.size() + var2.size()) * 6;
            ByteBuffer var5 = MemoryUtil.memAlloc((packVertexCount + var3) * 28).order(ByteOrder.LITTLE_ENDIAN);
            ByteBuffer var6 = MemoryUtil.memAlloc(packIndices.remaining() + var4 * 4).order(ByteOrder.LITTLE_ENDIAN);
            var5.put(packVertices.duplicate());
            var6.put(packIndices.duplicate());
            int var7 = packVertexCount;
            int var8 = packIndices.remaining() / 4;
            e.o var9 = null;
            e.o var10 = null;
            if (!var1.isEmpty()) {
               float[] var11 = bounds(var1, 1.0F);
               var9 = new e.o(var0.size(), "lantern", 3, var11, List.of(new e.j(0.0F, var11[1] + 0.24F, 0.0F, 0.2F)));
               var9.baseVertex = var7;
               var9.firstIndex = var8;
               var9.indexCount = var1.size() * 6;
               putQuads(var5, var6, var1, 1.0F, true);
               var7 += var1.size() * 4;
               var8 += var1.size() * 6;
            }

            if (!var2.isEmpty()) {
               var10 = new e.o(var0.size() + 1, "chain", 3, bounds(var2, 1.0F), List.of());
               var10.baseVertex = var7;
               var10.firstIndex = var8;
               var10.indexCount = var2.size() * 6;
               putQuads(var5, var6, var2, 1.0F, false);
            }

            var5.flip();
            var6.flip();
            lantern = var9;
            chain = var10;
            if (lanternBuffers != null) {
               MemoryUtil.memFree(lanternBuffers.vertices());
               MemoryUtil.memFree(lanternBuffers.indices());
            }

            lanternMesh = new e.z(var5, var6, meshVersion);
            lanternBuffers = lanternMesh;
            return lanternMesh;
         }
      }
   }

   private static List<float[]> quads(class_2680 var0) {
      ArrayList var1 = new ArrayList();

      try {
         class_1087 var2 = class_310.method_1551().method_1554().method_4743().method_3335(var0);

         for (class_10889 var5 : var2.method_68512(class_5819.method_43049(42L))) {
            for (class_2350 var9 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
               for (class_777 var11 : var5.method_68509(var9)) {
                  var1.add(quad(var11));
               }
            }

            for (class_777 var14 : var5.method_68509(null)) {
               var1.add(quad(var14));
            }
         }
      } catch (RuntimeException var12) {
         qo.LOGGER.warn("uwu client fullbright: no model for {}", var0, var12);
      }

      return var1;
   }

   private static float[] quad(class_777 var0) {
      float[] var1 = new float[23];

      for (int var2 = 0; var2 < 4; var2++) {
         Vector3fc var3 = var0.method_76648(var2);
         long var4 = var0.method_76649(var2);
         var1[var2 * 5] = var3.x() - 0.5F;
         var1[var2 * 5 + 1] = var3.y() - 1.0F;
         var1[var2 * 5 + 2] = var3.z() - 0.5F;
         var1[var2 * 5 + 3] = class_5611.method_76641(var4);
         var1[var2 * 5 + 4] = class_5611.method_76642(var4);
      }

      float var13 = var1[5] - var1[0];
      float var14 = var1[6] - var1[1];
      float var15 = var1[7] - var1[2];
      float var5 = var1[10] - var1[0];
      float var6 = var1[11] - var1[1];
      float var7 = var1[12] - var1[2];
      float var8 = var14 * var7 - var15 * var6;
      float var9 = var15 * var5 - var13 * var7;
      float var10 = var13 * var6 - var14 * var5;
      float var11 = (float)Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10);
      if (var11 < 1.0E-6F) {
         class_2350 var12 = var0.comp_3723();
         var8 = var12.method_10148();
         var9 = var12.method_10164();
         var10 = var12.method_10165();
         var11 = 1.0F;
      }

      var1[20] = var8 / var11;
      var1[21] = var9 / var11;
      var1[22] = var10 / var11;
      return var1;
   }

   private static float[] bounds(List<float[]> var0, float var1) {
      float[] var2 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};

      for (float[] var4 : var0) {
         for (int var5 = 0; var5 < 4; var5++) {
            for (int var6 = 0; var6 < 3; var6++) {
               var2[var6] = Math.min(var2[var6], var4[var5 * 5 + var6] * var1);
               var2[var6 + 3] = Math.max(var2[var6 + 3], var4[var5 * 5 + var6] * var1);
            }
         }
      }

      return var2;
   }

   private static void putQuads(ByteBuffer var0, ByteBuffer var1, List<float[]> var2, float var3, boolean var4) {
      byte var5 = 0;

      for (float[] var7 : var2) {
         for (int var8 = 0; var8 < 4; var8++) {
            var0.putFloat(var7[var8 * 5] * var3).putFloat(var7[var8 * 5 + 1] * var3).putFloat(var7[var8 * 5 + 2] * var3);
            var0.putFloat(var7[var8 * 5 + 3]).putFloat(var7[var8 * 5 + 4]);
            var0.put((byte)-1).put((byte)-1).put((byte)-1).put((byte)(var4 ? 128 : 64));
            var0.put((byte)Math.round(var7[20] * 127.0F)).put((byte)Math.round(var7[21] * 127.0F)).put((byte)Math.round(var7[22] * 127.0F)).put((byte)0);
         }

         var1.putInt(var5).putInt(var5 + 1).putInt(var5 + 2).putInt(var5).putInt(var5 + 2).putInt(var5 + 3);
         var5 += 4;
      }
   }

   public record j(float x, float y, float z, float radius) {
   }

   public static final class o {
      public final int index;
      public final String name;
      public final int family;
      public final float minX;
      public final float minY;
      public final float minZ;
      public final float maxX;
      public final float maxY;
      public final float maxZ;
      public final List<e.j> heads;
      int baseVertex;
      int firstIndex;
      int indexCount;

      o(int var1, String var2, int var3, float[] var4, List<e.j> var5) {
         this.index = var1;
         this.name = var2;
         this.family = var3;
         this.minX = var4[0];
         this.minY = var4[1];
         this.minZ = var4[2];
         this.maxX = var4[3];
         this.maxY = var4[4];
         this.maxZ = var4[5];
         this.heads = List.copyOf(var5);
      }

      public float height() {
         return this.maxY - this.minY;
      }

      public float reach() {
         return Math.max(Math.max(Math.abs(this.minX), Math.abs(this.maxX)), Math.max(Math.abs(this.minZ), Math.abs(this.maxZ)));
      }

      public boolean oneSided() {
         return this.maxZ > 0.45F && this.minZ > -0.45F;
      }
   }

   public record z(ByteBuffer vertices, ByteBuffer indices, int version) {
   }
}
