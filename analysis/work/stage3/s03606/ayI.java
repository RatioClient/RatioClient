package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class ayI extends net.badlion.a.aln<ayI> {
   private final List<UUID> cof;
   private final axR waypoint;

   public ayI(float var1, FH var2, MutableBoolean var3, Runnable var4, List<Pair<String, zu<?>>> var5, axR var6, List<UUID> var7) {
      super(var1, var2, var3, var4, var5);
      this.waypoint = var6;
      this.cof = var7;
   }

   public static ayI a(float var0, axR var1, axS var2, Runnable var3, Yq var4) {
      ArrayList var5 = new ArrayList();
      float var6;
      if (db.getInstance().fu().hl() == nd.CENTER) {
         var6 = var0 - 16.0F;
      } else {
         var6 = var0 - 12.0F;
      }

      FH var7 = new FH(var0, "", new Aw(var1.getEnabled(), var1x -> var1.bmr()));
      if (var1 instanceof ayM) {
         var5.add(((ayM)var1).M(() -> ((Aw)var7.EF()).L(var1.getEnabled())));
      }

      var7.a(0, new Az("waypoint-group-list-btn", gP.vk).f(() -> {
         var2.b(var1);
         var3.run();
      }).cd(LC.b("Click again to delete")).bT("waypoint-group-list-button-elm"));
      var7.a(
         1,
         ((AC)new AC("waypoint-group-list-btn", gP.vv).f(() -> db.getInstance().fI().a(new ayG(var1, var2, var3), true))).bT("waypoint-group-list-button-elm")
      );
      int var8 = 3;
      float var9 = 345.0F;
      float var10 = 60.0F;
      if (db.getInstance().fu().hl() != nd.CENTER) {
         var9 = 100.0F;
         var10 = 43.0F;
      }

      a(var5, var1, var7, var8++, LC.b("Waypoint"), var1::getName, a(var1::setName, var1), var9);
      a(var7, var8++, "X:");
      a(var5, var1, var7, var8++, LC.b("0"), () -> net.badlion.clientcommon.util.cm.format(var1.getX()), a(var1x -> {
         try {
            var1.B(Double.parseDouble(var1x));
         } catch (NumberFormatException var3x) {
         }
      }, var1), var10);
      a(var7, var8++, "Y:");
      a(var5, var1, var7, var8++, LC.b("0"), () -> net.badlion.clientcommon.util.cm.format(var1.getY()), a(var1x -> {
         try {
            var1.C(Double.parseDouble(var1x));
         } catch (NumberFormatException var3x) {
         }
      }, var1), var10);
      a(var7, var8++, "Z:");
      a(var5, var1, var7, var8++, LC.b("0"), () -> net.badlion.clientcommon.util.cm.format(var1.lg()), a(var1x -> {
         try {
            var1.D(Double.parseDouble(var1x));
         } catch (NumberFormatException var3x) {
         }
      }, var1), var10);
      return new ayI(var6, var7, null, var3, new ArrayList<>(), var1, var5);
   }

   private static void a(
      List<UUID> var0,
      axR var1,
      FH var2,
      int var3,
      String var4,
      net.badlion.clientcommon.util.co<String> var5,
      net.badlion.clientcommon.util.ac<String> var6,
      float var7
   ) {
      EI var8 = (EI)new EI(var4, (String)var5.get()).bT("waypoint-element-name-input");
      var8.M(var7);
      var8.z(var6::accept);
      var8.Eg().bT("input-field");
      if (var1 instanceof ayM) {
         var0.add(((ayM)var1).M(() -> var8.Eg().a((String)var5.get(), true, false)));
      }

      var2.a(var3, var8);
   }

   private static void a(FH var0, int var1, String var2) {
      Ah var3 = (Ah)new Ah(var2).bT("waypoint-element-name-text");
      var0.a(var1, var3);
   }

   public axR bmV() {
      return this.waypoint;
   }

   private static net.badlion.clientcommon.util.ac<String> a(net.badlion.clientcommon.util.ac<String> var0, axR var1) {
      return var2 -> {
         var0.accept(var2);
         var1.bmr();
      };
   }

   @Override
   public void nQ() {
      super.nQ();
      if (!this.cof.isEmpty()) {
         for (UUID var2 : this.cof) {
            ((ayM)this.waypoint).F(var2);
         }

         ((ayM)this.waypoint).bmZ();
      }
   }
}
