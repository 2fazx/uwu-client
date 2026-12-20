package dev.uwuclient.oz;

import dev.uwuclient.oq.o;
import net.minecraft.class_8685;

public final class h {
   public final String id;
   public final String name;
   public final String category;
   public final float seconds;
   public final float bpm;
   public final boolean loops;
   public final boolean walkable;
   public final boolean duet;
   final class_8685 partnerSkin;
   final float partnerOffset;
   public final String prop;
   public final float still;
   public final float far;
   public final h.w spotify;
   public final String song;
   public final float songSeconds;
   public final float songPhase;
   private j track;
   private boolean read;
   private j partnerTrack;
   private boolean partnerRead;

   h(
      String var1,
      String var2,
      String var3,
      float var4,
      float var5,
      boolean var6,
      String var7,
      float var8,
      float var9,
      boolean var10,
      h.w var11,
      class_8685 var12,
      float var13,
      boolean var14,
      String var15,
      float var16,
      float var17
   ) {
      this.id = var1;
      this.name = var2;
      this.category = var3;
      this.seconds = var4;
      this.bpm = var5;
      this.loops = var6;
      this.walkable = var14;
      this.prop = var7;
      this.still = var8;
      this.far = var9;
      this.duet = var10;
      this.partnerSkin = var12;
      this.partnerOffset = var13;
      this.spotify = var11;
      this.song = var15;
      this.songSeconds = var16;
      this.songPhase = var17;
   }

   public j track() {
      if (!this.read) {
         this.read = true;
         this.track = j.load(this.id);
      }

      return this.track;
   }

   void forget() {
      this.read = false;
      this.track = null;
      this.partnerRead = false;
      this.partnerTrack = null;
   }

   public boolean pose(float var1, o var2, float[] var3) {
      j var4 = this.track();
      if (var4 == null) {
         var2.zero();
         return false;
      } else {
         var4.sample(var1, var2, var3);
         return true;
      }
   }

   boolean partnerPose(float var1, o var2) {
      if (!this.duet) {
         return false;
      } else {
         if (!this.partnerRead) {
            this.partnerRead = true;
            j var3 = j.load(this.id + "_partner");
            j var4 = this.track();
            if (var3 != null && var4 != null && var3.loops() == var4.loops() && Math.abs(var3.seconds() - var4.seconds()) < 1.0E-4F) {
               this.partnerTrack = var3;
            }
         }

         if (this.partnerTrack == null) {
            return false;
         } else {
            this.partnerTrack.sample(var1, var2, null);
            return true;
         }
      }
   }

   @Override
   public String toString() {
      return this.id;
   }

   public record w(String title, String artist, String id) {
   }
}
