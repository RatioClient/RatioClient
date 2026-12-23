package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public enum afg {
   S(WQ.aNa + WQ.aNl + "S", WQ.aNa + WQ.aNl + "T1"),
   A_PLUS(WQ.aNf + "A" + WQ.aNa + "+", WQ.aNf + "HT" + WQ.aNa + "2"),
   A(WQ.aNf + "A", WQ.aNf + "LT2"),
   A_MINUS(WQ.aNf + "A" + WQ.aMX + "-", WQ.aNf + "HT" + WQ.aMX + "3"),
   B_PLUS(WQ.aMX + "B" + WQ.aNf + "+", WQ.aMX + "LT3"),
   B_MINUS(WQ.aMX + "B" + WQ.aMW + "-", WQ.aMX + "HT" + WQ.aMW + "4"),
   C_PLUS(WQ.aMW + "C" + WQ.aMX + "+", WQ.aMW + "LT4"),
   C_MINUS(WQ.aMW + "C" + WQ.aNb + "-", WQ.aMW + "HT" + WQ.aNb + "5"),
   D_PLUS(WQ.aNb + "D" + WQ.aMW + "+", WQ.aNb + "LT" + WQ.aNb + "5"),
   D_MINUS(WQ.aNb + "D" + WQ.aNg + "-", WQ.aNb + "HT" + WQ.aNg + "6"),
   F(WQ.aNg + "F", WQ.aNg + "LT6");

   private static final Map<String, afg> VALUES = new HashMap<>();
   private final String skillTierDisplay;
   private final String mcTiersDisplay;

   private afg(String var3, String var4) {
      this.skillTierDisplay = var3;
      this.mcTiersDisplay = var4;
   }

   public String getSkillTierDisplay() {
      return this.skillTierDisplay;
   }

   public String getMcTiersDisplay() {
      return this.mcTiersDisplay;
   }

   public static afg fromString(String var0) {
      return VALUES.get(var0);
   }

   static {
      for (afg var3 : values()) {
         VALUES.put(WY.stripColorCodesIncludingInvalid(var3.getSkillTierDisplay()), var3);
      }
   }
}
