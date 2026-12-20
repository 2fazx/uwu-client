package dev.uwuclient.ot;

public enum p {
   MOVE(1.2, "moved"),
   HEAD(1.0, "looked round"),
   DATA(0.5, "changed"),
   EQUIPMENT(1.5, "changed gear"),
   EVENT(2.0, "acted"),
   SPAWN(2.5, "spawned"),
   BLOCK(2.0, "block changed"),
   BLOCK_EVENT(3.0, "block event"),
   LEVEL_EVENT(2.0, "world event"),
   SOUND(2.0, "sound"),
   EXPLOSION(4.0, "explosion"),
   LIGHTNING(4.0, "lightning");

   public final double weight;
   public final String what;

   private p(double var3, String var5) {
      this.weight = var3;
      this.what = var5;
   }
}
