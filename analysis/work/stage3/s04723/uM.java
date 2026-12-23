package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class uM extends yM {
   private static String Ps = db.jl.ad("debug-pack-icon", "blc/textures/gui/modprofile/default_icon.png");
   private static final int Pt = 9;
   private static final int Pu = 9;
   private static final String[] Pv = new String[]{
      "PvP", "Realistic", "Default", "Modern", "Simplistic", "Cartoon", "Themed", "Fpsboost", "Animated", "Modsupport", "Sound", "Other"
   };
   private final Gz HF;
   private volatile List<aIM> Pw = null;
   private String Px = "PvP";

   public uM() {
      this.aN(true);
      this.aM(true);
      Ab var1 = (Ab)((Ab)new Ab().bT("full-screen-menu-container"))
         .d(
            new zu[]{
               new Ac(LC.b("Search Packs")).BV(),
               ((Ab)new Ab().bT("resource-pack-search-menu-main-container"))
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("resource-pack-search-menu-header-container"))
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Search For Packs Online")).bT("resource-pack-search-menu-header-title"),
                                 new EN(new uN(this)).bT("resource-pack-search-menu-search"),
                                 new Dz<>(this.Px, Pv, new uO(this)).bT("resource-pack-search-menu-category-dropdown")
                              }
                           ),
                        new zt()
                           .bT("resource-pack-search-menu-bottom-container")
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("resource-pack-search-menu-left-container"))
                                    .d(
                                       new zu[]{
                                          new AO("resource-pack-search-menu-left-button", LC.b("Random Resources")).f(new uP(this)),
                                          new AO("resource-pack-search-menu-left-button", LC.b("Trending Resources")).f(new uQ(this)),
                                          new AO("resource-pack-search-menu-left-button", LC.b("Packs of the Week")).f(new uR(this))
                                       }
                                    ),
                                 this.HF = new Gz(false, 9).bT("resource-pack-search-menu-page-container").f(this.wT())
                              }
                           ),
                        ((Ab)new Ab().bT("resource-pack-search-menu-page-footer-container"))
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Information provided by our friends at ")).bT("resource-pack-search-menu-page-footer-text"),
                                 ((Ah)new Ah(LC.b("resourcepacks24.de")).bT("resource-pack-search-menu-page-footer-text"))
                                    .bT("resource-pack-search-menu-page-footer-text-link")
                              }
                           )
                     }
                  )
            }
         );
      this.HF.Fj().bT("resource-pack-search-menu-page-navigation");
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.a(aIC.GET_RANDOM_RESOURCE_PACKS);
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (var1) {
         db.getInstance().fI().k(yQ.Ak());
      }
   }

   private zu<?> wT() {
      return this.i(
         Collections.singletonList(
            new zt().bT("resource-pack-search-menu-blank-page").d(new zu[]{new Ah(LC.b("Loading...")).bT("resource-pack-search-menu-blank-page-text")})
         )
      );
   }

   private zu<?> wU() {
      return this.i(
         Collections.singletonList(
            new zt()
               .bT("resource-pack-search-menu-blank-page")
               .d(new zu[]{new Ah(LC.b("Couldn't load resource packs. Please try again later...")).bT("resource-pack-search-menu-blank-page-text")})
         )
      );
   }

   private zu<?> i(Collection<zu<?>> var1) {
      return new zt().bT("resource-pack-search-menu-blank-page").d(new zu[]{new zt().bT("resource-pack-search-menu-entries-container").l(var1)});
   }

   private Collection<zu<?>> j(Collection<aIM> var1) {
      ArrayList var2 = new ArrayList(var1.size());

      for (aIM var4 : var1) {
         var2.add(new Hv(var4, var4.ingame_name, var4.creator_name, var4.description, var4.tags, var4.created_at, var4.size, (int)var4.download, var4.rating));
      }

      return var2;
   }

   @Override
   public void tick() {
      super.tick();
      this.wV();
   }

   private void wV() {
      if (this.Pw != null) {
         if (this.Pw.size() <= 0) {
            this.k(Collections.singletonList(this.wU()));
         } else {
            ArrayList var1 = new ArrayList(9);

            for (int var2 = 0; var2 < 9 && var2 * 9 < this.Pw.size(); var2++) {
               var1.add(this.i(this.j(this.Pw.subList(var2 * 9, Math.min((var2 + 1) * 9, this.Pw.size())))));
            }

            this.k(var1);
         }

         this.Pw = null;
      }
   }

   private void k(Collection<zu<?>> var1) {
      this.HF.Fh().q(var1);
   }

   private void a(aIC var1) {
      aID var2 = new aID();
      var2.requestType = var1;
      this.a(var2);
   }

   private void a(aID var1) {
      this.k(Collections.singletonList(this.wT()));
      var1.page = 1;
      byte var2 = 9;
      if (var1.requestType == aIC.GET_RANDOM_RESOURCE_PACKS) {
         var2 = 1;
      }

      this.a(var1, var2, new ArrayList<>(81));
   }

   private void a(aID var1, int var2, List<aIM> var3) {
      db.jL.a(var1, new uS(this, var3, var1, var2));
   }
}
