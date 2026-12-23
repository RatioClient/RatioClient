package net.badlion.a;
import mc.*;

public class wZ extends xa {
   @aBV
   public static final String RK = LC.b("Skin Changer");

   @Override
   protected zu<?> b(zu<?>... var1) {
      return new zt().bT("lite-skin-changer-menu-root").d(new zu[]{((Ab)new Ab().bT("lite-full-screen-menu-container")).d(var1)});
   }

   @Override
   protected zu<?> qd() {
      return ((Aa)new Aa(RK).bT("skin-changer-menu-header-container")).BU();
   }

   @Override
   protected EI<?> xX() {
      return super.xX().bU("skin-changer-menu-skin-search").bT("lite-skin-changer-menu-skin-search");
   }

   @Override
   protected Id a(BW var1, aAn var2, boolean var3) {
      return (Id)(var3 ? new Ib(var1, var2, this) : new Ic(var1, var2, this));
   }

   @Override
   protected zu<?> a(zu<?> var1) {
      return ((Ab)new Ab().bT("skin-changer-menu-right-container")).d(new zu[]{var1});
   }

   @Override
   protected BW qc() {
      return new BW(0.0F, true).bQ(false).bP(true).ay(15.0F).bT("skin-changer-menu-player-preview");
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
   }
}
