package dev.uwuclient.oz;

import dev.uwuclient.qo;
import dev.uwuclient.er.v;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1605;
import dev.uwuclient.oq.g;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_628;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class s {
   private static final class_2960 WHITE = qo.id("textures/knife/white.png");
   private static final class_1921 SOLID = class_12249.method_75994(WHITE);
   private static final class_1921 GLOW = class_12249.method_76014(WHITE);
   private static final class_1921 CAT_HEART_GLOW = class_12249.method_75984(WHITE, false);
   private static final float PI = (float) Math.PI;
   private static final float HALF_PI = (float) (Math.PI / 2);
   private static final float TAU = (float) (Math.PI * 2);
   private static final int GOLD = -14275;
   private static final int GOLD_LIGHT = -8054;
   private static final int GOLD_DARK = -3569134;
   private static final int CHROME = -2235670;
   private static final int CHROME_DARK = -7366490;
   private static final int TYRE = -15263972;
   private static final int CREAM = -528156;
   private static final int BILL = -8793446;
   private static final int BILL_LIGHT = -4001585;
   private static final int BILL_DARK = -12147346;
   private static final int PAPER = -1641500;
   private static final int PAPER_LINE = -4203325;
   private static final int UP = -10755174;
   private static final int DOWN = -38015;
   private static final String[] SIGN_BITCOIN = new String[]{
      "...#.#...", "...#.#...", ".######..", "...#...#.", "...#...#.", "...####..", "...#....#", "...#....#", ".#######.", "...#.#...", "...#.#..."
   };
   private static final String[] SIGN_ETHER = new String[]{"..#..", ".###.", "#####", ".....", "#####", ".###.", "..#.."};
   private static final String[] SIGN_LITE = new String[]{".#...", ".#...", ".#.#.", ".##..", "##...", ".#...", ".####"};
   private static final String[] SIGN_UWUCLIENT = new String[]{"####.", "#...#", "#...#", "####.", "#....", "#....", "#...."};
   private static final String[] SIGN_DOLLAR = new String[]{"..#..", ".####", "#.#..", ".###.", "..#.#", "####.", "..#.."};
   private static final s.m BITCOIN = new s.m(-552166, -4035323, -1, SIGN_BITCOIN);
   private static final s.m ETHER = new s.m(-9206292, -11970376, -1, SIGN_ETHER);
   private static final s.m LITE = new s.m(-3288358, -7432541, -12169116, SIGN_LITE);
   private static final s.m SOLANA = new s.m(-15264214, -10268533, -15404651, null);
   private static final s.m GOLDEN = new s.m(-14275, -3569134, -7710208, SIGN_BITCOIN);
   private static final s.m MEDAL = new s.m(-14275, -3569134, -1823, SIGN_DOLLAR);
   private static final int[] SOLANA_DARK = new int[]{-14104625, -10515715, -6732289};
   private static final int[] SOLANA_LIGHT = new int[]{-15404651, -13052955, -8822529};
   private static final float[] CANDLES = new float[]{0.1F, 0.07F, -0.05F, 0.12F, 0.06F, -0.08F, 0.13F, 0.09F, -0.04F, 0.14F, 0.1F, 0.16F};
   private static final int BILLS = 28;
   private static final int[] billCycle = new int[28];
   private static final boolean[] billShown = new boolean[28];
   private static float burstStart = Float.NaN;
   private static float rocketStart = Float.NaN;
   private static float lastAmount;
   private static float lastRocket;
   private static final s.j[] PENS = new s.j[]{new s.j(), new s.j(), new s.j(), new s.j()};
   private static int pen;
   private static final Matrix4f HAND = new Matrix4f();
   private static final Matrix4f PROP = new Matrix4f();
   private static final Vector3f TIP = new Vector3f();
   private static final Vector3f RIGHT_PAW = new Vector3f();
   private static final Vector3f LEFT_PAW = new Vector3f();
   private static final Vector3f HEART_TIP = new Vector3f();
   private static final Vector3f FINGER_DIRECTION = new Vector3f();
   private static final Quaternionf FINGER_ROTATION = new Quaternionf();
   private static final float FIRST_FINGER_HEART = 4.9333334F;
   private static final float SECOND_FINGER_HEART = 9.733334F;
   private static final String[] CAT_HEART = new String[]{".##.##.", "#######", "#######", ".#####.", "..###..", "...#..."};
   private static final class_1799 PICKAXE = new class_1799(class_1802.field_8377);

   private s() {
   }

   static void started(h var0) {
      for (int var1 = 0; var1 < 28; var1++) {
         billCycle[var1] = 0;
         billShown[var1] = false;
      }

      burstStart = Float.NaN;
      rocketStart = Float.NaN;
      lastAmount = 1.0F;
      lastRocket = 0.0F;
   }

   static class_1799 held(e.z var0) {
      if (var0.emote != null && e.module().props.enabled()) {
         String var1 = var0.emote.prop;
         byte var2 = -1;
         switch (var1.hashCode()) {
            case -578028723:
               if (var1.equals("pickaxe")) {
                  var2 = 0;
               }
            default:
               return switch (var2) {
                  case 0 -> PICKAXE;
                  default -> null;
               };
         }
      } else {
         return null;
      }
   }

   static void submit(class_4587 var0, class_11659 var1, int var2, int var3, class_591 var4, e.z var5) {
      h var6 = var5.emote;
      if (var6 != null && !var6.prop.isEmpty() && e.module().props.enabled()) {
         float var7 = grow(var5.weight);
         float var8 = var5.time;
         float[] var9 = var5.extras;
         if (var6.prop.startsWith("larp_")) {
            submitLarp(var0, var1, var2, var3, var4, var6, var7, var8, var9);
         } else {
            s.j var10 = PENS[pen = (pen + 1) % PENS.length].reset();
            String var11 = var6.prop;
            switch (var11) {
               case "car":
                  car(var10, var7, var9[0], var9[1]);
                  break;
               case "coin":
                  coin(var10, var4, var7, var8, var9[0], var9[1]);
                  break;
               case "coins":
                  coins(var10, var7, var8, var9[0]);
                  break;
               case "diamond":
                  diamond(var10, var4, var7, var8, var9[0]);
                  break;
               case "rain":
                  rain(var10, var4, var7, var8, var9[0]);
                  break;
               case "count":
                  count(var10, var4, var7, var8, var9[0]);
                  break;
               case "fan":
                  fan(var10, var4, var7, var8, var9[0]);
                  break;
               case "phone":
                  phone(var10, var4, var7);
                  break;
               case "watch":
                  watch(var10, var4, var7, var8, var9[0]);
                  break;
               case "chain":
                  chain(var10, var4, var7, var8, var9[0]);
                  break;
               case "laptop":
                  laptop(var10, var7, var8, var9[0], var9[1]);
                  break;
               case "camera":
                  camera(var10, var4, var7, var9[0]);
                  break;
               case "flashlight":
                  flashlight(var10, var4, var7, var9[0], var9[1], var9[2]);
                  break;
               case "star_pendant":
                  starPendant(var10, var4, var7, var8, var9[0]);
                  break;
               case "tumbler":
                  tumbler(var10, var4, var7, var9[0]);
                  break;
               case "tape_player":
                  tapePlayer(var10, var4, var7, var8, var9[0]);
                  break;
               case "car_key":
                  carKey(var10, var4, var7, var9[0]);
                  break;
               case "balalaika":
                  balalaika(var10, var4, var7);
                  break;
               case "cat_paws":
                  catPaws(var10, var4, var7, var8, var9);
            }

            if (var10.solid.count > 0) {
               var1.method_73483(var0, SOLID, (var3x, var4x) -> var10.solid.emit(var3x, var4x, var2, var3));
            }

            if (var10.glow.count > 0) {
               class_1921 var13 = var6.prop.equals("cat_paws") ? CAT_HEART_GLOW : GLOW;
               var1.method_73529(1).method_73483(var0, var13, (var1x, var2x) -> var10.glow.emit(var1x, var2x, 15728880, class_4608.field_21444));
            }
         }
      }
   }

   private static void submitLarp(class_4587 var0, class_11659 var1, int var2, int var3, class_591 var4, h var5, float var6, float var7, float[] var8) {
      PROP.identity();
      String var11 = var5.prop;
      d var9;
      float var10;
      switch (var11) {
         case "larp_car":
            var9 = d.CAR;
            PROP.translate(28.0F, 24.0F, -10.0F).rotateY(-0.45F);
            var10 = 65.0F;
            break;
         case "larp_watch":
            var9 = d.WATCH;
            class_630 var26 = var4.field_3401;
            List var28 = ((M1605)(Object)var26).uwuclient$cubes();
            if (var28.isEmpty()) {
               return;
            }

            class_628 var29 = (class_628)var28.get(0);
            part(PROP, var4.method_63512());
            part(PROP, var26);
            forearm(PROP, var26, var28);
            PROP.translate((var29.field_3645 + var29.field_3648) / 2.0F, var29.field_3647 - 2.6F, (var29.field_3643 + var29.field_3646) / 2.0F)
               .rotateZ((float) (-Math.PI / 2));
            var10 = 5.2F;
            break;
         case "larp_cash":
            var9 = d.CASH;
            Vector3f var25 = tip(var4, true);
            part(PROP, var4.method_63512());
            PROP.translate(var25.x, var25.y - 1.1F, var25.z - 1.0F).rotateY(-0.37F).rotateX(0.34F + 0.19F * (float)Math.sin(var7 * 10.0F));
            var10 = 5.5F;
            break;
         case "larp_bitcoin":
            var9 = d.BITCOIN;
            Vector3f var24 = tip(var4, true);
            part(PROP, var4.method_63512());
            PROP.translate(var24.x, var24.y - 2.4F, var24.z - 0.5F).rotateY(var7 * 4.2F);
            var10 = 4.5F;
            break;
         case "larp_laptop":
            var9 = d.LAPTOP;
            Vector3f var23 = tip(var4, false);
            part(PROP, var4.method_63512());
            float var27 = smooth(var8[0]);
            PROP.translate(var23.x - 3.2F, var23.y - 0.2F - 1.3F * var27, var23.z - 2.1F).rotateY(lerp(0.18F, 2.9415927F, var27));
            var10 = 10.5F;
            break;
         case "larp_dice":
            float var13 = Math.max(0.0F, Math.min(1.0F, var8[0]));
            float var14 = var5.songSeconds > 0.0F ? smooth(var8[1]) : 1.0F;
            float var15 = 2.1F * var6 * var14;
            if (var15 < 0.01F) {
               return;
            }

            Vector3f var16 = tip(var4, true);

            for (byte var17 = -1; var17 <= 1; var17 += 2) {
               float var18 = lerp(var16.x + var17 * 0.95F, var17 * 3.7F, var13);
               float var19 = lerp(var16.y, 24.0F - var15 / 2.0F, var13) - 7.5F * var13 * (1.0F - var13) * 4.0F;
               float var20 = lerp(var16.z - 1.0F, -17.0F - var17 * 2.3F, var13);
               float var21 = var13 * (float) (Math.PI * 2) * (var17 > 0 ? 2 : 3);
               PROP.identity();
               if (var13 < 1.0F) {
                  part(PROP, var4.method_63512());
               }

               PROP.translate(var18, var19, var20)
                  .rotateY(var17 * 0.38F)
                  .rotateX(var21 - var13 * (float) (Math.PI / 2))
                  .rotateZ(var17 * var21)
                  .scale(var15, -var15, var15);
               d.DICE.submit(var0, var1, PROP, var2, var3);
            }

            return;
         default:
            return;
      }

      float var22 = var10 * var6;
      PROP.scale(var22, -var22, var22);
      var9.submit(var0, var1, PROP, var2, var3);
   }

   private static float grow(float var0) {
      float var1 = Math.max(0.0F, Math.min(1.0F, var0)) - 1.0F;
      return Math.max(0.001F, 1.0F + 2.4F * var1 * var1 * var1 + 1.4F * var1 * var1);
   }

   private static s.j rightGrip(s.j var0, class_591 var1, float var2) {
      Vector3f var3 = tip(var1, true);
      return var0.push().part(var1.method_63512()).move(var3.x, var3.y, var3.z).ry(var1.field_3391.field_3675).scale(var2, var2, var2);
   }

   private static void camera(s.j var0, class_591 var1, float var2, float var3) {
      rightGrip(var0, var1, var2).move(2.42F, -0.75F, -1.35F);
      var0.box(-2.85F, -1.65F, -1.05F, 2.85F, 1.7F, 1.03F, -14671061);
      var0.box(-2.89F, -1.81F, -1.12F, 2.89F, -1.24F, 1.09F, -7366490);
      var0.box(-0.88F, -2.32F, -0.62F, 0.88F, -1.8F, 0.67F, -14407627);
      var0.box(-2.43F, -1.99F, -0.45F, -1.62F, -1.8F, 0.35F, -2235670);
      var0.box(-1.72F, -1.12F, 1.03F, 2.12F, 1.22F, 1.12F, -12497564);
      var0.roundWall(1.4F, -2.7F, 1.52F, -1.05F, 24, -13223096);
      var0.tube(1.4F, -2.82F, -2.58F, 24, -7366490);
      var0.at(0.0F, 0.0F, -2.82F).disc(1.4F, -1.0F, 24, -15525334);
      var0.at(0.0F, 0.0F, -2.84F).disc(1.06F, -1.0F, 24, -11372376);
      var0.at(0.18F, 0.12F, -2.86F).disc(0.56F, -1.0F, 16, -14407086);
      var0.at(0.0F, 0.0F, 0.0F).box(1.42F, -1.58F, -1.17F, 2.47F, -0.8F, -1.04F, -528156);
      if (var3 > 0.02F) {
         var0.shine().push().move(1.94F, -1.19F, -1.24F).star(5.2F * var3, -2348).pop().matte();
      }

      var0.pop();
   }

   private static void flashlight(s.j var0, class_591 var1, float var2, float var3, float var4, float var5) {
      rightGrip(var0, var1, var2).move(0.0F, -0.9F, -0.55F).ry(var3).rx(var4);
      var0.tube(0.86F, -2.65F, 1.68F, 16, -13616573);
      var0.at(0.0F, 0.0F, 1.68F).disc(0.86F, 1.0F, 16, -14340038);
      var0.at(0.0F, 0.0F, 0.0F).tube(0.92F, 1.23F, 1.59F, 16, -7366490);
      var0.roundWall(1.27F, -3.4F, 0.86F, -2.04F, 16, -12497318);
      var0.tube(1.3F, -3.64F, -3.34F, 16, -7366490);
      var0.at(0.0F, 0.0F, -3.64F).disc(1.3F, -1.0F, 16, -14077122);
      var0.at(0.0F, 0.0F, -3.66F).disc(1.06F, -1.0F, 16, -9004625);
      if (var5 > 0.02F) {
         var0.shine().at(0.0F, 0.0F, -3.68F).disc(1.03F * var5, -1.0F, 16, -1836801);
         var0.at(0.0F, 0.0F, -3.7F).disc(0.48F * var5, -1.0F, 16, -1).matte();
      }

      var0.pop();
   }

   private static void starPendant(s.j var0, class_591 var1, float var2, float var3, float var4) {
      rightGrip(var0, var1, var2).move(0.0F, 0.35F, -1.2F).rz(0.18F * (float)Math.sin(var3 * 3.0F));
      var0.box(-0.21F, -0.16F, -0.2F, 0.21F, 1.02F, 0.2F, -2235670);
      var0.move(0.0F, 3.05F, -0.18F).ry(0.45F * (float)Math.sin(var3 * 2.5F));

      for (int var5 = 0; var5 < 10; var5++) {
         float var6 = var5 * (float) (Math.PI * 2) / 10.0F - (float) (Math.PI / 2);
         float var7 = var6 + (float) (Math.PI / 5);
         float var8 = var5 % 2 == 0 ? 2.25F : 1.02F;
         float var9 = var5 % 2 == 0 ? 1.02F : 2.25F;
         float var10 = var8 * (float)Math.cos(var6);
         float var11 = var8 * (float)Math.sin(var6);
         float var12 = var9 * (float)Math.cos(var7);
         float var13 = var9 * (float)Math.sin(var7);
         var0.facet(0.0F, 0.0F, -0.6F, var10, var11, 0.0F, var12, var13, 0.0F, 0.0F, 0.0F, -0.6F, var5 % 2 == 0 ? -3540993 : -8599830);
         var0.facet(0.0F, 0.0F, 0.46F, var12, var13, 0.0F, var10, var11, 0.0F, 0.0F, 0.0F, 0.46F, -8217377);
      }

      if (var4 > 0.02F) {
         var0.shine().move(-0.8F, -0.8F, -0.72F).rz(var3 * 1.1F).star(3.2F * var4, -1705473).matte();
      }

      var0.pop();
   }

   private static void tumbler(s.j var0, class_591 var1, float var2, float var3) {
      rightGrip(var0, var1, var2).move(0.0F, -0.7F, -1.3F).rx((float) (Math.PI / 2) - var3);
      var0.roundWall(1.49F, -1.42F, 1.92F, 1.67F, 16, -13417654);
      var0.tube(1.54F, -1.52F, -1.2F, 16, -10193020);
      var0.at(0.0F, 0.0F, -1.52F).disc(1.54F, -1.0F, 16, -12890792);
      var0.at(0.0F, 0.0F, 0.0F).tube(1.93F, 1.52F, 1.71F, 16, -8054);
      var0.at(0.0F, 0.0F, 1.71F).disc(1.93F, 1.0F, 16, -14275);
      var0.at(0.0F, 0.0F, 1.73F).disc(1.74F, 1.0F, 16, -4164047);
      var0.at(0.0F, 0.0F, 0.0F).box(-1.11F, -0.59F, 1.68F, -0.22F, 0.32F, 2.04F, -6471);
      var0.box(0.37F, 0.04F, 1.68F, 1.24F, 0.9F, 2.02F, -405083);
      var0.pop();
   }

   private static void tapePlayer(s.j var0, class_591 var1, float var2, float var3, float var4) {
      rightGrip(var0, var1, var2).move(1.64F, -0.78F, -1.06F).rx(-0.15F);
      var0.box(-2.42F, -1.72F, -0.9F, 2.42F, 1.71F, 0.95F, -12695711);
      var0.box(-2.25F, -1.6F, -0.98F, 2.25F, 1.62F, -0.89F, -7366490);
      var0.box(-2.05F, -0.98F, -1.02F, 2.05F, 1.34F, -0.97F, -14539470);
      var0.box(-1.97F, -0.77F, -1.04F, 1.97F, 0.58F, -1.02F, -4682648);

      for (byte var5 = -1; var5 <= 1; var5 += 2) {
         var0.push().move(var5 * 1.07F, -0.11F, -1.07F);
         var0.disc(0.49F, -1.0F, 16, -13094593);
         var0.rz(var5 * var3 * 12.0F * var4);
         var0.at(0.0F, 0.0F, -0.025F).plate(-0.35F, -0.12F, 0.35F, 0.12F, -1.0F, -528156);
         var0.pop();
      }

      var0.box(0.44F, -1.94F + 0.19F * var4, -0.63F, 1.26F, -1.7F, 0.44F, -2235670);
      var0.box(1.39F, -1.93F, -0.63F, 2.05F, -1.7F, 0.44F, -13880249);
      if (var4 > 0.02F) {
         var0.shine().at(1.59F, -1.24F, -1.01F).plate(-0.21F, -0.11F, 0.21F, 0.11F, -1.0F, -24466).matte();
      }

      var0.pop();
   }

   private static void carKey(s.j var0, class_591 var1, float var2, float var3) {
      rightGrip(var0, var1, var2).move(0.0F, -0.68F, -1.14F).rx(-0.32F).rz(-0.22F + 0.12F * var3);
      var0.box(-0.98F, -1.3F, -0.5F, 0.98F, 1.18F, 0.5F, -7366490);
      var0.box(-0.83F, -1.16F, -0.61F, 0.83F, 1.03F, 0.6F, -14407629);
      var0.box(-0.48F, -0.14F, -0.66F + 0.04F * var3, 0.48F, 0.34F, -0.6F, -10194042);
      var0.box(-0.48F, 0.48F, -0.66F, 0.48F, 0.79F, -0.6F, -10194042);
      var0.box(-0.35F, -2.55F, -0.24F, 0.2F, -1.18F, 0.24F, -2235670);
      var0.box(0.2F, -2.53F, -0.24F, 0.48F, -2.25F, 0.24F, -2235670);
      var0.box(0.2F, -2.07F, -0.24F, 0.39F, -1.82F, 0.24F, -2235670);
      if (var3 > 0.02F) {
         var0.shine().at(0.0F, -0.78F, -0.62F).disc(0.27F, -1.0F, 8, -32149);
         var0.at(0.0F, 0.0F, 0.0F).move(0.0F, -0.78F, -0.64F).star(1.7F * var3, -21382).matte();
      }

      var0.pop();
   }

   private static void car(s.j var0, float var1, float var2, float var3) {
      int var4 = 0xFF000000 | B0.m49();
      int var5 = v.shade(var4, -0.3F);
      var0.push().move(0.0F, 24.0F, 21.0F).scale(var1, -var1, var1).move(0.0F, 0.0F, -21.0F);

      for (int var6 = 0; var6 < 2; var6++) {
         float var7 = var6 == 0 ? 5.0F : 37.0F;
         float var8 = Math.max(0.0F, (var6 == 0 ? var2 : var3) - 2.4F) * 0.85F;

         for (byte var9 = -1; var9 <= 1; var9 += 2) {
            var0.push().move(var9 * 11.7F, 4.4F + var8, var7).ry(var9 * (float) (Math.PI / 2));
            var0.roundWall(4.1F, -1.9F, 4.4F, -1.45F, 24, -15263972);
            var0.tube(4.4F, -1.45F, 1.45F, 24, -15263972);
            var0.roundWall(4.4F, 1.45F, 4.1F, 1.9F, 24, -15263972);
            var0.at(0.0F, 0.0F, -1.9F).disc(4.1F, -1.0F, 24, -15263972);
            var0.at(0.0F, 0.0F, 1.9F).disc(4.1F, 1.0F, 24, -15263972);
            var0.at(0.0F, 0.0F, 1.96F).disc(3.55F, 1.0F, 24, -528156);
            var0.at(0.0F, 0.0F, 2.02F).disc(2.65F, 1.0F, 24, -2235670);
            var0.at(0.0F, 0.0F, 2.08F).disc(2.3F, 1.0F, 24, -7366490);
            var0.at(0.0F, 0.0F, 0.0F);

            for (int var10 = 0; var10 < 10; var10++) {
               var0.push().rz(var10 * (float) (Math.PI * 2) / 10.0F).at(0.0F, 0.0F, 2.12F).plate(-0.09F, 0.6F, 0.09F, 2.32F, 1.0F, -2235670).pop();
            }

            var0.at(0.0F, 0.0F, 2.16F).disc(0.88F, 1.0F, 16, -2235670);
            var0.at(0.0F, 0.0F, 2.2F).disc(0.43F, 1.0F, 12, var5);
            var0.at(0.0F, 0.0F, 0.0F);
            var0.pop();
         }
      }

      var0.push().move(0.0F, (var2 + var3) / 2.0F, 0.0F).move(0.0F, 6.0F, 21.0F).rx((float)Math.atan2(var2 - var3, 32.0)).move(0.0F, -6.0F, -21.0F);
      var0.box(-12.5F, 3.2F, -3.0F, 12.5F, 9.6F, 45.0F, var4);
      var0.box(-12.72F, 6.1F, -2.4F, 12.72F, 6.75F, 44.4F, -2235670);
      var0.box(-12.6F, 3.0F, 0.0F, 12.6F, 4.2F, 42.0F, var5);
      var0.frustum(12.5F, -3.0F, 45.0F, 9.6F, 11.6F, -2.5F, 44.6F, 12.9F, var4);
      var0.box(-12.2F, 12.6F, 14.2F, 12.2F, 12.95F, 34.6F, -2235670);
      int var16 = -15065558;
      var0.frustum(11.2F, 14.6F, 34.2F, 12.9F, 10.4F, 18.8F, 31.0F, 18.3F, var16);
      var0.frustum(11.3F, 23.9F, 25.3F, 12.9F, 10.5F, 24.2F, 25.2F, 18.3F, var4);

      for (byte var17 = -1; var17 <= 1; var17 += 2) {
         for (byte var19 = -1; var19 <= 1; var19 += 2) {
            float var24 = var19 < 0 ? 14.51F : 34.29F;
            float var28 = var19 < 0 ? 18.71F : 31.09F;
            var0.quad(
               var17 * 10.4F,
               12.9F,
               var24,
               var17 * 11.3F,
               12.9F,
               var24,
               var17 * 10.5F,
               18.3F,
               var28,
               var17 * 9.65F,
               18.3F,
               var28,
               0.0F,
               0.55F,
               var19 * 0.83F,
               var4,
               -7366490,
               -2235670,
               var4
            );
         }
      }

      var0.box(-10.7F, 18.3F, 18.4F, 10.7F, 18.65F, 31.4F, -2235670);
      var0.frustum(10.7F, 18.35F, 31.5F, 18.65F, 9.85F, 19.0F, 30.85F, 19.5F, -528156);
      int var18 = -13550254;
      var0.quad(-9.7F, 13.55F, 15.03F, 9.7F, 13.55F, 15.03F, 9.35F, 14.25F, 15.58F, -9.35F, 14.25F, 15.58F, 0.0F, 0.62F, -0.78F, var16, var18, var18, var16);
      var0.box(-0.24F, 12.9F, -1.9F, 0.24F, 13.06F, 13.9F, v.shade(var4, 0.26F));
      var0.box(-13.0F, 3.6F, -4.6F, 13.0F, 5.8F, -3.0F, -2235670);
      var0.box(-7.2F, 6.3F, -3.3F, 7.2F, 9.3F, -3.0F, -14671060);

      for (int var20 = 0; var20 < 4; var20++) {
         var0.box(-7.2F, 6.55F + var20 * 0.72F, -3.45F, 7.2F, 6.8F + var20 * 0.72F, -3.3F, -2235670);
      }

      var0.box(-3.0F, 3.9F, -4.75F, 3.0F, 5.5F, -4.6F, -528156);
      var0.box(-13.0F, 3.6F, 45.0F, 13.0F, 5.8F, 46.6F, -2235670);

      for (byte var21 = -1; var21 <= 1; var21 += 2) {
         float var25 = var21 * 12.55F;
         var0.box(Math.min(var25, var25 + var21 * 0.5F), 10.25F, 21.3F, Math.max(var25, var25 + var21 * 0.5F), 10.65F, 24.7F, -2235670);
         var0.box(Math.min(var25, var25 + var21 * 1.85F), 13.25F, 15.8F, Math.max(var25, var25 + var21 * 1.85F), 14.2F, 17.4F, var5);
         var0.box(Math.min(var25, var25 + var21 * 1.82F), 13.4F, 17.42F, Math.max(var25, var25 + var21 * 1.82F), 14.02F, 17.49F, -2235670);
         var0.box(var21 * 9.6F - 2.45F, 6.7F, 45.0F, var21 * 9.6F + 2.45F, 8.9F, 45.38F, -2235670);

         for (int var29 = 0; var29 < 2; var29++) {
            float var11 = var21 * (8.75F + var29 * 2.1F);
            var0.at(var11, 7.85F, -3.42F).disc(1.14F, -1.0F, 16, -2235670);
            var0.at(var11, 7.85F, -3.49F).disc(0.89F, -1.0F, 16, -2858);
         }
      }

      var0.shine();

      for (byte var22 = -1; var22 <= 1; var22 += 2) {
         for (int var26 = 0; var26 < 2; var26++) {
            var0.at(var22 * (8.75F + var26 * 2.1F), 7.85F, -3.51F).disc(0.78F, -1.0F, 16, -4158);
         }

         var0.at(var22 * 9.9F, 7.8F, -3.6F).plate(-3.2F, -2.8F, 3.2F, 2.8F, -1.0F, 956295600);
         var0.at(var22 * 9.6F, 7.8F, 45.4F).plate(-2.0F, -0.8F, 2.0F, 0.8F, 1.0F, -42401);
         var0.at(var22 * 9.6F, 7.8F, 45.5F).plate(-3.4F, -2.2F, 3.4F, 2.2F, 1.0F, 822041183);
      }

      var0.at(0.0F, 0.0F, 0.0F).matte();
      var0.pop();
      var0.shine();
      int var23 = v.withAlpha(var4, 0.55F);
      int var27 = var4 & 16777215;
      float var30 = 0.35F;
      float var31 = -10.0F;
      float var12 = 10.0F;
      float var13 = 0.0F;
      float var14 = 42.0F;
      float var15 = 9.0F;
      var0.quad(var31, var30, var13, var12, var30, var13, var12, var30, var14, var31, var30, var14, 0.0F, 1.0F, 0.0F, var23, var23, var23, var23);
      var0.quad(
         var31 - var15,
         var30,
         var13 - var15,
         var12 + var15,
         var30,
         var13 - var15,
         var12,
         var30,
         var13,
         var31,
         var30,
         var13,
         0.0F,
         1.0F,
         0.0F,
         var27,
         var27,
         var23,
         var23
      );
      var0.quad(
         var31,
         var30,
         var14,
         var12,
         var30,
         var14,
         var12 + var15,
         var30,
         var14 + var15,
         var31 - var15,
         var30,
         var14 + var15,
         0.0F,
         1.0F,
         0.0F,
         var23,
         var23,
         var27,
         var27
      );
      var0.quad(
         var31 - var15,
         var30,
         var13 - var15,
         var31,
         var30,
         var13,
         var31,
         var30,
         var14,
         var31 - var15,
         var30,
         var14 + var15,
         0.0F,
         1.0F,
         0.0F,
         var27,
         var23,
         var23,
         var27
      );
      var0.quad(
         var12,
         var30,
         var13,
         var12 + var15,
         var30,
         var13 - var15,
         var12 + var15,
         var30,
         var14 + var15,
         var12,
         var30,
         var14,
         0.0F,
         1.0F,
         0.0F,
         var23,
         var27,
         var27,
         var23
      );
      var0.matte();
      var0.pop();
   }

   private static void coinShape(s.j var0, float var1, s.m var2) {
      float var3 = var1 * 0.14F;
      float var4 = var1 * 0.2F;
      int var5 = v.shade(var2.rim, 0.28F);
      var0.at(0.0F, 0.0F, 0.0F).tube(var1, -var3, var3, 32, var2.rim);
      var0.roundWall(var1 * 0.93F, -var4, var1, -var3, 32, var5);
      var0.roundWall(var1, var3, var1 * 0.93F, var4, 32, var5);

      for (int var6 = 0; var6 < 32; var6++) {
         var0.push()
            .rz((var6 + 0.5F) * (float) (Math.PI * 2) / 32.0F)
            .move(var1, 0.0F, 0.0F)
            .ry((float) (Math.PI / 2))
            .plate(-var1 * 0.016F, -var1 * 0.027F, var1 * 0.016F, var1 * 0.027F, 1.0F, v.shade(var2.rim, -0.23F))
            .pop();
      }

      String[] var15 = var2.sign;

      for (byte var7 = -1; var7 <= 1; var7 += 2) {
         var0.at(0.0F, 0.0F, var7 * var4).disc(var1 * 0.93F, var7, 32, var5);
         var0.at(0.0F, 0.0F, var7 * (var4 + 0.025F)).disc(var1 * 0.79F, var7, 32, var2.rim);
         var0.at(0.0F, 0.0F, var7 * (var4 + 0.05F)).disc(var1 * 0.75F, var7, 32, var2.face);
         if (var15 == null) {
            solanaMark(var0, var1, var7, var4 + 0.085F);
         } else {
            float var8 = var1 * 1.28F / var15.length;
            int var9 = var15[0].length();

            for (int var10 = 0; var10 < var15.length; var10++) {
               String var11 = var15[var10];

               for (int var12 = 0; var12 < var9; var12++) {
                  if (var11.charAt(var12) == '#') {
                     float var13 = -var7 * (var12 - (var9 - 1) / 2.0F) * var8;
                     float var14 = (var10 - (var15.length - 1) / 2.0F) * var8;
                     var0.at(var13, var14, var7 * (var4 + 0.075F)).plate(-var8 / 2.0F, -var8 / 2.0F, var8 / 2.0F, var8 / 2.0F, var7, var2.ink);
                  }
               }
            }
         }
      }

      var0.at(0.0F, 0.0F, 0.0F);
   }

   private static void solanaMark(s.j var0, float var1, int var2, float var3) {
      var0.at(0.0F, 0.0F, var2 * var3);

      for (int var4 = 0; var4 < 3; var4++) {
         float var5 = (var4 - 1) * var1 * 0.34F;
         float var6 = var1 * 0.19F;
         float var7 = (var4 == 1 ? -0.1F : 0.1F) * var1;
         float var8 = var2 * var1 * 0.43F;
         float var9 = -var8;
         var0.quad(
            var8 + var2 * var7,
            var5 - var6 / 2.0F,
            0.0F,
            var9 + var2 * var7,
            var5 - var6 / 2.0F,
            0.0F,
            var9 - var2 * var7,
            var5 + var6 / 2.0F,
            0.0F,
            var8 - var2 * var7,
            var5 + var6 / 2.0F,
            0.0F,
            0.0F,
            0.0F,
            var2,
            SOLANA_DARK[var4],
            SOLANA_LIGHT[var4],
            SOLANA_LIGHT[var4],
            SOLANA_DARK[var4]
         );
      }
   }

   private static s.m uwuClientCoin() {
      int var0 = 0xFF000000 | B0.m49();
      return new s.m(var0, v.shade(var0, -0.3F), -1, SIGN_UWUCLIENT);
   }

   private static void coin(s.j var0, class_591 var1, float var2, float var3, float var4, float var5) {
      var0.push().part(var1.method_63512());
      Vector3f var6 = tip(var1, true);
      float var7 = smooth(var4 / 2.5F);
      float var8 = var3 * 21.0F;
      float var9 = (float)Math.rint(var8 / (float) Math.PI) * (float) Math.PI;
      float var10 = smooth(var5);
      var0.move(var6.x, var6.y - 0.9F - var4 - 2.2F * var10, var6.z - 0.6F);
      var0.ry(var10 * (var3 * 2.4F));
      var0.rx((1.0F - var10) * ((float) (Math.PI / 2) + var9 + (var8 - var9) * var7));
      var0.scale(var2, var2, var2);
      coinShape(var0, 2.3F, GOLDEN);
      if (var10 > 0.05F) {
         var0.shine().move(1.3F, -1.5F, 0.0F).rz(var3 * 1.7F).star(2.6F * var10 * (0.75F + 0.25F * (float)Math.sin(var3 * 9.0F)), -2352).matte();
      }

      var0.pop();
   }

   private static void coins(s.j var0, float var1, float var2, float var3) {
      s.m[] var4 = new s.m[]{BITCOIN, SOLANA, ETHER, uwuClientCoin(), BITCOIN, SOLANA, LITE, uwuClientCoin()};
      var0.push().move(0.0F, 6.5F, 0.0F).rz(0.1F).rx(-0.06F);

      for (int var5 = 0; var5 < var4.length; var5++) {
         float var6 = var2 * 0.95F + var5 * (float) (Math.PI * 2) / var4.length;
         float var7 = (float)Math.sin(var2 * 2.2F + var5 * 1.7F) * 0.9F + var3 * (0.75F + 0.25F * (float)Math.sin(var5 * 2.4F));
         var0.push()
            .move((float)Math.sin(var6) * 15.0F * var1, -var7, (float)Math.cos(var6) * 15.0F * var1)
            .ry(var2 * 3.1F + var5 * 0.8F)
            .scale(var1, var1, var1);
         coinShape(var0, 2.7F, var4[var5]);
         if (var3 > 0.4F) {
            var0.shine().move(0.0F, -3.8F, 0.0F).star(Math.min(2.4F, var3 * 0.6F), -2352).matte();
         }

         var0.pop();
      }

      var0.pop();
   }

   private static void diamond(s.j var0, class_591 var1, float var2, float var3, float var4) {
      float var5 = var2 * smooth(var4);
      if (!(var5 <= 0.01F)) {
         var0.push().part(var1.method_63512());
         Vector3f var6 = tip(var1, true);
         var0.move(var6.x, var6.y - 2.3F, var6.z - 0.4F).ry(var3 * 1.5F).scale(var5, var5, var5);
         float var7 = 2.0F;
         float var8 = 1.15F;
         float var9 = -1.0F;
         float var10 = 2.4F;

         for (int var11 = 0; var11 < 8; var11++) {
            float var12 = var11 * (float) (Math.PI * 2) / 8.0F;
            float var13 = (var11 + 1) * (float) (Math.PI * 2) / 8.0F;
            float var14 = (float)Math.cos(var12);
            float var15 = (float)Math.sin(var12);
            float var16 = (float)Math.cos(var13);
            float var17 = (float)Math.sin(var13);
            int var18 = var11 % 2 == 0 ? -7539478 : -11150125;
            int var19 = var11 % 2 == 0 ? -12596798 : -10230822;
            var0.facet(
               var7 * var14, 0.0F, var7 * var15, var7 * var16, 0.0F, var7 * var17, var8 * var16, var9, var8 * var17, var8 * var14, var9, var8 * var15, var18
            );
            var0.facet(var7 * var14, 0.0F, var7 * var15, var7 * var16, 0.0F, var7 * var17, 0.0F, var10, 0.0F, 0.0F, var10, 0.0F, var19);
         }

         var0.push().rx((float) (Math.PI / 2)).at(0.0F, 0.0F, -var9).disc(var8, 1.0F, 8, -2949126).pop();
         float var20 = 0.75F + 0.25F * (float)Math.sin(var3 * 7.0F);
         var0.shine().push().move(0.9F, -1.3F, 0.0F).star(3.4F * var20, -1).pop();
         var0.push().move(-1.1F, 0.6F, 0.8F).star(1.8F * (1.5F - var20), -2949126).pop().matte();
         var0.pop();
      }
   }

   private static void bill(s.j var0) {
      for (byte var1 = -1; var1 <= 1; var1 += 2) {
         var0.at(0.0F, 0.0F, var1 * 0.02F).plate(-3.5F, -1.6F, 3.5F, 1.6F, var1, -8793446);
         var0.at(0.0F, 0.0F, var1 * 0.05F).plate(-3.05F, -1.2F, 3.05F, 1.2F, var1, -4001585);
         var0.at(0.0F, 0.0F, var1 * 0.08F).plate(-0.85F, -0.9F, 0.85F, 0.9F, var1, -12147346);
         var0.at(-2.4F, -0.62F, var1 * 0.08F).plate(-0.35F, -0.3F, 0.35F, 0.3F, var1, -12147346);
         var0.at(2.4F, 0.62F, var1 * 0.08F).plate(-0.35F, -0.3F, 0.35F, 0.3F, var1, -12147346);
      }

      var0.at(0.0F, 0.0F, 0.0F);
   }

   private static void stack(s.j var0, float var1) {
      float var2 = var1 / 2.0F;
      int var3 = v.shade(0xFF000000 | B0.m49(), 0.2F);
      var0.at(0.0F, 0.0F, 0.0F).box(-3.5F, -1.6F, -var2, 3.5F, 1.6F, var2, -1641500);

      for (int var4 = 1; var4 <= 2; var4++) {
         float var5 = -var2 + var1 * var4 / 3.0F;
         var0.box(-3.53F, -1.63F, var5 - 0.05F, 3.53F, 1.63F, var5 + 0.05F, -4203325);
      }

      for (byte var6 = -1; var6 <= 1; var6 += 2) {
         var0.at(0.0F, 0.0F, var6 * (var2 + 0.03F)).plate(-3.5F, -1.6F, 3.5F, 1.6F, var6, -8793446);
         var0.at(0.0F, 0.0F, var6 * (var2 + 0.06F)).plate(-3.05F, -1.2F, 3.05F, 1.2F, var6, -4001585);
      }

      var0.at(0.0F, 0.0F, 0.0F).box(-0.85F, -1.7F, -var2 - 0.12F, 0.85F, 1.7F, var2 + 0.12F, var3);
      var0.box(-0.45F, -1.7F, -var2 - 0.14F, 0.45F, 1.7F, var2 + 0.14F, v.shade(var3, 0.2F));
   }

   private static void bills(s.j var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7, int var8, float var9) {
      for (int var10 = 0; var10 < var6; var10++) {
         float var11 = var4 / var7 + rnd(var10, 1);
         int var12 = (int)Math.floor(var11);
         if (var12 != billCycle[var10]) {
            billCycle[var10] = var12;
            billShown[var10] = rnd(var10, 7) < var5;
         }

         if (billShown[var10]) {
            float var13 = var11 - var12;
            float var14 = var13 * var7;
            float var15 = rnd(var10 + var12 * 3, 2);
            float var16 = rnd(var10 + var12 * 5, 3);
            float var17 = rnd(var10 + var12 * 7, 4);
            float var18 = rnd(var10, 5) * (float) (Math.PI * 2);
            float var19;
            float var20;
            float var21;
            if (var8 == 0) {
               var19 = lerp(-17.0F, 5.0F, var15);
               var20 = -(9.0F + 15.0F * var16);
               var21 = 7.0F + 6.0F * var17;
            } else if (var8 == 1) {
               var19 = lerp(-5.0F, 5.0F, var15);
               var20 = -(5.0F + 7.0F * var16);
               var21 = 2.0F + 3.0F * var17;
            } else {
               var19 = -(8.0F + 10.0F * var15);
               var20 = -(3.0F + 9.0F * var16);
               var21 = 3.0F + 4.0F * var17;
            }

            float var22 = 1.0F - (float)Math.exp(-2.4F * var14);
            float var23 = var1 + var19 * var22 + (float)Math.sin(var14 * 5.0F + var18) * 1.3F * var14;
            float var24 = var3 + var20 * var22 + (float)Math.cos(var14 * 4.0F + var18) * 1.0F * var14;
            float var25 = var2 - var21 * (1.0F - (float)Math.exp(-5.0F * var14)) + 10.5F * (float)Math.pow(var14, 1.3F);
            float var26 = smooth((var25 - 22.4F) / 1.2F);
            var25 = Math.min(var25, 23.6F);
            float var27 = var9 * smooth(var13 / 0.07F) * (1.0F - smooth((var13 - 0.86F) / 0.14F));
            if (!(var27 <= 0.01F)) {
               var0.push()
                  .move(var23, var25, var24)
                  .ry(var18 + var14 * 2.2F)
                  .rx((float) (Math.PI / 2) + (1.0F - var26) * (float)Math.sin(var14 * 7.0F + var18) * 0.9F)
                  .rz((1.0F - var26) * (float)Math.sin(var14 * 4.0F + var18 * 2.0F) * 0.5F)
                  .scale(var27, var27, var27);
               bill(var0);
               var0.pop();
            }
         }
      }
   }

   private static void rain(s.j var0, class_591 var1, float var2, float var3, float var4) {
      var0.push().part(var1.method_63512());
      Vector3f var5 = tip(var1, false);
      float var6 = var5.x;
      float var7 = var5.y - 1.2F;
      float var8 = var5.z - 0.8F;
      var0.push().move(var6, var7, var8).ry(0.35F).rx((float) (Math.PI / 2)).scale(var2, var2, var2);
      stack(var0, 1.6F);
      var0.pop();
      bills(var0, var6 - 2.0F, var7 - 1.4F, var8 - 1.0F, var3, var4, 28, 1.9F, 0, var2);
      var0.pop();
   }

   private static void count(s.j var0, class_591 var1, float var2, float var3, float var4) {
      var0.push().part(var1.method_63512());
      Vector3f var5 = tip(var1, false);
      float var6 = var5.x;
      float var7 = var5.y - 1.2F;
      float var8 = var5.z - 0.8F;
      if (var4 > 0.6F && lastAmount <= 0.6F) {
         burstStart = var3;
      }

      lastAmount = var4;
      float var9 = var3 - burstStart;
      boolean var10 = var9 >= 0.0F && var9 < 1.9F;
      if (!var10 || var9 > 1.5F) {
         float var11 = var10 ? smooth((var9 - 1.5F) / 0.4F) : 1.0F;
         var0.push().move(var6, var7, var8).ry(0.35F).rx((float) (Math.PI / 2)).scale(var2 * var11, var2 * var11, var2 * var11);
         stack(var0, 1.6F);
         var0.pop();
      }

      bills(var0, var6, var7 - 1.2F, var8 - 1.0F, var3, Math.min(var4, 0.42F), 20, 1.7F, 1, var2);
      if (var10) {
         for (int var22 = 0; var22 < 22; var22++) {
            float var12 = rnd(var22, 11);
            float var13 = rnd(var22, 12);
            float var14 = rnd(var22, 13);
            float var15 = rnd(var22, 14) * (float) (Math.PI * 2);
            float var16 = 1.0F - (float)Math.exp(-2.6F * var9);
            float var17 = var6 + lerp(-15.0F, 15.0F, var12) * var16 + (float)Math.sin(var9 * 5.0F + var15) * 1.4F * var9;
            float var18 = var8 + lerp(-16.0F, 7.0F, var13) * var16;
            float var19 = Math.min(23.6F, var7 - (15.0F + 12.0F * var14) * (1.0F - (float)Math.exp(-4.5F * var9)) + 13.0F * (float)Math.pow(var9, 1.45F));
            float var20 = smooth((var19 - 22.4F) / 1.2F);
            float var21 = var2 * smooth(var9 / 0.1F) * (1.0F - smooth((var9 - 1.6F) / 0.3F));
            if (!(var21 <= 0.01F)) {
               var0.push()
                  .move(var17, var19, var18)
                  .ry(var15 + var9 * 2.6F)
                  .rx((float) (Math.PI / 2) + (1.0F - var20) * (float)Math.sin(var9 * 8.0F + var15) * 1.0F)
                  .scale(var21, var21, var21);
               bill(var0);
               var0.pop();
            }
         }
      }

      var0.pop();
   }

   private static void fan(s.j var0, class_591 var1, float var2, float var3, float var4) {
      var0.push().part(var1.method_63512());
      Vector3f var5 = tip(var1, false);
      float var6 = var5.x;
      float var7 = var5.y - 0.4F;
      float var8 = var5.z - 0.9F;
      var0.push().move(var6, var7, var8).rx(0.22F).scale(var2, var2, var2);

      for (int var9 = -3; var9 <= 3; var9++) {
         var0.push().rz(var9 * 0.27F).move(0.0F, -3.7F, var9 * 0.07F).rz((float) (Math.PI / 2));
         bill(var0);
         var0.pop();
      }

      var0.pop();
      bills(var0, var6 - 1.0F, var7 - 4.0F, var8 - 1.0F, var3, var4, 12, 1.5F, 2, var2);
      var0.pop();
   }

   private static void phone(s.j var0, class_591 var1, float var2) {
      var0.push().part(var1.method_63512());
      Vector3f var3 = tip(var1, true);
      var0.move(var3.x + 1.0F, var3.y - 1.9F, var3.z - 0.2F).rx(-0.22F).ry((float) (Math.PI / 2)).rz((float) (Math.PI / 2)).scale(var2, var2, var2);
      stack(var0, 1.5F);
      var0.pop();
   }

   private static void watch(s.j var0, class_591 var1, float var2, float var3, float var4) {
      class_630 var5 = var1.field_27433;
      List var6 = ((M1605)(Object)var5).uwuclient$cubes();
      if (!var6.isEmpty()) {
         class_628 var7 = (class_628)var6.get(0);
         var0.push().part(var1.method_63512()).part(var5);
         forearm(var0.m, var5, var6);
         var0.dirty();
         float var8 = var7.field_3647 - 2.9F;
         float var9 = 0.34F * var2;
         var0.box(var7.field_3645 - var9, var8 - 0.65F, var7.field_3643 - var9, var7.field_3648 + var9, var8 + 0.65F, var7.field_3646 + var9, -14275);
         var0.box(
            var7.field_3645 - var9 - 0.05F,
            var8 - 0.2F,
            var7.field_3643 - var9 - 0.05F,
            var7.field_3648 + var9 + 0.05F,
            var8 + 0.2F,
            var7.field_3646 + var9 + 0.05F,
            -8054
         );
         float var10 = var7.field_3648 + var9;
         float var11 = (var7.field_3643 + var7.field_3646) / 2.0F;
         var0.push().move(var10, var8, var11).ry((float) (Math.PI / 2)).scale(var2, var2, var2);
         var0.tube(1.43F, 0.0F, 0.46F, 20, -3569134);
         var0.roundWall(1.43F, 0.46F, 1.24F, 0.61F, 20, -8054);
         var0.at(0.0F, 0.0F, 0.61F).disc(1.24F, 1.0F, 20, -14275);
         var0.at(0.0F, 0.0F, 0.64F).disc(1.1F, 1.0F, 20, -14080722);
         var0.at(0.0F, 0.0F, 0.0F);

         for (int var12 = 0; var12 < 12; var12++) {
            var0.push().rz(var12 * (float) (Math.PI * 2) / 12.0F).at(0.0F, 0.0F, 0.66F).plate(-0.048F, 0.82F, 0.048F, 1.0F, 1.0F, -8054).pop();
         }

         var0.at(0.0F, 0.0F, 0.68F).plate(-0.055F, -0.07F, 0.055F, 0.73F, 1.0F, -528156);
         var0.push().rz(-1.06F).at(0.0F, 0.0F, 0.7F).plate(-0.06F, -0.07F, 0.06F, 0.53F, 1.0F, -528156).pop();
         var0.at(0.0F, 0.0F, 0.73F).disc(0.13F, 1.0F, 8, -8054);
         var0.pop();
         if (var4 > 0.02F) {
            float var13 = 0.7F + 0.3F * (float)Math.sin(var3 * 8.0F);
            var0.shine().push().move(var10 + 1.4F, var8, var11).rx(var3 * 1.6F).star(4.2F * var4 * var13, -2352).pop();
            var0.push().move(var10 + 1.2F, var8 - 1.6F, var11 + 1.5F).rx(-var3 * 2.3F).star(2.2F * var4 * (1.4F - var13), -1).pop().matte();
         }

         var0.pop();
      }
   }

   private static void chain(s.j var0, class_591 var1, float var2, float var3, float var4) {
      var0.push().part(var1.method_63512()).part(var1.field_3391);
      byte var5 = 8;

      for (byte var6 = -1; var6 <= 1; var6 += 2) {
         float var7 = var6 * 3.1F;
         float var8 = 0.25F;
         float var9 = -2.6F;

         for (int var10 = 1; var10 <= var5; var10++) {
            float var11 = (float)var10 / var5;
            float var12 = var6 * 3.1F * (1.0F - var11);
            float var13 = 0.25F + 5.6F * (float)Math.pow(var11, 0.9F) - var4 * 0.4F * var11 * var11;
            float var14 = -2.6F - var4 * 0.9F * var11 * var11;
            float var15 = var12 - var7;
            float var16 = var13 - var8;
            float var17 = (float)Math.sqrt(var15 * var15 + var16 * var16);
            var0.push().move((var12 + var7) / 2.0F, (var13 + var8) / 2.0F, (var14 + var9) / 2.0F).rz((float)Math.atan2(var16, var15)).scale(1.0F, var2, var2);
            var0.box(-var17 / 2.0F - 0.08F, -0.3F, -0.22F, var17 / 2.0F + 0.08F, 0.3F, 0.22F, var10 % 2 == 0 ? -14275 : -8054);
            var0.pop();
            var7 = var12;
            var8 = var13;
            var9 = var14;
         }

         var0.box(var6 * 3.1F - 0.28F, -0.02F, -2.6F, var6 * 3.1F + 0.28F, 0.4F, 2.5F, -14275);
      }

      var0.box(-3.3F, -0.02F, 2.3F, 3.3F, 0.5F, 2.62F, -8054);
      var0.push()
         .move(0.0F, 7.75F - var4 * 0.4F, -2.85F - var4 * 0.9F)
         .rx(var4 * 0.09F)
         .ry((float)Math.sin(var3 * 3.0F) * 0.12F * Math.min(1.0F, var4))
         .scale(var2, var2, var2);
      coinShape(var0, 1.9F, MEDAL);
      if (var4 > 0.5F) {
         var0.shine().move(0.9F, -1.0F, -0.9F).rz(var3 * 2.0F).star(Math.min(3.2F, var4 * 0.9F), -2352).matte();
      }

      var0.pop();
      var0.pop();
   }

   private static void laptop(s.j var0, float var1, float var2, float var3, float var4) {
      int var5 = 0xFF000000 | B0.m49();
      var0.push().move(0.0F, 24.0F, 0.0F).scale(1.0F, -1.0F, 1.0F);
      float var6 = (float)Math.sin(var2 * 2.1F) * 0.3F;
      var0.push().move(0.0F, 15.4F + var6, -8.7F).scale(var1, var1, var1).move(0.0F, -15.4F, 8.7F);
      var0.box(-5.5F, 15.1F, -12.2F, 5.5F, 15.7F, -5.2F, -2762272);
      var0.box(-4.7F, 15.7F, -11.3F, 4.7F, 15.78F, -7.7F, -14013130);

      for (int var7 = 0; var7 < 4; var7++) {
         for (int var8 = 0; var8 < 10; var8++) {
            float var9 = -4.43F + var8 * 0.9F;
            float var10 = -11.1F + var7 * 0.84F;
            var0.box(var9, 15.78F, var10, var9 + 0.71F, 15.89F, var10 + 0.6F, -11182998);
         }
      }

      var0.box(-1.4F, 15.7F, -7.1F, 1.4F, 15.76F, -5.7F, -4341045);
      var0.push().move(0.0F, 15.7F, -12.2F).rx(-0.3F);
      var0.box(-5.5F, 0.0F, -0.32F, 5.5F, 7.3F, 0.0F, -2762272);
      var0.box(-5.05F, 0.4F, 0.0F, 5.05F, 6.9F, 0.05F, -15592420);
      var0.at(0.0F, 3.7F, -0.34F).disc(1.15F, -1.0F, 14, var5);
      var0.at(0.0F, 0.0F, 0.0F).shine();
      float var24 = 0.12F;

      for (int var26 = 0; var26 < CANDLES.length; var26++) {
         float var28 = Math.max(0.0F, Math.min(1.0F, var3 * CANDLES.length - var26));
         float var30 = var24;
         float var11 = var24 + CANDLES[var26] * var28;
         var24 += CANDLES[var26];
         if (var28 > 0.0F) {
            float var12 = 4.3F - var26 * 0.78F;
            float var13 = Math.min(var30, var11);
            float var14 = Math.max(var30, var11);
            var0.at(var12, 0.9F + (var13 + var14) / 2.0F * 5.4F, 0.08F)
               .plate(
                  -0.26F,
                  -(var14 - var13) / 2.0F * 5.4F - 0.06F,
                  0.26F,
                  (var14 - var13) / 2.0F * 5.4F + 0.06F,
                  1.0F,
                  CANDLES[var26] > 0.0F ? -10755174 : -38015
               );
         }
      }

      var0.at(0.0F, 3.7F, -0.38F).disc(1.15F, -1.0F, 14, v.shade(var5, 0.35F));
      var0.at(0.0F, 3.7F, -0.42F).disc(2.4F, -1.0F, 14, v.withAlpha(var5, 0.25F));
      var0.at(0.0F, 0.0F, 0.0F).matte();
      var0.pop();
      var0.pop();
      float var27 = -12.0F;
      float var29 = 33.0F;
      float var31 = 24.0F;
      float var32 = 13.0F;
      float var33 = -9.5F;
      var0.shine();
      var0.at(0.0F, var29 + var32 / 2.0F, var33)
         .plate(-var31 / 2.0F - 1.2F, -var32 / 2.0F - 1.0F, var31 / 2.0F + 1.2F, var32 / 2.0F + 1.0F, 1.0F, v.withAlpha(var5, 0.1F * var1));

      for (int var34 = 0; var34 < 4; var34++) {
         var0.at(0.0F, var29 + var32 * var34 / 3.0F, var33)
            .plate(-var31 / 2.0F - 1.2F, -0.06F, var31 / 2.0F + 1.2F, 0.06F, 1.0F, v.withAlpha(var5, 0.3F * var1));
      }

      var0.at(0.0F, 0.0F, 0.0F);
      var24 = 0.1F;
      float var35 = var27;
      float var36 = var29;

      for (int var15 = 0; var15 < CANDLES.length; var15++) {
         float var16 = smooth(var3 * CANDLES.length - var15);
         float var17 = var24;
         float var18 = var24 + CANDLES[var15] * var16;
         var24 += CANDLES[var15];
         float var19 = var27 + 1.0F + var15 * (var31 - 2.0F) / (CANDLES.length - 1);
         if (var16 > 0.0F) {
            float var20 = var29 + Math.min(var17, var18) * var32;
            float var21 = var29 + Math.max(var17, var18) * var32;
            int var22 = v.withAlpha(CANDLES[var15] > 0.0F ? -10755174 : -38015, 0.95F * var1);
            var0.box(var19 - 0.62F, var20 - 0.05F, var33 - 0.3F, var19 + 0.62F, var21 + 0.05F, var33 + 0.3F, var22);
            var0.box(var19 - 0.1F, var20 - 0.55F * var16, var33 - 0.08F, var19 + 0.1F, var21 + 0.6F * var16, var33 + 0.08F, var22);
            var35 = var19;
            var36 = var21;
         }
      }

      var0.matte();
      if (var4 > 0.05F && lastRocket <= 0.05F) {
         rocketStart = var2;
      }

      lastRocket = var4;
      float var37 = var2 - rocketStart;
      if (var4 > 0.01F && var37 >= 0.0F) {
         float var38 = Math.min(1.0F, var37 / 1.3F);
         float var39 = 1.0F - (1.0F - var38) * (1.0F - var38) * (1.0F - var38);
         float var40 = var4 * var1;
         float var41 = var38 >= 1.0F ? (float)Math.sin((var37 - 1.3F) * 3.2F) * 0.5F : 0.0F;
         var0.push().move(var35 + 1.8F * var39, var36 + 2.6F + 9.0F * var39 + var41, var33).rz(-0.3F).scale(var40, var40, var40);
         var0.box(-0.9F, 0.0F, -0.9F, 0.9F, 3.4F, 0.9F, -723206);
         var0.box(-0.6F, 3.4F, -0.6F, 0.6F, 4.2F, 0.6F, var5);
         var0.box(-0.3F, 4.2F, -0.3F, 0.3F, 4.8F, 0.3F, var5);
         var0.box(-1.5F, -0.4F, -0.25F, -0.9F, 1.2F, 0.25F, var5);
         var0.box(0.9F, -0.4F, -0.25F, 1.5F, 1.2F, 0.25F, var5);
         var0.box(-0.25F, -0.4F, 0.9F, 0.25F, 1.2F, 1.5F, var5);
         var0.box(-0.25F, -0.4F, -1.5F, 0.25F, 1.2F, -0.9F, var5);
         var0.box(-0.4F, 2.0F, -0.96F, 0.4F, 2.8F, -0.9F, -14011568);
         var0.box(-0.4F, 2.0F, 0.9F, 0.4F, 2.8F, 0.96F, -14011568);
         float var42 = 1.6F + 0.7F * (float)Math.sin(var2 * 31.0F) + (var38 < 1.0F ? 1.2F : 0.0F);
         var0.shine();
         var0.box(-0.55F, -var42, -0.55F, 0.55F, 0.0F, 0.55F, -19641);
         var0.box(-0.3F, -var42 * 1.5F, -0.3F, 0.3F, -var42 * 0.5F, 0.3F, -5720);
         var0.matte().pop();
         float var43 = smooth(var4) * var1;
         float var44 = var35 + 6.0F;
         float var23 = var29 + var32 + 16.0F;
         var0.shine().at(var44, var23, var33 + 0.4F);
         var0.disc(2.6F * var43, 1.0F, 18, -2858);
         var0.disc(4.6F * var43, 1.0F, 18, 754971862);
         var0.at(var44 + 0.8F, var23 + 0.7F, var33 + 0.3F).disc(0.6F * var43, 1.0F, 8, -1517656);
         var0.at(var44 - 0.8F, var23 - 0.9F, var33 + 0.3F).disc(0.8F * var43, 1.0F, 8, -1517656);
         var0.at(0.0F, 0.0F, 0.0F).matte();
      }

      var0.pop();
   }

   private static void balalaika(s.j var0, class_591 var1, float var2) {
      int var3 = -1526685;
      int var4 = -5740757;
      int var5 = -8764644;
      var0.push().part(var1.method_63512()).part(var1.field_3391).move(-2.6F, 8.4F, -3.7F).rz(-0.5F).scale(var2, var2, var2);
      float var6 = -1.3F;
      float var7 = 0.2F;
      var0.quad(-3.6F, -4.6F, var6, -3.6F, 4.6F, var6, 3.6F, 0.6F, var6, 3.6F, -0.6F, var6, 0.0F, 0.0F, -1.0F, var3, var3, var3, var3);
      var0.quad(-3.6F, -4.6F, var7, -3.6F, 4.6F, var7, 3.6F, 0.6F, var7, 3.6F, -0.6F, var7, 0.0F, 0.0F, 1.0F, var4, var4, var4, var4);
      var0.quad(-3.6F, -4.6F, var6, -3.6F, 4.6F, var6, -3.6F, 4.6F, var7, -3.6F, -4.6F, var7, -1.0F, 0.0F, 0.0F, var4, var4, var4, var4);
      var0.quad(-3.6F, -4.6F, var6, 3.6F, -0.6F, var6, 3.6F, -0.6F, var7, -3.6F, -4.6F, var7, 0.5F, -0.87F, 0.0F, var4, var4, var4, var4);
      var0.quad(-3.6F, 4.6F, var6, 3.6F, 0.6F, var6, 3.6F, 0.6F, var7, -3.6F, 4.6F, var7, 0.5F, 0.87F, 0.0F, var4, var4, var4, var4);
      var0.quad(
         1.5F, -1.77F, var6 - 0.04F, 1.5F, 1.77F, var6 - 0.04F, 3.6F, 0.6F, var6 - 0.04F, 3.6F, -0.6F, var6 - 0.04F, 0.0F, 0.0F, -1.0F, var5, var5, var5, var5
      );
      var0.quad(
         -3.6F,
         -4.6F,
         var6 - 0.04F,
         -3.6F,
         4.6F,
         var6 - 0.04F,
         -3.1F,
         4.3F,
         var6 - 0.04F,
         -3.1F,
         -4.3F,
         var6 - 0.04F,
         0.0F,
         0.0F,
         -1.0F,
         var5,
         var5,
         var5,
         var5
      );
      var0.at(-0.5F, 0.0F, var6 - 0.05F).disc(0.8F, -1.0F, 12, -12966893);
      var0.at(0.0F, 0.0F, 0.0F).box(-2.7F, -1.1F, var6 - 0.3F, -2.35F, 1.1F, var6, var5);
      var0.box(3.4F, -0.5F, var6 + 0.05F, 16.4F, 0.5F, var6 + 0.75F, var5);
      var0.box(16.4F, -0.95F, var6, 19.0F, 0.95F, var6 + 0.8F, var4);

      for (int var8 = 0; var8 < 10; var8++) {
         float var9 = 4.1F + var8 * (1.32F - var8 * 0.026F);
         var0.box(var9, -0.48F, var6 - 0.025F, var9 + 0.055F, 0.48F, var6 + 0.05F, -8054);
      }

      for (int var10 = 0; var10 < 3; var10++) {
         var0.box(16.8F + var10 * 0.75F, -1.35F, var6 + 0.2F, 17.2F + var10 * 0.75F, -0.95F, var6 + 0.6F, -528156);
      }

      for (int var11 = -1; var11 <= 1; var11++) {
         var0.box(-2.5F, var11 * 0.28F - 0.045F, var6 - 0.14F, 16.8F, var11 * 0.28F + 0.045F, var6 - 0.05F, -594212);
      }

      var0.pop();
   }

   private static void catPaws(s.j var0, class_591 var1, float var2, float var3, float[] var4) {
      int var5 = -14606555;
      int var6 = -3767907;
      var0.push().part(var1.method_63512()).part(var1.field_3398).move(0.0F, -7.7F, 0.0F).scale(var2, var2, var2);

      for (byte var7 = -1; var7 <= 1; var7 += 2) {
         var0.push().move(var7 * 2.5F, 0.0F, -0.5F).rz(var7 * 0.21F);
         var0.box(-1.35F, -1.18F, -0.8F, 1.35F, 0.35F, 0.75F, var5);
         var0.box(-0.98F, -2.18F, -0.72F, 0.98F, -1.18F, 0.62F, var5);
         var0.box(-0.56F, -2.91F, -0.61F, 0.56F, -2.18F, 0.52F, var5);
         var0.box(-0.24F, -3.27F, -0.5F, 0.24F, -2.91F, 0.41F, var5);
         var0.box(-0.88F, -1.18F, -0.84F, 0.88F, -0.23F, -0.8F, var6);
         var0.box(-0.59F, -1.98F, -0.76F, 0.59F, -1.18F, -0.72F, var6);
         var0.box(-0.29F, -2.49F, -0.65F, 0.29F, -2.18F, -0.61F, var6);
         var0.pop();
      }

      var0.pop().push().part(var1.method_63512());
      float var12 = var3 < 9.553333F ? 4.9333334F : 9.733334F;
      float var8 = var3 - var12;
      float var9 = smooth((var8 + 0.17F) / 0.17F) * (1.0F - smooth((var8 - 0.04F) / 0.16F));
      boolean var10 = paw(var0, var1.field_3401, var1.field_3486, -1, var2, var4[0], var4[2] * (1.0F - var9), RIGHT_PAW);
      boolean var11 = paw(var0, var1.field_27433, var1.field_3484, 1, var2, var4[1], var4[3] * (1.0F - var9), LEFT_PAW);
      var0.pop();
      if (var10 && var11) {
         HEART_TIP.set(RIGHT_PAW).lerp(LEFT_PAW, 0.5F).add(0.0F, -1.3F, -0.5F);
         if (var9 > 0.01F) {
            finger(var0, RIGHT_PAW, HEART_TIP, var9 * var2);
            finger(var0, LEFT_PAW, HEART_TIP, var9 * var2);
         }

         if (var8 >= 0.0F && var8 < 0.68F) {
            catHeartMotion(var0, var8, var2);
         }
      }
   }

   private static boolean paw(s.j var0, class_630 var1, class_630 var2, int var3, float var4, float var5, float var6, Vector3f var7) {
      List var8 = ((M1605)(Object)var1).uwuclient$cubes();
      if (var8.isEmpty()) {
         return false;
      } else {
         class_628 var9 = (class_628)var8.getFirst();
         dev.uwuclient.e8.r.p var10 = ((dev.uwuclient.e8.y)(Object)var1).uwuclient$voxels();
         dev.uwuclient.e8.r.g var11 = var10 == null ? null : var10.hand;
         float var12 = var11 == null ? var9.field_3645 : var11.minX();
         float var13 = var11 == null ? var9.field_3648 : var11.maxX();
         float var14 = var11 == null ? var9.field_3643 : var11.minZ();
         float var15 = var11 == null ? var9.field_3646 : var11.maxZ();
         float var16 = var11 == null ? var9.field_3647 : var11.maxY();
         float var17 = (var9.field_3644 + var9.field_3647) / 2.0F;
         dev.uwuclient.e8.r.p var18 = var2.field_3665 ? ((dev.uwuclient.e8.y)(Object)var2).uwuclient$voxels() : null;
         float var19 = var11 == null && var18 != null && var18.quads > 0 ? dev.uwuclient.e8.w.shellThickness(var18) + 0.08F : 0.32F;
         float var20 = (var13 - var12) / 2.0F + var19;
         float var21 = (var15 - var14) / 2.0F + var19;
         float var22 = var19 + 0.07F;
         float var23 = Math.clamp(var16 - var17 + 0.3F, 0.85F, 2.45F);
         int var24 = -14606555;
         int var25 = -619603;
         var0.push().part(var1);
         if (var16 > var17) {
            forearm(var0.m, var1, var8);
         }

         var0.move((var12 + var13) / 2.0F, var16, (var14 + var15) / 2.0F).dirty();
         float var26 = Math.min(1.0F, var4);
         var0.push().scale(var26, var26, var26);
         var0.box(-var20, -var23, -var21, var20, var22, var21, var24);
         pawPad(var0, var5, var20, var21, -0.59F * var23, Math.min(0.62F, var23 * 0.29F), var25);

         for (int var27 = -1; var27 <= 1; var27++) {
            pawPad(var0, var5 + var27 * 0.39F, var20, var21, -0.17F * var23 - 0.09F * Math.abs(var27), Math.min(0.31F, var23 * 0.14F), var25);
         }

         var0.ry(var5);
         float var30 = Math.min(var20, var21);
         float var28 = var3 * var30 * 0.36F;
         float var29 = -var30 * 0.37F;
         var0.m.transformPosition(var7.set(var28, var22 - 0.13F, var29));
         if (var6 > 0.01F) {
            var0.box(var28 - 0.29F, var22 - 0.12F, var29 - 0.29F, var28 + 0.29F, var22 + 1.55F * Math.min(var6, 1.0F), var29 + 0.29F, -3369857);
         }

         var0.pop().pop();
         return true;
      }
   }

   private static void pawPad(s.j var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = -((float)Math.sin(var1));
      float var8 = -((float)Math.cos(var1));
      var5 = Math.min(var5, Math.min(var2, var3));
      var0.push();
      if (Math.abs(var7) > Math.abs(var8)) {
         float var9 = Math.clamp(var8 / Math.abs(var7) * var3, -var3 + var5, var3 - var5);
         var0.move(Math.copySign(var2 + 0.025F, var7), var4, var9).ry(Math.copySign((float) (Math.PI / 2), -var7));
      } else {
         float var11 = Math.clamp(var7 / Math.abs(var8) * var2, -var2 + var5, var2 - var5);
         var0.move(var11, var4, Math.copySign(var3 + 0.025F, var8)).ry(var8 < 0.0F ? 0.0F : (float) Math.PI);
      }

      var0.disc(var5, -1.0F, 10, var6).pop();
   }

   private static void finger(s.j var0, Vector3f var1, Vector3f var2, float var3) {
      FINGER_DIRECTION.set(var2).sub(var1);
      float var4 = FINGER_DIRECTION.length();
      if (!(var4 < 0.01F)) {
         FINGER_DIRECTION.div(var4);
         FINGER_ROTATION.rotationTo(0.0F, 1.0F, 0.0F, FINGER_DIRECTION.x, FINGER_DIRECTION.y, FINGER_DIRECTION.z);
         var0.push().move(var1.x, var1.y, var1.z);
         var0.m.rotate(FINGER_ROTATION);
         var0.dirty().box(-0.31F, -0.22F, -0.31F, 0.31F, Math.min(var4, 2.5F) * Math.min(1.0F, var3), 0.31F, -3369857);
         var0.pop();
      }
   }

   private static void catHeartMotion(s.j var0, float var1, float var2) {
      var0.shine();

      for (int var3 = 2; var3 >= 0; var3--) {
         float var4 = var1 - var3 * 0.055F;
         if (!(var4 <= 0.0F) && !(var4 >= 0.56F)) {
            float var5 = smooth(var4 / 0.56F);
            float var6 = var2 * (0.32F + 0.31F * smooth(var4 / 0.12F)) * (1.0F - 0.25F * var5);
            float var7 = smooth(var4 / 0.055F) * (1.0F - smooth((var4 - 0.23F) / 0.33F)) * (var3 == 0 ? 0.97F : 0.2F / var3);
            var0.push().move(HEART_TIP.x, HEART_TIP.y - 0.9F - 6.1F * var5, Math.min(HEART_TIP.z - 1.0F, -5.2F) - var5);
            var0.scale(var6, var6, var6);

            for (int var8 = 0; var8 < CAT_HEART.length; var8++) {
               String var9 = CAT_HEART[var8];
               int var10 = v.withAlpha(var8 < 2 ? -18217 : -42082, var7);

               for (int var11 = 0; var11 < var9.length(); var11++) {
                  if (var9.charAt(var11) == '#') {
                     var0.plate(var11 - 3.5F, var8 - 3, var11 - 2.5F, var8 - 2, -1.0F, var10);
                  }
               }
            }

            var0.pop();
         }
      }

      var0.matte();
   }

   private static Vector3f tip(class_591 var0, boolean var1) {
      class_630 var2 = var1 ? var0.field_3401 : var0.field_27433;
      List var3 = ((M1605)(Object)var2).uwuclient$cubes();
      HAND.identity();
      part(HAND, var2);
      forearm(HAND, var2, var3);
      if (var3.isEmpty()) {
         return HAND.transformPosition(TIP.set(var1 ? -1.0F : 1.0F, 10.4F, 0.0F));
      } else {
         class_628 var4 = (class_628)var3.get(0);
         return HAND.transformPosition(TIP.set((var4.field_3645 + var4.field_3648) / 2.0F, var4.field_3647 + 0.4F, (var4.field_3643 + var4.field_3646) / 2.0F));
      }
   }

   private static void part(Matrix4f var0, class_630 var1) {
      var0.translate(var1.field_3657, var1.field_3656, var1.field_3655);
      if (var1.field_3654 != 0.0F || var1.field_3675 != 0.0F || var1.field_3674 != 0.0F) {
         var0.rotateZYX(var1.field_3674, var1.field_3675, var1.field_3654);
      }

      if (var1.field_37938 != 1.0F || var1.field_37939 != 1.0F || var1.field_37940 != 1.0F) {
         var0.scale(var1.field_37938, var1.field_37939, var1.field_37940);
      }
   }

   private static void forearm(Matrix4f var0, class_630 var1, List<class_628> var2) {
      g var3 = (g)(Object)var1;
      float var4 = Math.min(dev.uwuclient.oq.q.MAX, var3.uwuclient$bend());
      if (!(var4 <= 0.001F) && !var2.isEmpty()) {
         class_628 var5 = (class_628)var2.get(0);
         float var6 = (var5.field_3644 + var5.field_3647) / 2.0F;
         float var7 = (var5.field_3643 + var5.field_3646) / 2.0F;
         float var8 = var3.uwuclient$bendDirection() < 0.0F ? -1.0F : 1.0F;
         var0.translate(0.0F, var6, var7).rotateX(var8 * var4).translate(0.0F, -var6, -var7);
      }
   }

   private static float smooth(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float rnd(int var0, int var1) {
      double var2 = Math.sin(var0 * 127.1 + var1 * 311.7) * 43758.5453;
      return (float)(var2 - Math.floor(var2));
   }

   private static final class j {
      final s.n solid = new s.n();
      final s.n glow = new s.n();
      private s.n into = this.solid;
      final Matrix4f m = new Matrix4f();
      private final Matrix4f[] saved = new Matrix4f[16];
      private int depth;
      private final Matrix3f normals = new Matrix3f();
      private boolean stale = true;
      private float ox;
      private float oy;
      private float oz;
      private final Vector3f v = new Vector3f();
      private final Vector3f n = new Vector3f();

      j() {
         for (int var1 = 0; var1 < this.saved.length; var1++) {
            this.saved[var1] = new Matrix4f();
         }
      }

      s.j reset() {
         this.solid.count = 0;
         this.glow.count = 0;
         this.into = this.solid;
         this.m.identity();
         this.depth = 0;
         this.stale = true;
         this.ox = this.oy = this.oz = 0.0F;
         return this;
      }

      s.j push() {
         this.saved[this.depth++].set(this.m);
         return this;
      }

      s.j pop() {
         this.m.set(this.saved[--this.depth]);
         this.stale = true;
         this.ox = this.oy = this.oz = 0.0F;
         return this;
      }

      s.j dirty() {
         this.stale = true;
         return this;
      }

      s.j move(float var1, float var2, float var3) {
         this.m.translate(var1, var2, var3);
         return this;
      }

      s.j rx(float var1) {
         this.m.rotateX(var1);
         return this.dirty();
      }

      s.j ry(float var1) {
         this.m.rotateY(var1);
         return this.dirty();
      }

      s.j rz(float var1) {
         this.m.rotateZ(var1);
         return this.dirty();
      }

      s.j scale(float var1, float var2, float var3) {
         this.m.scale(var1, var2, var3);
         return this.dirty();
      }

      s.j part(class_630 var1) {
         s.part(this.m, var1);
         return this.dirty();
      }

      s.j shine() {
         this.into = this.glow;
         return this;
      }

      s.j matte() {
         this.into = this.solid;
         return this;
      }

      s.j at(float var1, float var2, float var3) {
         this.ox = var1;
         this.oy = var2;
         this.oz = var3;
         return this;
      }

      private void vertex(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
         if (this.stale) {
            this.m.normal(this.normals);
            this.stale = false;
         }

         this.m.transformPosition(this.v.set(var1 + this.ox, var2 + this.oy, var3 + this.oz));
         this.normals.transform(this.n.set(var4, var5, var6));
         float var8 = this.n.length();
         if (var8 > 1.0E-6F) {
            this.n.div(var8);
         }

         this.into.add(this.v.x, this.v.y, this.v.z, this.n.x, this.n.y, this.n.z, var7);
      }

      s.j quad(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13,
         float var14,
         float var15,
         int var16,
         int var17,
         int var18,
         int var19
      ) {
         this.vertex(var1, var2, var3, var13, var14, var15, var16);
         this.vertex(var4, var5, var6, var13, var14, var15, var17);
         this.vertex(var7, var8, var9, var13, var14, var15, var18);
         this.vertex(var10, var11, var12, var13, var14, var15, var19);
         return this;
      }

      s.j facet(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         int var13
      ) {
         float var14 = var4 - var1;
         float var15 = var5 - var2;
         float var16 = var6 - var3;
         float var17 = var7 - var1;
         float var18 = var8 - var2;
         float var19 = var9 - var3;
         float var20 = var15 * var19 - var16 * var18;
         float var21 = var16 * var17 - var14 * var19;
         float var22 = var14 * var18 - var15 * var17;
         if (var20 * (var1 + var4 + var7) + var21 * (var2 + var5 + var8) + var22 * (var3 + var6 + var9) < 0.0F) {
            var20 = -var20;
            var21 = -var21;
            var22 = -var22;
         }

         return this.quad(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var20, var21, var22, var13, var13, var13, var13);
      }

      s.j plate(float var1, float var2, float var3, float var4, float var5, int var6) {
         return this.quad(var1, var2, 0.0F, var3, var2, 0.0F, var3, var4, 0.0F, var1, var4, 0.0F, 0.0F, 0.0F, var5, var6, var6, var6, var6);
      }

      s.j box(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
         this.quad(var1, var2, var3, var4, var2, var3, var4, var5, var3, var1, var5, var3, 0.0F, 0.0F, -1.0F, var7, var7, var7, var7);
         this.quad(var1, var2, var6, var4, var2, var6, var4, var5, var6, var1, var5, var6, 0.0F, 0.0F, 1.0F, var7, var7, var7, var7);
         this.quad(var1, var2, var3, var1, var2, var6, var1, var5, var6, var1, var5, var3, -1.0F, 0.0F, 0.0F, var7, var7, var7, var7);
         this.quad(var4, var2, var3, var4, var2, var6, var4, var5, var6, var4, var5, var3, 1.0F, 0.0F, 0.0F, var7, var7, var7, var7);
         this.quad(var1, var2, var3, var4, var2, var3, var4, var2, var6, var1, var2, var6, 0.0F, -1.0F, 0.0F, var7, var7, var7, var7);
         this.quad(var1, var5, var3, var4, var5, var3, var4, var5, var6, var1, var5, var6, 0.0F, 1.0F, 0.0F, var7, var7, var7, var7);
         return this;
      }

      s.j frustum(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
         float var10 = var8 - var4;
         this.quad(-var1, var4, var2, var1, var4, var2, var5, var8, var6, -var5, var8, var6, 0.0F, var6 - var2, -var10, var9, var9, var9, var9);
         this.quad(-var1, var4, var3, var1, var4, var3, var5, var8, var7, -var5, var8, var7, 0.0F, var3 - var7, var10, var9, var9, var9, var9);
         this.quad(-var1, var4, var2, -var1, var4, var3, -var5, var8, var7, -var5, var8, var6, -var10, var1 - var5, 0.0F, var9, var9, var9, var9);
         this.quad(var1, var4, var2, var1, var4, var3, var5, var8, var7, var5, var8, var6, var10, var1 - var5, 0.0F, var9, var9, var9, var9);
         this.quad(-var5, var8, var6, var5, var8, var6, var5, var8, var7, -var5, var8, var7, 0.0F, 1.0F, 0.0F, var9, var9, var9, var9);
         return this;
      }

      s.j disc(float var1, float var2, int var3, int var4) {
         for (byte var5 = 0; var5 < var3; var5 += 2) {
            float var6 = var5 * (float) (Math.PI * 2) / var3;
            float var7 = (var5 + 1) * (float) (Math.PI * 2) / var3;
            float var8 = (var5 + 2) * (float) (Math.PI * 2) / var3;
            this.quad(
               0.0F,
               0.0F,
               0.0F,
               var1 * (float)Math.cos(var6),
               var1 * (float)Math.sin(var6),
               0.0F,
               var1 * (float)Math.cos(var7),
               var1 * (float)Math.sin(var7),
               0.0F,
               var1 * (float)Math.cos(var8),
               var1 * (float)Math.sin(var8),
               0.0F,
               0.0F,
               0.0F,
               var2,
               var4,
               var4,
               var4,
               var4
            );
         }

         return this;
      }

      s.j tube(float var1, float var2, float var3, int var4, int var5) {
         return this.roundWall(var1, var2, var1, var3, var4, var5);
      }

      s.j roundWall(float var1, float var2, float var3, float var4, int var5, int var6) {
         float var7 = (var1 - var3) / (var4 - var2);

         for (int var8 = 0; var8 < var5; var8++) {
            float var9 = var8 * (float) (Math.PI * 2) / var5;
            float var10 = (var8 + 1) * (float) (Math.PI * 2) / var5;
            float var11 = (float)Math.cos(var9);
            float var12 = (float)Math.sin(var9);
            float var13 = (float)Math.cos(var10);
            float var14 = (float)Math.sin(var10);
            this.vertex(var1 * var11, var1 * var12, var2, var11, var12, var7, var6);
            this.vertex(var1 * var13, var1 * var14, var2, var13, var14, var7, var6);
            this.vertex(var3 * var13, var3 * var14, var4, var13, var14, var7, var6);
            this.vertex(var3 * var11, var3 * var12, var4, var11, var12, var7, var6);
         }

         return this;
      }

      s.j star(float var1, int var2) {
         if (var1 <= 0.02F) {
            return this;
         } else {
            int var3 = var2 & 16777215;
            float var4 = var1 * 0.13F;
            this.quad(var1, 0.0F, 0.0F, 0.0F, var4, 0.0F, -var1, 0.0F, 0.0F, 0.0F, -var4, 0.0F, 0.0F, 0.0F, 1.0F, var3, var2, var3, var2);
            this.quad(var1, 0.0F, 0.0F, 0.0F, 0.0F, var4, -var1, 0.0F, 0.0F, 0.0F, 0.0F, -var4, 0.0F, 1.0F, 0.0F, var3, var2, var3, var2);
            this.quad(0.0F, var1, 0.0F, var4, 0.0F, 0.0F, 0.0F, -var1, 0.0F, -var4, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, var3, var2, var3, var2);
            this.quad(0.0F, var1, 0.0F, 0.0F, 0.0F, var4, 0.0F, -var1, 0.0F, 0.0F, 0.0F, -var4, 1.0F, 0.0F, 0.0F, var3, var2, var3, var2);
            this.quad(0.0F, 0.0F, var1, var4, 0.0F, 0.0F, 0.0F, 0.0F, -var1, -var4, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, var3, var2, var3, var2);
            this.quad(0.0F, 0.0F, var1, 0.0F, var4, 0.0F, 0.0F, 0.0F, -var1, 0.0F, -var4, 0.0F, 1.0F, 0.0F, 0.0F, var3, var2, var3, var2);
            return this;
         }
      }
   }

   private record m(int face, int rim, int ink, String[] sign) {
   }

   private static final class n {
      float[] position = new float[12288];
      float[] normal = new float[12288];
      int[] colour = new int[4096];
      int count;

      void add(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
         if (this.count == this.colour.length) {
            this.position = Arrays.copyOf(this.position, this.position.length * 2);
            this.normal = Arrays.copyOf(this.normal, this.normal.length * 2);
            this.colour = Arrays.copyOf(this.colour, this.colour.length * 2);
         }

         int var8 = this.count++ * 3;
         this.position[var8] = var1;
         this.position[var8 + 1] = var2;
         this.position[var8 + 2] = var3;
         this.normal[var8] = var4;
         this.normal[var8 + 1] = var5;
         this.normal[var8 + 2] = var6;
         this.colour[this.count - 1] = var7;
      }

      void emit(class_4665 var1, class_4588 var2, int var3, int var4) {
         for (int var5 = 0; var5 < this.count; var5++) {
            int var6 = var5 * 3;
            var2.method_56824(var1, this.position[var6] / 16.0F, this.position[var6 + 1] / 16.0F, this.position[var6 + 2] / 16.0F)
               .method_39415(this.colour[var5])
               .method_22913(0.5F, 0.5F)
               .method_22922(var4)
               .method_60803(var3)
               .method_60831(var1, this.normal[var6], this.normal[var6 + 1], this.normal[var6 + 2]);
         }
      }
   }
}
