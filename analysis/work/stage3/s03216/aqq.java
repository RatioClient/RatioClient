package net.badlion.a;
import mc.*;

import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;

public class aqq extends aqh {
   private final Set<Vk> bOo = Sets.newHashSet();
   private boolean bOp = false;
   private int bOq = 0;
   private int bOr = 0;
   private boolean bOs = false;
   private Vg bOt = null;
   private Vk bOu = null;
   private long hu = 0L;

   public aqq(aqg var1) {
      super(var1);
   }

   @Override
   public void end() {
      if (this.bOs) {
         if (this.bOp && this.bOo.size() > 1) {
            this.bNS.aWf().L(-999, (this.bOr & 3) << 2, 5);
            UZ var1 = (UZ)db.minecraft.UP().Zb();

            for (Vk var3 : this.bOo) {
               int var4 = var3.kX();
               if (db.getInstance().fr().is1_16AndUp() && var3 != var1.cK(var3.abs())) {
                  var4 = var3.abs() + var1.ZR() - 9;
                  if (var3.abs() < 9) {
                     var4 = var3.abs() + var1.ZR() + 27;
                  }
               }

               this.bNS.aWf().L(var4, 1 | (this.bOr & 3) << 2, 5);
            }

            this.bNS.aWf().L(-999, 2 | (this.bOr & 3) << 2, 5);
         }

         if (!this.aWr().mT()) {
            this.bOs = false;
         }

         this.bOp = false;
         this.bOo.clear();
      }
   }

   public int a(String var1, int var2, int var3, List<Vg> var4) {
      return this.a(var1, var2, var3, var4, false);
   }

   public int a(String var1, int var2, int var3, List<Vg> var4, boolean var5) {
      short var6 = 164;
      int var7 = 18 * var4.size() / 9 + 2;
      byte var8 = 0;
      if (var1 != null) {
         var7 += 10;
         var8 = 10;
      }

      if (this.aWj().G(var2, var3, var6, var7)) {
         return -1;
      } else {
         int var9 = !var5 ? this.bNS.C(var2, var3, var6, var7) : -1;
         this.bNS.z(var2, var3, var6, var7);
         if (var1 != null) {
            this.bNS.b(WY.DARK_GRAY + var1, var2 + 2, var3 + 2, false);
         }

         for (int var10 = 0; var10 < (int)Math.ceil(var4.size() / 9.0); var10++) {
            for (int var11 = 0; var11 < 9; var11++) {
               int var12 = var11 + var10 * 9;
               if (var12 < var4.size()) {
                  Vg var13 = (Vg)var4.get(var12);
                  int var14 = var2 + 2 + var11 * 18;
                  int var15 = var3 + 2 + var10 * 18 + var8;
                  if (this.aWd().bNY) {
                     this.bNS.A(var14, var15, 16, 16);
                  }

                  this.bNS.a(var13, var14, var15, true);
               }
            }
         }

         return var9;
      }
   }

