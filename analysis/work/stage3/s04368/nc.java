package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

public abstract class nc extends yM {
   public static Yq Gl = null;
   protected static YB Gm = null;
   protected static final Map<String, Float> Gn = new HashMap<>();
   protected final List<Yq> Go = new ArrayList<>();
   protected EN<?> BI;
   protected String Gp = "";
   protected AtomicBoolean Gq = new AtomicBoolean(false);
   protected Yq Gr = null;
   protected String Gs = "";
   public static String Gt = "";
   protected Yv Gu = Yv.ALL;
   protected Yv Gv = this.Gu;
   protected zt Gw;
   protected zt Gx;
   protected zt Gy;
   protected CY Gz;
   protected Yq GA;
   protected zt GB;
   protected zV GC;
   protected String GD;
   protected HJ Dw;
   protected boolean GE = true;
   protected Map<String, FN> GF = new LinkedHashMap<>();
   protected boolean GH = false;
   protected net.badlion.clientcommon.util.bo GI = null;
   public int GJ = net.badlion.clientcommon.util.W.c(db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arp().Ay());

   public nc() {
      this.sd();
      this.aM(true);
      this.zy().bf(false);
      if (ThreadLocalRandom.current().nextFloat() < 0.1F && Calendar.getInstance().get(5) == 1 && Calendar.getInstance().get(2) == 3) {
         db.minecraft.a(net.badlion.clientcommon.util.ck.CREEPER_PRIMED, 0.5F);
      }
   }

