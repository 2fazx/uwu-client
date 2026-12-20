package dev.uwuclient.qs;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.uwuclient.qo;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.joml.Vector3f;

public final class t {
   private static final Map<String, t.r> SPECS = new LinkedHashMap<>();
   private static boolean loaded;

   private t() {
   }

   private static void load() {
      if (!loaded) {
         loaded = true;

         try (InputStream var0 = t.class.getResourceAsStream("/assets/uwuclient/garage/vehicles.json")) {
            if (var0 == null) {
               throw new IllegalStateException("vehicles.json is missing");
            }

            JsonObject var1 = (JsonObject)new Gson().fromJson(new InputStreamReader(var0, StandardCharsets.UTF_8), JsonObject.class);

            for (JsonElement var3 : var1.getAsJsonArray("vehicles")) {
               t.r var4 = parse(var3.getAsJsonObject());
               SPECS.put(var4.name(), var4);
            }
         } catch (Exception var7) {
            qo.LOGGER.error("uwu client Garage could not read its catalogue", var7);
         }
      }
   }

   public static List<String> names() {
      load();
      return List.copyOf(SPECS.keySet());
   }

   public static t.r get(String var0) {
      load();
      t.r var1 = SPECS.get(var0);
      return var1 != null ? var1 : SPECS.values().iterator().next();
   }

   private static t.r parse(JsonObject var0) {
      Vector3f var1 = vec(var0, "lo");
      Vector3f var2 = vec(var0, "hi");
      JsonObject var3 = var0.getAsJsonObject("wheels");
      t.a[] var4 = new t.a[4];
      String[] var5 = new String[]{"fl", "fr", "rl", "rr"};

      for (int var6 = 0; var6 < 4; var6++) {
         JsonObject var7 = var3.getAsJsonObject(var5[var6]);
         if (var7 != null) {
            var4[var6] = new t.a(
               vec(var7, "c"),
               var7.get("r").getAsFloat(),
               var7.get("w").getAsFloat(),
               var7.has("a") ? vec(var7, "a").normalize() : new Vector3f(1.0F, 0.0F, 0.0F)
            );
         }
      }

      t.a var19 = var4[0];
      t.a var20 = var4[2];
      float var8 = Math.abs(var19.center().z - var20.center().z);
      float var9 = var4[1] == null ? 0.0F : Math.abs(var4[0].center().x - var4[1].center().x);
      t.f var10 = null;
      if (var0.has("screen")) {
         JsonObject var11 = var0.getAsJsonObject("screen");
         var10 = new t.f(vec(var11, "tl"), vec(var11, "tr"), vec(var11, "bl"));
      }

      ArrayList var21 = new ArrayList();
      if (var0.has("mirrors")) {
         for (JsonElement var13 : var0.getAsJsonArray("mirrors")) {
            JsonObject var14 = var13.getAsJsonObject();
            var21.add(
               new t.l(
                  vec(var14, "c"),
                  var14.get("w").getAsFloat(),
                  var14.get("h").getAsFloat(),
                  var14.get("yaw").getAsFloat(),
                  var14.get("fov").getAsFloat(),
                  var14.has("inner") && var14.get("inner").getAsBoolean(),
                  var14.has("tl") ? vec(var14, "tl") : null,
                  var14.has("tl") ? vec(var14, "tr") : null,
                  var14.has("tl") ? vec(var14, "bl") : null
               )
            );
         }
      }

      List var22 = points(var0, "exhaust");
      List var23 = points(var0, "tails");
      ArrayList var24 = new ArrayList();
      if (var0.has("head")) {
         for (JsonElement var16 : var0.getAsJsonArray("head")) {
            JsonObject var17 = var16.getAsJsonObject();
            var24.add(new t.z(vec(var17, "p"), vec(var17, "d"), var17.has("color") ? Integer.parseInt(var17.get("color").getAsString(), 16) : 16773856));
         }
      }

      ArrayList var25 = new ArrayList();

      for (JsonElement var28 : var0.getAsJsonArray("paints")) {
         JsonObject var18 = var28.getAsJsonObject();
         var25.add(new t.u(var18.get("name").getAsString(), 0xFF000000 | Integer.parseInt(var18.get("color").getAsString(), 16)));
      }

      t.j var27 = t.j.valueOf(var0.get("kind").getAsString().toUpperCase(Locale.ROOT));
      return new t.r(
         var0.get("id").getAsString(),
         var0.get("name").getAsString(),
         var0.get("line").getAsString(),
         var27,
         var1,
         var2,
         var4,
         var8,
         var9,
         vec(var0, "seat"),
         vec(var0, "eye"),
         axis(var0, "steer"),
         axis(var0, "fork"),
         axis(var0, "swing"),
         axis(var0, "crank"),
         var10,
         var21,
         var22,
         var24,
         var23,
         var0.get("engine").getAsString(),
         var25,
         var0.has("turn") ? var0.get("turn").getAsFloat() : 32.0F,
         var0.has("camera") ? var0.get("camera").getAsFloat() : 1.0F,
         var0.has("reach") ? var0.get("reach").getAsFloat() : -0.7F,
         var0.has("grip") ? vec(var0, "grip") : null,
         var0.has("steer_vis") ? var0.get("steer_vis").getAsFloat() : 30.0F,
         var0.has("rider") ? var0.get("rider").getAsFloat() : 1.0F,
         var0.has("rim") ? var0.get("rim").getAsFloat() : 0.18F,
         var0.has("grip_l") ? vec(var0, "grip_l") : null,
         var0.has("grip_r") ? vec(var0, "grip_r") : null,
         var0.has("credit") ? var0.get("credit").getAsString() : ""
      );
   }

