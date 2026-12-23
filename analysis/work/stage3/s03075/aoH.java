package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public class aoH {
   @NotNull
   private final Vg itemStack;
   private String bEu;
   private final asF itemRarity;
   private final int bEv;
   private String internalName;
   private final JsonObject recipe;
   private final String crafttext;
   private Set<aoJ> bEw;

   public aoH(@NotNull Vg var1, asF var2, int var3, String var4, JsonObject var5, String var6) {
      this.itemStack = var1;
      this.itemRarity = var2;
      this.bEv = var3;
      this.internalName = var4;
      this.recipe = var5;
      this.crafttext = var6;
   }

   public JsonObject aRU() {
      return this.recipe;
   }

   public String getInternalName() {
      return this.internalName;
   }

   public void iv(String var1) {
      this.internalName = var1;
   }

   public void iw(String var1) {
      this.bEu = var1;
   }

   @NotNull
   public Vg BB() {
      return this.itemStack;
   }

   public asF getItemRarity() {
      return this.itemRarity;
   }

   public String aSd() {
      return this.bEu;
   }

   public Set<aoJ> aSe() {
      Set var1 = this.bEw;
      return var1 == null ? (this.bEw = aoJ.fromMask(this.bEv)) : var1;
   }

   public String aSc() {
      return this.crafttext;
   }

   public String aSf() {
      return !this.itemStack.isEmpty() && this.itemStack.getDisplayName() != null
         ? WY.getTextWithoutFormattingCodes(this.itemStack.getDisplayName()).replaceAll("[^a-zA-Z0-9\\- ']", "").trim()
         : "";
   }

   public String ix(String var1) {
      String var2 = null;
      Vg var3 = this.itemStack;
      if (!var3.isEmpty() && var3.aaG()) {
         String var4 = var3.getDisplayName();
         String var5 = WY.getTextWithoutFormattingCodes(var4);
         if (!var5.equals("Enchanted Book")) {
            var2 = var4;
            if (var5.startsWith("[Lvl ")) {
               var2 = var4.substring(var4.indexOf("]") + 1);
            }
         }
      }

      if (var2 == null) {
         var2 = var1;
      }

      return var2.trim();
   }

   public double aSg() {
      net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var1 = ais.bhx.aGk().get(this.internalName);
      return var1 == null ? 0.0 : var1.average;
   }

   public double c(nY var1) {
      net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var2 = ais.bhx.aGk().get(this.internalName);
      if (var2 == null) {
         return 0.0;
      } else {
         switch (var1) {
            case AVG_AH:
               return var2.average;
            case AVG_BIN:
               return var2.lowestBinAverage;
            case BAZAAR_SELL:
               return var2.bazaar ? var2.lowestBin : 0.0;
            case BAZAAR_BUY:
               return var2.bazaar ? var2.average : 0.0;
            default:
               return 0.0;
         }
      }
   }

   public void aSh() {
      if (!this.itemStack.isEmpty()) {
         db.getInstance().fI().c(new nX(this), true);
      }
   }
}
