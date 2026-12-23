package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class sr extends qH {
   public static final int WIDTH = 1500;
   public static final int HEIGHT = 1234;
   private final ahV Nh;
   private final Ar Ni;
   private final Ar Nj;
   private final List<Hk<?>> Nk = new ArrayList<>();
   private boolean Nl = true;
   private boolean Nm = false;

   public sr() {
      this.aM(true);
      this.Nh = db.getInstance().fC().wr();
      this.wp();
      Ab var1 = (Ab)((Ab)new Ab().bT("replay-players-menu-container"))
         .d(
            new zu[]{
               new zt()
                  .bT("replay-players-menu-main-container")
                  .d(
                     new zu[]{
                        new Aa().BU(),
                        ((Ab)new Ab().bT("replay-players-menu-top-container"))
                           .d(new zu[]{new Ah(LC.b("Spectate Player")).bT("replay-players-menu-font"), new Ah(LC.b("Visible")).bT("replay-players-menu-font")}),
                        ((Ab)new Ab().bT("replay-players-menu-center-container")).l(this.Nk),
                        ((Ab)new Ab().bT("replay-players-menu-bottom-container"))
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("replay-players-menu-option")
                                    .d(
                                       new zu[]{
                                          new Ar(new ss(this), this.wq()).bT("replay-players-menu-checkbox"),
                                          new Ah(LC.b("Remember Hidden Players")).bT("replay-players-menu-font")
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-players-menu-option")
                                    .d(
                                       new zu[]{
                                          this.Nj = new Ar(new st(this), this.Nl).bT("replay-players-menu-checkbox"),
                                          new Ah(LC.b("Show All")).bT("replay-players-menu-font")
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-players-menu-option")
                                    .d(
                                       new zu[]{
                                          this.Ni = new Ar(new su(this), !this.Nm).bT("replay-players-menu-checkbox"),
                                          new Ah(LC.b("Hide All")).bT("replay-players-menu-font")
                                       }
                                    )
                              }
                           )
                     }
                  )
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (this.wq()) {
         afR var2 = db.getInstance().fC();
         agW var3 = var2.bcp;
         if (var3 != null) {
            var3.aAD().e(var2.wr().aBQ());
         }
      }

      db.getInstance().getModProfileManager().aoe();
      db.minecraft.k(null);
   }

   private void wp() {
      boolean var1 = net.badlion.clientcommon.util.aP.bBE();

      for (UP var3 : db.minecraft.kA().ang()) {
         if (!(var3.Za() instanceof ahX)) {
            if (var1) {
               int var4 = var3.WI().version();
               if (var4 < 3 || var4 > 4) {
                  continue;
               }
            }

            boolean var5 = this.Nh.w(var3.WI());
            if (var5) {
               this.Nl = false;
            } else {
               this.Nm = true;
            }

            this.Nk.add(new Hk(this, var3, var5));
         }
      }
   }

   private boolean wq() {
      return db.getInstance().getActiveModProfile().getReplay().azu().booleanValue();
   }

   public ahV wr() {
      return this.Nh;
   }

   public void ax(boolean var1) {
      this.Nj.value = var1;
   }

   public void ay(boolean var1) {
      this.Ni.value = var1;
   }
}
