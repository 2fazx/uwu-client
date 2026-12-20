package dev.uwuclient.oz;

import dev.uwuclient.qo;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4fc;

enum d {
   WATCH("watch"),
   CAR("car"),
   CASH("cash"),
   BITCOIN("bitcoin"),
   LAPTOP("laptop"),
   DICE("dice");

   private static final String DIRECTORY = "emotes/props/";
   private static final int MAGIC = 1279349328;
   private static final int STRIDE = 8;
   private final String name;
   private List<d.z> batches;

   private d(String var3) {
      this.name = var3;
   }

   void submit(class_4587 var1, class_11659 var2, Matrix4fc var3, int var4, int var5) {
      if (this.batches == null) {
         try {
            this.batches = this.load();
         } catch (IOException var8) {
            qo.LOGGER.warn("Could not load LARP emote prop {}", this.name, var8);
            this.batches = List.of();
         }
      }

      var1.method_22903();
      var1.method_22905(0.0625F, 0.0625F, 0.0625F);
      var1.method_34425(var3);

      for (d.z var7 : this.batches) {
         var2.method_73483(var1, var7.renderType, (var3x, var4x) -> var7.emit(var3x, var4x, var4, var5));
      }

      var1.method_22909();
   }

   private List<d.z> load() throws IOException {
      String var1 = "/assets/uwuclient/emotes/props/" + this.name + ".mesh.gz";

      ArrayList var16;
      try (InputStream var2 = d.class.getResourceAsStream(var1)) {
         if (var2 == null) {
            throw new IOException("Missing " + var1);
         }

         try (DataInputStream var3 = new DataInputStream(new GZIPInputStream(var2))) {
            if (var3.readInt() != 1279349328) {
               throw new IOException("Invalid mesh header");
            }

            int var4 = var3.readUnsignedShort();
            ArrayList var5 = new ArrayList(var4);

            for (int var6 = 0; var6 < var4; var6++) {
               short var7 = var3.readShort();
               int var8 = var3.readInt();
               int var9 = var3.readInt();
               if (var9 <= 0 || var9 % 3 != 0 || var9 > 100000) {
                  throw new IOException("Invalid triangle count");
               }

               float[] var10 = new float[var9 * 8];

               for (int var11 = 0; var11 < var10.length; var11++) {
                  var10[var11] = var3.readFloat();
               }

               String var17 = var7 < 0 ? "textures/knife/white.png" : "emotes/props/" + this.name + "_" + var7 + ".png";
               var5.add(new d.z(class_12249.method_75994(qo.id(var17)), var8, var10));
            }

            var16 = var5;
         }
      }

      return var16;
   }

   private record z(class_1921 renderType, int color, float[] vertices) {
      void emit(class_4665 var1, class_4588 var2, int var3, int var4) {
         for (byte var5 = 0; var5 < this.vertices.length; var5 += 24) {
            this.vertex(var1, var2, var5, var3, var4);
            this.vertex(var1, var2, var5 + 8, var3, var4);
            this.vertex(var1, var2, var5 + 16, var3, var4);
            this.vertex(var1, var2, var5 + 16, var3, var4);
         }
      }

      private void vertex(class_4665 var1, class_4588 var2, int var3, int var4, int var5) {
         var2.method_56824(var1, this.vertices[var3], this.vertices[var3 + 1], this.vertices[var3 + 2])
            .method_39415(this.color)
            .method_22913(this.vertices[var3 + 6], this.vertices[var3 + 7])
            .method_22922(var5)
            .method_60803(var4)
            .method_60831(var1, this.vertices[var3 + 3], this.vertices[var3 + 4], this.vertices[var3 + 5]);
      }
   }
}
