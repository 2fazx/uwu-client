package dev.uwuclient.l;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.l;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.oy.i;
import net.minecraft.class_1109;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_5250;
import net.minecraft.class_746;

public final class w extends v {
   private static final int TEXT_COLOR = 16777215;
   private static final int ERROR_COLOR = 16733525;
   public final l command = this.add(new l("command", "Command", "The pay command to answer, without the slash", "pay", 32));
   public final y feedback;
   public final l currency;
   public final dev.uwuclient.eb.k.w currencyColor;
   public final dev.uwuclient.eb.k.v sounds;
   public final dev.uwuclient.eb.k.v checkBalance;
   public final dev.uwuclient.eb.k.v selfGuard;

   public w() {
      super("fake_pay", "FakePay", "A /pay only you see, with the server's message and sounds. For clips", "banknote", b.UTILITY);
      this.section("Message");
      this.feedback = this.mode("feedback", "Show in", "Where the message appears", "Both", new String[]{"Both", "Action bar", "Chat"});
      this.currency = this.add(new l("currency", "Currency", "The symbol before the amount", "$", 4));
      this.currencyColor = this.color("currency_color", "Currency colour", null, -16740609, false);
      this.sounds = this.bool("sounds", "Sounds", "A level-up when it works, a villager's no when it does not", true);
      this.section("Rules");
      this.checkBalance = this.bool("check_balance", "Check balance", "With FakeStats on, refuse payments larger than the fake balance", true);
      this.selfGuard = this.bool("self_guard", "No paying yourself", "Refuse paying your own name, like the real command", true);
      i.register(this::intercept);
   }

   private String commandName() {
      String var1 = this.command.get().strip();
      if (var1.startsWith("/")) {
         var1 = var1.substring(1);
      }

      int var2 = var1.indexOf(32);
      return var2 < 0 ? var1 : var1.substring(0, var2);
   }

   private boolean intercept(String var1) {
      String var2 = this.commandName();
      if (this.enabled() && !var2.isEmpty() && i.name(var1).equalsIgnoreCase(var2)) {
         class_310 var3 = class_310.method_1551();
         class_746 var4 = var3.field_1724;
         if (var4 == null) {
            return false;
         } else {
            String[] var5 = var1.strip().split("\\s+");
            if (var5.length < 3) {
               this.fail(var3, class_2561.method_43470("Usage: /" + var5[0] + " <player> <amount>"));
               return true;
            } else {
               String var6 = var5[1];
               double var7 = m.parse(var5[2]);
               if (Double.isNaN(var7) || var7 <= 0.0) {
                  this.fail(var3, class_2561.method_43470("Invalid amount: " + var5[2]));
                  return true;
               } else if (this.selfGuard.enabled() && var6.equalsIgnoreCase(var4.method_7334().name())) {
                  this.fail(var3, class_2561.method_43470("You can't pay yourself!"));
                  return true;
               } else {
                  n var9 = dev.uwuclient.eb.y.FAKE_STATS;
                  boolean var10 = var9.paysFromBalance();
                  if (var10 && this.checkBalance.enabled() && var9.balance() < var7) {
                     this.fail(var3, class_2561.method_43470("You don't have enough money!"));
                     return true;
                  } else {
                     if (var10) {
                        var9.pay(var7);
                     }

                     class_5250 var11 = class_2561.method_43470("You paid " + var6).method_54663(16777215);
                     String var12 = this.currency.get().strip();
                     if (!var12.isEmpty()) {
                        var11.method_10852(class_2561.method_43470(" " + var12).method_54663(this.currencyColor.get() & 16777215))
                           .method_10852(class_2561.method_43470(m.shortForm(var7)).method_54663(16777215));
                     } else {
                        var11.method_10852(class_2561.method_43470(" " + m.shortForm(var7)).method_54663(16777215));
                     }

                     this.show(var4, var11);
                     this.play(var3, class_3417.field_14709);
                     return true;
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private void fail(class_310 var1, class_5250 var2) {
      if (var1.field_1724 != null) {
         this.show(var1.field_1724, var2.method_54663(16733525));
      }

      this.play(var1, class_3417.field_15008);
   }

   private void show(class_746 var1, class_2561 var2) {
      if (!this.feedback.is("Chat")) {
         var1.method_7353(var2, true);
      }

      if (!this.feedback.is("Action bar")) {
         var1.method_7353(var2, false);
      }
   }

   private void play(class_310 var1, class_3414 var2) {
      if (this.sounds.enabled()) {
         var1.method_1483().method_4873(class_1109.method_4757(var2, 1.0F, 1.0F));
      }
   }
}
