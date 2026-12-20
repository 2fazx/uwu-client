package dev.uwuclient.o.v;

import java.util.Arrays;
import java.util.UUID;

public final class m {
   public static final float NEVER = -1000.0F;
   public final UUID uuid;
   public int pops;
   public float popAt = -1000.0F;
   public int hitsDealt;
   public int hitsTaken;
   public int combo;
   public int bestCombo;
   public float hitAt = -1000.0F;
   public float hurtYouAt = -1000.0F;
   public int potions;
   public int healingPotions;
   public int xpBottles;
   public int pearls;
   public int windCharges;
   public int arrows;
   public int arrowHits;
   public int gapples;
   public float gappleAt = -1000.0F;
   public float throwAt = -1000.0F;
   public final float[] armorBrokeAt = new float[4];
   public float shieldDisabledAt = -1000.0F;
   public float shieldDisabledUntil = -1000.0F;
   public float diedAt = -1000.0F;
   public int lastPops;
   public int lastHitsDealt;
   public int lastHitsTaken;
   public int lastBestCombo;
   public float touchedAt;
   public int eatTicks;

   public m(UUID var1) {
      this.uuid = var1;
      Arrays.fill(this.armorBrokeAt, -1000.0F);
   }

   public void died(float var1) {
      this.diedAt = var1;
      this.lastPops = this.pops;
      this.lastHitsDealt = this.hitsDealt;
      this.lastHitsTaken = this.hitsTaken;
      this.lastBestCombo = this.bestCombo;
      this.pops = 0;
      this.popAt = -1000.0F;
      this.hitsDealt = 0;
      this.hitsTaken = 0;
      this.combo = 0;
      this.bestCombo = 0;
      this.potions = 0;
      this.healingPotions = 0;
      this.xpBottles = 0;
      this.pearls = 0;
      this.windCharges = 0;
      this.arrows = 0;
      this.arrowHits = 0;
      this.gapples = 0;
      this.eatTicks = 0;
      Arrays.fill(this.armorBrokeAt, -1000.0F);
      this.shieldDisabledUntil = -1000.0F;
   }
}
