package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class oL extends yM {
   private static final Logger LOGGER = LogManager.getLogger(oL.class);
   private final List<Ab<?>> Jj = new ArrayList<>();
   private final Ab<?> Jk;
   private final Ab<Ab<?>> Jl = new Ab<>();
   private final Ab<Ab<?>> Jm = new Ab<>();
   private final AtomicInteger Jn = new AtomicInteger();
   private final AtomicInteger Jo = new AtomicInteger();
   private final List<Im> Jp = new ArrayList<>();

   public oL() {
      this.aM(true);
      String var1 = WY.GRAY + "" + WY.BOLD + LC.b("Storage") + WY.RESET;
      String var2 = WY.DARK_PURPLE + "" + WY.BOLD + LC.b("Ender Chest") + WY.RESET;
      String var3 = WY.YELLOW + "" + WY.BOLD + LC.b("Backpack") + WY.RESET;
      String var4 = WY.GRAY + "" + WY.BOLD + LC.b("Inventory") + WY.RESET;
      String var5 = WY.GRAY + "" + WY.BOLD + LC.b("Other") + WY.RESET;
      oM var6 = new oM(this);
      Ab var7 = (Ab)((Ab)new Ab().bT("skyblock-pages-menu-root"))
         .d(
            new zu[]{
               this.Jk = new Ab<Ab<?>>().bT("skyblock-pages-menu-row-1"),
               ((Ab)new Ab().bT("skyblock-pages-menu-row-2"))
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("skyblock-pages-menu-row-2-column"))
                           .d(
                              new zu[]{
                                 ((Ah)new Ah(var1).bT("skyblock-pages-menu-row-column-title"))
                                    .d(new zu[]{((AC)new AC(gP.vs).f(new oN(this))).bT("skyblock-pages-menu-row-column-button")}),
                                 new Ah(var2).bT("skyblock-pages-menu-row-column-title-small"),
                                 this.Jl.bT("skyblock-pages-menu-row-2-column-container-small"),
                                 new Ah(var3).bT("skyblock-pages-menu-row-column-title-small"),
                                 this.Jm.bT("skyblock-pages-menu-row-2-column-container-normal")
                              }
                           ),
                        ((Ab)new Ab().bT("skyblock-pages-menu-row-2-column"))
                           .d(
                              new zu[]{
                                 new Ah(var4).bT("skyblock-pages-menu-row-column-title"),
                                 ((Ab)new Ab().bT("skyblock-pages-menu-row-2-column-container")).l(this.tG())
                              }
                           ),
                        ((Ab)new Ab().bT("skyblock-pages-menu-row-2-column"))
                           .d(
                              new zu[]{
                                 new Ah(var5).bT("skyblock-pages-menu-row-column-title"),
                                 ((Ab)new Ab().bT("skyblock-pages-menu-row-2-column-container")).d(new zu[]{new EN(var6).bT("skyblock-pages-menu-search")})
                              }
                           )
                     }
                  )
            }
         );
      ais.bhb.a(new oO(this), amQ.BACKPACK, amQ.ENDERCHEST, amQ.BACKPACK_ICONS);
      this.p(var7);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private static boolean a(aIR.l var0) {
      return var0.bzC().ej("i");
   }

   private List<zt> a(amQ var1, List<Vg> var2) {
      boolean var3 = var1 == amQ.ENDERCHEST;
      int var4 = var3 ? 9 : 18;
      int var5 = var3 ? this.Jn.get() : this.Jo.get();
      ArrayList var6 = new ArrayList(var4);
      boolean var7 = db.getInstance().fr().is1_14AndUp();
      Vg var8 = db.minecraft.UW().a(var7 ? UX.PURPLE_STAINED_GLASS_PANE : UX.STAINED_GLASS_PANE, 1, 10);
      Vg var9 = db.minecraft.UW().a(var7 ? UX.RED_STAINED_GLASS_PANE : UX.STAINED_GLASS_PANE, 1, 14);
      boolean var10 = var1 == amQ.BACKPACK && var2.size() > 0 && var2.size() <= var5;

      for (int var11 = 0; var11 < var4; var11++) {
         if (var11 < var5) {
            Object var12 = new zI(var8);
            if (var10) {
               var12 = new Im((Vg)var2.get(var11), "skyblock-pages-player-inventory-item");
            }

            var6.add(
               new zt()
                  .bT("skyblock-pages-inventory-item-container-" + (var3 ? "echest" : "backpack"))
                  .d(new zu[]{((zu)var12).bT("skyblock-pages-player-inventory-item")})
            );
         } else {
            var6.add(
               new zt()
                  .bT("skyblock-pages-inventory-item-container-" + (var3 ? "echest" : "backpack"))
                  .d(new zu[]{new zI(var9).bT("skyblock-pages-player-inventory-item")})
            );
         }
      }

      return var6;
   }

   private List<zt> tG() {
      Vi var1 = db.minecraft.UP().YF();
      List var2 = var1.getContents();
      ArrayList var3 = new ArrayList(var2.size());

      for (int var4 = 9; var4 < var2.size(); var4++) {
         Im var5 = new Im((Vg)var2.get(var4), "skyblock-pages-player-inventory-item").bT("skyblock-pages-player-inventory-item");
         this.Jp.add(var5);
         var3.add(new zt().bT("skyblock-pages-inventory-item-container").d(new zu[]{var5}));
      }

      for (int var6 = 0; var6 < 9; var6++) {
         Im var7 = new Im((Vg)var2.get(var6), "skyblock-pages-player-inventory-item").bT("skyblock-pages-player-inventory-item");
         this.Jp.add(var7);
         var3.add(new zt().bT("skyblock-pages-inventory-item-container").d(new zu[]{var7}));
      }

      return var3;
   }

   private List<Vg> f(Map<amQ, aIR.t> var1) {
      aIR.t var2 = (aIR.t)var1.get(amQ.BACKPACK_ICONS);
      if (var2 == null) {
         return Collections.emptyList();
      } else {
         int var3 = var2.inventories.size();
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < var3; var5++) {
            aIR.l var6 = var2.inventories.get(var5);
            if (var6 != null && a(var6)) {
               VO var7 = var6.bzC().n("i", 10);

               for (int var8 = 0; var8 < var7.adA(); var8++) {
                  VN var9 = var7.cY(var8);
                  Vg var10 = oG.a(var9);
                  var4.add(var10);
               }
            }
         }

         return var4;
      }
   }

   private List<oL.b> a(Map<amQ, aIR.t> var1, amQ var2) {
      aIR.t var3 = (aIR.t)var1.get(var2);
      if (var3 == null) {
         return Collections.emptyList();
      } else {
         int var4 = var3.inventories.size();
         if (var2 == amQ.BACKPACK) {
            this.Jo.set(var4);
         }

         int var5 = 45;
         ArrayList var6 = new ArrayList();

         for (int var7 = 0; var7 < var4; var7++) {
            aIR.l var8 = var3.inventories.get(var7);
            if (var8 != null && a(var8)) {
               VO var9 = var8.bzC().n("i", 10);
               var5 = var9.adA();
               oL.a var10 = null;
               int var11 = var2 == amQ.BACKPACK ? var7 : 0;

               for (int var12 = 0; var12 < var9.adA(); var12++) {
                  if (var2 == amQ.ENDERCHEST && var12 % 45 == 0 || var2 == amQ.BACKPACK && var12 % var9.adA() == 0) {
                     String var13 = WY.GRAY + "" + WY.BOLD + LC.b("{0} Page {1}", var2.getName(), var11 + 1) + WY.RESET;
                     var10 = new oL.a(var13, var2);
                     var6.add(new oL.b(var11 + 1, var10));
                     var11++;
                  }

                  VN var15 = var9.cY(var12);
                  Vg var14 = oG.a(var15);
                  if (var10 != null) {
                     var10.Jw.add(var14);
                  }
               }
            }
         }

         if (var2 == amQ.ENDERCHEST) {
            this.Jn.set(var5 / 45);
         }

         return var6;
      }
   }

   public void j(List<oL.b> var1) {
      for (oL.b var3 : var1) {
         ArrayList var4 = new ArrayList();
         oL.a var5 = var3.Jx;

         for (Vg var7 : var5.Jw) {
            Im var8 = new Im(var7, "skyblock-pages-inventory-item").bT("skyblock-pages-inventory-item");
            this.Jp.add(var8);
            var4.add(new zt().bT("skyblock-pages-inventory-item-container-pages").d(new zu[]{var8}));
         }

         this.Jj
            .add(
               new Ab<Ab<Ab<?>>>()
                  .bT("skyblock-pages-menu-row-1-column")
                  .d(
                     new zu[]{
                        ((Ah)new Ah(var5.title).bT("skyblock-pages-menu-row-column-title"))
                           .d(new zu[]{var5.Jv == amQ.ENDERCHEST ? ((AC)new AC(gP.vs).f(new oQ(this))).bT("skyblock-pages-menu-row-column-button") : null}),
                        ((Ab)new Ab().bT("skyblock-pages-menu-row-1-column-container")).l(var4)
                     }
                  )
            );
      }
   }

   private static class a {
      final String title;
      final amQ Jv;
      final List<Vg> Jw = new ArrayList<>();

      a(String var1, amQ var2) {
         this.title = var1;
         this.Jv = var2;
      }
   }

   private static class b {
      final int index;
      final oL.a Jx;

      public b(int var1, oL.a var2) {
         this.index = var1;
         this.Jx = var2;
      }
   }
}
