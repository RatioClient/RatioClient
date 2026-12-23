package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.clientcommon.event.Event;

public class aeO extends Ys {
   @aBP
   private final Xv.a checkRecipeKeybind = Xv.a.KEY_UNKNOWN;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private final gm recipeKeybind = new gm();
   protected transient Map<String, aeN> baD = new HashMap<>();
   protected transient List<aeN> baE = new ArrayList<>();
   protected transient List<aeN> baF = new ArrayList<>();
   private transient List<aeM> baG = new ArrayList<>();
   private transient int ais = 1;
   private final transient int baH = 7;
   private final transient int baI = 16;
   public static aeM baJ = null;
   public static aeM baK = null;

   public aeO() {
      super(LC.cW("Just Enough Items"), LC.cW("Shows all crafting recipes per item in a simple list."), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(64, 86);
      this.names.add("JEI");
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.recipeKeybind.b(this.checkRecipeKeybind);
         this.migratedKeys = true;
      }

      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("JustEnoughItems"), LC.b("Check Hovered Item's Recipe"), this.recipeKeybind, var1x -> {
         if (var1x) {
            this.awb();
            return true;
         } else {
            return false;
         }
      }));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Zp(LC.b("Check Hovered Item Recipe"), this.recipeKeybind));
      return var3.r(this);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_LOAD);
      this.awa();
      this.baG = this.awd();
   }

   public void awa() {
      List var1 = db.minecraft.VA().acr();
      this.baE = var1;

      for (aeN var3 : var1) {
         String var4 = var3.BB().kC().aap() + "_" + var3.BB().aaI();
         this.baD.put(var4, var3);
      }
   }

   @Override
   public void reset() {
      this.recipeKeybind.reset();
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fX && db.getInstance().fr().is1_14AndUp()) {
         this.baD.clear();
         this.awa();
      }

      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            if (asw.isOnSkyblock()
               && this.getActiveModProfile().getSkyblockAddons().isEnabled()
               && this.getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
               return;
            }

            Wr var2 = db.minecraft.US();
            if (var2 != null && (var2.afJ() == Wk.CONTAINER || var2.afJ().isInventoryType()) && !db.getInstance().fI().p(nz.class)) {
               db.getInstance().fI().k(nz.class);
            } else if ((var2 == null || var2.afJ() != Wk.CONTAINER && !var2.afJ().isInventoryType())
               && db.getInstance().fI().p(nz.class)
               && !db.getInstance().fI().p(ny.class)) {
               db.getInstance().fI().o(nz.class);
            }
         }
      }
   }

   private void awb() {
      if (!asw.isOnSkyblock()
         || !this.getActiveModProfile().getSkyblockAddons().isEnabled()
         || !this.getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
         Wr var1 = db.minecraft.US();
         if (var1 != null) {
            Us var2 = db.minecraft;
            net.badlion.clientcommon.util.cb var3 = new net.badlion.clientcommon.util.cb();
            int var4 = var3.bCO();
            int var5 = var3.bCP();
            int var6 = var2.UF() == 0 ? 0 : var2.kY() * var4 / var2.UF();
            int var7 = var2.UG() == 0 ? 0 : var5 - var2.kZ() * var5 / var2.UG() - 1;
            var6 = yQ.aD(var6);
            var7 = yQ.aE(var7);
            Vg var8 = var1.bb(var6, var7);
            if (var8 != null) {
               int var9 = var8.aaI();
               String var10 = var8.kC().aap() + "_" + var9;
               aeN var11 = this.fI(var10);
               if (var11 != null) {
                  db.minecraft.k(null);
                  db.getInstance().fI().f(new ny(var11));
               } else {
                  var10 = var8.kC().aap() + "_" + 0;
                  var11 = this.fI(var10);
                  if (var11 != null) {
                     db.minecraft.k(null);
                     db.getInstance().fI().f(new ny(var11));
                  }
               }
            }
         }
      }
   }

   public List<aeN> fH(String var1) {
      if (var1.isEmpty() || this.baF.size() > 0) {
         this.baF.clear();
      }

      for (aeN var3 : this.baE) {
         if (var3.BB().getDisplayName().toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT))) {
            this.baF.add(var3);
         }
      }

      this.ais = 1;
      this.baG = this.awd();
      return this.baF;
   }

   public List<aeN> awc() {
      return this.baE;
   }

   private List<aeM> awd() {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();
      Wr var3 = db.minecraft.US();
      if (var3 == null) {
         return var2;
      } else {
         if (this.ais > 0) {
            int var4 = 7 * 16;
            int var5 = (this.ais - 1) * var4;
            int var6 = this.baF.size() > 0 ? this.baF.size() : this.baE.size();

            for (int var7 = var5; var7 < var5 + var4 && var7 < var6; var7++) {
               var1.add(this.baF.size() > 0 ? this.baF.get(var7) : this.baE.get(var7));
            }
         }

         byte var11 = 50;
         byte var12 = 50;
         int var13 = db.minecraft.UH() - 7 * (var11 + 3);
         int var14 = var13 - (var11 + 2);
         int var8 = 95;
         boolean var9 = false;

         for (int var10 = 0; var10 < var1.size(); var10++) {
            if (!var9) {
               var14 += var11 + 2;
            } else {
               var14 = var13;
               var8 += var12 + 2;
            }

            var9 = (var10 + 1) % 7 == 0;
            if (var1.get(var10) != null) {
               var2.add(new aeM((aeN)var1.get(var10), var14, var8, var14 + var11, var8 + var12));
            }
         }

         return var2;
      }
   }

   public void a(int var1, int var2, String[] var3) {
      if (db.minecraft.US() != null) {
         db.minecraft.US().a(var1, var2, Arrays.asList(var3));
         db.iW.adW();
         db.iW.aew();
      }
   }

   public aeN fI(String var1) {
      return this.baD.get(var1);
   }

   public gm awe() {
      return this.recipeKeybind;
   }

   public int awf() {
      return this.baF.size() > 0 ? this.baF.size() : this.baE.size();
   }

   public int awg() {
      return 7;
   }

   public int awh() {
      return 16;
   }

   public int Fk() {
      return this.ais;
   }

   public int Gl() {
      boolean var1 = this.awf() % (16 * 7) != 0;
      return this.awf() / (16 * 7) + (var1 ? 1 : 0);
   }

   public void awi() {
      if (this.ais >= this.Gl()) {
         this.ais = 1;
      } else {
         this.ais++;
      }

      this.baG = this.awd();
   }

   public void awj() {
      if (this.ais == 1) {
         this.ais = this.Gl();
      } else {
         this.ais--;
      }

      this.baG = this.awd();
   }

   public boolean awk() {
      Wr var1 = db.minecraft.US();
      return this.isEnabled() && var1 != null && (var1.afJ().isInventoryType() || baK != null);
   }
}
