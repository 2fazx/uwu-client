package dev.uwuclient.oz;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.qo;
import dev.uwuclient.oq.o;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class j {
   private static final String[] FIELDS = new String[]{
      "headX",
      "headY",
      "headZ",
      "rightArmX",
      "rightArmY",
      "rightArmZ",
      "leftArmX",
      "leftArmY",
      "leftArmZ",
      "rightLegX",
      "rightLegY",
      "rightLegZ",
      "leftLegX",
      "leftLegY",
      "leftLegZ",
      "rightElbow",
      "leftElbow",
      "rightKnee",
      "leftKnee",
      "lean",
      "twist",
      "bend",
      "hips",
      "bob",
      "shiftX",
      "shiftZ",
      "turn",
      "roll",
      "pitch",
      "p0",
      "p1",
      "p2",
      "p3",
      "p4",
      "p5",
      "p6",
      "p7"
   };
   private static final int TURN = 26;
   private static final int EXTRA = 29;
   public static final int EXTRAS = 8;
   private final float seconds;
   private final float intro;
   private final int frames;
   private final float[][] data;
   private final int[] fields;
   private final boolean loops;
   private final float spin;
   private final boolean[] limb;
   private final int[][] triplets;
   private static final Quaternionf QA = new Quaternionf();
   private static final Quaternionf QB = new Quaternionf();
   private static final Quaternionf QC = new Quaternionf();
   private static final Quaternionf QD = new Quaternionf();
   private static final Quaternionf QR = new Quaternionf();
   private static final Vector3f EULER = new Vector3f();

   private j(float var1, float var2, float[][] var3, int[] var4, boolean var5, float var6) {
      this.seconds = var1;
      this.intro = var2;
      this.frames = var3.length;
      this.data = var3;
      this.fields = var4;
      this.loops = var5;
      this.spin = var6;
      this.limb = new boolean[var4.length];
      ArrayList<int[]> var7 = new ArrayList<>();

      for (byte var8 = 0; var8 < 15; var8 += 3) {
         int var9 = indexOf(var4, var8);
         int var10 = indexOf(var4, var8 + 1);
         int var11 = indexOf(var4, var8 + 2);
         if (var9 >= 0 || var10 >= 0 || var11 >= 0) {
            var7.add(new int[]{var9, var10, var11, var8});
            mark(this.limb, var9);
            mark(this.limb, var10);
            mark(this.limb, var11);
         }
      }

      this.triplets = var7.toArray(new int[0][]);
   }

   private static void mark(boolean[] var0, int var1) {
      if (var1 >= 0) {
         var0[var1] = true;
      }
   }

   private static int indexOf(int[] var0, int var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2] == var1) {
            return var2;
         }
      }

      return -1;
   }

   public float seconds() {
      return this.seconds;
   }

   public boolean loops() {
      return this.loops;
   }

   public float wrap(float var1) {
      if (var1 < 0.0F) {
         return 0.0F;
      } else if (!this.loops) {
         return Math.min(var1, this.seconds);
      } else if (var1 < this.seconds) {
         return var1;
      } else {
         float var2 = this.seconds - this.intro;
         return this.intro + (var1 - this.intro) % var2;
      }
   }

   public void sample(float var1, o var2, float[] var3) {
      var2.zero();
      if (var3 != null) {
         Arrays.fill(var3, 0.0F);
      }

      boolean var4 = this.loops && this.intro <= 0.0F;
      int var5 = this.frames;
      float var6 = this.wrap(var1) / this.seconds * (var4 ? var5 : var5 - 1);
      int var7 = (int)Math.floor(var6);
      float var8 = var6 - var7;
      float[] var9 = this.data[this.index(var7 - 1, var4)];
      float[] var10 = this.data[this.index(var7, var4)];
      float[] var11 = this.data[this.index(var7 + 1, var4)];
      float[] var12 = this.data[this.index(var7 + 2, var4)];

      for (int var13 = 0; var13 < this.fields.length; var13++) {
         if (!this.limb[var13]) {
            float var14 = var9[var13];
            float var15 = var10[var13];
            float var16 = var11[var13];
            float var17 = var12[var13];
            int var18 = this.fields[var13];
            float var19 = 0.0F;
            if (var4 && this.spin != 0.0F && var18 == 26) {
               float var20 = (float)((Math.PI * 2) * this.spin);
               var14 += var20 * Math.floorDiv(var7 - 1, var5);
               var15 += var20 * Math.floorDiv(var7, var5);
               var16 += var20 * Math.floorDiv(var7 + 1, var5);
               var17 += var20 * Math.floorDiv(var7 + 2, var5);
               if (var1 >= this.seconds && this.spin % 1.0F != 0.0F) {
                  double var21 = Math.floor((double)var1 / this.seconds);
                  var19 = (float)(Math.IEEEremainder(var21 * this.spin, 1.0) * Math.PI * 2.0);
               }
            }

            float var27 = catmullRom(var14, var15, var16, var17, var8) + var19;
            if (var18 >= 29) {
               if (var3 != null) {
                  var3[var18 - 29] = var27;
               }
            } else {
               set(var2, var18, var27);
            }
         }
      }

      for (int[] var26 : this.triplets) {
         quat(var9, var26, QA);
         quat(var10, var26, QB);
         quat(var11, var26, QC);
         quat(var12, var26, QD);
         align(QA, QB);
         align(QC, QB);
         align(QD, QC);
         QR.set(
               catmullRom(QA.x, QB.x, QC.x, QD.x, var8),
               catmullRom(QA.y, QB.y, QC.y, QD.y, var8),
               catmullRom(QA.z, QB.z, QC.z, QD.z, var8),
               catmullRom(QA.w, QB.w, QC.w, QD.w, var8)
            )
            .normalize()
            .getEulerAnglesZYX(EULER);
         set(var2, var26[3], EULER.x);
         set(var2, var26[3] + 1, EULER.y);
         set(var2, var26[3] + 2, EULER.z);
      }
   }

   private static void quat(float[] var0, int[] var1, Quaternionf var2) {
      var2.rotationZYX(var1[2] < 0 ? 0.0F : var0[var1[2]], var1[1] < 0 ? 0.0F : var0[var1[1]], var1[0] < 0 ? 0.0F : var0[var1[0]]);
   }

   private static void align(Quaternionf var0, Quaternionf var1) {
      if (var0.dot(var1) < 0.0F) {
         var0.set(-var0.x, -var0.y, -var0.z, -var0.w);
      }
   }

   private int index(int var1, boolean var2) {
      int var3 = this.frames;
      return var2 ? Math.floorMod(var1, var3) : Math.max(0, Math.min(var3 - 1, var1));
   }

   private static float catmullRom(float var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * var4;
      float var6 = var5 * var4;
      return 0.5F
         * (2.0F * var1 + (-var0 + var2) * var4 + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5 + (-var0 + 3.0F * var1 - 3.0F * var2 + var3) * var6);
   }

   private static void set(o var0, int var1, float var2) {
      switch (var1) {
         case 0:
            var0.headX = var2;
            break;
         case 1:
            var0.headY = var2;
            break;
         case 2:
            var0.headZ = var2;
            break;
         case 3:
            var0.rightArmX = var2;
            break;
         case 4:
            var0.rightArmY = var2;
            break;
         case 5:
            var0.rightArmZ = var2;
            break;
         case 6:
            var0.leftArmX = var2;
            break;
         case 7:
            var0.leftArmY = var2;
            break;
         case 8:
            var0.leftArmZ = var2;
            break;
         case 9:
            var0.rightLegX = var2;
            break;
         case 10:
            var0.rightLegY = var2;
            break;
         case 11:
            var0.rightLegZ = var2;
            break;
         case 12:
            var0.leftLegX = var2;
            break;
         case 13:
            var0.leftLegY = var2;
            break;
         case 14:
            var0.leftLegZ = var2;
            break;
         case 15:
            var0.rightElbow = var2;
            break;
         case 16:
            var0.leftElbow = var2;
            break;
         case 17:
            var0.rightKnee = var2;
            break;
         case 18:
            var0.leftKnee = var2;
            break;
         case 19:
            var0.lean = var2;
            break;
         case 20:
            var0.twist = var2;
            break;
         case 21:
            var0.bend = var2;
            break;
         case 22:
            var0.hips = var2;
            break;
         case 23:
            var0.bob = var2;
            break;
         case 24:
            var0.shiftX = var2;
            break;
         case 25:
            var0.shiftZ = var2;
            break;
         case 26:
            var0.turn = var2;
            break;
         case 27:
            var0.roll = var2;
            break;
         case 28:
            var0.pitch = var2;
      }
   }

   static j load(String var0) {
      try {
         String var1 = System.getProperty("uwuclient.emotes");
         if (var1 != null) {
            Path var2 = Path.of(var1, var0 + ".json");
            if (Files.exists(var2)) {
               j var13;
               try (BufferedReader var12 = Files.newBufferedReader(var2, StandardCharsets.UTF_8)) {
                  var13 = parse(var12);
               }

               return var13;
            }
         }

         Optional var11 = class_310.method_1551().method_1478().method_14486(qo.id("emotes/" + var0 + ".json"));
         if (var11.isEmpty()) {
            return null;
         } else {
            j var4;
            try (BufferedReader var3 = ((class_3298)var11.get()).method_43039()) {
               var4 = parse(var3);
            }

            return var4;
         }
      } catch (RuntimeException | IOException var10) {
         qo.LOGGER.warn("Emotes: the track of {} could not be read", var0, var10);
         return null;
      }
   }

   private static j parse(Reader var0) {
      JsonObject var1 = JsonParser.parseReader(var0).getAsJsonObject();
      float var2 = var1.get("seconds").getAsFloat();
      if (var2 > 0.0F && !Float.isInfinite(var2)) {
         boolean var3 = !var1.has("loop") || var1.get("loop").getAsBoolean();
         float var4 = var1.has("intro") ? var1.get("intro").getAsFloat() : 0.0F;
         if (!var3 || !(var4 > 0.0F) || var4 >= var2 - 0.05F) {
            var4 = 0.0F;
         }

         float var5 = var1.has("spin") ? var1.get("spin").getAsFloat() : 0.0F;
         JsonArray var6 = var1.getAsJsonArray("fields");
         int[] var7 = new int[var6.size()];

         for (int var8 = 0; var8 < var7.length; var8++) {
            String var9 = var6.get(var8).getAsString();
            var7[var8] = -1;

            for (int var10 = 0; var10 < FIELDS.length; var10++) {
               if (FIELDS[var10].equals(var9)) {
                  var7[var8] = var10;
               }
            }
         }

         JsonArray var15 = var1.getAsJsonArray("data");
         float[][] var16 = new float[var15.size()][];

         for (int var17 = 0; var17 < var16.length; var17++) {
            JsonArray var11 = var15.get(var17).getAsJsonArray();
            float[] var12 = new float[var7.length];

            for (int var13 = 0; var13 < var12.length; var13++) {
               float var14 = var11.get(var13).getAsFloat();
               if (!Float.isFinite(var14)) {
                  throw new IllegalArgumentException("frame " + var17 + " holds " + var14);
               }

               var12[var13] = var14;
            }

            var16[var17] = var12;
         }

         if (var16.length < 2) {
            throw new IllegalArgumentException("a track needs two frames or more");
         } else {
            return new j(var2, var4, var16, var7, var3, var5);
         }
      } else {
         throw new IllegalArgumentException("seconds " + var2);
      }
   }
}
