package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class aoX extends net.badlion.clientcommon.mods.render.bF {
   private final transient MutableInt[] bEJ;
   private final transient WJ bEK;
   private final transient aoU bEL;
   private transient boolean bEM;
   private transient int bEN;
   @aBP
   private final MutableBoolean renderRarity = new MutableBoolean(true);
   @aBP
   protected MutableBoolean hideWhenOOB = new MutableBoolean(false);
   @aBP
   private MutableBoolean trackerEnabled = null;

   protected aoX(String var1, aoU var2, WJ var3) {
      super(var1, "", false);
      this.setShowInModslist(false);
      this.a(new gb[]{gb.TEXT, gb.GRAPHICS});
      this.h(new net.badlion.a.b(l.MIDDLE_CENTER, 0.5F, 0.5F, 251.0F, 118.0F, 1920, 1080));
      this.bEJ = new MutableInt[3 + var2.getDrops().length * 2];
      this.bEK = var3;
      this.bEL = var2;

      for (int var4 = 0; var4 < this.bEJ.length; var4++) {
         this.bEJ[var4] = new MutableInt(-1);
      }
   }

   public aoX.a aSt() {
      return new aoX.a(this);
   }

   @Override
   public void init() {
      super.init();
      if (this.trackerEnabled == null) {
         this.trackerEnabled = new MutableBoolean(this.isCurrentlyEnabled());
      }

      this.setDynamicallyEnabled();
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         this.bEN = 0;
         int var2 = this.ayg();
         boolean var3;
         if (this.aSv() == gb.GRAPHICS) {
            var3 = this.getGraphicModeSettings().iG().isTrue();
         } else {
            var3 = this.getTextModeSettings().iG().isTrue();
         }

         var3 = var3 || !db.jn.Mm() || var1 || this.aSv() == gb.GRAPHICS;
         boolean var4 = var3;
         String var5 = this.a(ais.bhq.aFe().slayerData.aSp(), this.bEL);
         Map var6 = ais.bhq.aFe().slayerData.aSq();
         this.fd(var3);
         switch (this.aSv()) {
            case TEXT:
               int var16 = 1;
               this.a(this.bEL.getDisplayName() + ":", 1.0F, 0.0F, var16, var1, null);
               var16 += 12;
               this.a(LC.b("Bosses Killed"), 1.0F, 0.0F, var16, var1, null);
               this.a(var5, var2 - 1, -1.0F, var16, var1, null);
               var16 += 12;

               for (ast var22 : this.bEL.getDrops()) {
                  aCN var23 = null;
                  if (this.renderRarity.isTrue()) {
                     var23 = new aCN(0xFF000000 | var22.getRarity().getColorCode().getColor());
                  }

                  this.a(var22.getDisplayName(), 1.0F, 0.0F, var16, var1, var23);
                  this.a(this.a(var6, var22), var2 - 1, -1.0F, var16, var1, var23);
                  var16 += 9;
               }
               break;
            case GRAPHICS:
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0, var3);
               db.iW.adZ();
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.jl.a(this.bEK);
               db.iY.b(0, 0, 0.0F, 0.0F, 64, 64, 64.0F, 64.0F);
               net.badlion.clientcommon.util.aF.glPopMatrix();
               this.a(LC.b("{0} Kills", var5), 32.0F, -0.5F, 40.0F, var1, null);
               int var7 = 0;

               for (ast var11 : this.bEL.getDrops()) {
                  aCN var12 = null;
                  if (this.renderRarity.isTrue()) {
                     var12 = new aCN(0xFF000000 | var11.getRarity().getColorCode().getColor());
                  }

                  int var13 = var7 % 3 * 20 + 1 + 64;
                  int var14 = var7 / 3 * 20 + 1;
                  ast.toItem(var11).ifPresent(var4x -> {
                     net.badlion.clientcommon.util.aF.glPushMatrix();
                     net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0, var4);
                     this.a(var4x, var13, var14);
                     net.badlion.clientcommon.util.aF.glPopMatrix();
                  });
                  db.iW.aea();
                  this.a(this.a(var6, var11), var13 + 16, -1.0F, var14 + 9, var1, var12);
                  var7++;
               }
         }

         this.fe(var4);
      }
   }

   private void a(String var1, float var2, float var3, float var4, boolean var5, aCN var6) {
      boolean var7;
      boolean var8;
      if (this.aSv() == gb.GRAPHICS) {
         var7 = this.getGraphicModeSettings().iG().isTrue();
         var8 = this.getGraphicModeSettings().jp().isTrue();
         if (var6 == null) {
            var6 = this.getGraphicModeSettings().ji();
         }
      } else {
         var7 = this.getTextModeSettings().iG().isTrue();
         var8 = this.getTextModeSettings().jp().isTrue();
         if (var6 == null) {
            var6 = this.getTextModeSettings().jK();
         }
      }

      if (var3 != 0.0F) {
         if (var7) {
            float var9 = 2.0F * (float)this.getScaleY();
            var2 += db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var9, var1) / var9 * var3;
         } else {
            var2 += db.minecraft.UO().cq(var1) * var3;
         }
      }

      this.a(this.bEJ[this.bEN++], var2, var4, var1, var7, var8, (aCN)var6);
   }

   private <T> String a(Map<T, Integer> var1, T var2) {
      Integer var3 = (Integer)var1.get(var2);
      return var3 == null ? "0" : Integer.toString(var3);
   }

   @Override
   public boolean isEnabled() {
      return aiP.getSkyblockAddons().isEnabled() && asw.isOnSkyblock() && this.trackerEnabled != null && this.trackerEnabled.isTrue();
   }

   public abstract String apv();

   @Override
   public void a(YO var1, float var2, boolean var3) {
      YQ var4 = var1.a(YJ.GENERAL);
      String var5 = LC.b("Color By Rarity");
      var4.b(
         var5,
         new zt()
            .bT("mod-list-options-option-sub-option-anchor")
            .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
            .d(
               new zu[]{
                  (zu)((Ah)new Ah(var5).bT("mod-list-options-option-sub-option-label")).aa(var2 - 100.0F),
                  new Aw(this.renderRarity).bT("mod-list-options-option-sub-option-toggle")
               }
            )
      );
      MutableBoolean var6;
      if (this.aSv() == gb.GRAPHICS) {
         var6 = this.graphicModeSettings.jp();
      } else {
         var6 = this.textModeSettings.jp();
      }

      var5 = LC.b("Text Shadow");
      var4.b(
         var5,
         new zt()
            .bT("mod-list-options-option-sub-option-anchor")
            .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
            .d(
               new zu[]{
                  (zu)((Ah)new Ah(var5).bT("mod-list-options-option-sub-option-label")).aa(var2 - 100.0F),
                  new Aw(var6).bT("mod-list-options-option-sub-option-toggle")
               }
            )
      );
      MutableBoolean var7;
      if (this.aSv() == gb.GRAPHICS) {
         var7 = this.graphicModeSettings.iG();
      } else {
         var7 = this.textModeSettings.iG();
      }

      var5 = LC.b("Badlion Font");
      var4.b(
         var5,
         new zt()
            .bT("mod-list-options-option-sub-option-anchor")
            .h(var2 - 20.0F, 30.0F, var2 - 20.0F, 300.0F)
            .d(
               new zu[]{
                  (zu)((Ah)new Ah(var5).bT("mod-list-options-option-sub-option-label")).aa(var2 - 100.0F),
                  new Aw(var7).bT("mod-list-options-option-sub-option-toggle")
               }
            )
      );
   }

   @Override
   public void reset() {
      this.renderRarity.setValue(true);
      this.hideWhenOOB.setValue(false);
      super.reset();
   }

   public static class a implements aHf {
      private final aoX bEP;

      public a(aoX var1) {
         this.bEP = var1;
      }

      @Override
      public boolean isEnabled() {
         return this.bEP.trackerEnabled.isTrue();
      }

      @Override
      public void setEnabled(boolean var1) {
         this.bEP.trackerEnabled.setValue(var1);
      }

      @Override
      public String apv() {
         return this.bEP.apv();
      }

      @Override
      public String aqI() {
         return this.apv();
      }

      @Override
      public String getName() {
         return this.bEP.getName();
      }

      @Override
      public void setName(String var1) {
      }

      @Override
      public boolean aqJ() {
         return this.bEP.bEM;
      }

      @Override
      public void eH(boolean var1) {
         this.bEP.bEM = var1;
      }

      @Override
      public boolean aqK() {
         return false;
      }

      @Override
      public void eI(boolean var1) {
      }

      public List<gb> aSu() {
         return this.bEP.aSu();
      }

      public gb aSv() {
         return this.bEP.aSv();
      }

      public void b(gb var1) {
         this.bEP.b(var1);
      }

      public void aSw() {
         this.bEP.aSw();
      }

      public void aSx() {
         this.bEP.aSx();
      }

      public void a(YO var1, Float var2, boolean var3) {
         this.bEP.a(var1, var2, var3);
      }
   }
}
