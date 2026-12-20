package dev.uwuclient.q;

public final class b {
   public b.d mode = b.d.TERRAIN;
   public float flatHeight = Float.NaN;
   public int first = 9854207;
   public int second = 12607999;
   public int accent = 16740054;
   public float fill = 0.35F;
   public float glow = 0.6F;
   public float roundness = 0.5F;
   public float rim = 0.16F;
   public boolean throughWalls = true;
   public boolean labels = true;
   public String title = "Area";
   public String icon = "map-pin";
   public float opacity = 1.0F;

   public b palette(int var1, int var2, int var3) {
      this.first = var1 & 16777215;
      this.second = var2 & 16777215;
      this.accent = var3 & 16777215;
      return this;
   }

   public static enum d {
      TERRAIN,
      FLAT;
   }
}
