package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class axS {
   private static final Pattern cnk = Pattern.compile("(\\d+(?:\\.\\d+)?).*");
   private static final Pattern cnl = Pattern.compile(".*?(\\d+(?:\\.\\d+)?)");
   @aBP
   private String name = "Unnamed group";
   @aBP
   private final MutableBoolean enabled = new MutableBoolean(true);
   @aBP
   private final List<axR> waypoints = new ArrayList<>();
   @aBP
   protected axP renderConditions = new axP();
   @aBP
   private axQ visualOptions = null;
   @aBP
   private ayx renderMode = ayx.NORMAL;
   private final transient MutableBoolean cnm = new MutableBoolean(false);
   public transient int cnn = -1;

   public axS() {
   }

   public axS(axS var1) {
      this.name = var1.name;
      this.enabled.setValue(var1.enabled.getValue());
      this.waypoints.addAll(var1.waypoints);
      this.renderConditions = var1.renderConditions;
      this.visualOptions = var1.visualOptions;
      this.renderMode = var1.renderMode;
   }

   public void a(net.badlion.a.ayo var1) {
      net.badlion.a.ays.push("Group");
      net.badlion.a.ays.comment("name");
      var1.writeString(this.name);
      net.badlion.a.ays.comment("enabled");
      var1.gL(this.enabled.isTrue());
      net.badlion.a.ays.push("Waypoints");
      net.badlion.a.ays.comment("count");
      var1.ar(this.waypoints.size());

      for (axR var3 : this.waypoints) {
         var3.a(var1);
      }

      net.badlion.a.ays.pop();
      net.badlion.a.ays.push("RenderConditions");
      this.renderConditions.a(var1);
      net.badlion.a.ays.pop();
      net.badlion.a.ays.push("VisualOptions");
      net.badlion.a.ays.comment("visual options overriding");
      var1.gL(this.visualOptions != null);
      if (this.visualOptions != null) {
         this.visualOptions.a(var1, true);
      }

      net.badlion.a.ays.pop();
      net.badlion.a.ays.comment("Rendermode enum ordinal");
      var1.writeUnsignedByte(this.renderMode.ordinal());
      net.badlion.a.ays.pop();
   }

   public static axS c(axU var0, int var1) {
      axS var2 = new axS();
      var2.lc(var0.readString());
      var2.getEnabled().setValue(var0.bmB());
      long var3 = var0.bmE();

      for (long var5 = 0L; var5 < var3; var5++) {
         var2.a(axR.b(var0, var1));
      }

      var2.renderConditions = axP.a(var0, var1);
      if (var0.bmB()) {
         var2.a(axQ.a(var0, true, var1));
      }

      var2.a(ayx.values()[var0.readUnsignedByte()]);
      return var2;
   }

   public void bms() {
      for (net.badlion.a.ayv var4 : net.badlion.a.ayv.values()) {
         var4.shouldShowSetting(this.renderConditions);
      }
   }

   public MutableBoolean bmt() {
      return this.cnm;
   }

   public String getName() {
      return this.name;
   }

   public axS lc(String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      } else {
         this.name = var1;
         return this;
      }
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled.setValue(var1);
   }

   public List<axR> bmu() {
      return this.waypoints;
   }

   public void a(int var1, axR var2) {
      this.waypoints.add(var1, var2);
   }

   public void a(axR var1) {
      this.waypoints.add(var1);
   }

   public void b(axR var1) {
      this.waypoints.remove(var1);
   }

   public axQ bmm() {
      return this.visualOptions;
   }

   public axQ bmv() {
      return this.visualOptions == null ? db.getInstance().getActiveModProfile().getWaypoints().blG() : this.visualOptions;
   }

   public ayx bmw() {
      return this.renderMode;
   }

   public void a(ayx var1) {
      this.renderMode = var1;
   }

   public boolean isEnabled() {
      return this.enabled.isTrue();
   }

   public axP bmx() {
      return this.renderConditions;
   }

   public void a(axQ var1) {
      this.visualOptions = var1;
   }

   public int bmy() {
      return this.cnn == -1 ? this.bmu().size() - 1 : this.cnn;
   }

   public void sort() {
      this.waypoints.sort(Comparator.comparingDouble(var0 -> {
         Matcher var1 = cnk.matcher(var0.getName());
         if (!var1.matches()) {
            var1 = cnl.matcher(var0.getName());
            if (!var1.matches()) {
               return Double.MAX_VALUE;
            }
         }

         try {
            return Double.parseDouble(var1.group(1));
         } catch (NumberFormatException var3) {
            return Double.MAX_VALUE;
         }
      }));
   }

   public void bmr() {
   }
}
