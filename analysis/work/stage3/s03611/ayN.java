package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ayN extends axS {
   private final transient Map<UUID, ayM> con = new HashMap<>();
   private final transient adK<String, Object> coo;
   private final transient Map<UUID, adM<Boolean>> col = new HashMap<>();
   private transient boolean cop;

   public ayN(adK<String, String> var1, boolean var2) {
      this.coo = (var1x, var2x) -> var1.accept(var1x, var2x instanceof String ? (String)var2x : db.iR.toJson(var2x));
      this.cop = var2;
      if (!var2) {
         this.coo.accept("LOAD_WAYPOINTS", new Object());
      }
   }

   public void ab(String var1, String var2) {
      switch (var1) {
         case "LOAD_WAYPOINTS":
            if (this.cop) {
               this.bna();
            }

            return;
         case "ADD_WAYPOINT":
            ayO var16 = (ayO)db.iR.fromJson(var2, ayO.class);
            ayM var19 = new ayM(UUID.fromString(var16.uuid), var16.waypoint, this);
            this.con.put(var19.aLx(), var19);
            if (var16.index == -1) {
               super.a(var19);
            } else {
               super.a(var16.index, var19);
            }

            this.gO(true);
            return;
         case "REMOVE_WAYPOINT":
            UUID var15 = UUID.fromString(var2);
            ayM var18 = this.con.get(var15);
            super.b(var18);
            this.con.remove(var18.aLx());
            this.gO(true);
            return;
         case "UPDATE_WAYPOINT":
            ayR var14 = (ayR)db.iR.fromJson(var2, ayR.class);
            ayM var17 = this.con.get(UUID.fromString(var14.uuid));
            var17.setName(var14.waypoint.getName());
            var17.B(var14.waypoint.getX());
            var17.C(var14.waypoint.getY());
            var17.D(var14.waypoint.lg());
            var17.setEnabled(var14.waypoint.isEnabled());
            var17.a(var14.waypoint.bmp());
            var17.a(var14.waypoint.bmm());
            var17.bmY();
            return;
         case "UPDATE_GROUP":
            ayQ var13 = (ayQ)db.iR.fromJson(var2, ayQ.class);
            this.setEnabled(var13.enabled);
            this.renderConditions = var13.renderConditions;
            this.a(var13.visualOptions);
            this.a(var13.renderMode);
            this.gO(false);
            return;
         case "FULL_UPDATE":
            ayP var5 = (ayP)db.iR.fromJson(var2, ayP.class);
            axU var6 = new axU(var5.waypointData);
            axS var7 = var6.bmz().stream().findFirst().get();
            this.a(var7.bmw());
            this.renderConditions = var7.bmx();
            this.a(var7.bmm());
            this.con.clear();
            this.bmu().clear();
            int var8 = 0;

            for (axR var10 : var7.bmu()) {
               UUID var11 = UUID.fromString(var5.ids.get(var8));
               ayM var12 = new ayM(var11, var10, this);
               super.a(var12);
               this.con.put(var11, var12);
               var8++;
            }

            this.gO(true);
            return;
      }
   }

   private void bna() {
      try {
         ayP var1 = new ayP();
         net.badlion.a.ayo var2 = new net.badlion.a.ayo(Collections.singletonList(this));
         var1.waypointData = var2.bmM();
         var1.ids = new ArrayList<>();

         for (axR var4 : this.bmu()) {
            var1.ids.add(((ayM)var4).aLx().toString());
         }

         this.coo.accept("FULL_UPDATE", var1);
      } catch (IOException var5) {
      }
   }

   @Override
   public void a(int var1, axR var2) {
      if (!(var2 instanceof ayM)) {
         var2 = new ayM((axR)var2, this);
      }

      ayM var3 = (ayM)var2;
      this.con.put(var3.aLx(), var3);
      super.a(var1, (axR)var2);
      ayO var4 = new ayO();
      var4.index = var1;
      var4.waypoint = (axR)var2;
      var4.uuid = var3.aLx().toString();
      this.coo.accept("ADD_WAYPOINT", var4);
   }

   @Override
   public void a(axR var1) {
      if (!(var1 instanceof ayM)) {
         var1 = new ayM((axR)var1, this);
      }

      ayM var2 = (ayM)var1;
      this.con.put(var2.aLx(), var2);
      super.a((axR)var1);
      ayO var3 = new ayO();
      var3.index = -1;
      var3.waypoint = (axR)var1;
      var3.uuid = var2.aLx().toString();
      this.coo.accept("ADD_WAYPOINT", var3);
   }

   @Override
   public void b(axR var1) {
      if (!(var1 instanceof ayM)) {
         throw new IllegalArgumentException("Cant remove normal waypoint from SyncedWaypointGroup!");
      } else {
         ayM var2 = (ayM)var1;
         super.b(var2);
         this.con.remove(var2.aLx());
         this.coo.accept("REMOVE_WAYPOINT", var2.aLx().toString());
      }
   }

   public void gO(boolean var1) {
      for (adM var5 : this.col.values().toArray(new adM[0])) {
         var5.accept(var1);
      }
   }

   public UUID e(adM<Boolean> var1) {
      UUID var2 = UUID.randomUUID();
      this.col.put(var2, var1);
      return var2;
   }

   public void F(UUID var1) {
      this.col.remove(var1);
   }

   public void bmZ() {
      this.col.clear();
   }

   @Override
   public void bmr() {
      ayQ var1 = new ayQ();
      var1.enabled = this.isEnabled();
      var1.renderConditions = this.renderConditions;
      var1.visualOptions = this.bmv();
      var1.renderMode = this.bmw();
      this.coo.accept("UPDATE_GROUP", var1);
   }

   public void a(ayM var1) {
      ayR var2 = new ayR();
      var2.uuid = var1.aLx().toString();
      var2.waypoint = var1;
      this.coo.accept("UPDATE_WAYPOINT", var2);
   }

   @Override
   public void sort() {
      super.sort();
      this.bna();
   }

   public void gP(boolean var1) {
      this.cop = var1;
   }
}
