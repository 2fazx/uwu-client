package dev.uwuclient.packages.client.qs;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import javax.imageio.ImageIO;
import org.lwjgl.system.MemoryUtil;

public final class xy {
   public static final int BODY = 0;
   public static final int WHEEL_FL = 1;
   public static final int WHEEL_FR = 2;
   public static final int WHEEL_RL = 3;
   public static final int WHEEL_RR = 4;
   public static final int HUB_FL = 5;
   public static final int HUB_FR = 6;
   public static final int HUB_RL = 7;
   public static final int HUB_RR = 8;
   public static final int STEER = 9;
   public static final int FORK = 10;
   public static final int SWING = 11;
   public static final int CRANK = 12;
   public static final int PEDAL_L = 13;
   public static final int PEDAL_R = 14;
   public static final int TRAINER = 15;
   public static final int NEEDLE_0 = 16;
   public static final int PARTS = 24;
   public static final int GENERIC = 0;
   public static final int PAINT = 1;
   public static final int GLASS = 2;
   public static final int LENS = 3;
   public static final int CHROME = 4;
   public static final int RUBBER = 5;
   public static final int CARBON = 6;
   public static final int LEATHER = 7;
   public static final int EMISSIVE = 8;
   public static final int DISPLAY = 9;
   public static final int OPAQUE = 0;
   public static final int MASK = 1;
   public static final int BLEND = 2;
   public static final int STRIDE = 28;
   public final String id;
   public final float[] lo;
   public final float[] hi;
   public final int groundTexture;
   public final float[] groundLo;
   public final float[] groundHi;
   public final List<xy.l> materials;
   public final List<xy.f> draws;
   public final List<xy.h> images;
   public ByteBuffer vertices;
   public ByteBuffer indices;
   public final int vertexCount;
   public final int indexCount;

   private xy(
      String var1,
      float[] var2,
      float[] var3,
      List<xy.l> var4,
      List<xy.f> var5,
      List<xy.h> var6,
      ByteBuffer var7,
      ByteBuffer var8,
      int var9,
      int var10,
      int var11,
      float[] var12,
      float[] var13
   ) {
      this.id = var1;
      this.lo = var2;
      this.hi = var3;
      this.materials = var4;
      this.draws = var5;
      this.images = var6;
      this.vertices = var7;
      this.indices = var8;
      this.vertexCount = var9;
      this.indexCount = var10;
      this.groundTexture = var11;
      this.groundLo = var12;
      this.groundHi = var13;
   }

   public static CompletableFuture<xy> load(String var0) {
      return CompletableFuture.supplyAsync(() -> {
         try {
            return read(var0);
         } catch (Exception var2) {
            throw new IllegalStateException("Could not load vehicle " + var0, var2);
         }
      });
   }

   public void releaseCpu() {
      if (this.vertices != null) {
         MemoryUtil.memFree(this.vertices);
      }

      if (this.indices != null) {
         MemoryUtil.memFree(this.indices);
      }

      this.vertices = null;
      this.indices = null;

      for (xy.h var2 : this.images) {
         if (var2.levels != null) {
            for (ByteBuffer var6 : var2.levels) {
               MemoryUtil.memFree(var6);
            }

            var2.levels = null;
         }
      }
   }

