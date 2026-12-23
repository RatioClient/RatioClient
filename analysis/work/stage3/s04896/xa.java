package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Future;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class xa extends yM {
   @aBV
   public static final String RK = LC.b("Skin Changer");
   private static final Logger LOGGER = LogManager.getLogger(xa.class);
   protected final EI<?> RL;
   protected final zV BX;
   private final BW BZ;
   private final Future<Set<aAn>> RM;
   private final Ah<?> RN;
   private final Future<aAn> RO;
   private Set<aAn> RP;
   private aAn RQ;
   private xa.a RR = xa.a.ALL;
   private Id RS;
   private net.badlion.a.xo RT = net.badlion.a.xo.NAME_ASC;

   public xa() {
      String var1 = db.minecraft.lT().getUsername();
      this.RM = db.getInstance().fb().bpf();
      this.RO = db.jp.b(new xb(this, var1));
      if (db.minecraft.kA() == null) {
         this.aN(true);
         this.g(yQ.Aj());
      }

      this.aO(false);
      this.aM(true);
      this.RN = new Ah(var1);
      this.BZ = this.qc();
      this.RL = this.xX();
      zu var2 = this.b(
         this.qd(),
         new zt()
            .bT("full-screen-menu-main-container")
            .d(new zu[]{((Ab)new Ab().bT("skin-changer-skin-menu-center-container")).d(new zu[]{this.xY(), this.BX = this.yb()}), this.a(this.BZ)})
      );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.a(new yX(zc.CENTER, 100L));
      this.xZ();
   }

   protected zu<?> b(zu<?>... var1) {
      return ((Ab)new Ab().bT("full-screen-menu-container")).d(var1);
   }

   protected zu<?> qd() {
      return ((Ac)new Ac(RK).bT("skin-changer-menu-header-element")).BV();
   }

   private zu<?> xY() {
      return ((Ab)new Ab().bT("skin-changer-menu-submenu-container"))
         .d(
            new zu[]{
               ((IH)new IH("skin-changer-menu-submenu", (String)null, LC.b("All")).f(new xf(this))).s(new xe(this)),
               ((IH)new IH("skin-changer-menu-submenu", (String)null, LC.b("Favorites")).f(new xh(this))).s(new xg(this)),
               this.wS(),
               this.RL,
               ((AO)new AO(LC.b("Add")).f(new net.badlion.a.xi(this))).bT("skin-changer-menu-submenu-btn-sml")
            }
         );
   }

   public void xZ() {
      this.BX.BN();
      db.jp.l(new xj(this));
   }

   public void ya() {
      ArrayList var1 = new ArrayList();
      aAn var2 = this.RQ;
      boolean var3 = this.yf();
      if (var2 != null) {
         Id var4 = this.a(this.BZ, var2, true);
         if (var3) {
            var4.Gi();
         }

         this.a(var4);
         zV.a var5 = new zV.a(var2.getName(), var4);
         var1.add(var5);
      }

      ArrayList var9 = new ArrayList<>(this.RP);
      Collections.sort(var9, this.RT.skinComparator());

      for (aAn var6 : var9) {
         if ((this.RR != xa.a.FAVORITES || var6.isFavorite()) && (!Objects.equals(var6, var2) || !var3)) {
            Id var7 = this.a(this.BZ, var6, false);
            zV.a var8 = new zV.a(var6.getName(), var7);
            var1.add(var8);
         }
      }

      this.BX.n(var1);

      for (zu var12 : this.BX.getChildren()) {
         var12.k(this);
      }

      this.BX.Bl();
   }

   protected EI<?> xX() {
      return new EI<EI<EI<EI<?>>>>(LC.b("Search...")).A(new xl(this)).bk(16).bT("skin-changer-menu-skin-search");
   }

   private void bz(String var1) {
      db.jp.l(new xm(this, var1));
   }

   private zV yb() {
      return new zV().bT((db.eX() ? "lite-" : "") + "skin-changer-menu-skin-container");
   }

   protected zu<?> wS() {
      return new Dz<>(this.RT, net.badlion.a.xo.values(), new net.badlion.a.xc(this), new xd(this)).bT("skin-changer-menu-submenu-btn-sml");
   }

   protected Id a(BW var1, aAn var2, boolean var3) {
      return (Id)(var3 ? new HR(var1, var2, this) : new Id(var1, var2, this));
   }

   protected zu<?> a(zu<?> var1) {
      return ((Ab)new Ab().bT("skin-changer-menu-right-container"))
         .d(new zu[]{((Ab)new Ab().bT("skin-changer-menu-player-preview-header")).y(this.RN.bT("skin-changer-menu-player-preview-text")), var1});
   }

   protected BW qc() {
      return new BW(-0.5F).bQ(false).bP(true).ay(15.0F).bT("skin-changer-menu-player-preview");
   }

   public Ah<?> yc() {
      return this.RN;
   }

   public Id yd() {
      return this.RS;
   }

   public void a(Id var1) {
      this.RS = var1;
      this.RS.bT("skin-element-active-outline");
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().fb().i(this.RP);
   }

   public void a(aAn var1, boolean var2) {
      if (var2) {
         this.RP.remove(var1);
      }

      this.xZ();
   }

   public void ye() {
      if (this.RQ != null && this.RP != null) {
         this.RP.add(this.RQ);
         this.xZ();
      }
   }

   public boolean yf() {
      return this.RP != null && this.RP.contains(this.RQ);
   }

   public zV yg() {
      return this.BX;
   }

   public void a(aAn var1) {
      this.RQ = var1;
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Skins").Qr());
   }

   private static enum a {
      ALL,
      FAVORITES;
   }
}
