package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class atO extends net.badlion.clientcommon.mods.render.bF implements aHf {
   private static final aCN DEFAULT_COLOR = new aCN(0);
   private static final Vg[] cfp = new Vg[]{
      db.minecraft.UW().b(Vl.DIAMOND_SWORD),
      db.minecraft.UW().b(Vl.DIAMOND_BOOTS),
      db.minecraft.UW().b(Vl.DIAMOND_LEGGINGS),
      db.minecraft.UW().b(Vl.DIAMOND_CHESTPLATE),
      db.minecraft.UW().b(Vl.DIAMOND_HELMET),
      db.minecraft.UW().b(Vl.SHIELD)
   };
   @aBP
   private int armorIndex;
   private final transient auh aUF = new auh(this);
   private final transient MutableInt cfq = new MutableInt(-1);
   private final transient MutableInt cfr = new MutableInt(-1);
   private final transient MutableInt cfs = new MutableInt(-1);
   private transient net.badlion.clientcommon.util.az cft;
   private transient atE.b cfu;
   private transient boolean subMenuOpen = false;
   private transient boolean cfv = true;
   private transient f cfw;
   private transient Pair<String, Integer> cfx = null;
   private transient Pair<String, Integer> cfy = null;

   public atO() {
      this(null);
   }

   public atO(atE.b var1) {
      super(LC.cW("ArmorStatusPiece") + var1, "", false);
      this.cfw = new net.badlion.a.b(l.MIDDLE_LEFT, 0.0F, 0.5F, 108.0F, 48.0F, 1920, 1080);
      if (var1 != null) {
         this.armorIndex = var1.ordinal();
         this.cfu = var1;
      }

      this.iconDimension = new net.badlion.clientcommon.util.aU(104, 88);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      this.name = "ArmorStatusPiece" + this.cfu;
      this.bak();
      super.init();
   }

   @Override
   public void reset() {
      super.reset();
      this.bak();
   }

   public void bak() {
      atE var1 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
      int var2 = this.bgT() ? (this.bgV() ? 20 : (this.bgU() ? 26 : 20)) : 16;
      var2 += var1.bgR() ? 16 : 0;
      var2 += 6;
      int var3 = 16 + (this.bgT() && !var1.bgR() ? 8 : 0);
      this.cfw.setSize(var2, var3);
   }

   @Override
   public f aDS() {
      return this.cfw;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         Vg var2 = Vm.aLl;
         atE var3 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
         if (db.getInstance().fD().isOpen()) {
            var2 = cfp[this.armorIndex];
         } else {
            switch (this.bgX()) {
               case OFFHAND:
                  var2 = db.minecraft.UP().YF().abl();
                  break;
               case HAND:
                  var2 = db.minecraft.UP().YD();
                  break;
               case FEET:
               case LEGGINGS:
               case CHEST:
               case HELMET:
                  var2 = db.minecraft.UW().cM(this.cfu.ordinal());
            }
         }

         if ((var2.isEmpty() || var2.kC().getItem() == null || var2.isEmpty()) && var3.bgP().getValue()) {
            this.c(var3);
         }

         if (var2.isEmpty() || var2.kC().getItem() == null || !var3.isEnabled() || var2.isEmpty()) {
            return;
         }

         if (this.mz() == null) {
            return;
         }

         this.aDY();
         byte var4 = 0;
         int var5 = this.ayg();
         byte var6 = 0;
         int var7 = this.ayf();
         this.aUF.c(var4, var6, this.bfx(), this.bfy(), var3.Ic());
         int var8 = var5 / 2 - 8;
         int var9 = var6;
         boolean var10 = var3.getGraphicModeSettings().iG().isTrue();
         atE.a var11 = var3.bgF();
         boolean var12 = var3.bgG() == net.badlion.a.aui.HORIZONTAL;
         if (var3.bgD().isTrue() && (!var12 || !var3.isLocked())) {
            String var13 = var2.getDisplayName();
            if (this.cfx == null || !this.cfx.getA().equals(var13)) {
               this.cfx = new Pair<>(var13, this.cq(var13));
            }

            int var14 = this.cfx.getB();
            int var15 = 29;
            int var16 = var2.aaH() > 0 && var11 != atE.a.BAR ? 5 : 3;
            var16 += var3.bgR() ? 0 : 5;
            switch (var3.bgH()) {
               case TOP:
                  var16 = var7 / 2 + 8;
                  break;
               case LEFT:
                  var15 = var8 - var14 + (var11 != atE.a.BAR ? 20 : 0);
                  if (var10) {
                     var15 += 4;
                  }
               case RIGHT:
               case BOTTOM:
            }

            if (var10) {
               var15 -= 8;
               var16 -= 3;
            }

            if (var12) {
               var15 += 6;
            }

            this.a(var15, var16, var13, var3.bgO(), this.cfr);
         }

         String var17 = this.an(var2);
         int var18 = 0;
         if (!var17.isEmpty()) {
            if (this.cfy == null || !this.cfy.getA().equals(var17)) {
               this.cfy = new Pair<>(var17, this.cq(var17));
            }

            var18 = this.cfy.getB();
         }

         int var19 = this.ayg() / 2 - var18 / 2 + (var3.getGraphicModeSettings().iG().isFalse() ? 7 : 4);
         if (this.bgV()) {
            var19++;
         }

         if (this.bgU()) {
            var19 += 2;
         }

         int var21 = 25;
         switch (var3.bgH()) {
            case TOP:
               var9 = var7 - 17;
               var21 = 3;
               break;
            case LEFT:
               var8 = this.ayg() - 18;
               var19 = var8 - var18 + 10;
               var21 = var7 / 2 - (var3.bgD().isTrue() ? -6 : 0);
               break;
            case RIGHT:
               var8 = 2;
               var21 = var7 / 2 - (var3.bgD().isTrue() ? -6 : 0);
               var19 = 29;
            case BOTTOM:
         }

         if (var2.aaH() > 0 && (var11 == atE.a.BOTH || var11 == atE.a.DURABILITY)) {
            if (var10) {
               switch (var3.bgH()) {
                  case TOP:
                     var19 -= 3;
                     var21 -= 2;
                     break;
                  case BOTTOM:
                     var19 -= 3;
                     var21 -= 7;
                     break;
                  default:
                     var19 -= 8;
                     var21 -= 4;
               }
            }

            if (var2.aaT() && !asw.isOnSkyblock() || var3.bgC().isFalse()) {
               this.a(var19, var21, var17, this.au(1.0 - (double)var2.aaI() / var2.aaH()), this.cfq);
            }
         }

         this.f(var2, var8, var9);
         this.aDZ();
      }
   }

   public void c(atE var1) {
      this.aDY();
      String var2 = null;
      switch (this.cfu) {
         case OFFHAND:
            if (db.getInstance().fr().is1_12AndUp()) {
               var2 = "empty_armor_slot_shield";
            }
         case HAND:
         default:
            break;
         case FEET:
            var2 = "empty_armor_slot_boots";
            break;
         case LEGGINGS:
            var2 = "empty_armor_slot_leggings";
            break;
         case CHEST:
            var2 = "empty_armor_slot_chestplate";
            break;
         case HELMET:
            var2 = "empty_armor_slot_helmet";
      }

      String var3 = "minecraft:" + (db.getInstance().fr().is1_14AndUp() ? "item" : "items") + "/";
      WM var4 = var2 == null ? null : db.minecraft.dG(var3 + var2);
      if (var4 != null) {
         int var5 = this.ayg() / 2 - 8;
         int var6 = 0;
         int var7 = this.ayf();
         switch (var1.bgH()) {
            case TOP:
               var6 = var7 - 17;
               break;
            case LEFT:
               var5 = this.ayg() - 18;
               break;
            case RIGHT:
               var5 = 2;
            case BOTTOM:
         }

         aCN var8 = var1.bgQ();
         float var9 = var8.bqZ();
         float var10 = var8.bra();
         float var11 = var8.brb();
         float var12 = var8.getAlpha();
         db.iW.aem();
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.minecraft.UM().q(db.jd.dY("minecraft:blc/textures/armorstatus/" + var2 + ".png"));
         net.badlion.clientcommon.util.aF.glTranslated(var5, var6, 0.0);
         db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
         db.ja.A(0.0, 0.0, 0.0).b(0.0, 0.0).B(var9, var10, var11, var12).endVertex();
         db.ja.A(0.0, 16.0, 0.0).b(0.0, 1.0).B(var9, var10, var11, var12).endVertex();
         db.ja.A(16.0, 16.0, 0.0).b(1.0, 1.0).B(var9, var10, var11, var12).endVertex();
         db.ja.A(16.0, 0.0, 0.0).b(1.0, 0.0).B(var9, var10, var11, var12).endVertex();
         db.ja.RH();
         net.badlion.clientcommon.util.aF.glTranslated(-var5, -var6, 0.0);
      }

      this.aDZ();
   }

   public boolean abu() {
      Vg var1 = Vm.aLl;
      switch (this.bgX()) {
         case OFFHAND:
            var1 = db.minecraft.UP().YF().abl();
            break;
         case HAND:
            var1 = db.minecraft.UP().YD();
            break;
         case FEET:
         case LEGGINGS:
         case CHEST:
         case HELMET:
            var1 = db.minecraft.UW().cM(this.armorIndex);
      }

      return !var1.isEmpty();
   }

   @Override
   public void setEnabled(boolean var1) {
      if (this.cfv) {
         this.cft.setValue(var1);
         if (var1 && !this.cft.booleanValue()) {
            super.setEnabled(false);
         } else {
            super.setEnabled(var1);
         }
      }
   }

   @Override
   public boolean apH() {
      return !(this.box instanceof i);
   }

   public boolean bgS() {
      return this.cfv;
   }

   public void gu(boolean var1) {
      this.cfv = var1;
   }

   private String an(Vg var1) {
      String var2 = this.bgT() ? (this.bgU() ? var1.aaH() - var1.aaI() + "/" + var1.aaH() : String.valueOf(var1.aaH() - var1.aaI())) : "";
      if (this.bgV()) {
         var2 = (int)((1.0 - (double)var1.aaI() / var1.aaH()) * 100.0) + "%";
      }

      return var2;
   }

   private int cq(String var1) {
      return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().getGraphicModeSettings().iG().isFalse()
         ? db.minecraft.UO().cq(var1)
         : (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 8.8F, var1);
   }

   private void f(Vg var1, int var2, int var3) {
      float var4 = var1.aaJ() - db.minecraft.UR().ake();
      if (var4 > 0.0F) {
         db.iW.aes();
         float var5 = 1.0F + var4 / 5.0F;
         db.iW.s(var2 + 8, var3 + 12, 0.0F);
         db.iW.r(1.0F / var5, (var5 + 1.0F) / 2.0F, 1.0F);
         db.iW.s(-(var2 + 8), -(var3 + 12), 0.0F);
      }

      this.a(var1, var2, var3);
      if (var4 > 0.0F) {
         db.iW.aet();
      }

      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 50.0F);
      this.g(var1, var2, var3);
      net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, -50.0F);
   }

   private void g(@NotNull Vg var1, int var2, int var3) {
      atE var4 = this.getActiveModProfile().getArmorStatus();
      if (!var1.isEmpty()) {
         boolean var5 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgE().booleanValue();
         int var6 = var5 ? 0 : var1.getStackSize();
         if (var5) {
            for (Vg var8 : db.minecraft.UP().YF().getContents()) {
               if (!var8.isEmpty() && var1.l(var8)) {
                  var6 += var8.getStackSize();
               }
            }
         }

         if (var6 > 1) {
            String var10 = String.valueOf(var6);
            if (var1.getStackSize() < 1) {
               var10 = WY.RED + String.valueOf(var1.getStackSize());
            }

            net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 0.0F);
            this.a(
               this.cfs,
               var2 + 19 - 2 - this.cq(var10),
               var3 + 6 + 3,
               var10,
               var4.getGraphicModeSettings().iG().booleanValue(),
               var4.getGraphicModeSettings().jp().booleanValue(),
               new aCN(-1)
            );
            net.badlion.clientcommon.util.aF.glScalef(-0.5F, -0.5F, 0.0F);
         }

         if (var4.bgF() != atE.a.DURABILITY && (var1.aaT() && !asw.isOnSkyblock() || var4.bgC().isFalse()) && var1.aaH() != 0) {
            int var11 = (int)Math.round(13.0 - var1.aaI() * 13.0 / var1.aaH());
            int var12 = (int)Math.round(255.0 - var1.aaI() * 255.0 / var1.aaH());
            db.iW.adS();
            db.iW.adZ();
            db.iW.aen();
            db.iW.n(770, 771, 1, 0);
            Wf var9 = db.ja;
            var9.a(7, Wf.a.POSITION_COLOR);
            this.a(var9, var2 + 2, var3 + 13, 13, 2, 0, 0);
            this.a(var9, var2 + 2, var3 + 13, 12, 1, (255 - var12) / 4, 64);
            this.a(var9, var2 + 2, var3 + 13, var11, 1, 255 - var12, var12);
            var9.RH();
            db.iW.adT();
            db.iW.aem();
         }
      }
   }

   private void a(Wf var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var1.A(var2, var3 + var5, 0.0).p(var6, var7, 0, 255).endVertex();
      var1.A(var2 + var4, var3 + var5, 0.0).p(var6, var7, 0, 255).endVertex();
      var1.A(var2 + var4, var3, 0.0).p(var6, var7, 0, 255).endVertex();
      var1.A(var2, var3, 0.0).p(var6, var7, 0, 255).endVertex();
   }

   private aCN au(double var1) {
      atE var3 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
      if (var1 >= 0.6) {
         return var3.bgN();
      } else if (var1 >= 0.4) {
         return var3.bgM();
      } else if (var1 >= 0.1) {
         return var3.bgL();
      } else {
         return var1 > 0.0 ? var3.bgK() : DEFAULT_COLOR;
      }
   }

   private void a(int var1, int var2, String var3, aCN var4, MutableInt var5) {
      atE var6 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
      boolean var7 = var6.getGraphicModeSettings().iG().isTrue();
      float var8 = 0.64F * (var7 ? 0.45F : 0.5F);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      if (var7) {
         net.badlion.clientcommon.util.aF.glTranslatef(var1 * var8 + 2.0F, var2 * var8, 0.0F);
      }

      net.badlion.clientcommon.util.aF.glScalef(var8, var8, 1.0F);
      this.a(var5, var1, var2, var3, var7, var6.getGraphicModeSettings().jp().getValue(), var4);
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   private boolean bgT() {
      return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgF() != atE.a.BAR;
   }

   private boolean bgU() {
      return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgI().isTrue();
   }

   private boolean bgV() {
      return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgJ().isTrue();
   }

   public void a(net.badlion.clientcommon.util.az var1) {
      this.cft = var1;
   }

   public void a(atE.b var1) {
      if (this.armorIndex < 0 || this.armorIndex >= atE.b.values().length) {
         this.armorIndex = var1.ordinal();
         this.cfu = var1;
      }
   }

   public net.badlion.clientcommon.util.az bgW() {
      return this.cft;
   }

   @Override
   public boolean isEnabled() {
      atE var1 = db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
      return !var1.isEnabled() ? false : this.cft.booleanValue();
   }

   public atE.b bgX() {
      if (this.cfu == null) {
         this.cfu = atE.b.values()[this.armorIndex];
      }

      return this.cfu;
   }

   @Override
   public void setName(String var1) {
   }

   @Override
   public String getName() {
      return this.bgX().getFancyName();
   }

   @Override
   public String apv() {
      return this.bgX().getFancyName();
   }

   @Override
   public String aqI() {
      return this.bgX().getFancyName();
   }

   @Override
   public boolean aqJ() {
      return this.subMenuOpen;
   }

   @Override
   public void eH(boolean var1) {
      this.subMenuOpen = var1;
   }

   @Override
   public boolean aqK() {
      return false;
   }

   @Override
   public void eI(boolean var1) {
   }

   void resetCache() {
      this.cfx = null;
      this.cfy = null;
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
   }
}