   public void a(String var1, int var2, int var3, List<Vk> var4, boolean var5, boolean var6) {
      short var7 = 164;
      int var8 = 18 * var4.size() / 9 + 2;
      byte var9 = 0;
      if (var1 != null) {
         var8 += 10;
         var9 = 10;
      }

      if (!this.aWj().G(var2, var3, var7, var8)) {
         if (this.aWd().bNY) {
            this.bNS.z(var2, var3, var7, var8);
            if (var1 != null) {
               this.bNS.b(WY.DARK_GRAY + var1, var2 + 2, var3 + 2, false);
            }
         }

         if (var5 && var6) {
            ais.bhk.fn(-1);
            if (!ais.bhk.aEZ()) {
               ais.bhk.a(null);
            }
         }

         for (int var10 = 0; var10 < (int)Math.ceil(var4.size() / 9.0); var10++) {
            for (int var11 = 0; var11 < 9; var11++) {
               int var12 = var11 + var10 * 9;
               if (var12 < var4.size()) {
                  Vk var13 = (Vk)var4.get(var12);
                  Vg var14 = var13.la();
                  int var15 = var2 + 2 + var11 * 18;
                  int var16 = var3 + 2 + var10 * 18 + var9;
                  if (this.aWd().bNY) {
                     this.bNS.A(var15, var16, 16, 16);
                  }

                  String var17 = null;
                  if (var5) {
                     Vg var18 = db.minecraft.UP().YF().abj();
                     if (this.bOp && this.bOo.size() > 1 && this.bOo.contains(var13) && !var18.isEmpty()) {
                        if (this.bOo.size() == 1) {
                           return;
                        }

                        if (this.a(var13, var18, false)) {
                           var14 = var18.aaL();
                           this.a(this.bOr, var14, var13.la().getStackSize());
                           if (var14.getStackSize() > var14.getMaxStackSize()) {
                              var17 = WY.YELLOW + "" + var14.getMaxStackSize();
                              var14.cQ(var14.getMaxStackSize());
                           }

                           if (var14.getStackSize() > var13.n(var14)) {
                              var17 = WY.YELLOW + "" + var13.n(var14);
                              var14.cQ(var13.n(var14));
                           }
                        } else {
                           this.bOo.remove(var13);
                           this.aWx();
                        }
                     }
                  }

                  int var26 = this.bNS.a(var14, var15, var16, true);
                  if (var17 != null) {
                     int var19 = var2 + 17 - this.bNS.cq(var17);
                     int var20 = var3 + 9;
                     db.iW.s(0.0F, 0.0F, 60.0F);
                     this.bNS.b(var17, var19, var20, true);
                     db.iW.s(0.0F, 0.0F, -60.0F);
                  }

                  if (var5) {
                     if (this.bNS.D(var15, var16, 16, 16) && this.aWr().mT()) {
                        Vg var27 = db.minecraft.UP().YF().abj();
                        if (!this.bOp && !var27.isEmpty()) {
                           this.bOp = true;
                           this.bOo.clear();
                           if (db.minecraft.cG(0)) {
                              this.bOr = 0;
                           } else if (db.minecraft.cG(1)) {
                              this.bOr = 1;
                           }
                        }

                        if (this.bOp && var27.getStackSize() > this.bOo.size() && this.a(var13, var27, false)) {
                           this.bOo.add(var13);
                           this.aWx();
                        }
                     }

                     if (this.bOp && this.bOo.contains(var13)) {
                        this.bNS.f(var15, var16, 16, 16, -2130706434);
                     }
                  }

                  if (var5 && var6) {
                     ais var28 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                     int var30 = var13.abs();
                     if (var30 <= 8) {
                        var30 += 36;
                     }

                     if (var28.aDA().contains(var30) && var28.aCE()) {
                        db.iW.color(1.0F, 1.0F, 1.0F, 0.5F);
                        db.iW.adZ();
                        db.minecraft.UM().q(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r.blm);
                        db.iY.c(var15, var16, 0.0F, 0.0F, 16, 16, 16.0F, 16.0F);
                        db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                        db.iW.aea();
                     }

                     if (this.bNS.D(var15, var16, 16, 16)) {
                        ais.bhk.fn(var30);
                     }
                  }

                  if (var5 && this.bNS.aWf().afN() && this.bNS.D(var15, var16, 16, 16)) {
                     this.bNS.aWf().setHoveredSlot(var13.kX());
                  }

                  if (var5 && var26 != -1 && this.bNS.aWf().afN() && (!this.bOp || this.bOo.size() <= 1)) {
                     int var29 = var13.kX();
                     if (db.getInstance().fr().is1_16AndUp() && var6) {
                        UZ var31 = (UZ)db.minecraft.UP().Zb();
                        var29 = var12 + var31.ZR();
                     }

                     if (this.bOu == var13 && System.currentTimeMillis() - this.hu < 250L) {
                        if (this.aWs().isShiftDown()) {
                           if (var13.abt() != null && this.bOt != null && !this.bOt.isEmpty()) {
                              for (int var33 = 0; var33 < (int)Math.ceil(var4.size() / 9.0); var33++) {
                                 for (int var34 = 0; var34 < 9; var34++) {
                                    int var22 = var34 + var33 * 9;
                                    if (var22 < var4.size()) {
                                       Vk var23 = (Vk)var4.get(var22);
                                       int var24 = var23.kX();
                                       if (db.getInstance().fr().is1_16AndUp() && var6) {
                                          UZ var25 = (UZ)db.minecraft.UP().Zb();
                                          var24 = var22 + var25.ZR();
                                       }

                                       if (var23.abu() && this.a(var23, this.bOt, true)) {
                                          this.bNS.aWf().L(var24, var26, Yj.QUICK_MOVE.ordinal());
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           this.bNS.aWf().L(var29, var26, Yj.PICKUP_ALL.ordinal());
                        }

                        this.hu = 0L;
                     } else {
                        int var32 = Yj.PICKUP.ordinal();
                        if (db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT)) {
                           var32 = Yj.QUICK_MOVE.ordinal();
                        }

                        Vg var21 = db.minecraft.UP().YF().abj();
                        if (!var21.isEmpty()) {
                           this.bOt = var13.la().aaL();
                           this.bOu = var13;
                        }

                        this.bNS.aWf().L(var29, var26, var32);
                        this.hu = System.currentTimeMillis();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean a(Vk var1, Vg var2, boolean var3) {
      boolean var4 = var1 == null || !var1.abu();
      if (var1 != null && var1.abu() && var2 != null && var2.l(var1.la()) && this.a(var1.la(), var2)) {
         var4 |= var1.la().getStackSize() + (var3 ? 0 : var2.getStackSize()) <= var2.getMaxStackSize();
      }

      return var4;
   }

   private boolean a(Vg var1, Vg var2) {
      return var1 == null && var2 == null
         || var1 != null && var2 != null && (var1.aaN() != null || var2.aaN() == null) && (var1.aaN() == null || var1.aaN().equals(var2.aaN()));
   }

   private void aWx() {
      Vg var1 = db.minecraft.UP().YF().abj();
      if (!var1.isEmpty() && this.bOp) {
         this.bOq = var1.getStackSize();

         for (Vk var3 : this.bOo) {
            Vg var4 = var1.aaL();
            int var5 = var3.la().getStackSize();
            this.a(this.bOr, var4, var5);
            if (var4.getStackSize() > var4.getMaxStackSize()) {
               var4.cQ(var4.getMaxStackSize());
            }

            if (var4.getStackSize() > var3.n(var4)) {
               var4.cQ(var3.n(var4));
            }

            this.bOq = this.bOq - (var4.getStackSize() - var5);
         }
      }
   }

   private void a(int var1, Vg var2, int var3) {
      switch (var1) {
         case 0:
            var2.cQ(XG.cx((float)var2.getStackSize() / this.bOo.size()));
            break;
         case 1:
            var2.cQ(1);
      }

      var2.cQ(var2.getStackSize() + var3);
   }

   public int aWy() {
      return this.bOp && this.bOo.size() > 1 ? this.bOq : -1;
   }

   public boolean aWz() {
      return this.bOp;
   }

   public void ga(boolean var1) {
      this.bOs = var1;
   }
}
