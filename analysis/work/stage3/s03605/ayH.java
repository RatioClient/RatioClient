package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class ayH extends YN<ayH, MutableBoolean> {
   private final MutableBoolean aSn;
   private final zu<?> coc;
   private final Runnable cod;
   private final Runnable coe;

   public ayH(String var1, MutableBoolean var2, zu<?> var3, Runnable var4, Runnable var5) {
      super(var1);
      this.aSn = var2;
      this.coc = var3;
      this.cod = var4;
      this.coe = var5;
   }

   @Override
   public zu<?> a(YR var1, Yq var2, float var3) {
      FH var4 = new FH(var3, this.getName(), this.getDescription(), new Aw(this.aSn, var1x -> this.cod.run()));
      if (this.coc != null) {
         var4.y(this.coc);
      }

      var4.y(
         ((AC)((AC)new AC(gP.yw).f(this.coe::run)).c(new String[]{this.coc == null ? "waypoint-group-list-rendermode" : "", "waypoint-group-list-button-elm"}))
            .y(new II(LC.b("Click to reset to default!"), "modoption").a(IJ.a.MOUSE_RIGHT).cI(true).cB(true))
      );
      return var4;
   }
}
