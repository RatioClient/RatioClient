package net.badlion.a;
import mc.*;

import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class uT extends yM {
   private static final Logger LOGGER = LogManager.getLogger(uT.class);
   @aBV
   public static final String PC = LC.b("Resource Packs");
   @aBV
   public static final String PD = LC.b("Find New Packs");
   @aBV
   public static final String PE = LC.b("Open Pack Folder");
   protected final net.badlion.clientcommon.util.cx<File> PF;
   private final DK PG;
   private CY PH;
   private final CY PI;
   private final Dw<String> PJ;
   protected File PK;
   protected uT.a PL;
   private final Map<String, List<String>> PM;
   private WatchService PN;
   private WatchKey PO;
   private long PP;
   private HJ Dw;
   private final LinkedHashSet<HE> PQ = new LinkedHashSet<>();
   private final List<Da> PR = new ArrayList<>();
   private String PS = "";
   protected boolean PT = false;
   protected boolean PU = false;
   protected boolean PV = false;
   protected boolean PW;
   private List<String> PX;
   private Map<String, WK> PY = new HashMap<>();

   public uT() {
      this(db.minecraft.kA() == null ? yQ.Aj() : yQ.Am());
   }

   private uT(Class<? extends yM> var1) {
      if (var1 != null) {
         this.g(var1);
      }

      this.PL = db.getInstance().fu().hC();
      this.aM(true);
      File var2 = db.minecraft.UZ().acF();
      this.PK = var2;
      this.PF = new uU(this);
      this.PW = !db.eX();
      this.PM = db.getInstance().fu().hg();
      this.xi();
      if (this.PM.isEmpty()) {
         List var3 = db.minecraft.UZ().acC();
         ArrayList var4 = new ArrayList();

         for (WK var6 : var3) {
            var4.add(var6.aix());
         }

         this.PM.put(db.getInstance().fu().hh(), var4);
      }

      String var10 = db.getInstance().fu().hh();
      Object var11 = this.PM.get(var10);
      if (var11 == null) {
         var11 = new ArrayList();
      }

      this.PX = new ArrayList<>((Collection<? extends String>)var11);

      try {
         LOGGER.info("Setting up watch service for resource packs");
         this.PN = FileSystems.getDefault().newWatchService();
         this.xk();
      } catch (Exception var9) {
         LOGGER.error("Failed setting up watch service for resource packs!");
         LOGGER.catching(var9);
      }

      zu var12;
      zt var13 = new zt()
         .bT("resource-pack-menu-container")
         .d(
            new zu[]{
               new Aa().d(new vh(this)),
               ((Ab)new Ab().bT("resource-pack-menu-main-container"))
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("resource-pack-menu-column-container"))
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("resource-pack-menu-column-header-container"))
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Available")).bT("resource-pack-menu-column-header-title"),
                                          ((EN)new EN().bT("resource-pack-menu-column-header-search")).B(new vk(this)),
                                          this.wS()
                                       }
                                    ),
                                 ((Ab)new Ab().bT("resource-pack-menu-column-body-anchor")).d(new zu[]{this.PG = new DK(var2, this.PK, this.PF), this.wW()})
                              }
                           ),
                        ((Ab)new Ab().bT("resource-pack-menu-column-container"))
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("resource-pack-menu-column-header-container"))
                                    .d(new zu[]{new Ah(LC.b("Active")).bT("resource-pack-menu-column-header-title"), this.xm(), this.PJ = this.xn()}),
                                 ((Ab)new Ab().bT("resource-pack-menu-column-body-anchor"))
                                    .d(
                                       new zu[]{
                                          this.PI = new CY()
                                             .bT("resource-pack-menu-column-body-container")
                                             .o(this.xb())
                                             .D(new Ht(this, "lite-resource-pack-menu-column-resource-pack-title"))
                                             .e(new vn(this))
                                             .d(new vm(this))
                                             .c(new vl(this))
                                       }
                                    )
                              }
                           )
                     }
                  ),
               var12 = this.wQ()
            }
         );
      if (db.minecraft.kA() != null) {
         boolean var7 = db.getInstance().fu().hD();
         this.aN(!var7);
         var12.y(this.wR());
      } else {
         this.aN(true);
      }

      for (String var8 : this.PM.keySet()) {
         this.bv(var8);
      }

      this.k(var13);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.PH.Bj().Bt();
      this.aL(true);
   }

   private CY wW() {
      return this.PH = new CY().bT("resource-pack-menu-column-body-container").o(this.xc()).e((var1, var2, var3) -> {
         this.wY();
         if (var2 != null && var3.equals(this.PH) && var2.BP() instanceof HE && var1.BP() instanceof HB) {
            HB var4 = (HB)var1.BP();
            if (var4.FT().getResourcePackFile() != null) {
               HE var5 = (HE)var2.BP();
               var5.bX(true);
            }
         }

         return true;
      }).d((var1, var2, var3) -> {
         this.i(var1, var2, var3);
         this.wY();
         return true;
      }).c((var1, var2, var3) -> {
         if (this.PI.equals(var3)) {
            WK var4 = ((HB)var1.BP()).FT();
            if (var2 == null) {
               this.a(var4, 0);
            } else {
               WK var5 = ((HB)var2.BP()).FT();
               this.a(var4, this.PX.indexOf(var5.aix()) + 1);
            }
         }

         return true;
      });
   }

   private void i(Da var1, Da var2, CY var3) {
      WK var4 = ((HB)var1.BP()).FT();
      if (var2 != null && var3.equals(this.PH) && var2.BP() instanceof HE) {
         if (var4.getResourcePackFile() != null) {
            File var5 = new File(((HE)var2.BP()).FX(), var4.getResourcePackFile().getName());

            try {
               if (var4.getResourcePackFile().isDirectory()) {
                  FileUtils.moveDirectory(var4.getResourcePackFile(), var5);
               } else {
                  FileUtils.moveFile(var4.getResourcePackFile(), var5);
               }

               this.xj();
            } catch (Exception var7) {
               LOGGER.error("An error occurred while attempting to move a resource pack!", var7);
            }
         }

         if (var1.Ds().equals(this.PI)) {
            this.a(var4, -1);
         }
      }
   }

   public void a(String var1, String var2, boolean var3) {
      if (this.PW) {
         this.PT = true;
         this.PJ.clean();

         for (String var5 : this.PM.keySet()) {
            this.bv(var5);
         }

         this.PJ.Bl();
         if (this.PJ.getSelectedValue().equals(var1)) {
            if (var3) {
               if (this.PM.size() == 0) {
                  this.wX();
               }

               this.PJ.aX(0);
               this.wZ();
            } else {
               this.PJ.i(var2);
            }
         }
      } else {
         this.PT = true;
      }
   }

   private void wX() {
      String var1 = "Default Profile";
      if (this.PW) {
         this.PM.put("Default Profile", new ArrayList<>());
         this.bv("Default Profile");
         this.PJ.Bl();
      } else {
         this.PM.put("Default Profile", new ArrayList<>());
      }
   }

   private void wY() {
      for (Da var2 : this.PH.Df()) {
         if (var2.BP() instanceof HE) {
            HE var3 = (HE)var2.BP();
            var3.bX(false);
         }
      }
   }

   private void bu(String var1) {
      if (this.PW) {
         this.bv(var1);
         this.PJ.i(var1);
         this.PJ.Bl();
         this.wZ();
      }
   }

   private void bv(String var1) {
      if (this.PW) {
         this.PJ.a(var1, LC.b("Edit"), new net.badlion.a.vo(this, var1));
      }
   }

   private void wZ() {
      if (this.PW) {
         String var1 = this.PJ.getSelectedValue();
         this.PX = new ArrayList<>(this.PM.get(var1));
         this.xe();
         this.xf();
         this.PT = true;
      }
   }

   protected void xa() {
      if (this.PW) {
         if (this.PM.containsKey(this.PJ.getSelectedValue())) {
            this.PM.put(this.PJ.getSelectedValue(), this.PX);
         } else {
            this.PM.put("Default Profile", this.PX);
         }
      } else {
         this.PM.put("Default Profile", this.PX);
      }

      this.PT = true;
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();

      for (String var5 : this.PX) {
         WK var6 = this.PY.get(var5);
         if (var6 != null) {
            var1.add(var6);
            var2.add(var6.aiu());
         }
      }

      for (WK var10 : db.minecraft.UZ().acC()) {
         var3.add(var10.aiu());
      }

      Collections.reverse(var1);
      Collections.reverse(var2);
      if (!var3.equals(var2)) {
         db.minecraft.UZ().E(var1);
         db.minecraft.getGameSettings().agv().clear();
         db.minecraft.getGameSettings().agw().clear();
         if (db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal()) {
            db.minecraft.getGameSettings().agv().add("vanilla");
         }

         for (WK var11 : var1) {
            db.minecraft.getGameSettings().agv().add(var11.getId());
            if (var11.aiy() != 1) {
               db.minecraft.getGameSettings().agw().add(var11.getId());
            }
         }

         db.getInstance().getWrapper().checkResourcePacks();
         db.minecraft.getGameSettings().ago();

         try {
            db.jg.cT();
         } catch (Exception var7) {
            LOGGER.catching(var7);
         }
      }
   }

   public void l(zu<?> var1) {
      ArrayList var2 = new ArrayList<>(this.PH.Df());
      var2.addAll(this.PI.Df());

      for (Da var4 : var2) {
         if (!var4.BP().equals(var1) && var4.BP() instanceof HA) {
            ((HA)var4.BP()).FS();
         }
      }
   }

   private List<Da> xb() {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();
      MutableInt var3 = new MutableInt(this.PX.size());

      for (int var4 = 0; var4 < this.PX.size(); var4++) {
         String var5 = this.PX.get(var4);
         WK var6 = this.PY.get(var5);
         if (var6 != null) {
            var1.add(new Da(this.a(var6, var4, var3)));
         } else {
            var2.add(var5);
         }
      }

      this.PX.removeAll(var2);
      var3.setValue(this.PX.size());
      return var1;
   }

   private List<Da> xc() {
      String var1 = this.PS.toLowerCase(Locale.ROOT);
      HashSet var2 = new HashSet<>(this.PX);
      ArrayList var3 = new ArrayList();
      if (this.PK == null) {
         return var3;
      } else {
         OJ var4 = OK.j(this.PK);
         if (var4 == null) {
            return var3;
         } else {
            File var5 = db.minecraft.UZ().acF();
            if (!this.PK.equals(var5)) {
               File var6 = this.PK.getParentFile();
               var3.add(new Da(this.a(var6, LC.b("Up ({0})", var6.getName())).cw(false)).bV(true).bT(false).bU(false));
            }

            Collections.sort(var4.FP(), this.PL.getFolderComparator());

            for (OJ var7 : var4.FP()) {
               File var8 = var7.getFile();
               this.PQ.add(this.a(var8, var8.getName()));
            }

            for (HE var15 : this.PQ) {
               var3.add(new Da(var15).bT(false).bU(false));
               if (var15.FY() || !var1.isEmpty()) {
                  OJ var17 = OK.j(var15.FX());
                  if (var17 != null) {
                     List var9 = var17.RA();
                     Collections.sort(var9, this.PL.getItemComparator());

                     for (WK var11 : var9) {
                        if (!var2.contains(var11.aix()) && var11.aix().toLowerCase(Locale.ROOT).contains(var1)) {
                           var3.add(new Da(this.a(var11)).bU(false));
                        }
                     }
                  }
               }
            }

            if (var3.size() > 0) {
               var3.add(new Da(new CX().bT("resource-pack-menu-column-resource-folder-packs-divider")).bT(false).bU(false));
            }

            Collections.sort(var4.RA(), this.PL.getItemComparator());

            for (WK var16 : var4.RA()) {
               if (!var16.aiA() && !var2.contains(var16.aix()) && var16.aix().toLowerCase(Locale.ROOT).contains(var1)) {
                  File var18 = var16.getResourcePackFile();
                  if (var18 == null && this.PK.equals(var5) || var18 != null && var18.getParentFile().equals(this.PK)) {
                     var3.add(new Da(this.a(var16)));
                  }
               }
            }

            return var3;
         }
      }
   }

   public Map<String, List<String>> xd() {
      return this.PM;
   }

   private void xe() {
      for (zu var2 : this.PI.getChildren()) {
         var2.rE();
      }

      this.PI.Df().clear();
      this.PI.getChildren().clear();
      this.PI.o(this.xb());
      this.PI.D(new Ht(this, "lite-resource-pack-menu-column-resource-pack-title"));

      for (zu var4 : this.PI.getChildren()) {
         var4.k(this);
      }

      this.PI.Bl();
      this.PI.Bj().Bt();
   }

   public void xf() {
      zu var1 = this.PH.Bd();
      var1.x(this.PH);
      this.PH.getChildren().forEach(zu::rE);
      this.PH.Bi();
      this.PH.rE();
      var1.y(this.wW());
      var1.Bl();
   }

   private void xg() {
      for (Da var2 : this.PR) {
         var2.BP().rE();
         var2.Ds().Df().remove(var2);
         var2.Ds().x(var2.BP());
         this.PH.Bl();
      }

      this.PR.clear();
   }

   private void f(File var1) {
      this.PK = var1;
      this.PG.setFile(var1);
      this.xk();
      this.xf();
   }

   public void a(WK var1, int var2) {
      if (var2 >= 0) {
         this.PX.add(var2, var1.aix());
      } else {
         this.PX.remove(var1.aix());
      }

      this.PV = true;
   }

   public void b(WK var1, int var2) {
      boolean var3 = this.PX.remove(var1.aix());
      if (var2 >= 0 && var2 <= this.PX.size()) {
         this.PX.add(var2, var1.aix());
      } else {
         LOGGER.info("Attempted to move pack to {} when active pack size is {}, pack was removed: {}", var2, this.PX.size(), var3);
         this.PX.add(var1.aix());
      }

      this.xe();
   }

   private void xh() {
      if (this.PO != null) {
         List var1 = this.PO.pollEvents();
         if (var1.size() > 0) {
            this.xj();
         }
      }
   }

   private void xi() {
      for (WK var2 : this.PY.values()) {
         net.badlion.clientcommon.util.x.M(var2);
      }

      db.minecraft.UZ().acH();
      List var5 = db.minecraft.UZ().acE();
      HashMap var6 = new HashMap();

      for (WK var4 : var5) {
         var6.put(var4.aix(), var4);
      }

      this.PY = var6;
   }

   private void xj() {
      OK.p(new vp(this));
   }

   public void xk() {
      try {
         LOGGER.info("Setting up watch key for path " + this.PK.getPath());
         if (this.PO != null) {
            this.PO.cancel();
         }

         this.PO = this.PK
            .toPath()
            .register(
               this.PN,
               StandardWatchEventKinds.ENTRY_CREATE,
               StandardWatchEventKinds.ENTRY_DELETE,
               StandardWatchEventKinds.ENTRY_MODIFY,
               StandardWatchEventKinds.OVERFLOW
            );
      } catch (Exception var2) {
         LOGGER.error("Failed setting up watch key for resource packs!");
         LOGGER.catching(var2);
      }
   }

   public void xl() {
      try {
         LOGGER.error("Closing watch service for resource packs!");
         if (this.PN != null) {
            this.PN.close();
            this.PN = null;
         }
      } catch (Exception var2) {
         LOGGER.error("Failed to close watch service for resource packs!");
         LOGGER.catching(var2);
      }
   }

   @Override
   public void close(boolean var1) {
      String var2 = "Default Profile";
      if (this.PW && this.PT) {
         db.getInstance().fu().N(this.PJ.getSelectedValue());
      } else {
         db.getInstance().fu().N("Default Profile");
      }

      db.getInstance().fB();
      this.PQ.clear();
      this.xl();

      for (WK var4 : this.PY.values()) {
         net.badlion.clientcommon.util.x.M(var4);
      }

      super.close(var1);
   }

   @Override
   public void render() {
      this.xh();
      this.xg();
      super.render();
   }

   @Override
   public void tick() {
      super.tick();
      if (this.PV) {
         this.xf();
         this.xe();
         this.e(yQ.aD(db.minecraft.kY()), yQ.aE(db.minecraft.UG() - db.minecraft.kZ()), false);
         this.PV = false;
      }
   }

   private zu<?> xm() {
      return !db.eX()
         ? ((AC)new AC("resource-pack-menu-column-header-add-profile", gP.vt).f(new vq(this))).d(new zu[]{new II(LC.b("Add Profile")).a(IJ.a.UP)})
         : null;
   }

   private Dw<String> xn() {
      return !db.eX() ? new Dw<>(db.getInstance().fu().hh(), new uV(this)).bT("resource-pack-menu-column-header-profiles-dropdown") : null;
   }

   private void a(int var1, int var2, HE var3) {
      if (this.PP + 100L <= System.currentTimeMillis()) {
         this.PP = System.currentTimeMillis();
         if (this.Dw != null) {
            this.Dw.rE();
            this.getElements().remove(this.Dw);
            this.Dw = null;
         } else {
            this.Dw = new HJ(1000, 1000, new uW(this, var3)).a(new Ku(var1), new Ku(var2)).bT("right-click-right-margin");
            this.Dw.a(new uX(this), new Ah(LC.b("Create Folder")).bT("right-click-option-text"));
            if (var3 != null && var3.isEditable()) {
               this.Dw.FZ();
               this.Dw.a(new uZ(this, var3), new Ah(LC.b("Delete Folder")).bT("right-click-option-text"));
               this.Dw.FZ();
               this.Dw.a(new vb(this, var3), new Ah(LC.b("Rename Folder")).bT("right-click-option-text"));
            }

            this.p(this.Dw);
            this.Dw.k(this);
            this.Dw.Bl();
         }
      }
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      if (var3 == 1 && this.PH.H(var1, var2)) {
         HE var4 = null;

         for (zu var6 : this.PH.getChildren()) {
            if (var6 instanceof HE && var6.H(var1, var2)) {
               var4 = (HE)var6;
            }
         }

         this.a(var1, var2, var4);
         if (var4 != null) {
            var4.focus();
            this.l(var4);
         }

         return true;
      } else {
         return super.p(var1, var2, var3);
      }
   }

   protected void k(zu<?> var1) {
      this.p(var1);
   }

   protected zu<?> wQ() {
      return ((Ab)new Ab().bT("resource-pack-menu-footer-container"))
         .d(
            new zu[]{
               ((AO)new AO(PD).bT("resource-pack-menu-footer-button")).f(new vc(this)),
               ((AO)new AO(PE).bT("resource-pack-menu-footer-button")).f(new vd(this)),
               ((AO)new AO(LC.b("Apply")).bT("resource-pack-menu-footer-button")).f(new ve(this)),
               ((AO)new AO(LC.b("Done")).bT("resource-pack-menu-footer-button")).f(new vf(this))
            }
         );
   }

   protected zu<?> wS() {
      return new Dz<>(this.PL, uT.a.values(), new vg(this), new vi(this)).bT("resource-pack-menu-column-header-sort-dropdown");
   }

   protected HE a(File var1, String var2) {
      return new HE(this, var1, this.PF, var2);
   }

   protected zu<?> wR() {
      return ((AC)((AC)new AC("resource-pack-menu-background-toggle", gP.vS).bT("resource-pack-menu-background-toggle-btn")).f(new vj(this)))
         .d(new zu[]{new II(LC.b("Toggle Panorama Background"))});
   }

   protected HB a(WK var1) {
      return this.a(var1, -1, new MutableInt(-1));
   }

   protected HB a(WK var1, int var2, MutableInt var3) {
      return new HB(this, var1, var2, var3);
   }

   public LinkedHashSet<HE> xo() {
      return this.PQ;
   }

   public static enum a {
      @aBP
      NAME_ASC(LC.cW("A-Z"), new vs(), new vu()),
      @aBP
      NAME_DESC(LC.cW("Z-A"), new vv(), new vw()),
      @aBP
      FAVORITES(LC.cW("Favorites"), new vx(), new vy()),
      @aBP
      LAST_USED_DESC(LC.cW("Newest"), new vz(), new vA()),
      @aBP
      LAST_USED_ASC(LC.cW("Oldest"), new vB(), new vt());

      private final String niceName;
      private final Comparator<OJ> folderComparator;
      private final Comparator<WK> itemComparator;

      private a(String var3, Comparator<OJ> var4, Comparator<WK> var5) {
         this.niceName = var3;
         this.folderComparator = var4;
         this.itemComparator = var5;
      }

      public String getNiceName() {
         return LC.translate(this.niceName);
      }

      public Comparator<OJ> getFolderComparator() {
         return this.folderComparator;
      }

      public Comparator<WK> getItemComparator() {
         return this.itemComparator;
      }
   }
}
