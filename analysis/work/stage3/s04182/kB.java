package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class kB extends yM {
   private static final Logger LOGGER = LogManager.getLogger(kB.class);
   private String CT = "";
   private String CU = "";
   private final Set<String> CV = new HashSet<>();
   private Set<String> CW = new HashSet<>();
   private final Set<String> CX = new HashSet<>();
   private Set<String> CY = new HashSet<>();
   private long CZ;
   private final zt Da;
   private List<aFS> Db = new ArrayList<>();

   public kB() {
      this.aN(true);
      this.aM(true);
      zu var1 = ((Ab)new Ab().bT("data-pack-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("data-pack-menu-title-container"))
                  .d(new zu[]{new Ah(LC.b("Find Data Packs")).bT("data-pack-menu-title"), new AB("data-pack-menu").f(new kC(this))}),
               ((Ab)new Ab().bT("data-pack-menu-search-container")).d(new zu[]{new EN(LC.b("Search packs..."), new kD(this)).bT("data-pack-menu-search")}),
               ((Ab)new Ab().bT("data-pack-menu-options")).l(this.qE()),
               ((Ab)new Ab().bT("data-pack-menu-options")).l(this.qF()),
               this.Da = new zt().bT("data-pack-menu-list").l(this.getElements()),
               ((zo)new zo(LC.b("Upload your own packs at badlion.net/datapacks")).bT("data-pack-menu-link")).b(new kE(this))
            }
         );
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public List<zu<?>> qE() {
      ArrayList var1 = new ArrayList();
      var1.add(new Ah(LC.b("Tags:")).bT("data-pack-menu-tag-text"));

      for (aFT var5 : aFT.values()) {
         var1.add(
            ((AM)((AM)new AM().bT("data-pack-menu-tag")).d(new zu[]{new Ah(var5.getNiceName()).bT("data-pack-menu-tag-text")}))
               .j(new kG(this, var5))
               .f(new kF(this, var5))
         );
      }

      return var1;
   }

   public List<zu<?>> qF() {
      ArrayList var1 = new ArrayList();
      var1.add(new Ah(LC.b("MC Version:")).bT("data-pack-menu-tag-text"));

      for (String var3 : aFX.czp) {
         var1.add(
            ((AM)((AM)new AM().bT("data-pack-menu-tag")).d(new zu[]{new Ah(var3).bT("data-pack-menu-tag-text")})).j(new kI(this, var3)).f(new kH(this, var3))
         );
      }

      return var1;
   }

   @Override
   public List<zu<?>> getElements() {
      ArrayList var1 = new ArrayList();

      for (aFS var3 : this.Db) {
         var1.add(new CJ(var3));
      }

      return var1;
   }

   public void qG() {
      for (zu var2 : this.Da.getChildren()) {
         var2.rE();
      }

      this.Da.Bi();
      List var4 = this.getElements();
      this.Da.l(var4);

      for (zu var3 : var4) {
         var3.k(this);
      }

      this.Da.Bl();
   }

   public void a(aFS var1) {
      db.getInstance().fT().b(var1);
      db.getInstance().fI().f(new kL(var1, this));
      this.close();
   }

   public void qH() {
      db.jp.l(new kJ(this));
   }

   @Override
   public void tick() {
      if (this.CZ >= 1L) {
         if (this.Da.getChildren().size() == 0 || !(this.Da.getChildren().get(0) instanceof Ah)) {
            for (zu var2 : this.Da.getChildren()) {
               var2.rE();
            }

            this.Da.Bi();
            this.Da.y(new Ah(LC.b("Searching...")).bT("data-pack-searching-text"));

            for (zu var6 : this.Da.getChildren()) {
               var6.k(this);
            }

            this.Da.Bl();
         }

         this.CZ--;
      } else if (this.CZ == 0L) {
         boolean var5 = this.CU.isEmpty() || !this.CU.equals(this.CT);
         boolean var7 = !this.CW.equals(this.CV);
         boolean var3 = !this.CY.equals(this.CX);
         if (!var5 && !var7 && !var3) {
            this.qG();
         } else {
            this.qH();
            this.CU = this.CT;
            this.CW = new HashSet<>(this.CV);
            this.CY = new HashSet<>(this.CX);
         }

         this.CZ = -1L;
      }

      super.tick();
   }
}
