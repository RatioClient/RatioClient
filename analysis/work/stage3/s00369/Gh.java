package net.badlion.a;
import mc.*;

public class Gh extends zt {
   private static final String ahu = db.jl.ad("ts-default-icon", "blc/textures/gui/teamspeak/user_default_icon.png");
   private final PI ahn;
   private final PJ ahv;
   private final Ae<?> CF;
   private final Ah<?> YP;
   private final Ae<?> ahw;
   private aCN color = new aCN(-1);

   public Gh(PJ var1, PI var2) {
      this.ahn = var2;
      this.ahv = var1;
      this.bT("ts-menu-user");
      this.CF = new Ae<Ae<Ae<Ae<Ae<?>>>>>(ahu).bT("ts-menu-user-icon").bx(true).a(Ae.a.BOTH).a(this.color);
      Object var3 = var1.name;
      if (var1.id == db.jJ.SU()) {
         var3 = acv.BOLD + var3;
      }

      this.d(
         new zu[]{
            this.CF,
            this.YP = new Ah<Ah<?>>((String)var3).bT("ts-menu-user-name"),
            this.ahw = new Ae<Ae<?>>(var1.userTalkPower < var2.aGp && !var1.aGt ? pm.JV : pm.JU).bT("ts-menu-user-mic-icon")
         }
      );
      this.a(new Kc[]{Kc.TICK});
   }

   @Override
   public void tick() {
      super.tick();
      Object var1 = this.ahv.name;
      if (this.ahv.id == db.jJ.SU()) {
         var1 = acv.BOLD + var1;
      }

      this.YP.ca((String)var1);
      aCN var2 = this.Hv.zs().HH().getColor();
      if (this.ahv.soundMuted) {
         this.CF.cb(pm.JW);
      } else if (this.ahv.micMuted) {
         this.CF.cb(pm.JV);
      } else if (this.ahv.whispering) {
         this.CF.cb(pm.JX);
         var2.setColor(-5564660);
      } else if (this.ahv.talking) {
         this.CF.cb(pm.JX);
         if (this.ahv.commander) {
            var2.setColor(-1844192);
         }
      } else {
         this.CF.cb(ahu);
         if (this.ahv.commander) {
            var2.setColor(-673520);
         }
      }

      this.color = var2;
      this.ahw.cb(this.ahv.userTalkPower < this.ahn.aGp && !this.ahv.aGt ? pm.JV : pm.JU);
   }
}
