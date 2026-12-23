package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.Collection;

public class Hc<T extends Hc<?>> extends AM<T> {
   protected final YB Mi;
   private final Ae<?> Mj;
   private boolean insider = false;

   public Hc(YB var1) {
      this(var1, "profile-menu-profile");
   }

   public Hc(YB var1, String var2) {
      this.Mi = var1;
      this.bT(var2).j(() -> db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo().getName().equals(this.Mi.getName())).f(() -> {
         if (db.getInstance().fu().hN().equals(this.Mi.getName())) {
            db.getInstance().fJ().a(new aHI().a(aHH.a.INFO).lM(LC.b("Mod Profile")).lN(LC.b("This profile is already active")).byS());
         } else {
            boolean var1x = db.getInstance().getWrapper().getModProfileManager().j(this.Mi);
            if (var1x) {
               this.Hv.close();
               yM var2x = db.getInstance().fI().k(qW.rb());
               var2x.b(this.Hv.zH());
            } else {
               db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Mod Profile")).lN(LC.b("Failed to load or activate this profile")).byS());
            }

            db.getInstance().fI().bb(false);
         }
      }).d(new zu[]{this.Fn(), this.Mj = new Ae<Ae<?>>(var1.kr()).bT("profile-menu-profile-icon"), new zt().bT("profile-menu-profile-line").l(this.Fs())});
      this.c(Kc.MOUSE_CLICK);
   }

   protected Ah<?> Fn() {
      return new Ah<Ah<?>>(this.Mi.getName()).bT("profile-menu-profile-text");
   }

   protected Collection<zu<?>> Fs() {
      return Lists.newArrayList(
         new zu[]{
            ((AC)new AC("profile-menu-profile", gP.wJ).f(() -> {
               yM var1 = db.getInstance().fI().d(new rq(this, this.Mi), true);
               var1.b(this.Hv);
            })).b(Ae.a.BOTH).d(new zu[]{new II(LC.b("Edit")).a(IJ.a.UP)}),
            ((AC)new AC("profile-menu-profile", gP.wF).f(() -> {
               db.getInstance().getWrapper().getModProfileManager().b(this.Mi, null);
               yM var1 = db.getInstance().fI().j(qW.rb());
               var1.b(this.Hv.zH());
            })).b(Ae.a.BOTH).d(new zu[]{new II(LC.b("Clone")).a(IJ.a.UP)}),
            ((AC)new AC("profile-menu-profile", gP.vk)
                  .f(
                     () -> {
                        qk var1 = new qk(
                           LC.b("Delete Mod Profile"),
                           LC.b("Are you sure you want to delete {0}", this.Mi.getName()),
                           LC.b("Delete"),
                           LC.b("Cancel"),
                           qk.a.DELETE,
                           var1x -> {
                              if (var1x) {
                                 db.getInstance().getWrapper().getModProfileManager().l(this.Mi);
                                 yM var2 = db.getInstance().fI().j(qW.rb());
                                 var2.b(this.Hv.zH());
                              }
                           }
                        );
                        db.getInstance().fI().a(var1, true);
                     }
                  ))
               .b(Ae.a.BOTH)
               .d(new zu[]{new II(LC.b("Delete")).a(IJ.a.UP)}),
            ((AC)new AC("profile-menu-profile", gP.wG).b(Ae.a.BOTH).f(() -> {
               if (!this.insider) {
                  if (db.getInstance().fe().a(aNy.INSIDER)) {
                     this.insider = true;
                  }

                  if (!this.insider) {
                     yM var1 = db.getInstance().fI().f(new qK());
                     if (var1 != null) {
                        var1.focus();
                     }

                     return;
                  }
               }

               db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile Upload")).lN(LC.b("Uploading mod profile...")).a(aHH.a.INFO).byS());
               db.getInstance().fU().p(this.Mi);
            })).d(new zu[]{new II(LC.b("Share")).a(IJ.a.UP)})
         }
      );
   }

   public Ae<?> Ft() {
      return this.Mj;
   }
}
