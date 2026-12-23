package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class awy extends net.badlion.clientcommon.mods.render.bF {
   @aBP
   aCN textColor = new aCN(-1);
   @aBP
   net.badlion.a.awz.a displayMode = net.badlion.a.awz.a.ICON;
   @aBP
   @aBX(
      bpW = "4.4.1"
   )
   aCN hungerBarOverlayColor = new aCN(-1192156);
   @aBP
   @aBX(
      bpW = "4.4.1"
   )
   MutableBoolean itemHoverStat = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "4.4.1"
   )
   awy.a mode = awy.a.MODERN;
   private final transient awB ckO;
   private final transient net.badlion.a.awz ckP;

   public awy() {
      super(LC.cW("Saturation"), LC.cW("Display your saturation level"), false, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991139-Saturation-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(114, 114);
      this.names.addAll(Arrays.asList("Food", "Hunger"));
      this.cdb = true;
      this.horizontalAlignment = null;
      this.verticalAlignment = null;
      this.ckP = new net.badlion.a.awz(this);
      this.ckO = new awB(this);
   }

   @Override
   public Set<YK> getModTags() {
      HashSet var1 = new HashSet();
      var1.add(YK.PVE);
      var1.add(YK.FACTIONS);
      var1.add(YK.UHC);
      return var1;
   }

   @Override
   public void init() {
      super.init();
      this.ckP.init();
   }

   @Override
   public void reset() {
      this.mode = awy.a.MODERN;
      this.ckP.reset();
      this.ckO.reset();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.NONE).a(new Ze<>(LC.b("Mode"), this.mode, awy.a.values(), this::a, awy.a::getDisplayName));
      if (this.mode == awy.a.LEGACY) {
         this.ckP.b(var3);
      } else {
         this.ckO.b(var3);
      }

      return var3.r(this);
   }

   private void a(awy.a var1) {
      if (this.mode != var1) {
         this.mode = var1;
         if (var1 == awy.a.MODERN) {
            f var2 = this.mz();
            this.getActiveModProfile().unregisterBox(var2);
            this.getActiveModProfile().removeBox(var2);
         } else {
            this.getActiveModProfile().registerBox(this.mz());
         }

         this.refreshSettingsPage();
      }
   }

   @Override
   public f aDS() {
      return this.mode == awy.a.MODERN ? null : this.displayMode.defaultBox;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled() && this.mode == awy.a.LEGACY) {
         this.ckP.render();
      }

      super.onEvent(var1);
   }

   void a(int var1, int var2, net.badlion.clientcommon.util.cq var3) {
      this.a(0, 0, var1, var2, new net.badlion.clientcommon.util.cq[]{var3});
   }

   public static awB bkJ() {
      return db.getInstance().getActiveModProfile().getSaturation().ckO;
   }

   static enum a {
      LEGACY(LC.cW("Legacy")),
      MODERN(LC.cW("Modern"));

      private final String displayName;

      private a(String var3) {
         this.displayName = var3;
      }

      public String getDisplayName() {
         return LC.translate(this.displayName);
      }
   }
}
