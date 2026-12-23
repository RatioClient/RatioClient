package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wr;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.anK;
import net.badlion.a.anN;
import net.badlion.a.anO;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fK;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class aa extends ait {
   @aBP
   private Map<String, Integer> montezumaSoulPieces = new HashMap<>();
   private final transient DecimalFormat bJe = new DecimalFormat("#.##");
   private transient anO bJf = null;
   private final transient MutableInt[] bHL = new MutableInt[2];
   private transient boolean bJg;

   public aa() {
      super("Pet Display", "", false);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.0F, 0.5F, 364.0F, 72.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_SET_SLOT);
      this.bJg = true;
   }

   @Override
   public void onEvent(Event var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var1 instanceof fC && var2.isEnabled() && var2.enablePetDisplay.isTrue() && asw.isOnSkyblock()) {
         if (this.bJg) {
            this.aUA();
         }

         anO var3 = ais.bhJ.aQf().orElse(null);
         if (asw.isInTheRift()) {
            var3 = this.bJf;
         }

         String var4 = LC.b("No pet selected!");
         if (var3 != null) {
            var4 = var3.fH(true);
         }

         boolean var5 = var2.fancyFont.isTrue();
         this.aDY();
         net.badlion.clientcommon.util.aF.glScalef(2.0F, 2.0F, 1.0F);
         int var6 = var2.petDisplayType == aa.a.NAME_ONLY ? 0 : 35;
         if (var2.petDisplayType != aa.a.ICON_ONLY) {
            net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 1.0F);
            this.a(this.bHL[0], var6, var5 ? 4.0F : 8.0F, var4, var5, aCN.afV);
            net.badlion.clientcommon.util.aF.glScalef(2.0F, 2.0F, 1.0F);
         }

         if (var3 != null) {
            if (var2.petDisplayType != aa.a.ICON_ONLY) {
               String var7 = this.bJe.format(var3.aQx().aQp() * 100.0) + "%";
               if (var3.aQx().aQo() == 0) {
                  var7 = "MAX LEVEL";
               }

               net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 1.0F);
               this.a(this.bHL[1], var6, 19.0F, var7, var5, aCN.afV);
               net.badlion.clientcommon.util.aF.glScalef(2.0F, 2.0F, 1.0F);
            }

            if (var2.petDisplayType != aa.a.NAME_ONLY) {
               var3.aQG().ifPresent(var1x -> {
                  net.badlion.clientcommon.util.aF.glPushMatrix();
                  net.badlion.clientcommon.util.aF.glScalef(2.25F, 2.25F, 1.0F);
                  this.a(var1x, 0, 0);
                  net.badlion.clientcommon.util.aF.glPopMatrix();
               });
            }
         }

         this.aDZ();
      }

      if (var2.isEnabled() && (var2.enablePetDisplay.isTrue() || var2.aCZ().showFishingUtilities.isTrue()) && var1 instanceof fK) {
         Wr var13 = db.minecraft.US();
         if (var13 == null) {
            return;
         }

         UZ var15 = var13.afP();
         if (var15 == null) {
            return;
         }

         String var17 = WY.getTextWithoutFormattingCodes(var15.ZQ());
         if (!var17.contains("Pets")) {
            if (var17.equals("SkyBlock Menu") && asw.isInTheRift()) {
               fK var18 = (fK)var1;
               Vg var19 = var18.lB();
               if (!var19.isEmpty()) {
                  List var8 = var19.dB(false);
                  if (var8.size() > 3) {
                     String var9 = WY.getTextWithoutFormattingCodes((String)var8.get(3));
                     if (var9.startsWith("Found: ") && var9.endsWith("/9 Soul Pieces")) {
                        String var10 = var9.split("Found: ")[1].split("/9 Soul Pieces")[0];

                        try {
                           this.montezumaSoulPieces.put(asw.getProfileName(), Integer.parseInt(var10));
                           this.bJg = true;
                        } catch (Exception var12) {
                        }
                     }
                  }
               }
            }

            return;
         }
      }

      if (var1 instanceof eO) {
         String var14 = WY.getTextWithoutFormattingCodes(((eO)var1).kE().ajo());
         if (var14.equals("You found Montezuma, or whatever is left of it...")) {
            Integer var16 = this.montezumaSoulPieces.get(asw.getProfileName());
            if (var16 == null) {
               var16 = 0;
            }

            this.montezumaSoulPieces.put(asw.getProfileName(), var16 + 1);
            this.bJg = true;
         }
      }

      super.onEvent(var1);
   }

   public void aUz() {
      this.bJg = true;
   }

   private void aUA() {
      anN var1 = anN.ofId("FRACTURED_MONTEZUMA_SOUL").orElse(null);
      if (var1 != null) {
         this.bJg = false;
         Integer var2 = this.montezumaSoulPieces.get(asw.getProfileName());
         if (var2 != null && var2 != 0) {
            asF var3 = var2 >= 6 ? asF.EPIC : asF.RARE;
            this.bJf = new anO(var3, var1, true, anK.a(100, var3), null, null, null, null, null);
         } else {
            this.bJf = null;
         }
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.enablePetDisplay.isTrue() && asw.isOnSkyblock() && anN.isLoaded();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enablePetDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Pet Display");
   }

   public static enum a {
      BOTH(LC.cW("Name And Icon")),
      ICON_ONLY("Icon Only"),
      NAME_ONLY("Name Only");

      private final String displayName;

      private a(String var3) {
         this.displayName = var3;
      }

      public String getDisplayName() {
         return this.displayName;
      }
   }
}
