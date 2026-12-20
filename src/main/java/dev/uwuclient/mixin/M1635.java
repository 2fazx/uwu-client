package dev.uwuclient.mixin;

import dev.uwuclient.ot.p;
import dev.uwuclient.ot.z;
import net.minecraft.class_10264;
import net.minecraft.class_2604;
import net.minecraft.class_2616;
import net.minecraft.class_2623;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2663;
import net.minecraft.class_2664;
import net.minecraft.class_2666;
import net.minecraft.class_2672;
import net.minecraft.class_2673;
import net.minecraft.class_2678;
import net.minecraft.class_2684;
import net.minecraft.class_2716;
import net.minecraft.class_2724;
import net.minecraft.class_2726;
import net.minecraft.class_2743;
import net.minecraft.class_2744;
import net.minecraft.class_2759;
import net.minecraft.class_2767;
import net.minecraft.class_2775;
import net.minecraft.class_2777;
import net.minecraft.class_2779;
import net.minecraft.class_634;
import net.minecraft.class_8143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class M1635 {
   private static final String ON_MAIN_THREAD = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V";

   @Inject(
      method = {"method_11120"},
      at = {@At("TAIL")}
   )
   private void uwuclient$opsecLogin(class_2678 var1, CallbackInfo var2) {
      z.joined();
   }

   @Inject(
      method = {"method_11117"},
      at = {@At("TAIL")}
   )
   private void uwuclient$opsecRespawn(class_2724 var1, CallbackInfo var2) {
      z.joined();
   }

   @Inject(
      method = {"method_11130"},
      at = {@At("TAIL")}
   )
   private void uwuclient$opsecAdvancements(class_2779 var1, CallbackInfo var2) {
      if (var1.method_11924()) {
         z.server();
      }
   }

   @Inject(
      method = {"method_11142"},
      at = {@At("TAIL")}
   )
   private void uwuclient$opsecSpawn(class_2759 var1, CallbackInfo var2) {
      z.spawn(var1.comp_4904().method_74897());
   }

   @Inject(
      method = {"method_11128"},
      at = {@At("TAIL")}
   )
   private void uwuclient$opsecChunk(class_2672 var1, CallbackInfo var2) {
      z.chunk(var1.method_11523(), var1.method_11524());
   }

   @Inject(
      method = {"method_11107"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecForget(class_2666 var1, CallbackInfo var2) {
      z.forget(var1.comp_1726().field_9181, var1.comp_1726().field_9180);
   }

   @Inject(
      method = {"method_11136"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecBlock(class_2626 var1, CallbackInfo var2) {
      z.block(var1.method_11309(), var1.method_11308());
   }

   @Inject(
      method = {"method_11100"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecBlocks(class_2637 var1, CallbackInfo var2) {
      z.blocks(var1);
   }

   @Inject(
      method = {"method_11158"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecBlockEvent(class_2623 var1, CallbackInfo var2) {
      z.blockEvent(var1.method_11298());
   }

   @Inject(
      method = {"method_11098"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecLevelEvent(class_2673 var1, CallbackInfo var2) {
      z.levelEvent(var1.method_11531(), var1.method_11533());
   }

   @Inject(
      method = {"method_11146"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecSound(class_2767 var1, CallbackInfo var2) {
      z.sound(var1.method_11890(), var1.method_11889(), var1.method_11893(), var1.method_11891());
   }

   @Inject(
      method = {"method_11124"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecExplosion(class_2664 var1, CallbackInfo var2) {
      z.explosion(var1.comp_2883());
   }

   @Inject(
      method = {"method_11112"},
      at = {@At("TAIL")}
   )
   private void uwuclient$opsecAdd(class_2604 var1, CallbackInfo var2) {
      z.added(var1);
   }

   @Inject(
      method = {"method_11095"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecRemove(class_2716 var1, CallbackInfo var2) {
      z.removed(var1.method_36548());
   }

   @Inject(
      method = {"method_11155"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecMove(class_2684 var1, CallbackInfo var2) {
      z.moved(var1);
   }

   @Inject(
      method = {"method_11139"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecHead(class_2726 var1, CallbackInfo var2) {
      z.head(var1);
   }

   @Inject(
      method = {"method_11086"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecTeleport(class_2777 var1, CallbackInfo var2) {
      z.teleported(var1.comp_3237(), var1.comp_3238(), var1.comp_3239());
   }

   @Inject(
      method = {"method_64553"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecSync(class_10264 var1, CallbackInfo var2) {
      z.synced(var1.comp_3223(), var1.comp_3224());
   }

   @Inject(
      method = {"method_11132"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecMotion(class_2743 var1, CallbackInfo var2) {
      z.update(var1.method_11818(), p.MOVE);
   }

   @Inject(
      method = {"method_11151"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecEquipment(class_2744 var1, CallbackInfo var2) {
      z.update(var1.method_11820(), p.EQUIPMENT);
   }

   @Inject(
      method = {"method_11160"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecAnimate(class_2616 var1, CallbackInfo var2) {
      z.update(var1.method_11269(), p.EVENT);
   }

   @Inject(
      method = {"method_11148"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecEntityEvent(class_2663 var1, CallbackInfo var2) {
      z.entityEvent(var1);
   }

   @Inject(
      method = {"method_11150"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecTake(class_2775 var1, CallbackInfo var2) {
      z.taken(var1.method_11915(), var1.method_11912());
   }

   @Inject(
      method = {"method_49034"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2600;method_11074(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;Lnet/minecraft/class_11980;)V",
         shift = Shift.AFTER
      )}
   )
   private void uwuclient$opsecDamage(class_8143 var1, CallbackInfo var2) {
      z.damaged(var1.comp_1267(), var1.comp_1269(), var1.comp_1270());
   }
}
