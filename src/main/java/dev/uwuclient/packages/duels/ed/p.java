package dev.uwuclient.packages.duels.ed;

import dev.uwuclient.loader.vault.NativeModuleVault;

final class p {
   static final int MAX_TICKS = 72;
   final double[] xs = new double[73];
   final double[] ys = new double[73];
   final double[] zs = new double[73];
   int count;
   int landing = -1;
   p.f danger = p.f.NONE;
   int dangerAt = -1;
   float fallDamage;
   float harm;
   boolean lethal;
   boolean caught;
   boolean unknown;
   double surface = Double.NaN;

   void clear() {
      this.count = 0;
      this.landing = -1;
      this.danger = p.f.NONE;
      this.dangerAt = -1;
      this.fallDamage = 0.0F;
      this.harm = 0.0F;
      this.lethal = false;
      this.caught = false;
      this.unknown = false;
      this.surface = Double.NaN;
   }

   void add(double var1, double var3, double var5) {
      if (this.count < this.xs.length) {
         this.xs[this.count] = var1;
         this.ys[this.count] = var3;
         this.zs[this.count] = var5;
         this.count++;
      }
   }

   int end() {
      if (this.danger != p.f.NONE && this.danger != p.f.FALL && this.dangerAt >= 0) {
         return Math.min(this.dangerAt, this.count - 1);
      } else {
         return this.landing >= 0 ? this.landing : this.count - 1;
      }
   }

   double reach() {
      int var1 = Math.max(0, this.end());
      double var2 = this.xs[var1] - this.xs[0];
      double var4 = this.zs[var1] - this.zs[0];
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   void copyFrom(p var1) {
      System.arraycopy(var1.xs, 0, this.xs, 0, var1.count);
      System.arraycopy(var1.ys, 0, this.ys, 0, var1.count);
      System.arraycopy(var1.zs, 0, this.zs, 0, var1.count);
      this.count = var1.count;
      this.landing = var1.landing;
      this.danger = var1.danger;
      this.dangerAt = var1.dangerAt;
      this.fallDamage = var1.fallDamage;
      this.harm = var1.harm;
      this.lethal = var1.lethal;
      this.caught = var1.caught;
      this.unknown = var1.unknown;
      this.surface = var1.surface;
   }

static enum f {
      VOID(
         NativeModuleVault.literal(p.f.class, "wmfvSlQjsTEpDQTbGWrkY5MqgFb2QsYX6kyEAvIe8BM="),
         NativeModuleVault.literal(p.f.class, "MUbggyOMM+1Ch/9qby94Wtg4h4NJRN+phwzxXyBjkvOi")
      ),
      LAVA(
         NativeModuleVault.literal(p.f.class, "9KUnY3m9LpiQH2wLXM6LklHS7eUGxmo8DxGBkyqJFBY="),
         NativeModuleVault.literal(p.f.class, "6d0mU9bJDTzDSleWULN5JXKXOBWT+V5FBbn3U1hq4zZI")
      ),
      FALL(
         NativeModuleVault.literal(p.f.class, "iSD8Gb/8Tu4whMAizadVMCK2thGFU3VsEh61W8DiKXM="),
         NativeModuleVault.literal(p.f.class, "HTqE/T5TzGJQTLwlMkoVm0J4pzGXhurLFD1QIlgYQJIM44ljKFGfQZNuVTqh/g==")
      ),
      FIRE(
         NativeModuleVault.literal(p.f.class, "lpym1mmxBPVq6Nf4xdfci1sLq5Csa6BA8AwvII5HnWw="),
         NativeModuleVault.literal(p.f.class, "kQ9xRIDDc6fruDZwLrAzW5i80Mim+n9TFjg9QHogWgK3iQfQEL7CdMHD")
      ),
      WITHER(
         NativeModuleVault.literal(p.f.class, "rUKvGkvE4DkA6IZJ5m4v8H8aPDt7yFhD5glCfIUolCzOw1VNscRp"),
         NativeModuleVault.literal(p.f.class, "UfP48CGuodYdWlORaPw283wvZeukuACDjutyzfQ0oTJnbw==")
      ),
      CACTUS(
         NativeModuleVault.literal(p.f.class, "1GM+FydvJdxb8p7zi8nj9hRFmCw5PKiMi+az41UT6dcaxg=="),
         NativeModuleVault.literal(p.f.class, "duYBy81fXdUeLV0dBLOUXxsyQT4Z3otXLuGSDtbG+ylrBNsily2J3ZFA")
      ),
      MAGMA(
         NativeModuleVault.literal(p.f.class, "S0/QZzRAMeL12H29IigavMSw6PiH7DnnmfzFeZTZ09T4"),
         NativeModuleVault.literal(p.f.class, "0MdMOHQ3ViE0/TEJ0m7/X/dBHJvorUbSmf+ZlniXDgFMdCY7SRuMQVPm")
      ),
      BERRIES(
         NativeModuleVault.literal(p.f.class, "2XH+q1ZAyHsdnKjTMFsEuwxwjbrjPWXFiwcKU7Jbk0DIeuKqTZM="),
         NativeModuleVault.literal(p.f.class, "X73YKpFAeiHwqPFosvMMHNw7AII9hkbWDSzIwlQOaeL6tg==")
      ),
      WEB(
         NativeModuleVault.literal(p.f.class, "+YzPM4gnJPYHoZ466wFHoCp44jICODseAJojveuU29oxKQ=="),
         NativeModuleVault.literal(p.f.class, "hRyn2h17PHJjL9N3Y6WU59qXyw9KkQNuyoINFOGUkg==")
      ),
      NONE(
         NativeModuleVault.literal(p.f.class, "7DiPV/K3AyVMLogwKWnrPwGwl7Un01Gv0oT8rA=="),
         NativeModuleVault.literal(p.f.class, "vYFXCPjAruucEIt1Mm+jlyRp0u1I1asnRXXVnw==")
      );

      final String label;
      final String icon;

      private f(String var3, String var4) {
         this.label = var3;
         this.icon = var4;
      }

}
}
