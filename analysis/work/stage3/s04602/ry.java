package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ry extends rD {
   @aBV
   public static final String Mq = LC.b("Profile Presets");
   private YB Mr;

   public ry() {
      this.bp(Mq);
   }

   @Override
   public Collection<zu<?>> vR() {
      return Arrays.asList(
         new zt().bT("profile-preset-modal-center-container").l(this.vW()),
         ((Ab)new Ab().bT("profile-preset-modal-bottom-container"))
            .d(new zu[]{((AO)new AO(LC.b("Add Profile")).f(new rz(this))).bT("profile-preset-modal-button")})
      );
   }

   private Collection<zu<?>> vW() {
      ArrayList var1 = new ArrayList();
      List var2 = db.getInstance().getModProfileManager().aop();
      Collections.sort(var2, new rA(this));

      for (YB var4 : var2) {
         var1.add(new Hd(var4).j(new rC(this, var4)).f(new rB(this, var4)));
      }

      return var1;
   }

   private void f(YB var1) {
      db.getInstance().getModProfileManager().b(var1, null);
      this.close();
      qW var2 = db.getInstance().fI().r(qW.rb());
      if (var2 != null) {
         var2.sF();
      }
   }
}
