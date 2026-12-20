package dev.uwuclient.mixin;

import net.minecraft.class_2338;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_636.class})
public interface M1518 {
   @Accessor("field_3715")
   float uwuclient$grimDestroyProgress();

   @Accessor("field_3715")
   void uwuclient$grimSetDestroyProgress(float var1);

   @Accessor("field_3716")
   int uwuclient$grimDestroyDelay();

   @Accessor("field_3716")
   void uwuclient$grimSetDestroyDelay(int var1);

   @Invoker("method_2922")
   boolean uwuclient$grimSameDestroyTarget(class_2338 var1);

   @Invoker("method_2911")
   void uwuclient$grimSyncSelectedSlot();
}
