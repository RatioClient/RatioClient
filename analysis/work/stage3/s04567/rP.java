package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class rP extends rD {
   @aBV
   public static final String MD = LC.b("Your uploaded profiles");
   private zt Bc;
   private List<YB> profiles = new ArrayList<>();

   public rP() {
      this.bp(MD);
      this.wc();
   }

   @Override
   public Collection<zu<?>> vR() {
      return Collections.singleton(this.Bc = new zt().bT("profile-upload-modal-center-container").l(this.wa()));
   }

   private List<zu<?>> wa() {
      ArrayList var1 = new ArrayList();

      for (YB var3 : this.profiles) {
         var1.add(new GU(this, var3, true));
      }

      return var1;
   }

   public void wb() {
      this.Bc.rE();
      this.Bc.getChildren().clear();
      this.Bc.l(this.wa());
      this.Bc.k(this);
      this.Bc.Bl();
   }

   public void wc() {
      db.getInstance().fU().a(null, null, db.minecraft.lT().getPlayerUUID(), aHx.a.MOST_RECENT, 0, 30);
   }

   public List<YB> vZ() {
      return this.profiles;
   }
}
