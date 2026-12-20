package dev.uwuclient.mixin;

import dev.uwuclient.stream.S2353;
import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({class_703.class})
public abstract class StreamM1754 implements S2353 {
   @Unique
   private boolean uwuclient$streamClient;

   @Override
   public boolean uwuclient$streamClient() {
      return this.uwuclient$streamClient;
   }

   @Override
   public void uwuclient$streamMarkClient() {
      this.uwuclient$streamClient = true;
   }
}
