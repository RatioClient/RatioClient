package net.badlion.a;
import mc.*;

import com.google.gson.JsonSyntaxException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.type.cosmetics.request.CosmeticsMessage;
import net.badlion.clientcommon.type.cosmetics.request.SelectCosmeticRequest;
import net.badlion.clientcommon.type.cosmetics.response.SelectCosmeticsResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class aHc {
   private static final Logger LOGGER = LogManager.getLogger(aHc.class);
   private final List<String> czQ = Arrays.asList(
      LC.cW("Elemental Boots"), LC.cW("AFK Emote"), LC.cW("Mini Me Companion"), LC.cW("Monthly Exclusive Cloak"), LC.cW("Glowing Eyes")
   );
   private final List<String> czR = Arrays.asList(LC.cW("Elemental Bandana"), LC.cW("HD Skins"), LC.cW("Early Access"), LC.cW("Monthly Emotes"));
   private String czS;
   private boolean czT;

   public boolean n(yM var1) {
      db var2 = db.getInstance();
      if (var2.fu().il() != null) {
         return false;
      } else {
         dE var3 = db.getInstance().fu();
         if (var3.gZ() <= 3) {
            return false;
         } else {
            List var4 = db.getInstance().eY().bsc().buK();
            List var5 = var4.stream().filter(var0 -> var0.brv() == aNH.EMOTE).filter(aCU::brM).map(aCU::bru).collect(Collectors.toList());
            if (var5.isEmpty()) {
               LOGGER.error("Premium Emote Rotation failed to get any emotes");
               return false;
            } else {
               LOGGER.info("Premium Emote Rotation {}", var5);
               var1.close();
               var2.fu().ih();
               var2.fI().c(new md(var1, var5), true);
               return true;
            }
         }
      }
   }

   public boolean o(yM var1) {
      if (this.czT) {
         return false;
      } else {
         db var2 = db.getInstance();
         boolean var3 = db.getInstance().getWrapper().getPermissions().contains("premiumplus");
         if ((!var3 || var2.fu().im() == null) && (var3 || var2.fu().in() == null)) {
            dE var4 = db.getInstance().fu();
            if (var4.gZ() <= 3) {
               return false;
            } else {
               List var5 = db.getInstance().eY().bsc().buK();
               List var6 = var5.stream().filter(var0 -> var0.brv() == aNH.CAPE).filter(aCU::brM).filter(aCU::brN).filter(aCU::brO).collect(Collectors.toList());
               if (var6.isEmpty()) {
                  LOGGER.error("Premium Cloak Rotation failed to get any cloaks");
                  return false;
               } else if (var6.stream().anyMatch(aCU::brP)) {
                  LOGGER.debug("Premium Cloak Rotation already selected cloak this month");
                  return false;
               } else {
                  var1.close();
                  LOGGER.debug("Premium Cloak Rotation got rotation cloaks {}", Arrays.toString(var6.toArray()));
                  this.czT = true;
                  var2.fI().c(new mc(var1, var6), true);
                  if (!var3) {
                     db.getInstance().fu().ij();
                  }

                  return true;
               }
            }
         } else {
            return false;
         }
      }
   }

   public String bxQ() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      boolean var2 = !db.getInstance().getWrapper().getPermissions().contains("insider");
      String var3;
      if (var2) {
         var3 = this.czR.get(var1.nextInt(this.czR.size()));
      } else {
         var3 = this.czQ.get(var1.nextInt(this.czQ.size()));
      }

      if (this.czS == null) {
         this.czS = var3;
      }

      return this.czS;
   }

   public void bxR() {
      this.czS = null;
   }

   public boolean bxS() {
      Calendar var1 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
      Calendar var2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
      var2.set(2023, 4, 9);
      Calendar var3 = (Calendar)var2.clone();
      var3.add(5, 15);
      return var1.after(var2) && var1.before(var3);
   }

   public void aw(@NotNull aCU var1) {
      db.jp.l(() -> {
         SelectCosmeticRequest var1x = new SelectCosmeticRequest(var1.brv(), var1.bru());
         CosmeticsMessage var2 = new CosmeticsMessage("SELECT_MONTHLY_CLOAK", db.iR.toJsonTree(var1x).getAsJsonObject());
         aJb var3 = new aJb(Launch.BADLION_UUID, "cosmeticservice", db.iR.toJsonTree(var2).getAsJsonObject());
         LOGGER.debug("Sending service request {}", db.iR.toJson(var3));
         db.getInstance().fj().a(var3);
      });
   }

   public void a(aJa var1) {
      try {
         CosmeticsMessage var2 = (CosmeticsMessage)db.iR.fromJson(var1.bqI(), CosmeticsMessage.class);
         if ("REFRESH_COSMETICS".equals(var2.type())) {
            LOGGER.info("Receiving cosmetics refresh message, trying to reload cosmetics...");
            db.getInstance().eY().brV();
            return;
         }

         if (!"CLOAK_SELECTION_RESPONSE".equals(var2.type())) {
            return;
         }

         SelectCosmeticsResponse var3 = (SelectCosmeticsResponse)db.iR.fromJson(var2.data(), SelectCosmeticsResponse.class);
         if (var3.success()) {
            db.getInstance().eY().brV();
            db.getInstance().fu().ii();
            db.getInstance()
               .fJ()
               .a(new aHI().a(aHH.a.SUCCESS).hw(true).lM(LC.b("Select Cosmetics Success")).lN(LC.b("Cosmetic has been added to your account")).byS());
            LOGGER.info("Successfully selected cosmetic {} {}", var3.cosmeticType(), var3.cosmeticId());
         } else {
            db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).hw(true).lM(LC.b("Select Cosmetics Error")).lN(var3.userFacingError()).byS());
            LOGGER.error("Failed to select cosmetic {} {} {}", var3.cosmeticType(), var3.cosmeticId(), var3.errorMessage());
         }
      } catch (JsonSyntaxException var4) {
         LOGGER.error("Failed to parse SelectCosmeticsResponse", var4);
      }
   }
}
