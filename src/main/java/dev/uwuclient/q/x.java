package dev.uwuclient.q;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.uwuclient.qo;
import dev.uwuclient.ex.t;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.class_2818;
import net.minecraft.class_638;
import net.minecraft.class_1011.class_1012;
import net.minecraft.class_2902.class_2903;
import org.lwjgl.system.MemoryUtil;

public final class x {
   static final float MORPH_SECONDS = 0.85F;
   private static final List<x> ALL = new CopyOnWriteArrayList<>();
   private static final ExecutorService BUILDER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client area outlines");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private final String name;
   private final b style = new b();
   private List<s.t> requested = List.of();
   private float requestedRoundness = Float.NaN;
   private CompletableFuture<s> building;
   private int generation;
   private long[] markers = new long[0];
   x.e current = new x.e(s.EMPTY);
   x.e target;
   x.e queued;
   float morph;

   public x(String var1) {
      this.name = var1;
      ALL.add(this);
   }

   static List<x> all() {
      return ALL;
   }

   public String name() {
      return this.name;
   }

   public b style() {
      return this.style;
   }

   public void show(List<s.t> var1) {
      ArrayList var2 = new ArrayList(var1);
      var2.sort(Comparator.comparingInt(s.t::minX).thenComparingInt(s.t::minZ).thenComparingInt(s.t::maxX).thenComparingInt(s.t::maxZ));
      float var3 = this.style.roundness;
      if (!var2.equals(this.requested) || var3 != this.requestedRoundness) {
         this.requested = List.copyOf(var2);
         this.requestedRoundness = var3;
         int var4 = ++this.generation;
         if (var2.isEmpty()) {
            this.building = CompletableFuture.completedFuture(s.EMPTY);
         } else {
            List var5 = this.requested;
            this.building = CompletableFuture.<s>supplyAsync(() -> s.build(var5, var3), BUILDER).exceptionally(var2x -> {
               if (var4 == this.generation) {
                  qo.LOGGER.error("uwu client area highlight '{}': the outline could not be built", this.name, var2x);
               }

               return null;
            });
         }
      }
   }

   public void clear() {
      this.generation++;
      this.building = null;
      this.requested = List.of();
      this.requestedRoundness = Float.NaN;
      this.markers = new long[0];
      this.drop(this.queued);
      this.drop(this.target);
      this.drop(this.current);
      this.queued = null;
      this.target = null;
      this.current = new x.e(s.EMPTY);
      this.morph = 0.0F;
   }

   public void markers(long[] var1) {
      this.markers = var1.length == 0 ? new long[0] : Arrays.copyOf(var1, var1.length);
   }

   long[] markers() {
      return this.markers;
   }

   public List<s.z> parts() {
      x.e var1 = this.queued != null ? this.queued : (this.target != null ? this.target : this.current);
      return var1.shape.components();
   }

   public boolean active() {
      return !this.current.shape.isEmpty() || this.target != null || this.queued != null || this.building != null || this.markers.length > 0;
   }

   void update(class_638 var1, float var2) {
      if (this.style.roundness != this.requestedRoundness && !this.requested.isEmpty()) {
         List var3 = this.requested;
         this.requested = List.of();
         this.show(var3);
      }

      CompletableFuture var5 = this.building;
      if (var5 != null && var5.isDone()) {
         this.building = null;
         s var4 = (s)var5.getNow(null);
         if (var4 != null) {
            this.offer(var4, var1);
         }
      }

      if (this.target == null && this.queued != null) {
         if (!this.queued.shape.sameAs(this.current.shape) && (!this.queued.shape.isEmpty() || !this.current.shape.isEmpty())) {
            this.target = this.queued;
            this.morph = 0.0F;
         } else {
            this.drop(this.queued);
         }

         this.queued = null;
      }

      if (this.target != null) {
         float var6 = t.reduced() ? 1.35F : 1.0F;
         this.morph += var2 * var6 / 0.85F;
         if (this.morph >= 1.0F) {
            this.drop(this.current);
            this.current = this.target;
            this.target = null;
            this.morph = 0.0F;
         }
      }

      this.current.follow(var1, var2);
      if (this.target != null) {
         this.target.follow(var1, var2);
      }
   }

   private void offer(s var1, class_638 var2) {
      x.e var3 = this.queued != null ? this.queued : (this.target != null ? this.target : this.current);
      if (!var1.sameAs(var3.shape) && (!var1.isEmpty() || !var3.shape.isEmpty())) {
         this.drop(this.queued);
         this.queued = new x.e(var1);
         float[] var4 = ground(var1, var2, Float.NaN, Float.NaN);
         this.queued.plate = this.queued.plateTarget = var4[0];
         this.queued.top = this.queued.topTarget = var4[1];
      }
   }

