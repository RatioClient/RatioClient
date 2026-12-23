package net.badlion.a;
import mc.*;

import java.util.regex.Pattern;
import org.apache.commons.lang3.mutable.MutableDouble;

public class ty extends zu<ty> {
   private static final Pattern PATTERN = Pattern.compile("[0-9]{1,2}:[0-9]{1,2}");
   private static final EW Og = new EW(PATTERN.toString(), new tz());
   private final agS Oh;

   public ty(agS var1, String var2) {
      this.Oh = var1;
      this.bT("replay-effects-effect-element");
      this.d(
         new zu[]{
            new Ah(var2).bT("replay-effects-effect-text-title"),
            new Ah(LC.b("Start: ")).bT("replay-effects-effect-text"),
            new EI(var1.start.toString(), Og).z(new tA(this)).ck(this.format(this.Oh.start.longValue())).bT("replay-effects-effect-input"),
            new Ah(LC.b("End: ")).bT("replay-effects-effect-text"),
            ((EI)new EI(var1.end.toString(), Og).z(new tB(this)).bT("replay-effects-effect-input")).ck(this.format(this.Oh.end.longValue()))
         }
      );
   }

   public zt a(String var1, MutableDouble var2, float var3, float var4, float var5) {
      Ah var6;
      return new zt()
         .bT("replay-effects-effect-slider-container")
         .d(
            new zu[]{
               new Ah(var1).bT("replay-effects-effect-slider-text"),
               var6 = (Ah)new Ah(var2.toString()).bT("replay-effects-effect-slider-value-text"),
               new Iw(var2).a(new tC(this, var2, var6)).bT("replay-effects-effect-slider").D(var3, var4).aM(var5)
            }
         );
   }

   public ty wF() {
      this.d(new zu[]{((AO)new AO(LC.b("Add Effect")).bT("replay-effects-effect-button")).f(new tD(this))});
      return this;
   }

   private long bt(String var1) {
      String[] var2 = var1.split(":");
      String var3 = var2[0];
      String var4 = var2[1];
      long var5 = Long.parseLong(var3) * 60000L;
      long var7 = Long.parseLong(var4) * 1000L;
      return var5 + var7;
   }

   private String format(long var1) {
      long var3 = var1 / 1000L / 60L;
      long var5 = var1 / 1000L % 60L;
      String var7 = Long.toString(var5);
      String var8;
      if (var7.length() >= 2) {
         var8 = var7.substring(0, 2);
      } else {
         var8 = "0" + var7;
      }

      return var3 + ":" + var8;
   }
}
