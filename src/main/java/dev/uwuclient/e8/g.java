package dev.uwuclient.e8;

import dev.uwuclient.qo;
import dev.uwuclient.opt.EnumValues;
import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_12079.class_10726;

public enum g {
   OWN("own", "Your skin", "Yours", "Your own skin, with its outer layer in real 3D", false, 1.0F, g.u.PLAIN, -4222985),
   EGIRL(
      "egirl", "E-Girl", "Original", "Split-dye hair down her back, a choker and platform boots", true, 0.95F, new g.u(1.0F, 0.92F, 0.92F, 0.9F, 0.9F), -546605
   ),
   STARGAZER(
      "stargazer",
      "Stargazer",
      "Original",
      "A hooded mage, stars stitched into the cloak, eyes that glow",
      false,
      1.04F,
      new g.u(1.0F, 1.07F, 1.08F, 1.02F, 1.02F),
      -3561473
   ),
   SHINOBI(
      "shinobi",
      "Shinobi",
      "Original",
      "Hood and mask, a headband in the wind, a sword across the back",
      false,
      1.0F,
      new g.u(0.98F, 0.95F, 0.94F, 0.95F, 0.95F),
      -4883457
   ),
   PETER_GRIFFIN(
      "peter_griffin", "Peter Griffin", "Icon", "A round belly, wire glasses, a cleft chin and rolled-up sleeves", false, 1.0F, g.u.PLAIN, -9262216, true
   ),
   SPIDERMAN(
      "spiderman", "Spider-Man", "Icon", "Tom Holland's Homecoming suit, a detailed face and a removable cloth mask", false, 0.96F, g.u.PLAIN, -2806984, true
   ),
   MARIO("mario", "Mario", "Icon", "Tiny voxels, a round nose, a scalloped moustache and stitched blue overalls", false, 0.84F, g.u.PLAIN, -1235664, true),
   PIKACHU("pikachu", "Pikachu", "Icon", "Black-tipped ears, red cheek pouches and a solid lightning-bolt tail", false, 0.5F, g.u.PLAIN, -403385, true),
   SPONGEBOB("spongebob", "SpongeBob", "Icon", "A tiny-voxel sponge, bright blue eyes, a big smile and square pants", true, 0.76F, g.u.PLAIN, -6837, true),
   UWU_GIRL("uwu_girl", "E-Girl 2", "Icon", "The UwU Girl: wavy brown hair, a pink cat headset and a soft grey hoodie", true, 0.96F, g.u.PLAIN, -1261359, true);

   static final class_2960 SPIDER_FACE_TEXTURE = qo.id("textures/skins3d/spiderman_unmasked.png");
   static final class_2960 SPIDER_FACE_MODEL = qo.id("models/skins3d/spiderman_unmasked.vxm");
   static final class_2960 SPIDER_SHELL_MODEL = qo.id("models/skins3d/spiderman_mask_shell.vxm");
   static final class_2960 SPIDER_DROP_MODEL = qo.id("models/skins3d/spiderman_mask_dropped.vxm");
   public final String key;
   public final String label;
   public final String family;
   public final String description;
   public final boolean slim;
   public final float height;
   public final g.u build;
   public final int accent;
   private final class_2960 texture;
   private final class_2960 voxelModel;
   private class_8685 lastIn;
   private class_8685 lastOut;

   private g(String var3, String var4, String var5, String var6, boolean var7, float var8, g.u var9, int var10) {
      this(var3, var4, var5, var6, var7, var8, var9, var10, false);
   }

   private g(String var3, String var4, String var5, String var6, boolean var7, float var8, g.u var9, int var10, boolean var11) {
      this.key = var3;
      this.label = var4;
      this.family = var5;
      this.description = var6;
      this.slim = var7;
      this.height = var8;
      this.build = var9;
      this.accent = var10;
      this.texture = var3.equals("own") ? null : qo.id("textures/skins3d/" + var3 + ".png");
      this.voxelModel = var11 ? qo.id("models/skins3d/" + var3 + ".vxm") : null;
   }

   public class_2960 texture() {
      return this == SPIDERMAN && j.unmasked() ? SPIDER_FACE_TEXTURE : this.texture;
   }

   public class_2960 voxelModel() {
      return this == SPIDERMAN && j.unmasked() ? SPIDER_FACE_MODEL : this.voxelModel;
   }

   public static class_2960 voxelModel(class_2960 var0) {
      if (var0.equals(SPIDER_FACE_TEXTURE)) {
         return SPIDER_FACE_MODEL;
      } else {
         for (g var4 : (g[])((g[])EnumValues.values(g.class))) {
            if (var0.equals(var4.texture)) {
               return var4.voxelModel;
            }
         }

         return null;
      }
   }

   public static g sculpted(class_2960 var0) {
      if (var0.equals(SPIDER_FACE_TEXTURE)) {
         return SPIDERMAN;
      } else {
         for (g var4 : (g[])((g[])EnumValues.values(g.class))) {
            if (var4.voxelModel != null && var0.equals(var4.texture)) {
               return var4;
            }
         }

         return null;
      }
   }

   static boolean spiderTexture(class_2960 var0) {
      return var0.equals(SPIDERMAN.texture) || var0.equals(SPIDER_FACE_TEXTURE);
   }

   public class_8685 dress(class_8685 var1) {
      class_2960 var2 = this.texture();
      if (var2 == null) {
         return var1;
      } else {
         if (var1 != this.lastIn || this.lastOut == null || !this.lastOut.comp_1626().comp_3627().equals(var2)) {
            class_10726 var3 = new class_10726(qo.id("skins3d/" + this.key + (var2.equals(SPIDER_FACE_TEXTURE) ? "_unmasked" : "")), var2);
            this.lastOut = new class_8685(
               var3, var1.comp_1627(), var1.comp_1628(), this.slim ? class_7920.field_41122 : class_7920.field_41123, var1.comp_1630()
            );
            this.lastIn = var1;
         }

         return this.lastOut;
      }
   }

   public static String[] labels() {
      g[] var0 = (g[])((g[])EnumValues.values(g.class));
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].label;
      }

      return var1;
   }

   public static g byLabel(String var0) {
      for (g var4 : (g[])((g[])EnumValues.values(g.class))) {
         if (var4.label.equals(var0)) {
            return var4;
         }
      }

      return OWN;
   }

   public static g byKey(String var0) {
      for (g var4 : (g[])((g[])EnumValues.values(g.class))) {
         if (var4.key.equalsIgnoreCase(var0) || var4.label.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return null;
   }

   public record u(float headWidth, float headHeight, float headDepth, float bodyWidth, float bodyDepth, float legWidth, float legDepth) {
      public static final g.u PLAIN = new g.u(1.0F, 1.0F, 1.0F, 1.0F, 1.0F);

      public u(float var1, float var2, float var3, float var4, float var5) {
         this(var1, var1, var1, var2, var3, var4, var5);
      }

      public float scale(float var1) {
         return var1 * 32.0F / (24.0F + 8.0F * this.headHeight);
      }
   }
}
