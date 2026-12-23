package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableInt;

public class api {
   public static final int bFk = 25;
   private static final int bFl = 9;
   private static final int bFm = 3;
   private static final int bFn = 6;
   private List<MutableInt> XI = new ArrayList<>();
   private int bFo = 0;

   public boolean apN() {
      if (!ais.bhA.isEnabled()) {
         return false;
      } else {
         List var1 = ais.bhA.aSB();
         if (var1 == null) {
            return false;
         } else {
            abF var2 = db.getInstance().getWrapper().getActiveModProfile().getPlayerList();
            int var3 = 0;

            for (apf var5 : var1) {
               var3 = Math.max(var3, var5.aSy().size());
            }

            int var36 = 0;

            for (apf var6 : var1) {
               var36 += var6.getMaxWidth() + 6;
            }

            var36 -= 6;
            int var39 = var3 * 9;
            Wo var40 = db.minecraft.UT().afv();
            ArrayList var7 = null;
            if (!var2.arL()) {
               Xl var8 = var40.afA();
               if (var8 != null) {
                  var7 = new ArrayList<>(Arrays.asList(var8.ajq().split("\n")));
                  Iterator var9 = var7.iterator();

                  while (var9.hasNext()) {
                     String var10 = (String)var9.next();
                     if (!var10.contains("HYPIXEL.NET")) {
                        var9.remove();
                     }
                  }

                  var39 += var7.size() * 9 + 3;
               }
            }

            ArrayList var41 = null;
            if (!var2.arM()) {
               Xl var42 = var40.afB();
               if (var42 != null) {
                  var41 = new ArrayList<>(Arrays.asList(var42.ajq().split("\n")));
                  Iterator var44 = var41.iterator();

                  while (var44.hasNext()) {
                     String var11 = (String)var44.next();
                     if (!var11.contains("HYPIXEL.NET")) {
                        var44.remove();
                     }
                  }

                  var39 += var41.size() * 9 + 3;
               }
            }

            net.badlion.clientcommon.util.cb var43 = new net.badlion.clientcommon.util.cb();
            int var45 = var43.bCO() / 2;
            if (var2.arI() != abF.a.AUTO) {
               var45 = (int)(db.minecraft.UH() / var2.arI().getScaleFactor() / 2.0F);
               float var46 = 1.0F / net.badlion.clientcommon.util.cb.bCT() * var2.arI().getScaleFactor();
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScalef(var46, var46, 1.0F);
            }

            this.bFo = 0;
            int var47 = var45 - var36 / 2;
            byte var12 = 10;
            db.iY.f(var47 - 6, var12 - 3, var45 + var36 / 2 + 6, 10 + var39 + 3, var2.arB());
            byte var13 = var12;
            if (var7 != null) {
               for (String var15 : var7) {
                  this.a(var15, var47 + var36 / 2.0F - this.iC(var15) / 2.0F, var13, var2.arV());
                  var13 += 9;
               }

               var13 += 3;
            }

            apg var48 = null;
            if (var2.arH()) {
               label226:
               for (apf var16 : var1) {
                  for (apg var18 : var16.aSy()) {
                     if (var18.aSA() == apk.PLAYER) {
                        aph.a var19 = aph.iB(WY.getTextWithoutFormattingCodes(var18.getText()));
                        if (var19 != null && var19.getPlayerName() != null) {
                           VH var20 = db.minecraft.UY().eb(var19.getPlayerName());
                           if (var20 != null && var20.getId().equals(db.minecraft.UP().WI())) {
                              var48 = var18;
                              break label226;
                           }
                        }
                     }
                  }
               }
            }

            int var50 = var47;

            for (apf var53 : var1) {
               List var55 = var53.aSy();
               if (var48 != null) {
                  var55.remove(var48);
               }

               if (var48 != null && var1.indexOf(var53) == 0) {
                  int var57 = 0;
                  int var59 = 0;

                  for (apg var22 : var55) {
                     if (var22.aSA() == apk.PLAYER) {
                        var59 = var57;
                        break;
                     }

                     var57++;
                  }

                  var55.add(var59, var48);
               }

               byte var58 = var13;
               int var60 = var53.getMaxWidth();
               db.iY.f(var50 - 3 + 1, var13 - 3 + 1, var50 + var60 + 3 - 2, var13 + var53.aSy().size() * 9 + 3 - 2, var2.arF());

               for (apg var62 : var55) {
                  int var23 = var50;
                  int var24 = 0;
                  if (var62.aSA() == apk.PLAYER) {
                     aph.a var25 = aph.iB(WY.getTextWithoutFormattingCodes(var62.getText()));
                     if (var25 != null && var25.getPlayerName() != null) {
                        VH var26 = db.minecraft.UY().eb(var25.getPlayerName());
                        abF.b var27 = var2.arR() ? var2.arS() : null;
                        if (var27 == abF.b.BEFORE_HEAD_COMPACT && var26 == null) {
                           var27 = null;
                        }

                        if (var27 != null && var27 != abF.b.BEFORE_PING) {
                           var24 += var2.arN() ? 9 : 10;
                        }

                        if (var26 != null) {
                           UP var28 = db.minecraft.kA().q(var26.getId());
                           if (var2.arY() && var26.getId().equals(db.minecraft.UP().WI())) {
                              db.iY.f(var50 - 3 + 1, var58, var50 + var60 + 3 - 2, var58 + 9 - 1, var2.arZ());
                           }

                           if (var27 != null) {
                              int var29 = var50 + 8;
                              if (!var2.arN() && var27 != abF.b.BEFORE_PING) {
                                 var29 += 2;
                              }

                              switch (var27) {
                                 case BEFORE_HEAD:
                                    db.getInstance().eY().a(var26, var29 - var24, var58);
                                    break;
                                 case BEFORE_HEAD_COMPACT:
                                    if (!db.getInstance().eY().a(var26, var29 - var24, var58)) {
                                       var24 = 0;
                                    }
                                    break;
                                 case BEFORE_PING:
                                    db.getInstance().eY().a(var26, var29 + var60 - 16, var58);
                              }
                           }

                           if (!var2.arN()) {
                              db.minecraft.UM().q(var26.acZ());
                              db.iW.adT();
                              db.iW.adZ();
                              db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                              db.iY.b(var50 + var24, var58, 8.0F, 8.0F, 8, 8, 8, 8, 64.0F, 64.0F);
                              if (var28 != null && var28.a(UU.HAT)) {
                                 db.iY.b(var50 + var24, var58, 40.0F, 8.0F, 8, 8, 8, 8, 64.0F, 64.0F);
                              }
                           }
                        }

                        if (!var2.arN()) {
                           var50 += 10;
                        }
                     }
                  }

                  if (var62.aSA() == apk.TITLE) {
                     this.a(var62.getText(), (int)(var50 + var60 / 2.0F - var62.getWidth() / 2.0F), var58, var2.arT());
                  } else {
                     String var63 = var62.getText();
                     boolean var64 = var63.contains("|");
                     ais var65 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                     if (var64 && var65.isEnabled() && var65.compactTabList.booleanValue() && var65.fancyFont.booleanValue()) {
                        String[] var66 = var63.split(" ");
                        String var67 = "";
                        float var30 = var50 + var24 + 2;

                        for (String var34 : var66) {
                           boolean var35 = var34.contains("|");
                           if (var35) {
                              this.a(var34, var30, var58 + 2.5F, var2.arT(), true);
                              var30 = (float)(var30 + db.minecraft.UO().cq(var34) * 1.1);
                           } else {
                              this.a(var34, var30, var58, var2.arT());
                              var30 = (float)(var30 + db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var67) * 4.5);
                           }

                           var67 = var67 + var34 + " ";
                        }
                     } else {
                        this.a(var62.getText(), var50 + var24, var58, var2.arT());
                     }
                  }

                  var58 += 9;
                  var50 = var23;
               }

               var50 += var60 + 6;
            }

            if (var41 != null) {
               int var52 = var12 + var39 - var41.size() * 9;

               for (String var56 : var41) {
                  this.a(var56, var47 + var36 / 2.0F - this.iC(var56) / 2.0F, var52, var2.arV());
                  var52 += 9;
               }
            }

            if (var2.isEnabled() && var2.arD().isEnabled()) {
               db.iY.e(var47 - 6, var12 - 3, var45 + var36 / 2 + 6, 10 + var39 + 3, var2.arE().floatValue(), var2.arD());
            }

            if (var2.arI() != abF.a.AUTO) {
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }

            return true;
         }
      }
   }

   private void a(String var1, float var2, float var3, boolean var4) {
      this.a(var1, var2, var3, var4, false);
   }

   private void a(String var1, float var2, float var3, boolean var4, boolean var5) {
      abF var6 = db.getInstance().getWrapper().getActiveModProfile().getPlayerList();
      ais var7 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      boolean var8 = !var5 && (var6.arJ() || var7.fancyFont.booleanValue() && var7.compactTabList.booleanValue());
      if (var8) {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslatef(var2, var3, 0.0F);
         net.badlion.clientcommon.util.aF.glScalef(0.25F, 0.25F, 1.0F);
         db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0F, 0.0F, 32.0F, var1, 255, 255, 255, 255, var4);
         net.badlion.clientcommon.util.aF.glPopMatrix();
      } else {
         boolean var9 = db.minecraft.UO().ace();
         boolean var10 = var6.arK();
         db.minecraft.UO().dF(var10);

         try {
            if (db.jn.Mm()) {
               MutableInt var11;
               if (this.bFo >= this.XI.size()) {
                  var11 = new MutableInt(-1);
                  this.XI.add(var11);
               } else {
                  var11 = this.XI.get(this.bFo);
               }

               db.jn
                  .a(
                     var10 ? net.badlion.clientcommon.util.bk.b.POST_HUD_VANILLA : net.badlion.clientcommon.util.bk.b.POST_HUD,
                     var11,
                     var1,
                     (int)var2,
                     (int)var3,
                     -1,
                     var4
                  );
            } else {
               db.minecraft.UO().c(var1, var2, var3, -1, var4);
            }
         } finally {
            db.minecraft.UO().dF(var9);
         }
      }

      this.bFo++;
   }

   public float iC(String var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arJ()) {
         return db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0F, var1) * 0.25F;
      } else {
         boolean var2 = db.minecraft.UO().ace();
         boolean var3 = db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arK();
         db.minecraft.UO().dF(var3);

         float var4;
         try {
            var4 = db.minecraft.UO().cq(var1);
         } finally {
            db.minecraft.UO().dF(var2);
         }

         return var4;
      }
   }

   public static String iD(String var0) {
      return WP.ey(var0).replaceAll("[^a-zA-Z\\d_]+", "");
   }
}
