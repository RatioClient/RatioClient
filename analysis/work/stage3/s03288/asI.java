package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import net.badlion.clientcommon.event.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class asI extends Ys {
   private static final Logger LOGGER = LogManager.getLogger(asI.class);
   public static final Cache<WJ, Object> bXz = Caffeine.newBuilder().expireAfterWrite(3L, TimeUnit.MINUTES).build();
   public static boolean bXA = false;
   private final transient Map<String, asH> bXB = new HashMap<>();
   private final transient Map<String, asH> bXC = new HashMap<>();
   private transient boolean bXD = false;
   private final transient asG bXE = new asG(this);
   @aBP
   private final asI.a loadedData = new asI.a();

   public static boolean bbl() {
      if (db.getInstance().getWrapper().getActiveModProfile().getSoundsMod().isEnabled() && db.getInstance().fI() != null) {
         yM var0 = db.getInstance().fI().r(nc.rb());
         if (var0 instanceof nc) {
            Yq var1 = ((nc)var0).sm();
            return var1 instanceof asI || var1 instanceof asG;
         }
      }

      return false;
   }

   public asI() {
      super(LC.cW("Sounds Mod"), LC.cW("Sounds"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 128);
   }

   @Override
   public void reset() {
      this.bXE.reset();
      this.bXB.forEach((var0, var1) -> var1.volume.setValue(1.0));
      this.loadedData.editedSounds.clear();
      this.loadedData.favorites.clear();
      super.reset();
   }

   @Override
   public boolean isSupportingModSquareSizes() {
      return true;
   }

   public void az(List<String> var1) {
      if (!var1.isEmpty()) {
         for (String var3 : var1) {
            String var4 = asK.getUniversalNameForSound(var3);
            asH var5 = this.bXB.get(var3);
            if (var5 != null) {
               var4 = var4.replace("none.", "");
               if (var5.volume.floatValue() == 1.0F) {
                  this.loadedData.editedSounds.remove(var4);
               } else {
                  this.loadedData.editedSounds.put(var4, var5.volume.floatValue());
               }
            }
         }
      }
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.SOUND_EVENT);
      super.init();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      this.bbm();
      nc var3 = db.getInstance().fI().r(nc.rb());
      boolean var4 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().getValue();
      YO var5 = new YO(this, var2);
      YQ var6 = var5.a(YJ.NONE);
      var6.ez(true);
      FN var7 = new FN(
         this, var3, "Favorites", var2, null, FN.a.BUTTON, true, this.getToggledCategories().contains("Favorites"), "mod-options-category-options-row"
      );
      var6.K(var7);

      for (Entry var9 : this.bXC.entrySet()) {
         String var10 = ((asH)var9.getValue()).bbi();
         FN var11 = new FN(this, var3, var10, var2, null, FN.a.BUTTON, true, this.getToggledCategories().contains(var10), "mod-options-category-options-row");

         for (asH var13 : ((asH)var9.getValue()).subCategories) {
            String var14 = asK.getUniversalNameForSound(var13.bbj());
            String var15 = var13.bbi();
            if (this.loadedData.favorites.contains(var14)) {
               var7.a(var15, this.a(var3, var13, var4, true, null));
            } else {
               var11.a(var15, this.a(var3, var13, var4, false, null));
            }
         }

         var6.K(var11);
      }

      return var5.r(this);
   }

   public zu<?> a(nc var1, asH var2, boolean var3, boolean var4, At.a var5) {
      String var6 = var3 ? "compact-" : "";
      String var7 = asK.getUniversalNameForSound(var2.bbj());
      return ((Ay)((Ay)new Ay().bT(var6 + "sounds-mod-subcategory-container"))
            .d(
               new zu[]{
                  new Ah(WY.AQUA + var2.bbi()).bT(var6 + "sounds-mod-subcategory-sound-title"),
                  new Ae(this.e(var2)).bT(var6 + "sounds-mod-subcategory-icon"),
                  new zt().bT("sounds-mod-subcategory-fav-container").d(new zu[]{new AJ(gP.vy, gP.vx, var4, () -> {
                     if (var4) {
                        this.loadedData.favorites.remove(var7);
                     } else {
                        this.loadedData.favorites.add(var7);
                     }

                     nc var3x = db.getInstance().fI().r(nc.rb());
                     var3x.sf();
                  }).bT(var6 + "sounds-mod-subcategory-fav")})
               }
            ))
         .f(() -> {
            this.bXE.a(var2.bXw, var2);
            var1.d(this.bXE);
            if (var5 != null) {
               var5.onClick();
            }
         });
   }

   @Override
   public void onEvent(Event var1) {
      this.bbm();
      if (this.isEnabled()) {
         if (var1 instanceof fR) {
            fR var2 = (fR)var1;
            String var3 = var2.lM();
            String[] var4 = var3.split("\\.");
            if (var4.length == 2) {
               var3 = "none." + var3;
            }

            asH var5 = this.bXB.get(var3);
            if (var5 != null && var2.lR() > 0.0F) {
               var2.w(var5.volume.floatValue());
            }
         }
      }
   }

   private void bbm() {
      if (!this.bXD && this.loadedData != null) {
         HashMap var1 = new HashMap();
         List var2 = db.minecraft.VV();
         if (!var2.isEmpty()) {
            this.bXD = true;

            for (String var4 : var2) {
               String[] var5 = var4.split("\\.");
               if (var5.length >= 2) {
                  asH var6 = null;
                  String var7 = "";
                  if (var5.length == 2) {
                     var6 = var1.computeIfAbsent("none.", var0 -> new asH(null, new ArrayList<>(), "none"));
                     var7 = "none";
                  }

                  for (int var8 = 0; var8 < var5.length; var8++) {
                     String var9 = var5[var8];
                     var7 = var7 + (var8 <= 0 && !var7.startsWith("none") ? var9 : "." + var9);
                     if (!var1.containsKey(var7)) {
                        asH var10 = new asH(var6, new ArrayList<>(), var9);
                        var1.put(var7, var10);
                        if (var6 != null) {
                           var6.subCategories.add(var10);
                        }

                        var6 = var10;
                     } else {
                        var6 = (asH)var1.get(var7);
                     }
                  }

                  asH var11 = var6.bbh();
                  if (var11 == null) {
                     return;
                  }

                  String var12 = asK.getUniversalNameForSound(var4);
                  if (this.loadedData.editedSounds.containsKey(var12)) {
                     var6.volume.setValue(this.loadedData.editedSounds.get(var12));
                  }

                  this.bXC.putIfAbsent(var11.bXw, var11);
                  this.bXB.put(var7, var6);
               }
            }
         }
      }
   }

   private gN e(asH var1) {
      asH var2 = var1.bbh();
      String var3 = var2.bbi().trim();
      switch (var3) {
         case "Entity":
            return gP.zj;
         case "Item":
            return gP.zo;
         case "Ambient":
            return gP.zk;
         case "UI":
            return gP.zl;
         case "Music":
            return gP.zr;
         case "Weather":
            return gP.zq;
         case "Enchant":
            return gP.zm;
         case "None":
         case "Event":
            return gP.zp;
         default:
            return gP.zn;
      }
   }

   public static Collection<asH> bbn() {
      asI var0 = db.getInstance().getActiveModProfile().getSoundsMod();
      if (!var0.bXD) {
         var0.bbm();
      }

      return var0.bXB.values();
   }

   @aBN
   public static class a {
      public final Map<String, Float> editedSounds = new HashMap<>();
      public final List<String> favorites = new ArrayList<>();
   }
}
