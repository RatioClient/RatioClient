package net.badlion.a;
import mc.*;

public class TZ implements TS {
   private static final TR aKH = new Ua();
   private static final Ui<Integer> aKI = new Ub();
   private static final Um<Integer> aKJ = new Uc();
   private static final Ui<Boolean> aKK = new Ud();
   private static final Um<Boolean> aKL = new Ue();

   @Override
   public void a(TW var1) {
      PP var2 = db.jd.abS();
      TY var3 = var1.Ut();
      PY var4 = var2.b(new Qa(var3.bounds.x, 0), PP.a.aGH, new Integer[]{0, 1, 2}, aKJ, aKI).Tp();
      var4.b(false, PP.h("of.options.CHAT_BACKGROUND", 4));
      PY var5 = var2.b(new Qa(var3.bounds.x + var3.bounds.width + 10, 0), PP.a.aGH, new Boolean[]{false, true}, aKL, aKK).Tp();
      var5.b(false, PP.h("of.options.CHAT_SHADOW", 3));
      TY var6 = var1.b(aKH);
      var6.d(var4, var5);
      ((Qd)var4).cB(db.getInstance().fK().C("ofChatBackground", 0));
      ((Qd)var5).cB(db.getInstance().fK().q("ofChatShadow", true) ? 1 : 0);
   }
}
