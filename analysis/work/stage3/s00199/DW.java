package net.badlion.a;
import mc.*;

public class DW extends DP {
   private final im adf;
   private final aGf adn;

   public DW(im var1, aGf var2) {
      super("", var2.getUsername(), var2.Fm(), var2.bxv() ? LC.b("Incoming Friend Request") : LC.b("Outgoing Friend Request"), new aCN(0), new aCN(-1), null);
      this.adf = var1;
      this.adn = var2;
      if (this.adn.bxv()) {
         this.adb.y(((AC)new AC(gP.wt).f(new DX(this, var2))).bT("friends-menu-friends-container-entry-accept-friend"));
      }

      this.adb.y(((AC)new AC(gP.wu).f(new DY(this, var2))).bT("friends-menu-friends-container-entry-deny-friend"));
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2) && this.adn.bxv() && var3 == 1) {
         this.adf.a(this.adn, var1, var2);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }
}
