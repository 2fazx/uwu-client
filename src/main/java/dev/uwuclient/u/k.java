package dev.uwuclient.u;

import java.util.List;
import net.minecraft.class_1268;

public interface k {
   String id();

   String name();

   String description();

   String credit();

   List<String> camos();

   int[] swatch(String var1);

   default List<String> showcase() {
      return List.of();
   }

   default float showcaseLength(String var1) {
      return 2.0F;
   }

   default void stageSounds(String var1, float var2, float var3) {
   }

   default void warmUp() {
   }

   default boolean dev(class_1268 var1, String[] var2) {
      return false;
   }

   boolean play(class_1268 var1, k.j var2);

   boolean busy(class_1268 var1);

   boolean canHandOver(class_1268 var1);

   void cancel(class_1268 var1);

   void reset(class_1268 var1);

   default void attack(class_1268 var1, boolean var2, boolean var3, float var4) {
   }

   boolean drawFirstPerson(x var1);

   void drawItem(h var1);

   public static enum j {
      DRAW,
      INSPECT,
      IDLE,
      WALK;
   }
}
