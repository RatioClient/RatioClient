package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public class jS extends jn {
   public jS(Class<? extends yM> var1, jn.a var2) {
      super(var1, var2);
   }

   @Override
   protected <T extends zu<?>> zu<?> a(T... var1) {
      return new zt().bT("lite-cosmetics-menu-root").d(new zu[]{((Ab)new Ab().bT("lite-full-screen-menu-container")).d(var1)});
   }

   @Override
   protected BW qc() {
      return new BW(-0.15F, true).bT("cosmetics-menu-player-preview");
   }

   @NotNull
   @Override
   protected Bk a(aCU var1, boolean var2, Ch var3) {
      return new Bz(this, var1, var2, var3);
   }

   @Override
   protected zu<?> qd() {
      return ((Aa)new Aa(LC.b("Cosmetics")).bT("cosmetics-menu-header-container")).BU();
   }

   @Override
   protected zN<aCU> qb() {
      return super.qb().bU("cosmetics-menu-cosmetics-container").bT("lite-cosmetics-menu-cosmetics-container");
   }

   @Override
   protected zu<?> qe() {
      return ((Ab)new Ab().bT("lite-cosmetics-menu-left-container"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("cosmetics-menu-outfits-container")).d(new zu[]{new AO("cosmetics-menu-outfits-button", LC.b("Outfits")).f(new jT(this))}),
               this.BK = new zt().bT("cosmetics-menu-category-container").l(this.pW())
            }
         );
   }

   @Override
   protected zu<?> a(aNG var1) {
      return ((IH)new IH("lite-cosmetics-menu-category-tab", this.c(var1), aDc.i(var1)).f(new jV(this, var1))).s(new jU(this, var1));
   }

   @Override
   protected EN<?> qf() {
      return new EN<EN<?>>(new jW(this)).bT("lite-cosmetics-menu-cosmetics-search");
   }

   @Override
   protected zu<?> a(zu<?> var1) {
      return ((Ab)new Ab().bT("cosmetics-menu-right-container")).d(new zu[]{var1});
   }
}
