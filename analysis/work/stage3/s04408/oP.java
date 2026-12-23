package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;

class oP implements Runnable {
   oP(oO var1, List var2, List var3, List var4) {
      this.Ju = var1;
      this.Jr = var2;
      this.Js = var3;
      this.Jt = var4;
   }

   @Override
   public void run() {
      oL.b(this.Ju.Jq).Bi();
      oL.c(this.Ju.Jq).clear();
      this.Ju.Jq.j(this.Jr);
      this.Ju.Jq.j(this.Js);
      oL.d(this.Ju.Jq).l(oL.a(this.Ju.Jq, amQ.ENDERCHEST, Collections.emptyList()));
      oL.d(this.Ju.Jq).Bl();
      oL.e(this.Ju.Jq).l(oL.a(this.Ju.Jq, amQ.BACKPACK, this.Jt));
      oL.e(this.Ju.Jq).Bl();
      oL.b(this.Ju.Jq).l(oL.c(this.Ju.Jq));
      oL.b(this.Ju.Jq).Bl();
   }
}
