package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.mutable.MutableBoolean;

@Deprecated
public class afi extends Ys {
   public final transient List<String> baY;
   @aBP
   public MutableBoolean jungleAxeTreecapitatorIndicator = new MutableBoolean(false);
   @aBP
   public MutableBoolean itemCollectionLog = new MutableBoolean(false);
   @aBP
   public MutableBoolean auctionHouse = new MutableBoolean(false);
   @aBP
   public Map<String, Set<ajY>> profileEnabledChallenges = new HashMap<>();
   @aBP
   public Map<String, Set<String>> profileUnlockedItems = new HashMap<>();
   @aBP
   public aCN jungleAxeAOEIndicatorColor = new aCN(-2147418128);
   @aBP
   private gm activateAuctionHouse = new gm(Xv.a.KEY_I, false, false, false);
   @aBP
   private Xv.a activateKey = Xv.a.KEY_I;
   @aBP
   public MutableBoolean useCustomEnchantColors = new MutableBoolean(false);
   @aBP
   public aCN defaultEnchantColor = new aCN(-11184641);
   @aBP
   public aCN globalMaxColor = new aCN(this.defaultEnchantColor.Ay());
   @aBP
   public aCN globalColor = new aCN(this.defaultEnchantColor.Ay());

   public afi() {
      super(LC.cW("NotEnoughUpdates"), LC.cW("More useful mods for Hypixel Skyblock"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(64, 86);
      this.addModCredits(
         new Yu(LC.cW("Created by Moulberry"))
            .a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCPh-OKmRSS3IQi9p6YppLcw")
            .a(Yu.a.TWITTER, "https://twitter.com/moulberry")
      );
      this.baY = Arrays.asList("custom", "ultimate");
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.setEnabled(false);
   }

   @Override
   public void reset() {
      this.jungleAxeTreecapitatorIndicator.setValue(false);
      this.itemCollectionLog.setValue(false);
      this.profileEnabledChallenges.clear();
      this.profileUnlockedItems.clear();
      this.jungleAxeAOEIndicatorColor.setColor(-2147418128);
      this.activateAuctionHouse.reset();
      this.useCustomEnchantColors.setValue(false);
      this.defaultEnchantColor = new aCN(-11184641);
      this.globalMaxColor = new aCN(this.defaultEnchantColor.Ay());
      this.globalColor = new aCN(this.defaultEnchantColor.Ay());
      this.refreshSettingsPage();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      return new LinkedHashMap<>();
   }

   public static class a implements ZR {
      @Override
      public JsonObject j(JsonObject var1) {
         if (var1.has("notEnoughUpdates") && var1.has("skyblockAddons")) {
            JsonObject var2 = var1.getAsJsonObject("notEnoughUpdates");
            JsonObject var3 = var1.getAsJsonObject("skyblockAddons");

            for (Field var7 : afi.class.getDeclaredFields()) {
               if (var7.getAnnotation(aBP.class) != null) {
                  String var8 = var7.getName();
                  if (var2.has(var8)) {
                     if (var3.has(var8)) {
                        var3.remove(var8);
                     }

                     var3.add(var8, var2.get(var8));
                  }
               }
            }

            return var1;
         } else {
            return var1;
         }
      }
   }
}
