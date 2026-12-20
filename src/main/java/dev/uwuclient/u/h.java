package dev.uwuclient.u;

import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_811;
import org.joml.Quaternionfc;

public final class h {
   public final class_811 context;
   public final class_4587 poses;
   public final class_11659 collector;
   public final int light;
   public final int overlay;
   public final boolean foil;
   public final String camo;
   public final Quaternionfc camera;
   public final float stageTime;
   public final String stageTrick;

   public h(
      class_811 var1,
      class_4587 var2,
      class_11659 var3,
      int var4,
      int var5,
      boolean var6,
      String var7,
      Quaternionfc var8,
      float var9,
      String var10
   ) {
      this.context = var1;
      this.poses = var2;
      this.collector = var3;
      this.light = var4;
      this.overlay = var5;
      this.foil = var6;
      this.camo = var7;
      this.camera = var8;
      this.stageTime = var9;
      this.stageTrick = var10;
   }

   public boolean stage() {
      return this.stageTime >= 0.0F;
   }
}
