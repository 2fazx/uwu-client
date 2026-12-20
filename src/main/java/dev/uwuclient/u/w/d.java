package dev.uwuclient.u.w;

import dev.uwuclient.qo;
import java.util.List;
import net.minecraft.class_2960;

public final class d {
   public static final List<d.n> ALL = List.of(
      new d.n("Stonewash", "original", 0.45F, -2499356, new int[]{-14802906, -11578789, -4604730}, false),
      new d.n("Fade", "fade", 1.0F, -6412, new int[]{-11430, -1028184, -10799927}, false),
      new d.n("Ruby", "ruby", 1.0F, -15668, new int[]{-14024184, -2091458, -34158}, false),
      new d.n("Sapphire", "sapphire", 1.0F, -3876609, new int[]{-16578000, -14921760, -8408833}, false),
      new d.n("Emerald", "emerald", 1.0F, -3866654, new int[]{-16702443, -15615899, -8519744}, false),
      new d.n("Tiger Tooth", "tiger_tooth", 0.9F, -5704, new int[]{-14019066, -1007078, -11414}, false),
      new d.n("Marble Fade", "marble_fade", 1.0F, -2842, new int[]{-3665874, -11716, -13669377}, false),
      new d.n("Crimson Web", "crimson_web", 0.5F, -12076, new int[]{-16121084, -7468265, -2608065}, false),
      new d.n("Case Hardened", "case_hardened", 0.85F, -1643265, new int[]{-14856232, -4604732, -2054086}, false),
      new d.n("Damascus", "damascus", 0.85F, -1117962, new int[]{-12828857, -7697002, -2828579}, false),
      new d.n("Night", "night", 0.35F, -3617059, new int[]{-15921387, -14276043, -6380624}, false),
      new d.n("Ultraviolet", "ultraviolet", 0.45F, -1911553, new int[]{-14871512, -11916676, -4737852}, false),
      new d.n("Lilac Pearl", "lilac_pearl", 0.9F, -1, new int[]{-4678680, -1450504, -2066}, false),
      new d.n("Accent", "accent", 0.9F, -1, new int[]{-1, -1, -1}, true)
   );

   private d() {
   }

   public static d.n of(String var0) {
      for (d.n var2 : ALL) {
         if (var2.name.equals(var0)) {
            return var2;
         }
      }

      return ALL.getFirst();
   }

   public static List<String> names() {
      return ALL.stream().map(d.n::name).toList();
   }

   public record n(String name, String file, float shine, int glow, int[] swatch, boolean accent) {
      public class_2960 texture() {
         return qo.id("textures/knives/karambit/" + this.file + ".png");
      }
   }
}
