package dev.uwuclient.e8.x;

import dev.uwuclient.oq.o;

public interface i {
   float cadence(float var1);

   default int habits() {
      return 0;
   }

   default float habitSeconds(int var1) {
      return 3.0F;
   }

   void move(o var1, o var2, n var3);

   default void finish(d var1, n var2) {
   }
}
