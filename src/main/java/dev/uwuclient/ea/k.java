package dev.uwuclient.ea;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public final class k {
   private static final String BODY = "u_UwuClientBody";
   private static final String WINDOW = "u_UwuClientWindow";
   private static final String NEAR = "u_UwuClientNear";
   private static final String SPACE = "u_UwuClientSpace";
   private static final String SPACE_AT = "u_UwuClientSpaceAt";
   private static final String DRAW = "gl_Position = u_ProjectionMatrix * u_ModelViewMatrix * vec4(position, 1.0);";
   private static final String FRAGMENT_MAIN = "void main() {";
   private static final String FRAGMENT_END = "fragColor = _linearFog(color, v_FragDistance, u_FogColor, u_EnvironmentFog, u_RenderFog, fadeFactor);";
   private static final String SHADER = "blocks/block_layer_opaque";
   private static final double TIGHT = 0.6;
   private static final double WIDE_SHARE = 0.42;
   private static final double WIDE_LEAST = 1.2;
   private static final double WIDE_MOST = 5.0;
   private static final double GAP = 0.5;
   private static final double NEAR_SHARE = 0.3;
   private static final double NEAR_MOST = 3.5;
   private static final double APART_SHARE = 0.55;
   private static final double APART_MOST = 6.5;
   private static final double PASS = 0.25;
   private static final double PASS_SHARE = 0.42;
   private static final String TEST = "// uwu client Freelook: whether this pixel stands in front of you (see FreelookCut)\nuniform vec4 u_UwuClientBody;     // your middle, from the camera; half the length of your body's middle line\nuniform vec4 u_UwuClientWindow;   // the tight and the wide radius, how open round corners, how much nearer than you\nuniform vec4 u_UwuClientNear;     // how close to the camera goes: in your place, elsewhere, in a plane it passes; how close is passing\nuniform sampler2D u_UwuClientSpace; // FreelookSpace: around, closed\nuniform vec3 u_UwuClientSpaceAt;  // the camera in FreelookSpace's blocks\nin vec3 uwuClientRel;\n\nbool uwuClientCovers() {\n    float away = length(uwuClientRel);\n    vec3 body = u_UwuClientBody.xyz;\n    float you = length(body);\n    if (away > you + 2.0) {\n        return false;\n    }\n    // the way this face looks\n    vec3 side = cross(dFdx(uwuClientRel), dFdy(uwuClientRel));\n    float size = length(side);\n    side = size > 0.0 ? side / size : vec3(0.0);\n    float plane = dot(side, uwuClientRel);\n    if (away < you - 1.0 && (away < u_UwuClientNear.x * u_UwuClientWindow.z\n            || away < u_UwuClientNear.z * (1.0 - smoothstep(0.0, u_UwuClientNear.w, abs(plane))))) {\n        return true;\n    }\n    // where the line of sight passes closest to the upright line through your body\n    vec3 sight = uwuClientRel / away;\n    float along = dot(sight, body);\n    float up = clamp((along * sight.y - body.y) / max(1.0 - sight.y * sight.y, 1.0e-3), -u_UwuClientBody.w, u_UwuClientBody.w);\n    float at = along + up * sight.y;\n    float apart = at > 0.0 && away < at - u_UwuClientWindow.w ? length(body + vec3(0.0, up, 0.0) - sight * at) : 1.0e6;\n    if (apart < u_UwuClientWindow.x) {\n        return true;\n    }\n    bool near = away < min(u_UwuClientNear.y, you - 1.0);\n    if (apart > u_UwuClientWindow.y && !near) {\n        return false;\n    }\n    // the open block this face looks out into: which place is it in?\n    side *= plane > 0.0 ? -0.06 : 0.06;\n    ivec3 block = ivec3(mod(floor(uwuClientRel + side + u_UwuClientSpaceAt), float(%1$d)));\n    vec2 place = texelFetch(u_UwuClientSpace, ivec2(block.x + block.z * %1$d, block.y), 0).rg;\n    float open = max(place.g, place.r * u_UwuClientWindow.z);\n    return apart < mix(u_UwuClientWindow.x, u_UwuClientWindow.y, open) || near && away < u_UwuClientNear.y * open;\n}\n\n"
      .formatted(48);
   private static final Map<Object, Object> PROGRAMS = new HashMap<>();
   private static WeakReference<Object> renderer = new WeakReference<>(null);
   private static boolean building;
   private static boolean vertexDone;
   private static boolean fragmentDone;
   private static boolean failed;
   private static boolean ours;
   private static boolean bound;
   private static class_243 eye = class_243.field_1353;
   private static double bodyX;
   private static double bodyY;
   private static double bodyZ;
   private static double bodyHalf;
   private static double wide;
   private static double near;
   private static double apart;
   private static double pass;
   private static boolean set;
   static boolean plain;
   private static boolean smartCull;
   private static boolean culledWithout;
   private static boolean entityCulling;

   private k() {
   }

   public static boolean available() {
      return !failed && !PROGRAMS.isEmpty() && !B0.m39();
   }

   private static boolean on() {
      return set && y.FREELOOK.passesWalls() && available();
   }

   public static Object program(Object var0, Object var1) {
      ours = false;
      e var2 = y.FREELOOK;
      if (!failed && var2.through() && (var2.enabled() || var2.active())) {
         if (renderer.get() != var0) {
            PROGRAMS.values().forEach(k::delete);
            PROGRAMS.clear();
            renderer = new WeakReference<>(var0);
         }

         Object var3 = PROGRAMS.get(var1);
         if (var3 == null) {
            var3 = build(var0, var1);
            if (var3 == null) {
               failed = true;
               return null;
            }

            PROGRAMS.put(var1, var3);
         }

         ours = on() && !plain;
         return ours ? var3 : null;
      } else {
         return null;
      }
   }

   private static Object build(Object var0, Object var1) {
      building = true;
      fragmentDone = false;
      vertexDone = false;
      Object var2 = null;

      label118: {
         Object var15;
         try {
            Method var3 = null;

            for (Class var14 = var0.getClass(); var14 != null && var3 == null; var14 = var14.getSuperclass()) {
               for (Method var8 : var14.getDeclaredMethods()) {
                  if (var8.getName().equals("createShader") && var8.getParameterCount() == 2 && var8.getParameterTypes()[0] == String.class) {
                     var3 = var8;
                     break;
                  }
               }
            }

            if (var3 == null) {
               throw new NoSuchMethodException("ShaderChunkRenderer.createShader");
            }

            var3.setAccessible(true);
            var2 = var3.invoke(var0, "blocks/block_layer_opaque", var1);
            if (!vertexDone || !fragmentDone) {
               qo.LOGGER.warn("Freelook: Sodium's chunk shader is not the one Through walls knows; it keeps to the first wall");
               break label118;
            }

            var15 = var2;
         } catch (LinkageError | RuntimeException | ReflectiveOperationException var12) {
            qo.LOGGER
               .warn(
                  "Freelook could not make its chunk shader; Through walls keeps to the first wall",
                  (Throwable)(var12 instanceof InvocationTargetException var4 ? var4.getCause() : var12)
               );
            break label118;
         } finally {
            building = false;
         }

         return var15;
      }

      delete(var2);
      return null;
   }

   private static void delete(Object var0) {
      if (var0 != null) {
         try {
            var0.getClass().getMethod("delete").invoke(var0);
         } catch (RuntimeException | ReflectiveOperationException var2) {
            qo.LOGGER.debug("Freelook could not delete a chunk shader", var2);
         }
      }
   }

   public static String patch(String var0) {
      if (!building || var0 == null) {
         return null;
      } else if (var0.contains("fragColor = _linearFog(color, v_FragDistance, u_FogColor, u_EnvironmentFog, u_RenderFog, fadeFactor);")
         && var0.contains("void main() {")) {
         fragmentDone = true;
         int var2 = var0.indexOf("void main() {");
         return var0.substring(0, var2)
            + TEST
            + var0.substring(var2)
               .replace(
                  "fragColor = _linearFog(color, v_FragDistance, u_FogColor, u_EnvironmentFog, u_RenderFog, fadeFactor);",
                  "if (uwuClientCovers()) {\n        discard;\n    }\n    fragColor = _linearFog(color, v_FragDistance, u_FogColor, u_EnvironmentFog, u_RenderFog, fadeFactor);"
               );
      } else {
         int var1 = var0.indexOf("void main()");
         if (var0.contains("gl_Position = u_ProjectionMatrix * u_ModelViewMatrix * vec4(position, 1.0);") && var1 >= 0) {
            vertexDone = true;
            return var0.substring(0, var1)
               + "out vec3 uwuClientRel;\n\n"
               + var0.substring(var1)
                  .replace(
                     "gl_Position = u_ProjectionMatrix * u_ModelViewMatrix * vec4(position, 1.0);",
                     "gl_Position = u_ProjectionMatrix * u_ModelViewMatrix * vec4(position, 1.0);\n    uwuClientRel = position;"
                  );
         } else {
            return null;
         }
      }
   }

   public static void begin() {
      if (ours) {
         int var0 = GL11.glGetInteger(35725);
         int var1 = var0 == 0 ? -1 : GL20.glGetUniformLocation(var0, "u_UwuClientBody");
         if (var1 >= 0) {
            GL20.glUniform4f(var1, (float)bodyX, (float)bodyY, (float)bodyZ, (float)bodyHalf);
            GL20.glUniform4f(GL20.glGetUniformLocation(var0, "u_UwuClientWindow"), 0.6F, (float)wide, y.FREELOOK.behind(), 0.5F);
            GL20.glUniform4f(GL20.glGetUniformLocation(var0, "u_UwuClientNear"), (float)near, (float)apart, (float)pass, 0.25F);
            byte var2 = 48;
            GL20.glUniform3f(
               GL20.glGetUniformLocation(var0, "u_UwuClientSpaceAt"),
               (float)(class_3532.method_15367(eye.field_1352, var2) + var2),
               (float)(class_3532.method_15367(eye.field_1351, var2) + var2),
               (float)(class_3532.method_15367(eye.field_1350, var2) + var2)
            );
            GL20.glUniform1i(GL20.glGetUniformLocation(var0, "u_UwuClientSpace"), 7);
            o.bind();
            bound = true;
         }
      }
   }

   public static void end() {
      if (bound) {
         bound = false;
         o.unbind();
      }
   }

   static void frame(class_1297 var0, class_243 var1, class_243 var2, double var3, double var5) {
      class_310 var7 = class_310.method_1551();
      if (var7.field_1687 != null) {
         double var8 = var1.field_1351 - var0.method_5751();
         double var10 = var0.method_17682();
         double var12 = var8 + 0.6;
         double var14 = var8 + var10 - 0.35;
         if (var12 > var14) {
            var12 = var14 = var8 + var10 * 0.5;
         }

         eye = var2;
         bodyX = var1.field_1352 - var2.field_1352;
         bodyY = (var12 + var14) * 0.5 - var2.field_1351;
         bodyZ = var1.field_1350 - var2.field_1350;
         bodyHalf = (var14 - var12) * 0.5;
         wide = class_3532.method_15350(var3 * 0.42, 1.2, 5.0);
         near = Math.min(var3 * 0.3, 3.5);
         apart = Math.min(var3 * 0.55, 6.5);
         pass = var3 * 0.42;
         o.update(var7.field_1687, var1.field_1352, var8, var1.field_1350, var10, var5);
         set = true;
      }
   }

   static void off() {
      if (set) {
         set = false;
         o.forget();
      }
   }

   public static boolean hides(class_238 var0) {
      return on()
         && covers(
            (var0.field_1323 + var0.field_1320) * 0.5 - eye.field_1352,
            (var0.field_1322 + var0.field_1325) * 0.5 - eye.field_1351,
            (var0.field_1321 + var0.field_1324) * 0.5 - eye.field_1350,
            var0.method_995() * 0.5
         );
   }

   public static boolean hides(class_2338 var0) {
      return on()
         && covers(var0.method_10263() + 0.5 - eye.field_1352, var0.method_10264() + 0.5 - eye.field_1351, var0.method_10260() + 0.5 - eye.field_1350, 0.5);
   }

   public static boolean hides(double var0, double var2, double var4, double var6) {
      return on() && covers(var0, var2, var4, var6);
   }

   private static boolean covers(double var0, double var2, double var4, double var6) {
      double var8 = Math.sqrt(var0 * var0 + var2 * var2 + var4 * var4);
      if (var8 < Math.max(0.001, near * y.FREELOOK.behind())) {
         return true;
      } else {
         double var10 = var0 / var8;
         double var12 = var2 / var8;
         double var14 = var4 / var8;
         double var16 = var10 * bodyX + var12 * bodyY + var14 * bodyZ;
         double var18 = class_3532.method_15350((var16 * var12 - bodyY) / Math.max(1.0 - var12 * var12, 0.001), -bodyHalf, bodyHalf);
         double var20 = var16 + var18 * var12;
         if (!(var20 <= 0.0) && !(var8 > var20 - 0.5 - var6)) {
            double var22 = bodyX - var10 * var20;
            double var24 = bodyY + var18 - var12 * var20;
            double var26 = bodyZ - var14 * var20;
            double var28 = Math.sqrt(var22 * var22 + var24 * var24 + var26 * var26);
            if (var28 > wide && var8 > apart) {
               return false;
            } else {
               int var30 = class_3532.method_15357(var0 + eye.field_1352);
               int var31 = class_3532.method_15357(var2 + eye.field_1351);
               int var32 = class_3532.method_15357(var4 + eye.field_1350);
               double var33 = Math.max(o.closed(var30, var31, var32), o.around(var30, var31, var32) * y.FREELOOK.behind());
               return var33 > 0.02 && (var28 < class_3532.method_16436(var33, 0.6, wide) || var8 < apart * var33);
            }
         } else {
            return false;
         }
      }
   }

   public static void cullBefore() {
      culledWithout = false;
      if (y.FREELOOK.seesThrough()) {
         class_310 var0 = class_310.method_1551();
         smartCull = var0.field_1730;
         var0.field_1730 = false;
         culledWithout = true;
      }
   }

   public static void cullAfter() {
      if (culledWithout) {
         class_310.method_1551().field_1730 = smartCull;
         culledWithout = false;
      }
   }

   static void hookEntityCulling() {
      if (!entityCulling) {
         if (!FabricLoader.getInstance().isModLoaded("entityculling")) {
            entityCulling = true;
         } else {
            try {
               Class var0 = Class.forName("dev.tr7zw.entityculling.EntityCullingModBase");
               Object var1 = var0.getField("instance").get(null);
               if (var1 == null) {
                  return;
               }

               Function var2 = var0x -> y.FREELOOK.passesWalls();
               var0.getMethod("addDynamicEntityWhitelist", Function.class).invoke(var1, var2);
               var0.getMethod("addDynamicBlockEntityWhitelist", Function.class).invoke(var1, var2);
               qo.LOGGER.info("Freelook: EntityCulling lets everything through while Through walls is out");
            } catch (LinkageError | RuntimeException | ReflectiveOperationException var3) {
               qo.LOGGER.warn("Freelook could not reach EntityCulling; you may disappear behind walls", var3);
            }

            entityCulling = true;
         }
      }
   }
}
