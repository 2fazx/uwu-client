package dev.uwuclient.qe;

import de.maxhenkel.voicechat.api.VoicechatClientApi;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.ClientVoicechatConnectionEvent;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.MergeClientSoundEvent;

public final class l implements VoicechatPlugin {
   public String getPluginId() {
      return "uwuclient_base_finder";
   }

   public void registerEvents(EventRegistration var1) {
      var1.registerEvent(ClientVoicechatConnectionEvent.class, var0 -> dr.disconnect());
      var1.registerEvent(MergeClientSoundEvent.class, var0 -> {
         VoicechatClientApi var1x = var0.getVoicechat();
         boolean var2 = !var1x.isMuted() && !var1x.isDisabled() && !var1x.isDisconnected() && var1x.getGroup() == null;
         short[] var3 = dr.audio(var2, System.nanoTime());
         if (var3 != null) {
            var0.mergeAudio(var3);
         }
      });
   }
}
