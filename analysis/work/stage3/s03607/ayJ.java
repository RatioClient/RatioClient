package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class ayJ extends net.badlion.a.aln<ayJ> {
   private final axS Fu;
   private final UUID cog;
   private final List<Pair<String, zu<?>>> cnU;

   public ayJ(axS var1, float var2, FH var3, MutableBoolean var4, Runnable var5, List<Pair<String, zu<?>>> var6, UUID var7) {
      super(var2, var3, var4, var5, new ArrayList<>(var6));
      this.Fu = var1;
      this.cnU = var6;
      this.cog = var7;
   }

   public static ayJ a(float var0, Runnable var1, axS var2, List<axS> var3, Yq var4, Runnable var5) {
      float var6;
      float var7;
      if (db.getInstance().fu().hl() == nd.CENTER) {
         var6 = var0 - 16.0F;
         var7 = var6 - 16.0F;
      } else {
         var6 = var0 - 12.0F;
         var7 = var6 - 22.0F;
      }

      ArrayList var8 = new ArrayList();
      FH var9 = new FH(var7, var2.getName() + " [" + var2.bmu().size() + "]", new Aw(var2.getEnabled(), var1x -> var2.bmr()));
      int var10 = 0;
      if (var3 != null) {
         var10++;
         var9.a(0, new Az("waypoint-group-list-btn", gP.vk).f(() -> {
            var3.remove(var2);
            var1.run();
         }).cd(LC.b("Click again to delete")).bT("waypoint-group-list-button-elm"));
      }

      var9.EH().aa(var7 - (db.getInstance().fu().hl() == nd.CENTER ? 390 : 250) + (var10 == 0 ? 25 : 0));
      var9.a(
         var10,
         ((AC)new AC("waypoint-group-list-btn", gP.vv).f(() -> db.getInstance().fI().a(new ayG(null, var2, var1), true))).bT("waypoint-group-list-button-elm")
      );
      IB var11 = null;
      Dg var12 = null;
      if (db.getInstance().fu().hl() == nd.CENTER) {
         var9.a(3 + var10, var11 = (IB)new IB(var2.bmw(), ayx.values(), var1x -> {
            var2.a(var1x);
            var2.bmr();
            var2.cnn = -1;
         }, ayx::prettyName).bT("waypoint-group-list-rendermode"));
      } else {
         var9.a(3 + var10, var12 = new Dg<>(var2.bmw(), ayx.values(), var1x -> {
            var2.a(var1x);
            var2.bmr();
            var2.cnn = -1;
         }, ayx::prettyName).c(new String[]{"waypoint-group-list-rendermode", "mod-option-lite-dropdown", "waypoint-group-list-rendermode-sidebar"}));
      }

      if (!(var2 instanceof ayN)) {
         var8.add(new Zr(LC.b("Name"), var2.getName(), var2x -> {
            var2.lc(var2x);
            var9.cp(var2x + " [" + var2.bmu().size() + "]");
            var9.Bl();
         }).a(var4, var0));
      }

      var8.add(a(() -> {
         var2.sort();
         var1.run();
      }, var0));
      if (var2.bmt().isTrue()) {
         var8.add(new YQ.d("", new ayL(var6, var2, var1, var4, var5)).a(var4, var6));
      }

      var8.add(new YQ.a(LC.b("Add Waypoint"), () -> {
         axR var2x = new axR();
         var2x.B(db.minecraft.UP().lO() - 0.5);
         var2x.C(db.minecraft.UP().lP());
         var2x.D(db.minecraft.UP().lQ() - 0.5);
         var2.a(var2x);
         if (!var2x.h(var2)) {
            var2x.bmo();
         }

         var1.run();
      }).a(var4, var6 + (db.getInstance().fu().hl() == nd.CENTER ? 16 : 8) + 24.0F - 8.0F));
      IB var13 = var11;
      Dg var14 = var12;
      return new ayJ(var2, var6, var9, var2.bmt(), var1, var8, var2 instanceof ayN ? ((ayN)var2).e(var5x -> {
         if (var5x) {
            var1.run();
         } else {
            ((Aw)var9.EF()).L(var2.getEnabled());
            if (var13 != null) {
               var13.j(var2.bmw().ordinal(), false);
            }

            if (var14 != null) {
               var14.i(var2.bmw());
            }
         }
      }) : null);
   }

   public axS bmW() {
      return this.Fu;
   }

   public void bmX() {
      if (this.isOpen()) {
         ayL var1 = null;

         for (Pair var3 : this.cnU) {
            if (var1 != null) {
               this.x((zu<?>)var3.getRight());
               ((zu)var3.getRight()).rE();
               var1.r(var1.getHeight() + ((zu)var3.getRight()).getHeight() + 8.0F, Float.MAX_VALUE);
               var1 = null;
            }

            if (var3.getRight() instanceof ayL) {
               var1 = (ayL)var3.getRight();
            }
         }

         this.Bl();
      }
   }

   private static Pair<String, zu<?>> a(Runnable var0, float var1) {
      AO var2;
      FH var3 = new FH(var1, LC.b("Waypoints:"), null, null, null, null, "", var2 = (AO)new AO(LC.b("Sort")).f(var0::run), true);
      var2.bT("waypoint-group-list-sort-button");
      return Pair.of(LC.b("Waypoints:"), var3);
   }

   @Override
   public void nQ() {
      super.nQ();
      if (this.cog != null) {
         ((ayN)this.Fu).F(this.cog);
         ((ayN)this.Fu).bmZ();
      }
   }
}
