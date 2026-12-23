package net.badlion.a;
import mc.*;

public class kw extends kr {
   @aBV
   public static final String CP = LC.b("Emote Wheel");

   public kw() {
      super(true, aNH.EMOTE);
   }

   @Override
   protected void qA() {
      this.CL.f(() -> db.getInstance().fI().o(kw.class));
   }

   @Override
   protected void qB() {
      this.CM.f(() -> db.getInstance().fI().l(kv.class));
   }

   @Override
   public String aH(String var1) {
      dI var2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
      net.badlion.clientcommon.emotes.emotes.a var3 = var2.U(var1);
      return var3 == null ? "" : var3.kr();
   }

   @Override
   public void am(int var1) {
      dI var2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
      String var3 = var2.U(var1);
      int var4 = db.getInstance().fk().ac(var3);
      boolean var5 = db.getInstance().eY().bsc().i(aNH.EMOTE).stream().anyMatch(var1x -> var1x.bru() == var4 && !var1x.isLocked());
      if (var5) {
         db.ji.r(var2.U(var1));
      }
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Emotes").d("wheelMenu", true).Qr());
   }
}
