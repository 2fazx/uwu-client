package dev.uwuclient.packages.client.o7;

import com.mojang.authlib.GameProfile;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import net.minecraft.class_268;
import net.minecraft.class_269;
import net.minecraft.class_638;
import net.minecraft.class_745;
import net.minecraft.class_270.class_272;

final class a extends class_745 {
   static final UUID ID = UUID.nameUUIDFromBytes(
      NativeModuleVault.literal(a.class, "L7kfT8osx5ioitpa/uoXQOxo8fmeJc9AaXHcTUtuXJ09V+fnC7SJpSZD6QZjmbKzbw==").getBytes(StandardCharsets.UTF_8)
   );
   private static final class_268 TEAM = team();

   a(class_638 var1) {
      super(var1, new GameProfile(ID, "Training Dummy"));
   }

   private static class_268 team() {
      class_268 var0 = new class_268(new class_269(), "uwuclient_dummy");
      var0.method_1149(class_272.field_1443);
      return var0;
   }

   public class_268 method_5781() {
      return TEAM;
   }

}
