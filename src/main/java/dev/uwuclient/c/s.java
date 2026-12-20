package dev.uwuclient.c;

import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryUtil;

final class s implements AutoCloseable {
   static final int KIND_EDGE = 0;
   static final int KIND_FACE = 1;
   static final int KIND_TRACER = 2;
   static final int KIND_LINE = 3;
   static final int KIND_DOT = 4;
   static final int KIND_FILL = 5;
   static final int KIND_GLOW = 6;
   static final int KIND_ARROW = 7;
   static final int VERTEX = 100;
   static final int QUAD = 400;
   private ByteBuffer vertices = MemoryUtil.memAlloc(409600);
   private int vertexCount;
   private ByteBuffer lines = MemoryUtil.memAlloc(102400);
   private int lineVertexCount;
   private boolean toLines;
   private float boxX0;
   private float boxY0;
   private float boxZ0;
   private float boxX1;
   private float boxY1;
   private float boxZ1;
   private float self;

   void reset() {
      this.vertices.clear();
      this.vertexCount = 0;
      this.lines.clear();
      this.lineVertexCount = 0;
      this.noBox();
   }

   int quads() {
      return (this.vertexCount + this.lineVertexCount) / 4;
   }

   int boxQuads() {
      return this.vertexCount / 4;
   }

   int lineQuads() {
      return this.lineVertexCount / 4;
   }

   ByteBuffer boxData() {
      return this.vertices.duplicate().flip();
   }

   ByteBuffer lineData() {
      return this.lines.duplicate().flip();
   }

   void box(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.boxX0 = var1;
      this.boxY0 = var2;
      this.boxZ0 = var3;
      this.boxX1 = var4;
      this.boxY1 = var5;
      this.boxZ1 = var6;
      this.self = var7;
   }

   void noBox() {
      this.box(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private void vertex(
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
      float var16,
      float var17,
      int var18
   ) {
      ByteBuffer var19;
      if (this.toLines) {
         if (this.lines.remaining() < 100) {
            this.lines = MemoryUtil.memRealloc(this.lines, this.lines.capacity() * 2);
         }

         var19 = this.lines;
         this.lineVertexCount++;
      } else {
         if (this.vertices.remaining() < 100) {
            this.vertices = MemoryUtil.memRealloc(this.vertices, this.vertices.capacity() * 2);
         }

         var19 = this.vertices;
         this.vertexCount++;
      }

      var19.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4);
      var19.putFloat(var5).putFloat(var6).putFloat(var7).putFloat(var8);
      var19.putFloat(var9).putFloat(var10).putFloat(var11).putFloat(var12);
      var19.putFloat(var13).putFloat(var14).putFloat(var15).putFloat(var16);
      var19.putFloat(this.boxX0).putFloat(this.boxY0).putFloat(this.boxZ0).putFloat(this.self);
      var19.putFloat(this.boxX1).putFloat(this.boxY1).putFloat(this.boxZ1).putFloat(var17);
      var19.put((byte)(var18 >> 16)).put((byte)(var18 >> 8)).put((byte)var18).put((byte)(var18 >>> 24));
   }

   void edge(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      boolean var14,
      float var15,
      float var16
   ) {
      for (int var17 = 0; var17 < 4; var17++) {
         this.vertex(var1, var2, var3, 0.0F, var4, var5, var6, var16, var8, var9, var10, var11, var12, var13, var14 ? 1.0F : 0.0F, var15, 0.0F, var7);
      }
   }

   void face(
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
      int var15,
      float var16,
      int var17,
      float var18,
      float var19,
      float var20,
      float var21,
      float var22
   ) {
      this.vertex(var1, var2, var3, 1.0F, 0.0F, 0.0F, var13, var14, var16, var17, var18, var19, var20, var21, 0.0F, 0.0F, var22, var15);
      this.vertex(var4, var5, var6, 1.0F, 1.0F, 0.0F, var13, var14, var16, var17, var18, var19, var20, var21, 0.0F, 0.0F, var22, var15);
      this.vertex(var7, var8, var9, 1.0F, 1.0F, 1.0F, var13, var14, var16, var17, var18, var19, var20, var21, 0.0F, 0.0F, var22, var15);
      this.vertex(var10, var11, var12, 1.0F, 0.0F, 1.0F, var13, var14, var16, var17, var18, var19, var20, var21, 0.0F, 0.0F, var22, var15);
   }

   void fill(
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
      int var13,
      float var14,
      float var15,
      float var16,
      float var17
   ) {
      this.vertex(var1, var2, var3, 5.0F, var14, var17, 0.0F, 0.0F, 0.0F, 0.0F, var15, var16, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var13);
      this.vertex(var4, var5, var6, 5.0F, var14, var17, 0.0F, 0.0F, 0.0F, 0.0F, var15, var16, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var13);
      this.vertex(var7, var8, var9, 5.0F, var14, var17, 0.0F, 0.0F, 0.0F, 0.0F, var15, var16, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var13);
      this.vertex(var10, var11, var12, 5.0F, var14, var17, 0.0F, 0.0F, 0.0F, 0.0F, var15, var16, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var13);
   }

   void glow(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      for (int var14 = 0; var14 < 4; var14++) {
         this.vertex(var1, var2, var3, 6.0F, var4, var5, var6, var8, var9, var10, var11, var12, var13, 0.0F, 0.0F, 0.0F, 0.0F, var7);
      }
   }

   void tracer(float var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.toLines = true;

      for (int var8 = 0; var8 < 4; var8++) {
         this.vertex(var1, var2, var3, 2.0F, 0.0F, var7, 0.0F, 0.0F, var5, var5, var6, var6, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var4);
      }

      this.toLines = false;
   }

   void arrow(float var1, float var2, float var3, int var4, float var5, float var6, float var7, float var8, float var9) {
      this.toLines = true;

      for (int var10 = 0; var10 < 4; var10++) {
         this.vertex(var1, var2, var3, 7.0F, var5, var6, var7, var8, 0.0F, 0.0F, var9, var9, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var4);
      }

      this.toLines = false;
   }

   void line(float var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8, float var9, boolean var10) {
      this.toLines = true;

      for (int var11 = 0; var11 < 4; var11++) {
         this.vertex(var1, var2, 0.0F, 3.0F, var3, var4, var9, var10 ? 1.0F : 0.0F, var6, var7, var8, var8, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var5);
      }

      this.toLines = false;
   }

   void dot(float var1, float var2, float var3, int var4, float var5, float var6, float var7, float var8) {
      for (int var9 = 0; var9 < 4; var9++) {
         this.vertex(var1, var2, var3, 4.0F, var5, var6, 0.0F, 0.0F, 0.0F, 0.0F, var7, var8, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var4);
      }
   }

   @Override
   public void close() {
      MemoryUtil.memFree(this.vertices);
      MemoryUtil.memFree(this.lines);
      this.vertices = MemoryUtil.memAlloc(6400);
      this.lines = MemoryUtil.memAlloc(6400);
      this.vertexCount = 0;
      this.lineVertexCount = 0;
   }
}
