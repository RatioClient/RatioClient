package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class nW extends yM {
   private static final List<nY> Hz = Arrays.asList(nY.AVG_AH, nY.AVG_BIN, nY.BAZAAR_SELL, nY.BAZAAR_BUY);
   private final zu<?> AP;
   private final EN<?> BI;
   private final List<nK> HA = new ArrayList<>();
   private final Map<nK, AC<?>> HB = new HashMap<>();
   private final Map<nY, zu<?>> HC = new HashMap<>();
   private final boolean HD;
   private zN<aoH> HE;
   private Gz HF;
   private nY HG = nY.AVG_BIN;
   private String CU = "";
   private HJ HH;
   private zu<?> HI;
   private II HJ;
   private List<zu<?>> HK;
   private boolean HL;
   private boolean initialized;

   public nW() {
      this.bQ("skyblock-items-menu");
      this.HD = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().itemUiDisplayType == nJ.PAGINATION;
      this.AP = new Ab().bT(this.HD ? "sim-main-container-pages" : "sim-main-container");
      this.AP.y(((Ab)new Ab().bT("sim-search-container")).y(this.BI = ((EN)new EN().bT("sim-search")).B(this::aK)));
      if (this.HD) {
         this.AP.y(new zt().bT("sim-menu-page-anchor").y(this.HF = this.ta()));
      } else {
         this.AP.y(this.HE = new zN<>(250, 50, this.tf(), var1 -> new nV(this, var1)).bT("sim-items-list"));
      }

      this.AP.y(((Ab)((Ab)new Ab().bT("sim-bottom-container")).l(this.tb())).l(this.te()));
      this.p(this.AP);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.a(new za(this.AP.width, 0.0F, 500L));
      this.aG(false);
      this.BI.Eg().u(var1 -> {
         EC var2 = this.BI.Eg();
         if (!var2.isEmpty()) {
            this.sZ();
         }
      });
   }

   @Override
   public void I(int var1, int var2) {
      super.I(var1, var2);
      if (this.initialized && this.HF != null && ais.bhx.aGh()) {
         this.HF.Fh();
         this.HF.q(this.h(this.tg()));
      }
   }

   @Override
   public void tick() {
      if (!this.initialized && this.HF != null && ais.bhx.aGh()) {
         this.HF.q(this.h(this.tg()));
         this.initialized = true;
      }

      boolean var1 = db.getInstance().fI().p(oE.class);
      boolean var2 = var1
         || !asw.isOnSkyblock()
         || db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableItemsUi.isFalse()
         || db.minecraft.kA() == null;
      if (var2 && db.getInstance().fI().p(nW.class)) {
         db.getInstance().fI().o(nW.class);
         db.getInstance().fI().o(nX.class);
      }

      super.tick();
   }

   private void sZ() {
      ArrayList var1 = new ArrayList();

      for (zu var3 : this.HK) {
         if (var3 instanceof nV) {
            nV var4 = (nV)var3;
            var1.add(var4.sW());
         }
      }

      ais.bhb.b(var1, true);
   }

   private Gz ta() {
      ArrayList var1 = new ArrayList();
      Gz var2 = new Gz(5, true).bT("sim-menu-page-element").q(var1);
      var2.Et().bT("sim-menu-page-element-content");
      var2.Fi().bT("sim-menu-page-navigation");
      return var2;
   }

   private List<zu<?>> h(Collection<zu<?>> var1) {
      ArrayList var2 = new ArrayList();
      zu var3 = new zt().bT("sim-menu-page");
      float var4 = db.getInstance().fu().hy().getScaleFactor();
      float var5 = 53.0F * var4;
      float var6 = 53.0F * var4;
      float var7 = Math.round(this.HF.Et().getWidth());
      float var8 = var5;

      int var9;
      for (var9 = 0; Math.round(var8) <= var7; var8 += var5) {
         var9++;
      }

      float var10 = Math.round(this.HF.Et().getHeight());
      float var11 = var6;

      int var12;
      for (var12 = 0; Math.round(var11) <= var10; var11 += var6) {
         var12++;
      }

      int var13 = var9 * var12;
      int var14 = 0;

      for (zu var16 : var1) {
         var3.y(var16);
         if (++var14 == var13) {
            var14 = 0;
            var2.add(var3);
            var3 = new zt().bT("sim-menu-page");
         }
      }

      var2.add(var3);
      return var2;
   }

   private List<zu<?>> tb() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < nY.values().length; var2++) {
         nY var3 = nY.values()[var2];
         if (var3.ordinal() <= nY.ITEM_WORTH.ordinal()) {
            zu var4;
            if (var3 != nY.ITEM_WORTH) {
               var4 = ((AC)new AC("sim-menu-button", var3.getTexture()).f(() -> {
                  if (this.HG != var3) {
                     boolean var2x = false;
                     if (this.HG != null) {
                        if (Hz.contains(this.HG)) {
                           this.HC.get(nY.ITEM_WORTH).bU("sim-menu-button-active");
                           var2x = true;
                        } else {
                           this.HC.get(this.HG).bU("sim-menu-button-active");
                        }
                     }

                     this.HG = var3;
                     this.HC.get(var3).bT("sim-menu-button-active");
                     if (var2x) {
                        this.td();
                     }
                  } else {
                     this.HC.get(this.HG).bU("sim-menu-button-active");
                     this.HG = null;
                  }

                  this.th();
               })).y(new II(var3.getText()).a(IJ.a.DOWN));
            } else {
               var4 = ((AE)new AE("sim-menu-button", gP.vZ, Hz.toArray(new nY[0]), var1x -> {
                  if (this.HG == var1x) {
                     this.HG = null;
                     this.HC.get(nY.ITEM_WORTH).bU("sim-menu-button-active");
                     this.td();
                     this.th();
                  } else {
                     if (this.HG != null && !Hz.contains(this.HG)) {
                        this.HC.get(this.HG).bU("sim-menu-button-active");
                        this.HC.get(nY.ITEM_WORTH).bT("sim-menu-button-active");
                     }

                     if (this.HG != var1x) {
                        this.HG = var1x;
                        this.HC.get(nY.ITEM_WORTH).bT("sim-menu-button-active");
                        this.th();
                     }

                     this.td();
                  }
               }, nY::getText).bT("sim-menu-button-last-left")).y(this.HJ = new II(this.tc()).a(IJ.a.DOWN));
            }

            var1.add(var4);
            this.HC.put(var3, var4);
            if (Hz.contains(this.HG) && var3 == nY.ITEM_WORTH) {
               var4.bT("sim-menu-button-active");
            }
         }
      }

      return var1;
   }

   private String tc() {
      if (this.HG == null) {
         return nY.ITEM_WORTH.getText();
      } else {
         return this.HG != nY.ITEM_WORTH && Hz.contains(this.HG) ? nY.ITEM_WORTH.getText() + ": " + this.HG.getText() : nY.ITEM_WORTH.getText();
      }
   }

   private void td() {
      if (this.HJ != null) {
         this.HJ.cA(this.tc());
         this.HJ.bm(true);
      }
   }

   private List<zu<?>> te() {
      ArrayList var1 = new ArrayList();

      for (nK var5 : nK.values()) {
         AC var6 = (AC)((AC)new AC("sim-menu-button", var5.getTexture()).f(() -> {
            boolean var2 = this.HA.contains(var5);
            if (var2) {
               this.HA.remove(var5);
            } else {
               this.HA.add(var5);
            }

            AC var3 = this.HB.get(var5);
            if (var2) {
               var3.bU("sim-menu-button-active");
            } else {
               var3.bT("sim-menu-button-active");
            }

            if (this.HA.isEmpty()) {
               this.BI.Eg().cf(null);
               this.CU = "";
            }

            this.th();
         })).y(new II(var5.getName()).a(IJ.a.DOWN));
         var1.add(var6);
         this.HB.put(var5, var6);
      }

      return var1;
   }

   private List<aoH> tf() {
      if (!ais.bhx.aGh()) {
         return Collections.emptyList();
      } else {
         ArrayList var1 = new ArrayList<>(ais.bhx.aFK().values());
         if (this.HG != null && ais.bhx.aGi()) {
            Collections.sort(var1, this.HG.getComparator());
         }

         ArrayList var2 = new ArrayList();
         Iterator var3 = var1.iterator();

         while (true) {
            aoH var4;
            while (true) {
               if (!var3.hasNext()) {
                  var2.sort(Comparator.<aoH, Boolean>comparing(ais.bhx::f).reversed());
                  return var2;
               }

               var4 = (aoH)var3.next();
               if (var4 != null && !var4.BB().isEmpty()) {
                  if (this.CU.isEmpty()) {
                     break;
                  }

                  if (var4.BB().kC().aay()) {
                     String var5 = var4.getInternalName().replaceAll("_", " ").replaceAll(";", " ").toLowerCase(Locale.ROOT);
                     List var6 = var4.BB().dB(false);
                     if (var6.size() >= 2) {
                        var5 = (String)var6.get(1);
                     }

                     if (var5.toLowerCase(Locale.ROOT).contains(this.CU)) {
                        break;
                     }
                  } else {
                     if (!var4.aSf().toLowerCase(Locale.ROOT).contains(this.CU)) {
                        continue;
                     }
                     break;
                  }
               }
            }

            if (this.HA.isEmpty()) {
               var2.add(var4);
            } else {
               for (nK var8 : this.HA) {
                  if (var8.getPredicate().apply(var4)) {
                     var2.add(var4);
                  }
               }
            }
         }
      }
   }

   private Collection<zu<?>> tg() {
      ArrayList var1 = new ArrayList();

      for (aoH var4 : this.tf()) {
         var1.add(new nV(this, var4));
      }

      if (var1.size() > 0) {
         this.HI = (zu<?>)var1.get(0);
         if (!this.initialized && this.HI != null) {
            this.a(1, new JW(LC.b("Skyblock Items"), LC.b("Left-Click on an item to see its recipe, if it is available!"), this.HI));
            this.a(2, new JW(LC.b("Skyblock Items"), LC.b("Right-Click on an item to see more alternatives, such as wiki page."), this.HI));
            this.a(3, new JW(LC.b("Skyblock Items"), LC.b("Middle-Click while searching to highlight all filtered items in your inventory."), this.BI));
            this.zr();
         }
      }

      return this.HK = var1;
   }

   private void th() {
      if (!this.HD) {
         this.HE.m(this.tf());
      } else {
         this.HF.Fh();
         this.HF.q(this.h(this.tg()));
         this.HF.bm(true);
      }
   }

   private void aK(String var1) {
      this.aZ(var1);
      var1 = var1.toLowerCase(Locale.ROOT);
      if (!this.CU.equalsIgnoreCase(var1)) {
         this.CU = var1;
         this.th();
      }
   }

   private void aZ(String var1) {
      this.BI.Eg().ci(asm.jZ(var1));
   }

   public void a(nV var1, aoH var2, int var3, int var4) {
      if (this.HH != null) {
         this.HH.rE();
         this.getElements().remove(this.HH);
         this.HH = null;
      }

      if (var2 != null) {
         this.HH = new HJ(250, 400, () -> this.a(null, null, 0, 0)).a(new Ku(var3), new Ku(var4 + 10)).bT("right-click-right-margin");
         if (var2.aRU() != null) {
            this.HH.a(var2::aSh, new zt().bT("sim-menu-item-rc-anchor").d(new zu[]{new Ah(LC.b("View Recipe")).bT("sim-menu-item-rc-text")}));
         }

         if (var2.aSd() != null) {
            this.HH.FZ();
            this.HH
               .a(() -> db.minecraft.dI(var2.aSd()), new zt().bT("sim-menu-item-rc-anchor").d(new zu[]{new Ah(LC.b("Open Wiki")).bT("sim-menu-item-rc-text")}));
         }

         if (!nK.MOBS.getPredicate().apply(var2)) {
            this.HH.FZ();
            this.HH
               .a(() -> ais.bhb.e(var2), new zt().bT("sim-menu-item-rc-anchor").d(new zu[]{new Ah(LC.b("Highlight Inventory")).bT("sim-menu-item-rc-text")}));
         }

         boolean var5 = ais.bhx.f(var2);
         this.HH.FZ();
         this.HH.a(() -> {
            if (var5) {
               ais.bhx.h(var2);
            } else {
               ais.bhx.g(var2);
            }

            this.th();
         }, new zt().bT("sim-menu-item-rc-anchor").d(new zu[]{new Ah(var5 ? LC.b("Remove Favorite") : LC.b("Add Favorite")).bT("sim-menu-item-rc-text")}));
         this.p(this.HH);
         this.HH.k(this);
         this.HH.Bl();
         if (var1 != null) {
            var1.sY();
         }
      }
   }

   public boolean rr() {
      return this.BI.Eg().isFocused();
   }

   public zu<?> ti() {
      return this.AP;
   }

   @Override
   public boolean tj() {
      zu var1 = this.HC.get(nY.ITEM_WORTH);
      return var1 instanceof AE && ((AE)var1).Cb() != null ? false : this.HH == null;
   }

   @Override
   public boolean tk() {
      return !this.HL;
   }

   public void ao(boolean var1) {
      this.HL = var1;
   }

   public boolean tl() {
      return this.HL;
   }
}
