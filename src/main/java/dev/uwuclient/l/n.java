package dev.uwuclient.l;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.l;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.oy.i;
import java.util.Locale;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class n extends v {
   private static final int TEXT_LENGTH = 32;
   private static final int LINES = 15;
   private static final String[] MONEY_WORDS = new String[]{"money", "balance", "bal", "coins", "cash", "$"};
   private static final String[] SHARD_WORDS = new String[]{"shard"};
   private static final String[] KILL_WORDS = new String[]{"kill"};
   private static final String[] DEATH_WORDS = new String[]{"death"};
   private static final String[] PLAYTIME_WORDS = new String[]{"playtime", "play time", "time played", "played"};
   public final y match;
   public final l money;
   public final t moneyLine;
   public final l shards;
   public final t shardsLine;
   public final l kills;
   public final t killsLine;
   public final l deaths;
   public final t deathsLine;
   public final l playtime;
   public final t playtimeLine;
   public final dev.uwuclient.eb.k.v balanceCommand;
   public final dev.uwuclient.eb.k.v deductOnPay;
   private double balance;
   private String balanceFrom = "";
   private int measuredLines;
   private int drawnLines;

   public n() {
      super("fake_stats", "FakeStats", "Your sidebar shows the money, shards and kills you type. Only on your screen", "chart-column", b.UTILITY);
      this.match = this.mode(
         "match",
         "Find lines",
         "By position counts lines from the top (DonutSMP has no labels); By name looks for words such as Money or Kills",
         "By position",
         new String[]{"By position", "By name"}
      );
      this.section("Money");
      this.money = this.value("money", "Money", "Your fake balance, such as 1m, 250k or 1500. Empty leaves it alone", "1m");
      this.moneyLine = this.line("money_line", "Money line", 1);
      this.section("Shards");
      this.shards = this.value("shards", "Shards", "Empty leaves the shards alone", "");
      this.shardsLine = this.line("shards_line", "Shards line", 2);
      this.section("Kills");
      this.kills = this.value("kills", "Kills", "Empty leaves the kills alone", "");
      this.killsLine = this.line("kills_line", "Kills line", 3);
      this.section("Deaths");
      this.deaths = this.value("deaths", "Deaths", "Empty leaves the deaths alone", "");
      this.deathsLine = this.line("deaths_line", "Deaths line", 4);
      this.section("Playtime");
      this.playtime = this.value("playtime", "Playtime", "Any text, such as 365d 12h. Empty leaves it alone", "");
      this.playtimeLine = this.line("playtime_line", "Playtime line", 5);
      this.section("Commands");
      this.balanceCommand = this.bool("balance_command", "Answer /bal", "/bal, /balance and /money show your fake balance", true);
      this.deductOnPay = this.bool("deduct_on_pay", "Pay from balance", "FakePay takes what you pay off the balance", true);
      i.register(this::interceptBalance);
   }

   private l value(String var1, String var2, String var3, String var4) {
      return this.add(new l(var1, var2, var3, var4, 32));
   }

   private t line(String var1, String var2, int var3) {
      t var4 = this.number(var1, var2, "Which sidebar line, counted from the top", var3, 1.0, 15.0, 1.0, t.j.INTEGER);
      var4.visibleWhen(() -> this.match.is("By position"));
      return var4;
   }

   @Override
   protected void onEnable() {
      this.resetBalance();
   }

   private void resetBalance() {
      this.balanceFrom = this.money.get();
      double var1 = m.parse(this.balanceFrom);
      this.balance = Double.isNaN(var1) ? 0.0 : Math.max(0.0, var1);
   }

   private void syncBalance() {
      if (!this.money.get().equals(this.balanceFrom)) {
         this.resetBalance();
      }
   }

   boolean paysFromBalance() {
      return this.enabled() && this.deductOnPay.enabled() && !this.money.get().isBlank();
   }

   double balance() {
      this.syncBalance();
      return this.balance;
   }

   void pay(double var1) {
      this.syncBalance();
      this.balance = Math.max(0.0, this.balance - Math.max(0.0, var1));
   }

   public void beginSidebar() {
      this.measuredLines = 0;
      this.drawnLines = 0;
   }

   public class_2561 lineForWidth(class_2561 var1) {
      return this.enabled() ? this.rewrite(var1, true) : var1;
   }

   public class_2561 lineForDraw(class_2561 var1) {
      return this.enabled() ? this.rewrite(var1, false) : var1;
   }

   private class_2561 rewrite(class_2561 var1, boolean var2) {
      String var3 = class_124.method_539(var1.getString());
      if (var3 != null && !var3.isBlank()) {
         this.syncBalance();
         int var4 = var2 ? this.measuredLines++ : this.drawnLines++;
         String var5 = var3.toLowerCase(Locale.ROOT);
         if (this.applies(this.money, this.moneyLine, MONEY_WORDS, var4, var5)) {
            return m.replaceNumber(var1, m.shortForm(this.balance));
         } else if (this.applies(this.shards, this.shardsLine, SHARD_WORDS, var4, var5)) {
            return m.replaceNumber(var1, this.shards.get().strip());
         } else if (this.applies(this.kills, this.killsLine, KILL_WORDS, var4, var5)) {
            return m.replaceNumber(var1, this.kills.get().strip());
         } else if (this.applies(this.deaths, this.deathsLine, DEATH_WORDS, var4, var5)) {
            return m.replaceNumber(var1, this.deaths.get().strip());
         } else {
            return this.applies(this.playtime, this.playtimeLine, PLAYTIME_WORDS, var4, var5) ? m.replaceValue(var1, this.playtime.get().strip()) : var1;
         }
      } else {
         return var1;
      }
   }

   private boolean applies(l var1, t var2, String[] var3, int var4, String var5) {
      if (var1.get().isBlank()) {
         return false;
      } else if (this.match.is("By position")) {
         return var4 + 1 == var2.intValue();
      } else {
         for (String var9 : var3) {
            if (var5.contains(var9)) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean interceptBalance(String var1) {
      if (this.enabled() && this.balanceCommand.enabled() && !this.money.get().isBlank()) {
         String var2 = i.name(var1);
         if (!var2.equals("bal") && !var2.equals("balance") && !var2.equals("money")) {
            return false;
         } else {
            class_310 var3 = class_310.method_1551();
            if (var3.field_1724 == null) {
               return false;
            } else {
               String[] var4 = var1.strip().split("\\s+");
               if (var4.length > 1 && !var4[1].equalsIgnoreCase(var3.field_1724.method_7334().name())) {
                  return false;
               } else {
                  var3.field_1724
                     .method_7353(
                        class_2561.method_43470("You have ")
                           .method_27692(class_124.field_1080)
                           .method_10852(class_2561.method_43470(m.shortForm(this.balance())).method_27692(class_124.field_1060)),
                        false
                     );
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }
}
