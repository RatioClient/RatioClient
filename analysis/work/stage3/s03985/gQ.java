package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

public class gQ extends yM {
   @aBV
   public static final String Ab = LC.b("Controls");
   @aBV
   public static final String RESET = LC.b("Reset Keys");
   private Ah<?> Ac;
   private Ah<?> Ad;

   public gQ() {
      this(null);
   }

   public gQ(Class<? extends yM> var1) {
      this.aN(true);
      this.aM(true);
      if (var1 != null) {
         this.g(var1);
      }

      Ab var2 = (Ab)((Ab)new Ab().bT("controls-menu-container"))
         .d(
            new zu[]{
               new Aa(Ab).d(new gR(this, var1)),
               ((Ab)((Ab)new Ab().bT("controls-menu-top-container")).N(db.getInstance().fr().is1_14AndUp() ? 192.0F : 92.0F)).l(this.oS()),
               new zt().bT("controls-menu-main-container").l(this.oR()),
               ((Ab)new Ab().bT("controls-menu-bottom-container"))
                  .d(
                     new zu[]{
                        ((AO)new AO(RESET).bT("controls-menu-bottom-button")).f(new hc(this)),
                        ((AO)new AO(LC.b("Done")).bT("controls-menu-bottom-button")).f(new he(this))
                     }
                  )
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private Collection<zu<?>> oR() {
      ArrayList var1 = new ArrayList();
      Map var2 = db.minecraft.getGameSettings().ahD();

      for (Entry var4 : var2.entrySet()) {
         var1.add(new zt().bT("controls-menu-button-category").y(new Ah(LC.translate((String)var4.getKey())).bT("controls-menu-button-category-label")));

         for (WD var6 : (ArrayList)var4.getValue()) {
            var1.add(
               new zt()
                  .bT("controls-menu-button-row")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("controls-menu-button-row-left-container")
                           .d(new zu[]{new Ah(LC.translate(var6.getDescription())).bT("controls-menu-button-row-label")}),
                        new zt()
                           .bT("controls-menu-button-row-right-container")
                           .d(
                              new zu[]{
                                 new Fh(var6).bT("controls-menu-button-row-keybind"), new AC("controls-menu-button-row-reset", gP.vL).f(new hf(this, var6))
                              }
                           )
                     }
                  )
            );
         }
      }

      TreeMap var8 = new TreeMap<>(new hg(this));

      for (gn var11 : db.jI.me()) {
         String var13 = var11.mq();
         ArrayList var7 = (ArrayList)var8.get(var13);
         if (var11.mt()) {
            if (var7 == null) {
               var7 = new ArrayList();
               var8.put(var13, var7);
            }

            var7.add(var11);
         }
      }

      for (Entry var12 : var8.entrySet()) {
         var1.add(
            new zt()
               .bT("controls-menu-button-category")
               .y(
                  new Ah(((String)var12.getKey()).startsWith("Badlion") ? (String)var12.getKey() : LC.b("Badlion: {0}", var12.getKey()))
                     .bT("controls-menu-button-category-label")
               )
         );

         for (gn var15 : (ArrayList)var12.getValue()) {
            var1.add(
               new zt()
                  .bT("controls-menu-button-row")
                  .d(
                     new zu[]{
                        new zt().bT("controls-menu-button-row-left-container").d(new zu[]{new Ah(LC.b(var15.getName())).bT("controls-menu-button-row-label")}),
                        new zt()
                           .bT("controls-menu-button-row-right-container")
                           .d(
                              new zu[]{
                                 new Fe(var15.mr(), var15.mq()).bT("controls-menu-button-row-keybind"),
                                 new AC("controls-menu-button-row-reset", gP.vL).f(new hh(this, var15))
                              }
                           )
                     }
                  )
            );
         }
      }

      return var1;
   }

   private Collection<zu<?>> oS() {
      ArrayList var1 = new ArrayList();
      var1.add(
         new zt()
            .bT("controls-menu-setting-container")
            .y(
               new AK(LC.cW("Invert Mouse: {0}"), db.minecraft.getGameSettings().ahv(), new Boolean[]{true, false}, new hj(this), new hk(this))
                  .bT("controls-menu-setting-button")
            )
      );
      var1.add(
         new zt()
            .bT("controls-menu-setting-container")
            .y(
               new AK(LC.cW("Touchscreen Mode: {0}"), db.minecraft.getGameSettings().ahw(), new Boolean[]{true, false}, new hl(this), new gS(this))
                  .bT("controls-menu-setting-button")
            )
      );
      if (db.getInstance().fr().is1_14AndUp()) {
         var1.add(
            new zt()
               .bT("controls-menu-setting-container")
               .y(
                  new AK(LC.cW("Raw Input: {0}"), db.minecraft.getGameSettings().ahy(), new Boolean[]{true, false}, new gT(this), new gU(this))
                     .bT("controls-menu-setting-button")
               )
         );
      }

      if (db.getInstance().fr().is1_12AndUp()) {
         var1.add(
            new zt()
               .bT("controls-menu-setting-container")
               .y(
                  new AK(LC.cW("Auto Jump: {0}"), db.minecraft.getGameSettings().ahB(), new Boolean[]{true, false}, new gV(this), new gW(this))
                     .bT("controls-menu-setting-button")
               )
         );
      }

      var1.add(
         new zt()
            .bT("controls-menu-setting-container")
            .d(
               new zu[]{
                  this.Ac = new Ah<Ah<?>>(LC.b("Sensitivity: {0}", this.ac(db.minecraft.getGameSettings().ahx()))).bT("controls-menu-setting-slider-label"),
                  new Iw(new gX(this)).bT("controls-menu-setting-slider").D(0.0F, 1.0F).aN(db.minecraft.getGameSettings().ahx())
               }
            )
      );
      if (db.getInstance().fr().is1_14AndUp()) {
         var1.add(
            new zt()
               .bT("controls-menu-setting-container")
               .d(
                  new zu[]{
                     this.Ad = new Ah<Ah<?>>(LC.b("Scroll Sensitivity: {0}", this.g(db.minecraft.getGameSettings().ahA())))
                        .bT("controls-menu-setting-slider-label"),
                     new Iw(new gY(this)).bT("controls-menu-setting-slider").D(0.0F, 1.0F).aN((float)db.minecraft.getGameSettings().ahA())
                  }
               )
         );
         var1.add(
            new zt()
               .bT("controls-menu-setting-container")
               .y(
                  new AK(LC.cW("Discrete Scrolling: {0}"), db.minecraft.getGameSettings().ahz(), new Boolean[]{true, false}, new gZ(this), new ha(this))
                     .bT("controls-menu-setting-button")
               )
         );
      }

      if (db.getInstance().fr().is1_19_3AndUp()) {
         var1.add(
            new zt()
               .bT("controls-menu-setting-container")
               .y(
                  new AK(LC.cW("Operator Items Tab: {0}"), db.minecraft.getGameSettings().ahS(), new Boolean[]{true, false}, new hb(this), new hd(this))
                     .bT("controls-menu-setting-button")
               )
         );
      }

      return var1;
   }

   @Override
   public void close(boolean var1) {
      db.minecraft.getGameSettings().ago();
      db.getInstance().getActiveModProfile().getKeyStroke().biR();
      super.close(var1);
   }

   private String W(boolean var1) {
      return var1 ? LC.b("ON") : LC.b("OFF");
   }

   private String ac(float var1) {
      String var2 = "" + (int)(var1 * 200.0F) + "%";
      if (var1 == 0.0F) {
         var2 = "*yawn*";
      } else if (var1 == 1.0F) {
         var2 = "HYPERSPEED!!!";
      }

      return var2;
   }

   private String g(double var1) {
      return String.format(Locale.ROOT, "%.2f", 0.01 * Math.pow(Math.E, Math.log(1000.0) * var1));
   }
}