   public void aK(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);
      if (this.Gy != null && this.Gy.isRegistered()) {
         if (!this.Gp.equalsIgnoreCase(var1)) {
            this.Gp = var1;
            this.sd();
            this.Gq.set(true);
         }
      } else if (this.GC != null && this.GC.isRegistered()) {
         this.Gr = this.GA;
         this.Gs = var1;
         this.GC.aK(var1);
      }
   }

   @Override
   public void render() {
      if (this.sb() || this.sc()) {
         for (zu var2 : this.Gy.getChildren()) {
            var2.rE();
         }

         this.Gy.getChildren().clear();
         this.Gy.d(new zu[]{this.rK()});

         for (zu var4 : this.Gy.getChildren()) {
            this.o(var4);
         }

         this.Gy.Bl();
      }

      super.render();
   }

   @Override
   protected void open() {
      super.open();
      if (Gl != null && db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == Gm) {
         this.d(Gl);
      }

      this.qa();
      db.getInstance().fn().b("badlion_opened_mod_menu", new JsonObject());
   }

   private void qa() {
      Lt var1 = db.getInstance().fn();
      var1.a(No.CLIENT_MOD_MENU_OPEN, new JsonObject());
   }

   public void ah(boolean var1) {
      this.se();
      this.GA = null;
      this.Gw.y(this.Gx);
      if (var1) {
         this.Gx.k(this);
         this.Gw.Bl();
      }

      this.BI.Eg().cf(this.Gp);
      this.Gr = null;
      this.Gs = "";
      if (var1) {
         Gl = null;
      }
   }

   public void sa() {
      this.Gy.rE();
      this.Gy.getChildren().clear();
      this.Gy.d(new zu[]{this.rK()});
      this.Gy.k(this);
      this.Gy.Bl();
   }

   public boolean sb() {
      return this.Gq.getAndSet(false);
   }

   public boolean sc() {
      if (this.Gv != this.Gu) {
         this.Gv = this.Gu;
         this.sd();
         return true;
      } else {
         return false;
      }
   }

   protected boolean d(Yq var1, String var2) {
      if (!var1.isShowInModslist()) {
         return false;
      } else {
         if (!var2.isEmpty()) {
            boolean var3 = false;
            ArrayList var4 = new ArrayList<>(var1.getNames());
            if (db.eX()) {
               ayS var5 = var1.getSection();
               if (var5 != null) {
                  var4.add(var5.getName());
               }
            }

            for (String var6 : var4) {
               var6 = var6.toLowerCase(Locale.ROOT).replaceAll(" ", "");
               if (var6.contains(var2)) {
                  var3 = true;
                  break;
               }
            }

            if (!var3) {
               return false;
            }
         }

         return this.Gu == Yv.ALL || var1.getModFilters().contains(this.Gu);
      }
   }

   public void sd() {
      List var1 = db.getInstance().getWrapper().getActiveModProfile().getAllMods();
      this.Go.clear();
      String var2 = this.sg();

      for (Yq var4 : var1) {
         if (this.d(var4, var2)) {
            this.Go.add(var4);
         }
      }
   }

   public boolean J(int var1, int var2) {
      return this.Gy != null && this.Gy.isRegistered() && this.Gy.H(var1, var2);
   }

   public net.badlion.clientcommon.util.bo K(int var1, int var2) {
      for (Da var4 : this.Gz.Df()) {
         if (var4.BP() instanceof FA && var4.BP().H(var1, var2)) {
            return ((FA)var4.BP()).getCategory();
         }
      }

      return null;
   }

   public FT<?> L(int var1, int var2) {
      for (Da var4 : this.Gz.Df()) {
         if (var4.BP() instanceof FT && var4.BP().H(var1, var2)) {
            return (FT<?>)var4.BP();
         }
      }

      return null;
   }

   protected abstract zu<?> rK();

   @Override
   public boolean p(int var1, int var2, int var3) {
      if (this.GE && var3 == 1 && this.J(var1, var2) && this.Dw == null) {
         net.badlion.clientcommon.util.bn var4 = db.getInstance().getWrapper().getActiveModProfile().getModCategories();
         this.Dw = new HJ(400, 250, () -> {
            this.Dw.rE();
            this.getElements().remove(this.Dw);
            this.Dw = null;
         }).bT("right-click-right-margin").a(new Ku(var1), new Ku(var2 + 10));
         FT var5 = this.L(var1, var2);
         if (var5 != null && db.eX() && !var5.sy().isForceAdded()) {
            this.Dw.a(() -> {
               var5.sy().setModAdded(false);
               this.sd();
               this.sa();
            }, new Ah(LC.b("Remove mod")).bT("right-click-option-text"));
         }

         this.Dw.a(() -> db.getInstance().fI().a(new qp(LC.b("Create New Category"), LC.b("Category Name:"), LC.b("Cancel"), LC.b("Create"), null, var2x -> {
            net.badlion.clientcommon.util.bo var3x = var4.mw(var2x);
            if (var3x != null) {
               this.sa();
               this.GH = true;
            }
         }).ay(30), true), new Ah(LC.b("Create Category")).bT("right-click-option-text"));
         net.badlion.clientcommon.util.bo var6 = this.K(var1, var2);
         boolean var7 = var6 != null && var4.bCj() != var6 && var4.bCk() != var6;
         if (var7) {
            this.Dw.FZ();
            this.Dw
               .a(
                  () -> db.getInstance()
                     .fI()
                     .a(new qp(var6.getName(), LC.b("Edit Category Name"), LC.b("Category Name:"), LC.b("Cancel"), LC.b("Edit"), null, var3x -> {
                        if (!var3x.isEmpty() && var4.my(var3x) == null) {
                           var4.a(var6, var3x);
                           this.GH = true;
                           this.sa();
                        }
                     }).ay(30), true),
                  new Ah(LC.b("Edit Category Name")).bT("right-click-option-text")
               );
            this.Dw
               .a(
                  () -> db.getInstance()
                     .fI()
                     .a(
                        new qk(
                           LC.b("Delete Category"),
                           LC.b("Are you sure you would like to delete category {0}?", var6.getName()),
                           LC.b("Confirm"),
                           LC.b("Cancel"),
                           var3x -> {
                              if (var3x) {
                                 var4.f(var6);
                                 this.GH = true;
                                 this.sa();
                              }
                           }
                        ),
                        true
                     ),
                  new Ah(LC.b("Delete Category")).bT("right-click-option-text")
               );
         }

         if (var5 != null) {
            this.Dw.FZ();
            HJ var8 = this.Dw.g(new Ah(LC.b("Move to")).bT("right-click-option-text"));
            Yq var9 = var5.sy();

            for (net.badlion.clientcommon.util.bo var11 : var4.bCi()) {
               if (!var11.equals(var5.getCategory())) {
                  var8.a(() -> {
                     var5.getCategory().w(var9);
                     var11.u(var9);
                     var9.setFavorite("Favorites".equals(var11.getName()));
                     this.sa();
                  }, new Ah(var11.getName()).bT("right-click-option-text"));
               }
            }
         }

         this.p(this.Dw);
         this.Dw.k(this);
         this.Dw.Bl();
      }

      return super.p(var1, var2, var3);
   }

   public void se() {
      if (this.GB != null) {
         if (this.GA != null) {
            YC var1 = db.getInstance().getWrapper().getModProfileManager();
            if (!db.getInstance().fu().a(this.GA)) {
               if (var1.aok().containsKey(this.GA.getClass())) {
                  db.getInstance().fu().b(this.GA);
               } else if (var1.v((Class<? extends Yq>)this.GA.getClass()) && db.getInstance().fu().c(this.GA)) {
                  db.getInstance().fu().b(this.GA);
               }
            }
         }

         net.badlion.a.zw var5 = this.GB.Bj();

         for (zu var3 : var5.getChildren()) {
            if (var3 instanceof zV) {
               zV var4 = (zV)var3;
               Gn.put(this.GD, var4.Bj().Bz().nD());
            }
         }

         this.GB.nQ();
         this.GC.BN();
         this.GB.rE();
         this.Gw.getChildren().remove(this.GB);
         this.GC = null;
         this.GB = null;
      }
   }

   public void d(Yq var1) {
      if (!this.j(var1)) {
         Gl = var1;
         Gm = db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
         this.GA = var1;
         this.GH = true;
         this.GD = var1.getCurrentOptionsKey();
         Float var2 = Gn.get(this.GD);
         if (var2 != null && var2 > 0.0F) {
            net.badlion.a.zw var3 = this.GB.Bj();

            for (zu var5 : var3.getChildren()) {
               if (var5 instanceof zV) {
                  zV var6 = (zV)var5;
                  var6.Bj().Bz().c(var2, false);
               }
            }
         }

         if (this.GA.equals(this.Gr)) {
            this.BI.Eg().a(this.Gs, false, !this.Gs.isEmpty());
         } else {
            this.BI.Eg().a("", false, false);
         }
      }
   }

   public void sf() {
      if (this.GA != null) {
         this.d(this.GA);
      }
   }

   public void e(Yq var1, String var2) {
      if (!this.j(var1)) {
         this.d(var1);
         this.BI.Eg().a(var2, false, !var2.isEmpty());
      }
   }

   private boolean j(Yq var1) {
      yM var2 = var1.anz();
      if (var2 != null) {
         this.close(false);
         db.getInstance().fI().a(var2, true);
         return true;
      } else {
         return false;
      }
   }

   protected boolean a(Da var1, Da var2) {
      if (var1.BP() instanceof FT) {
         return var2 != null;
      } else {
         return !(var1.BP() instanceof FA) ? true : var2 == null || var2.BP() instanceof FA;
      }
   }

   protected boolean b(Da var1, Da var2) {
      if (var1.BP() instanceof FT) {
         FT var3 = (FT)var1.BP();
         if (var2 == null) {
            return false;
         } else if (var2.BP() instanceof FA) {
            FA var5 = (FA)var2.BP();
            this.a(var3.sy(), var3.getCategory(), null, var5.getCategory());
            var3.e(var5.getCategory());
            return true;
         } else if (var2.BP() instanceof FT) {
            FT var4 = (FT)var2.BP();
            this.a(var3.sy(), var3.getCategory(), var4.sy(), var4.getCategory());
            var3.e(var4.getCategory());
            return true;
         } else {
            return false;
         }
      } else {
         if (var1.BP() instanceof FA) {
            if (var2 == null) {
               this.a(null, ((FA)var1.BP()).getCategory(), null, null);
               return true;
            }

            if (var2.BP() instanceof FA) {
               this.a(null, ((FA)var1.BP()).getCategory(), null, ((FA)var2.BP()).getCategory());
               return true;
            }

            if (var2.BP() instanceof FT) {
               this.a(null, ((FA)var1.BP()).getCategory(), null, ((FT)var2.BP()).getCategory());
               return true;
            }
         }

         return false;
      }
   }

   protected void a(Yq var1, net.badlion.clientcommon.util.bo var2, Yq var3, net.badlion.clientcommon.util.bo var4) {
      if (var1 != null) {
         var2.w(var1);
         var1.setFavorite(db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCk().equals(var4));
         if (var3 != null) {
            var4.a(var4.v(var3) + 1, var1);
            this.GH = true;
         } else {
            if (!var4.isOpen()) {
               var4.s(var1);
            } else {
               var4.a(0, var1);
            }

            this.GH = true;
         }
      } else if (!var2.equals(var4)) {
         LinkedList var5 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCi();
         var5.remove(var2);
         if (var4 != null) {
            var5.add(var5.indexOf(var4) + 1, var2);
            this.GH = true;
         } else {
            var5.add(0, var2);
            this.GH = true;
         }
      }
   }

   public void b(net.badlion.clientcommon.util.bo var1) {
      var1.bX(!var1.isOpen());
      this.GH = true;
      this.GI = var1;
      this.sa();
   }

   protected void a(Yq var1, Aq<?> var2) {
      if (var1.isForceEnabled()) {
         var2.y(new II(LC.b("This mod is force enabled")).a(IJ.a.DOWN));
      } else if (var1.isForceDisabled()) {
         var2.y(new II(LC.b("This mod is force disabled")).a(IJ.a.DOWN));
      }
   }

   protected zu<?> k(Yq var1) {
      return this.f(var1, "");
   }

   protected zu<?> f(Yq var1, String var2) {
      String var3 = (var2.isEmpty() ? "" : var2 + "-") + "mod-options-info-container";
      zt var4 = new zt().bT(var3);
      List var5 = var1.getModCredits();
      if (!var5.isEmpty()) {
         IJ var6 = new IJ();
         AC var7 = (AC)new AC("mod-options-info-mod-credits", gP.wD)
            .y(
               ((IJ)((IJ)var6.a(net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
                     .h(1.0F, 1.0F, Float.MAX_VALUE, Float.MAX_VALUE))
                  .cF(true)
                  .a(IJ.a.MOUSE_LEFT)
                  .cH(true)
            );

         for (Yu var9 : var5) {
            var6.y(((Ah)new Ah(var9.getDescription()).oA()).bT("mod-options-info-mod-credits-text"));
         }

         for (Yu var13 : var5) {
            for (Entry var11 : var13.anE().entrySet()) {
               var6.y(
                  ((AC)((AC)new AC(((Yu.a)var11.getKey()).getTextureKey()).bT("mod-options-info-mod-credits-social-icon"))
                        .f(() -> db.minecraft.dI((String)var11.getValue())))
                     .b(Ae.a.BOTH)
               );
            }
         }

         var4.y(var7);
      }

      if (var1.getWikiUrl() != null && !var1.getWikiUrl().isEmpty()) {
         var4.y(this.h(var1));
      }

      var4.y(this.g(var1));
      return var4;
   }

   protected void l(Yq var1) {
      this.a(var1, var0 -> true);
   }

   protected void a(Yq var1, Function<String, Boolean> var2) {
      this.GF.clear();
      Ys var3 = (Ys)var1;
      boolean var4 = var3.isShouldUseSettingsCategorySquares();
      float var5 = this.Gw.width - 20.0F;
      var5 /= db.getInstance().fu().hy().getScaleFactor();
      Map var6 = var1.getSettings(this.TW, var5);
      if (var4) {
         String var7 = var3.getCurrentCategoryShown();
         Map var8 = (Map)var6.get(YJ.NONE.getName());
         if (var7.isEmpty()) {
            for (Entry var10 : var8.entrySet()) {
               if ((Boolean)var2.apply(var10.getValue())) {
                  FN var11 = (FN)var10.getKey();
                  boolean var12 = false;

                  for (zu var14 : var11.EJ().getElements()) {
                     if (var14 instanceof FH) {
                        var12 = ((FH)var14).EE() && !db.getInstance().fu().a(var1, ((FH)var14).getFieldName());
                        if (var12) {
                           break;
                        }
                     }
                  }

                  FZ var28 = new FZ(var3, this, var11, var12);
                  this.a(var28);
                  this.GC.a(new zV.a((String)var10.getValue(), var28));
               }
            }
         } else {
            for (Entry var21 : var8.entrySet()) {
               if (((String)var21.getValue()).equals(var7)) {
                  FN var25 = (FN)var21.getKey();

                  for (zu var29 : var25.EJ().getElements()) {
                     if (var29 instanceof zV.b) {
                        this.GC.a(new zV.a(((zV.b)var29).BS(), var29));
                     } else if (var29 instanceof FH) {
                        this.GC.a(new zV.a(((FH)var29).ED().toLowerCase(Locale.ROOT), var29));
                     }
                  }
                  break;
               }
            }
         }
      }

      for (Entry var17 : var6.entrySet()) {
         if (!((String)var17.getKey()).equals(YJ.NONE.getName())) {
            FN var20;
            if (((String)var17.getKey()).equals(LC.b("Advanced Settings"))) {
               var20 = new FN((Ys)var1, this, (String)var17.getKey(), var5);
            } else {
               var20 = new FN((Ys)var1, this, (String)var17.getKey(), var5, (String)null, db.eX());
            }

            for (Entry var26 : ((Map)var17.getValue()).entrySet()) {
               var20.a((String)var26.getValue(), (zu<?>)var26.getKey());
            }

            if (((String)var17.getKey()).equals(YJ.ADVANCED.getName())) {
               boolean var24 = FN.a(var1, (Map<zu<?>, String>)var17.getValue());
               if (var24) {
                  var20.EL();
               }
            }

            this.GC.a(new zV.a(var20.BS(), var20));
            this.GF.put((String)var17.getKey(), var20);
         } else {
            for (Entry var22 : ((Map)var17.getValue()).entrySet()) {
               if (var22.getKey() instanceof zV.b) {
                  if (!var4) {
                     this.GC.a(new zV.a(((zV.b)var22.getKey()).BS(), (zu<?>)var22.getKey()));
                  }

                  if (var22.getKey() instanceof FN) {
                     this.GF.put(((FN)var22.getKey()).mq(), (FN)var22.getKey());
                  }
               } else if (!var4) {
                  this.GC.a(new zV.a((String)var22.getValue(), (zu<?>)var22.getKey()));
               }
            }
         }
      }
   }

   protected void a(FZ<?> var1) {
   }

   protected zu<?> g(Yq var1) {
      return (zu<?>)((AB)new AB("mod-options").f(() -> {
         Ys var2 = (Ys)var1;
         if (var2.isShouldUseSettingsCategorySquares()) {
            if (var2.getCurrentCategoryShown().isEmpty()) {
               this.ah(true);
            } else {
               var2.setCurrentCategoryShown("");
               this.d(var1);
            }
         } else {
            this.ah(true);
         }
      })).R(8.0F);
   }

   protected zu<?> h(Yq var1) {
      return new AC("lite-mod-options-info-mod-help", gP.vD).f(() -> db.minecraft.dI(var1.getWikiUrl()));
   }

   public void aT(String var1) {
      FN var2 = this.GF.get(var1);
      if (var2 != null) {
         float var3 = var2.nq() - this.GC.getY();
         float var4 = var3 - this.GC.Bj().Bz().nC();
         this.GC.Bj().Bz().z(var4);
         if (var2.BY()) {
            var2.bI(true);
         }
      }
   }

   public String sg() {
      return this.Gp.toLowerCase(Locale.ROOT).replaceAll(" ", "");
   }

   public void ak(boolean var1) {
      this.GE = var1;
   }

   public FN aU(String var1) {
      return this.GF.get(var1);
   }

   public void sh() {
      this.GH = true;
   }

   public zt si() {
      return this.GB;
   }

   public zV sj() {
      return this.GC;
   }

   public EN<?> sk() {
      return this.BI;
   }

   public void sl() {
      if (this.Gx != null) {
         this.Gx.rE();
         this.Gw.x(this.Gx);
      }

      this.Gx = null;
   }

   public Yq sm() {
      return this.GA;
   }

   public static Class<? extends nc> rb() {
      return al(true);
   }

   public static Class<? extends nc> al(boolean var0) {
      nd var1 = db.getInstance().fu().hl();
      dE var2 = db.getInstance().fu();
      if (var0 && !var2.gS().equals("4.4.4")) {
         Set var3 = db.getInstance().getWrapper().getModProfileManager().aol();
         if (!var3.isEmpty()) {
            db.getInstance().getWrapper().getModProfileManager().fe(var2.gS());
            var2.E("4.4.4");
            return net.badlion.a.ne.class;
         }
      }

      if (ais.aDz()) {
         return oU.class;
      } else if (var1 != null) {
         return var1 == nd.CENTER ? np.class : nb.class;
      } else {
         return np.class;
      }
   }

   @Override
   public void close(boolean var1) {
      this.se();
      if (this.GH) {
         db.getInstance().getWrapper().getModProfileManager().aoe();
      }

      super.close(var1);
      if (this.GJ != net.badlion.clientcommon.util.W.c(db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arp().Ay())
         && db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().ard()) {
         db.jg.cT();
         db.minecraft.Vg();
      }
   }
}
