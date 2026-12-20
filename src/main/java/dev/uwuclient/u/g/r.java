package dev.uwuclient.u.g;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.random.RandomGenerator;
import org.joml.Vector3f;

public final class r {
   public final z rig;
   public final List<j> clips;
   private final Map<String, j> byName = new HashMap<>();

   private r(z var1, List<j> var2) {
      this.rig = var1;
      this.clips = List.copyOf(var2);

      for (j var4 : var2) {
         this.byName.put(var4.name, var4);
      }
   }

   public static r load(InputStream var0, String var1) throws IOException {
      return read(new String(var0.readAllBytes(), StandardCharsets.UTF_8), var1);
   }

   public j clip(String var1) {
      return this.byName.get(var1);
   }

   public List<j> of(j.o var1) {
      ArrayList var2 = new ArrayList();

      for (j var4 : this.clips) {
         if (var4.sort == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public j pick(j.o var1, boolean var2, float var3, j var4, RandomGenerator var5) {
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (j var9 : this.clips) {
         if (var9.sort == var1) {
            (var9.rare ? var7 : var6).add(var9);
         }
      }

      ArrayList<j> var13 = !var2 || var7.isEmpty() || !var6.isEmpty() && !(var5.nextFloat() < var3) ? var6 : var7;
      if (var13.isEmpty()) {
         return null;
      } else {
         if (var13.size() > 1) {
            var13.remove(var4);
         }

         float var14 = 0.0F;

         for (j var11 : var13) {
            var14 += var11.weight;
         }

         float var15 = var5.nextFloat() * var14;

         for (j var12 : var13) {
            var15 -= var12.weight;
            if (var15 <= 0.0F) {
               return var12;
            }
         }

         return (j)var13.getLast();
      }
   }

   public static r read(String var0, String var1) {
      z var2 = new z();
      HashMap var3 = new HashMap();
      ArrayList<j> var4 = new ArrayList();
      r.s var5 = null;
      String[] var6 = var0.split("\r?\n");

      for (int var7 = 0; var7 < var6.length; var7++) {
         String var8 = var6[var7];
         int var9 = var8.indexOf(35);
         if (var9 >= 0) {
            var8 = var8.substring(0, var9);
         }

         var8 = var8.strip();
         if (!var8.isEmpty()) {
            String[] var10 = var8.split("\\s+");

            try {
               String var11 = var10[0].toLowerCase(Locale.ROOT);
               if (!Character.isDigit(var11.charAt(0)) && var11.charAt(0) != '.' && var11.charAt(0) != '-') {
                  switch (var11) {
                     case "fist":
                        var2.fist.set(f(var10, 1), f(var10, 2), f(var10, 3));
                        break;
                     case "forearm":
                        var2.yaw = f(var10, 1);
                        var2.pitch = f(var10, 2);
                        break;
                     case "twist":
                        var2.twist = f(var10, 1);
                        break;
                     case "reach":
                        var2.reach = f(var10, 1);
                        break;
                     case "look":
                        var2.lean = f(var10, 1);
                        var2.tilt = f(var10, 2);
                        var2.face = f(var10, 3);
                        break;
                     case "axes":
                        var2.along.set(f(var10, 1), f(var10, 2), f(var10, 3));
                        var2.flat.set(f(var10, 4), f(var10, 5), f(var10, 6));
                        break;
                     case "hold":
                        var2.hold.set(f(var10, 1), f(var10, 2), f(var10, 3));
                        break;
                     case "grip":
                        var2.grip.set(f(var10, 1), f(var10, 2), f(var10, 3));
                        break;
                     case "scale":
                        var2.scale = f(var10, 1);
                        break;
                     case "spin":
                        var2.spinAt.set(f(var10, 1), f(var10, 2), f(var10, 3));
                        break;
                     case "tumble":
                        var2.tumbleAt.set(f(var10, 1), f(var10, 2), f(var10, 3));
                        break;
                     case "roll":
                        var2.rollAt.set(f(var10, 1), f(var10, 2), f(var10, 3));
                        break;
                     case "spring":
                        var2.springHz = f(var10, 1);
                        var2.springZeta = f(var10, 2);
                        break;
                     case "elbow":
                        var2.elbow.set(f(var10, 1), f(var10, 2), f(var10, 3));
                        if (var10.length > 4) {
                           var2.elbowHz = f(var10, 4);
                           var2.elbowZeta = f(var10, 5);
                        }
                        break;
                     case "fly":
                        if (var5 == null) {
                           throw new IllegalArgumentException("a toss outside a clip");
                        }

                        var5.fly(var10);
                        break;
                     case "assembly":
                        String var21 = var10[1];

                        var2.assembly = switch (var21) {
                           case "butterfly" -> i.butterfly(f(var10, 2), f(var10, 3), f(var10, 4), f(var10, 5));
                           case "folding" -> i.folding((int)f(var10, 2), (int)f(var10, 3));
                           case "rigid" -> i.RIGID;
                           default -> throw new IllegalArgumentException("assembly " + var10[1]);
                        };
                        break;
                     case "rest":
                        for (byte var20 = 1; var20 + 1 < var10.length; var20 += 2) {
                           var2.rest[channel(var10[var20])] = Float.parseFloat(var10[var20 + 1]);
                        }
                        break;
                     case "pose":
                        LinkedHashMap var14 = new LinkedHashMap();

                        for (int var15 = 2; var15 < var10.length; var15++) {
                           if (var10[var15].startsWith("@")) {
                              var14.putAll(known(var3, var10[var15].substring(1)));
                           } else {
                              var14.put(channel(var10[var15]), Float.parseFloat(var10[var15 + 1]));
                              var15++;
                           }
                        }

                        var3.put(var10[1], var14);
                        break;
                     case "clip":
                        if (var5 != null) {
                           var4.add(var5.finish(var2));
                        }

                        var5 = new r.s(var10);
                        break;
                     case "sound":
                        if (var5 == null) {
                           throw new IllegalArgumentException("a sound outside a clip");
                        }

                        var5.sounds.add(new j.k(f(var10, 1), var10[2], var10.length > 3 ? f(var10, 3) : 1.0F, var10.length > 4 ? f(var10, 4) : 1.0F));
                        break;
                     default:
                        throw new IllegalArgumentException("unknown word " + var10[0]);
                  }
               } else {
                  if (var5 == null) {
                     throw new IllegalArgumentException("a key outside a clip");
                  }

                  var5.key(var10, var3);
               }
            } catch (RuntimeException var16) {
               throw new IllegalArgumentException(var1 + " line " + (var7 + 1) + ": " + var16.getMessage() + " (" + var6[var7].strip() + ")", var16);
            }
         }
      }

      if (var5 != null) {
         var4.add(var5.finish(var2));
      }

      var2.prepare();

      for (j var19 : var4) {
         var19.bake(var2.springHz, var2.springZeta, var2.rest);
      }

      return new r(var2, var4);
   }

   private static float f(String[] var0, int var1) {
      if (var1 >= var0.length) {
         throw new IllegalArgumentException("a number is missing");
      } else {
         return Float.parseFloat(var0[var1]);
      }
   }

   private static int channel(String var0) {
      int var1 = d.of(var0);
      if (var1 < 0) {
         throw new IllegalArgumentException("unknown channel " + var0);
      } else {
         return var1;
      }
   }

   private static Map<Integer, Float> known(Map<String, Map<Integer, Float>> var0, String var1) {
      Map var2 = (Map)var0.get(var1);
      if (var2 == null) {
         throw new IllegalArgumentException("unknown pose " + var1);
      } else {
         return var2;
      }
   }

   private static final class s {
      final String name;
      final j.o sort;
      final float length;
      boolean rare;
      float weight = 1.0F;
      float strike = -1.0F;
      float springHz = Float.NaN;
      float springZeta = Float.NaN;
      String label = "";
      final List<j.k> sounds = new ArrayList<>();
      final List<j.q> flights = new ArrayList<>();
      final j.x[] tracks = new j.x[18];

      s(String[] var1) {
         this.name = var1[1];
         this.sort = j.o.valueOf(var1[2].toUpperCase(Locale.ROOT));
         this.length = r.f(var1, 3);

         for (int var2 = 4; var2 < var1.length; var2++) {
            String var3 = var1[var2];
            switch (var3) {
               case "rare":
                  this.rare = true;
                  break;
               case "weight":
                  this.weight = r.f(var1, ++var2);
                  break;
               case "strike":
                  this.strike = r.f(var1, ++var2);
                  break;
               case "spring":
                  this.springHz = r.f(var1, ++var2);
                  this.springZeta = r.f(var1, ++var2);
                  break;
               case "label":
                  this.label = String.join(" ", Arrays.copyOfRange(var1, var2 + 1, var1.length));
                  var2 = var1.length;
                  break;
               default:
                  throw new IllegalArgumentException("unknown clip word " + var1[var2]);
            }
         }
      }

      void key(String[] var1, Map<String, Map<Integer, Float>> var2) {
         float var3 = Float.parseFloat(var1[0]);
         if (!(var3 < 0.0F) && !(var3 > this.length + 1.0E-4F)) {
            for (int var4 = 1; var4 < var1.length; var4++) {
               if (var1[var4].startsWith("@")) {
                  for (Entry var6 : r.known(var2, var1[var4].substring(1)).entrySet()) {
                     this.track((Integer)var6.getKey()).put(var3, (Float)var6.getValue());
                  }
               } else {
                  if (var4 + 1 >= var1.length) {
                     throw new IllegalArgumentException("channel " + var1[var4] + " has no value");
                  }

                  this.track(r.channel(var1[var4])).put(var3, Float.parseFloat(var1[var4 + 1]));
                  var4++;
               }
            }
         } else {
            throw new IllegalArgumentException("a key outside the clip's " + this.length + " s");
         }
      }

      void fly(String[] var1) {
         float var2 = r.f(var1, 1);
         float var3 = r.f(var1, 2);
         float var4 = r.f(var1, 3);
         if (!(var2 < 0.0F) && !(var3 > this.length + 1.0E-4F) && !(var3 - var2 < 0.05F)) {
            if (var4 <= 0.0F) {
               throw new IllegalArgumentException("a toss must rise");
            } else {
               for (j.q var6 : this.flights) {
                  if (var2 < var6.to() && var3 > var6.from()) {
                     throw new IllegalArgumentException("tosses overlap");
                  }
               }

               float var13 = 0.0F;
               float var14 = 0.0F;
               float var7 = 0.0F;
               Vector3f var8 = null;

               for (byte var9 = 4; var9 < var1.length; var9 += 2) {
                  if (var1[var9].equals("at")) {
                     var8 = new Vector3f(r.f(var1, var9 + 1), r.f(var1, var9 + 2), r.f(var1, var9 + 3));
                     var9 += 2;
                  } else {
                     float var10 = r.f(var1, var9 + 1);
                     if (var10 != Math.round(var10)) {
                        throw new IllegalArgumentException("a toss turns whole turns only");
                     }

                     String var11 = var1[var9];
                     switch (var11) {
                        case "tb":
                           var13 = var10;
                           break;
                        case "sp":
                           var14 = var10;
                           break;
                        case "rl":
                           var7 = var10;
                           break;
                        default:
                           throw new IllegalArgumentException("a toss turns tb, sp or rl, not " + var1[var9]);
                     }
                  }
               }

               this.flights.add(new j.q(var2, var3, var4, var13, var14, var7, var8));
               this.flights.sort(Comparator.comparingDouble(j.q::from));
            }
         } else {
            throw new IllegalArgumentException("a toss must fly at least 0.05 s within the clip's " + this.length + " s");
         }
      }

      private j.x track(int var1) {
         if (this.tracks[var1] == null) {
            this.tracks[var1] = new j.x();
         }

         return this.tracks[var1];
      }

      j finish(z var1) {
         j var2 = new j(
            this.name, this.sort, this.length, this.rare, this.weight, this.label, this.sounds, this.flights, this.strike, this.springHz, this.springZeta
         );

         for (int var3 = 0; var3 < 18; var3++) {
            j.x var4 = this.tracks[var3];
            if (var4 != null) {
               if (!var4.has(0.0F)) {
                  var4.put(0.0F, var1.rest[var3]);
               }

               if (!var4.has(this.length)) {
                  float var5 = var4.keys.getLast()[1];
                  var4.put(this.length, d.turn(var3) ? Math.round(var5 / 360.0F) * 360.0F : var1.rest[var3]);
               }

               int var7 = var4.keys.size();
               var2.times[var3] = new float[var7];
               var2.values[var3] = new float[var7];

               for (int var6 = 0; var6 < var7; var6++) {
                  var2.times[var3][var6] = var4.keys.get(var6)[0];
                  var2.values[var3][var6] = var4.keys.get(var6)[1];
               }
            }
         }

         return var2;
      }
   }
}