   private static xy read(String var0) throws IOException, DataFormatException {
      byte[] var1;
      try (InputStream var2 = xy.class.getResourceAsStream("/assets/uwuclient/garage/" + var0 + ".pgv")) {
         if (var2 == null) {
            throw new IOException("missing " + var0);
         }

         var1 = var2.readAllBytes();
      }

      ByteBuffer var39 = ByteBuffer.wrap(var1).order(ByteOrder.LITTLE_ENDIAN);
      byte[] var3 = new byte[4];
      var39.get(var3);
      if (var3[0] == 80 && var3[1] == 71 && var3[2] == 86 && var3[3] == 49) {
         byte[] var4 = new byte[var39.getInt()];
         var39.get(var4);
         JsonObject var5 = (JsonObject)new Gson().fromJson(new String(var4, StandardCharsets.UTF_8), JsonObject.class);
         int var6 = var39.getInt();
         int var7 = var39.getInt();
         byte[] var8 = new byte[var7];
         var39.get(var8);
         byte[] var9 = new byte[var6];
         Inflater var10 = new Inflater();
         var10.setInput(var8);
         int var11 = 0;

         while (var11 < var6 && !var10.finished()) {
            var11 += var10.inflate(var9, var11, var6 - var11);
         }

         var10.end();
         if (var11 != var6) {
            throw new IOException("short mesh data");
         } else {
            float[] var12 = floats(var5.getAsJsonArray("lo"));
            float[] var13 = floats(var5.getAsJsonArray("hi"));
            int var14 = var5.get("verts").getAsInt();
            int var15 = var5.get("indices").getAsInt();
            ArrayList var16 = new ArrayList();

            for (JsonElement var18 : var5.getAsJsonArray("materials")) {
               var16.add(material(var18.getAsJsonObject()));
            }

            ArrayList var40 = new ArrayList();
            float[][] var41 = new float[var5.getAsJsonArray("draws").size()][];
            int var19 = 0;

            for (JsonElement var21 : var5.getAsJsonArray("draws")) {
               JsonObject var22 = var21.getAsJsonObject();
               var40.add(
                  new xy.f(
                     var22.get("mat").getAsInt(),
                     var22.get("part").getAsInt(),
                     var22.get("base").getAsInt(),
                     var22.get("verts").getAsInt(),
                     var22.get("first").getAsInt(),
                     var22.get("count").getAsInt()
                  )
               );
               var41[var19++] = floats(var22.getAsJsonArray("uv"));
            }

            ByteBuffer var42 = ByteBuffer.wrap(var9).order(ByteOrder.LITTLE_ENDIAN);
            short[][] var43 = new short[7][var14];

            for (int var44 = 0; var44 < 7; var44++) {
               short var23 = 0;

               for (int var24 = 0; var24 < var14; var24++) {
                  var23 += var42.getShort();
                  var43[var44][var24] = var23;
               }
            }

            byte[] var45 = new byte[var14];
            byte[] var46 = new byte[var14];
            byte[] var47 = new byte[var14];
            var42.get(var45);
            var42.get(var46);
            var42.get(var47);
            ByteBuffer var25 = MemoryUtil.memAlloc(var14 * 28).order(ByteOrder.nativeOrder());
            float var26 = (var13[0] - var12[0]) / 65535.0F;
            float var27 = (var13[1] - var12[1]) / 65535.0F;
            float var28 = (var13[2] - var12[2]) / 65535.0F;

            for (int var29 = 0; var29 < var40.size(); var29++) {
               xy.f var30 = (xy.f)var40.get(var29);
               float[] var31 = var41[var29];
               float var32 = var31[2] / 65535.0F;
               float var33 = var31[3] / 65535.0F;

               for (int var34 = var30.baseVertex; var34 < var30.baseVertex + var30.vertexCount; var34++) {
                  var25.putFloat(var12[0] + (var43[0][var34] & '\uffff') * var26);
                  var25.putFloat(var12[1] + (var43[1][var34] & '\uffff') * var27);
                  var25.putFloat(var12[2] + (var43[2][var34] & '\uffff') * var28);
                  var25.putFloat(var31[0] + (var43[3][var34] & '\uffff') * var32);
                  var25.putFloat(var31[1] + (var43[4][var34] & '\uffff') * var33);
                  int var35 = var43[5][var34] & '\uffff';
                  int var36 = var43[6][var34] & '\uffff';
                  var25.put((byte)(var35 >>> 8)).put((byte)var35).put((byte)(var36 >>> 8)).put((byte)var36);
                  var25.put(var45[var34]).put(var46[var34]).put(var47[var34]).put((byte)0);
               }
            }

            var25.flip();
            ByteBuffer var48 = MemoryUtil.memAlloc(var15 * 4).order(ByteOrder.nativeOrder());
            int var49 = 0;

            for (int var50 = 0; var50 < var15; var50++) {
               var49 += var42.getInt();
               var48.putInt(var49);
            }

            var48.flip();
            ArrayList var51 = new ArrayList();

            for (JsonElement var54 : var5.getAsJsonArray("textures")) {
               JsonObject var55 = var54.getAsJsonObject();
               byte[] var56 = new byte[var55.get("size").getAsInt()];
               var39.get(var56);
               var51.add(image(var56, var55.get("kind").getAsString()));
            }

            JsonObject var53 = var5.getAsJsonObject("meta").getAsJsonObject("ground");
            return new xy(
               var0,
               var12,
               var13,
               var16,
               var40,
               var51,
               var25,
               var48,
               var14,
               var15,
               var53.get("tex").getAsInt(),
               floats(var53.getAsJsonArray("lo")),
               floats(var53.getAsJsonArray("hi"))
            );
         }
      } else {
         throw new IOException("not a vehicle file");
      }
   }

   private static xy.l material(JsonObject var0) {
      String var1 = var0.get("alpha").getAsString();
      return new xy.l(
         var0.get("name").getAsString(),
         var0.get("cls").getAsInt(),
         floats(var0.getAsJsonArray("base")),
         var0.get("metal").getAsFloat(),
         var0.get("rough").getAsFloat(),
         var0.get("coat").getAsFloat(),
         floats(var0.getAsJsonArray("emissive")),
         var0.get("emissive_gain").getAsFloat(),
         var1.equals("BLEND") ? 2 : (var1.equals("MASK") ? 1 : 0),
         var0.get("cutoff").getAsFloat(),
         var0.get("normal_scale").getAsFloat(),
         var0.get("tint").getAsFloat(),
         var0.get("tex_base").getAsInt(),
         var0.get("tex_mr").getAsInt(),
         var0.get("tex_normal").getAsInt(),
         var0.get("tex_emissive").getAsInt()
      );
   }

