package net.badlion.a;
import mc.*;

public class GQ extends GK {
   private final aHW aiA;

   public GQ(aHW var1, boolean var2) {
      super(var1.getUuid(), var1.getUsername(), new aCN(var1.getColor()));
      this.aiA = var1;
      this.a(new Kc[]{Kc.MOUSE_CLICK});
      if (var2) {
         this.adb.d(new zu[]{((AC)new AC(gP.vj).f(new GR(this))).bT("party-menu-invite-accept")});
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 1 && this.H(var1, var2)) {
         ((pL)this.Hv).a(this.aiA, var1, var2);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }
}
