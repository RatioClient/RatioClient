package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class axP {
   @aBP
   private Map<net.badlion.a.ayv, Object> values = new EnumMap<>(net.badlion.a.ayv.class);
   @aBP
   private Map<net.badlion.a.ayv, MutableBoolean> toggles = new EnumMap<>(net.badlion.a.ayv.class);
   private final transient Map<net.badlion.a.ayv, Boolean> cnh = new HashMap<>();
   private transient boolean cni = false;
   private transient long cnj = 0L;

   public void a(net.badlion.a.ayo var1) {
      int var2 = 0;

      for (net.badlion.a.ayv var6 : net.badlion.a.ayv.values()) {
         if (var6.shouldShowSetting(this)) {
            var2++;
         }
      }

      net.badlion.a.ays.comment("Render condition count");
      var1.ar(var2);

      for (net.badlion.a.ayv var10 : net.badlion.a.ayv.values()) {
         if (var10.shouldShowSetting(this)) {
            net.badlion.a.ays.push("Condition(\"" + var10.name() + "\")");
            net.badlion.a.ays.comment("condition enum ordinal");
            var1.ar(var10.ordinal());
            net.badlion.a.ays.comment("condition enabled");
            if (this.b(var10).isFalse()) {
               var1.gL(false);
               net.badlion.a.ays.pop();
            } else {
               var1.gL(true);
               net.badlion.a.ays.comment("condition value");
               var10.writeVal(var1, this.a(var10));
               net.badlion.a.ays.pop();
            }
         }
      }
   }

   public static axP a(axU var0, int var1) {
      axP var2 = new axP();
      long var3 = var0.bmE();

      for (long var5 = 0L; var5 < var3; var5++) {
         net.badlion.a.ayv var7 = net.badlion.a.ayv.values()[(int)var0.bmE()];
         boolean var8 = var0.bmB();
         var2.b(var7).setValue(var8);
         if (var8) {
            var2.a(var7, var7.readVal(var0, var1));
         }
      }

      return var2;
   }

   public Object a(net.badlion.a.ayv var1) {
      Object var2 = this.values.computeIfAbsent(var1, var1x -> var1x.getDefault(this));
      Object var3 = var1.ensureCorrectType(var2);
      if (var2 != var3) {
         this.a(var1, var3);
      }

      return var2;
   }

   public MutableBoolean b(net.badlion.a.ayv var1) {
      MutableBoolean var2 = this.toggles.computeIfAbsent(var1, var0 -> new MutableBoolean(true));
      if (this.a(var1) == null) {
         var2.setValue(false);
      }

      return var2;
   }

   public axP blY() {
      axP var1 = new axP();
      var1.values = new EnumMap<>(this.values);
      var1.toggles = new EnumMap<>(net.badlion.a.ayv.class);

      for (Entry var3 : this.toggles.entrySet()) {
         var1.toggles.put((net.badlion.a.ayv)var3.getKey(), new MutableBoolean(((MutableBoolean)var3.getValue()).booleanValue()));
      }

      return var1;
   }

   public void a(net.badlion.a.ayv var1, Object var2) {
      this.values.put(var1, var2);
   }

   public boolean shouldRender() {
      if (System.currentTimeMillis() - this.cnj < 1000L) {
         return this.cni;
      } else {
         this.cni = true;

         for (net.badlion.a.ayv var4 : net.badlion.a.ayv.values()) {
            if (var4.shouldShowSetting(this) && this.b(var4).isTrue() && !var4.shouldShowWaypoint(this)) {
               this.cni = false;
               break;
            }
         }

         this.cnj = System.currentTimeMillis() + (long)(Math.random() * 200.0);
         return this.cni;
      }
   }

   public void a(net.badlion.a.ayv var1, boolean var2) {
      this.cnh.put(var1, var2);
      this.cnj = 0L;
   }

   public void c(net.badlion.a.ayv var1) {
      this.cnh.remove(var1);
      this.cnj = 0L;
   }

   public Boolean d(net.badlion.a.ayv var1) {
      return this.cnh.get(var1);
   }

   public void a(asw.b var1) {
      this.b(net.badlion.a.ayv.TYPE).setValue(true);
      this.b(net.badlion.a.ayv.SERVER).setValue(true);
      this.b(net.badlion.a.ayv.HYPIXEL_MINIGAME).setValue(true);
      this.b(net.badlion.a.ayv.SKYBLOCK_ISLAND).setValue(true);
      this.b(net.badlion.a.ayv.DUNGEON_FLOOR).setValue(false);
      this.b(net.badlion.a.ayv.KUUDRA_PHASE).setValue(false);
      this.a(net.badlion.a.ayv.TYPE, "Multiplayer");
      this.a(net.badlion.a.ayv.SERVER, "hypixel.net");
      this.a(net.badlion.a.ayv.HYPIXEL_MINIGAME, "SKYBLOCK");
      this.a(net.badlion.a.ayv.SKYBLOCK_ISLAND, var1);
   }
}
