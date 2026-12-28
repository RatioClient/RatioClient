package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class rM extends rD {
   static List a(rM var0) {
      return var0.tags;
   }

   static EN b(rM var0) {
      return var0.BI;
   }

   static void a(rM var0, String var1) {
      var0.bq(var1);
   }

   @aBV
   public static final String My = LC.b("Search Online Profiles");
   private zu<?> Mz;
   private EN<?> BI;
   private Gz HF;
   private Ah<?> MA;
   private List<YB> MB = new ArrayList<>();
   private final List<String> tags = new ArrayList<>();
   private aHx.a sortOrder = aHx.a.MOST_POPULAR;

   public rM() {
      this.bp(My);
      this.bq("");
   }

   @Override
   public Collection<zu<?>> vR() {
      return Arrays.asList(
         new zt()
            .bT("profile-search-modal-top-container")
            .d(
               new zu[]{
                  new zt()
                     .bT("profile-search-modal-line")
                     .d(new zu[]{this.BI = new EN<>().B(this::bq).bT("profile-search-modal-search"), new Dz<>(aHx.a.MOST_POPULAR, aHx.a.values(), var1 -> {
                        this.sortOrder = var1;
                        this.bq(this.BI.Eg().DU());
                     }, aHx.a::getNiceName).bT("profile-search-modal-dropdown")}),
                  new zt().bT("profile-search-modal-button-container").l(this.vX())
               }
            ),
         this.Mz = new zt().bT("profile-search-modal-center-container").d(new zu[]{this.HF = this.ta()})
      );
   }

   private Collection<zu<?>> vX() {
      ArrayList var1 = new ArrayList();

      for (YK var5 : YK.values()) {
         if (var5 != YK.ALL) {
            var1.add(new IH(var5.getTagName()).s(new rO(this, var5)).f(new rN(this, var5)).bT("profile-search-modal-button"));
         }
      }

      return var1;
   }

   private Gz ta() {
      ArrayList var1 = new ArrayList();
      zu var2 = new zt().bT("profile-search-modal-page");
      if (this.MB != null) {
         for (int var3 = 0; var3 < this.MB.size(); var3++) {
            if (var3 > 0 && var3 % 25 == 0) {
               var1.add(var2);
               var2 = new zt().bT("profile-search-modal-page");
            }

            YB var4 = this.MB.get(var3);
            if (var4.anR() == null) {
               var4.fb(gP.wE.nz());
            }

            var2.y(new GU(this, var4, db.minecraft.lT().getPlayerUUID().equals(var4.anH())));
         }
      }

      var1.add(var2);
      return new Gz(Math.min(5, var1.size())).bT("profile-search-modal-page-element").q(var1);
   }

   public void qG() {
      if (this.HF != null) {
         this.HF.Fh();
         this.HF.rE();
         this.Mz.getChildren().remove(this.HF);
         this.HF = null;
      }

      if (this.MA != null) {
         this.MA.rE();
         this.Mz.getChildren().remove(this.MA);
         this.MA = null;
      }

      if (this.MB != null) {
         this.HF = this.ta();
         this.Mz.y(this.HF);
         this.HF.k(this);
         this.Mz.Bl();
      } else {
         this.br(LC.b("No profiles found"));
      }
   }

   public void vY() {
      this.bq(this.BI.Eg().DU());
   }

   private void bq(String var1) {
      if (this.HF != null) {
         this.HF.rE();
         this.Mz.getChildren().remove(this.HF);
         this.HF = null;
      }

      if (this.MA == null) {
         this.br(LC.b("Loading..."));
      }

      db.getInstance().fU().a(var1, this.tags, null, this.sortOrder, 0, 30);
   }

   private void br(String var1) {
      this.MA = new Ah<Ah<?>>(var1).bT("profile-search-modal-text");
      this.Mz.y(this.MA);
      this.MA.k(this);
      this.Mz.Bl();
   }

   public List<YB> vZ() {
      return this.MB;
   }
}
