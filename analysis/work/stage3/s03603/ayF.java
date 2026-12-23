package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.tuple.Pair;

public class ayF implements YM {
   private final String cnV;
   private final String cnW;
   private final At.a cnX;
   private final At.a cnY;

   public ayF(String var1, At.a var2, String var3, At.a var4) {
      this.cnV = var1;
      this.cnW = var3;
      this.cnX = var2;
      this.cnY = var4;
   }

   @Override
   public Pair<String, zu<?>> a(Yq var1, float var2) {
      zt var3 = new zt().bT("mod-option-double-button-container");
      var3.d(new zu[]{((AO)new AO(this.cnV).bT("mod-option-button")).f(this.cnX), ((AO)new AO(this.cnW).bT("mod-option-button")).f(this.cnY)});
      FH var4 = new FH(var2, "", (String)null, var3);
      return Pair.of(this.cnV + " " + this.cnW, var4);
   }
}
