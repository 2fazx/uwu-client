package dev.uwuclient.ob;

import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

public final class g {
   private final g.n[] sections;

   public g(int var1) {
      this.sections = new g.n[var1];
      Arrays.fill(this.sections, g.n.UNKNOWN);
   }

   public g.n get(int var1) {
      return this.sections[var1];
   }

   public void apply(BitSet var1, BitSet var2, List<byte[]> var3) {
      BitSet var4 = (BitSet)var1.clone();
      var4.and(var2);
      if (var4.isEmpty() && var1.length() <= this.sections.length && var2.length() <= this.sections.length && var1.cardinality() == var3.size()) {
         for (byte[] var6 : var3) {
            if (var6 == null || var6.length != 2048) {
               throw new IllegalArgumentException("Invalid light array length");
            }
         }

         int var7 = 0;

         for (int var8 = var1.nextSetBit(0); var8 >= 0; var8 = var1.nextSetBit(var8 + 1)) {
            this.sections[var8] = classify((byte[])var3.get(var7++));
         }

         for (int var9 = var2.nextSetBit(0); var9 >= 0; var9 = var2.nextSetBit(var9 + 1)) {
            this.sections[var9] = g.n.EMPTY;
         }
      } else {
         throw new IllegalArgumentException("Inconsistent light masks");
      }
   }

   public static g.n classify(byte[] var0) {
      if (var0 != null && var0.length == 2048) {
         int var1 = var0[0] & 255;

         for (byte var5 : var0) {
            if ((var5 & 255) != var1) {
               return g.n.VARIED;
            }
         }

         if (var1 == 0) {
            return g.n.ZERO_PAYLOAD;
         } else if (var1 == 255) {
            return g.n.FULL;
         } else {
            return (var1 & 15) == var1 >>> 4 ? g.n.UNIFORM : g.n.VARIED;
         }
      } else {
         return g.n.UNKNOWN;
      }
   }

   public static enum n {
      UNKNOWN,
      EMPTY,
      ZERO_PAYLOAD,
      FULL,
      UNIFORM,
      VARIED;
   }
}
