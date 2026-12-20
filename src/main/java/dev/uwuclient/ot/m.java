package dev.uwuclient.ot;

public record m(m.l kind, int x, int y, int z, int radius, double weight, double time, String note) {
   public int chunkX() {
      return this.x >> 4;
   }

   public int chunkZ() {
      return this.z >> 4;
   }

   public f.n square() {
      return new f.n(this.chunkX(), this.chunkZ(), this.radius, this.weight);
   }

   public static enum l {
      OLD("old mob", "old mobs"),
      TICK("live chunk", "live chunks"),
      GAZE("mob gaze", "mob gazes"),
      PLAYER("player", "players"),
      HIDDEN("hidden player", "hidden players"),
      CLUE("clue", "clues");

      public final String one;
      public final String many;

      private l(String var3, String var4) {
         this.one = var3;
         this.many = var4;
      }

      public String count(int var1) {
         return var1 + " " + (var1 == 1 ? this.one : this.many);
      }
   }
}
