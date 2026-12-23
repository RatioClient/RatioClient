package net.badlion.a;
import mc.*;

public class AP extends Ay<AP> {
   private final iE YN;
   private final aCd YO;
   protected Ah<?> YP;

   public AP(iE var1, aCd var2) {
      this.YN = var1;
      this.YO = var2;
   }

   public void b(zu<?> var1, String var2) {
      this.bT("chat-dm-menu-open-chat")
         .d(new zu[]{var1, this.YP = new Ah<Ah<?>>(var2).bT("chat-dm-menu-open-chat-user"), new AB("chat-dm-menu-open-chat").f(new AQ(this))});
      if (this.YO.isSelected()) {
         this.bT("chat-dm-menu-open-selected");
      } else if (this.YO.getNumberOfUnreadMessages() > 0) {
         this.bT("chat-dm-menu-open-unread");
      }

      this.f(new AR(this));
   }

   private void Cf() {
      if (!this.YO.equals(db.jF.MI().getSelectedChat())) {
         this.YO.bpZ().setSelectedChat(this.YO);
         this.YN.pE();
         this.YN.pF();
         this.YN.pB();
      }
   }

   private void Cg() {
      this.YO.setHidden(true);
      LJ var1 = db.jF;
      aBZ var2 = var1.MI();
      if (var2 == aBZ.BLC) {
         var1.b(this.YO);
      }

      if (this.YO.isSelected()) {
         boolean var3 = false;

         for (aCd var5 : var1.MM().get(var2)) {
            if (!var5.isHidden()) {
               var2.setSelectedChat(var5);
               var3 = true;
               break;
            }
         }

         if (!var3) {
            var2.setSelectedChat(null);
         }
      }

      this.YN.pE();
      this.YN.pF();
   }
}
