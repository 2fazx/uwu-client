package dev.uwuclient.e7.i;

public interface y {
   String title();

   String subtitle();

   String icon();

   default String action() {
      return "Open studio";
   }

   default boolean available() {
      return true;
   }

   default y.d dock() {
      return y.d.TOP_LEFT;
   }

   default boolean keepsWorldRunning() {
      return false;
   }

   void setOpen(boolean var1);

   void render(dev.uwuclient.e7.e.s var1, float var2, float var3);

   boolean mouseDown(float var1, float var2, int var3);

   void mouseDrag(float var1, float var2);

   void mouseUp(float var1, float var2, int var3);

   boolean scroll(float var1, float var2, double var3);

   boolean keyPressed(int var1);

   boolean consumeCloseRequest();

   public static enum d {
      TOP_LEFT,
      TOP_RIGHT,
      RIGHT;

      public boolean right() {
         return this != TOP_LEFT;
      }
   }
}