   private void drop(x.e var1) {
      if (var1 != null) {
         var1.close();
      }
   }

   static float[] ground(s var0, class_638 var1, float var2, float var3) {
      float var4 = Float.isNaN(var2) ? (var1 == null ? 63.0F : var1.method_8615()) : var2;
      float var5 = Float.isNaN(var3) ? var4 + 64.0F : var3;
      if (var1 != null && !var0.isEmpty()) {
         List var6 = var0.chunks();
         int var7 = var6.size() <= 256 ? 4 : (var6.size() <= 1024 ? 2 : 1);
         int var8 = Math.max(1, var6.size() / 4096);
         float[] var9 = new float[(var6.size() / var8 + 1) * var7 * var7];
         int var10 = 0;
         float var11 = -Float.MAX_VALUE;
         int var12 = 16 / var7;

         for (int var13 = 0; var13 < var6.size(); var13 += var8) {
            int[] var14 = (int[])var6.get(var13);
            class_2818 var15 = var1.method_2935().method_12126(var14[0], var14[1], false);
            if (var15 != null && !var15.method_12223()) {
               for (int var16 = var12 / 2; var16 < 16; var16 += var12) {
                  for (int var17 = var12 / 2; var17 < 16; var17 += var12) {
                     var9[var10++] = var15.method_12005(class_2903.field_13203, var17, var16) + 1;
                     var11 = Math.max(var11, (float)(var15.method_12005(class_2903.field_13202, var17, var16) + 1));
                  }
               }
            }
         }

         if (var10 == 0) {
            return new float[]{var4, var5};
         } else {
            Arrays.sort(var9, 0, var10);
            return new float[]{var9[var10 / 2], var11};
         }
      } else {
         return new float[]{var4, var5};
      }
   }

   static final class e {
      final s shape;
      float plate = Float.NaN;
      float plateTarget = Float.NaN;
      float top = Float.NaN;
      float topTarget = Float.NaN;
      private float sinceLook;
      private GpuTexture nearest;
      private GpuTexture pieces;
      private GpuTextureView nearestView;
      private GpuTextureView piecesView;

      e(s var1) {
         this.shape = var1;
      }

      void follow(class_638 var1, float var2) {
         if (!this.shape.isEmpty()) {
            this.sinceLook += var2;
            if (this.sinceLook > 1.0F || Float.isNaN(this.plateTarget)) {
               this.sinceLook = 0.0F;
               float[] var3 = x.ground(this.shape, var1, this.plateTarget, this.topTarget);
               this.plateTarget = var3[0];
               this.topTarget = var3[1];
            }

            float var4 = Math.min(1.0F, var2 * 2.5F);
            this.plate = Float.isNaN(this.plate) ? this.plateTarget : this.plate + (this.plateTarget - this.plate) * var4;
            this.top = Float.isNaN(this.top) ? this.topTarget : Math.max(this.topTarget, this.top + (this.topTarget - this.top) * var4);
         }
      }

      boolean uploaded() {
         return this.nearestView != null;
      }

      void upload(GpuDevice var1, CommandEncoder var2) {
         if (this.nearestView == null && !this.shape.isEmpty()) {
            s var3 = this.shape;
            this.nearest = var1.createTexture(() -> "uwu client area grid", 5, TextureFormat.RGBA8, var3.gridX, var3.gridZ, 1, 1);
            this.nearestView = var1.createTextureView(this.nearest);
            int var4 = var3.primitiveRows();
            this.pieces = var1.createTexture(() -> "uwu client area outline", 5, TextureFormat.RGBA8, 256, var4, 1, 1);
            this.piecesView = var1.createTextureView(this.pieces);
            write(var2, this.nearest, var3.nearestBytes(), var3.gridX, var3.gridZ);
            write(var2, this.pieces, var3.primitiveBytes(), 256, var4);
         }
      }

      private static void write(CommandEncoder var0, GpuTexture var1, byte[] var2, int var3, int var4) {
         ByteBuffer var5 = MemoryUtil.memAlloc(var2.length);

         try {
            var5.put(var2).flip();
            var0.writeToTexture(var1, var5, class_1012.field_4997, 0, 0, 0, 0, var3, var4);
         } finally {
            MemoryUtil.memFree(var5);
         }
      }

      GpuTextureView nearestView() {
         return this.nearestView;
      }

      GpuTextureView piecesView() {
         return this.piecesView;
      }

      void close() {
         if (this.nearestView != null) {
            this.nearestView.close();
            this.nearest.close();
            this.piecesView.close();
            this.pieces.close();
            this.nearestView = null;
            this.piecesView = null;
            this.nearest = null;
            this.pieces = null;
         }
      }
   }
}
