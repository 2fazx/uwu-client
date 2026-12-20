package dev.uwuclient.o0;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ei.q;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10055;
import net.minecraft.class_310;
import net.minecraft.class_4050;
import net.minecraft.class_591;
import net.minecraft.class_746;

public final class r {
   private static final w RIG = new w();
   private static final b.r MESH = new b.r();
   private static final float[] HEAD = new float[7];
   private static boolean built;
   private static i devDesign;

   private r() {
   }

   public static m module() {
      return y.CHRISTMAS_HAT;
   }

   public static boolean wears(class_10055 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return module().wearing()
         && var1 != null
         && var0.field_53528 == var1.method_5628()
         && !var0.field_53333
         && !var0.field_53542
         && !var0.method_62613(class_4050.field_18078)
         && !B0.m86(var0);
   }

   static b.r update(class_10055 var0, class_591 var1) {
      m var2 = module();
      i var3 = devDesign != null ? devDesign : var2.selected();
      boolean var4 = RIG.update(var0, var2.floppy.enabled(), var3);
      if (!var4 && built) {
         return MESH;
      } else {
         built = true;
         q.bounds(var1, var0, HEAD);
         MESH.clear();
         b.build(MESH, var3, HEAD, RIG, var2.colour.get());
         return MESH;
      }
   }

   public static void raise(class_10055 var0, float[] var1) {
      if (wears(var0)) {
         i var2 = devDesign != null ? devDesign : module().selected();
         float var3 = (var1[3] - var1[0]) / 2.0F;
         float var4 = (var1[5] - var1[2]) / 2.0F;
         float var5 = Math.max(0.8F, Math.min(1.45F, Math.min(var3, var4) / 4.5F));

         float var6 = switch (var2) {
            case SANTA, FROST -> 7.5F;
            case ELF -> 9.5F;
            case REINDEER -> 8.0F;
            case BEANIE -> 6.0F;
         };
         var1[1] -= var6 * var5;
      }
   }

   public static void preview(boolean var0) {
      if (var0) {
         RIG.kick(0.0F, -2.5F, 5.5F);
      } else {
         RIG.kick(7.5F, 1.2F, 0.0F);
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "design":
            devDesign = var1[1].equals("off") ? null : i.byLabel(var1[1]);
            break;
         case "shake":
            preview(false);
            break;
         case "hop":
            preview(true);
            break;
         default:
            qo.LOGGER
               .info(
                  "Christmas hat: {} quads {} lean {} {}",
                  new Object[]{devDesign != null ? devDesign.label : module().selected().label, MESH.vertices / 4, RIG.leanX, RIG.leanZ}
               );
      }
   }
}