   private static t.o axis(JsonObject var0, String var1) {
      if (!var0.has(var1)) {
         return null;
      } else {
         JsonObject var2 = var0.getAsJsonObject(var1);
         return new t.o(vec(var2, "p"), vec(var2, "a"), var2.has("ratio") ? var2.get("ratio").getAsFloat() : 1.0F);
      }
   }

   private static List<Vector3f> points(JsonObject var0, String var1) {
      ArrayList var2 = new ArrayList();
      if (var0.has(var1)) {
         for (JsonElement var4 : var0.getAsJsonArray(var1)) {
            var2.add(vec(var4.getAsJsonArray()));
         }
      }

      return var2;
   }

   private static Vector3f vec(JsonObject var0, String var1) {
      return vec(var0.getAsJsonArray(var1));
   }

   private static Vector3f vec(JsonArray var0) {
      return new Vector3f(var0.get(0).getAsFloat(), var0.get(1).getAsFloat(), var0.get(2).getAsFloat());
   }

   public record a(Vector3f center, float radius, float halfWidth, Vector3f axle) {
   }

   public record f(Vector3f topLeft, Vector3f topRight, Vector3f bottomLeft) {
      public float width() {
         return new Vector3f(this.topRight).sub(this.topLeft).length();
      }

      public float height() {
         return new Vector3f(this.bottomLeft).sub(this.topLeft).length();
      }

      public Vector3f right() {
         return new Vector3f(this.topRight).sub(this.topLeft).normalize();
      }

      public Vector3f down() {
         return new Vector3f(this.bottomLeft).sub(this.topLeft).normalize();
      }

      public Vector3f normal() {
         return this.down().cross(this.right(), new Vector3f()).normalize();
      }
   }

   public static enum j {
      CAR,
      MOTORBIKE,
      BICYCLE,
      QUAD;
   }

   public record l(Vector3f center, float width, float height, float yaw, float fov, boolean inner, Vector3f tl, Vector3f tr, Vector3f bl) {
   }

   public record o(Vector3f pivot, Vector3f axis, float ratio) {
   }

   public record r(
      String id,
      String name,
      String line,
      t.j kind,
      Vector3f lo,
      Vector3f hi,
      t.a[] wheels,
      float wheelbase,
      float track,
      Vector3f seat,
      Vector3f eye,
      t.o steer,
      t.o fork,
      t.o swing,
      t.o crank,
      t.f screen,
      List<t.l> mirrors,
      List<Vector3f> exhausts,
      List<t.z> headlights,
      List<Vector3f> tails,
      String engine,
      List<t.u> paints,
      float turnAngle,
      float cameraScale,
      float reach,
      Vector3f grip,
      float steerVisual,
      float riderScale,
      float rimRadius,
      Vector3f gripLeft,
      Vector3f gripRight,
      String credit
   ) {
      public float halfWidth() {
         return Math.max(Math.abs(this.lo.x), Math.abs(this.hi.x));
      }

      public float halfLength() {
         return Math.max(Math.abs(this.lo.z), Math.abs(this.hi.z));
      }

      public float height() {
         return this.hi.y;
      }

      public boolean bike() {
         return this.kind == t.j.MOTORBIKE || this.kind == t.j.BICYCLE;
      }

      public boolean hasEngine() {
         return this.kind != t.j.BICYCLE;
      }
   }

   public record u(String name, int color) {
   }

   public record z(Vector3f position, Vector3f direction, int color) {
   }
}
