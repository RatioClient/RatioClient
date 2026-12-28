package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class auG extends net.badlion.clientcommon.mods.render.aO<auV> {
   static dO a(auG var0) {
      return var0.graphicModeSettings;
   }

   static LinkedList b(auG var0) {
      return var0.childMods;
   }

   static void a(auG var0, auV var1) {
      var0.a(var1);
   }

   static LinkedList<auV> c(auG var0) {
      return var0.childMods;
   }

   static void d(auG var0) {
      var0.biJ();
   }

   static LinkedList<auV> e(auG var0) {
      return var0.childMods;
   }

   private static final int cia = 20;
   private static final int cib = 60;
   private static final int cic = 96;
   private static final String cid = "{id:\"minecraft:splash_potion\",Count:1b,tag:{Potion:\"minecraft:strong_healing\"},Damage:0s}";
   @aBP
   int childCounter;
   @aBP
   private dO graphicModeSettings = new dO();

   public auG() {
      super(LC.cW("Item Counter"), LC.cW("Count how many items you have in your inventory"), false, Yv.PVP);
      this.iconDimension = new net.badlion.clientcommon.util.aU(78, 78);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931240-ItemCounter-Mod");
      this.names.add("Potion Counter");
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      if (this.childMods.isEmpty()) {
         this.biI();

         for (net.badlion.clientcommon.mods.render.bF var2 : this.childMods) {
            var2.init();
            var2.getDisableInF3().ao(this.getDisableInF3());
         }
      }

      super.init();
   }

   @Override
   public void reset() {
      this.graphicModeSettings = db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
      this.childCounter = 0;

      for (auV var2 : this.childMods) {
         this.a(var2);
      }

      this.childMods.clear();
      this.biI();

      for (net.badlion.clientcommon.mods.render.bF var4 : this.childMods) {
         var4.init();
         var4.getDisableInF3().ao(this.getDisableInF3());
      }

      super.reset();
   }

   public List<auV> biH() {
      ArrayList var1 = new ArrayList();

      for (auV var3 : this.childMods) {
         if ((!var3.biM().isTrue() || !var3.biN()) && var3.isEnabled()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public void gF(boolean var1) {
      f var2 = this.box;
      if (var2 != null) {
         l var3 = var2.getQuadrant();
         List var4 = this.biH();
         float var5 = var2.getXPercentage();
         float var6 = var2.getYPercentage();
         boolean var7 = false;
         float var8 = 0.0F;
         float var9 = 0.0F;
         if (var1 && !var4.isEmpty() || var4.size() > 1) {
            auV var10 = (auV)var4.get(0);
            var8 = var10.getHeight();
            var9 = var10.getWidth() * var4.size();
            var7 = true;
         }

         this.updateBox();
         if (this.box != null) {
            var2 = this.box;
            var2.setPosition(var3, var5, var6);
            if (var7) {
               var2.setSize(var9, var8);
            }
         }
      }
   }

   @Override
   public h createDefaultBox() {
      if (!this.isEnabled()) {
         return null;
      } else {
         List<auV> var1 = this.biH();
         ArrayList var2 = new ArrayList();
         float var3 = 1.0F / var1.size();
         float var4 = 0.0F;

         for (auV var6 : var1) {
            i var7 = new i(var4, 0.0F, var3, 1.0F);
            var7.setIdentifier(var6.getBoxId());
            var2.add(var7);
            var6.g(var7);
            var4 += var3;
         }

         h var8 = new h(var2, l.BOTTOM_CENTER, 0.90625F, 1.0F, 60 * var1.size(), 96.0F, 1920, 1080);
         var8.setIdentifier(this.getBoxId());
         var8.setEditable(false);
         return var8;
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.GENERAL);
      YQ var5 = var3.a(YJ.COLOR);
      var4.a(
         db.eX() ? null : new Zh(LC.b("Text Shadow"), this.graphicModeSettings.jp(), new auI(this)),
         new Zl(LC.b("Border Width"), new auH(this), this.graphicModeSettings.jt(), 1.0F, 10.0F, 1.0F),
         new Zh(LC.b("Rounded Corners"), this.graphicModeSettings.jo(), var1x -> {
            for (auV var3x : this.childMods) {
               var3x.getGraphicModeSettings().jo().setValue(var1x.getValue());
            }
         })
      );
      var5.a(
         new Zs(LC.b("Background"), this.graphicModeSettings.jg()).aoL(),
         new Zs(LC.b("Text"), this.graphicModeSettings.ji()),
         new Zs(LC.b("Border"), this.graphicModeSettings.jh()).aoL()
      );
      FC var6 = new FC(this, var2, this.childMods, new auJ(this), new auK(this));
      var6.E(new auR(this));
      var3.fg(LC.b("Edit Items")).K(var6).K(((AO)new AO(LC.b("Add Item Counter")).bT("mod-option-button")).f(new auS(this)));
      var3.a(YJ.ADVANCED)
         .a(
            db.eX() ? null : new Zh(LC.b("Badlion Font"), this.graphicModeSettings.iG()),
            db.eX() ? null : new Zh(LC.b("Vanilla Font"), this.graphicModeSettings.jq(), new auU(this)),
            new Zh(LC.b("Lock Counters"), this.locked, new auT(this))
         );
      return var3.r(this);
   }

   private void a(auV var1) {
      Yl var2 = db.getInstance().getWrapper().getActiveModProfile();
      var2.forceRemove(var1);
      if (!this.isLocked()) {
         var2.unregisterBox(var1.mz());
         var2.removeBox(var1.mz());
      }
   }

   private void biI() {
      Vg var1;
      if (db.getInstance().fr().is1_12AndUp()) {
         var1 = db.minecraft.UW().dQ("{id:\"minecraft:splash_potion\",Count:1b,tag:{Potion:\"minecraft:strong_healing\"},Damage:0s}");
      } else {
         var1 = db.minecraft.UW().a(Vl.POTION, 1, 16421);
      }

      this.childMods.add(new auV(db.minecraft.UW().b(Vl.ARROW)));
      this.childMods.add(new auV(var1));
      this.childMods.add(new auV(db.minecraft.UW().b(Vl.GOLDEN_APPLE)));
   }

   private void biJ() {
      if (this.childMods.size() >= 20) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Item Counter")).lN(LC.b("Max Number of counters reached!")).a(aHH.a.ERROR).byS());
      } else {
         auV var1 = new auV(db.minecraft.UW().b(UX.STONE));
         if (this.locked.isFalse()) {
            net.badlion.a.b var2;
            if (this.childMods.isEmpty()) {
               var2 = new net.badlion.a.b(l.BOTTOM_RIGHT, 0.5F, 1.0F, 60.0F, 96.0F, 1920, 1080);
            } else {
               auV var3 = this.childMods.get(this.childMods.size() - 1);
               float var4 = Math.min(var3.getX() + var3.getWidth(), db.minecraft.UH() - var3.getWidth());
               float var5 = Math.min(var3.getY(), db.minecraft.UI() - var3.getHeight());
               l var6 = l.fromDisplay(var4, var5);
               var2 = new net.badlion.a.b(
                  var6,
                  var6.getRelativeX(var4, var3.getWidth()),
                  var6.getRelativeY(var5, var3.getHeight()),
                  var3.getWidth(),
                  var3.getHeight(),
                  db.minecraft.UH(),
                  db.minecraft.UI()
               );
            }

            var1.g(var2);
            this.addChild(var1);
            var2.setIdentifier(var1.getBoxId());
            var1.setEnabled(this.isEnabled());
         } else {
            this.addChild(var1);
            this.gF(false);
         }

         this.childMods.getLast().getGraphicModeSettings().jo().setValue(this.graphicModeSettings.jo().getValue());
         this.refreshSettingsPage();
      }
   }

   public dO getGraphicModeSettings() {
      return this.graphicModeSettings;
   }
}
