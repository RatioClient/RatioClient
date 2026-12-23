package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aqG extends aqb {
   private static final Logger LOGGER = LogManager.getLogger(aqG.class);
   private static final String[] bPb = new String[]{"Fullscreen", "Window"};
   private static final String[] bPc = new String[]{"2", "3", "4", "5"};
   private static final String[] bPd = new String[]{"Tiny", "Small", "Medium", "Large"};
   private static final String[] bPe = new String[]{"Default Light", "Default Dark", "Dark Blue"};
   private static final aqj[] bPf = new aqj[]{aqj.DEFAULT_LIGHT, aqj.DEFAULT_DARK, aqj.DARK_BLUE};
   private static final String[] bPg = new String[]{"Locked", "Visual", "Disabled"};
   private static final String[] bPh = new String[]{"Default", "Small", "Normal", "Large"};
   private static boolean bPi = false;
   private final net.badlion.clientcommon.util.p bPj = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_OUT);
   private final net.badlion.clientcommon.util.p bPk = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);
   private final net.badlion.clientcommon.util.p bPl = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);
   private final net.badlion.clientcommon.util.p bPm = new net.badlion.clientcommon.util.p(1.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);
   private final net.badlion.clientcommon.util.p bPn = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_IN_OUT);
   private int bPo = 0;
   private aqF bPp = null;
   private long bPq = 0L;
   private int bPr = 0;
   public String blJ = "";
   private String bPs = "";
   private boolean bPt = false;
   private Vg bPu = null;
   private Vg bPv = null;
   private int bPw = 0;
   private int bPx = 0;
   private boolean bPy = false;
   private long bPz = 0L;
   private boolean bPA = false;
   private boolean bPB = false;
   private List<aqF> bPC = null;

   public static boolean aWR() {
      if (ais.bia.aVU() && ais.bia.aVV().getClass() == aqG.class) {
         ais var0 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         return var0.storageOverlayLockedSlots.getValue() != 0;
      } else {
         return false;
      }
   }

   @Override
   public boolean p(Wr var1) {
      if (this.bPB && this.bPC != null) {
         return true;
      } else if (!var1.afN()) {
         return false;
      } else {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var2.customStorageOverlay.isFalse()) {
            return false;
         } else {
            return this.aWX() && this.bPy ? false : this.aWX() || this.aWY() || this.aWZ();
         }
      }
   }

   @Override
   public void KO() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      this.bPk.hk(var1.storageMenuAnimationsEnabled.getValue());
      this.bPl.hk(var1.storageMenuAnimationsEnabled.getValue());
      this.bPm.hk(var1.storageMenuAnimationsEnabled.getValue());
      this.bPn.hk(var1.storageMenuAnimationsEnabled.getValue());

      for (aqF var3 : this.aXa()) {
         if (var3 != null) {
            var3.aWL().hk(var1.storageMenuAnimationsEnabled.getValue());
            var3.aWM().hk(var1.storageMenuAnimationsEnabled.getValue());
         }
      }

      if (this.adj % 3 == 0) {
         List var4 = this.aXa();
         if (this.bPw >= var4.size()) {
            this.bPw = 0;
         }

         aqF var5 = (aqF)var4.get(this.bPw);
         if (var5 != null) {
            db.jP.U("StorageOverlay", "menu-" + var5.aWN() + "-" + var5.aWO());
         }

         this.bPw++;
      }

      super.KO();
   }

   @Override
   public void aVN() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      db.jP.a(bPf[var1.storageOverlayTheme.getValue()]);
      if (this.bPB) {
         super.aVN();
      } else if (db.minecraft.UP() != null && db.minecraft.UP().Zb() instanceof UZ) {
         for (aqF var3 : this.aXa()) {
            if (var3 != null && var3.aWJ()) {
               db.jP.U("StorageOverlay", "menu-" + var3.aWN() + "-" + var3.aWO());
            }
         }

         UZ var6 = (UZ)db.minecraft.UP().Zb();
         var6.ZW();
         if (this.aWX()) {
            for (int var7 = 0; var7 < 9; var7++) {
               Vg var4 = var6.cJ(9 + var7);
               if (!var4.isEmpty()) {
                  String var5 = WY.getTextWithoutFormattingCodes(var4.getDisplayName());
                  if (var5.equals("Locked Page")) {
                     this.aXa().set(var7, null);
                  } else if (this.aXa().get(var7) == null) {
                     this.aXa().set(var7, new aqF(var7 + 1, true));
                     db.jP.U("StorageOverlay", "menu-true-" + (var7 + 1));
                  } else if (this.aXa().get(var7).aWO() != var7 + 1) {
                     this.aXa().set(var7, null);
                  }
               }
            }

            for (int var8 = 0; var8 < 18; var8++) {
               Vg var10 = var6.cJ(27 + var8);
               if (!var10.isEmpty()) {
                  String var12 = WY.getTextWithoutFormattingCodes(var10.getDisplayName());
                  if (!var12.startsWith("Locked ") && !var12.startsWith("Empty ")) {
                     if (this.aXa().get(var8 + 9) == null) {
                        this.aXa().set(var8 + 9, new aqF(var8 + 1, false));
                        db.jP.U("StorageOverlay", "menu-false-" + (var8 + 1));
                     } else if (this.aXa().get(var8 + 9).aWO() != var8 + 1) {
                        this.aXa().set(var8 + 9, null);
                     }
                  } else {
                     this.aXa().set(var8 + 9, null);
                  }
               }
            }
         } else if (this.adj - this.bPz > 40L) {
            this.bPy = false;
         }

         if (this.adj - this.bPq > 40L) {
            if (this.aWX()) {
               if (this.bPp == null) {
                  return;
               }

               this.bPp.gb(true);
               this.bPp = null;
               this.bPq = this.adj;
            } else if (var6.ZQ() != null) {
               if (this.bPp != null && this.bPp.jt(var6.ZQ())) {
                  return;
               }

               int var9 = 0;

               for (aqF var13 : this.aXa()) {
                  var9++;
                  if (var13 != null && var13.jt(var6.ZQ())) {
                     this.bPp = var13;
                     this.bPq = this.adj;
                     this.gC(var9);
                  }
               }
            }
         }

         super.aVN();
      } else {
         this.bPy = false;
         this.bPp = null;
      }
   }

   private void gC(int var1) {
      ais var2 = aiP.getSkyblockAddons();
      double var3 = this.aWW();
      double var5 = db.minecraft.UJ() / var3;
      double var7 = db.minecraft.UK() / var3;
      short var9 = 164;
      byte var10 = 102;
      int var11 = -this.bPo;
      if (var2.storageMenuStyle.getValue() == 0 && !this.bPB) {
         byte var17 = 18;
         int var18 = (int)(var5 / (var9 + var17));
         int var19 = (int)((var10 + var17) * Math.ceil((float)var1 / var18) + var17);
         int var20 = var19 - var17 * 2 - var10;
         if (var11 > var20) {
            this.bPo = -var20;
         } else if (var11 + var7 < var19) {
            this.bPo = (int)(-(var19 - var7));
         }
      } else {
         byte var12 = 9;
         int var13 = var2.storageMenuChestsPerRow.getValue() + 2;
         int var14 = 75 * (var2.storageMenuHeight.getValue() + 2);
         int var15 = (int)((var10 + var12) * Math.ceil((float)var1 / var13) + var12);
         int var16 = var15 - var12 * 2 - var10;
         if (var11 > var16) {
            this.bPo = -var16;
         } else if (var11 + var14 < var15) {
            this.bPo = -(var15 - var14);
         }
      }
   }

   @Override
   public void a(Wr var1, int var2, int var3, float var4) {
      this.aVS();
      if (this.bPB || var1.afN()) {
         double var5 = this.aWW();
         double var7 = db.minecraft.UJ() / var5;
         double var9 = db.minecraft.UK() / var5;
         net.badlion.clientcommon.util.aF.matrixMode(5889, false);
         net.badlion.clientcommon.util.aF.glPushMatrix(false);
         net.badlion.clientcommon.util.aF.identity(false);
         net.badlion.clientcommon.util.aF.glOrtho(0.0F, (float)(var7 * var5), (float)(var9 * var5), 0.0F, 1000.0F, 3000.0F, false);
         net.badlion.clientcommon.util.aF.matrixMode(5888, false);
         db.iW.aes();
         db.iW.y(var5, var5, 1.0);
         var2 = (int)(var2 / var5);
         var3 = (int)(var3 / var5);
         var7 /= var5;
         db.jP.a("StorageOverlay", var1, var2, var3);
         db.jP.pushState();
         db.jP.y(var5, var5, 1.0);
         if (this.bPA) {
            db.jP.T("textinput", "StorageOverlay-Search");
            this.bPA = false;
         }

         int var11 = (int)(this.bPn.getValue() * var7 / 3.0);
         int var12 = (int)(var11 + 10 - 36.0 * this.bPn.getValue());
         if (db.jP.C(var12 - 2, 8, 20, 20) != -1) {
            this.bPt = !this.bPt;
            this.bPn.d(this.bPt ? 1.0 : 0.0, 250L);
         }

         int var13 = (int)(this.bPn.getValue() * var7 / 3.0);
         if (var13 > 0) {
            db.jP.pushState();
            db.jP.fY(false);
            db.jP.fV(false);
         }

         ais var14 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var14.storageMenuStyle.getValue() == 0 && !this.bPB) {
            this.aWS();
         } else {
            this.aWT();
         }

         if (var13 > 0) {
            db.jP.aWe();
         }

         this.aWU();
         db.jP.end("StorageOverlay");
         db.iW.aet();
         net.badlion.clientcommon.util.aF.matrixMode(5889, false);
         net.badlion.clientcommon.util.aF.glPopMatrix(false);
         net.badlion.clientcommon.util.aF.matrixMode(5888, false);
      }
   }

   private void aWS() {
      double var1 = this.aWW();
      double var3 = db.minecraft.UJ() / var1;
      double var5 = db.minecraft.UK() / var1;
      UZ var7 = (UZ)db.minecraft.UP().Zb();
      Vg var8 = db.minecraft.UP().YF().abj();
      boolean var9 = !var8.isEmpty();
      if (this.aWX() && this.bPp != null || this.bPp == null && !this.aWX() || this.bPp != null && !this.aWX() && !this.bPp.jt(var7.ZQ())) {
         var9 = false;
      }

      if (var9) {
         db.jP.fV(false);
      }

      boolean var10 = db.jP.S("textinput", "StorageOverlay-Search");
      int var11 = db.jP.cq("Search!") + 2;
      this.bPm.d(var10 ? 3.0 : 1.0, 200L);
      var11 = (int)(var11 * this.bPm.getValue());
      db.iW.s(0.0F, 0.0F, 100.0F);
      String var12 = db.jP.a("StorageOverlay-Search", (int)(var3 - var11 - 10.0), 10, var11, 10, "Search!", true);
      db.iW.s(0.0F, 0.0F, -100.0F);
      if (!var12.equals("")) {
         db.jP.jk(var12);
      }

      if (!var12.equals(this.bPs)) {
         for (aqF var14 : this.aXa()) {
            if (var14 != null) {
               db.jP.jm("menu-" + var14.aWN() + "-" + var14.aWO());
            }
         }
      }

      aqF var39 = this.bPp;
      if (var39 != null) {
         db.jP.pushState();
         db.jP.fY(false);
         db.jP.fV(false);
         db.jP.fZ(false);
      }

      short var40 = 164;
      byte var15 = 102;
      byte var16 = 18;
      int var17 = (int)(var3 / (var40 + var16));
      int var18 = (int)((var3 - var17 * (var40 + var16) + var16) / 2.0);
      int var19 = (int)this.bPj.getValue();
      int var20 = (int)((var15 + var16) * Math.ceil((float)this.bPr / var17) - var5 + var16);
      int var21 = this.bPo;
      if (var21 < -var20) {
         var21 = -var20;
      }

      if (var21 > 0) {
         var21 = 0;
      }

      this.bPj.d(var21, 250L);
      int var22 = 0;
      this.bPr = 0;
      db.jP.fZ(false);

      for (aqF var24 : this.aXa()) {
         if (var24 != null) {
            if (!var12.equals("")) {
               if (!var24.ju(var12)) {
                  continue;
               }

               var24.gb(true);
            }

            if (!this.bPs.equals("")) {
               var24.gb(true);
            }

            this.bPr++;
            if (var24 == var39) {
               var22++;
            } else {
               int var25 = var22 % var17 * (var40 + var16) + var18;
               int var26 = var19 + var16 + var22 / var17 * (var15 + var16);
               if (var24.aWP()) {
                  var24.gb(false);
                  var24.aWL().d(var25, 250L);
                  var24.aWM().d(var26 - var19, 250L);
               }

               boolean var27 = var24.aWL().zE() || var24.aWM().zE();
               if (var27) {
                  var22++;
               } else {
                  short var29 = 164;
                  int var30 = 38;
                  int var28;
                  if (var24.aWQ()) {
                     var30 = 18 * var24.aWH().size() / 9 + 12;
                     if (db.jP.D(var25 - 2, var26 - 2, var29 + 4, var30 + 4)) {
                        db.jP.jm("menu-" + var24.aWN() + "-" + var24.aWO());
                     }

                     db.jP.c("menu-" + var24.aWN() + "-" + var24.aWO(), var25 - 2, var26 - 2, var29 + 4, var30 + 4);
                     var28 = db.jP.a(var24.getName(), var25, var26, var24.aWH());
                  } else {
                     if (db.jP.D(var25 - 2, var26 - 2, var29 + 4, var30 + 4)) {
                        db.jP.jm("menu-" + var24.aWN() + "-" + var24.aWO());
                     }

                     db.jP.c("menu-" + var24.aWN() + "-" + var24.aWO(), var25 - 2, var26 - 2, var29 + 4, var30 + 4);
                     var28 = db.jP.C(var25, var26, var29, var30);
                     db.jP.z(var25, var26, var29, var30);
                     db.jP.a("§fClick to Load!", var25 + var29 / 2, var26 + var30 / 2, true);
                  }

                  db.jP.jl("menu-" + var24.aWN() + "-" + var24.aWO());
                  if (var28 != -1 && this.aWX()) {
                     this.bPp = var24;
                     if (var24.aWN()) {
                        db.minecraft.UP().dP("/enderchest " + var24.aWO());
                     } else {
                        db.minecraft.UP().dP("/backpack " + var24.aWO());
                     }

                     this.bPq = this.adj;
                  }

                  var24.aWL().d(var25, 0L);
                  var24.aWM().d(var26 - var19, 0L);
                  var22++;
               }
            }
         }
      }

      var22 = 0;

      for (aqF var44 : this.aXa()) {
         if (var44 != null && (var12.equals("") || var44.ju(var12))) {
            if (var44 == var39) {
               var22++;
            } else {
               boolean var46 = var44.aWL().zE() || var44.aWM().zE();
               if (!var46) {
                  var22++;
               } else {
                  int var48 = (int)var44.aWL().getValue();
                  int var51 = (int)var44.aWM().getValue() + var19;
                  short var54 = 164;
                  int var56 = 18 * var44.aWH().size() / 9 + 12;
                  if (db.jP.D(var48 - 2, var51 - 2, var54 + 4, var56 + 4)) {
                     db.jP.jm("menu-" + var44.aWN() + "-" + var44.aWO());
                  }

                  db.jP.c("menu-" + var44.aWN() + "-" + var44.aWO(), var48 - 2, var51 - 2, var54 + 4, var56 + 4);
                  db.iW.s(0.0F, 0.0F, 30.0F);
                  db.jP.a(var44.getName(), var48, var51, var44.aWH());
                  db.iW.s(0.0F, 0.0F, -30.0F);
                  db.jP.jl("menu-" + var44.aWN() + "-" + var44.aWO());
                  var22++;
               }
            }
         }
      }

      db.jP.fZ(true);
      int var43 = (int)(119.0 * this.bPk.getValue()) * 16777216;
      db.iW.s(0.0F, 0.0F, 60.0F);
      db.jP.f(0, 0, (int)var3, (int)var5, var43);
      if (var39 != null) {
         db.jP.fV(!var9);
         db.jP.fZ(true);
         db.jP.aWe();
         if (!var39.jt(var7.ZQ())) {
            db.jP.fY(false);
         }

         db.jP.pushState();
         this.bPk.d(1.0, 250L);
         byte var45 = 84;
         int var47 = 18 * (var39.aWH().size() / 9) + 12;

         for (aqF var52 : this.aXa()) {
            if (var52 != null && var52 == this.bPp && !var52.aWQ()) {
               var47 = 38;
            }
         }

         int var50 = (int)((var3 - var40) / 2.0);
         int var53 = (int)((var5 - var47 - var45 + 6.0) / 2.0);
         var39.aWL().d(var50, 250L);
         var39.aWM().d(var53 - var19, 250L);
         int var55 = (int)var39.aWL().getValue();
         int var57 = (int)var39.aWM().getValue() + var19;

         for (aqF var31 : this.aXa()) {
            if (var31 != null && var31 == this.bPp) {
               if (var31.aWQ()) {
                  if (var31.jt(var7.ZQ())) {
                     List var32 = var31.aWK();
                     db.jP.a(var31.getName(), var55, var57, var32, true, false);
                  } else {
                     List var64 = var31.aWH();
                     db.jP.a(var31.getName(), var55, var57, var64);
                  }
               } else {
                  short var65 = 164;
                  byte var33 = 38;
                  db.jP.C(var55, var57, var65, var33);
                  db.jP.z(var55, var57, var65, var33);
                  db.jP.a("§fClick to Load!", var55 + var65 / 2, var57 + var33 / 2, true);
               }
            }
         }

         db.jP.C(var55, var57, var40, var47);
         ArrayList var60 = new ArrayList();
         if (db.getInstance().fr().is1_16AndUp()) {
            Vh var62 = db.minecraft.UP().YG();

            for (int var66 = 9; var66 < var62.ZV() - 1; var66++) {
               var60.add(var62.cK(var66));
            }
         } else {
            for (int var61 = var7.ZR(); var61 < var7.ZV(); var61++) {
               var60.add(var7.cK(var61));
            }
         }

         this.bPl.d(var53 + var47 + 6, this.bPl.getValue() == 0.0 ? 0L : 250L);
         int var63 = (int)this.bPl.getValue();
         db.jP.a("Inventory", var50, var63, var60, true, true);
         db.jP.C(var50, var63, var40, var45);
         if (!var12.equals("")) {
            db.jP.jk(null);
         }

         int var67 = (int)(var3 / 2.0 + var40 / 2 + var16 / 2);
         int var70 = (int)(var5 / 2.0 - 8.0);
         db.jP.z(var67 - 2, var70 - 2, 20, 20);
         db.jP.A(var67, var70, 16, 16);
         int var34 = db.jP.a(var7.cJ(7), var67, var70, true);
         if (var34 != -1 && !var7.cJ(7).isEmpty() && this.bPp.jt(var7.ZQ()) && !WY.getTextWithoutFormattingCodes(var7.cJ(7).getDisplayName()).trim().equals("")
            )
          {
            db.jP.aWf().L(7, 0, Yj.PICKUP.ordinal());
            this.bPp.gb(true);
            boolean var35 = false;

            for (aqF var37 : this.aXa()) {
               if (var37 != null) {
                  if (var35) {
                     this.bPp = var37;
                     break;
                  }

                  if (this.bPp == var37) {
                     var35 = true;
                  }
               }
            }

            this.bPq = this.adj;
         }

         var67 = (int)(var3 / 2.0 - var40 / 2 - var16 / 2 - 16.0);
         var70 = (int)(var5 / 2.0 - 8.0);
         db.jP.z(var67 - 2, var70 - 2, 20, 20);
         db.jP.A(var67, var70, 16, 16);
         var34 = db.jP.a(var7.cJ(6), var67, var70, true);
         if (var34 != -1 && !var7.cJ(6).isEmpty() && this.bPp.jt(var7.ZQ()) && !var7.cJ(6).getDisplayName().trim().equals("")) {
            db.jP.aWf().L(6, 0, Yj.PICKUP.ordinal());
            this.bPp.gb(true);
            aqF var76 = null;

            for (aqF var78 : this.aXa()) {
               if (var78 != null) {
                  if (this.bPp == var78 && var76 != null) {
                     this.bPp = var76;
                     break;
                  }

                  var76 = var78;
               }
            }

            this.bPq = this.adj;
         }

         var67 = (int)(var3 / 2.0 + var40 / 2 + var16 / 2);
         var70 = var53 + 2;
         db.jP.z(var67 - 2, var70 - 2, 20, 20);
         db.jP.A(var67, var70, 16, 16);
         var34 = db.jP.a(var7.cJ(0), var67, var70, true);
         if (var34 != -1 && this.bPp.jt(var7.ZQ()) && !var7.cJ(1).isEmpty()) {
            db.jP.aWf().L(1, 0, Yj.PICKUP.ordinal());
            this.bPp.gb(true);
            this.bPp = null;
            this.bPq = this.adj;
         }

         var34 = db.jP.C(0, 0, (int)var3, (int)var5);
         if (var34 != -1) {
            db.jP.aWf().L(1, 0, Yj.PICKUP.ordinal());
            if (this.bPp != null) {
               this.bPp.gb(true);
            }

            this.bPp = null;
            this.bPq = this.adj;
         }

         db.jP.aWe();
      } else {
         if (!var12.equals("")) {
            db.jP.jk(null);
         }

         this.bPk.d(0.0, 250L);
         this.bPl.d(0.0, 0L);
      }

      db.iW.s(0.0F, 0.0F, -60.0F);
      if (var9) {
         db.jP.fV(true);
         db.jP.aWg();
      }

      db.iW.s(0.0F, 0.0F, 100.0F);
      db.jP.a("StorageOverlay-Search", (int)(var3 - var11 - 10.0), 10, var11, 10, "Search!", true);
      db.iW.s(0.0F, 0.0F, -100.0F);
      this.bPs = var12;
   }

   private void aWT() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      double var2 = this.aWW();
      double var4 = db.minecraft.UJ() / var2;
      double var6 = db.minecraft.UK() / var2;
      int var8 = var1.storageMenuChestsPerRow.getValue() + 2;
      short var9 = 164;
      byte var10 = 102;
      byte var11 = 9;
      int var12 = (int)this.bPj.getValue();
      byte var13 = 84;
      int var14 = (var9 + var11) * var8 + var11;
      int var15 = 75 * (var1.storageMenuHeight.getValue() + 2);
      int var16 = (int)(var6 / 2.0 - var15 / 2 - var13 / 2);
      ArrayList var17 = new ArrayList();
      UZ var18 = null;
      boolean var19 = false;
      if (!this.bPB) {
         var18 = (UZ)db.minecraft.UP().Zb();
         Vg var20 = db.minecraft.UP().YF().abj();
         var19 = !var20.isEmpty();
         if (this.aWX() && this.bPp != null || this.bPp == null && !this.aWX() || this.bPp != null && !this.aWX() && !this.bPp.jt(var18.ZQ())) {
            var19 = false;
         }

         if (var19) {
            db.jP.fV(false);
         }

         if (db.getInstance().fr().is1_16AndUp()) {
            Vh var21 = db.minecraft.UP().YG();

            for (int var22 = 9; var22 < var21.ZV() - 1; var22++) {
               var17.add(var21.cK(var22));
            }
         } else {
            for (int var36 = var18.ZR(); var36 < var18.ZV(); var36++) {
               var17.add(var18.cK(var36));
            }
         }
      }

      this.bPl.d(var16 + var15 + 2, this.bPl.getValue() == 0.0 ? 0L : 250L);
      int var35 = (int)this.bPl.getValue();
      if (this.bPB && this.bPC.get(0).bPa) {
         db.jP.a("Inventory", (int)(var4 / 2.0 - var9 / 2), var35, this.bPC.get(0).aWH(), true);
      } else {
         db.jP.a("Inventory", (int)(var4 / 2.0 - var9 / 2), var35, var17, true, true);
      }

      db.iW.s(0.0F, 0.0F, 100.0F);
      int var37 = db.jP.cq("Inventory");
      String var38 = db.jP.a("StorageOverlay-Search", (int)(var4 / 2.0 - var9 / 2 + var37 + 10.0), var35 + 2, var9 - 12 - var37, 7, "Search!", false);
      db.iW.s(0.0F, 0.0F, -100.0F);
      if (!var38.equals("")) {
         db.jP.jk(var38);
      }

      if (!var38.equals(this.bPs)) {
         for (aqF var24 : this.aXa()) {
            if (var24 != null) {
               db.jP.jm("menu-" + var24.aWN() + "-" + var24.aWO());
            }
         }
      }

      int var39 = (int)((var10 + var11) * Math.ceil((float)this.bPr / var8) - var15 + var11);
      int var40 = this.bPo;
      if (var40 < -var39) {
         var40 = -var39;
      }

      if (var40 > 0) {
         var40 = 0;
      }

      this.bPj.d(var40, 250L);
      db.jP.z((int)(var4 / 2.0 - var14 / 2), var16, var14, var15);
      db.jP.A((int)(var4 / 2.0 - var14 / 2 + 2.0), var16 + 2, var14 - 4, var15 - 4);
      db.jP.pushState();
      db.jP.w((int)(var4 / 2.0 - var14 / 2 + 2.0), var16 + 2, var14 - 4, var15 - 4);
      int var25 = 0;
      this.bPr = 0;
      db.jP.fZ(false);

      for (aqF var27 : this.aXa()) {
         if (var27 != null && !var27.bPa) {
            if (!var38.equals("")) {
               if (!var27.ju(var38)) {
                  continue;
               }

               var27.gb(true);
            }

            if (!this.bPs.equals("")) {
               var27.gb(true);
            }

            this.bPr++;
            int var28 = (int)(var25 % var8 * (var9 + var11) + var4 / 2.0 - var14 / 2 + var11);
            int var29 = var12 + var11 + var25 / var8 * (var10 + var11) + var16;
            if (var27.aWP()) {
               var27.gb(true);
               var27.aWL().d(var28, 250L);
               var27.aWM().d(var29 - var12, 250L);
            }

            boolean var30 = var27.aWL().zE() || var27.aWM().zE();
            if (var30) {
               var28 = (int)var27.aWL().getValue();
               var29 = (int)var27.aWM().getValue() + var12;
            } else {
               var27.aWL().d(var28, 0L);
               var27.aWM().d(var29 - var12, 0L);
            }

            short var32 = 164;
            int var33 = 38;
            int var31;
            if (!this.bPB && var18 != null && var27.jt(var18.ZQ())) {
               db.jP.fZ(true);
               List var34 = var27.aWK();
               var33 = 18 * var34.size() / 9 + 12;
               db.jP.a(var27.getName(), var28, var29, var34, true, false);
               db.jP.fZ(false);
               var31 = -1;
            } else {
               if (!this.bPB && !var27.aWQ()) {
                  if (db.jP.D(var28 - 2, var29 - 2, var32 + 4, var33 + 4)) {
                     db.jP.jm("menu-" + var27.aWN() + "-" + var27.aWO());
                  }

                  db.jP.c("menu-" + var27.aWN() + "-" + var27.aWO(), var28 - 2, var29 - 2, var32 + 4, var33 + 4);
                  var31 = db.jP.C(var28, var29, var32, var33);
                  db.jP.z(var28, var29, var32, var33);
                  db.jP.a("§fClick to Load!", var28 + var32 / 2, var29 + var33 / 2, true);
               } else {
                  var33 = 18 * var27.aWH().size() / 9 + 12;
                  if (db.jP.D(var28 - 2, var29 - 2, var32 + 4, var33 + 4)) {
                     db.jP.jm("menu-" + var27.aWN() + "-" + var27.aWO());
                  }

                  db.jP.c("menu-" + var27.aWN() + "-" + var27.aWO(), var28 - 2, var29 - 2, var32 + 4, var33 + 4);
                  var31 = db.jP.a(var27.getName(), var28, var29, var27.aWH());
               }

               db.jP.jl("menu-" + var27.aWN() + "-" + var27.aWO());
            }

            if (this.bPp == var27) {
               db.jP.f(var28, var29 + 10, var32 - 2, 2, -256);
               db.jP.f(var28, var29 + 10, 2, var33 - 10, -256);
               db.jP.f(var28 + var32 - 2, var29 + 10, 2, var33 - 10, -256);
               db.jP.f(var28, var29 + var33 - 2, var32 - 2, 2, -256);
            }

            if (var31 != -1 && (this.bPp != null && this.bPp.jt(var18.ZQ()) || this.bPp == null && this.aWX())) {
               this.bPp = var27;
               if (var27.aWN()) {
                  db.minecraft.UP().dP("/enderchest " + var27.aWO());
               } else {
                  db.minecraft.UP().dP("/backpack " + var27.aWO());
               }

               this.bPq = this.adj;
            }

            var25++;
         }
      }

      db.jP.aWe();
      if (var19) {
         db.jP.fV(true);
         db.jP.aWg();
      }

      if (!var38.equals("")) {
         db.jP.jk(null);
      }

      this.bPs = var38;
   }

   private void aWU() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      double var2 = this.aWW();
      double var4 = db.minecraft.UJ() / var2;
      double var6 = db.minecraft.UK() / var2;
      int var8 = (int)(this.bPn.getValue() * var4 / 3.0);
      int var9 = (int)(var4 / 3.0);
      int var10 = var8 - var9;
      db.iW.s(0.0F, 0.0F, 100.0F);
      if (var8 > 0) {
         db.jP.z(var10 - 1, 0, (int)(var4 / 3.0), (int)var6);
         db.jP.A(var10 - 1, 0, (int)(var4 / 3.0 - 2.0), (int)var6);
         db.jP.z(var10 - 1, 0, (int)(var4 / 3.0), 36);
      }

      int var11 = (int)(var8 + 10 - 36.0 * this.bPn.getValue());
      if (this.bPu == null) {
         this.bPu = db.minecraft.UW().j("compass", false);
         this.bPv = db.minecraft.UW().j("barrier", false);
      }

      Vg var12 = this.bPt ? this.bPv : this.bPu;
      db.jP.y(var11, 10, 16, 16);
      db.jP.d(var12, var11, 10);
      if (db.jP.D(var11 - 2, 8, 20, 20)) {
         ArrayList var13 = new ArrayList();
         var13.add(this.bPt ? "Close Options" : "Open Options");
         db.jP.au(var13);
      }

      if (var8 > 0) {
         db.jP.a("Options", var10 + var9 / 2 - 13, 16, true, db.jP.f("Settings", var9 - 56, 20));
         this.bPx = 46;
         if (!this.bPB) {
            if (this.g("Edit Backpacks", var8, var10)) {
               this.bPz = this.adj;
               this.bPy = true;
               if (!this.aWX()) {
                  db.jP.aWf().L(1, 0, Yj.PICKUP.ordinal());
                  this.bPp = null;
               }

               this.bPt = false;
               this.bPn.d(0.0, 250L);
            }

            this.bz(var10, var9);
         }

         this.a("Animations", var1.storageMenuAnimationsEnabled, var8, var10);
         if (this.a("Menu Theme", var1.storageOverlayTheme, bPe, var8, var10)) {
            for (aqF var14 : this.aXa()) {
               if (var14 != null) {
                  db.jP.jm("menu-" + var14.aWN() + "-" + var14.aWO());
               }
            }

            db.jP.a(bPf[var1.storageOverlayTheme.getValue()]);
         }

         if (!this.bPB && this.a("Menu Style", var1.storageMenuStyle, bPb, var8, var10) && var1.storageMenuStyle.getValue() == 1) {
            this.aWV();
         }

         if (this.bPB || var1.storageMenuStyle.getValue() == 1) {
            this.a("Width", var1.storageMenuChestsPerRow, bPc, var8, var10);
            this.a("Height", var1.storageMenuHeight, bPd, var8, var10);
         }

         this.a("Autofocus Input Box", var1.storageOverlayAutofocusInputbox, var8, var10);
         this.a("Locked Slots", var1.storageOverlayLockedSlots, bPg, var8, var10);
         this.a("Gui Scale", var1.storageOverlayScale, bPh, var8, var10);
         db.jP.C(var10, 0, var9, (int)var6);
      }

      if (this.bPt) {
         int var16 = db.jP.C(0, 0, (int)var4, (int)var6);
         if (var16 != -1) {
            this.bPt = false;
            this.bPn.d(0.0, 250L);
         }
      }

      int var17 = (int)(119.0 * this.bPn.getValue()) * 16777216;
      db.jP.f(var8, 0, (int)var4, (int)var6, var17);
      db.iW.s(0.0F, 0.0F, -100.0F);
   }

   private void aWV() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      double var2 = this.aWW();
      double var4 = db.minecraft.UJ() / var2;
      double var6 = db.minecraft.UK() / var2;
      int var8 = var1.storageMenuChestsPerRow.getValue() + 2;
      short var9 = 164;
      byte var10 = 9;
      byte var11 = 84;
      int var12 = (var9 + var10) * var8 + var10;

      while (var12 > var4 * 0.9 && var1.storageMenuChestsPerRow.getValue() > 0) {
         var1.storageMenuChestsPerRow.decrement();
         var8 = var1.storageMenuChestsPerRow.getValue() + 2;
         var12 = (var9 + var10) * var8 + var10;
      }

      for (int var13 = 75 * (var1.storageMenuHeight.getValue() + 2);
         var13 + var11 > var6 * 0.9 && var1.storageMenuHeight.getValue() > 0;
         var13 = 75 * (var1.storageMenuHeight.getValue() + 2)
      ) {
         var1.storageMenuHeight.decrement();
      }
   }

   private void a(String var1, MutableBoolean var2, int var3, int var4) {
      String var5 = var1 + ": ";
      var5 = var5 + (var2.getValue() ? WY.GREEN + "ON" : WY.RED + "OFF");
      int var6 = (int)(db.jP.cq(var5) * 1.6);
      if (db.jP.a(var5, var4 + 10, this.bPx, var3 - 20, 16, 1 + ((var3 - 19) / 2 - var6 / 2)) != -1) {
         var2.setValue(!var2.getValue());
      }

      this.bPx += 26;
   }

   private boolean a(String var1, MutableInt var2, String[] var3, int var4, int var5) {
      String var6 = var1 + ": ";
      if (var2.getValue() >= var3.length) {
         var2.setValue(0);
      }

      var6 = var6 + var3[var2.getValue()];
      int var7 = (int)(db.jP.cq(var6) * 1.6);
      if (db.jP.a(var6, var5 + 10, this.bPx, var4 - 20, 16, 1 + ((var4 - 19) / 2 - var7 / 2)) != -1) {
         var2.setValue(var2.getValue() + 1);
         if (var2.getValue() >= var3.length) {
            var2.setValue(0);
         }

         this.bPx += 26;
         return true;
      } else {
         this.bPx += 26;
         return false;
      }
   }

   private boolean g(String var1, int var2, int var3) {
      int var4 = (int)(db.jP.cq(var1) * 1.6);
      if (db.jP.a(var1, var3 + 10, this.bPx, var2 - 20, 16, 1 + ((var2 - 19) / 2 - var4 / 2)) != -1) {
         this.bPx += 26;
         return true;
      } else {
         this.bPx += 26;
         return false;
      }
   }

   private void bz(int var1, int var2) {
      db.jP.aj(var1, this.bPx, var2 - 3);
      this.bPx += 10;
   }

   private double aWW() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (var1.storageOverlayScale.getValue() != 0) {
         int var2 = var1.storageOverlayScale.getValue();
         return (double)var2 / net.badlion.clientcommon.util.cb.bCT();
      } else {
         return 1.0;
      }
   }

   @Override
   public void a(Wr var1, int var2, int var3, int var4) {
      double var5 = this.aWW();
      db.jP.c("StorageOverlay", (int)(var2 / var5), (int)(var3 / var5), var4);
      super.a(var1, var2, var3, var4);
   }

   @Override
   public void b(Wr var1, int var2, int var3, int var4) {
      double var5 = this.aWW();
      db.jP.d("StorageOverlay", (int)(var2 / var5), (int)(var3 / var5), var4);
      super.b(var1, var2, var3, var4);
   }

   @Override
   public boolean a(Wr var1, int var2, char var3, boolean var4) {
      super.a(var1, var2, var3, var4);
      ais var5 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (var5.storageOverlayAutofocusInputbox.isTrue() && !this.bPt && Character.isAlphabetic(var3)) {
         this.bPA = true;
         db.jP.a("StorageOverlay", var2, var3, var4);
         return true;
      } else if (db.jP.a("StorageOverlay", var2, var3, var4)) {
         return true;
      } else if (this.bPB && (var2 == 1 || var2 == 256) && var4) {
         aqc.bNj.uY();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean C(Class var1) {
      return false;
   }

   @Override
   public boolean aVP() {
      return false;
   }

   @Override
   public void a(Wr var1, int var2) {
      ais var3 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      double var4 = this.aWW();
      double var6 = db.minecraft.UJ() / var4;
      double var8 = db.minecraft.UK() / var4;
      int var10;
      if (var3.storageMenuStyle.getValue() == 0 && !this.bPB) {
         if (this.bPp != null) {
            return;
         }

         short var15 = 164;
         byte var16 = 102;
         byte var17 = 18;
         int var18 = (int)(var6 / (var15 + var17));
         var10 = (int)((var16 + var17) * Math.ceil((float)this.bPr / var18) - var8 + var17);
      } else {
         int var11 = var3.storageMenuChestsPerRow.getValue() + 2;
         byte var12 = 102;
         byte var13 = 9;
         int var14 = 75 * (var3.storageMenuHeight.getValue() + 2);
         var10 = (int)((var12 + var13) * Math.ceil((float)this.bPr / var11) - var14 + var13);
      }

      this.bPo = this.bPo + var2 / net.badlion.clientcommon.util.cb.bCT();
      if (this.bPo < -var10) {
         this.bPo = -var10;
      }

      if (this.bPo > 0) {
         this.bPo = 0;
      }

      this.bPj.d(this.bPo, 250L);
      super.a(var1, var2);
   }

   @Override
   public void uY() {
      db.jP.ji("StorageOverlay");
      db.jP.jj("StorageOverlay");
      if (this.bPB) {
         db.jp.m(() -> {
            if (db.getInstance().fI().p(oG.class)) {
               db.getInstance().fI().r(oG.class).aS(false);
               db.getInstance().fI().r(oG.class).aI(true);
            }
         });
         this.bPB = false;
      }

      this.bPC = null;

      for (aqF var2 : this.aXa()) {
         if (var2 != null) {
            var2.aWI();
         }
      }

      super.uY();
   }

   @Override
   public void aVO() {
      db.jP.jn("StorageOverlay");
      super.aVO();
   }

   private boolean aWX() {
      return "Storage".equals(asA.bbb().orElse(null));
   }

   private boolean aWY() {
      return asA.bbb().map(var0 -> var0.contains(" Backpack ") && var0.contains("(Slot #")).orElse(false);
   }

   private boolean aWZ() {
      return asA.bbb().map(var0 -> var0.startsWith("Ender Chest (")).orElse(false);
   }

   private List<aqF> aXa() {
      if (this.bPB && this.bPC != null) {
         return this.bPC;
      } else {
         UP var1 = db.minecraft.UP();
         if (var1 == null) {
            return Collections.emptyList();
         } else {
            if (!bPi) {
               this.aXb();
            }

            Object var2 = ais.bhq.aFe().storageGuiInventories.get(var1.WI() + " - " + this.blJ);
            if (var2 == null) {
               var2 = new ArrayList();

               for (int var3 = 0; var3 < 9; var3++) {
                  var2.add(null);
               }

               for (int var4 = 0; var4 < 18; var4++) {
                  var2.add(null);
               }

               ais.bhq.aFe().storageGuiInventories.put(var1.WI() + " - " + this.blJ, (List<aqF>)var2);
            }

            return (List<aqF>)var2;
         }
      }
   }

   public void a(List<aIR.l> var1, aIR.l var2, aIR.l var3) {
      if (db.getInstance().fI().p(oG.class)) {
         db.getInstance().fI().r(oG.class).aS(true);
         db.getInstance().fI().r(oG.class).aI(false);
      }

      int var4 = 0;
      this.bPC = new ArrayList<>();
      if (var2 != null && var2.bzC() != null && var2.bzC().ej("i")) {
         VO var5 = var2.bzC().n("i", 10);
         byte var6 = 36;
         aqF var7 = new aqF(0, false);
         var7.setName("Inventory");
         var7.av(this.a(var5, var6, 0));
         var7.bPa = true;
         this.bPC.add(var7);
      }

      if (var3 != null && var3.bzC() != null && var3.bzC().ej("i")) {
         VO var10 = var3.bzC().n("i", 10);
         byte var12 = 45;
         int var14 = var10.adA() / 45;

         for (int var8 = 0; var8 < var14; var8++) {
            aqF var9 = new aqF(var8 + 1, true);
            var9.setName("Ender Chest (" + (var8 + 1) + "/" + var14 + ")");
            var9.av(this.a(var10, var12, var8 * var12));
            this.bPC.add(var9);
         }
      }

      for (aIR.l var13 : var1) {
         VO var15 = null;
         int var16 = 45;
         if (var13 != null && var13.bzC() != null && var13.bzC().ej("i")) {
            var15 = var13.bzC().n("i", 10);
            if (var15.adA() > var16) {
               var16 = var15.adA();
            } else {
               var16 = Math.min(var16, var15.adA());
            }
         }

         aqF var17 = new aqF(var4++, false);
         var17.setName("Backpack #" + var4);
         var17.av(this.a(var15, var16, 0));
         this.bPC.add(var17);
      }

      db.jp.m(() -> this.bPB = true);
   }

   private List<Vg> a(VO var1, int var2, int var3) {
      ArrayList var4 = new ArrayList();

      for (int var5 = var3; var5 < var2 + var3; var5++) {
         Vg var6 = null;
         if (var1 != null && var5 < var1.adA()) {
            VN var7 = var1.cY(var5);
            var6 = oG.a(var7);
         }

         if (var6 != null && !var6.isEmpty()) {
            var4.add(var6);
         } else {
            var4.add(Vm.aLl);
         }
      }

      return var4;
   }

   private void aXb() {
      bPi = true;
      ais.bhb.a(var1 -> {
         if (var1 != null && var1.containsKey(amQ.BACKPACK) && var1.containsKey(amQ.BACKPACK_ICONS) && var1.containsKey(amQ.ENDERCHEST)) {
            db.jp.b(() -> {
               aIR.t var2 = var1.get(amQ.BACKPACK);
               aIR.t var3 = var1.get(amQ.BACKPACK_ICONS);
               aIR.t var4 = var1.get(amQ.ENDERCHEST);
               if (var2 != null && var3 != null && var4 != null && !var4.inventories.isEmpty()) {
                  for (Entry var6 : var2.inventories.entrySet()) {
                     int var7 = (Integer)var6.getKey();
                     aIR.l var8 = (aIR.l)var6.getValue();
                     String var9 = "Backpack (Slot #" + (var7 + 1) + ")";
                     aIR.l var10 = var3.inventories.get(var7);
                     if (var10 != null && var10.bzC() != null && var10.bzC().ej("i")) {
                        VO var11 = var10.bzC().n("i", 10);
                        if (var11.adA() == 1) {
                           VN var12 = var11.cY(0);
                           if (var12.ej("tag") && var12.en("tag").ej("display")) {
                              String var13 = WY.getTextWithoutFormattingCodes(var12.en("tag").en("display").getString("Name"));
                              var9 = var13 + " (Slot #" + (var7 + 1) + ")";
                           }
                        }
                     }

                     if (var8.bzC().ej("i")) {
                        VO var25 = var8.bzC().n("i", 10);
                        ArrayList var28 = new ArrayList();

                        for (int var29 = 0; var29 < Math.min(var25.adA(), 45); var29++) {
                           VN var14 = var25.cY(var29);
                           Vg var15 = oG.a(var14);
                           var28.add(var15);
                        }

                        aqF var30 = this.aXa().get(var7 + 9);
                        if (var30 == null) {
                           var30 = new aqF(var7 + 1, false);
                           this.aXa().set(var7 + 9, var30);
                        }

                        var30.setName(var9);
                        var30.av(var28);
                     }
                  }

                  aIR.l var16 = var4.inventories.get(0);
                  if (var16.bzC().ej("i")) {
                     VO var17 = var16.bzC().n("i", 10);
                     ArrayList var18 = new ArrayList();

                     for (int var19 = 0; var19 < var17.adA(); var19++) {
                        VN var21 = var17.cY(var19);
                        Vg var23 = oG.a(var21);
                        var18.add(var23);
                     }

                     int var20 = (int)Math.ceil(var18.size() / 45.0);

                     for (int var22 = 0; var22 < var20; var22++) {
                        ArrayList var24 = new ArrayList();

                        for (int var26 = 0; var26 < Math.min(45, var18.size() - var22 * 45); var26++) {
                           var24.add(var18.get(var26 + var22 * 45));
                        }

                        aqF var27 = this.aXa().get(var22);
                        if (var27 == null) {
                           var27 = new aqF(var22 + 1, true);
                           this.aXa().set(var22, var27);
                        }

                        var27.setName("Ender Chest (" + (var22 + 1) + "/" + var20 + ")");
                        var27.av(var24);
                     }
                  }
               } else {
                  LOGGER.debug("Found no storage inventory data for player!");
               }
            }, 0L);
         }
      }, amQ.BACKPACK, amQ.BACKPACK_ICONS, amQ.ENDERCHEST);
   }

   public void gR(String var1) {
      this.blJ = var1;
      bPi = false;
   }
}
