package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class jn extends yM {
   private static final Logger LOGGER = LogManager.getLogger(jn.class);
   protected final EN<?> BI;
   protected final zN<aCU> BJ;
   protected zt BK;
   protected aNG BL = aNG.OTHER;
   private jn.a BM;
   private aCU BN;
   private final BW BO;
   private final List<Bk> BP = new ArrayList<>();
   private final Set<String> BQ;

   public jn(Class<? extends yM> var1, jn.a var2) {
      OP.aEk = true;
      this.aO(false);
      this.g(var1);
      if (db.minecraft.kA() == null) {
         this.aN(true);
      }

      this.aM(true);
      this.BM = var2;
      this.BQ = db.getInstance().fu().hj();
      zu var3 = this.a(
         this.qd(),
         new zt()
            .bT("full-screen-menu-main-container")
            .d(
               new zu[]{
                  this.qe(),
                  ((Ab)new Ab().bT("cosmetics-menu-center-container"))
                     .d(
                        new zu[]{
                           ((Ab)new Ab().bT("cosmetics-menu-submenu-container"))
                              .d(
                                 new zu[]{
                                    ((IH)new IH("cosmetics-menu-submenu", (String)null, LC.b("Your Cosmetics")).f(new jz(this))).s(new jo(this)),
                                    ((IH)new IH("cosmetics-menu-submenu", (String)null, LC.b("Store")).f(new jC(this))).s(new jB(this)),
                                    this.BI = this.qf()
                                 }
                              ),
                           this.BJ = this.qb()
                        }
                     ),
                  this.a(this.BO = this.qc())
               }
            )
      );
      this.p(var3);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public void pS() {
      this.BJ.m(this.pU());
      this.BI.Eg().cf("");
      this.BN = null;
   }

   public void pT() {
      for (zu var2 : this.BK.getChildren()) {
         var2.rE();
      }

      this.BK.getChildren().clear();
      this.BK.l(this.pW());

      for (zu var4 : this.BK.getChildren()) {
         var4.k(this);
      }

      this.BK.Bl();
   }

   private List<aCU> ac(boolean var1) {
      aCX var2 = db.getInstance().eY();
      if (!var1) {
         net.badlion.clientcommon.type.cosmetics.response.a var3 = var2.bsc();
         if (var3 != null) {
            return this.a(var3.buK(), true, true);
         }
      } else {
         net.badlion.clientcommon.type.cosmetics.response.b var4 = var2.bsi();
         if (var4 != null) {
            return this.a(var4.buK(), false, true);
         }
      }

      return Collections.emptyList();
   }

   private List<aCU> a(List<aCU> var1, boolean var2, boolean var3) {
      if (var3) {
         Collections.sort(var1, new jD(this));
      }

      if (var2) {
         Collections.sort(var1, new jE(this));
      }

      ArrayList var4 = new ArrayList(var1);
      Iterator var5 = var4.iterator();

      while (var5.hasNext()) {
         aCU var6 = (aCU)var5.next();
         if (var6.brv().getCategory() == aNG.OTHER || this.BL != aNG.OTHER && var6.brv().getCategory() != this.BL) {
            var5.remove();
         }
      }

      return var4;
   }

   private List<aCU> pU() {
      boolean var1 = this.BM.equals(jn.a.STORE);
      List var2 = this.ac(var1);
      var2.removeIf(var0 -> var0.getName() == null || var0.isLocked() && var0.brQ());
      return var2;
   }

   private Bk a(aCU var1) {
      aNM var2 = db.getInstance().eY().a(var1.brK());
      Object var3 = null;
      switch (var1.brv()) {
         case CAPE:
            var3 = new jF(this, var1);
            break;
         case BANDANA:
            var3 = new jG(this, var1);
            break;
         case MASK:
         case NOSE:
         case EYES:
            var3 = new jH(this, var1);
            break;
         case SHIELD:
            var3 = new jp(this, var1);
            break;
         case BOW:
            var3 = new jq(this, var1);
            break;
         case PLAYER_PET:
         case PET:
            var3 = new jr(this, var1);
            break;
         case BOOTS:
            if (var2.bHD()) {
               var3 = new js(this, var2);
            }
            break;
         case ARM_BAND:
            var3 = new jt(this, var1);
      }

      Bk var4 = this.a(var1, this.BM == jn.a.STORE, (Ch)var3);
      this.BP.add(var4);
      return var4;
   }

   @Override
   public void tick() {
      super.tick();
      ArrayList var1 = new ArrayList();
      if (this.BN != null) {
         var1.add(this.BN);
      }

      net.badlion.clientcommon.type.cosmetics.response.a var2 = db.getInstance().eY().bsc();
      if (var2 != null) {
         for (aCU var4 : var2.bwP().buE()) {
            if (this.BN == null || this.BN.brv() != var4.brv()) {
               var1.add(var4);
            }
         }
      }

      this.BO.o(var1);
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4) {
         this.BN = null;
      }

      return var4;
   }

   public void b(aCU var1) {
      this.BN = var1;
   }

   public void pV() {
      for (Bk var2 : this.BP) {
         var2.CB();
      }
   }

   protected Collection<zu<?>> pW() {
      ArrayList var1 = new ArrayList();

      for (aNG var5 : aNG.values()) {
         if (this.BM != jn.a.STORE || var5.isStore()) {
            var1.add(this.a(var5));
         }
      }

      return var1;
   }

   protected zu<?> a(aNG var1) {
      return ((IH)new IH("cosmetics-menu-category-tab", this.c(var1), aDc.i(var1)).f(new jv(this, var1))).s(new ju(this, var1));
   }

   @Override
   public void open() {
      super.open();
      this.pY();
      this.pZ();
      this.qa();
   }

   @Override
   public void render() {
      super.render();
      db.getInstance().eY().bsh().G(8.0F, 3.0F);
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      OP.aEk = false;
      db.getInstance().eY().bsg();
   }

   public aCU pX() {
      return this.BN;
   }

   protected void pY() {
      MutableBoolean var1 = this.b(this.BL);
      if (var1 != null) {
         boolean var2 = this.BL == aNG.SPRAYS ? var1.isFalse() : var1.isTrue();
         if (!var2) {
            qk var3 = new qk(
               LC.b("Warning"),
               LC.b("You have this cosmetic type disabled! Do you want to re-enable it so you can view cosmetics of this type in game?"),
               LC.b("Enable"),
               LC.b("Cancel"),
               new jw(this, var1)
            );
            yM var4 = db.getInstance().fI().f(var3);
            if (var4 != null) {
               var4.focus();
            }
         }
      }
   }

   private MutableBoolean b(aNG var1) {
      dF var2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      switch (var1) {
         case SPRAYS:
            return var2.getDisableSprays();
         case CLOAKS:
            return var2.getShowCloaks();
         case WINGS:
            return var2.getShowWings();
         case SHIELDS:
            return var2.getShowShield();
         case BANDANAS:
         case ACCESSORY:
            return var2.getShowHats();
         case WEAPONS:
            return var2.getShowItemCosmetics();
         case BOOTS:
            return var2.getShowBoots();
         case PETS:
            return var2.getShowPets();
         default:
            return null;
      }
   }

   protected void pZ() {
      dE var1 = db.getInstance().fu();
      if (var1 == null) {
         db.getInstance().eY().he(false);
      } else {
         net.badlion.clientcommon.type.cosmetics.response.b var2 = db.getInstance().eY().bsi();
         Object var3 = new ArrayList();
         if (this.BM == jn.a.STORE && var2 != null) {
            var3 = var2.buK();
         }

         if (!var3.isEmpty()) {
            int[] var4 = new int[var3.size()];
            int var5 = 0;

            for (aCU var7 : var3) {
               var4[var5] = var7.brA();
               var5++;
            }

            var1.b(var4);
            db.getInstance().fB();
            db.getInstance().eY().he(false);
         }
      }
   }

   protected void qa() {
      Lt var1 = db.getInstance().fn();
      var1.a(No.CLIENT_COSMETIC_MENU_OPEN, new JsonObject());
   }

   protected zN<aCU> qb() {
      return new zN<>(!db.eX() ? 50 : 8, 10, this.pU(), this::a)
         .b((var0, var1) -> var0.getName().toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT)))
         .bT("cosmetics-menu-cosmetics-container");
   }

   @NotNull
   protected Bk a(aCU var1, boolean var2, Ch var3) {
      return new Bk(this, var1, var2, var3);
   }

   protected <T extends zu<?>> zu<?> a(T... var1) {
      return ((Ab)new Ab().bT("full-screen-menu-container")).d(var1);
   }

   protected BW qc() {
      return new BW(-0.5F).bT("cosmetics-menu-player-preview");
   }

   protected zu<?> qd() {
      return ((Ac)new Ac(LC.b("Cosmetics")).bT("cosmetics-menu-header-container")).BV();
   }

   protected zu<?> qe() {
      return ((Ab)new Ab().bT("cosmetics-menu-left-container"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("cosmetics-menu-outfits-container")).d(new zu[]{new AO("cosmetics-menu-outfits-button", LC.b("Outfits")).f(new jx(this))}),
               this.BK = new zt().bT("cosmetics-menu-category-container").l(this.pW())
            }
         );
   }

   protected EN<?> qf() {
      return new EN<EN<?>>(new jy(this)).bT("cosmetics-menu-cosmetics-search");
   }

   protected zu<?> a(zu<?> var1) {
      return ((Ab)new Ab().bT("cosmetics-menu-right-container"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("cosmetics-menu-player-preview-header")).y(new Ah(LC.b("Preview Cosmetic")).bT("cosmetics-menu-player-preview-text")), var1
            }
         );
   }

   protected String c(aNG var1) {
      String var2 = "cosmetics-category-icon-" + var1.getIconName();
      if (!db.jl.md(var2)) {
         db.jl.ad(var2, "blc/textures/slideout/cosmetics/" + var1.getIconName() + ".png");
      }

      return var2;
   }

   public static enum a {
      STORE,
      YOUR_COSMETICS;

      public String getNiceName() {
         return this == STORE ? "Store" : "Your Cosmetics";
      }
   }
}
