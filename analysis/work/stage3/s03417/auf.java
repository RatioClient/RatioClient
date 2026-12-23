package net.badlion.a;
import mc.*;

import java.util.EnumSet;
import java.util.Set;

public enum auf {
   LMB_CPS(LC.cW("LMB CPS"), "9.9"),
   RMB_CPS(LC.cW("RMB CPS"), "9.9"),
   COMBINED_CPS(LC.cW("LMB+RMB CPS"), "99.9 | 99.9"),
   CPS_SEPARATOR(LC.cW("SEPARATOR"), " ❘ "),
   HOUR12(LC.cW("HOUR 0-12"), "12"),
   HOUR24(LC.cW("HOUR 0-24"), "24"),
   MINUTE(LC.cW("MINUTE"), "60"),
   AM_PM(LC.cW("AM/PM"), "AM"),
   FPS(LC.cW("FPS"), "999"),
   ENCHANT_LIST(LC.cW("ENCHANT LIST"), null),
   MLG_COBWEB(LC.cW("MLG COBWEB"), "Impossible"),
   MEMORY_PERCENTAGE(LC.cW("MEMORY PERCENT"), "50"),
   MEMORY_USED(LC.cW("MEMORY USED"), "500"),
   MEMORY_TOTAL(LC.cW("TOTAL MEMORY"), "1000"),
   SERVER_IP(LC.cW("SERVER IP"), null),
   STOPWATCH(LC.cW("STOPWATCH"), "999.95"),
   REACH(LC.cW("REACH"), "9.99"),
   COMBO(LC.cW("COMBO"), "9"),
   PING(LC.cW("PING"), "123"),
   EXAMPLE(LC.cW("EXAMPLE"), "EXAMPLE"),
   PLAYER_COUNTER(LC.cW("PLAYER COUNTER"), "999999"),
   UPTIME(LC.cW("UPTIME"), null),
   BLOCK_COUNT(LC.cW("BLOCK COUNT"), "999"),
   SPEED(LC.cW("SPEED"), "999.99999"),
   TPS(LC.cW("TPS"), "20.0");

   private Class<? extends net.badlion.clientcommon.mods.render.bF> variableRenderMod;
   private net.badlion.a.aug variableCallback;
   private final String niceName;
   private final String longestProbableString;

   private auf(String var3, String var4) {
      this.niceName = var3;
      this.longestProbableString = var4;
   }

   public static void registerCallback(net.badlion.clientcommon.mods.render.bF var0, auf var1, net.badlion.a.aug var2) {
      var1.variableCallback = var2;
      var1.variableRenderMod = (Class<? extends net.badlion.clientcommon.mods.render.bF>)var0.getClass();
   }

   public String getText() {
      return this.variableCallback.getText();
   }

   public static Set<auf> getVariables(net.badlion.clientcommon.mods.render.bF var0) {
      EnumSet var1 = EnumSet.noneOf(auf.class);

      for (auf var5 : values()) {
         if (var5.variableRenderMod == var0.getClass()) {
            var1.add(var5);
         }
      }

      return var1;
   }

   public String getNiceName() {
      return "%" + LC.translate(this.niceName) + "%";
   }

   public String getLongestProbableString() {
      return this.longestProbableString;
   }
}