   private static float[] floats(JsonArray var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.get(var2).getAsFloat();
      }

      return var1;
   }

   private static xy.h image(byte[] var0, String var1) throws IOException {
      BufferedImage var2 = ImageIO.read(new ByteArrayInputStream(var0));
      if (var2 == null) {
         throw new IOException("undecodable texture");
      } else {
         int var3 = var2.getWidth();
         int var4 = var2.getHeight();
         int[] var5 = var2.getRGB(0, 0, var3, var4, null, 0, var3);
         int var6 = 32 - Integer.numberOfLeadingZeros(Math.min(var3, var4));
         ByteBuffer[] var7 = new ByteBuffer[var6];
         boolean var8 = var1.equals("normal");
         int var9 = var3;
         int var10 = var4;

         for (int var11 = 0; var11 < var6; var11++) {
            ByteBuffer var12 = MemoryUtil.memAlloc(var9 * var10 * 4);

            for (int var16 : var5) {
               var12.put((byte)(var16 >> 16)).put((byte)(var16 >> 8)).put((byte)var16).put((byte)(var16 >>> 24));
            }

            var12.flip();
            var7[var11] = var12;
            if (var11 + 1 < var6) {
               var5 = halve(var5, var9, var10, var8);
               var9 = Math.max(1, var9 >> 1);
               var10 = Math.max(1, var10 >> 1);
            }
         }

         return new xy.h(var3, var4, var1, var7);
      }
   }

   private static int[] halve(int[] var0, int var1, int var2, boolean var3) {
      int var4 = Math.max(1, var1 >> 1);
      int var5 = Math.max(1, var2 >> 1);
      int[] var6 = new int[var4 * var5];

      for (int var7 = 0; var7 < var5; var7++) {
         int var8 = Math.min(var2 - 1, var7 * 2);
         int var9 = Math.min(var2 - 1, var7 * 2 + 1);

         for (int var10 = 0; var10 < var4; var10++) {
            int var11 = Math.min(var1 - 1, var10 * 2);
            int var12 = Math.min(var1 - 1, var10 * 2 + 1);
            int var13 = var0[var8 * var1 + var11];
            int var14 = var0[var8 * var1 + var12];
            int var15 = var0[var9 * var1 + var11];
            int var16 = var0[var9 * var1 + var12];
            int var17 = (var13 >>> 24) + (var14 >>> 24) + (var15 >>> 24) + (var16 >>> 24) + 2 >> 2;
            int var18 = (var13 >> 16 & 0xFF) + (var14 >> 16 & 0xFF) + (var15 >> 16 & 0xFF) + (var16 >> 16 & 0xFF) + 2 >> 2;
            int var19 = (var13 >> 8 & 0xFF) + (var14 >> 8 & 0xFF) + (var15 >> 8 & 0xFF) + (var16 >> 8 & 0xFF) + 2 >> 2;
            int var20 = (var13 & 0xFF) + (var14 & 0xFF) + (var15 & 0xFF) + (var16 & 0xFF) + 2 >> 2;
            if (var3) {
               float var21 = var18 / 127.5F - 1.0F;
               float var22 = var19 / 127.5F - 1.0F;
               float var23 = var20 / 127.5F - 1.0F;
               float var24 = (float)Math.sqrt(var21 * var21 + var22 * var22 + var23 * var23);
               if (var24 > 1.0E-4F) {
                  var18 = Math.clamp((long)Math.round((var21 / var24 + 1.0F) * 127.5F), 0, 255);
                  var19 = Math.clamp((long)Math.round((var22 / var24 + 1.0F) * 127.5F), 0, 255);
                  var20 = Math.clamp((long)Math.round((var23 / var24 + 1.0F) * 127.5F), 0, 255);
               }
            }

            var6[var7 * var4 + var10] = var17 << 24 | var18 << 16 | var19 << 8 | var20;
         }
      }

      return var6;
   }

public record f(int material, int part, int baseVertex, int vertexCount, int firstIndex, int indexCount) {
}

   public static final class h {
      public final int width;
      public final int height;
      public final String kind;
      public ByteBuffer[] levels;

      h(int var1, int var2, String var3, ByteBuffer[] var4) {
         this.width = var1;
         this.height = var2;
         this.kind = var3;
         this.levels = var4;
      }

}

   public record l(
      String name,
      int cls,
      float[] base,
      float metal,
      float rough,
      float coat,
      float[] emissive,
      float gain,
      int alpha,
      float cutoff,
      float normalScale,
      float tint,
      int texBase,
      int texMr,
      int texNormal,
      int texEmissive
   ) {
}
}
